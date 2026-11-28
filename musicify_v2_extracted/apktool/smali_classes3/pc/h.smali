.class public final Lpc/h;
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


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/h;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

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
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_1
    :goto_0
    sget-object p1, LX2/j;->a:Lz0/E1;

    .line 27
    .line 28
    invoke-interface {v4, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, LO1/h;

    .line 33
    .line 34
    iget-wide p1, p1, LO1/h;->a:J

    .line 35
    .line 36
    invoke-static {p1, p2}, LO1/h;->b(J)F

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    sget p2, Loc/b;->E:F

    .line 41
    .line 42
    invoke-static {p1, p2}, LO1/f;->a(FF)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-gez p1, :cond_2

    .line 47
    .line 48
    sget p1, Loc/b;->j:F

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    sget p1, Loc/b;->F:F

    .line 52
    .line 53
    :goto_1
    sget-object p2, LX2/s$a;->a:LX2/s$a;

    .line 54
    .line 55
    invoke-static {p2, p1}, Lg3/t;->b(LX2/s;F)LX2/s;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    sget-object p1, Loc/c;->c:Ll3/f;

    .line 60
    .line 61
    sget-object p2, LX2/j;->e:Lz0/E1;

    .line 62
    .line 63
    invoke-interface {v4, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    check-cast p2, Lf3/a;

    .line 68
    .line 69
    iget-object p2, p2, Lf3/a;->e:Lm3/a;

    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    invoke-static {p1, p2, v4, v0}, Loc/c;->a(Ll3/f;Lm3/a;Lz0/n;I)Ll3/f;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    const/16 v5, 0xc00

    .line 77
    .line 78
    const/4 v6, 0x0

    .line 79
    iget-object v0, p0, Lpc/h;->a:Ljava/lang/String;

    .line 80
    .line 81
    const/4 v3, 0x2

    .line 82
    invoke-static/range {v0 .. v6}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 83
    .line 84
    .line 85
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0
.end method
