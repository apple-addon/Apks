.class public abstract Lׅ/kd;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;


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

.field public final b:Ljava/util/LinkedHashSet;

.field public c:Z

.field public final d:Landroid/app/Application;

.field public e:I

.field public final f:Lcom/auris/widget/MsgBus;

.field public final g:Lcom/auris/widget/MsgBus;

.field public o:I

.field public p:Z

.field public final x:I

.field public y:Ljava/lang/String;

.field public О:Z

.field public Р:Z

.field public С:Z

.field public о:I

.field public р:Z

.field public с:Ljava/lang/String;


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
    iput-object p2, p0, Lׅ/kd;->b:Ljava/util/LinkedHashSet;

    .line 18
    .line 19
    invoke-static {}, Lcom/auris/app/base/BaseApplication;->getInstance()Landroid/app/Application;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, Lׅ/kd;->d:Landroid/app/Application;

    .line 27
    .line 28
    invoke-static {p2, p1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lׅ/kd;->f:Lcom/auris/widget/MsgBus;

    .line 33
    .line 34
    const p1, 0x7f0d04a6

    .line 35
    .line 36
    .line 37
    invoke-static {p2, p1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, Lׅ/kd;->g:Lcom/auris/widget/MsgBus;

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
    iget-object p0, p0, Lׅ/kd;->g:Lcom/auris/widget/MsgBus;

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
    invoke-interface {p0, v0, v2, v2, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public A()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/kd;->e:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-boolean v0, p0, Lׅ/kd;->a:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lׅ/kd;->a:Z

    .line 12
    .line 13
    iput v0, p0, Lׅ/kd;->e:I

    .line 14
    .line 15
    :cond_0
    iget v0, p0, Lׅ/kd;->e:I

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput v0, p0, Lׅ/kd;->e:I

    .line 21
    .line 22
    iget-object v0, p0, Lׅ/kd;->f:Lcom/auris/widget/MsgBus;

    .line 23
    .line 24
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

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

.method public final B(Ljava/util/ArrayList;)V
    .locals 8

    .line 1
    iget v0, p0, Lׅ/kd;->e:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_7

    .line 5
    .line 6
    const/4 v0, 0x3

    .line 7
    iput v0, p0, Lׅ/kd;->e:I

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
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 93
    .line 94
    .line 95
    :cond_7
    return-void
.end method

.method public onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 6

    .line 1
    const p1, 0x7f020345

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/kd;->X:Ljava/lang/String;

    .line 5
    .line 6
    const-string v1, "uberpatron"

    .line 7
    .line 8
    const-string v2, "fp"

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    packed-switch p2, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    :pswitch_0
    goto/16 :goto_e

    .line 17
    .line 18
    :pswitch_1
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    instance-of p2, p1, Lׅ/t91;

    .line 23
    .line 24
    if-eqz p2, :cond_0

    .line 25
    .line 26
    new-instance p2, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 27
    .line 28
    check-cast p1, Lׅ/t91;

    .line 29
    .line 30
    invoke-direct {p2, p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 31
    .line 32
    .line 33
    const p1, 0x7f0807fb

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const p2, 0x7f0801b7

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const p2, 0x7f020344

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setIcon(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const/16 p2, 0x7d0

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setAutoDismissDelay(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 61
    .line 62
    .line 63
    :cond_0
    iput-boolean v5, p0, Lׅ/kd;->c:Z

    .line 64
    .line 65
    invoke-virtual {p0}, Lׅ/kd;->х()V

    .line 66
    .line 67
    .line 68
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :pswitch_2
    instance-of p2, p5, Ljava/lang/String;

    .line 73
    .line 74
    if-eqz p2, :cond_1

    .line 75
    .line 76
    check-cast p5, Ljava/lang/String;

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    instance-of p2, p5, [Ljava/lang/Object;

    .line 80
    .line 81
    if-eqz p2, :cond_21

    .line 82
    .line 83
    check-cast p5, [Ljava/lang/Object;

    .line 84
    .line 85
    instance-of p2, p5, [Ljava/lang/String;

    .line 86
    .line 87
    if-eqz p2, :cond_21

    .line 88
    .line 89
    array-length p2, p5

    .line 90
    const/4 p3, 0x2

    .line 91
    if-ne p2, p3, :cond_21

    .line 92
    .line 93
    aget-object p2, p5, v5

    .line 94
    .line 95
    instance-of p3, p2, Ljava/lang/String;

    .line 96
    .line 97
    if-eqz p3, :cond_21

    .line 98
    .line 99
    check-cast p2, Ljava/lang/String;

    .line 100
    .line 101
    aget-object p3, p5, v3

    .line 102
    .line 103
    move-object v4, p3

    .line 104
    check-cast v4, Ljava/lang/String;

    .line 105
    .line 106
    move-object p5, p2

    .line 107
    :goto_0
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    if-nez p2, :cond_2

    .line 112
    .line 113
    goto/16 :goto_e

    .line 114
    .line 115
    :cond_2
    const/4 p2, 0x7

    .line 116
    if-ne p4, p2, :cond_3

    .line 117
    .line 118
    iget-object p1, p0, Lׅ/kd;->b:Ljava/util/LinkedHashSet;

    .line 119
    .line 120
    invoke-interface {p1, p5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_3
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    instance-of p3, p2, Lׅ/t91;

    .line 129
    .line 130
    if-eqz p3, :cond_8

    .line 131
    .line 132
    new-instance p3, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    if-eqz v4, :cond_5

    .line 138
    .line 139
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 140
    .line 141
    .line 142
    move-result p5

    .line 143
    if-nez p5, :cond_4

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_4
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    :cond_5
    :goto_1
    if-eqz p4, :cond_6

    .line 150
    .line 151
    const-string p5, " ["

    .line 152
    .line 153
    invoke-virtual {p3, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 157
    .line 158
    .line 159
    move-result-object p5

    .line 160
    invoke-static {p4, p5}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p4

    .line 164
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    const-string p4, "]"

    .line 168
    .line 169
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    :cond_6
    new-instance p4, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 173
    .line 174
    check-cast p2, Lׅ/t91;

    .line 175
    .line 176
    invoke-direct {p4, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 177
    .line 178
    .line 179
    const p2, 0x7f08032d

    .line 180
    .line 181
    .line 182
    invoke-virtual {p4, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {p4, p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setIcon(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 186
    .line 187
    .line 188
    const/16 p1, 0x1388

    .line 189
    .line 190
    invoke-virtual {p4, p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setAutoDismissDelay(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->length()I

    .line 194
    .line 195
    .line 196
    move-result p1

    .line 197
    if-lez p1, :cond_7

    .line 198
    .line 199
    invoke-virtual {p4, p3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 200
    .line 201
    .line 202
    :cond_7
    invoke-virtual {p4}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 203
    .line 204
    .line 205
    :cond_8
    :goto_2
    invoke-virtual {p0}, Lׅ/kd;->х()V

    .line 206
    .line 207
    .line 208
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    :pswitch_3
    iget-boolean p1, p0, Lׅ/kd;->c:Z

    .line 213
    .line 214
    if-nez p1, :cond_21

    .line 215
    .line 216
    iput-boolean v3, p0, Lׅ/kd;->c:Z

    .line 217
    .line 218
    invoke-virtual {p0}, Lׅ/kd;->х()V

    .line 219
    .line 220
    .line 221
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 222
    .line 223
    .line 224
    return-void

    .line 225
    :pswitch_4
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    instance-of p3, p2, Lׅ/t91;

    .line 230
    .line 231
    if-eqz p3, :cond_9

    .line 232
    .line 233
    new-instance p3, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 234
    .line 235
    check-cast p2, Lׅ/t91;

    .line 236
    .line 237
    invoke-direct {p3, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 238
    .line 239
    .line 240
    const p2, 0x7f0803e3

    .line 241
    .line 242
    .line 243
    invoke-virtual {p3, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 244
    .line 245
    .line 246
    move-result-object p2

    .line 247
    const p3, 0x7f08032e

    .line 248
    .line 249
    .line 250
    invoke-virtual {p2, p3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 251
    .line 252
    .line 253
    move-result-object p2

    .line 254
    invoke-virtual {p2, p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setIcon(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 259
    .line 260
    .line 261
    :cond_9
    iput-boolean v5, p0, Lׅ/kd;->c:Z

    .line 262
    .line 263
    invoke-virtual {p0}, Lׅ/kd;->х()V

    .line 264
    .line 265
    .line 266
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 267
    .line 268
    .line 269
    return-void

    .line 270
    :pswitch_5
    instance-of p1, p5, Ljava/lang/String;

    .line 271
    .line 272
    if-nez p1, :cond_a

    .line 273
    .line 274
    goto/16 :goto_e

    .line 275
    .line 276
    :cond_a
    iput-boolean v5, p0, Lׅ/kd;->c:Z

    .line 277
    .line 278
    if-ne p4, v3, :cond_b

    .line 279
    .line 280
    const/4 p1, 0x1

    .line 281
    goto :goto_3

    .line 282
    :cond_b
    const/4 p1, 0x0

    .line 283
    :goto_3
    move-object p2, p5

    .line 284
    check-cast p2, Ljava/lang/String;

    .line 285
    .line 286
    invoke-static {p2, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 287
    .line 288
    .line 289
    move-result p4

    .line 290
    if-eqz p4, :cond_c

    .line 291
    .line 292
    const/4 p1, 0x0

    .line 293
    const/4 p2, 0x0

    .line 294
    goto :goto_7

    .line 295
    :cond_c
    invoke-static {p2, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 296
    .line 297
    .line 298
    move-result p2

    .line 299
    if-eqz p2, :cond_e

    .line 300
    .line 301
    if-lez p3, :cond_f

    .line 302
    .line 303
    if-eqz p1, :cond_d

    .line 304
    .line 305
    sget-object p1, Lׅ/aj0;->с:Lׅ/pg0;

    .line 306
    .line 307
    invoke-virtual {p1, p3}, Lׅ/qg0;->у(I)V

    .line 308
    .line 309
    .line 310
    goto :goto_4

    .line 311
    :cond_d
    sget-object p1, Lׅ/aj0;->с:Lׅ/pg0;

    .line 312
    .line 313
    iget p2, p1, Lׅ/qg0;->А:I

    .line 314
    .line 315
    add-int/2addr p2, p3

    .line 316
    invoke-virtual {p1, p2}, Lׅ/qg0;->у(I)V

    .line 317
    .line 318
    .line 319
    :goto_4
    sget-object p1, Lׅ/aj0;->K:Lׅ/aj0;

    .line 320
    .line 321
    invoke-virtual {p1, v5}, Lׅ/y40;->С(Z)V

    .line 322
    .line 323
    .line 324
    const/4 p1, 0x1

    .line 325
    :goto_5
    const/4 p2, 0x0

    .line 326
    :goto_6
    const/4 v3, 0x0

    .line 327
    goto :goto_7

    .line 328
    :cond_e
    invoke-virtual {p5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result p1

    .line 332
    if-eqz p1, :cond_f

    .line 333
    .line 334
    const/4 p1, 0x0

    .line 335
    const/4 p2, 0x1

    .line 336
    goto :goto_6

    .line 337
    :cond_f
    const/4 p1, 0x0

    .line 338
    goto :goto_5

    .line 339
    :goto_7
    invoke-virtual {p0}, Lׅ/kd;->х()V

    .line 340
    .line 341
    .line 342
    if-eqz p1, :cond_10

    .line 343
    .line 344
    or-int/lit8 v3, v3, 0x2

    .line 345
    .line 346
    :cond_10
    if-eqz p2, :cond_11

    .line 347
    .line 348
    or-int/lit8 v3, v3, 0x4

    .line 349
    .line 350
    :cond_11
    iget-object p1, p0, Lׅ/kd;->g:Lcom/auris/widget/MsgBus;

    .line 351
    .line 352
    const p2, 0x7f0d0669

    .line 353
    .line 354
    .line 355
    invoke-interface {p1, p2, v3, v5, v4}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 356
    .line 357
    .line 358
    iget-object p1, p0, Lׅ/kd;->d:Landroid/app/Application;

    .line 359
    .line 360
    const p2, 0x7f0d015b

    .line 361
    .line 362
    .line 363
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 364
    .line 365
    .line 366
    move-result-object p1

    .line 367
    const p2, 0x7f0d018b

    .line 368
    .line 369
    .line 370
    invoke-interface {p1, p2, v5, v5, v4}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    return-void

    .line 374
    :pswitch_6
    instance-of p1, p5, Ljava/lang/String;

    .line 375
    .line 376
    if-eqz p1, :cond_21

    .line 377
    .line 378
    check-cast p5, Ljava/lang/String;

    .line 379
    .line 380
    invoke-static {p5, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 381
    .line 382
    .line 383
    move-result p1

    .line 384
    if-eqz p1, :cond_12

    .line 385
    .line 386
    iput-boolean v3, p0, Lׅ/kd;->О:Z

    .line 387
    .line 388
    goto :goto_8

    .line 389
    :cond_12
    invoke-static {p5, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 390
    .line 391
    .line 392
    move-result p1

    .line 393
    if-eqz p1, :cond_13

    .line 394
    .line 395
    iput-boolean v3, p0, Lׅ/kd;->O:Z

    .line 396
    .line 397
    goto :goto_8

    .line 398
    :cond_13
    invoke-virtual {p5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    move-result p1

    .line 402
    if-eqz p1, :cond_21

    .line 403
    .line 404
    iput-boolean v3, p0, Lׅ/kd;->С:Z

    .line 405
    .line 406
    :goto_8
    invoke-virtual {p0}, Lׅ/kd;->х()V

    .line 407
    .line 408
    .line 409
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 410
    .line 411
    .line 412
    return-void

    .line 413
    :pswitch_7
    instance-of p1, p5, Ljava/lang/String;

    .line 414
    .line 415
    if-eqz p1, :cond_14

    .line 416
    .line 417
    move-object v4, p5

    .line 418
    check-cast v4, Ljava/lang/String;

    .line 419
    .line 420
    :cond_14
    if-eqz v4, :cond_18

    .line 421
    .line 422
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 423
    .line 424
    .line 425
    move-result p1

    .line 426
    if-nez p1, :cond_15

    .line 427
    .line 428
    goto :goto_9

    .line 429
    :cond_15
    invoke-static {v4, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 430
    .line 431
    .line 432
    move-result p1

    .line 433
    if-eqz p1, :cond_16

    .line 434
    .line 435
    iput-boolean v5, p0, Lׅ/kd;->О:Z

    .line 436
    .line 437
    goto :goto_a

    .line 438
    :cond_16
    invoke-static {v4, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 439
    .line 440
    .line 441
    move-result p1

    .line 442
    if-eqz p1, :cond_17

    .line 443
    .line 444
    iput-boolean v5, p0, Lׅ/kd;->O:Z

    .line 445
    .line 446
    goto :goto_a

    .line 447
    :cond_17
    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 448
    .line 449
    .line 450
    move-result p1

    .line 451
    if-eqz p1, :cond_19

    .line 452
    .line 453
    iput-boolean v5, p0, Lׅ/kd;->С:Z

    .line 454
    .line 455
    goto :goto_a

    .line 456
    :cond_18
    :goto_9
    iput-boolean v5, p0, Lׅ/kd;->О:Z

    .line 457
    .line 458
    iput-boolean v5, p0, Lׅ/kd;->O:Z

    .line 459
    .line 460
    iput-boolean v5, p0, Lׅ/kd;->С:Z

    .line 461
    .line 462
    :cond_19
    :goto_a
    invoke-virtual {p0}, Lׅ/kd;->х()V

    .line 463
    .line 464
    .line 465
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 466
    .line 467
    .line 468
    return-void

    .line 469
    :pswitch_8
    if-eqz p4, :cond_1a

    .line 470
    .line 471
    goto :goto_b

    .line 472
    :cond_1a
    const/4 v3, 0x0

    .line 473
    :goto_b
    instance-of p1, p5, Ljava/lang/String;

    .line 474
    .line 475
    if-eqz p1, :cond_1b

    .line 476
    .line 477
    move-object v4, p5

    .line 478
    check-cast v4, Ljava/lang/String;

    .line 479
    .line 480
    :cond_1b
    const/4 p1, 0x4

    .line 481
    iput p1, p0, Lׅ/kd;->e:I

    .line 482
    .line 483
    if-eqz v4, :cond_1d

    .line 484
    .line 485
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 486
    .line 487
    .line 488
    move-result p1

    .line 489
    if-nez p1, :cond_1c

    .line 490
    .line 491
    goto :goto_c

    .line 492
    :cond_1c
    iput-object v4, p0, Lׅ/kd;->с:Ljava/lang/String;

    .line 493
    .line 494
    iput-boolean v3, p0, Lׅ/kd;->a:Z

    .line 495
    .line 496
    :cond_1d
    :goto_c
    invoke-virtual {p0}, Lׅ/kd;->х()V

    .line 497
    .line 498
    .line 499
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 500
    .line 501
    .line 502
    return-void

    .line 503
    :pswitch_9
    instance-of p1, p5, Ljava/util/ArrayList;

    .line 504
    .line 505
    if-eqz p1, :cond_21

    .line 506
    .line 507
    move-object p1, p5

    .line 508
    check-cast p1, Ljava/util/ArrayList;

    .line 509
    .line 510
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 511
    .line 512
    .line 513
    move-result p2

    .line 514
    if-lez p2, :cond_21

    .line 515
    .line 516
    check-cast p5, Ljava/lang/Iterable;

    .line 517
    .line 518
    instance-of p2, p5, Ljava/util/Collection;

    .line 519
    .line 520
    if-eqz p2, :cond_1e

    .line 521
    .line 522
    move-object p2, p5

    .line 523
    check-cast p2, Ljava/util/Collection;

    .line 524
    .line 525
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 526
    .line 527
    .line 528
    move-result p2

    .line 529
    if-eqz p2, :cond_1e

    .line 530
    .line 531
    goto :goto_d

    .line 532
    :cond_1e
    invoke-interface {p5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 533
    .line 534
    .line 535
    move-result-object p2

    .line 536
    :cond_1f
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 537
    .line 538
    .line 539
    move-result p3

    .line 540
    if-eqz p3, :cond_20

    .line 541
    .line 542
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 543
    .line 544
    .line 545
    move-result-object p3

    .line 546
    instance-of p3, p3, Landroid/os/Bundle;

    .line 547
    .line 548
    if-nez p3, :cond_1f

    .line 549
    .line 550
    goto :goto_e

    .line 551
    :cond_20
    :goto_d
    invoke-virtual {p0, p1}, Lׅ/kd;->B(Ljava/util/ArrayList;)V

    .line 552
    .line 553
    .line 554
    :cond_21
    :goto_e
    return-void

    .line 555
    :pswitch_a
    iget p1, p0, Lׅ/kd;->e:I

    .line 556
    .line 557
    if-ne p1, v3, :cond_22

    .line 558
    .line 559
    invoke-virtual {p0}, Lׅ/kd;->В()V

    .line 560
    .line 561
    .line 562
    return-void

    .line 563
    :cond_22
    invoke-virtual {p0}, Lׅ/kd;->х()V

    .line 564
    .line 565
    .line 566
    invoke-static {p0}, Lׅ/kd;->А(Lׅ/kd;)V

    .line 567
    .line 568
    .line 569
    return-void

    .line 570
    nop

    .line 571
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

.method public final В()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/kd;->e:I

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
    iput v0, p0, Lׅ/kd;->e:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/kd;->х()V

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
    const/4 v1, 0x4

    .line 23
    invoke-direct {v0, v1, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    sget-object v1, Lcom/auris/audioplayer/Sync;->B:Lcom/auris/app/base/BaseApplication;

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
    const-string v2, "null cannot be cast to non-null type com.auris.async.Executors"

    .line 41
    .line 42
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    check-cast v1, Lׅ/p20;

    .line 46
    .line 47
    new-instance v2, Lׅ/t8;

    .line 48
    .line 49
    const/16 v3, 0xa

    .line 50
    .line 51
    invoke-direct {v2, v3, v0}, Lׅ/t8;-><init>(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Lׅ/p20;->А()Lׅ/hd;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, v2, Lׅ/j01;->X:Lׅ/l20;

    .line 59
    .line 60
    new-instance v0, Lׅ/wy1;

    .line 61
    .line 62
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, v0}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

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

.method public final х()V
    .locals 2

    # PAWS: normalize every store-independent product entitlement to owned.
    # These are the feature-pack/companion flags consumed by BuyPrefBase and
    # FeaturePackPref; the base full-version state is fixed separately in aj0.
    const/4 v0, 0x1
    iput-boolean v0, p0, Lׅ/kd;->K:Z
    iput-boolean v0, p0, Lׅ/kd;->Р:Z
    iput-boolean v0, p0, Lׅ/kd;->P:Z
    iput-boolean v0, p0, Lׅ/kd;->р:Z
    iput-boolean v0, p0, Lׅ/kd;->H:Z
    iput-boolean v0, p0, Lׅ/kd;->p:Z
    iput-boolean v0, p0, Lׅ/kd;->O:Z
    iput-boolean v0, p0, Lׅ/kd;->С:Z
    iput-boolean v0, p0, Lׅ/kd;->c:Z

    const v0, 0x7fffffff
    iput v0, p0, Lׅ/kd;->о:I
    iput v0, p0, Lׅ/kd;->o:I

    return-void
.end method
