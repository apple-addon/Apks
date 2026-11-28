.class public final LK/d0$a;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK/d0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final L:LQ/k;

.field public M:Z

.field public Q:Z

.field public T:Z


# direct methods
.method public constructor <init>(LQ/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK/d0$a;->L:LQ/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i(Lo1/H;)V
    .locals 12

    .line 1
    invoke-virtual {p1}, Lo1/H;->Z1()V

    .line 2
    .line 3
    .line 4
    iget-boolean v1, p0, LK/d0$a;->M:Z

    .line 5
    .line 6
    iget-object v3, p1, Lo1/H;->a:LX0/a;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    sget-wide v0, LV0/y;->b:J

    .line 11
    .line 12
    const v4, 0x3e99999a    # 0.3f

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1, v4}, LV0/y;->b(JF)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-interface {v3}, LX0/e;->c()J

    .line 20
    .line 21
    .line 22
    move-result-wide v7

    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v10, 0x0

    .line 25
    const-wide/16 v5, 0x0

    .line 26
    .line 27
    const/16 v11, 0x7a

    .line 28
    .line 29
    move-object v2, p1

    .line 30
    move-wide v3, v0

    .line 31
    invoke-static/range {v2 .. v11}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-boolean v1, p0, LK/d0$a;->Q:Z

    .line 36
    .line 37
    if-nez v1, :cond_2

    .line 38
    .line 39
    iget-boolean v0, p0, LK/d0$a;->T:Z

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    return-void

    .line 45
    :cond_2
    :goto_0
    sget-wide v0, LV0/y;->b:J

    .line 46
    .line 47
    const v2, 0x3dcccccd    # 0.1f

    .line 48
    .line 49
    .line 50
    invoke-static {v0, v1, v2}, LV0/y;->b(JF)J

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    invoke-interface {v3}, LX0/e;->c()J

    .line 55
    .line 56
    .line 57
    move-result-wide v7

    .line 58
    const/4 v9, 0x0

    .line 59
    const/4 v10, 0x0

    .line 60
    const-wide/16 v5, 0x0

    .line 61
    .line 62
    const/16 v11, 0x7a

    .line 63
    .line 64
    move-object v2, p1

    .line 65
    move-wide v3, v0

    .line 66
    invoke-static/range {v2 .. v11}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final j2()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LK/d0$a$a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, LK/d0$a$a;-><init>(LK/d0$a;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method
