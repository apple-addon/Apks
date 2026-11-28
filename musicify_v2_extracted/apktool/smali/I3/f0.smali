.class public final synthetic LI3/f0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/g;

.field public final synthetic b:LUf/E$a;

.field public final synthetic c:LR3/v$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/g;LUf/E$a;LR3/v$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/f0;->a:Landroidx/media3/exoplayer/g;

    .line 5
    .line 6
    iput-object p2, p0, LI3/f0;->b:LUf/E$a;

    .line 7
    .line 8
    iput-object p3, p0, LI3/f0;->c:LR3/v$b;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LI3/f0;->a:Landroidx/media3/exoplayer/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LI3/f0;->b:LUf/E$a;

    .line 7
    .line 8
    invoke-virtual {v1}, LUf/E$a;->g()LUf/l0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->c:LJ3/a;

    .line 13
    .line 14
    iget-object p0, p0, LI3/f0;->c:LR3/v$b;

    .line 15
    .line 16
    invoke-interface {v0, v1, p0}, LJ3/a;->k(LUf/l0;LR3/v$b;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
