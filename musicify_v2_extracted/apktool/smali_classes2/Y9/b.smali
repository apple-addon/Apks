.class public final synthetic LY9/b;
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
    iput p2, p0, LY9/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LY9/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LY9/b;->c:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget-object v0, p0, LY9/b;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LY9/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LY9/b;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, LV0/M;

    .line 11
    .line 12
    const-string p0, "$this$graphicsLayer"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v1, Lz0/t0;

    .line 18
    .line 19
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, LV0/b0;

    .line 24
    .line 25
    invoke-interface {p1, p0}, LV0/M;->L(LV0/b0;)V

    .line 26
    .line 27
    .line 28
    check-cast v0, Lz0/q0;

    .line 29
    .line 30
    invoke-interface {v0}, Lz0/W;->a()F

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-static {p0, v0}, Ljava/lang/Math;->max(FF)F

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    invoke-interface {p1, p0}, LV0/M;->F(F)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 46
    .line 47
    sget p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->e:I

    .line 48
    .line 49
    const-string p0, "availableBag"

    .line 50
    .line 51
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast v1, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

    .line 55
    .line 56
    check-cast v0, Loi/a;

    .line 57
    .line 58
    invoke-virtual {v1, p1, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->s1(Lcom/apple/android/music/storeapi/model/BagConfig;Loi/a;)V

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0

    .line 64
    :pswitch_1
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 65
    .line 66
    const-string p0, "listener"

    .line 67
    .line 68
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    new-instance p0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 72
    .line 73
    const/16 v2, 0xc

    .line 74
    .line 75
    check-cast v0, LY9/f$c;

    .line 76
    .line 77
    invoke-direct {p0, v2, v0}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    check-cast v1, LY9/f;

    .line 81
    .line 82
    invoke-interface {p1, v1, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackError(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V

    .line 83
    .line 84
    .line 85
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
