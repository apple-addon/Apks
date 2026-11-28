.class public final Lw0/f1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lw0/p1;

.field public final synthetic b:Lw0/F0;


# direct methods
.method public constructor <init>(Lw0/p1;Lw0/F0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/f1;->a:Lw0/p1;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/f1;->b:Lw0/F0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p2, p1, 0x3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq p2, v0, :cond_0

    .line 15
    .line 16
    move p2, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p2, 0x0

    .line 19
    :goto_0
    and-int/2addr p1, v1

    .line 20
    invoke-interface {v4, p1, p2}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_3

    .line 25
    .line 26
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    sget-object p2, Lw0/U0;->c:LS/T0;

    .line 29
    .line 30
    invoke-static {p1, p2}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object p1, p0, Lw0/f1;->a:Lw0/p1;

    .line 35
    .line 36
    invoke-virtual {p1}, Lw0/p1;->a()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-interface {v4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    if-nez p2, :cond_1

    .line 49
    .line 50
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 51
    .line 52
    if-ne v2, p2, :cond_2

    .line 53
    .line 54
    :cond_1
    new-instance v2, LK/b0;

    .line 55
    .line 56
    const/16 p2, 0xb

    .line 57
    .line 58
    invoke-direct {v2, p1, p2}, LK/b0;-><init>(Ljava/lang/Object;I)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v4, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    check-cast v2, Loi/l;

    .line 65
    .line 66
    iget-object v3, p0, Lw0/f1;->b:Lw0/F0;

    .line 67
    .line 68
    const/4 v5, 0x6

    .line 69
    invoke-static/range {v0 .. v5}, Lw0/U0;->d(LO0/i;ILoi/l;Lw0/F0;Lz0/n;I)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    invoke-interface {v4}, Lz0/n;->I()V

    .line 74
    .line 75
    .line 76
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0
.end method
