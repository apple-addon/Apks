.class public final Luc/o;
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

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Z

.field public final synthetic h:LY2/e;


# direct methods
.method public constructor <init>(Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLY2/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luc/o;->a:Landroid/graphics/Bitmap;

    .line 5
    .line 6
    iput p2, p0, Luc/o;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Luc/o;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Luc/o;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Luc/o;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Luc/o;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-boolean p7, p0, Luc/o;->g:Z

    .line 17
    .line 18
    iput-object p8, p0, Luc/o;->h:LY2/e;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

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
    iget-object p2, p0, Luc/o;->a:Landroid/graphics/Bitmap;

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    new-instance p3, LX2/e;

    .line 21
    .line 22
    invoke-direct {p3, p2}, LX2/e;-><init>(Landroid/graphics/Bitmap;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    move-object v0, p3

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    new-instance p3, LX2/a;

    .line 28
    .line 29
    iget p2, p0, Luc/o;->b:I

    .line 30
    .line 31
    invoke-direct {p3, p2}, LX2/a;-><init>(I)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    sget-object p2, LX2/s$a;->a:LX2/s$a;

    .line 36
    .line 37
    invoke-static {p2}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    invoke-interface {p1, p3}, Lg3/k;->a(LX2/s;)LX2/s;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iget-object v1, p0, Luc/o;->c:Ljava/lang/String;

    .line 46
    .line 47
    const/4 v6, 0x0

    .line 48
    const/16 v7, 0x10

    .line 49
    .line 50
    const/4 v3, 0x1

    .line 51
    move-object v5, v4

    .line 52
    const/4 v4, 0x0

    .line 53
    invoke-static/range {v0 .. v7}, LX2/D;->a(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;Lz0/n;II)V

    .line 54
    .line 55
    .line 56
    sget p1, Loc/b;->X:F

    .line 57
    .line 58
    invoke-static {p2, p1}, Lg3/B;->d(LX2/s;F)LX2/s;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const/4 p3, 0x0

    .line 63
    invoke-static {p1, v5, p3}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 64
    .line 65
    .line 66
    invoke-static {p2}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    new-instance v6, Luc/n;

    .line 71
    .line 72
    iget-object v11, p0, Luc/o;->h:LY2/e;

    .line 73
    .line 74
    iget-object v7, p0, Luc/o;->d:Ljava/lang/String;

    .line 75
    .line 76
    iget-object v8, p0, Luc/o;->e:Ljava/lang/String;

    .line 77
    .line 78
    iget-object v9, p0, Luc/o;->f:Ljava/lang/String;

    .line 79
    .line 80
    iget-boolean v10, p0, Luc/o;->g:Z

    .line 81
    .line 82
    invoke-direct/range {v6 .. v11}, Luc/n;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLY2/e;)V

    .line 83
    .line 84
    .line 85
    const p0, 0x690ff5ca

    .line 86
    .line 87
    .line 88
    const/4 p1, 0x1

    .line 89
    invoke-static {p0, p1, v6, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    move-object v4, v5

    .line 94
    const/16 v5, 0xc00

    .line 95
    .line 96
    const/4 v6, 0x2

    .line 97
    const/4 v1, 0x0

    .line 98
    const/4 v2, 0x1

    .line 99
    invoke-static/range {v0 .. v6}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 100
    .line 101
    .line 102
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p0
.end method
