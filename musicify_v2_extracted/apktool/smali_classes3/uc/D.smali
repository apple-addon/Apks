.class public final Luc/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/k;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luc/D;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    iput-object p2, p0, Luc/D;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Luc/D;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lg3/k;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    const-string p2, "$this$Column"

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, LX2/j;->b:Lz0/E1;

    .line 17
    .line 18
    invoke-interface {v4, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Landroid/content/Context;

    .line 23
    .line 24
    const p2, 0x7f1401fb

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string p1, "getString(...)"

    .line 32
    .line 33
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 37
    .line 38
    sget p2, Loc/b;->j:F

    .line 39
    .line 40
    sget p3, Loc/b;->r:F

    .line 41
    .line 42
    add-float/2addr p3, p2

    .line 43
    sget v1, Loc/b;->Y:F

    .line 44
    .line 45
    sget v2, Loc/b;->Z:F

    .line 46
    .line 47
    invoke-static {p1, p2, v1, p3, v2}, Lg3/t;->c(LX2/s;FFFF)LX2/s;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    sget-object p1, Loc/c;->h:Ll3/f;

    .line 52
    .line 53
    sget-object p2, LX2/j;->e:Lz0/E1;

    .line 54
    .line 55
    invoke-interface {v4, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    check-cast p2, Lf3/a;

    .line 60
    .line 61
    iget-object p2, p2, Lf3/a;->e:Lm3/a;

    .line 62
    .line 63
    const/4 p3, 0x4

    .line 64
    invoke-static {p1, p2, v4, p3}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const/4 v3, 0x1

    .line 69
    const/16 v5, 0xc00

    .line 70
    .line 71
    const/4 v6, 0x0

    .line 72
    invoke-static/range {v0 .. v6}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Luc/D;->a:Ljava/util/ArrayList;

    .line 76
    .line 77
    if-nez p1, :cond_0

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    iget-object p2, p0, Luc/D;->b:Lz0/t0;

    .line 81
    .line 82
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    check-cast p2, Ljava/lang/Boolean;

    .line 87
    .line 88
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    iget-object p0, p0, Luc/D;->c:Lz0/t0;

    .line 93
    .line 94
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    check-cast p0, Lmc/O$d;

    .line 99
    .line 100
    iget-object p0, p0, Lmc/O$d;->c:Ljava/lang/String;

    .line 101
    .line 102
    invoke-static {p1, p2, p0}, Luc/G;->j(Ljava/util/ArrayList;ZLjava/lang/String;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    sget-object v3, Luc/a;->c:LH0/h;

    .line 107
    .line 108
    const/4 v1, 0x0

    .line 109
    const/16 v5, 0x6000

    .line 110
    .line 111
    const/4 v2, 0x0

    .line 112
    invoke-static/range {v0 .. v5}, Lpc/c0;->a(Ljava/util/List;LX2/s;LO1/f;Loi/q;Lz0/n;I)V

    .line 113
    .line 114
    .line 115
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0
.end method
