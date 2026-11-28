.class public final LRe/b2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:LRe/I1;


# direct methods
.method public constructor <init>(LRe/I1;J)V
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
    iput-wide p2, p0, LRe/b2;->a:J

    .line 5
    .line 6
    iput-object p1, p0, LRe/b2;->b:LRe/I1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LRe/b2;->b:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v1, v1, LRe/x0;->x:LRe/y0;

    .line 8
    .line 9
    iget-wide v2, p0, LRe/b2;->a:J

    .line 10
    .line 11
    invoke-virtual {v1, v2, v3}, LRe/y0;->b(J)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object p0, p0, LRe/m0;->y:LRe/o0;

    .line 23
    .line 24
    const-string v1, "Session timeout duration set"

    .line 25
    .line 26
    invoke-virtual {p0, v0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
