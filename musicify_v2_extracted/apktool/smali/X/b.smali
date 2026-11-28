.class public final synthetic LX/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LX/b;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, LX/b;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LL0/w;

    .line 7
    .line 8
    check-cast p2, LK1/f$a;

    .line 9
    .line 10
    iget p0, p2, LK1/f$a;->a:F

    .line 11
    .line 12
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 18
    .line 19
    check-cast p2, Ljava/lang/Integer;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    const-string p2, "wordViewsContainer"

    .line 26
    .line 27
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->A(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;)Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    sget-object p2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 44
    .line 45
    const-string v0, "position"

    .line 46
    .line 47
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const/4 p2, 0x1

    .line 51
    if-eqz p0, :cond_1

    .line 52
    .line 53
    iget-object p1, p1, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 54
    .line 55
    iget p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->c:I

    .line 56
    .line 57
    invoke-virtual {p1, p0}, Landroid/util/SparseArray;->remove(I)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const/4 p2, 0x0

    .line 62
    :cond_1
    :goto_0
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :pswitch_1
    check-cast p1, LL0/w;

    .line 68
    .line 69
    check-cast p2, LX/d;

    .line 70
    .line 71
    invoke-virtual {p2}, LX/U;->l()I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p2}, LX/U;->m()F

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    const/high16 v0, -0x41000000    # -0.5f

    .line 84
    .line 85
    const/high16 v1, 0x3f000000    # 0.5f

    .line 86
    .line 87
    invoke-static {p1, v0, v1}, Lui/j;->g(FFF)F

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p2}, LX/d;->o()I

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    filled-new-array {p0, p1, p2}, [Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    return-object p0

    .line 112
    nop

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
