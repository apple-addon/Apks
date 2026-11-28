.class public final Lsc/A;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LQ7/f;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, LQ7/f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/T;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lsc/A;->a:Lz0/T;

    .line 13
    .line 14
    return-void
.end method

.method public static final a(Lsc/q;LH0/h;Lz0/n;I)V
    .locals 3

    .line 1
    const-string v0, "colors"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x7bb59ee8

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x2

    .line 22
    :goto_0
    or-int/2addr v0, p3

    .line 23
    and-int/lit8 v0, v0, 0x13

    .line 24
    .line 25
    const/16 v1, 0x12

    .line 26
    .line 27
    if-ne v0, v1, :cond_2

    .line 28
    .line 29
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    :goto_1
    sget-object v0, Lsc/A;->a:Lz0/T;

    .line 41
    .line 42
    invoke-virtual {v0, p0}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sget-object v1, Lw0/S5;->a:Lz0/T;

    .line 47
    .line 48
    sget-object v2, Lz1/X;->d:Lz1/X;

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    filled-new-array {v0, v1}, [Lz0/P0;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const/16 v1, 0x38

    .line 59
    .line 60
    invoke-static {v0, p1, p2, v1}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 61
    .line 62
    .line 63
    :goto_2
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    if-eqz p2, :cond_3

    .line 68
    .line 69
    new-instance v0, Lsc/z;

    .line 70
    .line 71
    invoke-direct {v0, p0, p1, p3}, Lsc/z;-><init>(Lsc/q;LH0/h;I)V

    .line 72
    .line 73
    .line 74
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 75
    .line 76
    :cond_3
    return-void
.end method
