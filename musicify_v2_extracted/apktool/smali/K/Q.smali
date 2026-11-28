.class public final synthetic LK/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Loi/a;


# direct methods
.method public synthetic constructor <init>(Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK/Q;->a:Loi/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LO0/i;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const p1, -0x2d10e1f7

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    sget-object p1, LK/E0;->a:Lz0/T;

    .line 17
    .line 18
    invoke-interface {p2, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    move-object v2, p1

    .line 23
    check-cast v2, LK/B0;

    .line 24
    .line 25
    instance-of p1, v2, LK/I0;

    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    const p1, -0x5fa58202

    .line 30
    .line 31
    .line 32
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p2}, Lz0/n;->J()V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    :goto_0
    move-object v1, p1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    const p1, -0x5fa37bf8

    .line 42
    .line 43
    .line 44
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 52
    .line 53
    if-ne p1, p3, :cond_1

    .line 54
    .line 55
    invoke-static {p2}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    :cond_1
    check-cast p1, LQ/k;

    .line 60
    .line 61
    invoke-interface {p2}, Lz0/n;->J()V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :goto_1
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 66
    .line 67
    const/4 v4, 0x0

    .line 68
    iget-object v5, p0, LK/Q;->a:Loi/a;

    .line 69
    .line 70
    const/4 v3, 0x1

    .line 71
    invoke-static/range {v0 .. v5}, LK/U;->a(LO0/i;LQ/k;LK/B0;ZLw1/l;Loi/a;)LO0/i;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-interface {p2}, Lz0/n;->J()V

    .line 76
    .line 77
    .line 78
    return-object p0
.end method
