.class public final LRe/q2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/y1;

.field public final synthetic b:J

.field public final synthetic c:Z

.field public final synthetic d:LRe/I1;


# direct methods
.method public constructor <init>(LRe/I1;LRe/y1;JZ)V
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
    iput-object p2, p0, LRe/q2;->a:LRe/y1;

    .line 5
    .line 6
    iput-wide p3, p0, LRe/q2;->b:J

    .line 7
    .line 8
    iput-boolean p5, p0, LRe/q2;->c:Z

    .line 9
    .line 10
    iput-object p1, p0, LRe/q2;->d:LRe/I1;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v0, p0, LRe/q2;->d:LRe/I1;

    .line 2
    .line 3
    iget-object v1, p0, LRe/q2;->a:LRe/y1;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LRe/I1;->s(LRe/y1;)V

    .line 6
    .line 7
    .line 8
    const/4 v6, 0x1

    .line 9
    iget-boolean v7, p0, LRe/q2;->c:Z

    .line 10
    .line 11
    iget-object v2, p0, LRe/q2;->d:LRe/I1;

    .line 12
    .line 13
    iget-object v3, p0, LRe/q2;->a:LRe/y1;

    .line 14
    .line 15
    iget-wide v4, p0, LRe/q2;->b:J

    .line 16
    .line 17
    invoke-static/range {v2 .. v7}, LRe/I1;->u(LRe/I1;LRe/y1;JZZ)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
