.class public final Lq0/L;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:LI/R0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/R0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/16 v0, 0x38

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lq0/L;->a:F

    .line 5
    .line 6
    const/16 v0, 0x190

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Lq0/L;->b:F

    .line 10
    .line 11
    new-instance v0, LI/R0;

    .line 12
    .line 13
    const/16 v1, 0x100

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x6

    .line 17
    invoke-direct {v0, v1, v2, v3}, LI/R0;-><init>(ILI/B;I)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lq0/L;->c:LI/R0;

    .line 21
    .line 22
    return-void
.end method

.method public static final a(Lq0/N;Lz0/n;)Lq0/M;
    .locals 7

    .line 1
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 2
    .line 3
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-ne v1, v0, :cond_0

    .line 8
    .line 9
    new-instance v1, LBc/b;

    .line 10
    .line 11
    const/16 v2, 0x9

    .line 12
    .line 13
    invoke-direct {v1, v2}, LBc/b;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    check-cast v1, Loi/l;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    new-array v3, v2, [Ljava/lang/Object;

    .line 23
    .line 24
    new-instance v4, LS/d;

    .line 25
    .line 26
    const/4 v5, 0x2

    .line 27
    const/4 v6, 0x0

    .line 28
    invoke-direct {v4, v5, v6}, LS/d;-><init>(IB)V

    .line 29
    .line 30
    .line 31
    new-instance v5, LCk/j0;

    .line 32
    .line 33
    const/4 v6, 0x5

    .line 34
    invoke-direct {v5, v1, v6}, LCk/j0;-><init>(Ljava/lang/Object;I)V

    .line 35
    .line 36
    .line 37
    new-instance v6, LL0/u;

    .line 38
    .line 39
    invoke-direct {v6, v4, v5}, LL0/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    if-nez v4, :cond_1

    .line 51
    .line 52
    if-ne v5, v0, :cond_2

    .line 53
    .line 54
    :cond_1
    new-instance v5, Lcb/H0;

    .line 55
    .line 56
    const/4 v0, 0x3

    .line 57
    invoke-direct {v5, p0, v0, v1}, Lcb/H0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-interface {p1, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    check-cast v5, Loi/a;

    .line 64
    .line 65
    invoke-static {v3, v6, v5, p1, v2}, LL0/d;->b([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Lq0/M;

    .line 70
    .line 71
    return-object p0
.end method
