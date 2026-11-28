.class public final Lcom/maxmpz/widget/base/BusCheckBox;
.super Lcom/maxmpz/widget/base/FastCheckBox;
.source "_"

# interfaces
.implements Lׅ/zw1;


# instance fields
.field public final B0:Lׅ/ii;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/base/BusCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 2
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/base/BusCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 6

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    new-instance v0, Lׅ/ii;

    move-object v5, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v5}, Lׅ/ii;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/maxmpz/widget/base/BusCheckBox;)V

    iput-object v0, v5, Lcom/maxmpz/widget/base/BusCheckBox;->B0:Lׅ/ii;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    const/4 p4, 0x0

    .line 5
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/BusCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final S(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusCheckBox;->B0:Lׅ/ii;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ii;->S(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final W(ZZ)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusCheckBox;->B0:Lׅ/ii;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/ii;->B:Lcom/maxmpz/widget/base/BusCheckBox;

    .line 6
    .line 7
    invoke-interface {v1}, Landroid/widget/Checkable;->isChecked()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-boolean v0, v0, Lׅ/ii;->p:Z

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusCheckBox;->B0:Lׅ/ii;

    .line 2
    .line 3
    iget v0, v0, Lׅ/ii;->x:I

    .line 4
    .line 5
    return v0
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusCheckBox;->B0:Lׅ/ii;

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/ii;->В()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusCheckBox;->B0:Lׅ/ii;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ii;->A:Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    sget-object v2, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 6
    .line 7
    if-eq v1, v2, :cond_0

    .line 8
    .line 9
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    .line 12
    iput-object v2, v0, Lׅ/ii;->A:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    iput-object v1, v0, Lׅ/ii;->X:Lcom/maxmpz/widget/StateBus;

    .line 16
    .line 17
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final performClick()Z
    .locals 10

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/FastCheckBox;->A0:Z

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
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 8
    .line 9
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastCheckBox;->performClick()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    iget-boolean v3, p0, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 14
    .line 15
    iget-object v5, p0, Lcom/maxmpz/widget/base/BusCheckBox;->B0:Lׅ/ii;

    .line 16
    .line 17
    iget-object v4, v5, Lׅ/ii;->B:Lcom/maxmpz/widget/base/BusCheckBox;

    .line 18
    .line 19
    const-string v6, "0x"

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-boolean v0, v5, Lׅ/ii;->p:Z

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    return v2

    .line 28
    :cond_1
    if-eqz v3, :cond_2

    .line 29
    .line 30
    iget v0, v5, Lׅ/ii;->P:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    iget v0, v5, Lׅ/ii;->р:I

    .line 34
    .line 35
    :goto_0
    iget v7, v5, Lׅ/ii;->y:I

    .line 36
    .line 37
    const/4 v8, -0x1

    .line 38
    if-eq v7, v8, :cond_4

    .line 39
    .line 40
    if-eqz v7, :cond_4

    .line 41
    .line 42
    iget v9, v5, Lׅ/ii;->x:I

    .line 43
    .line 44
    if-ne v7, v9, :cond_3

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    iget v9, v5, Lׅ/ii;->y:I

    .line 52
    .line 53
    invoke-static {v7, v9}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    :goto_1
    iget-object v7, v5, Lׅ/ii;->A:Lcom/maxmpz/widget/MsgBus;

    .line 59
    .line 60
    :goto_2
    if-eq v0, v8, :cond_f

    .line 61
    .line 62
    sget-object v9, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 63
    .line 64
    invoke-static {v7, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v9

    .line 68
    if-nez v9, :cond_f

    .line 69
    .line 70
    const/4 v4, 0x0

    .line 71
    if-eqz v3, :cond_5

    .line 72
    .line 73
    iget v6, v5, Lׅ/ii;->о:I

    .line 74
    .line 75
    and-int/lit16 v6, v6, 0x1000

    .line 76
    .line 77
    if-nez v6, :cond_6

    .line 78
    .line 79
    :cond_5
    if-nez v3, :cond_7

    .line 80
    .line 81
    iget v6, v5, Lׅ/ii;->о:I

    .line 82
    .line 83
    and-int/lit16 v6, v6, 0x2000

    .line 84
    .line 85
    if-eqz v6, :cond_7

    .line 86
    .line 87
    :cond_6
    iget v6, v5, Lׅ/ii;->O:I

    .line 88
    .line 89
    if-eq v6, v1, :cond_9

    .line 90
    .line 91
    const/4 v8, 0x2

    .line 92
    if-eq v6, v8, :cond_8

    .line 93
    .line 94
    :cond_7
    move-object v4, v7

    .line 95
    const/4 v6, 0x0

    .line 96
    const/4 v7, 0x0

    .line 97
    goto :goto_4

    .line 98
    :cond_8
    if-nez v3, :cond_7

    .line 99
    .line 100
    :goto_3
    move-object v4, v7

    .line 101
    const/4 v6, 0x0

    .line 102
    const/4 v7, 0x1

    .line 103
    goto :goto_4

    .line 104
    :cond_9
    if-eqz v3, :cond_7

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :goto_4
    if-eqz v3, :cond_a

    .line 108
    .line 109
    iget v8, v5, Lׅ/ii;->о:I

    .line 110
    .line 111
    and-int/lit16 v8, v8, 0x4000

    .line 112
    .line 113
    if-nez v8, :cond_b

    .line 114
    .line 115
    :cond_a
    if-nez v3, :cond_c

    .line 116
    .line 117
    iget v8, v5, Lׅ/ii;->о:I

    .line 118
    .line 119
    const v9, 0x8000

    .line 120
    .line 121
    .line 122
    and-int/2addr v8, v9

    .line 123
    if-eqz v8, :cond_c

    .line 124
    .line 125
    :cond_b
    iget v8, v5, Lׅ/ii;->O:I

    .line 126
    .line 127
    const/4 v9, 0x3

    .line 128
    if-eq v8, v9, :cond_e

    .line 129
    .line 130
    const/4 v9, 0x4

    .line 131
    if-eq v8, v9, :cond_d

    .line 132
    .line 133
    :cond_c
    const/4 v8, 0x0

    .line 134
    goto :goto_6

    .line 135
    :cond_d
    if-nez v3, :cond_c

    .line 136
    .line 137
    :goto_5
    const/4 v8, 0x1

    .line 138
    goto :goto_6

    .line 139
    :cond_e
    if-eqz v3, :cond_c

    .line 140
    .line 141
    goto :goto_5

    .line 142
    :goto_6
    const/4 v9, 0x0

    .line 143
    move v6, v0

    .line 144
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    return v2

    .line 148
    :cond_f
    if-eqz v0, :cond_10

    .line 149
    .line 150
    if-eq v0, v8, :cond_10

    .line 151
    .line 152
    :try_start_0
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    goto :goto_7

    .line 161
    :cond_10
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-static {v0, v1}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    new-instance v3, Ljava/lang/StringBuilder;

    .line 170
    .line 171
    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 181
    goto :goto_7

    .line 182
    :catchall_0
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-static {v0, v1}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    const-string v1, "<failed> 0x"

    .line 191
    .line 192
    invoke-static {v1, v0}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    :goto_7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 197
    .line 198
    const-string v3, "handleOnClick FAIL cmd="

    .line 199
    .line 200
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    const-string v0, " busToUse="

    .line 207
    .line 208
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    const-string v1, "BusCheckableStateHelper"

    .line 219
    .line 220
    invoke-static {v1, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    return v2
.end method

.method public final performLongClick()Z
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/FastCheckBox;->A0:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v4, p0, Lcom/maxmpz/widget/base/BusCheckBox;->B0:Lׅ/ii;

    .line 8
    .line 9
    iget-object v0, v4, Lׅ/ii;->B:Lcom/maxmpz/widget/base/BusCheckBox;

    .line 10
    .line 11
    iget v3, v4, Lׅ/ii;->o:I

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    iget v5, v4, Lׅ/ii;->C:I

    .line 20
    .line 21
    invoke-static {v3, v5}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget v5, v4, Lׅ/ii;->o:I

    .line 26
    .line 27
    const/4 v7, 0x0

    .line 28
    iget-object v8, v4, Lׅ/ii;->С:Ljava/lang/String;

    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0, v1}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v0, 0x0

    .line 40
    :goto_0
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastCheckBox;->performLongClick()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-nez v3, :cond_2

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    return v2

    .line 50
    :cond_2
    :goto_1
    return v1
.end method
