.class public final Lpc/s;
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
.field public final synthetic a:Lmc/a;

.field public final synthetic b:F


# direct methods
.method public constructor <init>(FLmc/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lpc/s;->a:Lmc/a;

    .line 5
    .line 6
    iput p1, p0, Lpc/s;->b:F

    .line 7
    .line 8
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
    iget-object p1, p0, Lpc/s;->a:Lmc/a;

    .line 17
    .line 18
    invoke-interface {p1}, Lmc/a;->isExplicit()Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    const-string p3, ""

    .line 23
    .line 24
    if-eqz p2, :cond_3

    .line 25
    .line 26
    sget-object p2, Lmc/O;->a:Lmc/O;

    .line 27
    .line 28
    invoke-interface {p1}, Lmc/a;->getTitle()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, Lmc/O;->b(Ljava/lang/String;)Landroid/text/SpannableString;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    if-eqz p2, :cond_1

    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    if-nez p2, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move-object v0, p2

    .line 49
    goto :goto_2

    .line 50
    :cond_1
    :goto_0
    invoke-interface {p1}, Lmc/a;->getTitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-nez p1, :cond_2

    .line 55
    .line 56
    :goto_1
    move-object v0, p3

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    move-object v0, p1

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    invoke-interface {p1}, Lmc/a;->getTitle()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-nez p1, :cond_2

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :goto_2
    sget-object p1, Loc/c;->c:Ll3/f;

    .line 68
    .line 69
    sget-object p2, LX2/j;->e:Lz0/E1;

    .line 70
    .line 71
    invoke-interface {v4, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    check-cast p2, Lf3/a;

    .line 76
    .line 77
    iget-object p2, p2, Lf3/a;->t:Lm3/a;

    .line 78
    .line 79
    const/4 p3, 0x4

    .line 80
    invoke-static {p1, p2, v4, p3}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    iget p0, p0, Lpc/s;->b:F

    .line 85
    .line 86
    float-to-double p0, p0

    .line 87
    const-wide/high16 p2, 0x3ff8000000000000L    # 1.5

    .line 88
    .line 89
    cmpg-double p0, p0, p2

    .line 90
    .line 91
    if-gez p0, :cond_4

    .line 92
    .line 93
    const/4 p0, 0x2

    .line 94
    :goto_3
    move v3, p0

    .line 95
    goto :goto_4

    .line 96
    :cond_4
    const/4 p0, 0x1

    .line 97
    goto :goto_3

    .line 98
    :goto_4
    const/4 v1, 0x0

    .line 99
    const/4 v5, 0x0

    .line 100
    const/4 v6, 0x2

    .line 101
    invoke-static/range {v0 .. v6}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 102
    .line 103
    .line 104
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0
.end method
