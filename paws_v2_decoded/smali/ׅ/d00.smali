.class public final Lׅ/d00;
.super Lׅ/ae;
.source "_"


# instance fields
.field public final synthetic r:I

.field public final synthetic s:Lׅ/rd;


# direct methods
.method public synthetic constructor <init>(Lׅ/rd;ILandroid/content/Context;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/d00;->r:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/d00;->s:Lׅ/rd;

    .line 4
    .line 5
    invoke-direct {p0, p1, p3, p2}, Lׅ/ae;-><init>(Lׅ/be;Landroid/content/Context;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getBooleanState(I)Z
    .locals 8

    .line 1
    iget v0, p0, Lׅ/d00;->r:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->getBooleanState(I)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/d00;->s:Lׅ/rd;

    .line 12
    .line 13
    check-cast v0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;

    .line 14
    .line 15
    const v1, 0x7f0d047c

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    const/4 v3, 0x0

    .line 20
    if-ne p1, v1, :cond_1

    .line 21
    .line 22
    iget-object p1, v0, Lׅ/be;->i0:Lׅ/ae;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_0
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 28
    .line 29
    iget p1, p1, Lׅ/wn1;->B:I

    .line 30
    .line 31
    if-lez p1, :cond_7

    .line 32
    .line 33
    goto :goto_3

    .line 34
    :cond_1
    const v1, 0x7f0d047d

    .line 35
    .line 36
    .line 37
    if-ne p1, v1, :cond_8

    .line 38
    .line 39
    iget-object p1, v0, Lׅ/be;->i0:Lׅ/ae;

    .line 40
    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 45
    .line 46
    iget v1, p1, Lׅ/wn1;->B:I

    .line 47
    .line 48
    if-lez v1, :cond_7

    .line 49
    .line 50
    if-lez v1, :cond_3

    .line 51
    .line 52
    iget-object v1, p1, Lׅ/wn1;->X:[I

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    const/4 v1, 0x0

    .line 56
    :goto_0
    if-eqz v1, :cond_9

    .line 57
    .line 58
    array-length v4, v1

    .line 59
    if-lez v4, :cond_9

    .line 60
    .line 61
    iget-object v0, v0, Lׅ/be;->j0:Lׅ/c4;

    .line 62
    .line 63
    const-string v4, "null cannot be cast to non-null type com.maxmpz.widget.player.EqPresetPopupListLayout.EqPresetPopupListProvider"

    .line 64
    .line 65
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    check-cast v0, Lׅ/b00;

    .line 69
    .line 70
    array-length v4, v1

    .line 71
    sub-int/2addr v4, v2

    .line 72
    const/4 v5, 0x2

    .line 73
    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-ltz v4, :cond_5

    .line 78
    .line 79
    const/4 v5, 0x0

    .line 80
    const/4 v6, 0x0

    .line 81
    :goto_1
    aget v7, v1, v5

    .line 82
    .line 83
    if-eqz v7, :cond_4

    .line 84
    .line 85
    invoke-virtual {v0, v5}, Lׅ/b00;->i(I)Z

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    if-eqz v7, :cond_4

    .line 90
    .line 91
    add-int/lit8 v6, v6, 0x1

    .line 92
    .line 93
    :cond_4
    if-eq v5, v4, :cond_6

    .line 94
    .line 95
    add-int/lit8 v5, v5, 0x1

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_5
    const/4 v6, 0x0

    .line 99
    :cond_6
    iget p1, p1, Lׅ/wn1;->B:I

    .line 100
    .line 101
    if-ne v6, p1, :cond_9

    .line 102
    .line 103
    new-instance p1, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    const-string v0, "isDeleteAllowed FALSE defaultSelected="

    .line 106
    .line 107
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    const-string v0, "EqPresetPopupListLayout"

    .line 118
    .line 119
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    :cond_7
    :goto_2
    const/4 v2, 0x0

    .line 123
    goto :goto_3

    .line 124
    :cond_8
    invoke-super {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->getBooleanState(I)Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    :cond_9
    :goto_3
    return v2

    .line 129
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public getStringState(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/d00;->r:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->getStringState(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :pswitch_0
    const v0, 0x7f0d0169

    .line 12
    .line 13
    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    sget-object p1, Lׅ/n20;->Р:Lׅ/yx1;

    .line 17
    .line 18
    iget-object p1, p1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    return-object p1

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public m()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/d00;->r:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object v0, p0, Lׅ/d00;->s:Lׅ/rd;

    .line 8
    .line 9
    check-cast v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;

    .line 10
    .line 11
    sget v1, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->T0:I

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->c2()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void

    .line 23
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
