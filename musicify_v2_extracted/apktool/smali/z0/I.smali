.class public final Lz0/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/c1;


# instance fields
.field public final a:LNj/G;


# direct methods
.method public constructor <init>(LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/I;->a:LNj/G;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 0

    .line 1
    return-void
.end method

.method public final e()V
    .locals 1

    .line 1
    iget-object p0, p0, Lz0/I;->a:LNj/G;

    .line 2
    .line 3
    instance-of v0, p0, Lz0/e1;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lz0/e1;

    .line 8
    .line 9
    invoke-virtual {p0}, Lz0/e1;->a()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Lz0/j0;

    .line 14
    .line 15
    invoke-direct {v0}, Lz0/j0;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-static {p0, v0}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    iget-object p0, p0, Lz0/I;->a:LNj/G;

    .line 2
    .line 3
    instance-of v0, p0, Lz0/e1;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lz0/e1;

    .line 8
    .line 9
    invoke-virtual {p0}, Lz0/e1;->a()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Lz0/j0;

    .line 14
    .line 15
    invoke-direct {v0}, Lz0/j0;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-static {p0, v0}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
