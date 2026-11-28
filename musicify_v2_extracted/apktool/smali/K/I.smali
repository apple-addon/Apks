.class public final synthetic LK/I;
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
    iput p2, p0, LK/I;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/I;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LK/I;->c:Ljava/lang/Object;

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
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LK/I;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, LK/I;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LK/I;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/lang/Long;

    .line 12
    .line 13
    check-cast v2, Loi/p;

    .line 14
    .line 15
    check-cast v1, Ljava/lang/Long;

    .line 16
    .line 17
    invoke-interface {v2, v1, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_0
    check-cast v1, Ljava/lang/Float;

    .line 24
    .line 25
    check-cast p1, Ljava/lang/Throwable;

    .line 26
    .line 27
    check-cast v2, Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 28
    .line 29
    invoke-static {v2, v1, p1}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->d(Lcom/apple/android/music/common/views/VocalAttenuationControl;Ljava/lang/Float;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :pswitch_1
    check-cast p1, Ljava/lang/Integer;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 41
    .line 42
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/y1;

    .line 43
    .line 44
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 45
    .line 46
    invoke-direct {p1, v1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/y1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;ILkotlin/coroutines/Continuation;)V

    .line 47
    .line 48
    .line 49
    const/4 p0, 0x3

    .line 50
    check-cast v2, LNj/G;

    .line 51
    .line 52
    invoke-static {v2, v0, v0, p1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 53
    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0

    .line 58
    :pswitch_2
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 59
    .line 60
    const-string p0, "listener"

    .line 61
    .line 62
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    check-cast v2, LY9/f;

    .line 66
    .line 67
    check-cast v1, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 68
    .line 69
    invoke-interface {p1, v2, v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onCurrentItemChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object p0

    .line 75
    :pswitch_3
    check-cast p1, Lx1/e;

    .line 76
    .line 77
    check-cast v2, LW/c$a;

    .line 78
    .line 79
    iget-object p0, v2, LW/c$a;->L:Lx1/f$a;

    .line 80
    .line 81
    if-eqz p0, :cond_0

    .line 82
    .line 83
    invoke-virtual {p0}, Lx1/f$a;->b()V

    .line 84
    .line 85
    .line 86
    :cond_0
    iput-object v0, v2, LW/c$a;->L:Lx1/f$a;

    .line 87
    .line 88
    check-cast v1, LW/c;

    .line 89
    .line 90
    iget-object p0, v1, LW/c;->b:LNj/s;

    .line 91
    .line 92
    if-eqz p0, :cond_1

    .line 93
    .line 94
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 95
    .line 96
    invoke-virtual {p0, p1}, LNj/x0;->m0(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    :cond_1
    iput-object v0, v1, LW/c;->b:LNj/s;

    .line 100
    .line 101
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    return-object p0

    .line 104
    :pswitch_4
    move-object v0, p1

    .line 105
    check-cast v0, LX0/c;

    .line 106
    .line 107
    invoke-interface {v0}, LX0/c;->Z1()V

    .line 108
    .line 109
    .line 110
    check-cast v2, LV0/U$a;

    .line 111
    .line 112
    iget-object p0, v2, LV0/U$a;->a:LV0/k;

    .line 113
    .line 114
    const/4 v5, 0x0

    .line 115
    const/4 v6, 0x0

    .line 116
    move-object v2, v1

    .line 117
    check-cast v2, LV0/i0;

    .line 118
    .line 119
    const/4 v3, 0x0

    .line 120
    const/4 v4, 0x0

    .line 121
    const/16 v7, 0x3c

    .line 122
    .line 123
    move-object v1, p0

    .line 124
    invoke-static/range {v0 .. v7}, LX0/e;->A(LX0/e;LV0/X;LV0/v;FLX0/f;LV0/z;II)V

    .line 125
    .line 126
    .line 127
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0

    .line 130
    nop

    .line 131
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
