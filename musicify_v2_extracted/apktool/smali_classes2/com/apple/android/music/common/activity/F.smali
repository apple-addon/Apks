.class public final Lcom/apple/android/music/common/activity/F;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation


# static fields
.field public static final a:LQj/k0;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, LP9/f;->a:LP9/f;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    sget-object v1, LP9/f;->l:LQj/k0;

    .line 21
    .line 22
    new-instance v2, Lcom/apple/android/music/common/activity/F$a;

    .line 23
    .line 24
    invoke-direct {v2, v1}, Lcom/apple/android/music/common/activity/F$a;-><init>(LQj/n0;)V

    .line 25
    .line 26
    .line 27
    sget-object v4, LQj/u0$a;->a:LE5/c;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-static {v2, v1}, LQj/Z;->a(LQj/g;I)LQj/t0;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget v3, v2, LQj/t0;->b:I

    .line 35
    .line 36
    iget-object v5, v2, LQj/t0;->c:LPj/a;

    .line 37
    .line 38
    invoke-static {v1, v3, v5}, LQj/q0;->a(IILPj/a;)LQj/o0;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    sget-object v7, LQj/q0;->a:LUj/y;

    .line 43
    .line 44
    invoke-virtual {v4, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    sget-object v1, LNj/I;->DEFAULT:LNj/I;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    sget-object v1, LNj/I;->UNDISPATCHED:LNj/I;

    .line 54
    .line 55
    :goto_0
    new-instance v3, LQj/Y;

    .line 56
    .line 57
    const/4 v8, 0x0

    .line 58
    iget-object v5, v2, LQj/t0;->a:LQj/g;

    .line 59
    .line 60
    invoke-direct/range {v3 .. v8}, LQj/Y;-><init>(LQj/u0;LQj/g;LQj/i0;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V

    .line 61
    .line 62
    .line 63
    iget-object v2, v2, LQj/t0;->d:Lei/e;

    .line 64
    .line 65
    invoke-static {v0, v2, v1, v3}, LNj/g;->b(LNj/G;Lei/e;LNj/I;Loi/p;)LNj/J0;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v1, LQj/k0;

    .line 70
    .line 71
    invoke-direct {v1, v6, v0}, LQj/k0;-><init>(LQj/i0;LNj/J0;)V

    .line 72
    .line 73
    .line 74
    sput-object v1, Lcom/apple/android/music/common/activity/F;->a:LQj/k0;

    .line 75
    .line 76
    return-void
.end method
