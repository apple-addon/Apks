.class public abstract Ljb/f;
.super Ljavax/servlet/http/HttpServlet;
.source "SourceFile"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x410ac0aa31e2a795L


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Ljava/lang/String;

.field public g:Ldb/d;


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

.method private a()Ldb/d;
    .locals 1

    .line 1
    iget-object v0, p0, Ljb/f;->g:Ldb/d;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public init(Ljavax/servlet/ServletConfig;)V
    .locals 4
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
    new-instance v0, Ljava/util/Properties;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/Properties;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->getProperties()Ljava/util/Properties;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/Properties;->putAll(Ljava/util/Map;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "jcifs.smb.client.soTimeout"

    .line 17
    .line 18
    const-string v2, "300000"

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    const-string v1, "jcifs.netbios.cachePolicy"

    .line 24
    .line 25
    const-string v2, "600"

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    invoke-interface {p1}, Ljavax/servlet/ServletConfig;->getInitParameterNames()Ljava/util/Enumeration;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Ljava/lang/String;

    .line 45
    .line 46
    const-string v3, "jcifs."

    .line 47
    .line 48
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_0

    .line 53
    .line 54
    invoke-interface {p1, v2}, Ljavax/servlet/ServletConfig;->getInitParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v0, v2, v3}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    :try_start_0
    const-string p1, "jcifs.smb.client.domain"

    .line 63
    .line 64
    invoke-virtual {v0, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Ljb/f;->a:Ljava/lang/String;

    .line 69
    .line 70
    const-string p1, "jcifs.http.domainController"

    .line 71
    .line 72
    invoke-virtual {v0, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput-object p1, p0, Ljb/f;->b:Ljava/lang/String;

    .line 77
    .line 78
    if-nez p1, :cond_2

    .line 79
    .line 80
    iget-object p1, p0, Ljb/f;->a:Ljava/lang/String;

    .line 81
    .line 82
    iput-object p1, p0, Ljb/f;->b:Ljava/lang/String;

    .line 83
    .line 84
    const-string p1, "jcifs.http.loadBalance"

    .line 85
    .line 86
    const/4 v1, 0x1

    .line 87
    invoke-static {v0, p1, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    iput-boolean p1, p0, Ljb/f;->c:Z

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :catch_0
    move-exception p1

    .line 95
    goto :goto_2

    .line 96
    :cond_2
    :goto_1
    const-string p1, "jcifs.http.enableBasic"

    .line 97
    .line 98
    invoke-virtual {v0, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    iput-boolean p1, p0, Ljb/f;->d:Z

    .line 111
    .line 112
    const-string p1, "jcifs.http.insecureBasic"

    .line 113
    .line 114
    invoke-virtual {v0, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    iput-boolean p1, p0, Ljb/f;->e:Z

    .line 127
    .line 128
    const-string p1, "jcifs.http.basicRealm"

    .line 129
    .line 130
    invoke-virtual {v0, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    iput-object p1, p0, Ljb/f;->f:Ljava/lang/String;

    .line 135
    .line 136
    if-nez p1, :cond_3

    .line 137
    .line 138
    const-string p1, "jCIFS"

    .line 139
    .line 140
    iput-object p1, p0, Ljb/f;->f:Ljava/lang/String;

    .line 141
    .line 142
    :cond_3
    new-instance p1, Lfb/b;

    .line 143
    .line 144
    new-instance v1, Leb/c;

    .line 145
    .line 146
    invoke-direct {v1, v0}, Leb/c;-><init>(Ljava/util/Properties;)V

    .line 147
    .line 148
    .line 149
    invoke-direct {p1, v1}, Lfb/b;-><init>(Ldb/i;)V

    .line 150
    .line 151
    .line 152
    iput-object p1, p0, Ljb/f;->g:Ldb/d;
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 153
    .line 154
    return-void

    .line 155
    :goto_2
    new-instance v0, Ljavax/servlet/ServletException;

    .line 156
    .line 157
    const-string v1, "Failed to initialize config"

    .line 158
    .line 159
    invoke-direct {v0, v1, p1}, Ljavax/servlet/ServletException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 160
    .line 161
    .line 162
    throw v0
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
    iget-boolean v3, v0, Ljb/f;->d:Z

    .line 8
    .line 9
    if-eqz v3, :cond_1

    .line 10
    .line 11
    iget-boolean v3, v0, Ljb/f;->e:Z

    .line 12
    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/ServletRequest;->isSecure()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    :cond_0
    const/4 v3, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v3, 0x0

    .line 24
    :goto_0
    const-string v6, "Authorization"

    .line 25
    .line 26
    invoke-interface {v1, v6}, Ljavax/servlet/http/HttpServletRequest;->getHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    const-string v8, "\""

    .line 31
    .line 32
    const-string v9, "Basic realm=\""

    .line 33
    .line 34
    const-string v10, "NTLM"

    .line 35
    .line 36
    const-string v11, "NtlmHttpAuth"

    .line 37
    .line 38
    const-string v12, "WWW-Authenticate"

    .line 39
    .line 40
    if-eqz v6, :cond_2

    .line 41
    .line 42
    const-string v13, "NTLM "

    .line 43
    .line 44
    invoke-virtual {v6, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v14

    .line 48
    if-nez v14, :cond_3

    .line 49
    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    const-string v14, "Basic "

    .line 53
    .line 54
    invoke-virtual {v6, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v14

    .line 58
    if-eqz v14, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    const/4 v4, 0x0

    .line 62
    goto/16 :goto_6

    .line 63
    .line 64
    :cond_3
    :goto_1
    iget-boolean v14, v0, Ljb/f;->c:Z

    .line 65
    .line 66
    if-eqz v14, :cond_4

    .line 67
    .line 68
    new-instance v14, LGb/n;

    .line 69
    .line 70
    invoke-direct/range {p0 .. p0}, Ljb/f;->a()Ldb/d;

    .line 71
    .line 72
    .line 73
    move-result-object v15

    .line 74
    invoke-interface {v15}, Ldb/d;->g()Ldb/r;

    .line 75
    .line 76
    .line 77
    move-result-object v15

    .line 78
    iget-object v7, v0, Ljb/f;->b:Ljava/lang/String;

    .line 79
    .line 80
    const/16 v4, 0x1c

    .line 81
    .line 82
    const/4 v5, 0x0

    .line 83
    invoke-interface {v15, v7, v4, v5}, Ldb/r;->b(Ljava/lang/String;ILjava/lang/String;)Ldb/s;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-direct {v14, v4}, LGb/n;-><init>(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_4
    invoke-direct/range {p0 .. p0}, Ljb/f;->a()Ldb/d;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-interface {v4}, Ldb/d;->g()Ldb/r;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    iget-object v5, v0, Ljb/f;->b:Ljava/lang/String;

    .line 100
    .line 101
    const/4 v7, 0x1

    .line 102
    invoke-interface {v4, v5, v7}, Ldb/r;->i(Ljava/lang/String;Z)Ldb/b;

    .line 103
    .line 104
    .line 105
    move-result-object v14

    .line 106
    :goto_2
    invoke-virtual {v6, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    if-eqz v4, :cond_5

    .line 111
    .line 112
    invoke-direct/range {p0 .. p0}, Ljb/f;->a()Ldb/d;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-interface {v4}, Ldb/d;->j()Ldb/J;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-direct/range {p0 .. p0}, Ljb/f;->a()Ldb/d;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    invoke-interface {v4, v5, v14}, Ldb/J;->c(Ldb/d;Ldb/b;)[B

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    invoke-direct/range {p0 .. p0}, Ljb/f;->a()Ldb/d;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-static {v5, v1, v2, v4}, Ljb/g;->a(Ldb/d;Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;[B)LLb/y;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    if-nez v4, :cond_b

    .line 137
    .line 138
    return-void

    .line 139
    :cond_5
    new-instance v4, Ljava/lang/String;

    .line 140
    .line 141
    const/4 v5, 0x6

    .line 142
    invoke-virtual {v6, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    invoke-static {v5}, Lorg/bouncycastle/util/encoders/Base64;->decode(Ljava/lang/String;)[B

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    const-string v6, "US-ASCII"

    .line 151
    .line 152
    invoke-direct {v4, v5, v6}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 153
    .line 154
    .line 155
    const/16 v5, 0x3a

    .line 156
    .line 157
    invoke-virtual {v4, v5}, Ljava/lang/String;->indexOf(I)I

    .line 158
    .line 159
    .line 160
    move-result v5

    .line 161
    const/4 v6, -0x1

    .line 162
    if-eq v5, v6, :cond_6

    .line 163
    .line 164
    const/4 v7, 0x0

    .line 165
    invoke-virtual {v4, v7, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v13

    .line 169
    goto :goto_3

    .line 170
    :cond_6
    move-object v13, v4

    .line 171
    :goto_3
    if-eq v5, v6, :cond_7

    .line 172
    .line 173
    const/4 v7, 0x1

    .line 174
    add-int/2addr v5, v7

    .line 175
    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    goto :goto_4

    .line 180
    :cond_7
    const-string v4, ""

    .line 181
    .line 182
    :goto_4
    const/16 v5, 0x5c

    .line 183
    .line 184
    invoke-virtual {v13, v5}, Ljava/lang/String;->indexOf(I)I

    .line 185
    .line 186
    .line 187
    move-result v5

    .line 188
    if-ne v5, v6, :cond_8

    .line 189
    .line 190
    const/16 v5, 0x2f

    .line 191
    .line 192
    invoke-virtual {v13, v5}, Ljava/lang/String;->indexOf(I)I

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    :cond_8
    if-eq v5, v6, :cond_9

    .line 197
    .line 198
    const/4 v7, 0x0

    .line 199
    invoke-virtual {v13, v7, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v7

    .line 203
    goto :goto_5

    .line 204
    :cond_9
    iget-object v7, v0, Ljb/f;->a:Ljava/lang/String;

    .line 205
    .line 206
    :goto_5
    if-eq v5, v6, :cond_a

    .line 207
    .line 208
    const/4 v6, 0x1

    .line 209
    add-int/2addr v5, v6

    .line 210
    invoke-virtual {v13, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v13

    .line 214
    :cond_a
    new-instance v5, LLb/y;

    .line 215
    .line 216
    invoke-direct/range {p0 .. p0}, Ljb/f;->a()Ldb/d;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    invoke-direct {v5, v6, v7, v13, v4}, LLb/y;-><init>(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    move-object v4, v5

    .line 224
    :cond_b
    :try_start_0
    invoke-direct/range {p0 .. p0}, Ljb/f;->a()Ldb/d;

    .line 225
    .line 226
    .line 227
    move-result-object v5

    .line 228
    invoke-interface {v5}, Ldb/d;->j()Ldb/J;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    invoke-direct/range {p0 .. p0}, Ljb/f;->a()Ldb/d;

    .line 233
    .line 234
    .line 235
    move-result-object v6

    .line 236
    invoke-interface {v5, v6, v14}, Ldb/J;->b(Ldb/d;Ldb/b;)V
    :try_end_0
    .catch LLb/K; {:try_start_0 .. :try_end_0} :catch_0

    .line 237
    .line 238
    .line 239
    invoke-interface/range {p1 .. p1}, Ljavax/servlet/http/HttpServletRequest;->getSession()Ljavax/servlet/http/HttpSession;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    invoke-interface {v3, v11, v4}, Ljavax/servlet/http/HttpSession;->setAttribute(Ljava/lang/String;Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    const-string v5, "ntlmdomain"

    .line 247
    .line 248
    invoke-virtual {v4}, LLb/z;->b()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v6

    .line 252
    invoke-interface {v3, v5, v6}, Ljavax/servlet/http/HttpSession;->setAttribute(Ljava/lang/String;Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    const-string v5, "ntlmuser"

    .line 256
    .line 257
    invoke-virtual {v4}, LLb/z;->o()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    invoke-interface {v3, v5, v4}, Ljavax/servlet/http/HttpSession;->setAttribute(Ljava/lang/String;Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    goto :goto_7

    .line 265
    :catch_0
    nop

    .line 266
    invoke-interface {v2, v12, v10}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    if-eqz v3, :cond_c

    .line 270
    .line 271
    new-instance v1, Ljava/lang/StringBuilder;

    .line 272
    .line 273
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    iget-object v3, v0, Ljb/f;->f:Ljava/lang/String;

    .line 280
    .line 281
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    invoke-interface {v2, v12, v1}, Ljavax/servlet/http/HttpServletResponse;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    :cond_c
    const-string v1, "Connection"

    .line 295
    .line 296
    const-string v3, "close"

    .line 297
    .line 298
    invoke-interface {v2, v1, v3}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    const/16 v1, 0x191

    .line 302
    .line 303
    invoke-interface {v2, v1}, Ljavax/servlet/http/HttpServletResponse;->setStatus(I)V

    .line 304
    .line 305
    .line 306
    invoke-interface/range {p2 .. p2}, Ljavax/servlet/ServletResponse;->flushBuffer()V

    .line 307
    .line 308
    .line 309
    return-void

    .line 310
    :goto_6
    invoke-interface {v1, v4}, Ljavax/servlet/http/HttpServletRequest;->getSession(Z)Ljavax/servlet/http/HttpSession;

    .line 311
    .line 312
    .line 313
    move-result-object v4

    .line 314
    if-eqz v4, :cond_e

    .line 315
    .line 316
    invoke-interface {v4, v11}, Ljavax/servlet/http/HttpSession;->getAttribute(Ljava/lang/String;)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    if-nez v4, :cond_d

    .line 321
    .line 322
    goto :goto_8

    .line 323
    :cond_d
    :goto_7
    invoke-super/range {p0 .. p2}, Ljavax/servlet/http/HttpServlet;->service(Ljavax/servlet/http/HttpServletRequest;Ljavax/servlet/http/HttpServletResponse;)V

    .line 324
    .line 325
    .line 326
    return-void

    .line 327
    :cond_e
    :goto_8
    invoke-interface {v2, v12, v10}, Ljavax/servlet/http/HttpServletResponse;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    if-eqz v3, :cond_f

    .line 331
    .line 332
    new-instance v1, Ljava/lang/StringBuilder;

    .line 333
    .line 334
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    iget-object v3, v0, Ljb/f;->f:Ljava/lang/String;

    .line 341
    .line 342
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v1

    .line 352
    invoke-interface {v2, v12, v1}, Ljavax/servlet/http/HttpServletResponse;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    :cond_f
    const/16 v1, 0x191

    .line 356
    .line 357
    invoke-interface {v2, v1}, Ljavax/servlet/http/HttpServletResponse;->setStatus(I)V

    .line 358
    .line 359
    .line 360
    invoke-interface/range {p2 .. p2}, Ljavax/servlet/ServletResponse;->flushBuffer()V

    .line 361
    .line 362
    .line 363
    return-void
.end method
