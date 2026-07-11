-- 扣库存  key=商品ID  argv[1]=扣减数量
local stock = redis.call('get', KEYS[1])
if not stock then
    return -2  -- 未初始化
end
stock = tonumber(stock)
local count = tonumber(ARGV[1])
if stock < count then
    return -1  -- 库存不足
end
redis.call('decrby', KEYS[1], count)
return stock - count
