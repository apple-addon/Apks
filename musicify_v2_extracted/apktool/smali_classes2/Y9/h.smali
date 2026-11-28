.class public final synthetic LY9/h;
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
    iput p2, p0, LY9/h;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LY9/h;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LY9/h;->c:Ljava/lang/Object;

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
    .locals 4

    .line 1
    iget-object v0, p0, LY9/h;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LY9/h;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LY9/h;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, [B

    .line 11
    .line 12
    check-cast v1, Lkotlin/jvm/internal/F;

    .line 13
    .line 14
    iput-object p1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Ljava/util/concurrent/Semaphore;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/concurrent/Semaphore;->release()V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;

    .line 25
    .line 26
    check-cast v1, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;

    .line 27
    .line 28
    check-cast v0, Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 29
    .line 30
    invoke-static {v1, v0, p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->c(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;Lcom/apple/android/music/playback/model/RadioMediaItem;Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;)Lkotlin/Unit;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :pswitch_1
    check-cast p1, [Ljava/lang/String;

    .line 36
    .line 37
    new-instance p0, Lw7/q0;

    .line 38
    .line 39
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 40
    .line 41
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    invoke-static {v3, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Ljava/lang/String;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    const/4 p1, 0x0

    .line 56
    :goto_0
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-direct {p0, v2, p1, v1}, Lw7/q0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 64
    .line 65
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->onFirstTrackInfoChanged(Lw7/q0;)V

    .line 72
    .line 73
    .line 74
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0

    .line 77
    :pswitch_2
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 78
    .line 79
    const-string p0, "listener"

    .line 80
    .line 81
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    check-cast v1, LY9/f;

    .line 85
    .line 86
    check-cast v0, Ljava/util/List;

    .line 87
    .line 88
    invoke-interface {p1, v1, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackQueueChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V

    .line 89
    .line 90
    .line 91
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
