.class public final Lwa/i0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lwa/B0;

.field public final synthetic b:Ljava/lang/Integer;

.field public final synthetic c:LN8/d;


# direct methods
.method public constructor <init>(Lwa/B0;Ljava/lang/Integer;LN8/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/i0;->a:Lwa/B0;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/i0;->b:Ljava/lang/Integer;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/i0;->c:LN8/d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const-string v0, "$this$item"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    iget-object p1, p0, Lwa/i0;->b:Ljava/lang/Integer;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    const/4 p3, 0x0

    .line 40
    const/4 v0, 0x0

    .line 41
    iget-object v1, p0, Lwa/i0;->a:Lwa/B0;

    .line 42
    .line 43
    invoke-static {v0, v1, p1, p2, p3}, LVb/X;->d(LO0/i;Lwa/B0;ILz0/n;I)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v1}, Lwa/B0;->getId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const p3, 0x305b0db0

    .line 51
    .line 52
    .line 53
    invoke-interface {p2, p3}, Lz0/n;->P(I)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p2, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p3

    .line 60
    iget-object p0, p0, Lwa/i0;->c:LN8/d;

    .line 61
    .line 62
    invoke-interface {p2, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    or-int/2addr p3, v2

    .line 67
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    if-nez p3, :cond_2

    .line 72
    .line 73
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 74
    .line 75
    if-ne v2, p3, :cond_3

    .line 76
    .line 77
    :cond_2
    new-instance v2, Lwa/h0;

    .line 78
    .line 79
    invoke-direct {v2, v1, p0, v0}, Lwa/h0;-><init>(Lwa/B0;LN8/d;Lkotlin/coroutines/Continuation;)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p2, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    check-cast v2, Loi/p;

    .line 86
    .line 87
    invoke-interface {p2}, Lz0/n;->J()V

    .line 88
    .line 89
    .line 90
    invoke-static {p1, v2, p2}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 91
    .line 92
    .line 93
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0
.end method
