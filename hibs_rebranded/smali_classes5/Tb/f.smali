.class public abstract LTb/f;
.super Ljavax/servlet/http/HttpServlet;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljavax/servlet/http/HttpServlet;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public init(Ljavax/servlet/ServletConfig;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/servlet/ServletException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Ljavax/servlet/GenericServlet;->init(Ljavax/servlet/ServletConfig;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "jcifs.smb.client.soTimeout"

    .line 5
    .line 6
    const-string v1, "300000"

    .line 7
    .line 8
    invoke-static {v0, v1}, LPb/a;->o(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "jcifs.netbios.cachePolicy"

    .line 12
    .line 13
    const-string v1, "600"

    .line 14
    .line 15
    invoke-static {v0, v1}, LPb/a;->o(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, Ljavax/servlet/ServletConfig;->getInitParameterNames()Ljava/util/Enumeration;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Ljava/lang/String;

    .line 33
    .line 34
    const-string v2, "jcifs."

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    invoke-interface {p1, v1}, Ljavax/servlet/ServletConfig;->getInitParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-static {v1, v2}, LPb/a;->o(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const-string p1, "jcifs.smb.client.domain"

    .line 51
    .line 52
    invoke-static {p1}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, LTb/f;->a:Ljava/lang/String;

    .line 57
    .line 58
    const-string p1, "jcifs.http.domainController"

    .line 59
    .line 60
    invoke-static {p1}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, LTb/f;->b:Ljava/lang/String;

    .line 65
    .line 66
    if-nez p1, :cond_2

    .line 67
    .line 68
    iget-object p1, p0, LTb/f;->a:Ljava/lang/String;

    .line 69
    .line 70
    iput-object p1, p0, LTb/f;->b:Ljava/lang/String;

    .line 71
    .line 72
    const-string p1, "jcifs.http.loadBalance"

    .line 73
    .line 74
    const/4 v0, 0x1

    .line 75
    invoke-static {p1, v0}, LPb/a;->b(Ljava/lang/String;Z)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    iput-boolean p1, p0, LTb/f;->c:Z

    .line 80
    .line 81
    :cond_2
    const-string p1, "jcifs.http.enableBasic"

    .line 82
    .line 83
    invoke-static {p1}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    iput-boolean p1, p0, LTb/f;->d:Z

    .line 96
    .line 97
    const-string p1, "jcifs.http.insecureBasic"

    .line 98
    .line 99
    invoke-static {p1}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    iput-boolean p1, p0, LTb/f;->e:Z

    .line 112
    .line 113
    const-string p1, "jcifs.http.basicRealm"

    .line 114
    .line 115
    invoke-static {p1}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    iput-object p1, p0, LTb/f;->f:Ljava/lang/String;

    .line 120
    .line 121
    if-nez p1, :cond_3

    .line 122
    .line 123
    const-string p1, "jCIFS"

    .line 124
    .line 125
    iput-object p1, p0, LTb/f;->f:Ljava/lang/String;

    .line 126
    .line 127
    :cond_3
    return-void
.end method

.method public service(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/servlet/ServletException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-boolean v3, v0, LTb/f;->d:Z

    .line 8
    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v3, :cond_1

    .line 11
    .line 12
    iget-boolean v3, v0, LTb/f;->e:Z

    .line 13
    .line 14
    if-nez v3, :cond_0

    .line 15
    .line 16
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/ServletRequest;->isSecure()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    :cond_0
    const/4 v3, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v3, 0x0

    .line 25
    :goto_0
    const-string v6, "Authorization"

    .line 26
    .line 27
    invoke-interface {v1, v6}, Ljavax/servlet/http/HttpServletRequest;->getHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    const-string v8, "\""

    .line 32
    .line 33
    const-string v9, "Basic realm=\""

    .line 34
    .line 35
    const-string v10, "NTLM"

    .line 36
    .line 37
    const-string v11, "NtlmHttpAuth"

    .line 38
    .line 39
    const-string v12, "WWW-Authenticate"

    .line 40
    .line 41
    if-eqz v6, :cond_2

    .line 42
    .line 43
    const-string v13, "NTLM "

    .line 44
    .line 45
    invoke-virtual {v6, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v14

    .line 49
    if-nez v14, :cond_3

    .line 50
    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    const-string v14, "Basic "

    .line 54
    .line 55
    invoke-virtual {v6, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v14

    .line 59
    if-eqz v14, :cond_2

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    const/4 v4, 0x0

    .line 63
    goto/16 :goto_6

    .line 64
    .line 65
    :cond_3
    :goto_1
    iget-boolean v14, v0, LTb/f;->c:Z

    .line 66
    .line 67
    if-eqz v14, :cond_4

    .line 68
    .line 69
    new-instance v14, LPb/b;

    .line 70
    .line 71
    iget-object v15, v0, LTb/f;->b:Ljava/lang/String;

    .line 72
    .line 73
    const/16 v7, 0x1c

    .line 74
    .line 75
    const/4 v4, 0x0

    .line 76
    invoke-static {v15, v7, v4}, LVb/g;->o(Ljava/lang/String;ILjava/lang/String;)LVb/g;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-direct {v14, v4}, LPb/b;-><init>(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    iget-object v4, v0, LTb/f;->b:Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {v4, v5}, LPb/b;->e(Ljava/lang/String;Z)LPb/b;

    .line 87
    .line 88
    .line 89
    move-result-object v14

    .line 90
    :goto_2
    invoke-virtual {v6, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_5

    .line 95
    .line 96
    invoke-static {v14}, LXb/q0;->a(LPb/b;)[B

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-static {v1, v2, v4}, LTb/g;->a(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;[B)LXb/v;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    if-nez v4, :cond_b

    .line 105
    .line 106
    return-void

    .line 107
    :cond_5
    new-instance v4, Ljava/lang/String;

    .line 108
    .line 109
    const/4 v7, 0x6

    .line 110
    invoke-virtual {v6, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    invoke-static {v6}, LYb/a;->a(Ljava/lang/String;)[B

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    const-string v7, "US-ASCII"

    .line 119
    .line 120
    invoke-direct {v4, v6, v7}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 121
    .line 122
    .line 123
    const/16 v6, 0x3a

    .line 124
    .line 125
    invoke-virtual {v4, v6}, Ljava/lang/String;->indexOf(I)I

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    const/4 v7, -0x1

    .line 130
    if-eq v6, v7, :cond_6

    .line 131
    .line 132
    const/4 v13, 0x0

    .line 133
    invoke-virtual {v4, v13, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v15

    .line 137
    goto :goto_3

    .line 138
    :cond_6
    move-object v15, v4

    .line 139
    :goto_3
    if-eq v6, v7, :cond_7

    .line 140
    .line 141
    add-int/2addr v6, v5

    .line 142
    invoke-virtual {v4, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    goto :goto_4

    .line 147
    :cond_7
    const-string v4, ""

    .line 148
    .line 149
    :goto_4
    const/16 v6, 0x5c

    .line 150
    .line 151
    invoke-virtual {v15, v6}, Ljava/lang/String;->indexOf(I)I

    .line 152
    .line 153
    .line 154
    move-result v6

    .line 155
    if-ne v6, v7, :cond_8

    .line 156
    .line 157
    const/16 v6, 0x2f

    .line 158
    .line 159
    invoke-virtual {v15, v6}, Ljava/lang/String;->indexOf(I)I

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    :cond_8
    if-eq v6, v7, :cond_9

    .line 164
    .line 165
    const/4 v13, 0x0

    .line 166
    invoke-virtual {v15, v13, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v13

    .line 170
    goto :goto_5

    .line 171
    :cond_9
    iget-object v13, v0, LTb/f;->a:Ljava/lang/String;

    .line 172
    .line 173
    :goto_5
    if-eq v6, v7, :cond_a

    .line 174
    .line 175
    add-int/2addr v6, v5

    .line 176
    invoke-virtual {v15, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v15

    .line 180
    :cond_a
    new-instance v5, LXb/v;

    .line 181
    .line 182
    invoke-direct {v5, v13, v15, v4}, LXb/v;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    move-object v4, v5

    .line 186
    :cond_b
    :try_start_0
    invoke-static {v14, v4}, LXb/q0;->h(LPb/b;LXb/v;)V
    :try_end_0
    .catch LXb/A; {:try_start_0 .. :try_end_0} :catch_0

    .line 187
    .line 188
    .line 189
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getSession()Ljavax/servlet/http/HttpSession;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    invoke-interface {v3, v11, v4}, Ljavax/servlet/http/HttpSession;->setAttribute(Ljava/lang/String;Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    const-string v5, "ntlmdomain"

    .line 197
    .line 198
    invoke-virtual {v4}, LXb/v;->d()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v6

    .line 202
    invoke-interface {v3, v5, v6}, Ljavax/servlet/http/HttpSession;->setAttribute(Ljava/lang/String;Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    const-string v5, "ntlmuser"

    .line 206
    .line 207
    invoke-virtual {v4}, LXb/v;->p()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    invoke-interface {v3, v5, v4}, Ljavax/servlet/http/HttpSession;->setAttribute(Ljava/lang/String;Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    goto :goto_7

    .line 215
    :catch_0
    invoke-interface {v2, v12, v10}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    if-eqz v3, :cond_c

    .line 219
    .line 220
    new-instance v1, Ljava/lang/StringBuilder;

    .line 221
    .line 222
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    iget-object v3, v0, LTb/f;->f:Ljava/lang/String;

    .line 229
    .line 230
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    invoke-interface {v2, v12, v1}, Ljavax/servlet/http/HttpServletResponse;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    :cond_c
    const-string v1, "Connection"

    .line 244
    .line 245
    const-string v3, "close"

    .line 246
    .line 247
    invoke-interface {v2, v1, v3}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    const/16 v1, 0x191

    .line 251
    .line 252
    invoke-interface {v2, v1}, Ljavax/servlet/http/HttpServletResponse;->setStatus(I)V

    .line 253
    .line 254
    .line 255
    invoke-interface/range {p2 .. p2}, Ljavax/servlet/ServletResponse;->flushBuffer()V

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :goto_6
    invoke-interface {v1, v4}, Ljavax/servlet/http/HttpServletRequest;->getSession(Z)Ljavax/servlet/http/HttpSession;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    if-eqz v4, :cond_e

    .line 264
    .line 265
    invoke-interface {v4, v11}, Ljavax/servlet/http/HttpSession;->getAttribute(Ljava/lang/String;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    if-nez v4, :cond_d

    .line 270
    .line 271
    goto :goto_8

    .line 272
    :cond_d
    :goto_7
    invoke-super/range {p0 .. p2}, Ljavax/servlet/http/HttpServlet;->service(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;)V

    .line 273
    .line 274
    .line 275
    return-void

    .line 276
    :cond_e
    :goto_8
    invoke-interface {v2, v12, v10}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    if-eqz v3, :cond_f

    .line 280
    .line 281
    new-instance v1, Ljava/lang/StringBuilder;

    .line 282
    .line 283
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    iget-object v3, v0, LTb/f;->f:Ljava/lang/String;

    .line 290
    .line 291
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    invoke-interface {v2, v12, v1}, Ljavax/servlet/http/HttpServletResponse;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    :cond_f
    const/16 v1, 0x191

    .line 305
    .line 306
    invoke-interface {v2, v1}, Ljavax/servlet/http/HttpServletResponse;->setStatus(I)V

    .line 307
    .line 308
    .line 309
    invoke-interface/range {p2 .. p2}, Ljavax/servlet/ServletResponse;->flushBuffer()V

    .line 310
    .line 311
    .line 312
    return-void
.end method
