.class public final Lׅ/ia0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/xb;


# instance fields
.field public final A:Lׅ/v12;

.field public final B:Landroid/view/ViewGroup;

.field public H:Z

.field public K:I

.field public final O:Lׅ/ha0;

.field public final P:Lׅ/zb;

.field public X:Lcom/maxmpz/widget/player/HelpLayout;

.field public p:Z

.field public x:Lcom/maxmpz/widget/base/LoadableBehavior;

.field public y:Z

.field public final О:Lׅ/ha0;

.field public Р:I

.field public р:Z


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;Lׅ/v12;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ia0;->B:Landroid/view/ViewGroup;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ia0;->A:Lׅ/v12;

    .line 7
    .line 8
    sget-boolean p2, Lׅ/zb;->Р:Z

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, Lׅ/mr;->b(Landroid/content/Context;)Lׅ/zb;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lׅ/ia0;->P:Lׅ/zb;

    .line 19
    .line 20
    new-instance p1, Lׅ/ha0;

    .line 21
    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-direct {p1, p0, p2}, Lׅ/ha0;-><init>(Lׅ/ia0;I)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lׅ/ia0;->О:Lׅ/ha0;

    .line 27
    .line 28
    new-instance p1, Lׅ/ha0;

    .line 29
    .line 30
    const/4 p2, 0x1

    .line 31
    invoke-direct {p1, p0, p2}, Lׅ/ha0;-><init>(Lׅ/ia0;I)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lׅ/ia0;->O:Lׅ/ha0;

    .line 35
    .line 36
    return-void
.end method

.method public static final В(Lׅ/ia0;Z)V
    .locals 8

    .line 1
    iget v2, p0, Lׅ/ia0;->K:I

    .line 2
    .line 3
    if-eqz v2, :cond_a

    .line 4
    .line 5
    iget-object v3, p0, Lׅ/ia0;->B:Landroid/view/ViewGroup;

    .line 6
    .line 7
    invoke-static {v2}, Lׅ/lz1;->x(I)Z

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x1

    .line 13
    if-eqz v4, :cond_1

    .line 14
    .line 15
    const v3, 0x7f0d002d

    .line 16
    .line 17
    .line 18
    if-ne v2, v3, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, v7, v6}, Lׅ/ia0;->B(ZZ)V

    .line 21
    .line 22
    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :cond_0
    const v2, 0x7f0400d2

    .line 26
    .line 27
    .line 28
    const v3, 0x7f0d0715

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v2, v3, p1}, Lׅ/ia0;->х(IIZ)V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_0

    .line 35
    .line 36
    :cond_1
    const v4, 0x7f0d0053

    .line 37
    .line 38
    .line 39
    if-ne v2, v4, :cond_2

    .line 40
    .line 41
    const v2, 0x7f0400a4

    .line 42
    .line 43
    .line 44
    const v3, 0x7f0d0445

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v2, v3, p1}, Lׅ/ia0;->х(IIZ)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :cond_2
    const v4, 0x7f0d0055

    .line 53
    .line 54
    .line 55
    if-ne v2, v4, :cond_6

    .line 56
    .line 57
    sget-object v2, Lׅ/q20;->C:Lׅ/yf0;

    .line 58
    .line 59
    iget v2, v2, Lׅ/zf0;->А:I

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    if-eq v2, v7, :cond_4

    .line 64
    .line 65
    const/4 v3, 0x2

    .line 66
    if-eq v2, v3, :cond_3

    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :cond_3
    const v2, 0x7f04009f

    .line 71
    .line 72
    .line 73
    const v3, 0x7f0d0442

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v2, v3, p1}, Lׅ/ia0;->х(IIZ)V

    .line 77
    .line 78
    .line 79
    goto/16 :goto_0

    .line 80
    .line 81
    :cond_4
    const v2, 0x7f0400a0

    .line 82
    .line 83
    .line 84
    const v3, 0x7f0d0443

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v2, v3, p1}, Lׅ/ia0;->х(IIZ)V

    .line 88
    .line 89
    .line 90
    goto/16 :goto_0

    .line 91
    .line 92
    :cond_5
    const v2, 0x7f04009e

    .line 93
    .line 94
    .line 95
    const v3, 0x7f0d0441

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v2, v3, p1}, Lׅ/ia0;->х(IIZ)V

    .line 99
    .line 100
    .line 101
    goto/16 :goto_0

    .line 102
    .line 103
    :cond_6
    const v4, 0x7f0d0052

    .line 104
    .line 105
    .line 106
    const v5, 0x7f0d0208

    .line 107
    .line 108
    .line 109
    if-ne v2, v4, :cond_7

    .line 110
    .line 111
    const v2, 0x7f0400a1

    .line 112
    .line 113
    .line 114
    const v4, 0x7f0d0444

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v2, v4, p1}, Lׅ/ia0;->х(IIZ)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {v0, v5}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    const/4 v4, 0x0

    .line 129
    const/4 v5, 0x0

    .line 130
    const v2, 0x7f0d0231

    .line 131
    .line 132
    .line 133
    const/4 v3, 0x1

    .line 134
    move-object v1, p0

    .line 135
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    iput-boolean v7, p0, Lׅ/ia0;->y:Z

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_7
    const v4, 0x7f0d0054

    .line 142
    .line 143
    .line 144
    if-ne v2, v4, :cond_8

    .line 145
    .line 146
    const v2, 0x7f0400a5

    .line 147
    .line 148
    .line 149
    const v4, 0x7f0d0446

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0, v2, v4, p1}, Lׅ/ia0;->х(IIZ)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-static {v0, v5}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    const/4 v4, 0x0

    .line 164
    const/4 v5, 0x0

    .line 165
    const v2, 0x7f0d0231

    .line 166
    .line 167
    .line 168
    const/4 v3, 0x1

    .line 169
    move-object v1, p0

    .line 170
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    iput-boolean v7, p0, Lׅ/ia0;->y:Z

    .line 174
    .line 175
    goto :goto_0

    .line 176
    :cond_8
    if-eqz v2, :cond_9

    .line 177
    .line 178
    :try_start_0
    const-string v4, "layout"

    .line 179
    .line 180
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    if-eqz v3, :cond_9

    .line 193
    .line 194
    invoke-virtual {p0, v2, v2, p1}, Lׅ/ia0;->х(IIZ)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 195
    .line 196
    .line 197
    goto :goto_0

    .line 198
    :catch_0
    move-exception v0

    .line 199
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    invoke-static {v2, v3}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    new-instance v3, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    const-string v4, "helpId=0x"

    .line 210
    .line 211
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    const-string v3, "HelpSupport"

    .line 222
    .line 223
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 224
    .line 225
    .line 226
    :cond_9
    :goto_0
    iput v6, p0, Lׅ/ia0;->K:I

    .line 227
    .line 228
    iput-boolean v6, p0, Lׅ/ia0;->H:Z

    .line 229
    .line 230
    :cond_a
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ia0;->P:Lׅ/zb;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, p0, Lׅ/ia0;->X:Lcom/maxmpz/widget/player/HelpLayout;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    iget-boolean v1, p0, Lׅ/ia0;->р:Z

    .line 11
    .line 12
    if-nez v1, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    iput-boolean v1, p0, Lׅ/ia0;->р:Z

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Lׅ/zb;->B(Lׅ/xb;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-boolean v1, p0, Lׅ/ia0;->р:Z

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    iput-boolean v1, p0, Lׅ/ia0;->р:Z

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Lׅ/zb;->х(Lׅ/xb;)V

    .line 29
    .line 30
    .line 31
    :cond_2
    :goto_0
    return-void
.end method

.method public final B(ZZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ia0;->X:Lcom/maxmpz/widget/player/HelpLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, v0, p1, p2}, Lׅ/ia0;->А(Lcom/maxmpz/widget/player/HelpLayout;ZZ)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lׅ/ia0;->O:Lׅ/ha0;

    .line 11
    .line 12
    iget-object p2, p0, Lׅ/ia0;->B:Landroid/view/ViewGroup;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lׅ/ia0;->О:Lׅ/ha0;

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 20
    .line 21
    .line 22
    iput v1, p0, Lׅ/ia0;->K:I

    .line 23
    .line 24
    :goto_0
    iput v1, p0, Lׅ/ia0;->Р:I

    .line 25
    .line 26
    return-void
.end method

.method public final synthetic U(FFZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic W(FFZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final synthetic h0(FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public final s0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, v0}, Lׅ/ia0;->B(ZZ)V

    .line 3
    .line 4
    .line 5
    return v0
.end method

.method public final А(Lcom/maxmpz/widget/player/HelpLayout;ZZ)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/ia0;->O:Lׅ/ha0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ia0;->B:Landroid/view/ViewGroup;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/ia0;->О:Lׅ/ha0;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lׅ/ia0;->x:Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 14
    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    iget-object p2, p1, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 22
    .line 23
    const/high16 v3, 0x3e800000    # 0.25f

    .line 24
    .line 25
    invoke-virtual {p2, v2, v3, v2}, Lׅ/rm1;->y([IFLׅ/X;)V

    .line 26
    .line 27
    .line 28
    new-instance p2, Lׅ/f50;

    .line 29
    .line 30
    const/4 v3, 0x5

    .line 31
    invoke-direct {p2, v3, v0}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const-wide/16 v3, 0xfa

    .line 35
    .line 36
    invoke-virtual {p1, p2, v3, v4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_0
    iget-object p1, p1, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 41
    .line 42
    iget-boolean p2, p1, Lׅ/rm1;->b:Z

    .line 43
    .line 44
    if-nez p2, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 p2, 0x1

    .line 48
    invoke-virtual {p1, v2, p2, v2}, Lׅ/rm1;->О([IZLandroid/view/ViewGroup;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Lׅ/rm1;->a()V

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/LoadableBehavior;->х()V

    .line 55
    .line 56
    .line 57
    :goto_1
    iget-boolean p1, p0, Lׅ/ia0;->y:Z

    .line 58
    .line 59
    const/4 p2, 0x0

    .line 60
    if-eqz p1, :cond_2

    .line 61
    .line 62
    iput-boolean p2, p0, Lׅ/ia0;->y:Z

    .line 63
    .line 64
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const v0, 0x7f0d0208

    .line 69
    .line 70
    .line 71
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    const/4 v7, 0x0

    .line 76
    const/4 v8, 0x0

    .line 77
    const v5, 0x7f0d0231

    .line 78
    .line 79
    .line 80
    const/4 v6, 0x2

    .line 81
    move-object v4, p0

    .line 82
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_2
    move-object v4, p0

    .line 87
    :goto_2
    iput p2, v4, Lׅ/ia0;->K:I

    .line 88
    .line 89
    iput-object v2, v4, Lׅ/ia0;->X:Lcom/maxmpz/widget/player/HelpLayout;

    .line 90
    .line 91
    iput-object v2, v4, Lׅ/ia0;->x:Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 92
    .line 93
    invoke-virtual {p0}, Lׅ/ia0;->A()V

    .line 94
    .line 95
    .line 96
    iget-object p1, v4, Lׅ/ia0;->A:Lׅ/v12;

    .line 97
    .line 98
    iget-object v0, p1, Lׅ/w12;->x:Lׅ/ia0;

    .line 99
    .line 100
    if-ne v4, v0, :cond_5

    .line 101
    .line 102
    if-eqz p3, :cond_5

    .line 103
    .line 104
    if-eqz v0, :cond_5

    .line 105
    .line 106
    iput-object v2, p1, Lׅ/w12;->x:Lׅ/ia0;

    .line 107
    .line 108
    iget p1, v0, Lׅ/ia0;->Р:I

    .line 109
    .line 110
    const p3, 0x7f0d0715

    .line 111
    .line 112
    .line 113
    if-ne p1, p3, :cond_3

    .line 114
    .line 115
    const/16 p1, 0x10

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_3
    const p3, 0x7f0400cd

    .line 119
    .line 120
    .line 121
    if-ne p1, p3, :cond_4

    .line 122
    .line 123
    const/16 p1, 0x40

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_4
    const/4 p1, 0x4

    .line 127
    :goto_3
    sget-object p3, Lׅ/q20;->J:Lׅ/ci0;

    .line 128
    .line 129
    iget v0, p3, Lׅ/zf0;->А:I

    .line 130
    .line 131
    or-int/2addr p1, v0

    .line 132
    invoke-virtual {p3, p1}, Lׅ/zf0;->у(I)V

    .line 133
    .line 134
    .line 135
    sget-object p1, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 136
    .line 137
    invoke-virtual {p1, p2}, Lׅ/m30;->c(Z)V

    .line 138
    .line 139
    .line 140
    :cond_5
    return-void
.end method

.method public final х(IIZ)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/ia0;->X:Lcom/maxmpz/widget/player/HelpLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    iget v3, p0, Lׅ/ia0;->Р:I

    .line 8
    .line 9
    if-ne v3, p2, :cond_0

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v3, 0x0

    .line 14
    :goto_0
    if-eqz v3, :cond_1

    .line 15
    .line 16
    if-eqz p3, :cond_2

    .line 17
    .line 18
    if-eqz v3, :cond_2

    .line 19
    .line 20
    :cond_1
    invoke-virtual {p0, v0, v2, v1}, Lׅ/ia0;->А(Lcom/maxmpz/widget/player/HelpLayout;ZZ)V

    .line 21
    .line 22
    .line 23
    :cond_2
    if-eqz v3, :cond_3

    .line 24
    .line 25
    return-void

    .line 26
    :cond_3
    new-instance v0, Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 27
    .line 28
    iget-object v3, p0, Lׅ/ia0;->B:Landroid/view/ViewGroup;

    .line 29
    .line 30
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    const/4 v5, -0x1

    .line 35
    invoke-direct {v0, v4, v3, p1, v5}, Lcom/maxmpz/widget/base/LoadableBehavior;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;II)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lׅ/ia0;->x:Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/LoadableBehavior;->А(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    sub-int/2addr p1, v2

    .line 48
    invoke-virtual {v3, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput p2, p0, Lׅ/ia0;->Р:I

    .line 53
    .line 54
    iput-boolean p3, p0, Lׅ/ia0;->p:Z

    .line 55
    .line 56
    instance-of p2, p1, Lcom/maxmpz/widget/player/HelpLayout;

    .line 57
    .line 58
    if-eqz p2, :cond_4

    .line 59
    .line 60
    check-cast p1, Lcom/maxmpz/widget/player/HelpLayout;

    .line 61
    .line 62
    iput-object p1, p0, Lׅ/ia0;->X:Lcom/maxmpz/widget/player/HelpLayout;

    .line 63
    .line 64
    iget-object p1, p1, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 65
    .line 66
    sget-object p2, Lׅ/th;->A:[I

    .line 67
    .line 68
    const/high16 p3, 0x3e800000    # 0.25f

    .line 69
    .line 70
    const/4 v0, 0x0

    .line 71
    invoke-virtual {p1, p2, p3, v0}, Lׅ/rm1;->y([IFLׅ/X;)V

    .line 72
    .line 73
    .line 74
    :cond_4
    invoke-virtual {p0}, Lׅ/ia0;->A()V

    .line 75
    .line 76
    .line 77
    return-void
.end method
