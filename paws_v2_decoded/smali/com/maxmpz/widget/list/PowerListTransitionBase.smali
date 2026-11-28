.class public abstract Lcom/maxmpz/widget/list/PowerListTransitionBase;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/x22;
.implements Lׅ/f32;


# instance fields
.field public B:Lׅ/f32;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A(Lcom/maxmpz/widget/list/PowerList;FF)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    div-float/2addr p2, v0

    .line 12
    iget-object v0, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 13
    .line 14
    iget v1, v0, Lׅ/ej0;->х:F

    .line 15
    .line 16
    iget-boolean v0, v0, Lׅ/ej0;->y:Z

    .line 17
    .line 18
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x1

    .line 24
    const/high16 v5, 0x43fa0000    # 500.0f

    .line 25
    .line 26
    cmpl-float v2, v2, v5

    .line 27
    .line 28
    if-ltz v2, :cond_2

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    cmpl-float p2, p2, v5

    .line 33
    .line 34
    if-ltz p2, :cond_1

    .line 35
    .line 36
    :goto_0
    const/4 v3, 0x1

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    const/high16 v2, -0x3c060000    # -500.0f

    .line 39
    .line 40
    cmpg-float p2, p2, v2

    .line 41
    .line 42
    if-gtz p2, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    :goto_1
    if-nez v0, :cond_3

    .line 46
    .line 47
    neg-float p3, p3

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const p2, 0x3e99999a    # 0.3f

    .line 50
    .line 51
    .line 52
    cmpl-float p2, v1, p2

    .line 53
    .line 54
    if-lez p2, :cond_3

    .line 55
    .line 56
    const/4 v3, 0x1

    .line 57
    :cond_3
    :goto_2
    const/4 p2, 0x0

    .line 58
    if-eqz v3, :cond_4

    .line 59
    .line 60
    const v0, 0x3f4ccccd    # 0.8f

    .line 61
    .line 62
    .line 63
    cmpl-float v0, v1, v0

    .line 64
    .line 65
    if-lez v0, :cond_5

    .line 66
    .line 67
    :goto_3
    const/4 v8, 0x0

    .line 68
    goto :goto_4

    .line 69
    :cond_4
    const v0, 0x3e4ccccd    # 0.2f

    .line 70
    .line 71
    .line 72
    cmpg-float v0, v1, v0

    .line 73
    .line 74
    if-gez v0, :cond_5

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_5
    move v8, p3

    .line 78
    :goto_4
    iget-object v2, p1, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 79
    .line 80
    if-eqz v3, :cond_6

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/maxmpz/widget/list/PowerList;->a()F

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    :goto_5
    move v7, p1

    .line 87
    goto :goto_6

    .line 88
    :cond_6
    invoke-virtual {p1}, Lcom/maxmpz/widget/list/PowerList;->с()F

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    goto :goto_5

    .line 93
    :goto_6
    const/4 v4, 0x1

    .line 94
    const/4 v5, 0x0

    .line 95
    const/4 v6, 0x1

    .line 96
    invoke-virtual/range {v2 .. v8}, Lׅ/l32;->х(ZZZZFF)V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public P(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lׅ/f32;->P(Lcom/maxmpz/widget/list/PowerList;Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public g0(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lׅ/f32;->g0(Lcom/maxmpz/widget/list/PowerList;Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 10
    .line 11
    return-void
.end method

.method public final x(Lcom/maxmpz/widget/list/PowerList;Lׅ/aj0;Lׅ/aj0;ZZ)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerListTransitionBase;->B:Lׅ/f32;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    move v4, p4

    .line 9
    move v5, p5

    .line 10
    invoke-interface/range {v0 .. v5}, Lׅ/f32;->x(Lcom/maxmpz/widget/list/PowerList;Lׅ/aj0;Lׅ/aj0;ZZ)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final х(Lcom/maxmpz/widget/list/PowerList;)V
    .locals 7

    .line 1
    iget-object v0, p1, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v6, 0x0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    invoke-virtual/range {v0 .. v6}, Lׅ/l32;->х(ZZZZFF)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
