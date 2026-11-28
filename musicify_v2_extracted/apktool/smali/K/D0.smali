.class public final synthetic LK/D0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:LK/B0;

.field public final synthetic b:LQ/k;


# direct methods
.method public synthetic constructor <init>(LK/B0;LQ/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK/D0;->a:LK/B0;

    .line 5
    .line 6
    iput-object p2, p0, LK/D0;->b:LQ/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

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
    const p1, -0x15193045

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LK/D0;->a:LK/B0;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const p0, 0x4af582f5    # 8044922.5f

    .line 22
    .line 23
    .line 24
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p2}, Lz0/n;->J()V

    .line 28
    .line 29
    .line 30
    sget-object p0, LK/T0;->a:LK/T0;

    .line 31
    .line 32
    invoke-interface {p2, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    if-nez p1, :cond_0

    .line 41
    .line 42
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 43
    .line 44
    if-ne p3, p1, :cond_1

    .line 45
    .line 46
    :cond_0
    new-instance p3, LK/F0;

    .line 47
    .line 48
    invoke-direct {p3, p0}, LK/F0;-><init>(LK/T0;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p2, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    check-cast p3, LK/F0;

    .line 55
    .line 56
    invoke-interface {p2}, Lz0/n;->J()V

    .line 57
    .line 58
    .line 59
    return-object p3
.end method
