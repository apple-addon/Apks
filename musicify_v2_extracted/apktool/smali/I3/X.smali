.class public final synthetic LI3/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LX3/n;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/d;

.field public final synthetic b:LX3/n;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/d;LX3/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/X;->a:Landroidx/media3/exoplayer/d;

    .line 5
    .line 6
    iput-object p2, p0, LI3/X;->b:LX3/n;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(JJLz3/r;Landroid/media/MediaFormat;)V
    .locals 7

    .line 1
    move-object v0, p0

    .line 2
    iget-object p0, v0, LI3/X;->a:Landroidx/media3/exoplayer/d;

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-object v0, v0, LI3/X;->b:LX3/n;

    .line 8
    .line 9
    move-wide v1, p1

    .line 10
    move-wide v3, p3

    .line 11
    move-object v5, p5

    .line 12
    move-object v6, p6

    .line 13
    invoke-interface/range {v0 .. v6}, LX3/n;->a(JJLz3/r;Landroid/media/MediaFormat;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual/range {p0 .. p6}, Landroidx/media3/exoplayer/d;->a(JJLz3/r;Landroid/media/MediaFormat;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
