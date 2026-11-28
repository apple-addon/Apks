.class public final synthetic Lp0/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Loi/a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/a;->a:Loi/a;

    .line 5
    .line 6
    iput-boolean p2, p0, Lp0/a;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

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
    const p3, -0xbba9706

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p3}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    sget-object p3, Lp0/B0;->a:Lz0/T;

    .line 17
    .line 18
    invoke-interface {p2, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    check-cast p3, Lp0/A0;

    .line 23
    .line 24
    iget-wide v0, p3, Lp0/A0;->a:J

    .line 25
    .line 26
    invoke-interface {p2, v0, v1}, Lz0/n;->f(J)Z

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    iget-object v2, p0, Lp0/a;->a:Loi/a;

    .line 31
    .line 32
    invoke-interface {p2, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    or-int/2addr p3, v3

    .line 37
    iget-boolean p0, p0, Lp0/a;->b:Z

    .line 38
    .line 39
    invoke-interface {p2, p0}, Lz0/n;->c(Z)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    or-int/2addr p3, v3

    .line 44
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    if-nez p3, :cond_0

    .line 49
    .line 50
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 51
    .line 52
    if-ne v3, p3, :cond_1

    .line 53
    .line 54
    :cond_0
    new-instance v3, Lp0/c;

    .line 55
    .line 56
    invoke-direct {v3, v0, v1, v2, p0}, Lp0/c;-><init>(JLoi/a;Z)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    check-cast v3, Loi/l;

    .line 63
    .line 64
    invoke-static {p1, v3}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-interface {p2}, Lz0/n;->J()V

    .line 69
    .line 70
    .line 71
    return-object p0
.end method
