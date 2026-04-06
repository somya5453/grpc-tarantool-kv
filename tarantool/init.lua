-- init.lua  –  Tarantool 3.2.x bootstrap

box.cfg {
    listen = '0.0.0.0:3301',
}

if not box.schema.user.exists('kv_user') then
    box.schema.user.create('kv_user', { password = 'kv_pass' })
end

if box.space.kv == nil then
    local kv = box.schema.space.create('kv', {
        engine = 'memtx',
        if_not_exists = true,
    })

    kv:format({
        { name = 'key',   type = 'string'   },
        { name = 'value', type = 'varbinary', is_nullable = true },
    })

    kv:create_index('primary', {
        type   = 'TREE',
        parts  = { { field = 'key', type = 'string' } },
        unique = true,
        if_not_exists = true,
    })

    print('Space "kv" created.')
else
    print('Space "kv" already exists.')
end

-- Use pcall to ignore already-granted errors
pcall(function()
    box.schema.user.grant('kv_user', 'read,write', 'universe')
end)
pcall(function()
    box.schema.user.grant('kv_user', 'execute', 'universe')
end)

print('Tarantool KV store is ready.')