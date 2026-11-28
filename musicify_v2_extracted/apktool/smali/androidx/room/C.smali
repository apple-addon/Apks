.class public final synthetic Landroidx/room/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/room/C;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/room/C;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/room/C;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Landroidx/room/C;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget-object p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 11
    .line 12
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v3, 0x0

    .line 17
    const/16 v6, 0xe

    .line 18
    .line 19
    const v2, 0x7f0a0930

    .line 20
    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 29
    .line 30
    check-cast v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->O1()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :pswitch_1
    check-cast v0, Landroidx/room/RoomTrackingLiveData;

    .line 37
    .line 38
    invoke-static {v0}, Landroidx/room/RoomTrackingLiveData;->access$invalidated(Landroidx/room/RoomTrackingLiveData;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
