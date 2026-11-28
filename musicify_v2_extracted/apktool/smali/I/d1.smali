.class public final synthetic LI/d1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LI/d1;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget p0, p0, LI/d1;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p0, LD1/p;

    .line 7
    .line 8
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    check-cast p1, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-direct {p0, p1}, LD1/p;-><init>(I)V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_0
    check-cast p1, Lw1/L;

    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_1
    check-cast p1, Lk0/a;

    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    invoke-virtual {p1, p0}, Lk0/a;->e(Lz1/W;)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_2
    check-cast p1, Landroid/os/Bundle;

    .line 38
    .line 39
    const-string p0, "com.apple.android.music.playback.metadata.IN_LIBRARY"

    .line 40
    .line 41
    const/4 v0, 0x2

    .line 42
    invoke-virtual {p1, p0, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_3
    check-cast p1, Lo5/a;

    .line 49
    .line 50
    invoke-static {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->e(Lo5/a;)Lkotlin/Unit;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :pswitch_4
    check-cast p1, Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 56
    .line 57
    const-string p0, "view"

    .line 58
    .line 59
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const/4 p0, 0x1

    .line 63
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/views/N;->setPlaying(Z)V

    .line 64
    .line 65
    .line 66
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0

    .line 69
    :pswitch_5
    check-cast p1, Ljava/lang/Integer;

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 72
    .line 73
    .line 74
    return-object p1

    .line 75
    :pswitch_6
    check-cast p1, Landroid/view/View;

    .line 76
    .line 77
    const-string p0, "it"

    .line 78
    .line 79
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    sget-object p0, LO4/Q;->a:LO4/Q;

    .line 83
    .line 84
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    const p0, 0x7f0a0823

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, p0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    instance-of p1, p0, Ljava/lang/ref/WeakReference;

    .line 95
    .line 96
    if-eqz p1, :cond_0

    .line 97
    .line 98
    check-cast p0, Ljava/lang/ref/WeakReference;

    .line 99
    .line 100
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    check-cast p0, LO4/w;

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_0
    instance-of p1, p0, LO4/w;

    .line 108
    .line 109
    if-eqz p1, :cond_1

    .line 110
    .line 111
    check-cast p0, LO4/w;

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_1
    const/4 p0, 0x0

    .line 115
    :goto_0
    return-object p0

    .line 116
    :pswitch_7
    check-cast p1, Ljava/util/Map;

    .line 117
    .line 118
    new-instance p0, LL0/l;

    .line 119
    .line 120
    invoke-direct {p0, p1}, LL0/l;-><init>(Ljava/util/Map;)V

    .line 121
    .line 122
    .line 123
    return-object p0

    .line 124
    :pswitch_8
    check-cast p1, LI/p;

    .line 125
    .line 126
    iget p0, p1, LI/p;->a:F

    .line 127
    .line 128
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    iget p1, p1, LI/p;->b:F

    .line 133
    .line 134
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    int-to-long v0, p0

    .line 139
    const/16 p0, 0x20

    .line 140
    .line 141
    shl-long/2addr v0, p0

    .line 142
    int-to-long p0, p1

    .line 143
    const-wide v2, 0xffffffffL

    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    and-long/2addr p0, v2

    .line 149
    or-long/2addr p0, v0

    .line 150
    new-instance v0, LO1/j;

    .line 151
    .line 152
    invoke-direct {v0, p0, p1}, LO1/j;-><init>(J)V

    .line 153
    .line 154
    .line 155
    return-object v0

    .line 156
    nop

    .line 157
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
