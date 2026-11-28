.class public final Luc/C;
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
.field public final synthetic a:Landroid/graphics/Bitmap;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Z

.field public final synthetic g:LY2/e;


# direct methods
.method public constructor <init>(Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLY2/e;)V
    .locals 1

    .line 1
    sget v0, Loc/b;->a:F

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Luc/C;->a:Landroid/graphics/Bitmap;

    .line 7
    .line 8
    iput p2, p0, Luc/C;->b:I

    .line 9
    .line 10
    iput-object p3, p0, Luc/C;->c:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p4, p0, Luc/C;->d:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p5, p0, Luc/C;->e:Ljava/lang/String;

    .line 15
    .line 16
    iput-boolean p6, p0, Luc/C;->f:Z

    .line 17
    .line 18
    iput-object p7, p0, Luc/C;->g:LY2/e;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lg3/k;

    .line 2
    .line 3
    move-object v3, p2

    .line 4
    check-cast v3, Lz0/n;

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
    new-instance p1, Luc/A;

    .line 17
    .line 18
    sget p2, Loc/b;->a:F

    .line 19
    .line 20
    iget-object p2, p0, Luc/C;->c:Ljava/lang/String;

    .line 21
    .line 22
    iget-object p3, p0, Luc/C;->a:Landroid/graphics/Bitmap;

    .line 23
    .line 24
    iget v0, p0, Luc/C;->b:I

    .line 25
    .line 26
    invoke-direct {p1, p3, v0, p2}, Luc/A;-><init>(Landroid/graphics/Bitmap;ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const p2, 0x4a309fb2    # 2893804.5f

    .line 30
    .line 31
    .line 32
    const/4 p3, 0x1

    .line 33
    invoke-static {p2, p3, p1, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const/16 v4, 0x180

    .line 38
    .line 39
    const/4 v5, 0x3

    .line 40
    const/4 v0, 0x0

    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-static/range {v0 .. v5}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 43
    .line 44
    .line 45
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 46
    .line 47
    const/4 p2, 0x4

    .line 48
    int-to-float p2, p2

    .line 49
    invoke-static {p1, p2}, Lg3/B;->d(LX2/s;F)LX2/s;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    const/4 v0, 0x0

    .line 54
    invoke-static {p2, v3, v0}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance p1, Luc/B;

    .line 62
    .line 63
    iget-object p2, p0, Luc/C;->g:LY2/e;

    .line 64
    .line 65
    iget-object v1, p0, Luc/C;->d:Ljava/lang/String;

    .line 66
    .line 67
    iget-object v2, p0, Luc/C;->e:Ljava/lang/String;

    .line 68
    .line 69
    iget-boolean p0, p0, Luc/C;->f:Z

    .line 70
    .line 71
    invoke-direct {p1, v1, v2, p0, p2}, Luc/B;-><init>(Ljava/lang/String;Ljava/lang/String;ZLY2/e;)V

    .line 72
    .line 73
    .line 74
    const p0, -0x5b8ab566

    .line 75
    .line 76
    .line 77
    invoke-static {p0, p3, p1, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    const/16 v5, 0xc00

    .line 82
    .line 83
    const/4 v6, 0x4

    .line 84
    const/4 v1, 0x2

    .line 85
    const/4 v2, 0x0

    .line 86
    move-object v4, v3

    .line 87
    move-object v3, p0

    .line 88
    invoke-static/range {v0 .. v6}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 89
    .line 90
    .line 91
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0
.end method
