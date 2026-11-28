.class public final synthetic LI3/h0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/v$c;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/h;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/h0;->a:Landroidx/media3/exoplayer/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LR3/a;Lz3/M;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/h0;->a:Landroidx/media3/exoplayer/h;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/media3/exoplayer/h;->e:Landroidx/media3/exoplayer/d;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 7
    .line 8
    invoke-interface {p0, p1}, LC3/t;->removeMessages(I)V

    .line 9
    .line 10
    .line 11
    const/16 p1, 0x16

    .line 12
    .line 13
    invoke-interface {p0, p1}, LC3/t;->sendEmptyMessage(I)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method
