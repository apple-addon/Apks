.class public final synthetic LX3/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LX3/I;

.field public final synthetic b:Lz3/r;

.field public final synthetic c:LI3/f;


# direct methods
.method public synthetic constructor <init>(LX3/I;Lz3/r;LI3/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX3/G;->a:LX3/I;

    .line 5
    .line 6
    iput-object p2, p0, LX3/G;->b:Lz3/r;

    .line 7
    .line 8
    iput-object p3, p0, LX3/G;->c:LI3/f;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LX3/G;->a:LX3/I;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget v1, LC3/d0;->a:I

    .line 7
    .line 8
    iget-object v0, v0, LX3/I;->b:Landroidx/media3/exoplayer/c$b;

    .line 9
    .line 10
    iget-object v0, v0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 16
    .line 17
    iget-object v1, p0, LX3/G;->b:Lz3/r;

    .line 18
    .line 19
    iget-object p0, p0, LX3/G;->c:LI3/f;

    .line 20
    .line 21
    invoke-interface {v0, v1, p0}, LJ3/a;->h(Lz3/r;LI3/f;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
