.class public final Lcom/apple/android/music/player/fragment/p0;
.super Lv5/s;
.source "MusicApp"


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
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/p0;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final e(Lv5/p;)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/p0;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->k:Z

    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->j:Z

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 13
    .line 14
    if-eq p1, v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 21
    .line 22
    invoke-static {p1, p0}, Lcom/apple/android/music/player/f1;->g(Landroidx/fragment/app/t;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
