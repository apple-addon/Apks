.class public final synthetic LI3/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LN3/d;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/d;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/Y;->a:Landroidx/media3/exoplayer/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object p0, p0, LI3/Y;->a:Landroidx/media3/exoplayer/d;

    .line 2
    .line 3
    iget-boolean v0, p0, Landroidx/media3/exoplayer/d;->h0:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 8
    .line 9
    const/16 v0, 0x25

    .line 10
    .line 11
    invoke-interface {p0, v0}, LC3/t;->obtainMessage(I)LC3/S$a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, LC3/S$a;->b()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
