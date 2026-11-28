.class public Lcom/auraudio/music/smartplayer/user/encryption/HibyEncryptionUtil;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final clientPrivateKey:Ljava/lang/String; = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCaqxff9pRL9rpeKuUOzDWjYPJjBaZ/UzCf+BLnDxu2zcV8RBopARMNRXzm8bypfusRV9Q0duzERCnUgS2ksO5bNH1SShpQFquv0oOkC1uGVslPPI2/6aPkiEEvY0jsf0X6UcU7jI4mZYKHFA9iC09E7Pg0zURf8llEmVLXhVHrSlJAKBUu+s9kqi5ZOIUsvbgEF2FZAB7Zat2wFy0tSXBrA3HQc5afRdUVob1jh0l0UEcVwORj3E9rmq7MMzB3GEPywoxSX29s+svMJOQsCSQp1qste8eU57tQU3pvL4d2JegOrTCRtL1lRwFCZKK+F7FTBga7ckT2kJ+cG6n99eA5AgMBAAECggEAIMc7sxIt0X+Ddat/ichLYcmM9OFgrMEzn+NSFjfEdtRbEv/Xz3LT188vLj5y7jTgmndTmJ7PhLSxbMDHrIx2p0uTd5oOw4RadFOX5G8nwWupFCrQG6jnO+qIbgOLk9tROECWHQ2nnomKxRfCPtQIw6G45G/QGslgk8IupVAy0TtFpTwtp+2OT20/ut8DTug6dmzHmokAo2xwDx885hMbjpaatKj1aDaHI2U3OwqEBdz8dxI+AD/P/hKM65EZ9I+qTh64BQOfDQ2rInR9Ns9QzGuvrFnfI/5i2sJkxGOIl46Ldc1aqOjfdtj2RgRERvWkFFUxxlEb2wIDIF7TBpZnJQKBgQDIS9T+gvtL+1qAVSuZO5FoXKadMYVOsLIPzTwQ4WDBRFpCE8VOzXfuqi7/T+L586Z5jkVk7DsVxiQiXBHsayyt0lXZJBuv5jObtVH6bT87vJohFGDmynsQdOynttNzOx9aN+6XrzvdG7D6Idq/vGlPkOkXlMVx30CZvJZsxQWLYwKBgQDFrsQYpGHALndqerN387A4mipDjKQY5thVDhdwBtODRTfJzdQeseZjuIrI1hDRVF8S9gFUjIQ6OEf9Z5h5MRqzYciUg9mwqHCXbyy4Gk+/snncSPZkc7FiV+w0ablOxLo6Ob7UC8lccxYzYeNUw4fNo+9eYLzR+6YY40NWhZIOswKBgEtRWLKsBls4FXwUiuSAJdmcnXqW2I4Sm6KdhmzCk2OZlGcskBFl6idxD2MqYyuil4M2IJomysERVR0migbg9lgWs/mHPnISmm1+7WjCE/kensa5pwaiNUym6ybV9QVrwgpm5e1cE6K9evtUJ7HZ46/ryfr4EpcTYHNvGxGjtMYJAoGBAIo7v5yLtl8xHwgybTVADsZF56/8tPNE2ZoAlJsd6uIskOppKB+ev0CUV1hBeNkoaqNTq3J4IC6mFJE61ABLOiSeCCjyWlOSNclvUJIctA+Uumo0CzgLPstKOD4egBp4rtDweGTHKTOgtrGPjexEHr7KGCSi+ObNVkSpBvmFxbDJAoGAbuSfO8AnGcCIqqL5QBtSH8kUJtOUksK6eAPFMSp5vG0iaB4z+PvsxFZciz/+ZlpWdxoKFfgkzME6CyDzvhFaPg4DV4/vZgX6YPPYoYBwGJ2oRv5seuMKCGuOLv9gypAP6XLIuue6XdUesW/kPkCt0yQsdIx2X7eaPXu8et/91jM="

.field public static final serverPublicKey:Ljava/lang/String; = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAtMFvuqaUp/6lOLXVoLWaUhw4thaDzizbrx9/Rx3HW78jNRkouLjtPlCFbFV8VoNSL/xoNze9Rk0x0zfTsTsuZ1Fqpzv5yOxR7HQq6J3ScdptAepQ24wFr5r9rSc5SAb1FFFGppmnIdHtnfzcXx2E80ts5/46YpxSThOf2mX7oXMdTOfB1lr+lTc5a6meqc5sJ7s0qf1NtTWwzZ8nTG2Rdrbzm0W0d169gPP2CE4hTpMMzMvHWFvcxZFniAr25Ut2gO6uE9iNYbaIQMnsIOBrUmIOqJGgb5xZwXg/7L3T6SAY4yvYVezbAHjjnPa5kI+dZpS5HbBP7yOfQAPYWKRbowIDAQAB"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static checkDecryptData(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCaqxff9pRL9rpeKuUOzDWjYPJjBaZ/UzCf+BLnDxu2zcV8RBopARMNRXzm8bypfusRV9Q0duzERCnUgS2ksO5bNH1SShpQFquv0oOkC1uGVslPPI2/6aPkiEEvY0jsf0X6UcU7jI4mZYKHFA9iC09E7Pg0zURf8llEmVLXhVHrSlJAKBUu+s9kqi5ZOIUsvbgEF2FZAB7Zat2wFy0tSXBrA3HQc5afRdUVob1jh0l0UEcVwORj3E9rmq7MMzB3GEPywoxSX29s+svMJOQsCSQp1qste8eU57tQU3pvL4d2JegOrTCRtL1lRwFCZKK+F7FTBga7ckT2kJ+cG6n99eA5AgMBAAECggEAIMc7sxIt0X+Ddat/ichLYcmM9OFgrMEzn+NSFjfEdtRbEv/Xz3LT188vLj5y7jTgmndTmJ7PhLSxbMDHrIx2p0uTd5oOw4RadFOX5G8nwWupFCrQG6jnO+qIbgOLk9tROECWHQ2nnomKxRfCPtQIw6G45G/QGslgk8IupVAy0TtFpTwtp+2OT20/ut8DTug6dmzHmokAo2xwDx885hMbjpaatKj1aDaHI2U3OwqEBdz8dxI+AD/P/hKM65EZ9I+qTh64BQOfDQ2rInR9Ns9QzGuvrFnfI/5i2sJkxGOIl46Ldc1aqOjfdtj2RgRERvWkFFUxxlEb2wIDIF7TBpZnJQKBgQDIS9T+gvtL+1qAVSuZO5FoXKadMYVOsLIPzTwQ4WDBRFpCE8VOzXfuqi7/T+L586Z5jkVk7DsVxiQiXBHsayyt0lXZJBuv5jObtVH6bT87vJohFGDmynsQdOynttNzOx9aN+6XrzvdG7D6Idq/vGlPkOkXlMVx30CZvJZsxQWLYwKBgQDFrsQYpGHALndqerN387A4mipDjKQY5thVDhdwBtODRTfJzdQeseZjuIrI1hDRVF8S9gFUjIQ6OEf9Z5h5MRqzYciUg9mwqHCXbyy4Gk+/snncSPZkc7FiV+w0ablOxLo6Ob7UC8lccxYzYeNUw4fNo+9eYLzR+6YY40NWhZIOswKBgEtRWLKsBls4FXwUiuSAJdmcnXqW2I4Sm6KdhmzCk2OZlGcskBFl6idxD2MqYyuil4M2IJomysERVR0migbg9lgWs/mHPnISmm1+7WjCE/kensa5pwaiNUym6ybV9QVrwgpm5e1cE6K9evtUJ7HZ46/ryfr4EpcTYHNvGxGjtMYJAoGBAIo7v5yLtl8xHwgybTVADsZF56/8tPNE2ZoAlJsd6uIskOppKB+ev0CUV1hBeNkoaqNTq3J4IC6mFJE61ABLOiSeCCjyWlOSNclvUJIctA+Uumo0CzgLPstKOD4egBp4rtDweGTHKTOgtrGPjexEHr7KGCSi+ObNVkSpBvmFxbDJAoGAbuSfO8AnGcCIqqL5QBtSH8kUJtOUksK6eAPFMSp5vG0iaB4z+PvsxFZciz/+ZlpWdxoKFfgkzME6CyDzvhFaPg4DV4/vZgX6YPPYoYBwGJ2oRv5seuMKCGuOLv9gypAP6XLIuue6XdUesW/kPkCt0yQsdIx2X7eaPXu8et/91jM="

    .line 2
    .line 3
    :try_start_0
    const-string v1, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAtMFvuqaUp/6lOLXVoLWaUhw4thaDzizbrx9/Rx3HW78jNRkouLjtPlCFbFV8VoNSL/xoNze9Rk0x0zfTsTsuZ1Fqpzv5yOxR7HQq6J3ScdptAepQ24wFr5r9rSc5SAb1FFFGppmnIdHtnfzcXx2E80ts5/46YpxSThOf2mX7oXMdTOfB1lr+lTc5a6meqc5sJ7s0qf1NtTWwzZ8nTG2Rdrbzm0W0d169gPP2CE4hTpMMzMvHWFvcxZFniAr25Ut2gO6uE9iNYbaIQMnsIOBrUmIOqJGgb5xZwXg/7L3T6SAY4yvYVezbAHjjnPa5kI+dZpS5HbBP7yOfQAPYWKRbowIDAQAB"

    .line 4
    .line 5
    invoke-static {p0, p1, v1, v0}, Lcom/auraudio/music/smartplayer/user/encryption/EncryUtil;->checkDecryptAndSign(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/user/encryption/RSA;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/user/encryption/AES;->decryptFromBase64(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/user/encryption/ConvertUtils;->hexStringToString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :catch_0
    move-exception p0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 27
    .line 28
    const-string p1, "\u9a8c\u7b7e\u5931\u8d25"

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :goto_0
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :goto_1
    const/4 p0, 0x0

    .line 38
    return-object p0
.end method

.method public static checkEncryptionData(Ljava/util/TreeMap;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/TreeMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCaqxff9pRL9rpeKuUOzDWjYPJjBaZ/UzCf+BLnDxu2zcV8RBopARMNRXzm8bypfusRV9Q0duzERCnUgS2ksO5bNH1SShpQFquv0oOkC1uGVslPPI2/6aPkiEEvY0jsf0X6UcU7jI4mZYKHFA9iC09E7Pg0zURf8llEmVLXhVHrSlJAKBUu+s9kqi5ZOIUsvbgEF2FZAB7Zat2wFy0tSXBrA3HQc5afRdUVob1jh0l0UEcVwORj3E9rmq7MMzB3GEPywoxSX29s+svMJOQsCSQp1qste8eU57tQU3pvL4d2JegOrTCRtL1lRwFCZKK+F7FTBga7ckT2kJ+cG6n99eA5AgMBAAECggEAIMc7sxIt0X+Ddat/ichLYcmM9OFgrMEzn+NSFjfEdtRbEv/Xz3LT188vLj5y7jTgmndTmJ7PhLSxbMDHrIx2p0uTd5oOw4RadFOX5G8nwWupFCrQG6jnO+qIbgOLk9tROECWHQ2nnomKxRfCPtQIw6G45G/QGslgk8IupVAy0TtFpTwtp+2OT20/ut8DTug6dmzHmokAo2xwDx885hMbjpaatKj1aDaHI2U3OwqEBdz8dxI+AD/P/hKM65EZ9I+qTh64BQOfDQ2rInR9Ns9QzGuvrFnfI/5i2sJkxGOIl46Ldc1aqOjfdtj2RgRERvWkFFUxxlEb2wIDIF7TBpZnJQKBgQDIS9T+gvtL+1qAVSuZO5FoXKadMYVOsLIPzTwQ4WDBRFpCE8VOzXfuqi7/T+L586Z5jkVk7DsVxiQiXBHsayyt0lXZJBuv5jObtVH6bT87vJohFGDmynsQdOynttNzOx9aN+6XrzvdG7D6Idq/vGlPkOkXlMVx30CZvJZsxQWLYwKBgQDFrsQYpGHALndqerN387A4mipDjKQY5thVDhdwBtODRTfJzdQeseZjuIrI1hDRVF8S9gFUjIQ6OEf9Z5h5MRqzYciUg9mwqHCXbyy4Gk+/snncSPZkc7FiV+w0ablOxLo6Ob7UC8lccxYzYeNUw4fNo+9eYLzR+6YY40NWhZIOswKBgEtRWLKsBls4FXwUiuSAJdmcnXqW2I4Sm6KdhmzCk2OZlGcskBFl6idxD2MqYyuil4M2IJomysERVR0migbg9lgWs/mHPnISmm1+7WjCE/kensa5pwaiNUym6ybV9QVrwgpm5e1cE6K9evtUJ7HZ46/ryfr4EpcTYHNvGxGjtMYJAoGBAIo7v5yLtl8xHwgybTVADsZF56/8tPNE2ZoAlJsd6uIskOppKB+ev0CUV1hBeNkoaqNTq3J4IC6mFJE61ABLOiSeCCjyWlOSNclvUJIctA+Uumo0CzgLPstKOD4egBp4rtDweGTHKTOgtrGPjexEHr7KGCSi+ObNVkSpBvmFxbDJAoGAbuSfO8AnGcCIqqL5QBtSH8kUJtOUksK6eAPFMSp5vG0iaB4z+PvsxFZciz/+ZlpWdxoKFfgkzME6CyDzvhFaPg4DV4/vZgX6YPPYoYBwGJ2oRv5seuMKCGuOLv9gypAP6XLIuue6XdUesW/kPkCt0yQsdIx2X7eaPXu8et/91jM="

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/user/encryption/EncryUtil;->handleRSA(Ljava/util/TreeMap;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "sign"

    .line 8
    .line 9
    invoke-virtual {p0, v1, v0}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const/16 v0, 0x10

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/user/encryption/SecureRandomUtil;->getRandom(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/user/encryption/ConvertUtils;->stringToHexString(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/user/encryption/AES;->encryptToBase64(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string v1, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAtMFvuqaUp/6lOLXVoLWaUhw4thaDzizbrx9/Rx3HW78jNRkouLjtPlCFbFV8VoNSL/xoNze9Rk0x0zfTsTsuZ1Fqpzv5yOxR7HQq6J3ScdptAepQ24wFr5r9rSc5SAb1FFFGppmnIdHtnfzcXx2E80ts5/46YpxSThOf2mX7oXMdTOfB1lr+lTc5a6meqc5sJ7s0qf1NtTWwzZ8nTG2Rdrbzm0W0d169gPP2CE4hTpMMzMvHWFvcxZFniAr25Ut2gO6uE9iNYbaIQMnsIOBrUmIOqJGgb5xZwXg/7L3T6SAY4yvYVezbAHjjnPa5kI+dZpS5HbBP7yOfQAPYWKRbowIDAQAB"

    .line 31
    .line 32
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/user/encryption/RSA;->encrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v1, Lorg/json/JSONObject;

    .line 37
    .line 38
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v2, "key"

    .line 42
    .line 43
    invoke-virtual {v1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 44
    .line 45
    .line 46
    const-string v0, "data"

    .line 47
    .line 48
    invoke-virtual {v1, v0, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    return-object p0

    .line 56
    :catch_0
    move-exception p0

    .line 57
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    const-string p0, ""

    .line 61
    .line 62
    return-object p0
.end method
