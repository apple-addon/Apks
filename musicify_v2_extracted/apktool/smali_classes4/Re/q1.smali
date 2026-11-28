.class public final LRe/q1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "[B>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LRe/V0;


# direct methods
.method public constructor <init>(LRe/V0;LRe/G;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRe/q1;->a:LRe/V0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LRe/q1;->a:LRe/V0;

    .line 2
    .line 3
    iget-object v0, p0, LRe/V0;->f:LRe/c4;

    .line 4
    .line 5
    invoke-virtual {v0}, LRe/c4;->i0()V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LRe/V0;->f:LRe/c4;

    .line 9
    .line 10
    iget-object p0, p0, LRe/c4;->h:LRe/A2;

    .line 11
    .line 12
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v0, "Unexpected call on client side"

    .line 26
    .line 27
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0
.end method
