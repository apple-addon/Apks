.class public final LC3/r;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC3/r$a;,
        LC3/r$b;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:[LC3/r$a;

.field public final c:[LC3/r$b;

.field public final d:Ljava/util/HashMap;

.field public final e:Ljava/util/HashMap;


# direct methods
.method public constructor <init>()V
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LC3/s$a;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroid/opengl/GLES20;->glCreateProgram()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, LC3/r;->a:I

    .line 9
    .line 10
    invoke-static {}, LC3/s;->a()V

    .line 11
    .line 12
    .line 13
    const v1, 0x8b31

    .line 14
    .line 15
    .line 16
    const-string v2, "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n"

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, LC3/r;->a(IILjava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v1, 0x8b30

    .line 22
    .line 23
    .line 24
    const-string v2, "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n"

    .line 25
    .line 26
    invoke-static {v0, v1, v2}, LC3/r;->a(IILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, Landroid/opengl/GLES20;->glLinkProgram(I)V

    .line 30
    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    filled-new-array {v1}, [I

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const v3, 0x8b82

    .line 38
    .line 39
    .line 40
    invoke-static {v0, v3, v2, v1}, Landroid/opengl/GLES20;->glGetProgramiv(II[II)V

    .line 41
    .line 42
    .line 43
    aget v2, v2, v1

    .line 44
    .line 45
    const/4 v3, 0x1

    .line 46
    if-ne v2, v3, :cond_0

    .line 47
    .line 48
    move v2, v3

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    move v2, v1

    .line 51
    :goto_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string v5, "Unable to link shader program: \n"

    .line 54
    .line 55
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v0}, Landroid/opengl/GLES20;->glGetProgramInfoLog(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-static {v4, v2}, LC3/s;->b(Ljava/lang/String;Z)V

    .line 70
    .line 71
    .line 72
    invoke-static {v0}, Landroid/opengl/GLES20;->glUseProgram(I)V

    .line 73
    .line 74
    .line 75
    new-instance v2, Ljava/util/HashMap;

    .line 76
    .line 77
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object v2, p0, LC3/r;->d:Ljava/util/HashMap;

    .line 81
    .line 82
    new-array v2, v3, [I

    .line 83
    .line 84
    const v4, 0x8b89

    .line 85
    .line 86
    .line 87
    invoke-static {v0, v4, v2, v1}, Landroid/opengl/GLES20;->glGetProgramiv(II[II)V

    .line 88
    .line 89
    .line 90
    aget v0, v2, v1

    .line 91
    .line 92
    new-array v0, v0, [LC3/r$a;

    .line 93
    .line 94
    iput-object v0, p0, LC3/r;->b:[LC3/r$a;

    .line 95
    .line 96
    move v5, v1

    .line 97
    :goto_1
    aget v0, v2, v1

    .line 98
    .line 99
    if-ge v5, v0, :cond_3

    .line 100
    .line 101
    iget v4, p0, LC3/r;->a:I

    .line 102
    .line 103
    new-array v0, v3, [I

    .line 104
    .line 105
    const v6, 0x8b8a

    .line 106
    .line 107
    .line 108
    invoke-static {v4, v6, v0, v1}, Landroid/opengl/GLES20;->glGetProgramiv(II[II)V

    .line 109
    .line 110
    .line 111
    aget v6, v0, v1

    .line 112
    .line 113
    new-array v13, v6, [B

    .line 114
    .line 115
    new-array v7, v3, [I

    .line 116
    .line 117
    new-array v9, v3, [I

    .line 118
    .line 119
    new-array v11, v3, [I

    .line 120
    .line 121
    const/4 v12, 0x0

    .line 122
    const/4 v14, 0x0

    .line 123
    const/4 v8, 0x0

    .line 124
    const/4 v10, 0x0

    .line 125
    invoke-static/range {v4 .. v14}, Landroid/opengl/GLES20;->glGetActiveAttrib(III[II[II[II[BI)V

    .line 126
    .line 127
    .line 128
    new-instance v0, Ljava/lang/String;

    .line 129
    .line 130
    move v7, v1

    .line 131
    :goto_2
    if-ge v7, v6, :cond_2

    .line 132
    .line 133
    aget-byte v8, v13, v7

    .line 134
    .line 135
    if-nez v8, :cond_1

    .line 136
    .line 137
    move v6, v7

    .line 138
    goto :goto_3

    .line 139
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_2
    :goto_3
    invoke-direct {v0, v13, v1, v6}, Ljava/lang/String;-><init>([BII)V

    .line 143
    .line 144
    .line 145
    invoke-static {v4, v0}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    .line 146
    .line 147
    .line 148
    new-instance v4, LC3/r$a;

    .line 149
    .line 150
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 151
    .line 152
    .line 153
    iget-object v6, p0, LC3/r;->b:[LC3/r$a;

    .line 154
    .line 155
    aput-object v4, v6, v5

    .line 156
    .line 157
    iget-object v6, p0, LC3/r;->d:Ljava/util/HashMap;

    .line 158
    .line 159
    invoke-virtual {v6, v0, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    add-int/lit8 v5, v5, 0x1

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_3
    new-instance v0, Ljava/util/HashMap;

    .line 166
    .line 167
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 168
    .line 169
    .line 170
    iput-object v0, p0, LC3/r;->e:Ljava/util/HashMap;

    .line 171
    .line 172
    new-array v0, v3, [I

    .line 173
    .line 174
    iget v2, p0, LC3/r;->a:I

    .line 175
    .line 176
    const v4, 0x8b86

    .line 177
    .line 178
    .line 179
    invoke-static {v2, v4, v0, v1}, Landroid/opengl/GLES20;->glGetProgramiv(II[II)V

    .line 180
    .line 181
    .line 182
    aget v2, v0, v1

    .line 183
    .line 184
    new-array v2, v2, [LC3/r$b;

    .line 185
    .line 186
    iput-object v2, p0, LC3/r;->c:[LC3/r$b;

    .line 187
    .line 188
    move v5, v1

    .line 189
    :goto_4
    aget v2, v0, v1

    .line 190
    .line 191
    if-ge v5, v2, :cond_6

    .line 192
    .line 193
    iget v4, p0, LC3/r;->a:I

    .line 194
    .line 195
    new-array v2, v3, [I

    .line 196
    .line 197
    const v6, 0x8b87

    .line 198
    .line 199
    .line 200
    invoke-static {v4, v6, v2, v1}, Landroid/opengl/GLES20;->glGetProgramiv(II[II)V

    .line 201
    .line 202
    .line 203
    new-array v11, v3, [I

    .line 204
    .line 205
    aget v6, v2, v1

    .line 206
    .line 207
    new-array v13, v6, [B

    .line 208
    .line 209
    new-array v7, v3, [I

    .line 210
    .line 211
    new-array v9, v3, [I

    .line 212
    .line 213
    const/4 v12, 0x0

    .line 214
    const/4 v14, 0x0

    .line 215
    const/4 v8, 0x0

    .line 216
    const/4 v10, 0x0

    .line 217
    invoke-static/range {v4 .. v14}, Landroid/opengl/GLES20;->glGetActiveUniform(III[II[II[II[BI)V

    .line 218
    .line 219
    .line 220
    new-instance v2, Ljava/lang/String;

    .line 221
    .line 222
    move v7, v1

    .line 223
    :goto_5
    if-ge v7, v6, :cond_5

    .line 224
    .line 225
    aget-byte v8, v13, v7

    .line 226
    .line 227
    if-nez v8, :cond_4

    .line 228
    .line 229
    move v6, v7

    .line 230
    goto :goto_6

    .line 231
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 232
    .line 233
    goto :goto_5

    .line 234
    :cond_5
    :goto_6
    invoke-direct {v2, v13, v1, v6}, Ljava/lang/String;-><init>([BII)V

    .line 235
    .line 236
    .line 237
    invoke-static {v4, v2}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    .line 238
    .line 239
    .line 240
    new-instance v4, LC3/r$b;

    .line 241
    .line 242
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 243
    .line 244
    .line 245
    iget-object v6, p0, LC3/r;->c:[LC3/r$b;

    .line 246
    .line 247
    aput-object v4, v6, v5

    .line 248
    .line 249
    iget-object v6, p0, LC3/r;->e:Ljava/util/HashMap;

    .line 250
    .line 251
    invoke-virtual {v6, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    add-int/lit8 v5, v5, 0x1

    .line 255
    .line 256
    goto :goto_4

    .line 257
    :cond_6
    invoke-static {}, LC3/s;->a()V

    .line 258
    .line 259
    .line 260
    return-void
.end method

.method public static a(IILjava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LC3/s$a;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Landroid/opengl/GLES20;->glCreateShader(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p1, p2}, Landroid/opengl/GLES20;->glShaderSource(ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Landroid/opengl/GLES20;->glCompileShader(I)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    filled-new-array {v0}, [I

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const v2, 0x8b81

    .line 17
    .line 18
    .line 19
    invoke-static {p1, v2, v1, v0}, Landroid/opengl/GLES20;->glGetShaderiv(II[II)V

    .line 20
    .line 21
    .line 22
    aget v1, v1, v0

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    if-ne v1, v2, :cond_0

    .line 26
    .line 27
    move v0, v2

    .line 28
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-static {p1}, Landroid/opengl/GLES20;->glGetShaderInfoLog(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ", source: \n"

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-static {p2, v0}, LC3/s;->b(Ljava/lang/String;Z)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, p1}, Landroid/opengl/GLES20;->glAttachShader(II)V

    .line 56
    .line 57
    .line 58
    invoke-static {p1}, Landroid/opengl/GLES20;->glDeleteShader(I)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, LC3/s;->a()V

    .line 62
    .line 63
    .line 64
    return-void
.end method
