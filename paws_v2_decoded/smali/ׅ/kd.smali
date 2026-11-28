.class public abstract Lׅ/kd;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final A:Ljava/lang/String;

.field public final B:I

.field public C:Ljava/lang/String;

.field public H:Z

.field public K:Z

.field public O:Z

.field public P:Z

.field public final X:Ljava/lang/String;

.field public a:Z

.field public b:I

.field public c:Z

.field public d:Ljava/lang/String;

.field public e:Z

.field public final f:Ljava/util/LinkedHashSet;

.field public final g:Landroid/app/Application;

.field public h:I

.field public final i:Lcom/maxmpz/widget/MsgBus;

.field public final j:Lcom/maxmpz/widget/MsgBus;

.field public o:I

.field public p:Z

.field public final x:I

.field public y:Ljava/lang/String;

.field public О:Z

.field public Р:Z

.field public С:Z

.field public о:I

.field public р:Z

.field public с:Z


# direct methods
.method public constructor <init>(ILjava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lׅ/kd;->B:I

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/kd;->A:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, Lׅ/kd;->X:Ljava/lang/String;

    .line 9
    .line 10
    iput p3, p0, Lׅ/kd;->x:I

    .line 11
    .line 12
    new-instance p2, Ljava/util/LinkedHashSet;

    .line 13
    .line 14
    invoke-direct {p2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p2, p0, Lׅ/kd;->f:Ljava/util/LinkedHashSet;

    .line 18
    .line 19
    invoke-static {}, Lcom/maxmpz/app/base/BaseApplication;->getInstance()Landroid/app/Application;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, Lׅ/kd;->g:Landroid/app/Application;

    .line 27
    .line 28
    invoke-static {p2, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lׅ/kd;->i:Lcom/maxmpz/widget/MsgBus;

    .line 33
    .line 34
    const p1, 0x7f0d04a6

    .line 35
    .line 36
    .line 37
    invoke-static {p2, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, Lׅ/kd;->j:Lcom/maxmpz/widget/MsgBus;

    .line 42
    .line 43
    return-void
.end method

.method public static А(Lׅ/kd;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lׅ/kd;->j:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    const v0, 0x7f0d0669

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-interface {p0, v0, v2, v2, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public A(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final B(Ljava/util/ArrayList;)V
    .locals 8

    .line 1
    iget v0, p0, Lׅ/kd;->h:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_7

    .line 5
    .line 6
    const/4 v0, 0x3

    .line 7
    iput v0, p0, Lׅ/kd;->h:I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    move-object v3, v2

    .line 16
    move-object v4, v3

    .line 17
    :cond_0
    :goto_0
    if-ge v1, v0, :cond_4

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    check-cast v5, Landroid/os/Bundle;

    .line 26
    .line 27
    const-string v6, "s"

    .line 28
    .line 29
    invoke-virtual {v5, v6, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    if-eqz v6, :cond_0

    .line 34
    .line 35
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    if-nez v7, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const-string v7, "fp"

    .line 43
    .line 44
    invoke-static {v6, v7}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    if-eqz v7, :cond_2

    .line 49
    .line 50
    move-object v3, v5

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const-string v7, "uberpatron"

    .line 53
    .line 54
    invoke-static {v6, v7}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    if-eqz v7, :cond_3

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    iget-object v7, p0, Lׅ/kd;->X:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    if-eqz v6, :cond_0

    .line 68
    .line 69
    move-object v4, v5

    .line 70
    goto :goto_0

    .line 71
    :cond_4
    const-string p1, "p"

    .line 72
    .line 73
    if-eqz v3, :cond_5

    .line 74
    .line 75
    invoke-virtual {v3, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iput-object v0, p0, Lׅ/kd;->y:Ljava/lang/String;

    .line 80
    .line 81
    :cond_5
    if-eqz v4, :cond_6

    .line 82
    .line 83
    invoke-virtual {v4, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Lׅ/kd;->C:Ljava/lang/String;

    .line 88
    .line 89
    :cond_6
    invoke-virtual {p0}, Lׅ/kd;->х()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Lׅ/kd;->y()V

    .line 93
    .line 94
    .line 95
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 96
    .line 97
    .line 98
    :cond_7
    return-void
.end method

.method public X()V
    .locals 0

    .line 1
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 8

    .line 1
    iget-object p1, p0, Lׅ/kd;->g:Landroid/app/Application;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/kd;->X:Ljava/lang/String;

    .line 4
    .line 5
    const-string v1, "uberpatron"

    .line 6
    .line 7
    const-string v2, "fp"

    .line 8
    .line 9
    const v3, 0x7f020345

    .line 10
    .line 11
    .line 12
    const/4 v4, 0x2

    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v7, 0x0

    .line 16
    packed-switch p2, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    :pswitch_0
    goto/16 :goto_11

    .line 20
    .line 21
    :pswitch_1
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    instance-of p3, p2, Lׅ/m81;

    .line 26
    .line 27
    if-eqz p3, :cond_5

    .line 28
    .line 29
    iget-boolean p3, p0, Lׅ/kd;->с:Z

    .line 30
    .line 31
    const p4, 0x7f080893

    .line 32
    .line 33
    .line 34
    if-nez p3, :cond_4

    .line 35
    .line 36
    sget-object p3, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 37
    .line 38
    iget p3, p3, Lׅ/zf0;->А:I

    .line 39
    .line 40
    const/16 p5, 0xe5

    .line 41
    .line 42
    if-lt p3, p5, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    new-instance p3, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 46
    .line 47
    check-cast p2, Lׅ/m81;

    .line 48
    .line 49
    invoke-direct {p3, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p3, p4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    new-instance p3, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    const p4, 0x7f0802b1

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p4

    .line 65
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-boolean p4, p0, Lׅ/kd;->a:Z

    .line 69
    .line 70
    if-nez p4, :cond_1

    .line 71
    .line 72
    iget p4, p0, Lׅ/kd;->b:I

    .line 73
    .line 74
    if-lez p4, :cond_3

    .line 75
    .line 76
    :cond_1
    const-string p4, "\n\n"

    .line 77
    .line 78
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const p4, 0x7f080894

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p4

    .line 88
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    iget-boolean p4, p0, Lׅ/kd;->a:Z

    .line 92
    .line 93
    const-string p5, "\n\u2022 "

    .line 94
    .line 95
    if-eqz p4, :cond_2

    .line 96
    .line 97
    invoke-virtual {p3, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const p4, 0x7f08027a

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p4

    .line 107
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    :cond_2
    iget p4, p0, Lׅ/kd;->b:I

    .line 111
    .line 112
    if-lez p4, :cond_3

    .line 113
    .line 114
    invoke-virtual {p3, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    iget p4, p0, Lׅ/kd;->b:I

    .line 118
    .line 119
    const-string p5, "x"

    .line 120
    .line 121
    invoke-static {p4, p5}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p4

    .line 125
    new-array p5, v5, [Ljava/lang/Object;

    .line 126
    .line 127
    aput-object p4, p5, v7

    .line 128
    .line 129
    const p4, 0x7f080a4b

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, p4, p5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    :cond_3
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p1, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setIcon(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_4
    :goto_0
    new-instance p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 156
    .line 157
    check-cast p2, Lׅ/m81;

    .line 158
    .line 159
    invoke-direct {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1, p4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    const p2, 0x7f08021e

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    const p2, 0x7f020344

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setIcon(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    const/16 p2, 0x7d0

    .line 181
    .line 182
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setAutoDismissDelay(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 187
    .line 188
    .line 189
    :cond_5
    :goto_1
    iput-boolean v7, p0, Lׅ/kd;->c:Z

    .line 190
    .line 191
    iput-boolean v7, p0, Lׅ/kd;->с:Z

    .line 192
    .line 193
    iput-boolean v7, p0, Lׅ/kd;->a:Z

    .line 194
    .line 195
    iput v7, p0, Lׅ/kd;->b:I

    .line 196
    .line 197
    invoke-virtual {p0}, Lׅ/kd;->y()V

    .line 198
    .line 199
    .line 200
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 201
    .line 202
    .line 203
    return-void

    .line 204
    :pswitch_2
    instance-of p1, p5, Ljava/lang/String;

    .line 205
    .line 206
    if-eqz p1, :cond_6

    .line 207
    .line 208
    check-cast p5, Ljava/lang/String;

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_6
    instance-of p1, p5, [Ljava/lang/Object;

    .line 212
    .line 213
    if-eqz p1, :cond_2d

    .line 214
    .line 215
    check-cast p5, [Ljava/lang/Object;

    .line 216
    .line 217
    instance-of p1, p5, [Ljava/lang/String;

    .line 218
    .line 219
    if-eqz p1, :cond_2d

    .line 220
    .line 221
    array-length p1, p5

    .line 222
    if-ne p1, v4, :cond_2d

    .line 223
    .line 224
    aget-object p1, p5, v7

    .line 225
    .line 226
    instance-of p2, p1, Ljava/lang/String;

    .line 227
    .line 228
    if-eqz p2, :cond_2d

    .line 229
    .line 230
    check-cast p1, Ljava/lang/String;

    .line 231
    .line 232
    aget-object p2, p5, v5

    .line 233
    .line 234
    move-object v6, p2

    .line 235
    check-cast v6, Ljava/lang/String;

    .line 236
    .line 237
    move-object p5, p1

    .line 238
    :goto_2
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    if-nez p1, :cond_7

    .line 243
    .line 244
    goto/16 :goto_11

    .line 245
    .line 246
    :cond_7
    const/4 p1, 0x7

    .line 247
    if-ne p4, p1, :cond_8

    .line 248
    .line 249
    iget-object p1, p0, Lׅ/kd;->f:Ljava/util/LinkedHashSet;

    .line 250
    .line 251
    invoke-interface {p1, p5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    goto :goto_4

    .line 255
    :cond_8
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    instance-of p2, p1, Lׅ/m81;

    .line 260
    .line 261
    if-eqz p2, :cond_d

    .line 262
    .line 263
    new-instance p2, Ljava/lang/StringBuilder;

    .line 264
    .line 265
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 266
    .line 267
    .line 268
    if-eqz v6, :cond_a

    .line 269
    .line 270
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 271
    .line 272
    .line 273
    move-result p3

    .line 274
    if-nez p3, :cond_9

    .line 275
    .line 276
    goto :goto_3

    .line 277
    :cond_9
    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    :cond_a
    :goto_3
    if-eqz p4, :cond_b

    .line 281
    .line 282
    const-string p3, " ["

    .line 283
    .line 284
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 288
    .line 289
    .line 290
    move-result-object p3

    .line 291
    invoke-static {p4, p3}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object p3

    .line 295
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    const-string p3, "]"

    .line 299
    .line 300
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    :cond_b
    new-instance p3, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 304
    .line 305
    check-cast p1, Lׅ/m81;

    .line 306
    .line 307
    invoke-direct {p3, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 308
    .line 309
    .line 310
    const p1, 0x7f08032d

    .line 311
    .line 312
    .line 313
    invoke-virtual {p3, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {p3, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setIcon(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 317
    .line 318
    .line 319
    const/16 p1, 0x1388

    .line 320
    .line 321
    invoke-virtual {p3, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setAutoDismissDelay(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->length()I

    .line 325
    .line 326
    .line 327
    move-result p1

    .line 328
    if-lez p1, :cond_c

    .line 329
    .line 330
    invoke-virtual {p3, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 331
    .line 332
    .line 333
    :cond_c
    invoke-virtual {p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 334
    .line 335
    .line 336
    :cond_d
    :goto_4
    invoke-virtual {p0}, Lׅ/kd;->y()V

    .line 337
    .line 338
    .line 339
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 340
    .line 341
    .line 342
    return-void

    .line 343
    :pswitch_3
    if-eqz p3, :cond_e

    .line 344
    .line 345
    const/4 p1, 0x1

    .line 346
    goto :goto_5

    .line 347
    :cond_e
    const/4 p1, 0x0

    .line 348
    :goto_5
    if-eqz p1, :cond_f

    .line 349
    .line 350
    iput v4, p0, Lׅ/kd;->h:I

    .line 351
    .line 352
    iput-object v6, p0, Lׅ/kd;->d:Ljava/lang/String;

    .line 353
    .line 354
    iput-boolean v7, p0, Lׅ/kd;->e:Z

    .line 355
    .line 356
    :cond_f
    iget-boolean p2, p0, Lׅ/kd;->c:Z

    .line 357
    .line 358
    if-eqz p2, :cond_10

    .line 359
    .line 360
    if-eqz p1, :cond_11

    .line 361
    .line 362
    :cond_10
    iput-boolean v5, p0, Lׅ/kd;->c:Z

    .line 363
    .line 364
    invoke-virtual {p0}, Lׅ/kd;->y()V

    .line 365
    .line 366
    .line 367
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 368
    .line 369
    .line 370
    :cond_11
    invoke-virtual {p0}, Lׅ/kd;->Х()V

    .line 371
    .line 372
    .line 373
    return-void

    .line 374
    :pswitch_4
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 375
    .line 376
    .line 377
    move-result-object p1

    .line 378
    instance-of p2, p1, Lׅ/m81;

    .line 379
    .line 380
    if-eqz p2, :cond_12

    .line 381
    .line 382
    new-instance p2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 383
    .line 384
    check-cast p1, Lׅ/m81;

    .line 385
    .line 386
    invoke-direct {p2, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 387
    .line 388
    .line 389
    const p1, 0x7f0803e3

    .line 390
    .line 391
    .line 392
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 393
    .line 394
    .line 395
    move-result-object p1

    .line 396
    const p2, 0x7f08032e

    .line 397
    .line 398
    .line 399
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 400
    .line 401
    .line 402
    move-result-object p1

    .line 403
    invoke-virtual {p1, v3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setIcon(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 404
    .line 405
    .line 406
    move-result-object p1

    .line 407
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 408
    .line 409
    .line 410
    :cond_12
    iput-boolean v7, p0, Lׅ/kd;->c:Z

    .line 411
    .line 412
    iput-boolean v7, p0, Lׅ/kd;->с:Z

    .line 413
    .line 414
    iput-boolean v7, p0, Lׅ/kd;->a:Z

    .line 415
    .line 416
    iput v7, p0, Lׅ/kd;->b:I

    .line 417
    .line 418
    invoke-virtual {p0}, Lׅ/kd;->y()V

    .line 419
    .line 420
    .line 421
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 422
    .line 423
    .line 424
    return-void

    .line 425
    :pswitch_5
    instance-of p2, p5, Ljava/lang/String;

    .line 426
    .line 427
    if-nez p2, :cond_13

    .line 428
    .line 429
    goto/16 :goto_11

    .line 430
    .line 431
    :cond_13
    if-ne p4, v5, :cond_14

    .line 432
    .line 433
    const/4 p2, 0x1

    .line 434
    goto :goto_6

    .line 435
    :cond_14
    const/4 p2, 0x0

    .line 436
    :goto_6
    if-nez p2, :cond_15

    .line 437
    .line 438
    iput-boolean v7, p0, Lׅ/kd;->c:Z

    .line 439
    .line 440
    :cond_15
    move-object p4, p5

    .line 441
    check-cast p4, Ljava/lang/String;

    .line 442
    .line 443
    invoke-static {p4, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 444
    .line 445
    .line 446
    move-result v2

    .line 447
    if-eqz v2, :cond_17

    .line 448
    .line 449
    if-eqz p2, :cond_16

    .line 450
    .line 451
    iput-boolean v5, p0, Lׅ/kd;->a:Z

    .line 452
    .line 453
    :cond_16
    const/4 p2, 0x0

    .line 454
    const/4 p3, 0x0

    .line 455
    goto :goto_a

    .line 456
    :cond_17
    invoke-static {p4, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 457
    .line 458
    .line 459
    move-result p4

    .line 460
    if-eqz p4, :cond_19

    .line 461
    .line 462
    if-lez p3, :cond_1b

    .line 463
    .line 464
    if-eqz p2, :cond_18

    .line 465
    .line 466
    sget-object p2, Lׅ/ji0;->a:Lׅ/yf0;

    .line 467
    .line 468
    invoke-virtual {p2, p3}, Lׅ/zf0;->у(I)V

    .line 469
    .line 470
    .line 471
    iput p3, p0, Lׅ/kd;->b:I

    .line 472
    .line 473
    goto :goto_7

    .line 474
    :cond_18
    sget-object p2, Lׅ/ji0;->a:Lׅ/yf0;

    .line 475
    .line 476
    iget p4, p2, Lׅ/zf0;->А:I

    .line 477
    .line 478
    add-int/2addr p4, p3

    .line 479
    invoke-virtual {p2, p4}, Lׅ/zf0;->у(I)V

    .line 480
    .line 481
    .line 482
    :goto_7
    sget-object p2, Lׅ/ji0;->Н:Lׅ/ji0;

    .line 483
    .line 484
    invoke-virtual {p2, v7}, Lׅ/m30;->c(Z)V

    .line 485
    .line 486
    .line 487
    const/4 p2, 0x1

    .line 488
    :goto_8
    const/4 p3, 0x0

    .line 489
    :goto_9
    const/4 v5, 0x0

    .line 490
    goto :goto_a

    .line 491
    :cond_19
    invoke-virtual {p5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 492
    .line 493
    .line 494
    move-result p3

    .line 495
    if-eqz p3, :cond_1b

    .line 496
    .line 497
    if-eqz p2, :cond_1a

    .line 498
    .line 499
    iput-boolean v5, p0, Lׅ/kd;->с:Z

    .line 500
    .line 501
    :cond_1a
    const/4 p2, 0x0

    .line 502
    const/4 p3, 0x1

    .line 503
    goto :goto_9

    .line 504
    :cond_1b
    const/4 p2, 0x0

    .line 505
    goto :goto_8

    .line 506
    :goto_a
    invoke-virtual {p0}, Lׅ/kd;->y()V

    .line 507
    .line 508
    .line 509
    if-eqz p2, :cond_1c

    .line 510
    .line 511
    or-int/lit8 v5, v5, 0x2

    .line 512
    .line 513
    :cond_1c
    if-eqz p3, :cond_1d

    .line 514
    .line 515
    or-int/lit8 v5, v5, 0x4

    .line 516
    .line 517
    :cond_1d
    iget-object p2, p0, Lׅ/kd;->j:Lcom/maxmpz/widget/MsgBus;

    .line 518
    .line 519
    const p3, 0x7f0d0669

    .line 520
    .line 521
    .line 522
    invoke-interface {p2, p3, v5, v7, v6}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    const p2, 0x7f0d015b

    .line 526
    .line 527
    .line 528
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 529
    .line 530
    .line 531
    move-result-object p1

    .line 532
    const p2, 0x7f0d018b

    .line 533
    .line 534
    .line 535
    invoke-interface {p1, p2, v7, v7, v6}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 536
    .line 537
    .line 538
    return-void

    .line 539
    :pswitch_6
    instance-of p1, p5, Ljava/lang/String;

    .line 540
    .line 541
    if-eqz p1, :cond_2d

    .line 542
    .line 543
    check-cast p5, Ljava/lang/String;

    .line 544
    .line 545
    invoke-static {p5, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 546
    .line 547
    .line 548
    move-result p1

    .line 549
    if-eqz p1, :cond_1e

    .line 550
    .line 551
    iput-boolean v5, p0, Lׅ/kd;->О:Z

    .line 552
    .line 553
    goto :goto_b

    .line 554
    :cond_1e
    invoke-static {p5, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 555
    .line 556
    .line 557
    move-result p1

    .line 558
    if-eqz p1, :cond_1f

    .line 559
    .line 560
    iput-boolean v5, p0, Lׅ/kd;->O:Z

    .line 561
    .line 562
    goto :goto_b

    .line 563
    :cond_1f
    invoke-virtual {p5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 564
    .line 565
    .line 566
    move-result p1

    .line 567
    if-eqz p1, :cond_2d

    .line 568
    .line 569
    iput-boolean v5, p0, Lׅ/kd;->С:Z

    .line 570
    .line 571
    :goto_b
    invoke-virtual {p0}, Lׅ/kd;->y()V

    .line 572
    .line 573
    .line 574
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 575
    .line 576
    .line 577
    return-void

    .line 578
    :pswitch_7
    instance-of p1, p5, Ljava/lang/String;

    .line 579
    .line 580
    if-eqz p1, :cond_20

    .line 581
    .line 582
    move-object v6, p5

    .line 583
    check-cast v6, Ljava/lang/String;

    .line 584
    .line 585
    :cond_20
    if-eqz v6, :cond_24

    .line 586
    .line 587
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 588
    .line 589
    .line 590
    move-result p1

    .line 591
    if-nez p1, :cond_21

    .line 592
    .line 593
    goto :goto_c

    .line 594
    :cond_21
    invoke-static {v6, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 595
    .line 596
    .line 597
    move-result p1

    .line 598
    if-eqz p1, :cond_22

    .line 599
    .line 600
    iput-boolean v7, p0, Lׅ/kd;->О:Z

    .line 601
    .line 602
    goto :goto_d

    .line 603
    :cond_22
    invoke-static {v6, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 604
    .line 605
    .line 606
    move-result p1

    .line 607
    if-eqz p1, :cond_23

    .line 608
    .line 609
    iput-boolean v7, p0, Lׅ/kd;->O:Z

    .line 610
    .line 611
    goto :goto_d

    .line 612
    :cond_23
    invoke-virtual {v6, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 613
    .line 614
    .line 615
    move-result p1

    .line 616
    if-eqz p1, :cond_25

    .line 617
    .line 618
    iput-boolean v7, p0, Lׅ/kd;->С:Z

    .line 619
    .line 620
    goto :goto_d

    .line 621
    :cond_24
    :goto_c
    iput-boolean v7, p0, Lׅ/kd;->О:Z

    .line 622
    .line 623
    iput-boolean v7, p0, Lׅ/kd;->O:Z

    .line 624
    .line 625
    iput-boolean v7, p0, Lׅ/kd;->С:Z

    .line 626
    .line 627
    :cond_25
    :goto_d
    invoke-virtual {p0}, Lׅ/kd;->y()V

    .line 628
    .line 629
    .line 630
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 631
    .line 632
    .line 633
    return-void

    .line 634
    :pswitch_8
    if-eqz p4, :cond_26

    .line 635
    .line 636
    goto :goto_e

    .line 637
    :cond_26
    const/4 v5, 0x0

    .line 638
    :goto_e
    instance-of p1, p5, Ljava/lang/String;

    .line 639
    .line 640
    if-eqz p1, :cond_27

    .line 641
    .line 642
    move-object v6, p5

    .line 643
    check-cast v6, Ljava/lang/String;

    .line 644
    .line 645
    :cond_27
    const/4 p1, 0x4

    .line 646
    iput p1, p0, Lׅ/kd;->h:I

    .line 647
    .line 648
    if-eqz v6, :cond_29

    .line 649
    .line 650
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 651
    .line 652
    .line 653
    move-result p1

    .line 654
    if-nez p1, :cond_28

    .line 655
    .line 656
    goto :goto_f

    .line 657
    :cond_28
    iput-object v6, p0, Lׅ/kd;->d:Ljava/lang/String;

    .line 658
    .line 659
    iput-boolean v5, p0, Lׅ/kd;->e:Z

    .line 660
    .line 661
    :cond_29
    :goto_f
    invoke-virtual {p0}, Lׅ/kd;->y()V

    .line 662
    .line 663
    .line 664
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 665
    .line 666
    .line 667
    invoke-virtual {p0, v5}, Lׅ/kd;->A(Z)V

    .line 668
    .line 669
    .line 670
    return-void

    .line 671
    :pswitch_9
    instance-of p1, p5, Ljava/util/ArrayList;

    .line 672
    .line 673
    if-eqz p1, :cond_2d

    .line 674
    .line 675
    move-object p1, p5

    .line 676
    check-cast p1, Ljava/util/ArrayList;

    .line 677
    .line 678
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 679
    .line 680
    .line 681
    move-result p2

    .line 682
    if-lez p2, :cond_2d

    .line 683
    .line 684
    check-cast p5, Ljava/lang/Iterable;

    .line 685
    .line 686
    instance-of p2, p5, Ljava/util/Collection;

    .line 687
    .line 688
    if-eqz p2, :cond_2a

    .line 689
    .line 690
    move-object p2, p5

    .line 691
    check-cast p2, Ljava/util/Collection;

    .line 692
    .line 693
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 694
    .line 695
    .line 696
    move-result p2

    .line 697
    if-eqz p2, :cond_2a

    .line 698
    .line 699
    goto :goto_10

    .line 700
    :cond_2a
    invoke-interface {p5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 701
    .line 702
    .line 703
    move-result-object p2

    .line 704
    :cond_2b
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 705
    .line 706
    .line 707
    move-result p3

    .line 708
    if-eqz p3, :cond_2c

    .line 709
    .line 710
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object p3

    .line 714
    instance-of p3, p3, Landroid/os/Bundle;

    .line 715
    .line 716
    if-nez p3, :cond_2b

    .line 717
    .line 718
    goto :goto_11

    .line 719
    :cond_2c
    :goto_10
    invoke-virtual {p0, p1}, Lׅ/kd;->B(Ljava/util/ArrayList;)V

    .line 720
    .line 721
    .line 722
    :cond_2d
    :goto_11
    return-void

    .line 723
    :pswitch_a
    iget p1, p0, Lׅ/kd;->h:I

    .line 724
    .line 725
    if-ne p1, v5, :cond_2e

    .line 726
    .line 727
    invoke-virtual {p0}, Lׅ/kd;->В()V

    .line 728
    .line 729
    .line 730
    return-void

    .line 731
    :cond_2e
    invoke-virtual {p0}, Lׅ/kd;->y()V

    .line 732
    .line 733
    .line 734
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 735
    .line 736
    .line 737
    return-void

    .line 738
    nop

    .line 739
    :pswitch_data_0
    .packed-switch 0xf0d0154
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public x()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/kd;->h:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-boolean v0, p0, Lׅ/kd;->e:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lׅ/kd;->e:Z

    .line 12
    .line 13
    iput v0, p0, Lׅ/kd;->h:I

    .line 14
    .line 15
    :cond_0
    iget v0, p0, Lׅ/kd;->h:I

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput v0, p0, Lׅ/kd;->h:I

    .line 21
    .line 22
    iget-object v0, p0, Lׅ/kd;->i:Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lׅ/kd;->В()V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public final y()V
    .locals 10

    .line 1
    sget-object v0, Lׅ/mi0;->В:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    const/4 v3, 0x3

    .line 9
    invoke-static {v0, v3}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    const/4 v5, 0x2

    .line 14
    invoke-static {v0, v5}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 15
    .line 16
    .line 17
    move-result v6

    .line 18
    const/4 v7, 0x4

    .line 19
    invoke-static {v0, v7}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v8, 0x0

    .line 24
    iput-boolean v8, p0, Lׅ/kd;->K:Z

    .line 25
    .line 26
    iput-boolean v8, p0, Lׅ/kd;->Р:Z

    .line 27
    .line 28
    iput-boolean v8, p0, Lׅ/kd;->P:Z

    .line 29
    .line 30
    iput-boolean v8, p0, Lׅ/kd;->р:Z

    .line 31
    .line 32
    iput-boolean v8, p0, Lׅ/kd;->H:Z

    .line 33
    .line 34
    iput-boolean v8, p0, Lׅ/kd;->p:Z

    .line 35
    .line 36
    iput v6, p0, Lׅ/kd;->о:I

    .line 37
    .line 38
    iput v0, p0, Lׅ/kd;->o:I

    .line 39
    .line 40
    const/16 v9, 0xe5

    .line 41
    .line 42
    if-ge v2, v9, :cond_0

    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    if-eq v4, v1, :cond_8

    .line 46
    .line 47
    if-eq v4, v5, :cond_6

    .line 48
    .line 49
    if-eq v4, v3, :cond_5

    .line 50
    .line 51
    if-eq v4, v7, :cond_3

    .line 52
    .line 53
    const/4 v2, 0x5

    .line 54
    if-eq v4, v2, :cond_2

    .line 55
    .line 56
    if-lt v6, v0, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 v1, 0x0

    .line 60
    :goto_0
    iput-boolean v1, p0, Lׅ/kd;->H:Z

    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    iput-boolean v1, p0, Lׅ/kd;->Р:Z

    .line 64
    .line 65
    iput-boolean v1, p0, Lׅ/kd;->p:Z

    .line 66
    .line 67
    return-void

    .line 68
    :cond_3
    iput-boolean v1, p0, Lׅ/kd;->K:Z

    .line 69
    .line 70
    iput-boolean v1, p0, Lׅ/kd;->р:Z

    .line 71
    .line 72
    if-lt v6, v0, :cond_4

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_4
    const/4 v1, 0x0

    .line 76
    :goto_1
    iput-boolean v1, p0, Lׅ/kd;->H:Z

    .line 77
    .line 78
    return-void

    .line 79
    :cond_5
    iput-boolean v1, p0, Lׅ/kd;->Р:Z

    .line 80
    .line 81
    iput-boolean v1, p0, Lׅ/kd;->р:Z

    .line 82
    .line 83
    return-void

    .line 84
    :cond_6
    iput-boolean v1, p0, Lׅ/kd;->K:Z

    .line 85
    .line 86
    iput-boolean v1, p0, Lׅ/kd;->P:Z

    .line 87
    .line 88
    if-lt v6, v0, :cond_7

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_7
    const/4 v1, 0x0

    .line 92
    :goto_2
    iput-boolean v1, p0, Lׅ/kd;->H:Z

    .line 93
    .line 94
    return-void

    .line 95
    :cond_8
    iput-boolean v1, p0, Lׅ/kd;->Р:Z

    .line 96
    .line 97
    iput-boolean v1, p0, Lׅ/kd;->P:Z

    .line 98
    .line 99
    return-void
.end method

.method public final В()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/kd;->h:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x2

    .line 8
    iput v0, p0, Lׅ/kd;->h:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/kd;->y()V

    .line 11
    .line 12
    .line 13
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lׅ/kd;->A:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    new-instance v0, Lׅ/О;

    .line 21
    .line 22
    const/4 v1, 0x5

    .line 23
    invoke-direct {v0, v1, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    sget-object v1, Lׅ/ty1;->А:Lcom/maxmpz/app/base/BaseApplication;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const-string v2, "__Executors"

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v2, "null cannot be cast to non-null type com.maxmpz.async.Executors"

    .line 41
    .line 42
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    check-cast v1, Lׅ/e10;

    .line 46
    .line 47
    new-instance v2, Lׅ/r8;

    .line 48
    .line 49
    const/16 v3, 0xa

    .line 50
    .line 51
    invoke-direct {v2, v3, v0}, Lׅ/r8;-><init>(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Lׅ/e10;->A()Lׅ/hd;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, v2, Lׅ/ez0;->X:Lׅ/a10;

    .line 59
    .line 60
    new-instance v0, Lׅ/sy1;

    .line 61
    .line 62
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, v0}, Lׅ/ez0;->х(Ljava/lang/Object;)Lׅ/ez0;

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    const-string v0, "app"

    .line 70
    .line 71
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const/4 v0, 0x0

    .line 75
    throw v0

    .line 76
    :cond_2
    :goto_0
    return-void
.end method

.method public Х()V
    .locals 0

    .line 1
    return-void
.end method

.method public х()V
    .locals 0

    .line 1
    return-void
.end method
