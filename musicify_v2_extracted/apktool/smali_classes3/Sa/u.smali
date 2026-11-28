.class public final synthetic LSa/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LSa/u;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSa/u;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LSa/u;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LSa/u;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LSa/u;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 9
    .line 10
    iget-object p0, p0, LSa/u;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Ljava/util/ArrayList;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {v0, p0, v1}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->access$playTracks(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;Ljava/util/List;Z)V

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_0
    iget-object v0, p0, LSa/u;->b:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Loi/l;

    .line 24
    .line 25
    iget-object p0, p0, LSa/u;->c:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;

    .line 28
    .line 29
    invoke-static {v0, p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->d(Loi/l;Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;)Lkotlin/Unit;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
