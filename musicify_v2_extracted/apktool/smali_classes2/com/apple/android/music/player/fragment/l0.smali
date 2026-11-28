.class public final Lcom/apple/android/music/player/fragment/l0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/o;

.field public final synthetic b:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

.field public final synthetic c:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;Landroidx/fragment/app/o;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/l0;->c:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/l0;->a:Landroidx/fragment/app/o;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/l0;->b:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/l0;->a:Landroidx/fragment/app/o;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->SONG:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/l0;->c:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/l0;->b:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 10
    .line 11
    if-eq p0, v1, :cond_0

    .line 12
    .line 13
    iget-object p0, v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 14
    .line 15
    if-ne p0, v1, :cond_2

    .line 16
    .line 17
    :cond_0
    iget-object p0, v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 18
    .line 19
    if-ne p0, v1, :cond_1

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    :goto_0
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getSharedElementEnterTransition()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lv5/p;

    .line 29
    .line 30
    invoke-static {v2, p0, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->h1(Lcom/apple/android/music/player/fragment/PlayerMainFragment;ZLv5/p;)V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
.end method
