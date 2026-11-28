.class public Lorg/bytedeco/javacpp/Pointer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/bytedeco/javacpp/Pointer$DeallocatorThread;,
        Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;,
        Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;,
        Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;,
        Lorg/bytedeco/javacpp/Pointer$CustomDeallocator;,
        Lorg/bytedeco/javacpp/Pointer$ReferenceCounter;,
        Lorg/bytedeco/javacpp/Pointer$Deallocator;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lorg/bytedeco/javacpp/presets/javacpp;
    }
.end annotation


# static fields
.field static final deallocatorThread:Ljava/lang/Thread;

.field private static final logger:Lorg/bytedeco/javacpp/tools/Logger;

.field static final maxBytes:J

.field static final maxPhysicalBytes:J

.field static final maxRetries:I

.field private static final referenceQueue:Ljava/lang/ref/ReferenceQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/ReferenceQueue<",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field protected address:J

.field protected capacity:J

.field private deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

.field protected limit:J

.field protected position:J


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    const-class v0, Lorg/bytedeco/javacpp/Pointer;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/bytedeco/javacpp/tools/Logger;->create(Ljava/lang/Class;)Lorg/bytedeco/javacpp/tools/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lorg/bytedeco/javacpp/Pointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 8
    .line 9
    const-string v0, "org.bytedeco.javacpp.nopointergc"

    .line 10
    .line 11
    const-string v1, "false"

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v2, "org.bytedeco.javacpp.noPointerGC"

    .line 22
    .line 23
    invoke-static {v2, v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v2, "true"

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    const-string v4, ""

    .line 38
    .line 39
    const-string v5, "t"

    .line 40
    .line 41
    const/4 v6, 0x0

    .line 42
    if-nez v3, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-nez v3, :cond_1

    .line 49
    .line 50
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    new-instance v0, Ljava/lang/ref/ReferenceQueue;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    .line 60
    .line 61
    .line 62
    sput-object v0, Lorg/bytedeco/javacpp/Pointer;->referenceQueue:Ljava/lang/ref/ReferenceQueue;

    .line 63
    .line 64
    new-instance v0, Lorg/bytedeco/javacpp/Pointer$DeallocatorThread;

    .line 65
    .line 66
    invoke-direct {v0}, Lorg/bytedeco/javacpp/Pointer$DeallocatorThread;-><init>()V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lorg/bytedeco/javacpp/Pointer;->deallocatorThread:Ljava/lang/Thread;

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    :goto_0
    sput-object v6, Lorg/bytedeco/javacpp/Pointer;->referenceQueue:Ljava/lang/ref/ReferenceQueue;

    .line 73
    .line 74
    sput-object v6, Lorg/bytedeco/javacpp/Pointer;->deallocatorThread:Ljava/lang/Thread;

    .line 75
    .line 76
    :goto_1
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Ljava/lang/Runtime;->maxMemory()J

    .line 81
    .line 82
    .line 83
    move-result-wide v7

    .line 84
    const-string v0, "org.bytedeco.javacpp.maxbytes"

    .line 85
    .line 86
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const-string v3, "org.bytedeco.javacpp.maxBytes"

    .line 91
    .line 92
    invoke-static {v3, v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    if-eqz v0, :cond_2

    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    if-lez v3, :cond_2

    .line 103
    .line 104
    :try_start_0
    invoke-static {v0, v7, v8}, Lorg/bytedeco/javacpp/Pointer;->parseBytes(Ljava/lang/String;J)J

    .line 105
    .line 106
    .line 107
    move-result-wide v9
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 108
    goto :goto_2

    .line 109
    :catch_0
    move-exception v0

    .line 110
    new-instance v1, Ljava/lang/RuntimeException;

    .line 111
    .line 112
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    throw v1

    .line 116
    :cond_2
    move-wide v9, v7

    .line 117
    :goto_2
    sput-wide v9, Lorg/bytedeco/javacpp/Pointer;->maxBytes:J

    .line 118
    .line 119
    const-wide/16 v11, 0x0

    .line 120
    .line 121
    cmp-long v0, v9, v11

    .line 122
    .line 123
    if-lez v0, :cond_3

    .line 124
    .line 125
    const-wide/16 v11, 0x3

    .line 126
    .line 127
    mul-long/2addr v11, v7

    .line 128
    add-long/2addr v11, v9

    .line 129
    :cond_3
    const-string v0, "org.bytedeco.javacpp.maxphysicalbytes"

    .line 130
    .line 131
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const-string v3, "org.bytedeco.javacpp.maxPhysicalBytes"

    .line 136
    .line 137
    invoke-static {v3, v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    if-eqz v0, :cond_4

    .line 142
    .line 143
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    if-lez v3, :cond_4

    .line 148
    .line 149
    :try_start_1
    invoke-static {v0, v7, v8}, Lorg/bytedeco/javacpp/Pointer;->parseBytes(Ljava/lang/String;J)J

    .line 150
    .line 151
    .line 152
    move-result-wide v11
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 153
    goto :goto_3

    .line 154
    :catch_1
    move-exception v0

    .line 155
    new-instance v1, Ljava/lang/RuntimeException;

    .line 156
    .line 157
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 158
    .line 159
    .line 160
    throw v1

    .line 161
    :cond_4
    :goto_3
    sput-wide v11, Lorg/bytedeco/javacpp/Pointer;->maxPhysicalBytes:J

    .line 162
    .line 163
    const-string v0, "org.bytedeco.javacpp.maxretries"

    .line 164
    .line 165
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    const-string v3, "org.bytedeco.javacpp.maxRetries"

    .line 170
    .line 171
    invoke-static {v3, v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    if-eqz v0, :cond_5

    .line 176
    .line 177
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 178
    .line 179
    .line 180
    move-result v3

    .line 181
    if-lez v3, :cond_5

    .line 182
    .line 183
    :try_start_2
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 184
    .line 185
    .line 186
    move-result v0
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 187
    goto :goto_4

    .line 188
    :catch_2
    move-exception v0

    .line 189
    new-instance v1, Ljava/lang/RuntimeException;

    .line 190
    .line 191
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 192
    .line 193
    .line 194
    throw v1

    .line 195
    :cond_5
    const/16 v0, 0xa

    .line 196
    .line 197
    :goto_4
    sput v0, Lorg/bytedeco/javacpp/Pointer;->maxRetries:I

    .line 198
    .line 199
    :try_start_3
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->load()Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 200
    .line 201
    .line 202
    goto :goto_5

    .line 203
    :catchall_0
    move-exception v0

    .line 204
    sget-object v3, Lorg/bytedeco/javacpp/Pointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 205
    .line 206
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    if-eqz v3, :cond_6

    .line 211
    .line 212
    sget-object v3, Lorg/bytedeco/javacpp/Pointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 213
    .line 214
    new-instance v7, Ljava/lang/StringBuilder;

    .line 215
    .line 216
    const-string v8, "Could not load Pointer: "

    .line 217
    .line 218
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-virtual {v3, v0}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    :cond_6
    :goto_5
    const-string v0, "org.bytedeco.javacpp.mxbean"

    .line 232
    .line 233
    invoke-static {v0, v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    if-nez v1, :cond_7

    .line 246
    .line 247
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v1

    .line 251
    if-nez v1, :cond_7

    .line 252
    .line 253
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-eqz v0, :cond_8

    .line 258
    .line 259
    :cond_7
    :try_start_4
    const-string v0, "org.bytedeco.javacpp.tools.PointerBufferPoolMXBean"

    .line 260
    .line 261
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    const-string v1, "register"

    .line 266
    .line 267
    const/4 v2, 0x0

    .line 268
    new-array v3, v2, [Ljava/lang/Class;

    .line 269
    .line 270
    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    new-array v1, v2, [Ljava/lang/Object;

    .line 275
    .line 276
    invoke-virtual {v0, v6, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_4 .. :try_end_4} :catch_3

    .line 277
    .line 278
    .line 279
    goto :goto_6

    .line 280
    :catch_3
    move-exception v0

    .line 281
    sget-object v1, Lorg/bytedeco/javacpp/Pointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 282
    .line 283
    new-instance v2, Ljava/lang/StringBuilder;

    .line 284
    .line 285
    const-string v3, "Could not register PointerBufferPoolMXBean: "

    .line 286
    .line 287
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    invoke-virtual {v1, v0}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    :cond_8
    :goto_6
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    .line 2
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 3
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 4
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 5
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    return-void
.end method

.method public constructor <init>(Ljava/nio/Buffer;)V
    .locals 4

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    .line 20
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 21
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 22
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 23
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    if-eqz p1, :cond_0

    .line 25
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;->allocate(Ljava/nio/Buffer;)V

    .line 26
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    move-result v0

    if-nez v0, :cond_1

    .line 27
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    move-result v2

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    move-result v3

    mul-int/2addr v3, v2

    int-to-long v2, v3

    sub-long/2addr v0, v2

    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 28
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    move-result v0

    int-to-long v0, v0

    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 29
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    move-result v0

    int-to-long v0, v0

    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 30
    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I

    move-result v0

    int-to-long v0, v0

    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    .line 31
    new-instance v0, Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;-><init>(Lorg/bytedeco/javacpp/Pointer;Ljava/nio/Buffer;)V

    iput-object v0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    :cond_1
    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 2

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    .line 8
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 9
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 10
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 11
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    if-eqz p1, :cond_0

    .line 13
    iget-wide v0, p1, Lorg/bytedeco/javacpp/Pointer;->address:J

    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 14
    iget-wide v0, p1, Lorg/bytedeco/javacpp/Pointer;->position:J

    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 15
    iget-wide v0, p1, Lorg/bytedeco/javacpp/Pointer;->limit:J

    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 16
    iget-wide v0, p1, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    .line 17
    iget-object v0, p1, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    if-eqz v0, :cond_0

    .line 18
    new-instance v0, Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;-><init>(Lorg/bytedeco/javacpp/Pointer;Lorg/bytedeco/javacpp/Pointer;)V

    iput-object v0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    :cond_0
    return-void
.end method

.method public static synthetic access$000()Ljava/lang/ref/ReferenceQueue;
    .locals 1

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/Pointer;->referenceQueue:Ljava/lang/ref/ReferenceQueue;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100()Lorg/bytedeco/javacpp/tools/Logger;
    .locals 1

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/Pointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method private native allocate(Ljava/nio/Buffer;)V
.end method

.method private native asDirectBuffer()Ljava/nio/ByteBuffer;
.end method

.method public static native availablePhysicalBytes()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_availablePhysicalBytes"
        }
    .end annotation
.end method

.method public static native calloc(JJ)Lorg/bytedeco/javacpp/Pointer;
.end method

.method public static deallocateReferences()V
    .locals 1

    .line 1
    :goto_0
    sget-object v0, Lorg/bytedeco/javacpp/Pointer;->referenceQueue:Ljava/lang/ref/ReferenceQueue;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->clear()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->remove()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void
.end method

.method public static formatBytes(J)Ljava/lang/String;
    .locals 5

    .line 1
    const-wide/32 v0, 0x19000

    .line 2
    .line 3
    .line 4
    cmp-long v2, p0, v0

    .line 5
    .line 6
    if-gez v2, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p0, ""

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    const-wide/16 v2, 0x400

    .line 27
    .line 28
    div-long/2addr p0, v2

    .line 29
    cmp-long v4, p0, v0

    .line 30
    .line 31
    if-gez v4, :cond_1

    .line 32
    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p0, "K"

    .line 42
    .line 43
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_1
    div-long/2addr p0, v2

    .line 52
    cmp-long v4, p0, v0

    .line 53
    .line 54
    if-gez v4, :cond_2

    .line 55
    .line 56
    new-instance v0, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string p0, "M"

    .line 65
    .line 66
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :cond_2
    div-long/2addr p0, v2

    .line 75
    cmp-long v0, p0, v0

    .line 76
    .line 77
    if-gez v0, :cond_3

    .line 78
    .line 79
    new-instance v0, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string p0, "G"

    .line 88
    .line 89
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    div-long/2addr p0, v2

    .line 103
    const-string v1, "T"

    .line 104
    .line 105
    invoke-static {p0, p1, v1, v0}, LF9/k;->b(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0
.end method

.method public static native free(Lorg/bytedeco/javacpp/Pointer;)V
.end method

.method public static native getDirectBufferAddress(Ljava/nio/Buffer;)J
    .param p0    # Ljava/nio/Buffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
            withEnv = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_getDirectBufferAddress"
        }
    .end annotation
.end method

.method public static interruptDeallocatorThread()V
    .locals 1

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/Pointer;->deallocatorThread:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public static isNull(Lorg/bytedeco/javacpp/Pointer;)Z
    .locals 4

    if-eqz p0, :cond_1

    .line 1
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    const-wide/16 v2, 0x0

    cmp-long p0, v0, v2

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method public static native malloc(J)Lorg/bytedeco/javacpp/Pointer;
.end method

.method public static maxBytes()J
    .locals 2

    .line 1
    sget-wide v0, Lorg/bytedeco/javacpp/Pointer;->maxBytes:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static maxPhysicalBytes()J
    .locals 2

    .line 1
    sget-wide v0, Lorg/bytedeco/javacpp/Pointer;->maxPhysicalBytes:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static native memchr(Lorg/bytedeco/javacpp/Pointer;IJ)Lorg/bytedeco/javacpp/Pointer;
.end method

.method public static native memcmp(Lorg/bytedeco/javacpp/Pointer;Lorg/bytedeco/javacpp/Pointer;J)I
.end method

.method public static native memcpy(Lorg/bytedeco/javacpp/Pointer;Lorg/bytedeco/javacpp/Pointer;J)Lorg/bytedeco/javacpp/Pointer;
.end method

.method public static native memmove(Lorg/bytedeco/javacpp/Pointer;Lorg/bytedeco/javacpp/Pointer;J)Lorg/bytedeco/javacpp/Pointer;
.end method

.method public static native memset(Lorg/bytedeco/javacpp/Pointer;IJ)Lorg/bytedeco/javacpp/Pointer;
.end method

.method public static offsetof(Ljava/lang/Class;Ljava/lang/String;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">;",
            "Ljava/lang/String;",
            ")I"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lorg/bytedeco/javacpp/Loader;->offsetof(Ljava/lang/Class;Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method public static parseBytes(Ljava/lang/String;J)J
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/NumberFormatException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v3

    .line 8
    if-ge v2, v3, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    invoke-static {v3}, Ljava/lang/Character;->isDigit(C)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-nez v3, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    add-int/2addr v2, v0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    :goto_1
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 28
    .line 29
    .line 30
    move-result-wide v3

    .line 31
    invoke-virtual {p0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    const-wide/16 v5, 0x400

    .line 47
    .line 48
    const/4 v7, -0x1

    .line 49
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 50
    .line 51
    .line 52
    move-result v8

    .line 53
    sparse-switch v8, :sswitch_data_0

    .line 54
    .line 55
    .line 56
    :goto_2
    move v0, v7

    .line 57
    goto/16 :goto_3

    .line 58
    .line 59
    :sswitch_0
    const-string v0, "tb"

    .line 60
    .line 61
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_2

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    const/16 v0, 0x9

    .line 69
    .line 70
    goto/16 :goto_3

    .line 71
    .line 72
    :sswitch_1
    const-string v0, "mb"

    .line 73
    .line 74
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-nez v0, :cond_3

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    const/16 v0, 0x8

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :sswitch_2
    const-string v0, "kb"

    .line 85
    .line 86
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-nez v0, :cond_4

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    const/4 v0, 0x7

    .line 94
    goto :goto_3

    .line 95
    :sswitch_3
    const-string v0, "gb"

    .line 96
    .line 97
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-nez v0, :cond_5

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_5
    const/4 v0, 0x6

    .line 105
    goto :goto_3

    .line 106
    :sswitch_4
    const-string v0, "t"

    .line 107
    .line 108
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-nez v0, :cond_6

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_6
    const/4 v0, 0x5

    .line 116
    goto :goto_3

    .line 117
    :sswitch_5
    const-string v0, "m"

    .line 118
    .line 119
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-nez v0, :cond_7

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_7
    const/4 v0, 0x4

    .line 127
    goto :goto_3

    .line 128
    :sswitch_6
    const-string v0, "k"

    .line 129
    .line 130
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-nez v0, :cond_8

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_8
    const/4 v0, 0x3

    .line 138
    goto :goto_3

    .line 139
    :sswitch_7
    const-string v0, "g"

    .line 140
    .line 141
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-nez v0, :cond_9

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_9
    const/4 v0, 0x2

    .line 149
    goto :goto_3

    .line 150
    :sswitch_8
    const-string v1, "%"

    .line 151
    .line 152
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    if-nez v1, :cond_b

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :sswitch_9
    const-string v0, ""

    .line 160
    .line 161
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-nez v0, :cond_a

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_a
    move v0, v1

    .line 169
    :cond_b
    :goto_3
    packed-switch v0, :pswitch_data_0

    .line 170
    .line 171
    .line 172
    new-instance p1, Ljava/lang/NumberFormatException;

    .line 173
    .line 174
    const-string p2, "Cannot parse into bytes: "

    .line 175
    .line 176
    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    invoke-direct {p1, p0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw p1

    .line 184
    :pswitch_0
    mul-long/2addr v3, v5

    .line 185
    :pswitch_1
    mul-long/2addr v3, v5

    .line 186
    :pswitch_2
    mul-long/2addr v3, v5

    .line 187
    :pswitch_3
    mul-long/2addr v3, v5

    .line 188
    return-wide v3

    .line 189
    :pswitch_4
    mul-long/2addr v3, p1

    .line 190
    const-wide/16 p0, 0x64

    .line 191
    .line 192
    div-long/2addr v3, p0

    .line 193
    :pswitch_5
    return-wide v3

    .line 194
    nop

    .line 195
    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_9
        0x25 -> :sswitch_8
        0x67 -> :sswitch_7
        0x6b -> :sswitch_6
        0x6d -> :sswitch_5
        0x74 -> :sswitch_4
        0xcdb -> :sswitch_3
        0xd57 -> :sswitch_2
        0xd95 -> :sswitch_1
        0xe6e -> :sswitch_0
    .end sparse-switch

    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_1
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
        :pswitch_3
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method

.method public static native physicalBytes()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_physicalBytes"
        }
    .end annotation
.end method

.method public static native physicalBytesInaccurate(J)J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_physicalBytes"
        }
    .end annotation
.end method

.method public static native realloc(Lorg/bytedeco/javacpp/Pointer;J)Lorg/bytedeco/javacpp/Pointer;
.end method

.method public static sizeof(Ljava/lang/Class;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lorg/bytedeco/javacpp/Loader;->sizeof(Ljava/lang/Class;)I

    move-result p0

    return p0
.end method

.method public static totalBytes()J
    .locals 2

    .line 1
    sget-wide v0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->totalBytes:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static totalCount()J
    .locals 2

    .line 1
    sget-wide v0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->totalCount:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static native totalPhysicalBytes()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_totalPhysicalBytes"
        }
    .end annotation
.end method

.method private static native trimMemory()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_trimMemory"
        }
    .end annotation
.end method

.method public static withDeallocator(Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/Pointer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">(TP;)TP;"
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/Pointer$CustomDeallocator;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lorg/bytedeco/javacpp/Pointer$CustomDeallocator;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/Pointer;->deallocator(Lorg/bytedeco/javacpp/Pointer$Deallocator;)Lorg/bytedeco/javacpp/Pointer;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public address()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public asBuffer()Ljava/nio/Buffer;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->asByteBuffer()Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public asByteBuffer()Ljava/nio/ByteBuffer;
    .locals 8

    .line 1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 10
    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    cmp-long v4, v0, v2

    .line 14
    .line 15
    if-lez v4, :cond_2

    .line 16
    .line 17
    iget-wide v4, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 18
    .line 19
    cmp-long v0, v0, v4

    .line 20
    .line 21
    if-ltz v0, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v2, "limit < position: ("

    .line 29
    .line 30
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-wide v2, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 34
    .line 35
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, " < "

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget-wide v2, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 44
    .line 45
    const-string p0, ")"

    .line 46
    .line 47
    invoke-static {v2, v3, p0, v1}, LF9/k;->b(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    new-instance v1, Lorg/bytedeco/javacpp/Pointer;

    .line 60
    .line 61
    invoke-direct {v1}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 62
    .line 63
    .line 64
    iget-wide v4, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 65
    .line 66
    iput-wide v4, v1, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 67
    .line 68
    int-to-long v4, v0

    .line 69
    iget-wide v6, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 70
    .line 71
    mul-long/2addr v6, v4

    .line 72
    invoke-virtual {v1, v6, v7}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iget-wide v6, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 77
    .line 78
    cmp-long v1, v6, v2

    .line 79
    .line 80
    if-gtz v1, :cond_3

    .line 81
    .line 82
    iget-wide v1, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 83
    .line 84
    const-wide/16 v6, 0x1

    .line 85
    .line 86
    add-long/2addr v6, v1

    .line 87
    :cond_3
    mul-long/2addr v4, v6

    .line 88
    invoke-virtual {v0, v4, v5}, Lorg/bytedeco/javacpp/Pointer;->capacity(J)Lorg/bytedeco/javacpp/Pointer;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;->asDirectBuffer()Ljava/nio/ByteBuffer;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0
.end method

.method public capacity()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    return-wide v0
.end method

.method public capacity(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">(J)TP;"
        }
    .end annotation

    .line 2
    iput-wide p1, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 3
    iput-wide p1, p0, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    return-object p0
.end method

.method public close()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->releaseReference()Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public deallocate()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate(Z)V

    return-void
.end method

.method public deallocate(Z)V
    .locals 5

    .line 2
    iget-object v0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    move-object v1, v0

    check-cast v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    const/4 v2, 0x0

    if-eqz p1, :cond_1

    if-eqz v0, :cond_1

    .line 3
    sget-object p1, Lorg/bytedeco/javacpp/Pointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Deallocating "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 5
    :cond_0
    iget-object p1, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    invoke-interface {p1}, Lorg/bytedeco/javacpp/Pointer$Deallocator;->deallocate()V

    .line 6
    iput-object v2, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    const-wide/16 v3, 0x0

    .line 7
    iput-wide v3, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    :cond_1
    if-eqz v1, :cond_2

    .line 8
    iput-object v2, v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 9
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->clear()V

    .line 10
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->remove()V

    .line 11
    iget-object p0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    iput-object p0, v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    :cond_2
    return-void
.end method

.method public deallocator()Lorg/bytedeco/javacpp/Pointer$Deallocator;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    return-object p0
.end method

.method public deallocator(Lorg/bytedeco/javacpp/Pointer$Deallocator;)Lorg/bytedeco/javacpp/Pointer;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">(",
            "Lorg/bytedeco/javacpp/Pointer$Deallocator;",
            ")TP;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 3
    sget-object v0, Lorg/bytedeco/javacpp/Pointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 4
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Predeallocating "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 5
    :cond_0
    iget-object v0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    invoke-interface {v0}, Lorg/bytedeco/javacpp/Pointer$Deallocator;->deallocate()V

    .line 6
    iput-object v1, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    :cond_1
    if-eqz p1, :cond_11

    .line 7
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    .line 8
    instance-of v0, p1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    if-eqz v0, :cond_2

    .line 9
    check-cast p1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    goto :goto_0

    :cond_2
    new-instance v0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    invoke-direct {v0, p0, p1}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;-><init>(Lorg/bytedeco/javacpp/Pointer;Lorg/bytedeco/javacpp/Pointer$Deallocator;)V

    move-object p1, v0

    .line 10
    :goto_0
    iput-object p1, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 11
    sget-object v0, Lorg/bytedeco/javacpp/Pointer;->referenceQueue:Ljava/lang/ref/ReferenceQueue;

    if-eqz v0, :cond_10

    const-class v0, Lorg/bytedeco/javacpp/Pointer$DeallocatorThread;

    monitor-enter v0

    const-wide/16 v1, 0x0

    .line 12
    :try_start_0
    sget-wide v3, Lorg/bytedeco/javacpp/Pointer;->maxPhysicalBytes:J
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    cmp-long v5, v3, v1

    const/4 v6, 0x0

    if-lez v5, :cond_4

    .line 13
    :try_start_1
    invoke-static {v3, v4}, Lorg/bytedeco/javacpp/Pointer;->physicalBytesInaccurate(J)J

    move-result-wide v3
    :try_end_1
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p0

    goto/16 :goto_a

    :catch_0
    move-wide v3, v1

    goto/16 :goto_6

    :catch_1
    move-exception v3

    .line 14
    :try_start_2
    sget-object v4, Lorg/bytedeco/javacpp/Pointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v4}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v5

    if-eqz v5, :cond_3

    .line 15
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    goto :goto_1

    :catch_2
    move-exception v3

    move-wide v4, v1

    goto/16 :goto_5

    .line 16
    :cond_3
    :goto_1
    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->physicalBytes()J

    move-result-wide v3
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_2

    :cond_4
    move-wide v3, v1

    :goto_2
    add-int/lit8 v5, v6, 0x1

    .line 17
    :try_start_3
    sget v7, Lorg/bytedeco/javacpp/Pointer;->maxRetries:I

    if-ge v6, v7, :cond_a

    sget-wide v6, Lorg/bytedeco/javacpp/Pointer;->maxBytes:J

    cmp-long v8, v6, v1

    if-lez v8, :cond_5

    sget-wide v8, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->totalBytes:J

    iget-wide v10, p1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->bytes:J

    add-long/2addr v8, v10

    cmp-long v6, v8, v6

    if-gtz v6, :cond_6

    goto :goto_3

    :catch_3
    move-exception v5

    move-wide v12, v3

    move-object v3, v5

    move-wide v4, v12

    goto :goto_5

    :cond_5
    :goto_3
    sget-wide v6, Lorg/bytedeco/javacpp/Pointer;->maxPhysicalBytes:J

    cmp-long v8, v6, v1

    if-lez v8, :cond_a

    cmp-long v6, v3, v6

    if-lez v6, :cond_a

    .line 18
    :cond_6
    sget-object v6, Lorg/bytedeco/javacpp/Pointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v6}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v7

    if-eqz v7, :cond_7

    .line 19
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Calling System.gc() and Pointer.trimMemory() in "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 20
    :cond_7
    invoke-static {}, Ljava/lang/System;->gc()V

    const-wide/16 v6, 0x64

    .line 21
    invoke-static {v6, v7}, Ljava/lang/Thread;->sleep(J)V

    .line 22
    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->trimMemory()Z

    .line 23
    sget-wide v6, Lorg/bytedeco/javacpp/Pointer;->maxPhysicalBytes:J

    cmp-long v6, v6, v1

    if-lez v6, :cond_8

    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->physicalBytes()J

    move-result-wide v3
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_4

    :cond_8
    move-wide v3, v1

    :goto_4
    move v6, v5

    goto :goto_2

    .line 24
    :goto_5
    :try_start_4
    sget-object v6, Lorg/bytedeco/javacpp/Pointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v6}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v7

    if-eqz v7, :cond_9

    .line 25
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v6, v3}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    :cond_9
    move-wide v3, v4

    goto :goto_7

    .line 26
    :catch_4
    :goto_6
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Thread;->interrupt()V

    .line 27
    :cond_a
    :goto_7
    sget-wide v5, Lorg/bytedeco/javacpp/Pointer;->maxBytes:J

    cmp-long v7, v5, v1

    if-lez v7, :cond_c

    sget-wide v7, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->totalBytes:J

    iget-wide v9, p1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->bytes:J

    add-long/2addr v7, v9

    cmp-long v7, v7, v5

    if-gtz v7, :cond_b

    goto :goto_8

    .line 28
    :cond_b
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 29
    new-instance p0, Ljava/lang/OutOfMemoryError;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Failed to allocate memory within limits: totalBytes ("

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-wide v2, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->totalBytes:J

    .line 30
    invoke-static {v2, v3}, Lorg/bytedeco/javacpp/Pointer;->formatBytes(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " + "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, p1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->bytes:J

    invoke-static {v2, v3}, Lorg/bytedeco/javacpp/Pointer;->formatBytes(J)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ") > maxBytes ("

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v5, v6}, Lorg/bytedeco/javacpp/Pointer;->formatBytes(J)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ")"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/OutOfMemoryError;-><init>(Ljava/lang/String;)V

    throw p0

    .line 31
    :cond_c
    :goto_8
    sget-wide v5, Lorg/bytedeco/javacpp/Pointer;->maxPhysicalBytes:J

    cmp-long v1, v5, v1

    if-lez v1, :cond_e

    cmp-long v1, v3, v5

    if-gtz v1, :cond_d

    goto :goto_9

    .line 32
    :cond_d
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 33
    new-instance p0, Ljava/lang/OutOfMemoryError;

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Physical memory usage is too high: physicalBytes ("

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-static {v3, v4}, Lorg/bytedeco/javacpp/Pointer;->formatBytes(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ") > maxPhysicalBytes ("

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v5, v6}, Lorg/bytedeco/javacpp/Pointer;->formatBytes(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/OutOfMemoryError;-><init>(Ljava/lang/String;)V

    throw p0

    .line 35
    :cond_e
    :goto_9
    sget-object v1, Lorg/bytedeco/javacpp/Pointer;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v2

    if-eqz v2, :cond_f

    .line 36
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Registering "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 37
    :cond_f
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->add()V

    .line 38
    monitor-exit v0

    goto :goto_b

    :goto_a
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw p0

    .line 39
    :cond_10
    :goto_b
    invoke-static {}, Lorg/bytedeco/javacpp/PointerScope;->getScopeIterator()Ljava/util/Iterator;

    move-result-object p1

    if-eqz p1, :cond_11

    .line 40
    :catch_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_11

    .line 41
    :try_start_5
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/bytedeco/javacpp/PointerScope;

    invoke-virtual {v0, p0}, Lorg/bytedeco/javacpp/PointerScope;->attach(Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerScope;
    :try_end_5
    .catch Ljava/lang/IllegalArgumentException; {:try_start_5 .. :try_end_5} :catch_5

    :cond_11
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    if-nez p1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/4 v3, 0x0

    .line 21
    if-eq v1, v2, :cond_2

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-class v2, Lorg/bytedeco/javacpp/Pointer;

    .line 28
    .line 29
    if-eq v1, v2, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-eq v1, v2, :cond_2

    .line 36
    .line 37
    return v3

    .line 38
    :cond_2
    check-cast p1, Lorg/bytedeco/javacpp/Pointer;

    .line 39
    .line 40
    iget-wide v1, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 41
    .line 42
    iget-wide v4, p1, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 43
    .line 44
    cmp-long v1, v1, v4

    .line 45
    .line 46
    if-nez v1, :cond_3

    .line 47
    .line 48
    iget-wide v1, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 49
    .line 50
    iget-wide p0, p1, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 51
    .line 52
    cmp-long p0, v1, p0

    .line 53
    .line 54
    if-nez p0, :cond_3

    .line 55
    .line 56
    return v0

    .line 57
    :cond_3
    return v3
.end method

.method public fill(I)Lorg/bytedeco/javacpp/Pointer;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">(I)TP;"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-lez v4, :cond_1

    .line 8
    .line 9
    iget-wide v4, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 10
    .line 11
    cmp-long v0, v0, v4

    .line 12
    .line 13
    if-ltz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    new-instance v0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v1, "limit < position: ("

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-wide v1, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, " < "

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-wide v1, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 36
    .line 37
    const-string p0, ")"

    .line 38
    .line 39
    invoke-static {v1, v2, p0, v0}, LF9/k;->b(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    int-to-long v0, v0

    .line 52
    iget-wide v4, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 53
    .line 54
    cmp-long v2, v4, v2

    .line 55
    .line 56
    if-gtz v2, :cond_2

    .line 57
    .line 58
    const-wide/16 v2, 0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    iget-wide v2, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 62
    .line 63
    sub-long v2, v4, v2

    .line 64
    .line 65
    :goto_1
    mul-long/2addr v2, v0

    .line 66
    iget-wide v4, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 67
    .line 68
    mul-long/2addr v4, v0

    .line 69
    iput-wide v4, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 70
    .line 71
    invoke-static {p0, p1, v2, v3}, Lorg/bytedeco/javacpp/Pointer;->memset(Lorg/bytedeco/javacpp/Pointer;IJ)Lorg/bytedeco/javacpp/Pointer;

    .line 72
    .line 73
    .line 74
    iget-wide v2, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 75
    .line 76
    div-long/2addr v2, v0

    .line 77
    iput-wide v2, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 78
    .line 79
    return-object p0
.end method

.method public getPointer()Lorg/bytedeco/javacpp/Pointer;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">()TP;"
        }
    .end annotation

    const-wide/16 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, v1}, Lorg/bytedeco/javacpp/Pointer;->getPointer(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    return-object p0
.end method

.method public getPointer(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">(J)TP;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p0, v0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->getPointer(Ljava/lang/Class;J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    return-object p0
.end method

.method public getPointer(Ljava/lang/Class;)Lorg/bytedeco/javacpp/Pointer;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">(",
            "Ljava/lang/Class<",
            "TP;>;)TP;"
        }
    .end annotation

    const-wide/16 v0, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lorg/bytedeco/javacpp/Pointer;->getPointer(Ljava/lang/Class;J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    return-object p0
.end method

.method public getPointer(Ljava/lang/Class;J)Lorg/bytedeco/javacpp/Pointer;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">(",
            "Ljava/lang/Class<",
            "TP;>;J)TP;"
        }
    .end annotation

    .line 4
    :try_start_0
    const-class v0, Lorg/bytedeco/javacpp/Pointer;

    filled-new-array {v0}, [Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object p1

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lorg/bytedeco/javacpp/Pointer;

    .line 5
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_0

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    move-result v4

    int-to-long v4, v4

    mul-long/2addr v0, v4

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    move-result v4

    int-to-long v4, v4

    div-long/2addr v0, v4

    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    goto :goto_0

    :cond_0
    move-wide v0, v2

    :goto_0
    iput-wide v0, p1, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 6
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    cmp-long v4, v0, v2

    if-eqz v4, :cond_1

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    move-result v4

    int-to-long v4, v4

    mul-long/2addr v0, v4

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    move-result v4

    int-to-long v4, v4

    div-long/2addr v0, v4

    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    goto :goto_1

    :cond_1
    move-wide v0, v2

    :goto_1
    iput-wide v0, p1, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 7
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    cmp-long v4, v0, v2

    if-eqz v4, :cond_2

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    move-result p0

    int-to-long v4, p0

    mul-long/2addr v0, v4

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    move-result p0

    int-to-long v4, p0

    div-long/2addr v0, v4

    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    :cond_2
    iput-wide v2, p1, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    .line 8
    invoke-virtual {p1, p2, p3}, Lorg/bytedeco/javacpp/Pointer;->offsetAddress(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 9
    new-instance p1, Ljava/lang/RuntimeException;

    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw p1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 2
    .line 3
    long-to-int p0, v0

    .line 4
    return p0
.end method

.method public init(JJJJ)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 2
    .line 3
    const-wide/16 p1, 0x0

    .line 4
    .line 5
    iput-wide p1, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 6
    .line 7
    iput-wide p3, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 8
    .line 9
    iput-wide p3, p0, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    .line 10
    .line 11
    cmp-long p3, p5, p1

    .line 12
    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    cmp-long p1, p7, p1

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    new-instance p2, Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;

    .line 20
    .line 21
    move-object p3, p0

    .line 22
    move-wide p4, p5

    .line 23
    move-wide p6, p7

    .line 24
    invoke-direct/range {p2 .. p7}, Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;-><init>(Lorg/bytedeco/javacpp/Pointer;JJ)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p3, p2}, Lorg/bytedeco/javacpp/Pointer;->deallocator(Lorg/bytedeco/javacpp/Pointer$Deallocator;)Lorg/bytedeco/javacpp/Pointer;

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public isNull()Z
    .locals 4

    .line 2
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    const-wide/16 v2, 0x0

    cmp-long p0, v0, v2

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public limit()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    return-wide v0
.end method

.method public limit(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">(J)TP;"
        }
    .end annotation

    .line 2
    iput-wide p1, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    return-object p0
.end method

.method public offsetAddress(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">(J)TP;"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 2
    .line 3
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    int-to-long v2, v2

    .line 8
    mul-long/2addr v2, p1

    .line 9
    add-long/2addr v2, v0

    .line 10
    iput-wide v2, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 11
    .line 12
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 13
    .line 14
    sub-long/2addr v0, p1

    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 22
    .line 23
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    .line 24
    .line 25
    sub-long/2addr v0, p1

    .line 26
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 27
    .line 28
    .line 29
    move-result-wide p1

    .line 30
    iput-wide p1, p0, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    .line 31
    .line 32
    return-object p0
.end method

.method public offsetof(Ljava/lang/String;)I
    .locals 1

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    .line 3
    const-class v0, Lorg/bytedeco/javacpp/Pointer;

    if-eq p0, v0, :cond_0

    .line 4
    invoke-static {p0, p1}, Lorg/bytedeco/javacpp/Loader;->offsetof(Ljava/lang/Class;Ljava/lang/String;)I

    move-result p0
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    :catch_0
    :cond_0
    const/4 p0, -0x1

    return p0
.end method

.method public position()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    return-wide v0
.end method

.method public position(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">(J)TP;"
        }
    .end annotation

    .line 2
    iput-wide p1, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    return-object p0
.end method

.method public put(Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/Pointer;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">(",
            "Lorg/bytedeco/javacpp/Pointer;",
            ")TP;"
        }
    .end annotation

    .line 1
    iget-wide v0, p1, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-lez v4, :cond_1

    .line 8
    .line 9
    iget-wide v4, p1, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 10
    .line 11
    cmp-long v0, v0, v4

    .line 12
    .line 13
    if-ltz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    new-instance v0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v1, "limit < position: ("

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-wide v1, p1, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, " < "

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-wide v1, p1, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 36
    .line 37
    const-string p1, ")"

    .line 38
    .line 39
    invoke-static {v1, v2, p1, v0}, LF9/k;->b(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p0

    .line 47
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    int-to-long v4, v1

    .line 56
    iget-wide v6, p1, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 57
    .line 58
    cmp-long v1, v6, v2

    .line 59
    .line 60
    if-gtz v1, :cond_2

    .line 61
    .line 62
    const-wide/16 v1, 0x1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    iget-wide v1, p1, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 66
    .line 67
    sub-long v1, v6, v1

    .line 68
    .line 69
    :goto_1
    mul-long/2addr v1, v4

    .line 70
    iget-wide v6, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 71
    .line 72
    int-to-long v8, v0

    .line 73
    mul-long/2addr v6, v8

    .line 74
    iput-wide v6, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 75
    .line 76
    iget-wide v6, p1, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 77
    .line 78
    mul-long/2addr v6, v4

    .line 79
    iput-wide v6, p1, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 80
    .line 81
    invoke-static {p0, p1, v1, v2}, Lorg/bytedeco/javacpp/Pointer;->memcpy(Lorg/bytedeco/javacpp/Pointer;Lorg/bytedeco/javacpp/Pointer;J)Lorg/bytedeco/javacpp/Pointer;

    .line 82
    .line 83
    .line 84
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 85
    .line 86
    div-long/2addr v0, v8

    .line 87
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 88
    .line 89
    iget-wide v0, p1, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 90
    .line 91
    div-long/2addr v0, v4

    .line 92
    iput-wide v0, p1, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 93
    .line 94
    return-object p0
.end method

.method public referenceCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 2
    .line 3
    check-cast p0, Lorg/bytedeco/javacpp/Pointer$ReferenceCounter;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lorg/bytedeco/javacpp/Pointer$ReferenceCounter;->count()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, -0x1

    .line 13
    return p0
.end method

.method public releaseReference()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 2
    .line 3
    check-cast v0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->release()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iput-object v1, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 15
    .line 16
    const-wide/16 v1, 0x0

    .line 17
    .line 18
    iput-wide v1, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 19
    .line 20
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->clear()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->remove()V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method public retainReference()Lorg/bytedeco/javacpp/Pointer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">()TP;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 2
    .line 3
    check-cast v0, Lorg/bytedeco/javacpp/Pointer$ReferenceCounter;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Lorg/bytedeco/javacpp/Pointer$ReferenceCounter;->retain()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-object p0
.end method

.method public setNull()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 4
    .line 5
    return-void
.end method

.method public sizeof()I
    .locals 2

    .line 2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    .line 3
    const-class v1, Lorg/bytedeco/javacpp/Pointer;

    if-eq v0, v1, :cond_1

    const-class v1, Lorg/bytedeco/javacpp/BytePointer;

    if-ne v0, v1, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    const-string v0, "sizeof"

    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/Pointer;->offsetof(Ljava/lang/String;)I

    move-result p0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, "[address=0x"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-wide v1, p0, Lorg/bytedeco/javacpp/Pointer;->address:J

    .line 23
    .line 24
    invoke-static {v1, v2}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v1, ",position="

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-wide v1, p0, Lorg/bytedeco/javacpp/Pointer;->position:J

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v1, ",limit="

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-wide v1, p0, Lorg/bytedeco/javacpp/Pointer;->limit:J

    .line 47
    .line 48
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v1, ",capacity="

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-wide v1, p0, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    .line 57
    .line 58
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v1, ",deallocator="

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    iget-object p0, p0, Lorg/bytedeco/javacpp/Pointer;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 67
    .line 68
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p0, "]"

    .line 72
    .line 73
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0
.end method

.method public zero()Lorg/bytedeco/javacpp/Pointer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">()TP;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/Pointer;->fill(I)Lorg/bytedeco/javacpp/Pointer;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method
