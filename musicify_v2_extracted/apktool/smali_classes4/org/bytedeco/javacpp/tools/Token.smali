.class Lorg/bytedeco/javacpp/tools/Token;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lorg/bytedeco/javacpp/tools/Token;",
        ">;"
    }
.end annotation


# static fields
.field static final AUTO:Lorg/bytedeco/javacpp/tools/Token;

.field static final CLASS:Lorg/bytedeco/javacpp/tools/Token;

.field static final COMMENT:I = 0x4

.field static final CONST:Lorg/bytedeco/javacpp/tools/Token;

.field static final CONSTEXPR:Lorg/bytedeco/javacpp/tools/Token;

.field static final DECLTYPE:Lorg/bytedeco/javacpp/tools/Token;

.field static final DEFAULT:Lorg/bytedeco/javacpp/tools/Token;

.field static final DEFINE:Lorg/bytedeco/javacpp/tools/Token;

.field static final DELETE:Lorg/bytedeco/javacpp/tools/Token;

.field static final ELIF:Lorg/bytedeco/javacpp/tools/Token;

.field static final ELSE:Lorg/bytedeco/javacpp/tools/Token;

.field static final ENDIF:Lorg/bytedeco/javacpp/tools/Token;

.field static final ENUM:Lorg/bytedeco/javacpp/tools/Token;

.field static final EOF:Lorg/bytedeco/javacpp/tools/Token;

.field static final EXPLICIT:Lorg/bytedeco/javacpp/tools/Token;

.field static final EXTERN:Lorg/bytedeco/javacpp/tools/Token;

.field static final FINAL:Lorg/bytedeco/javacpp/tools/Token;

.field static final FLOAT:I = 0x2

.field static final FRIEND:Lorg/bytedeco/javacpp/tools/Token;

.field static final IDENTIFIER:I = 0x5

.field static final IF:Lorg/bytedeco/javacpp/tools/Token;

.field static final IFDEF:Lorg/bytedeco/javacpp/tools/Token;

.field static final IFNDEF:Lorg/bytedeco/javacpp/tools/Token;

.field static final INLINE:Lorg/bytedeco/javacpp/tools/Token;

.field static final INTEGER:I = 0x1

.field static final INTERFACE:Lorg/bytedeco/javacpp/tools/Token;

.field static final MUTABLE:Lorg/bytedeco/javacpp/tools/Token;

.field static final NAMESPACE:Lorg/bytedeco/javacpp/tools/Token;

.field static final NEW:Lorg/bytedeco/javacpp/tools/Token;

.field static final OPERATOR:Lorg/bytedeco/javacpp/tools/Token;

.field static final OVERRIDE:Lorg/bytedeco/javacpp/tools/Token;

.field static final PRIVATE:Lorg/bytedeco/javacpp/tools/Token;

.field static final PROTECTED:Lorg/bytedeco/javacpp/tools/Token;

.field static final PUBLIC:Lorg/bytedeco/javacpp/tools/Token;

.field static final REGISTER:Lorg/bytedeco/javacpp/tools/Token;

.field static final STATIC:Lorg/bytedeco/javacpp/tools/Token;

.field static final STRING:I = 0x3

.field static final STRUCT:Lorg/bytedeco/javacpp/tools/Token;

.field static final SYMBOL:I = 0x6

.field static final TEMPLATE:Lorg/bytedeco/javacpp/tools/Token;

.field static final THREAD_LOCAL:Lorg/bytedeco/javacpp/tools/Token;

.field static final TYPEDEF:Lorg/bytedeco/javacpp/tools/Token;

.field static final TYPENAME:Lorg/bytedeco/javacpp/tools/Token;

.field static final UNDEF:Lorg/bytedeco/javacpp/tools/Token;

.field static final UNION:Lorg/bytedeco/javacpp/tools/Token;

.field static final USING:Lorg/bytedeco/javacpp/tools/Token;

.field static final VIRTUAL:Lorg/bytedeco/javacpp/tools/Token;

.field static final VOLATILE:Lorg/bytedeco/javacpp/tools/Token;

.field static final __CONST:Lorg/bytedeco/javacpp/tools/Token;

.field static final __INTERFACE:Lorg/bytedeco/javacpp/tools/Token;


# instance fields
.field file:Ljava/io/File;

.field lineNumber:I

.field spacing:Ljava/lang/String;

.field text:Ljava/lang/String;

.field type:I

.field value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const-string v2, "EOF"

    .line 5
    .line 6
    invoke-direct {v0, v1, v2}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->EOF:Lorg/bytedeco/javacpp/tools/Token;

    .line 10
    .line 11
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 12
    .line 13
    const-string v1, "auto"

    .line 14
    .line 15
    const/4 v2, 0x5

    .line 16
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->AUTO:Lorg/bytedeco/javacpp/tools/Token;

    .line 20
    .line 21
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 22
    .line 23
    const-string v1, "const"

    .line 24
    .line 25
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->CONST:Lorg/bytedeco/javacpp/tools/Token;

    .line 29
    .line 30
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 31
    .line 32
    const-string v1, "__const"

    .line 33
    .line 34
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->__CONST:Lorg/bytedeco/javacpp/tools/Token;

    .line 38
    .line 39
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 40
    .line 41
    const-string v1, "constexpr"

    .line 42
    .line 43
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->CONSTEXPR:Lorg/bytedeco/javacpp/tools/Token;

    .line 47
    .line 48
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 49
    .line 50
    const-string v1, "decltype"

    .line 51
    .line 52
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->DECLTYPE:Lorg/bytedeco/javacpp/tools/Token;

    .line 56
    .line 57
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 58
    .line 59
    const-string v1, "default"

    .line 60
    .line 61
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 62
    .line 63
    .line 64
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->DEFAULT:Lorg/bytedeco/javacpp/tools/Token;

    .line 65
    .line 66
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 67
    .line 68
    const-string v1, "define"

    .line 69
    .line 70
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->DEFINE:Lorg/bytedeco/javacpp/tools/Token;

    .line 74
    .line 75
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 76
    .line 77
    const-string v1, "if"

    .line 78
    .line 79
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 80
    .line 81
    .line 82
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->IF:Lorg/bytedeco/javacpp/tools/Token;

    .line 83
    .line 84
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 85
    .line 86
    const-string v1, "ifdef"

    .line 87
    .line 88
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 89
    .line 90
    .line 91
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->IFDEF:Lorg/bytedeco/javacpp/tools/Token;

    .line 92
    .line 93
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 94
    .line 95
    const-string v1, "ifndef"

    .line 96
    .line 97
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 98
    .line 99
    .line 100
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->IFNDEF:Lorg/bytedeco/javacpp/tools/Token;

    .line 101
    .line 102
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 103
    .line 104
    const-string v1, "elif"

    .line 105
    .line 106
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 107
    .line 108
    .line 109
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->ELIF:Lorg/bytedeco/javacpp/tools/Token;

    .line 110
    .line 111
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 112
    .line 113
    const-string v1, "else"

    .line 114
    .line 115
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 116
    .line 117
    .line 118
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->ELSE:Lorg/bytedeco/javacpp/tools/Token;

    .line 119
    .line 120
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 121
    .line 122
    const-string v1, "endif"

    .line 123
    .line 124
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 125
    .line 126
    .line 127
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->ENDIF:Lorg/bytedeco/javacpp/tools/Token;

    .line 128
    .line 129
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 130
    .line 131
    const-string v1, "undef"

    .line 132
    .line 133
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 134
    .line 135
    .line 136
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->UNDEF:Lorg/bytedeco/javacpp/tools/Token;

    .line 137
    .line 138
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 139
    .line 140
    const-string v1, "enum"

    .line 141
    .line 142
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 143
    .line 144
    .line 145
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->ENUM:Lorg/bytedeco/javacpp/tools/Token;

    .line 146
    .line 147
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 148
    .line 149
    const-string v1, "explicit"

    .line 150
    .line 151
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 152
    .line 153
    .line 154
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->EXPLICIT:Lorg/bytedeco/javacpp/tools/Token;

    .line 155
    .line 156
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 157
    .line 158
    const-string v1, "extern"

    .line 159
    .line 160
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 161
    .line 162
    .line 163
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->EXTERN:Lorg/bytedeco/javacpp/tools/Token;

    .line 164
    .line 165
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 166
    .line 167
    const-string v1, "final"

    .line 168
    .line 169
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 170
    .line 171
    .line 172
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->FINAL:Lorg/bytedeco/javacpp/tools/Token;

    .line 173
    .line 174
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 175
    .line 176
    const-string v1, "friend"

    .line 177
    .line 178
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 179
    .line 180
    .line 181
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->FRIEND:Lorg/bytedeco/javacpp/tools/Token;

    .line 182
    .line 183
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 184
    .line 185
    const-string v1, "inline"

    .line 186
    .line 187
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 188
    .line 189
    .line 190
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->INLINE:Lorg/bytedeco/javacpp/tools/Token;

    .line 191
    .line 192
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 193
    .line 194
    const-string v1, "static"

    .line 195
    .line 196
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 197
    .line 198
    .line 199
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->STATIC:Lorg/bytedeco/javacpp/tools/Token;

    .line 200
    .line 201
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 202
    .line 203
    const-string v1, "class"

    .line 204
    .line 205
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 206
    .line 207
    .line 208
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->CLASS:Lorg/bytedeco/javacpp/tools/Token;

    .line 209
    .line 210
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 211
    .line 212
    const-string v1, "interface"

    .line 213
    .line 214
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 215
    .line 216
    .line 217
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->INTERFACE:Lorg/bytedeco/javacpp/tools/Token;

    .line 218
    .line 219
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 220
    .line 221
    const-string v1, "__interface"

    .line 222
    .line 223
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 224
    .line 225
    .line 226
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->__INTERFACE:Lorg/bytedeco/javacpp/tools/Token;

    .line 227
    .line 228
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 229
    .line 230
    const-string v1, "mutable"

    .line 231
    .line 232
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 233
    .line 234
    .line 235
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->MUTABLE:Lorg/bytedeco/javacpp/tools/Token;

    .line 236
    .line 237
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 238
    .line 239
    const-string v1, "struct"

    .line 240
    .line 241
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 242
    .line 243
    .line 244
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->STRUCT:Lorg/bytedeco/javacpp/tools/Token;

    .line 245
    .line 246
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 247
    .line 248
    const-string v1, "union"

    .line 249
    .line 250
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 251
    .line 252
    .line 253
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->UNION:Lorg/bytedeco/javacpp/tools/Token;

    .line 254
    .line 255
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 256
    .line 257
    const-string v1, "template"

    .line 258
    .line 259
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 260
    .line 261
    .line 262
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->TEMPLATE:Lorg/bytedeco/javacpp/tools/Token;

    .line 263
    .line 264
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 265
    .line 266
    const-string v1, "typedef"

    .line 267
    .line 268
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 269
    .line 270
    .line 271
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->TYPEDEF:Lorg/bytedeco/javacpp/tools/Token;

    .line 272
    .line 273
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 274
    .line 275
    const-string v1, "typename"

    .line 276
    .line 277
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 278
    .line 279
    .line 280
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->TYPENAME:Lorg/bytedeco/javacpp/tools/Token;

    .line 281
    .line 282
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 283
    .line 284
    const-string v1, "using"

    .line 285
    .line 286
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 287
    .line 288
    .line 289
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->USING:Lorg/bytedeco/javacpp/tools/Token;

    .line 290
    .line 291
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 292
    .line 293
    const-string v1, "namespace"

    .line 294
    .line 295
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 296
    .line 297
    .line 298
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->NAMESPACE:Lorg/bytedeco/javacpp/tools/Token;

    .line 299
    .line 300
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 301
    .line 302
    const-string v1, "new"

    .line 303
    .line 304
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 305
    .line 306
    .line 307
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->NEW:Lorg/bytedeco/javacpp/tools/Token;

    .line 308
    .line 309
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 310
    .line 311
    const-string v1, "delete"

    .line 312
    .line 313
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 314
    .line 315
    .line 316
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->DELETE:Lorg/bytedeco/javacpp/tools/Token;

    .line 317
    .line 318
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 319
    .line 320
    const-string v1, "operator"

    .line 321
    .line 322
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 323
    .line 324
    .line 325
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->OPERATOR:Lorg/bytedeco/javacpp/tools/Token;

    .line 326
    .line 327
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 328
    .line 329
    const-string v1, "override"

    .line 330
    .line 331
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 332
    .line 333
    .line 334
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->OVERRIDE:Lorg/bytedeco/javacpp/tools/Token;

    .line 335
    .line 336
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 337
    .line 338
    const-string v1, "private"

    .line 339
    .line 340
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 341
    .line 342
    .line 343
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->PRIVATE:Lorg/bytedeco/javacpp/tools/Token;

    .line 344
    .line 345
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 346
    .line 347
    const-string v1, "protected"

    .line 348
    .line 349
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 350
    .line 351
    .line 352
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->PROTECTED:Lorg/bytedeco/javacpp/tools/Token;

    .line 353
    .line 354
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 355
    .line 356
    const-string v1, "public"

    .line 357
    .line 358
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 359
    .line 360
    .line 361
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->PUBLIC:Lorg/bytedeco/javacpp/tools/Token;

    .line 362
    .line 363
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 364
    .line 365
    const-string v1, "register"

    .line 366
    .line 367
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 368
    .line 369
    .line 370
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->REGISTER:Lorg/bytedeco/javacpp/tools/Token;

    .line 371
    .line 372
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 373
    .line 374
    const-string v1, "thread_local"

    .line 375
    .line 376
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 377
    .line 378
    .line 379
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->THREAD_LOCAL:Lorg/bytedeco/javacpp/tools/Token;

    .line 380
    .line 381
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 382
    .line 383
    const-string v1, "virtual"

    .line 384
    .line 385
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 386
    .line 387
    .line 388
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->VIRTUAL:Lorg/bytedeco/javacpp/tools/Token;

    .line 389
    .line 390
    new-instance v0, Lorg/bytedeco/javacpp/tools/Token;

    .line 391
    .line 392
    const-string v1, "volatile"

    .line 393
    .line 394
    invoke-direct {v0, v2, v1}, Lorg/bytedeco/javacpp/tools/Token;-><init>(ILjava/lang/String;)V

    .line 395
    .line 396
    .line 397
    sput-object v0, Lorg/bytedeco/javacpp/tools/Token;->VOLATILE:Lorg/bytedeco/javacpp/tools/Token;

    .line 398
    .line 399
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->file:Ljava/io/File;

    .line 3
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->text:Ljava/lang/String;

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lorg/bytedeco/javacpp/tools/Token;->lineNumber:I

    const/4 v0, -0x1

    iput v0, p0, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 5
    const-string v0, ""

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;)V
    .locals 1

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->file:Ljava/io/File;

    .line 8
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->text:Ljava/lang/String;

    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lorg/bytedeco/javacpp/tools/Token;->lineNumber:I

    .line 10
    const-string v0, ""

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 11
    iput p1, p0, Lorg/bytedeco/javacpp/tools/Token;->type:I

    iput-object p2, p0, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/tools/Token;)V
    .locals 1

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->file:Ljava/io/File;

    .line 14
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->text:Ljava/lang/String;

    const/4 v0, 0x0

    .line 15
    iput v0, p0, Lorg/bytedeco/javacpp/tools/Token;->lineNumber:I

    const/4 v0, -0x1

    iput v0, p0, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 16
    const-string v0, ""

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 17
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Token;->file:Ljava/io/File;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->file:Ljava/io/File;

    .line 18
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Token;->text:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->text:Ljava/lang/String;

    .line 19
    iget v0, p1, Lorg/bytedeco/javacpp/tools/Token;->lineNumber:I

    iput v0, p0, Lorg/bytedeco/javacpp/tools/Token;->lineNumber:I

    .line 20
    iget v0, p1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    iput v0, p0, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 21
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 22
    iget-object p1, p1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lorg/bytedeco/javacpp/tools/Token;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Token;->compareTo(Lorg/bytedeco/javacpp/tools/Token;)I

    move-result p0

    return p0
.end method

.method public compareTo(Lorg/bytedeco/javacpp/tools/Token;)I
    .locals 0

    .line 2
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Token;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/tools/Token;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-class v3, Ljava/lang/Integer;

    .line 14
    .line 15
    if-ne v2, v3, :cond_3

    .line 16
    .line 17
    iget p0, p0, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 18
    .line 19
    check-cast p1, Ljava/lang/Integer;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-ne p0, p1, :cond_2

    .line 26
    .line 27
    return v0

    .line 28
    :cond_2
    return v1

    .line 29
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const-class v3, Ljava/lang/Character;

    .line 34
    .line 35
    if-ne v2, v3, :cond_5

    .line 36
    .line 37
    iget p0, p0, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 38
    .line 39
    check-cast p1, Ljava/lang/Character;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Character;->charValue()C

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-ne p0, p1, :cond_4

    .line 46
    .line 47
    return v0

    .line 48
    :cond_4
    return v1

    .line 49
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const-class v3, Ljava/lang/String;

    .line 54
    .line 55
    if-ne v2, v3, :cond_6

    .line 56
    .line 57
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    return p0

    .line 64
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    if-ne v2, v3, :cond_9

    .line 73
    .line 74
    check-cast p1, Lorg/bytedeco/javacpp/tools/Token;

    .line 75
    .line 76
    iget v2, p0, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 77
    .line 78
    iget v3, p1, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 79
    .line 80
    if-ne v2, v3, :cond_9

    .line 81
    .line 82
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 83
    .line 84
    if-nez p0, :cond_7

    .line 85
    .line 86
    iget-object v2, p1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v2, :cond_8

    .line 89
    .line 90
    :cond_7
    if-eqz p0, :cond_9

    .line 91
    .line 92
    iget-object p1, p1, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    if-eqz p0, :cond_9

    .line 99
    .line 100
    :cond_8
    return v0

    .line 101
    :cond_9
    return v1
.end method

.method public varargs expect([Ljava/lang/Object;)Lorg/bytedeco/javacpp/tools/Token;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/bytedeco/javacpp/tools/ParserException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Token;->match([Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    new-instance p1, Lorg/bytedeco/javacpp/tools/ParserException;

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lorg/bytedeco/javacpp/tools/Token;->file:Ljava/io/File;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v1, ":"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget v2, p0, Lorg/bytedeco/javacpp/tools/Token;->lineNumber:I

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lorg/bytedeco/javacpp/tools/Token;->text:Ljava/lang/String;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    new-instance v1, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string v2, "\""

    .line 39
    .line 40
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, Lorg/bytedeco/javacpp/tools/Token;->text:Ljava/lang/String;

    .line 44
    .line 45
    const-string v3, "\": "

    .line 46
    .line 47
    invoke-static {v1, v2, v3}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const-string v1, ""

    .line 53
    .line 54
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v1, "Unexpected token \'"

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Token;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    const-string v1, "\'"

    .line 67
    .line 68
    invoke-static {v0, p0, v1}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-direct {p1, p0}, Lorg/bytedeco/javacpp/tools/ParserException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw p1

    .line 76
    :cond_1
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget p0, p0, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 2
    .line 3
    return p0
.end method

.method public isEmpty()Z
    .locals 2

    .line 1
    iget v0, p0, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Token;->spacing:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method public varargs match([Ljava/lang/Object;)Z
    .locals 5

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    move v3, v2

    .line 5
    :goto_0
    if-ge v2, v0, :cond_2

    .line 6
    .line 7
    aget-object v4, p1, v2

    .line 8
    .line 9
    if-nez v3, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0, v4}, Lorg/bytedeco/javacpp/tools/Token;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    move v3, v1

    .line 19
    goto :goto_2

    .line 20
    :cond_1
    :goto_1
    const/4 v3, 0x1

    .line 21
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    return v3
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Token;->value:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    iget p0, p0, Lorg/bytedeco/javacpp/tools/Token;->type:I

    .line 15
    .line 16
    int-to-char p0, p0

    .line 17
    invoke-static {p0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
