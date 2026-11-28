.class public final synthetic LI3/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/function/IntConsumer;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/c$e;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/c$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/S;->a:Landroidx/media3/exoplayer/c$e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(I)V
    .locals 2

    .line 1
    iget-object p0, p0, LI3/S;->a:Landroidx/media3/exoplayer/c$e;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/media3/exoplayer/c$e;->c:Landroidx/media3/exoplayer/c;

    .line 4
    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/c;->h0:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x1

    .line 15
    const/16 v1, 0x13

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1, p1}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
