.class public final Lpc/f;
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
.field public final synthetic a:F

.field public final synthetic b:Landroid/content/Intent;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(FLandroid/content/Intent;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lpc/f;->a:F

    .line 5
    .line 6
    iput-object p2, p0, Lpc/f;->b:Landroid/content/Intent;

    .line 7
    .line 8
    iput-object p3, p0, Lpc/f;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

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
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 27
    .line 28
    iget v0, p0, Lpc/f;->a:F

    .line 29
    .line 30
    invoke-static {p1, v0}, Lg3/B;->e(LX2/s;F)LX2/s;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    int-to-float p2, p2

    .line 35
    div-float p2, v0, p2

    .line 36
    .line 37
    invoke-static {p1, p2}, LZ2/H;->a(LX2/s;F)LX2/s;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object p2, p0, Lpc/f;->b:Landroid/content/Intent;

    .line 42
    .line 43
    invoke-static {p2}, La3/n;->a(Landroid/content/Intent;)La3/m;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-static {p1, p2}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    sget-object v1, Lg3/a;->f:Lg3/a;

    .line 52
    .line 53
    new-instance p2, Lpc/e;

    .line 54
    .line 55
    iget-object p0, p0, Lpc/f;->c:Ljava/lang/String;

    .line 56
    .line 57
    invoke-direct {p2, p0, v0}, Lpc/e;-><init>(Ljava/lang/String;F)V

    .line 58
    .line 59
    .line 60
    const p0, 0x410e8ed4

    .line 61
    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    invoke-static {p0, v0, p2, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const/16 v4, 0x180

    .line 69
    .line 70
    const/4 v5, 0x0

    .line 71
    move-object v0, p1

    .line 72
    invoke-static/range {v0 .. v5}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 73
    .line 74
    .line 75
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0
.end method
