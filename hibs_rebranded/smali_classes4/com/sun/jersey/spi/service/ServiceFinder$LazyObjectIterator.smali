.class final Lcom/sun/jersey/spi/service/ServiceFinder$LazyObjectIterator;
.super Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/spi/service/ServiceFinder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "LazyObjectIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator<",
        "TT;>;",
        "Ljava/util/Iterator<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private t:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;Z)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/String;",
            "Ljava/lang/ClassLoader;",
            "Z)V"
        }
    .end annotation

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    .line 2
    invoke-direct/range {v0 .. v5}, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;ZLcom/sun/jersey/spi/service/ServiceFinder$1;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;ZLcom/sun/jersey/spi/service/ServiceFinder$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/sun/jersey/spi/service/ServiceFinder$LazyObjectIterator;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;Z)V

    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/spi/service/ServiceConfigurationError;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->setConfigs()V

    .line 8
    .line 9
    .line 10
    :goto_0
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 11
    .line 12
    if-nez v0, :cond_a

    .line 13
    .line 14
    :goto_1
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->pending:Ljava/util/Iterator;

    .line 15
    .line 16
    if-eqz v0, :cond_8

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    goto/16 :goto_6

    .line 25
    .line 26
    :cond_1
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->pending:Ljava/util/Iterator;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/String;

    .line 33
    .line 34
    iput-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    :try_start_0
    iget-object v3, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    .line 38
    .line 39
    iget-object v4, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->loader:Ljava/lang/ClassLoader;

    .line 40
    .line 41
    invoke-static {v0, v4}, Lcom/sun/jersey/core/reflection/ReflectionHelper;->classForNameWithException(Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v3, v0}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$LazyObjectIterator;->t:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/ClassFormatError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catch_0
    move-exception v0

    .line 57
    goto :goto_2

    .line 58
    :catch_1
    move-exception v0

    .line 59
    goto :goto_3

    .line 60
    :catch_2
    move-exception v0

    .line 61
    goto :goto_4

    .line 62
    :catch_3
    nop

    .line 63
    goto/16 :goto_5

    .line 64
    .line 65
    :goto_2
    iget-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->serviceName:Ljava/lang/String;

    .line 66
    .line 67
    iget-object v3, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 68
    .line 69
    iget-object v4, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-static {v3, v4, v5}, Lcom/sun/jersey/impl/SpiMessages;->PROVIDER_COULD_NOT_BE_CREATED(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-static {v2, v3, v0}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$800(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :goto_3
    iget-boolean v3, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->ignoreOnClassNotFound:Z

    .line 84
    .line 85
    if-eqz v3, :cond_3

    .line 86
    .line 87
    invoke-static {}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$600()Ljava/util/logging/Logger;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    sget-object v4, Ljava/util/logging/Level;->CONFIG:Ljava/util/logging/Level;

    .line 92
    .line 93
    invoke-virtual {v3, v4}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-eqz v3, :cond_2

    .line 98
    .line 99
    invoke-static {}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$600()Ljava/util/logging/Logger;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iget-object v5, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v6, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    .line 110
    .line 111
    invoke-static {v0, v5, v6}, Lcom/sun/jersey/impl/SpiMessages;->DEPENDENT_CLASS_OF_PROVIDER_FORMAT_ERROR(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v3, v4, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_2
    iput-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_3
    iget-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->serviceName:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    iget-object v4, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 128
    .line 129
    iget-object v5, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    .line 130
    .line 131
    invoke-static {v3, v4, v5}, Lcom/sun/jersey/impl/SpiMessages;->DEPENDENT_CLASS_OF_PROVIDER_FORMAT_ERROR(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    invoke-static {v2, v3, v0}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$800(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 136
    .line 137
    .line 138
    goto/16 :goto_0

    .line 139
    .line 140
    :goto_4
    iget-boolean v3, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->ignoreOnClassNotFound:Z

    .line 141
    .line 142
    if-eqz v3, :cond_5

    .line 143
    .line 144
    invoke-static {}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$600()Ljava/util/logging/Logger;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    sget-object v4, Ljava/util/logging/Level;->CONFIG:Ljava/util/logging/Level;

    .line 149
    .line 150
    invoke-virtual {v3, v4}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-eqz v3, :cond_4

    .line 155
    .line 156
    invoke-static {}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$600()Ljava/util/logging/Logger;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    iget-object v5, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 165
    .line 166
    iget-object v6, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    .line 167
    .line 168
    invoke-static {v0, v5, v6}, Lcom/sun/jersey/impl/SpiMessages;->DEPENDENT_CLASS_OF_PROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v3, v4, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    :cond_4
    iput-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 176
    .line 177
    goto/16 :goto_0

    .line 178
    .line 179
    :cond_5
    iget-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->serviceName:Ljava/lang/String;

    .line 180
    .line 181
    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    iget-object v4, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 186
    .line 187
    iget-object v5, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    .line 188
    .line 189
    invoke-static {v3, v4, v5}, Lcom/sun/jersey/impl/SpiMessages;->DEPENDENT_CLASS_OF_PROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    invoke-static {v2, v3, v0}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$800(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 194
    .line 195
    .line 196
    goto/16 :goto_0

    .line 197
    .line 198
    :goto_5
    iget-boolean v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->ignoreOnClassNotFound:Z

    .line 199
    .line 200
    if-eqz v0, :cond_7

    .line 201
    .line 202
    invoke-static {}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$600()Ljava/util/logging/Logger;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    sget-object v3, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 207
    .line 208
    invoke-virtual {v0, v3}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-eqz v0, :cond_6

    .line 213
    .line 214
    invoke-static {}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$600()Ljava/util/logging/Logger;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    iget-object v4, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 219
    .line 220
    iget-object v5, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    .line 221
    .line 222
    invoke-static {v4, v5}, Lcom/sun/jersey/impl/SpiMessages;->PROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    invoke-virtual {v0, v3, v4}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    :cond_6
    iput-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 230
    .line 231
    goto/16 :goto_0

    .line 232
    .line 233
    :cond_7
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->serviceName:Ljava/lang/String;

    .line 234
    .line 235
    iget-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 236
    .line 237
    iget-object v3, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    .line 238
    .line 239
    invoke-static {v2, v3}, Lcom/sun/jersey/impl/SpiMessages;->PROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    invoke-static {v0, v2}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$400(Ljava/lang/String;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    goto/16 :goto_0

    .line 247
    .line 248
    :cond_8
    :goto_6
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->configs:Ljava/util/Enumeration;

    .line 249
    .line 250
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-nez v0, :cond_9

    .line 255
    .line 256
    const/4 v0, 0x0

    .line 257
    return v0

    .line 258
    :cond_9
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->serviceName:Ljava/lang/String;

    .line 259
    .line 260
    iget-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->configs:Ljava/util/Enumeration;

    .line 261
    .line 262
    invoke-interface {v2}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    check-cast v2, Ljava/net/URL;

    .line 267
    .line 268
    iget-object v3, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->returned:Ljava/util/Set;

    .line 269
    .line 270
    invoke-static {v0, v2, v3}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$500(Ljava/lang/String;Ljava/net/URL;Ljava/util/Set;)Ljava/util/Iterator;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    iput-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->pending:Ljava/util/Iterator;

    .line 275
    .line 276
    goto/16 :goto_1

    .line 277
    .line 278
    :cond_a
    return v1
.end method

.method public next()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/spi/service/ServiceFinder$LazyObjectIterator;->hasNext()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$LazyObjectIterator;->t:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 16
    .line 17
    .line 18
    throw v0
.end method
