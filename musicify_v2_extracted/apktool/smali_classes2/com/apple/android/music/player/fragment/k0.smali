.class public final Lcom/apple/android/music/player/fragment/k0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

.field public final synthetic b:Landroid/os/Bundle;

.field public final synthetic c:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/k0;->c:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/k0;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/k0;->b:Landroid/os/Bundle;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/k0;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/k0;->b:Landroid/os/Bundle;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/k0;->c:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->s1(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
