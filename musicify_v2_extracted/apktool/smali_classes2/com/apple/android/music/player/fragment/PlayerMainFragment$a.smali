.class public final Lcom/apple/android/music/player/fragment/PlayerMainFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/fragment/PlayerMainFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$a;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onEventMainThread(Lcom/apple/android/music/events/PlayerFragmentExpandedEvent;)V
    .locals 1

    .line 1
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p0}, Llh/b;->l(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$a;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->SONG:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 13
    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    const/4 v0, 0x0

    .line 20
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->h1(Lcom/apple/android/music/player/fragment/PlayerMainFragment;ZLv5/p;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
