.class public LM5/d;
.super Ljava/lang/Object;
.source "SourceFile"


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

.method public static a(Ljava/lang/String;)LM5/g;
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, LM5/g;

    .line 7
    .line 8
    invoke-direct {p0}, LM5/g;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v1, "id"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iput-object v1, p0, LM5/g;->a:Ljava/lang/String;

    .line 18
    .line 19
    const-string v1, "name"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iput-object v1, p0, LM5/g;->b:Ljava/lang/String;

    .line 26
    .line 27
    const-string v1, "type"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, p0, LM5/g;->c:Ljava/lang/String;

    .line 34
    .line 35
    const-string v1, "version"

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iput-object v1, p0, LM5/g;->d:Ljava/lang/String;

    .line 42
    .line 43
    const-string v1, "author"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iput-object v1, p0, LM5/g;->e:Ljava/lang/String;

    .line 50
    .line 51
    const-string v1, "search"

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v1, :cond_0

    .line 58
    .line 59
    invoke-static {v1}, LM5/d;->b(Lorg/json/JSONObject;)LM5/g$b;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iput-object v1, p0, LM5/g;->f:LM5/g$b;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catch_0
    move-exception p0

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    :goto_0
    const-string v1, "detail"

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    invoke-static {v0}, LM5/d;->b(Lorg/json/JSONObject;)LM5/g$b;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iput-object v0, p0, LM5/g;->g:LM5/g$b;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    .line 82
    :cond_1
    return-object p0

    .line 83
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 84
    .line 85
    .line 86
    const/4 p0, 0x0

    .line 87
    return-object p0
.end method

.method public static b(Lorg/json/JSONObject;)LM5/g$b;
    .locals 6

    .line 1
    new-instance v0, LM5/g$b;

    .line 2
    .line 3
    invoke-direct {v0}, LM5/g$b;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "url"

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, v0, LM5/g$b;->a:Ljava/lang/String;

    .line 13
    .line 14
    const-string v1, "method"

    .line 15
    .line 16
    const-string v2, "GET"

    .line 17
    .line 18
    invoke-virtual {p0, v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iput-object v1, v0, LM5/g$b;->b:Ljava/lang/String;

    .line 23
    .line 24
    const-string v1, "body"

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iput-object v1, v0, LM5/g$b;->c:Ljava/lang/String;

    .line 31
    .line 32
    const-string v1, "headers"

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    new-instance v2, Ljava/util/HashMap;

    .line 41
    .line 42
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v2, v0, LM5/g$b;->d:Ljava/util/Map;

    .line 46
    .line 47
    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_0

    .line 56
    .line 57
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Ljava/lang/String;

    .line 62
    .line 63
    iget-object v4, v0, LM5/g$b;->d:Ljava/util/Map;

    .line 64
    .line 65
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    invoke-interface {v4, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    const-string v1, "parser"

    .line 74
    .line 75
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-eqz p0, :cond_2

    .line 80
    .line 81
    new-instance v1, LM5/g$a;

    .line 82
    .line 83
    invoke-direct {v1}, LM5/g$a;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object v1, v0, LM5/g$b;->e:LM5/g$a;

    .line 87
    .line 88
    const-string v2, "type"

    .line 89
    .line 90
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    iput-object v2, v1, LM5/g$a;->a:Ljava/lang/String;

    .line 95
    .line 96
    iget-object v1, v0, LM5/g$b;->e:LM5/g$a;

    .line 97
    .line 98
    const-string v2, "listPath"

    .line 99
    .line 100
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    iput-object v2, v1, LM5/g$a;->b:Ljava/lang/String;

    .line 105
    .line 106
    iget-object v1, v0, LM5/g$b;->e:LM5/g$a;

    .line 107
    .line 108
    const-string v2, "urlPath"

    .line 109
    .line 110
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    iput-object v2, v1, LM5/g$a;->c:Ljava/lang/String;

    .line 115
    .line 116
    iget-object v1, v0, LM5/g$b;->e:LM5/g$a;

    .line 117
    .line 118
    const-string v2, "regex"

    .line 119
    .line 120
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    iput-object v2, v1, LM5/g$a;->d:Ljava/lang/String;

    .line 125
    .line 126
    iget-object v1, v0, LM5/g$b;->e:LM5/g$a;

    .line 127
    .line 128
    const-string v2, "groupIndex"

    .line 129
    .line 130
    const/4 v3, 0x1

    .line 131
    invoke-virtual {p0, v2, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    iput v2, v1, LM5/g$a;->e:I

    .line 136
    .line 137
    iget-object v1, v0, LM5/g$b;->e:LM5/g$a;

    .line 138
    .line 139
    const-string v2, "decode"

    .line 140
    .line 141
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    iput-object v2, v1, LM5/g$a;->h:Ljava/lang/String;

    .line 146
    .line 147
    iget-object v1, v0, LM5/g$b;->e:LM5/g$a;

    .line 148
    .line 149
    const-string v2, "resultTemplate"

    .line 150
    .line 151
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    iput-object v2, v1, LM5/g$a;->i:Ljava/lang/String;

    .line 156
    .line 157
    iget-object v1, v0, LM5/g$b;->e:LM5/g$a;

    .line 158
    .line 159
    const-string v2, "replaceOld"

    .line 160
    .line 161
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    iput-object v2, v1, LM5/g$a;->j:Ljava/lang/String;

    .line 166
    .line 167
    iget-object v1, v0, LM5/g$b;->e:LM5/g$a;

    .line 168
    .line 169
    const-string v2, "replaceNew"

    .line 170
    .line 171
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    iput-object v2, v1, LM5/g$a;->k:Ljava/lang/String;

    .line 176
    .line 177
    iget-object v1, v0, LM5/g$b;->e:LM5/g$a;

    .line 178
    .line 179
    const-string v2, "prefix"

    .line 180
    .line 181
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    iput-object v2, v1, LM5/g$a;->l:Ljava/lang/String;

    .line 186
    .line 187
    iget-object v1, v0, LM5/g$b;->e:LM5/g$a;

    .line 188
    .line 189
    const-string v2, "suffix"

    .line 190
    .line 191
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    iput-object v2, v1, LM5/g$a;->m:Ljava/lang/String;

    .line 196
    .line 197
    const-string v1, "extraPaths"

    .line 198
    .line 199
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    if-eqz v1, :cond_1

    .line 204
    .line 205
    iget-object v2, v0, LM5/g$b;->e:LM5/g$a;

    .line 206
    .line 207
    new-instance v3, Ljava/util/HashMap;

    .line 208
    .line 209
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 210
    .line 211
    .line 212
    iput-object v3, v2, LM5/g$a;->f:Ljava/util/Map;

    .line 213
    .line 214
    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 219
    .line 220
    .line 221
    move-result v3

    .line 222
    if-eqz v3, :cond_1

    .line 223
    .line 224
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    check-cast v3, Ljava/lang/String;

    .line 229
    .line 230
    iget-object v4, v0, LM5/g$b;->e:LM5/g$a;

    .line 231
    .line 232
    iget-object v4, v4, LM5/g$a;->f:Ljava/util/Map;

    .line 233
    .line 234
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    invoke-interface {v4, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    goto :goto_1

    .line 242
    :cond_1
    const-string v1, "extraRegexGroups"

    .line 243
    .line 244
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    if-eqz p0, :cond_2

    .line 249
    .line 250
    iget-object v1, v0, LM5/g$b;->e:LM5/g$a;

    .line 251
    .line 252
    new-instance v2, Ljava/util/HashMap;

    .line 253
    .line 254
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 255
    .line 256
    .line 257
    iput-object v2, v1, LM5/g$a;->g:Ljava/util/Map;

    .line 258
    .line 259
    invoke-virtual {p0}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 264
    .line 265
    .line 266
    move-result v2

    .line 267
    if-eqz v2, :cond_2

    .line 268
    .line 269
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    check-cast v2, Ljava/lang/String;

    .line 274
    .line 275
    iget-object v3, v0, LM5/g$b;->e:LM5/g$a;

    .line 276
    .line 277
    iget-object v3, v3, LM5/g$a;->g:Ljava/util/Map;

    .line 278
    .line 279
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 280
    .line 281
    .line 282
    move-result v4

    .line 283
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 284
    .line 285
    .line 286
    move-result-object v4

    .line 287
    invoke-interface {v3, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    goto :goto_2

    .line 291
    :cond_2
    return-object v0
.end method
