.class public final synthetic LK3/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LK3/q;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(LK3/q;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/p;->a:LK3/q;

    .line 5
    .line 6
    iput-boolean p2, p0, LK3/p;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LK3/p;->a:LK3/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget v1, LC3/d0;->a:I

    .line 7
    .line 8
    iget-object v0, v0, LK3/q;->b:Landroidx/media3/exoplayer/c$b;

    .line 9
    .line 10
    iget-object v0, v0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 11
    .line 12
    iget-boolean v1, v0, Landroidx/media3/exoplayer/c;->c0:Z

    .line 13
    .line 14
    iget-boolean p0, p0, LK3/p;->b:Z

    .line 15
    .line 16
    if-ne v1, p0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iput-boolean p0, v0, Landroidx/media3/exoplayer/c;->c0:Z

    .line 20
    .line 21
    new-instance v1, LI3/O;

    .line 22
    .line 23
    invoke-direct {v1, p0}, LI3/O;-><init>(Z)V

    .line 24
    .line 25
    .line 26
    const/16 p0, 0x17

    .line 27
    .line 28
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 29
    .line 30
    invoke-virtual {v0, p0, v1}, LC3/w;->f(ILC3/w$a;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
