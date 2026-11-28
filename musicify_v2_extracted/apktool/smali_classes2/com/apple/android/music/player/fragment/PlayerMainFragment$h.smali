.class public final Lcom/apple/android/music/player/fragment/PlayerMainFragment$h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/x$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/fragment/PlayerMainFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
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
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$h;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final u(LJ4/B;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 2
    .line 3
    const-string p1, "com.apple.android.music.EXTRA_REMOTE_PARTY_CONNECTED"

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const-string v0, "com.apple.android.music.EXTRA_REMOTE_PARTY_ROUTE_TYPE"

    .line 16
    .line 17
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$h;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 26
    .line 27
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->v1(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
