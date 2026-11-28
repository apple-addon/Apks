.class public final Lxh/z;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lm1/y0$a;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:I

.field public final synthetic c:Lm1/y0;

.field public final synthetic d:Lm1/y0;

.field public final synthetic e:I

.field public final synthetic f:Lm1/y0;

.field public final synthetic g:Lm1/y0;


# direct methods
.method public constructor <init>(Loi/a;ILm1/y0;Lm1/y0;ILm1/y0;Lm1/y0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;I",
            "Lm1/y0;",
            "Lm1/y0;",
            "I",
            "Lm1/y0;",
            "Lm1/y0;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lxh/z;->a:Loi/a;

    .line 2
    .line 3
    iput p2, p0, Lxh/z;->b:I

    .line 4
    .line 5
    iput-object p3, p0, Lxh/z;->c:Lm1/y0;

    .line 6
    .line 7
    iput-object p4, p0, Lxh/z;->d:Lm1/y0;

    .line 8
    .line 9
    iput p5, p0, Lxh/z;->e:I

    .line 10
    .line 11
    iput-object p6, p0, Lxh/z;->f:Lm1/y0;

    .line 12
    .line 13
    iput-object p7, p0, Lxh/z;->g:Lm1/y0;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    const-string v0, "$this$layout"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lxh/z;->a:Loi/a;

    .line 9
    .line 10
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-object v1, p0, Lxh/z;->c:Lm1/y0;

    .line 25
    .line 26
    iget v2, v1, Lm1/y0;->a:I

    .line 27
    .line 28
    iget v3, p0, Lxh/z;->b:I

    .line 29
    .line 30
    sub-int v2, v3, v2

    .line 31
    .line 32
    div-int/lit8 v2, v2, 0x2

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-static {v4, v2}, Ljava/lang/Integer;->max(II)I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    iget-object v5, p0, Lxh/z;->d:Lm1/y0;

    .line 40
    .line 41
    iget v6, v5, Lm1/y0;->a:I

    .line 42
    .line 43
    sub-int/2addr v3, v6

    .line 44
    div-int/lit8 v3, v3, 0x2

    .line 45
    .line 46
    iget v6, v5, Lm1/y0;->b:I

    .line 47
    .line 48
    int-to-float v6, v6

    .line 49
    const/high16 v7, 0x40000000    # 2.0f

    .line 50
    .line 51
    mul-float/2addr v6, v7

    .line 52
    iget v7, p0, Lxh/z;->e:I

    .line 53
    .line 54
    int-to-float v8, v7

    .line 55
    const v9, 0x3e99999a    # 0.3f

    .line 56
    .line 57
    .line 58
    mul-float/2addr v8, v9

    .line 59
    invoke-static {v6, v8}, Ljava/lang/Math;->min(FF)F

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    sub-int v8, v7, v0

    .line 64
    .line 65
    int-to-float v8, v8

    .line 66
    cmpg-float v6, v8, v6

    .line 67
    .line 68
    if-gez v6, :cond_0

    .line 69
    .line 70
    iget v6, v5, Lm1/y0;->b:I

    .line 71
    .line 72
    sub-int v6, v0, v6

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    iget v6, v5, Lm1/y0;->b:I

    .line 76
    .line 77
    sub-int v6, v7, v6

    .line 78
    .line 79
    :goto_0
    iget-object v7, p0, Lxh/z;->f:Lm1/y0;

    .line 80
    .line 81
    invoke-static {p1, v7, v4, v4}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 82
    .line 83
    .line 84
    iget-object p0, p0, Lxh/z;->g:Lm1/y0;

    .line 85
    .line 86
    if-eqz p0, :cond_1

    .line 87
    .line 88
    invoke-static {p1, p0, v4, v4}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 89
    .line 90
    .line 91
    :cond_1
    invoke-static {p1, v1, v2, v0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 92
    .line 93
    .line 94
    invoke-static {p1, v5, v3, v6}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 95
    .line 96
    .line 97
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0
.end method
