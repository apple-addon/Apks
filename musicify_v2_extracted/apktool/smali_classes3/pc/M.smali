.class public final Lpc/M;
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
.field public final synthetic a:I

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Z

.field public final synthetic d:Lz0/t0;


# direct methods
.method public constructor <init>(ILandroid/content/Context;ZLz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lpc/M;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lpc/M;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-boolean p3, p0, Lpc/M;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lpc/M;->d:Lz0/t0;

    .line 11
    .line 12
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
    goto :goto_2

    .line 26
    :cond_1
    :goto_0
    new-instance v0, LX2/a;

    .line 27
    .line 28
    iget p1, p0, Lpc/M;->a:I

    .line 29
    .line 30
    invoke-direct {v0, p1}, LX2/a;-><init>(I)V

    .line 31
    .line 32
    .line 33
    iget-boolean p1, p0, Lpc/M;->c:Z

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    iget-object p1, p0, Lpc/M;->d:Lz0/t0;

    .line 38
    .line 39
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Lmc/O$d;

    .line 44
    .line 45
    iget-boolean p1, p1, Lmc/O$d;->i:Z

    .line 46
    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    const p1, 0x7f1407b7

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    const p1, 0x7f1407d1

    .line 54
    .line 55
    .line 56
    :goto_1
    iget-object p0, p0, Lpc/M;->b:Landroid/content/Context;

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    sget-object p0, LX2/j;->e:Lz0/E1;

    .line 63
    .line 64
    invoke-interface {v5, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    check-cast p0, Lf3/a;

    .line 69
    .line 70
    iget-object p0, p0, Lf3/a;->e:Lm3/a;

    .line 71
    .line 72
    new-instance v4, LX2/f;

    .line 73
    .line 74
    new-instance p1, LX2/F;

    .line 75
    .line 76
    invoke-direct {p1, p0}, LX2/F;-><init>(Lm3/a;)V

    .line 77
    .line 78
    .line 79
    invoke-direct {v4, p1}, LX2/f;-><init>(LX2/F;)V

    .line 80
    .line 81
    .line 82
    sget-object p0, LX2/s$a;->a:LX2/s$a;

    .line 83
    .line 84
    sget p1, Loc/b;->M:F

    .line 85
    .line 86
    invoke-static {p0, p1}, Lg3/B;->e(LX2/s;F)LX2/s;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    const/4 v3, 0x0

    .line 91
    const v6, 0x8000

    .line 92
    .line 93
    .line 94
    const/16 v7, 0x8

    .line 95
    .line 96
    invoke-static/range {v0 .. v7}, LX2/D;->a(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;Lz0/n;II)V

    .line 97
    .line 98
    .line 99
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0
.end method
