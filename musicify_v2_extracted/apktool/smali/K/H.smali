.class public final synthetic LK/H;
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
    iput p2, p0, LK/H;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/H;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LK/H;->c:Ljava/lang/Object;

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
    .locals 8

    .line 1
    iget-object v0, p0, LK/H;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LK/H;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LK/H;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Ljava/lang/Long;

    .line 11
    .line 12
    check-cast v1, Loi/p;

    .line 13
    .line 14
    check-cast v0, Ljava/lang/Long;

    .line 15
    .line 16
    invoke-interface {v1, p1, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 23
    .line 24
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 25
    .line 26
    const-string p0, "$this$DisposableEffect"

    .line 27
    .line 28
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    check-cast v1, Lz0/t0;

    .line 32
    .line 33
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    check-cast v0, Lz0/t0;

    .line 43
    .line 44
    invoke-interface {v0, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    new-instance p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$h;

    .line 48
    .line 49
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 50
    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_1
    check-cast p1, Lo5/a;

    .line 54
    .line 55
    check-cast v1, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;

    .line 56
    .line 57
    check-cast v0, Ljava/util/List;

    .line 58
    .line 59
    invoke-static {v1, v0, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->j(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Ljava/util/List;Lo5/a;)Lkotlin/Unit;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :pswitch_2
    check-cast p1, Lz1/Q;

    .line 65
    .line 66
    check-cast v1, Lb0/T1;

    .line 67
    .line 68
    if-eqz v1, :cond_0

    .line 69
    .line 70
    iget-object p0, v1, Lb0/T1;->a:Lz0/C0;

    .line 71
    .line 72
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_0
    check-cast v0, Loi/l;

    .line 76
    .line 77
    if-eqz v0, :cond_1

    .line 78
    .line 79
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0

    .line 85
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 86
    .line 87
    const-string p0, "listener"

    .line 88
    .line 89
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    check-cast v1, LY9/f;

    .line 93
    .line 94
    check-cast v0, Ljava/util/List;

    .line 95
    .line 96
    invoke-interface {p1, v1, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackQueueChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V

    .line 97
    .line 98
    .line 99
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0

    .line 102
    :pswitch_4
    check-cast p1, Ljava/lang/Boolean;

    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    check-cast v1, Lkotlin/jvm/internal/B;

    .line 109
    .line 110
    iput-boolean p0, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 111
    .line 112
    check-cast v0, Loi/l;

    .line 113
    .line 114
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0

    .line 120
    :pswitch_5
    check-cast p1, LX0/c;

    .line 121
    .line 122
    invoke-interface {p1}, LX0/c;->Z1()V

    .line 123
    .line 124
    .line 125
    check-cast v1, LV0/X;

    .line 126
    .line 127
    const/4 v5, 0x0

    .line 128
    const/4 v6, 0x0

    .line 129
    move-object v2, v0

    .line 130
    check-cast v2, LV0/i0;

    .line 131
    .line 132
    const/4 v3, 0x0

    .line 133
    const/4 v4, 0x0

    .line 134
    const/16 v7, 0x3c

    .line 135
    .line 136
    move-object v0, p1

    .line 137
    invoke-static/range {v0 .. v7}, LX0/e;->A(LX0/e;LV0/X;LV0/v;FLX0/f;LV0/z;II)V

    .line 138
    .line 139
    .line 140
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
