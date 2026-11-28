.class public final LK/E0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK/C0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LK/C0;-><init>(I)V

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
    sput-object v1, LK/E0;->a:Lz0/T;

    .line 13
    .line 14
    return-void
.end method

.method public static final a(LO0/i;LQ/k;LK/B0;)LO0/i;
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    instance-of v0, p2, LK/I0;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    new-instance v0, LK/G0;

    .line 9
    .line 10
    check-cast p2, LK/I0;

    .line 11
    .line 12
    invoke-direct {v0, p1, p2}, LK/G0;-><init>(LQ/k;LK/I0;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_1
    sget-object v0, Lp1/G0;->a:Lp1/G0$a;

    .line 21
    .line 22
    new-instance v1, LK/D0;

    .line 23
    .line 24
    invoke-direct {v1, p2, p1}, LK/D0;-><init>(LK/B0;LQ/k;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, v1}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method
