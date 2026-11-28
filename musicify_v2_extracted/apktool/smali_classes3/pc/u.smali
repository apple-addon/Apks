.class public final Lpc/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/z;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LY2/a;

.field public final synthetic b:F

.field public final synthetic c:Lmc/a;

.field public final synthetic d:F


# direct methods
.method public constructor <init>(LY2/a;FLmc/a;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/u;->a:LY2/a;

    .line 5
    .line 6
    iput p2, p0, Lpc/u;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lpc/u;->c:Lmc/a;

    .line 9
    .line 10
    iput p4, p0, Lpc/u;->d:F

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Lg3/z;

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
    const-string p2, "$this$Row"

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 17
    .line 18
    invoke-static {p1}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {p1}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sget p2, Loc/b;->k:F

    .line 27
    .line 28
    invoke-static {p1, p2}, LZ2/H;->a(LX2/s;F)LX2/s;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p2, p0, Lpc/u;->a:LY2/a;

    .line 33
    .line 34
    invoke-static {p1, p2}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    sget v6, Loc/b;->n:F

    .line 39
    .line 40
    sget v8, Loc/b;->o:F

    .line 41
    .line 42
    const/4 v9, 0x0

    .line 43
    const/16 v10, 0xa

    .line 44
    .line 45
    const/4 v7, 0x0

    .line 46
    invoke-static/range {v5 .. v10}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance p1, Lpc/t;

    .line 51
    .line 52
    iget p2, p0, Lpc/u;->b:F

    .line 53
    .line 54
    iget-object p3, p0, Lpc/u;->c:Lmc/a;

    .line 55
    .line 56
    iget p0, p0, Lpc/u;->d:F

    .line 57
    .line 58
    invoke-direct {p1, p2, p3, p0}, Lpc/t;-><init>(FLmc/a;F)V

    .line 59
    .line 60
    .line 61
    const p0, -0x43203e9d

    .line 62
    .line 63
    .line 64
    const/4 p2, 0x1

    .line 65
    invoke-static {p0, p2, p1, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    const/16 v5, 0xc00

    .line 70
    .line 71
    const/4 v6, 0x2

    .line 72
    const/4 v1, 0x0

    .line 73
    const/4 v2, 0x1

    .line 74
    invoke-static/range {v0 .. v6}, Lg3/y;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 75
    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0
.end method
