.class public final LBa/w;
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
.field public final synthetic a:Lb1/d;

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lz0/t0;


# direct methods
.method public constructor <init>(Lb1/d;Loi/a;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/w;->a:Lb1/d;

    .line 5
    .line 6
    iput-object p2, p0, LBa/w;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, LBa/w;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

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
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget-object v0, LBa/C;->a:LBa/C;

    .line 27
    .line 28
    sget-object p1, LRb/n;->c:Lz0/E1;

    .line 29
    .line 30
    invoke-interface {v5, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Lbc/l;

    .line 35
    .line 36
    iget p2, p2, Lbc/l;->u:F

    .line 37
    .line 38
    new-instance v2, LS/T0;

    .line 39
    .line 40
    invoke-direct {v2, p2, p2, p2, p2}, LS/T0;-><init>(FFFF)V

    .line 41
    .line 42
    .line 43
    sget-object p2, LBa/j0;->a:LBa/j0;

    .line 44
    .line 45
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 46
    .line 47
    invoke-interface {v5, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Lbc/l;

    .line 52
    .line 53
    iget p1, p1, Lbc/l;->t:F

    .line 54
    .line 55
    invoke-static {p2, p1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget-object p2, p0, LBa/w;->c:Lz0/t0;

    .line 60
    .line 61
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    check-cast p2, LBa/l0;

    .line 66
    .line 67
    invoke-static {p1, p2}, LBa/j0;->d(LO0/i;LBa/l0;)LO0/i;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iget-object v3, p0, LBa/w;->a:Lb1/d;

    .line 72
    .line 73
    iget-object v4, p0, LBa/w;->b:Loi/a;

    .line 74
    .line 75
    const/16 v6, 0x6000

    .line 76
    .line 77
    invoke-virtual/range {v0 .. v6}, LBa/C;->c(LO0/i;LS/R0;Lb1/d;Loi/a;Lz0/n;I)V

    .line 78
    .line 79
    .line 80
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0
.end method
