.class public final Lx0/e;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:LO0/i;

.field public static final d:LO0/i;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lx0/e;->a:F

    .line 5
    .line 6
    sput v0, Lx0/e;->b:F

    .line 7
    .line 8
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 9
    .line 10
    new-instance v2, Lx0/a;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-static {v1, v2}, Lm1/O;->a(LO0/i;Loi/q;)LO0/i;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    new-instance v3, LI/c1;

    .line 20
    .line 21
    const/4 v4, 0x7

    .line 22
    invoke-direct {v3, v4}, LI/c1;-><init>(I)V

    .line 23
    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    invoke-static {v2, v4, v3}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-static {v2, v0, v3, v5}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    sput-object v2, Lx0/e;->c:LO0/i;

    .line 37
    .line 38
    new-instance v2, Lx0/b;

    .line 39
    .line 40
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-static {v1, v2}, Lm1/O;->a(LO0/i;Loi/q;)LO0/i;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    new-instance v2, LI/d1;

    .line 48
    .line 49
    const/16 v5, 0x8

    .line 50
    .line 51
    invoke-direct {v2, v5}, LI/d1;-><init>(I)V

    .line 52
    .line 53
    .line 54
    invoke-static {v1, v4, v2}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v1, v3, v0, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sput-object v0, Lx0/e;->d:LO0/i;

    .line 63
    .line 64
    return-void
.end method
