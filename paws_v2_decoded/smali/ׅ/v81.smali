.class public final Lׅ/v81;
.super Lׅ/od;
.source "_"


# static fields
.field public static final р:[Ljava/lang/Class;


# instance fields
.field public P:Lׅ/u81;

.field public final Р:[Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [Ljava/lang/Class;

    .line 3
    .line 4
    const-class v1, Landroid/content/Context;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    const-class v1, Landroid/util/AttributeSet;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 16
    .line 17
    aput-object v2, v0, v1

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    aput-object v2, v0, v1

    .line 21
    .line 22
    const-class v1, Landroid/view/View;

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    aput-object v1, v0, v2

    .line 26
    .line 27
    sput-object v0, Lׅ/v81;->р:[Ljava/lang/Class;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 3

    .line 4
    invoke-direct {p0, p1}, Lׅ/od;-><init>(Landroid/app/Activity;)V

    const/4 p1, 0x0

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v1, 0x5

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object v2, v1, p1

    const/4 p1, 0x1

    aput-object v2, v1, p1

    const/4 p1, 0x2

    aput-object v0, v1, p1

    const/4 p1, 0x3

    aput-object v0, v1, p1

    const/4 p1, 0x4

    aput-object v2, v1, p1

    iput-object v1, p0, Lׅ/v81;->Р:[Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/ContextWrapper;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lׅ/od;-><init>(Landroid/content/ContextWrapper;)V

    const/4 p1, 0x0

    .line 2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v1, 0x5

    .line 3
    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object v2, v1, p1

    const/4 p1, 0x1

    aput-object v2, v1, p1

    const/4 p1, 0x2

    aput-object v0, v1, p1

    const/4 p1, 0x3

    aput-object v0, v1, p1

    const/4 p1, 0x4

    aput-object v2, v1, p1

    iput-object v1, p0, Lׅ/v81;->Р:[Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/v81;Landroid/content/Context;)V
    .locals 3

    .line 7
    invoke-direct {p0, p1, p2}, Lׅ/od;-><init>(Lׅ/v81;Landroid/content/Context;)V

    const/4 p2, 0x0

    .line 8
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v1, 0x5

    .line 9
    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object v2, v1, p2

    const/4 p2, 0x1

    aput-object v2, v1, p2

    const/4 p2, 0x2

    aput-object v0, v1, p2

    const/4 p2, 0x3

    aput-object v0, v1, p2

    const/4 p2, 0x4

    aput-object v2, v1, p2

    iput-object v1, p0, Lׅ/v81;->Р:[Ljava/lang/Object;

    .line 10
    iget-object p1, p1, Lׅ/v81;->P:Lׅ/u81;

    iput-object p1, p0, Lׅ/v81;->P:Lׅ/u81;

    return-void
.end method


# virtual methods
.method public final X(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/View;Landroid/util/AttributeSet;Ljava/lang/Object;Lׅ/nd;)V
    .locals 9

    .line 1
    instance-of v0, p2, Lׅ/u81;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v3, -0x1

    .line 6
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v4

    .line 10
    const/4 v6, 0x1

    .line 11
    move-object v7, p2

    .line 12
    move-object v0, p0

    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v5, p3

    .line 16
    move-object v8, p5

    .line 17
    invoke-virtual/range {v0 .. v8}, Lׅ/od;->x(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/View;ILandroid/content/Context;Landroid/util/AttributeSet;ZLjava/lang/Object;Lׅ/nd;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/4 v3, -0x1

    .line 22
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    const/4 v6, 0x1

    .line 27
    move-object v0, p0

    .line 28
    move-object v1, p1

    .line 29
    move-object v2, p2

    .line 30
    move-object v5, p3

    .line 31
    move-object v7, p4

    .line 32
    move-object v8, p5

    .line 33
    invoke-virtual/range {v0 .. v8}, Lׅ/od;->x(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/View;ILandroid/content/Context;Landroid/util/AttributeSet;ZLjava/lang/Object;Lׅ/nd;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;
    .locals 1

    .line 1
    new-instance v0, Lׅ/v81;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lׅ/v81;-><init>(Lׅ/v81;Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final y(Landroid/view/View;ILjava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Object;)Landroid/view/View;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v10, p3

    .line 4
    .line 5
    move-object/from16 v0, p4

    .line 6
    .line 7
    move-object/from16 v11, p6

    .line 8
    .line 9
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v10}, Ljava/lang/String;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x1

    .line 17
    const/4 v12, 0x0

    .line 18
    const/4 v13, -0x1

    .line 19
    sparse-switch v2, :sswitch_data_0

    .line 20
    .line 21
    .line 22
    :goto_0
    const/4 v2, -0x1

    .line 23
    goto :goto_1

    .line 24
    :sswitch_0
    const-string v2, "com.maxmpz.widget.base.SceneParams"

    .line 25
    .line 26
    invoke-virtual {v10, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v2, 0x3

    .line 34
    goto :goto_1

    .line 35
    :sswitch_1
    const-string v2, "SceneParams"

    .line 36
    .line 37
    invoke-virtual {v10, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v2, 0x2

    .line 45
    goto :goto_1

    .line 46
    :sswitch_2
    const-string v2, "com.maxmpz.widget.base.StateAnimParams"

    .line 47
    .line 48
    invoke-virtual {v10, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-nez v2, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const/4 v2, 0x1

    .line 56
    goto :goto_1

    .line 57
    :sswitch_3
    const-string v2, "StateAnimParams"

    .line 58
    .line 59
    invoke-virtual {v10, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_3

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    const/4 v2, 0x0

    .line 67
    :goto_1
    iget-object v14, v1, Lׅ/od;->X:[Ljava/lang/Object;

    .line 68
    .line 69
    const-string v4, ": no parent for tag="

    .line 70
    .line 71
    const/4 v15, 0x0

    .line 72
    packed-switch v2, :pswitch_data_0

    .line 73
    .line 74
    .line 75
    const-string v2, "Behavior"

    .line 76
    .line 77
    invoke-virtual {v10, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_8

    .line 82
    .line 83
    if-eqz p1, :cond_7

    .line 84
    .line 85
    iget-object v2, v1, Lׅ/od;->В:Lׅ/cy0;

    .line 86
    .line 87
    const-string v4, ": Error inflating view "

    .line 88
    .line 89
    sget-object v5, Lׅ/od;->у:[Ljava/lang/StackTraceElement;

    .line 90
    .line 91
    iget-object v6, v1, Lׅ/v81;->Р:[Ljava/lang/Object;

    .line 92
    .line 93
    :try_start_0
    invoke-virtual {v2, v10}, Lׅ/cy0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    check-cast v7, Ljava/lang/reflect/Constructor;

    .line 98
    .line 99
    if-nez v7, :cond_4

    .line 100
    .line 101
    invoke-virtual {v0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v0, v10}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    if-eqz v0, :cond_4

    .line 110
    .line 111
    sget-object v7, Lׅ/v81;->р:[Ljava/lang/Class;

    .line 112
    .line 113
    invoke-virtual {v0, v7}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    invoke-virtual {v7, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2, v10, v7}, Lׅ/cy0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :catch_0
    move-exception v0

    .line 125
    goto :goto_3

    .line 126
    :catch_1
    move-exception v0

    .line 127
    goto :goto_4

    .line 128
    :catch_2
    move-exception v0

    .line 129
    goto :goto_5

    .line 130
    :catch_3
    move-exception v0

    .line 131
    goto :goto_7

    .line 132
    :catch_4
    move-exception v0

    .line 133
    goto/16 :goto_8

    .line 134
    .line 135
    :cond_4
    :goto_2
    if-eqz v7, :cond_5

    .line 136
    .line 137
    aget-object v0, v14, v12

    .line 138
    .line 139
    aput-object v0, v6, v12

    .line 140
    .line 141
    aput-object p5, v6, v3

    .line 142
    .line 143
    const/4 v0, 0x4

    .line 144
    aput-object p1, v6, v0

    .line 145
    .line 146
    invoke-virtual {v7, v6}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Lׅ/t81;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 151
    .line 152
    :cond_5
    return-object v15

    .line 153
    :goto_3
    new-instance v2, Landroid/view/InflateException;

    .line 154
    .line 155
    new-instance v3, Ljava/lang/StringBuilder;

    .line 156
    .line 157
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-interface/range {p5 .. p5}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    invoke-direct {v2, v3, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v2, v5}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 181
    .line 182
    .line 183
    throw v2

    .line 184
    :goto_4
    throw v0

    .line 185
    :goto_5
    new-instance v2, Landroid/view/InflateException;

    .line 186
    .line 187
    new-instance v3, Ljava/lang/StringBuilder;

    .line 188
    .line 189
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 190
    .line 191
    .line 192
    invoke-interface/range {p5 .. p5}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v6

    .line 196
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    const-string v4, " "

    .line 206
    .line 207
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    if-eqz v4, :cond_6

    .line 215
    .line 216
    invoke-virtual {v0}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    goto :goto_6

    .line 225
    :cond_6
    const-string v4, ""

    .line 226
    .line 227
    :goto_6
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    invoke-direct {v2, v3, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v2, v5}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 238
    .line 239
    .line 240
    throw v2

    .line 241
    :goto_7
    new-instance v2, Landroid/view/InflateException;

    .line 242
    .line 243
    new-instance v3, Ljava/lang/StringBuilder;

    .line 244
    .line 245
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 246
    .line 247
    .line 248
    invoke-interface/range {p5 .. p5}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v4

    .line 252
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    const-string v4, ": Class is not a View "

    .line 256
    .line 257
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    invoke-direct {v2, v3, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v2, v5}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 271
    .line 272
    .line 273
    throw v2

    .line 274
    :goto_8
    new-instance v2, Landroid/view/InflateException;

    .line 275
    .line 276
    new-instance v3, Ljava/lang/StringBuilder;

    .line 277
    .line 278
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 279
    .line 280
    .line 281
    invoke-interface/range {p5 .. p5}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v6

    .line 285
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    invoke-direct {v2, v3, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v2, v5}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 302
    .line 303
    .line 304
    throw v2

    .line 305
    :cond_7
    new-instance v0, Landroid/view/InflateException;

    .line 306
    .line 307
    new-instance v2, Ljava/lang/StringBuilder;

    .line 308
    .line 309
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 310
    .line 311
    .line 312
    invoke-interface/range {p5 .. p5}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v3

    .line 316
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    invoke-direct {v0, v2}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    throw v0

    .line 333
    :cond_8
    move-object/from16 v3, p1

    .line 334
    .line 335
    move-object/from16 v5, p5

    .line 336
    .line 337
    move-object v2, v15

    .line 338
    goto :goto_9

    .line 339
    :pswitch_0
    if-eqz p1, :cond_9

    .line 340
    .line 341
    new-instance v2, Lׅ/nm1;

    .line 342
    .line 343
    const/4 v8, 0x0

    .line 344
    const/4 v9, 0x1

    .line 345
    const/4 v4, 0x0

    .line 346
    const/4 v7, 0x0

    .line 347
    move-object/from16 v3, p1

    .line 348
    .line 349
    move/from16 v5, p2

    .line 350
    .line 351
    move-object/from16 v6, p5

    .line 352
    .line 353
    invoke-direct/range {v2 .. v9}, Lׅ/nm1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 354
    .line 355
    .line 356
    move-object/from16 v5, p5

    .line 357
    .line 358
    goto :goto_9

    .line 359
    :cond_9
    new-instance v0, Landroid/view/InflateException;

    .line 360
    .line 361
    new-instance v2, Ljava/lang/StringBuilder;

    .line 362
    .line 363
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 364
    .line 365
    .line 366
    invoke-interface/range {p5 .. p5}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v3

    .line 370
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 377
    .line 378
    .line 379
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v2

    .line 383
    invoke-direct {v0, v2}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    throw v0

    .line 387
    :pswitch_1
    if-eqz p1, :cond_12

    .line 388
    .line 389
    new-instance v2, Lׅ/xw1;

    .line 390
    .line 391
    const/4 v7, 0x0

    .line 392
    const/4 v8, 0x1

    .line 393
    const/4 v6, 0x0

    .line 394
    move-object/from16 v3, p1

    .line 395
    .line 396
    move/from16 v4, p2

    .line 397
    .line 398
    move-object/from16 v5, p5

    .line 399
    .line 400
    invoke-direct/range {v2 .. v8}, Lׅ/xw1;-><init>(Landroid/view/View;ILandroid/util/AttributeSet;ILcom/maxmpz/widget/base/FastTextView;Z)V

    .line 401
    .line 402
    .line 403
    :goto_9
    if-eqz v2, :cond_c

    .line 404
    .line 405
    instance-of v0, v11, Lׅ/u81;

    .line 406
    .line 407
    if-eqz v0, :cond_a

    .line 408
    .line 409
    move-object v0, v11

    .line 410
    check-cast v0, Lׅ/u81;

    .line 411
    .line 412
    goto :goto_a

    .line 413
    :cond_a
    iget-object v0, v1, Lׅ/v81;->P:Lׅ/u81;

    .line 414
    .line 415
    :goto_a
    if-eqz v0, :cond_b

    .line 416
    .line 417
    invoke-interface {v0, v3, v2, v5, v12}, Lׅ/u81;->J(Landroid/view/View;Lׅ/t81;Landroid/util/AttributeSet;I)V

    .line 418
    .line 419
    .line 420
    return-object v15

    .line 421
    :cond_b
    new-instance v0, Landroid/view/InflateException;

    .line 422
    .line 423
    new-instance v3, Ljava/lang/StringBuilder;

    .line 424
    .line 425
    const-string v4, "missing any parent accepting pseudoView="

    .line 426
    .line 427
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 431
    .line 432
    .line 433
    const-string v2, " extra="

    .line 434
    .line 435
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 439
    .line 440
    .line 441
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v2

    .line 445
    invoke-direct {v0, v2}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    throw v0

    .line 449
    :cond_c
    invoke-virtual {v1}, Landroid/view/LayoutInflater;->getFactory2()Landroid/view/LayoutInflater$Factory2;

    .line 450
    .line 451
    .line 452
    move-result-object v2

    .line 453
    if-eqz v2, :cond_d

    .line 454
    .line 455
    invoke-interface {v2, v3, v10, v0, v5}, Landroid/view/LayoutInflater$Factory2;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    .line 456
    .line 457
    .line 458
    move-result-object v2

    .line 459
    goto :goto_b

    .line 460
    :cond_d
    invoke-virtual {v1}, Landroid/view/LayoutInflater;->getFactory()Landroid/view/LayoutInflater$Factory;

    .line 461
    .line 462
    .line 463
    move-result-object v2

    .line 464
    if-eqz v2, :cond_e

    .line 465
    .line 466
    invoke-interface {v2, v10, v0, v5}, Landroid/view/LayoutInflater$Factory;->onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    .line 467
    .line 468
    .line 469
    move-result-object v2

    .line 470
    goto :goto_b

    .line 471
    :cond_e
    move-object v2, v15

    .line 472
    :goto_b
    if-nez v2, :cond_11

    .line 473
    .line 474
    aget-object v2, v14, v12

    .line 475
    .line 476
    aput-object v0, v14, v12

    .line 477
    .line 478
    const/16 v4, 0x2e

    .line 479
    .line 480
    :try_start_1
    invoke-virtual {v10, v4}, Ljava/lang/String;->indexOf(I)I

    .line 481
    .line 482
    .line 483
    move-result v4

    .line 484
    if-ne v4, v13, :cond_f

    .line 485
    .line 486
    invoke-virtual {v1, v3, v10, v5}, Lׅ/od;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    goto :goto_c

    .line 491
    :cond_f
    invoke-virtual {v1, v0, v10, v15, v5}, Lׅ/od;->А(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View;

    .line 492
    .line 493
    .line 494
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 495
    :goto_c
    if-eqz v0, :cond_10

    .line 496
    .line 497
    aput-object v2, v14, v12

    .line 498
    .line 499
    return-object v0

    .line 500
    :cond_10
    :try_start_2
    new-instance v0, Landroid/view/InflateException;

    .line 501
    .line 502
    new-instance v3, Ljava/lang/StringBuilder;

    .line 503
    .line 504
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 505
    .line 506
    .line 507
    invoke-interface {v5}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v4

    .line 511
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 512
    .line 513
    .line 514
    const-string v4, ": failed to resolve tag="

    .line 515
    .line 516
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 517
    .line 518
    .line 519
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 520
    .line 521
    .line 522
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v3

    .line 526
    invoke-direct {v0, v3}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 530
    :catchall_0
    move-exception v0

    .line 531
    aput-object v2, v14, v12

    .line 532
    .line 533
    throw v0

    .line 534
    :cond_11
    return-object v2

    .line 535
    :cond_12
    move-object/from16 v5, p5

    .line 536
    .line 537
    new-instance v0, Landroid/view/InflateException;

    .line 538
    .line 539
    new-instance v2, Ljava/lang/StringBuilder;

    .line 540
    .line 541
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 542
    .line 543
    .line 544
    invoke-interface {v5}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v3

    .line 548
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 549
    .line 550
    .line 551
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 552
    .line 553
    .line 554
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 555
    .line 556
    .line 557
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 558
    .line 559
    .line 560
    move-result-object v2

    .line 561
    invoke-direct {v0, v2}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    throw v0

    .line 565
    :sswitch_data_0
    .sparse-switch
        -0x7f7e51b8 -> :sswitch_3
        -0x7a7f9df9 -> :sswitch_2
        0x4d330d12 -> :sswitch_1
        0x64e77851 -> :sswitch_0
    .end sparse-switch

    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final Х(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/ViewGroup;ZILׅ/nd;)Landroid/view/View;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p3

    .line 4
    .line 5
    const/4 v10, 0x0

    .line 6
    if-eqz p2, :cond_3

    .line 7
    .line 8
    move-object/from16 v2, p2

    .line 9
    .line 10
    :goto_0
    instance-of v3, v2, Lׅ/u81;

    .line 11
    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    check-cast v2, Lׅ/u81;

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 22
    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    check-cast v2, Landroid/view/ViewGroup;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object v2, v10

    .line 29
    :goto_1
    if-nez v2, :cond_2

    .line 30
    .line 31
    iget-object v2, v1, Lׅ/v81;->P:Lׅ/u81;

    .line 32
    .line 33
    :cond_2
    move-object v5, v2

    .line 34
    goto :goto_2

    .line 35
    :cond_3
    move-object v5, v10

    .line 36
    :goto_2
    sget-object v11, Lׅ/od;->у:[Ljava/lang/StackTraceElement;

    .line 37
    .line 38
    move-object v8, v5

    .line 39
    invoke-virtual {v1}, Landroid/view/LayoutInflater;->getContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-static/range {p1 .. p1}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    iget-object v12, v1, Lׅ/od;->X:[Ljava/lang/Object;

    .line 48
    .line 49
    const/4 v13, 0x0

    .line 50
    aget-object v2, v12, v13

    .line 51
    .line 52
    move-object v14, v2

    .line 53
    check-cast v14, Landroid/content/Context;

    .line 54
    .line 55
    aput-object v5, v12, v13

    .line 56
    .line 57
    :goto_3
    const/4 v15, 0x1

    .line 58
    :try_start_0
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    const/4 v3, 0x2

    .line 63
    if-eq v2, v3, :cond_4

    .line 64
    .line 65
    if-eq v2, v15, :cond_4

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    if-ne v2, v3, :cond_e

    .line 69
    .line 70
    move-object v6, v4

    .line 71
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    const-string v2, "merge"

    .line 76
    .line 77
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v2
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_5
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 81
    if-eqz v2, :cond_6

    .line 82
    .line 83
    if-eqz p2, :cond_5

    .line 84
    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    const/4 v7, 0x0

    .line 88
    move-object/from16 v2, p1

    .line 89
    .line 90
    move-object/from16 v3, p2

    .line 91
    .line 92
    move/from16 v4, p4

    .line 93
    .line 94
    move-object/from16 v9, p5

    .line 95
    .line 96
    :try_start_1
    invoke-virtual/range {v1 .. v9}, Lׅ/od;->x(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/View;ILandroid/content/Context;Landroid/util/AttributeSet;ZLjava/lang/Object;Lׅ/nd;)V

    .line 97
    .line 98
    .line 99
    move-object v2, v3

    .line 100
    move-object/from16 v1, p0

    .line 101
    .line 102
    move-object v7, v2

    .line 103
    goto/16 :goto_8

    .line 104
    .line 105
    :catchall_0
    move-exception v0

    .line 106
    move-object/from16 v1, p0

    .line 107
    .line 108
    goto/16 :goto_d

    .line 109
    .line 110
    :catch_0
    move-exception v0

    .line 111
    move-object/from16 v1, p0

    .line 112
    .line 113
    :goto_4
    move-object v9, v5

    .line 114
    goto/16 :goto_a

    .line 115
    .line 116
    :catch_1
    move-exception v0

    .line 117
    move-object/from16 v1, p0

    .line 118
    .line 119
    goto/16 :goto_c

    .line 120
    .line 121
    :cond_5
    move-object/from16 v2, p2

    .line 122
    .line 123
    new-instance v1, Landroid/view/InflateException;

    .line 124
    .line 125
    new-instance v3, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    const-string v4, "<merge /> can be used only with a valid ViewGroup root and attachToRoot=true, root="

    .line 131
    .line 132
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string v2, " attachToRoot="

    .line 139
    .line 140
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-direct {v1, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    throw v1
    :try_end_1
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 154
    :cond_6
    move-object/from16 v2, p2

    .line 155
    .line 156
    const/4 v1, 0x0

    .line 157
    move-object/from16 v1, p0

    .line 158
    .line 159
    move/from16 v3, p4

    .line 160
    .line 161
    move-object v7, v6

    .line 162
    move-object v9, v8

    .line 163
    const/4 v8, 0x0

    .line 164
    move-object/from16 v6, p1

    .line 165
    .line 166
    :try_start_2
    invoke-virtual/range {v1 .. v9}, Lׅ/od;->B(Landroid/view/View;ILjava/lang/String;Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;ZLjava/lang/Object;)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object v8
    :try_end_2
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_5
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 170
    move-object v6, v9

    .line 171
    move-object v9, v5

    .line 172
    move-object v5, v6

    .line 173
    move-object v6, v7

    .line 174
    move-object v7, v2

    .line 175
    if-eqz v8, :cond_d

    .line 176
    .line 177
    if-eqz v7, :cond_8

    .line 178
    .line 179
    :try_start_3
    invoke-virtual {v7, v6}, Landroid/view/ViewGroup;->generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    if-nez v0, :cond_7

    .line 184
    .line 185
    invoke-virtual {v8, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_3
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 186
    .line 187
    .line 188
    goto :goto_5

    .line 189
    :catch_2
    move-exception v0

    .line 190
    move-object/from16 v1, p0

    .line 191
    .line 192
    goto/16 :goto_a

    .line 193
    .line 194
    :cond_7
    :goto_5
    move-object v3, v8

    .line 195
    move-object v8, v1

    .line 196
    move-object/from16 v2, p1

    .line 197
    .line 198
    move-object v4, v6

    .line 199
    move-object/from16 v6, p5

    .line 200
    .line 201
    move-object/from16 v1, p0

    .line 202
    .line 203
    goto :goto_6

    .line 204
    :cond_8
    move-object v3, v8

    .line 205
    move-object v8, v10

    .line 206
    move-object/from16 v1, p0

    .line 207
    .line 208
    move-object/from16 v2, p1

    .line 209
    .line 210
    move-object v4, v6

    .line 211
    move-object/from16 v6, p5

    .line 212
    .line 213
    :goto_6
    :try_start_4
    invoke-virtual/range {v1 .. v6}, Lׅ/v81;->X(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/View;Landroid/util/AttributeSet;Ljava/lang/Object;Lׅ/nd;)V

    .line 214
    .line 215
    .line 216
    if-eqz v7, :cond_9

    .line 217
    .line 218
    if-eqz v0, :cond_9

    .line 219
    .line 220
    move/from16 v4, p4

    .line 221
    .line 222
    invoke-virtual {v7, v3, v4, v8}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 223
    .line 224
    .line 225
    goto :goto_7

    .line 226
    :catchall_1
    move-exception v0

    .line 227
    goto/16 :goto_d

    .line 228
    .line 229
    :catch_3
    move-exception v0

    .line 230
    goto :goto_a

    .line 231
    :catch_4
    move-exception v0

    .line 232
    goto/16 :goto_c

    .line 233
    .line 234
    :cond_9
    :goto_7
    if-eqz v6, :cond_a

    .line 235
    .line 236
    invoke-interface {v6, v3, v7}, Lׅ/nd;->p0(Landroid/view/View;Landroid/view/ViewGroup;)V
    :try_end_4
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_4 .. :try_end_4} :catch_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 237
    .line 238
    .line 239
    :cond_a
    if-eqz v7, :cond_c

    .line 240
    .line 241
    if-nez v0, :cond_b

    .line 242
    .line 243
    goto :goto_9

    .line 244
    :cond_b
    :goto_8
    move-object v3, v7

    .line 245
    :cond_c
    :goto_9
    aput-object v14, v12, v13

    .line 246
    .line 247
    aput-object v10, v12, v15

    .line 248
    .line 249
    return-object v3

    .line 250
    :cond_d
    move-object/from16 v1, p0

    .line 251
    .line 252
    :try_start_5
    new-instance v0, Landroid/view/InflateException;

    .line 253
    .line 254
    new-instance v2, Ljava/lang/StringBuilder;

    .line 255
    .line 256
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 257
    .line 258
    .line 259
    invoke-interface {v6}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    const-string v3, ": failed to inflate root name="

    .line 267
    .line 268
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    invoke-direct {v0, v2}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    throw v0

    .line 282
    :catch_5
    move-exception v0

    .line 283
    goto/16 :goto_4

    .line 284
    .line 285
    :cond_e
    move-object v9, v5

    .line 286
    new-instance v0, Landroid/view/InflateException;

    .line 287
    .line 288
    new-instance v2, Ljava/lang/StringBuilder;

    .line 289
    .line 290
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 291
    .line 292
    .line 293
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getPositionDescription()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    const-string v3, ": No start tag found!"

    .line 301
    .line 302
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    invoke-direct {v0, v2}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    throw v0
    :try_end_5
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_5 .. :try_end_5} :catch_4
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 313
    :goto_a
    :try_start_6
    iget v2, v1, Lׅ/od;->х:I

    .line 314
    .line 315
    if-eqz v2, :cond_f

    .line 316
    .line 317
    new-instance v2, Ljava/lang/StringBuilder;

    .line 318
    .line 319
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 320
    .line 321
    .line 322
    const-string v3, "File: "

    .line 323
    .line 324
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 328
    .line 329
    .line 330
    move-result-object v3

    .line 331
    iget v4, v1, Lׅ/od;->х:I

    .line 332
    .line 333
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v3

    .line 337
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    goto :goto_b

    .line 345
    :cond_f
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    :goto_b
    new-instance v3, Landroid/view/InflateException;

    .line 350
    .line 351
    new-instance v4, Ljava/lang/StringBuilder;

    .line 352
    .line 353
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    const-string v2, " -> "

    .line 360
    .line 361
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getPositionDescription()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    const-string v2, ": "

    .line 372
    .line 373
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    invoke-direct {v3, v2, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v3, v11}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 391
    .line 392
    .line 393
    throw v3

    .line 394
    :goto_c
    new-instance v2, Landroid/view/InflateException;

    .line 395
    .line 396
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    invoke-direct {v2, v3, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v2, v11}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 404
    .line 405
    .line 406
    throw v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 407
    :goto_d
    aput-object v14, v12, v13

    .line 408
    .line 409
    aput-object v10, v12, v15

    .line 410
    .line 411
    throw v0
.end method
