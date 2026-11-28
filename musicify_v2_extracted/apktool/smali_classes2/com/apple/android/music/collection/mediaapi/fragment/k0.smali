.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/k0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/k0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/k0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/k0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/k0;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/k0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/k0;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    move-object v2, p1

    .line 11
    check-cast v2, LX0/e;

    .line 12
    .line 13
    const-string p0, "$this$record"

    .line 14
    .line 15
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast v1, Lmh/z;

    .line 19
    .line 20
    iget-object v3, v1, Lmh/z;->c:LV0/v;

    .line 21
    .line 22
    const/4 v10, 0x0

    .line 23
    iget v11, v1, Lmh/z;->b:I

    .line 24
    .line 25
    const-wide/16 v4, 0x0

    .line 26
    .line 27
    const-wide/16 v6, 0x0

    .line 28
    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v9, 0x0

    .line 31
    const/16 v12, 0x3e

    .line 32
    .line 33
    invoke-static/range {v2 .. v12}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 34
    .line 35
    .line 36
    const/4 v11, 0x6

    .line 37
    move-object v3, v0

    .line 38
    check-cast v3, LV0/v;

    .line 39
    .line 40
    invoke-static/range {v2 .. v12}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_0
    check-cast v0, Ljava/util/List;

    .line 47
    .line 48
    check-cast p1, Lo5/a;

    .line 49
    .line 50
    check-cast v1, Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v1, v0, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->j(Ljava/lang/String;Ljava/util/List;Lo5/a;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0

    .line 57
    :pswitch_1
    check-cast p1, Lm1/A;

    .line 58
    .line 59
    const-string p0, "lc"

    .line 60
    .line 61
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    check-cast v1, Lcom/apple/android/music/common/NavTabsViewModel;

    .line 65
    .line 66
    invoke-virtual {v1, p1}, Lcom/apple/android/music/common/NavTabsViewModel;->setTopNavTabsCoordinates(Lm1/A;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p1}, Lm1/A;->a()J

    .line 70
    .line 71
    .line 72
    move-result-wide p0

    .line 73
    check-cast v0, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 74
    .line 75
    iget-object v0, v0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 76
    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    iget-object v0, v0, Lq8/Q4;->f0:Leightbitlab/com/blurview/BlurView;

    .line 80
    .line 81
    if-eqz v0, :cond_2

    .line 82
    .line 83
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    const/16 v2, 0x20

    .line 88
    .line 89
    shr-long v2, p0, v2

    .line 90
    .line 91
    long-to-int v2, v2

    .line 92
    const-wide v3, 0xffffffffL

    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    if-ne v1, v2, :cond_0

    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    and-long v5, p0, v3

    .line 104
    .line 105
    long-to-int v5, v5

    .line 106
    if-eq v1, v5, :cond_2

    .line 107
    .line 108
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    if-eqz v1, :cond_1

    .line 113
    .line 114
    iput v2, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 115
    .line 116
    and-long/2addr p0, v3

    .line 117
    long-to-int p0, p0

    .line 118
    iput p0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 125
    .line 126
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 127
    .line 128
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw p0

    .line 132
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0

    .line 135
    :cond_3
    const-string p0, "binding"

    .line 136
    .line 137
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    const/4 p0, 0x0

    .line 141
    throw p0

    .line 142
    :pswitch_2
    check-cast p1, Ljava/lang/Throwable;

    .line 143
    .line 144
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 145
    .line 146
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 147
    .line 148
    check-cast v0, Ljava/lang/Boolean;

    .line 149
    .line 150
    invoke-virtual {v1, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->y1(Ljava/lang/Boolean;)V

    .line 151
    .line 152
    .line 153
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object p0

    .line 156
    nop

    .line 157
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
