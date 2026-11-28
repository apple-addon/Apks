.class public final LRe/t1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/i4;

.field public final synthetic b:LRe/k4;

.field public final synthetic c:LRe/V0;


# direct methods
.method public constructor <init>(LRe/V0;LRe/i4;LRe/k4;)V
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
    iput-object p2, p0, LRe/t1;->a:LRe/i4;

    .line 5
    .line 6
    iput-object p3, p0, LRe/t1;->b:LRe/k4;

    .line 7
    .line 8
    iput-object p1, p0, LRe/t1;->c:LRe/V0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LRe/t1;->c:LRe/V0;

    .line 2
    .line 3
    iget-object v1, v0, LRe/V0;->f:LRe/c4;

    .line 4
    .line 5
    invoke-virtual {v1}, LRe/c4;->i0()V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LRe/t1;->a:LRe/i4;

    .line 9
    .line 10
    invoke-virtual {v1}, LRe/i4;->a()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iget-object p0, p0, LRe/t1;->b:LRe/k4;

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    iget-object v0, v0, LRe/V0;->f:LRe/c4;

    .line 19
    .line 20
    iget-object v1, v1, LRe/i4;->b:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0, v1, p0}, LRe/c4;->z(Ljava/lang/String;LRe/k4;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object v0, v0, LRe/V0;->f:LRe/c4;

    .line 27
    .line 28
    invoke-virtual {v0, v1, p0}, LRe/c4;->u(LRe/i4;LRe/k4;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
