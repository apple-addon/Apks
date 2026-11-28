.class public final LRe/n1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/k4;

.field public final synthetic b:LRe/V0;


# direct methods
.method public constructor <init>(LRe/V0;LRe/k4;)V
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
    iput-object p2, p0, LRe/n1;->a:LRe/k4;

    .line 5
    .line 6
    iput-object p1, p0, LRe/n1;->b:LRe/V0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LRe/n1;->b:LRe/V0;

    .line 2
    .line 3
    iget-object v1, v0, LRe/V0;->f:LRe/c4;

    .line 4
    .line 5
    invoke-virtual {v1}, LRe/c4;->i0()V

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, LRe/V0;->f:LRe/c4;

    .line 9
    .line 10
    invoke-static {v0}, LF9/k;->f(LRe/c4;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LRe/n1;->a:LRe/k4;

    .line 14
    .line 15
    iget-object v1, p0, LRe/k4;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1}, Lne/m;->e(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p0}, LRe/c4;->c0(LRe/k4;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p0}, LRe/c4;->b0(LRe/k4;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
