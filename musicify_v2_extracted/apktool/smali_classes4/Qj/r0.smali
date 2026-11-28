.class public final LQj/r0;
.super LRj/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LRj/d<",
        "LQj/o0<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public a:J

.field public b:LNj/l;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LRj/d;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, LQj/r0;->a:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LRj/b;)Z
    .locals 4

    .line 1
    check-cast p1, LQj/o0;

    .line 2
    .line 3
    iget-wide v0, p0, LQj/r0;->a:J

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long v0, v0, v2

    .line 8
    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return p0

    .line 13
    :cond_0
    iget-wide v0, p1, LQj/o0;->j:J

    .line 14
    .line 15
    iget-wide v2, p1, LQj/o0;->k:J

    .line 16
    .line 17
    cmp-long v2, v0, v2

    .line 18
    .line 19
    if-gez v2, :cond_1

    .line 20
    .line 21
    iput-wide v0, p1, LQj/o0;->k:J

    .line 22
    .line 23
    :cond_1
    iput-wide v0, p0, LQj/r0;->a:J

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    return p0
.end method

.method public final b(LRj/b;)[Lkotlin/coroutines/Continuation;
    .locals 4

    .line 1
    check-cast p1, LQj/o0;

    .line 2
    .line 3
    iget-wide v0, p0, LQj/r0;->a:J

    .line 4
    .line 5
    const-wide/16 v2, -0x1

    .line 6
    .line 7
    iput-wide v2, p0, LQj/r0;->a:J

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iput-object v2, p0, LQj/r0;->b:LNj/l;

    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, LQj/o0;->v(J)[Lkotlin/coroutines/Continuation;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
