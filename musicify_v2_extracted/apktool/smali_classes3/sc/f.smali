.class public final Lsc/f;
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
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lsc/k;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lsc/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsc/f;->a:Ljava/util/List;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lz0/n;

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
    invoke-interface {v3}, Lz0/n;->j()Z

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
    invoke-interface {v3}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget p1, Loc/b;->C:F

    .line 27
    .line 28
    sget v0, Loc/b;->m:F

    .line 29
    .line 30
    int-to-float p2, p2

    .line 31
    mul-float/2addr v0, p2

    .line 32
    add-float/2addr v0, p1

    .line 33
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 34
    .line 35
    const/high16 p2, 0x3f800000    # 1.0f

    .line 36
    .line 37
    invoke-static {p1, p2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    sget v5, Loc/b;->j:F

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    const/4 v9, 0x2

    .line 45
    move v7, v5

    .line 46
    move v8, v5

    .line 47
    invoke-static/range {v4 .. v9}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance p2, Lsc/e;

    .line 52
    .line 53
    iget-object p0, p0, Lsc/f;->a:Ljava/util/List;

    .line 54
    .line 55
    invoke-direct {p2, v0, p0}, Lsc/e;-><init>(FLjava/util/List;)V

    .line 56
    .line 57
    .line 58
    const p0, -0x3350be96    # -9.188437E7f

    .line 59
    .line 60
    .line 61
    const/4 v0, 0x1

    .line 62
    invoke-static {p0, v0, p2, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    const/16 v4, 0xc06

    .line 67
    .line 68
    const/4 v5, 0x6

    .line 69
    const/4 v1, 0x0

    .line 70
    move-object v0, p1

    .line 71
    invoke-static/range {v0 .. v5}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 72
    .line 73
    .line 74
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0
.end method
