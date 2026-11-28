.class public final Landroidx/mediarouter/app/q$e;
.super Landroid/support/v4/media/session/MediaControllerCompat$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/mediarouter/app/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation


# instance fields
.field public final synthetic d:Landroidx/mediarouter/app/q;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/mediarouter/app/q$e;->d:Landroidx/mediarouter/app/q;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/support/v4/media/session/MediaControllerCompat$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroid/support/v4/media/MediaMetadataCompat;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroid/support/v4/media/MediaMetadataCompat;->a()Landroid/support/v4/media/MediaDescriptionCompat;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    iget-object p0, p0, Landroidx/mediarouter/app/q$e;->d:Landroidx/mediarouter/app/q;

    .line 10
    .line 11
    iput-object p1, p0, Landroidx/mediarouter/app/q;->n0:Landroid/support/v4/media/MediaDescriptionCompat;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/mediarouter/app/q;->f()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/mediarouter/app/q;->k()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/q$e;->d:Landroidx/mediarouter/app/q;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/mediarouter/app/q;->l0:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Landroidx/mediarouter/app/q;->m0:Landroidx/mediarouter/app/q$e;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/support/v4/media/session/MediaControllerCompat;->e(Landroid/support/v4/media/session/MediaControllerCompat$a;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Landroidx/mediarouter/app/q;->l0:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 14
    .line 15
    :cond_0
    return-void
.end method
