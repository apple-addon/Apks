.class public final Lpc/e;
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:F


# direct methods
.method public constructor <init>(Ljava/lang/String;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/e;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lpc/e;->b:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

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
    new-instance v0, LX2/a;

    .line 27
    .line 28
    const p1, 0x7f080664

    .line 29
    .line 30
    .line 31
    invoke-direct {v0, p1}, LX2/a;-><init>(I)V

    .line 32
    .line 33
    .line 34
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 35
    .line 36
    iget p2, p0, Lpc/e;->b:F

    .line 37
    .line 38
    const v1, 0x3f19999a    # 0.6f

    .line 39
    .line 40
    .line 41
    mul-float/2addr p2, v1

    .line 42
    invoke-static {p1, p2}, Lg3/B;->e(LX2/s;F)LX2/s;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    sget-object p1, LX2/j;->e:Lz0/E1;

    .line 47
    .line 48
    invoke-interface {v5, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lf3/a;

    .line 53
    .line 54
    iget-object p1, p1, Lf3/a;->r:Lm3/a;

    .line 55
    .line 56
    new-instance v4, LX2/f;

    .line 57
    .line 58
    new-instance p2, LX2/F;

    .line 59
    .line 60
    invoke-direct {p2, p1}, LX2/F;-><init>(Lm3/a;)V

    .line 61
    .line 62
    .line 63
    invoke-direct {v4, p2}, LX2/f;-><init>(LX2/F;)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, Lpc/e;->a:Ljava/lang/String;

    .line 67
    .line 68
    const v6, 0x8000

    .line 69
    .line 70
    .line 71
    const/16 v7, 0x8

    .line 72
    .line 73
    const/4 v3, 0x0

    .line 74
    invoke-static/range {v0 .. v7}, LX2/D;->a(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;Lz0/n;II)V

    .line 75
    .line 76
    .line 77
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0
.end method
