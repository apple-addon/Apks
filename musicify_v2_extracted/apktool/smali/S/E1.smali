.class public final synthetic LS/E1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LS/E1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LS/E1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LS/E1;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LS/E1;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Ljava/lang/String;

    .line 9
    .line 10
    check-cast p2, Landroid/os/Bundle;

    .line 11
    .line 12
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 13
    .line 14
    const-string p0, "key"

    .line 15
    .line 16
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string p0, "listenerBundle"

    .line 20
    .line 21
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string p0, "reaction_fragment_latest"

    .line 25
    .line 26
    invoke-virtual {p2, p0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getLatestReaction()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getLatestReaction()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_1

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_1

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    const/4 p1, 0x0

    .line 73
    :goto_0
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-nez p1, :cond_2

    .line 78
    .line 79
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->updateReaction(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_0
    check-cast p1, LO1/l;

    .line 90
    .line 91
    check-cast p2, LO1/n;

    .line 92
    .line 93
    iget-wide p0, p1, LO1/l;->a:J

    .line 94
    .line 95
    const-wide v1, 0xffffffffL

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    and-long/2addr p0, v1

    .line 101
    long-to-int p0, p0

    .line 102
    check-cast v0, LO0/c$c;

    .line 103
    .line 104
    const/4 p1, 0x0

    .line 105
    invoke-interface {v0, p1, p0}, LO0/c$c;->a(II)I

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    int-to-long p1, p1

    .line 110
    const/16 v0, 0x20

    .line 111
    .line 112
    shl-long/2addr p1, v0

    .line 113
    int-to-long v3, p0

    .line 114
    and-long v0, v3, v1

    .line 115
    .line 116
    or-long p0, p1, v0

    .line 117
    .line 118
    new-instance p2, LO1/j;

    .line 119
    .line 120
    invoke-direct {p2, p0, p1}, LO1/j;-><init>(J)V

    .line 121
    .line 122
    .line 123
    return-object p2

    .line 124
    nop

    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
