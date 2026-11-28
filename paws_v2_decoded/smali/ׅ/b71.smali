.class public final Lׅ/b71;
.super Lׅ/e5;
.source "_"


# instance fields
.field public final synthetic O:Lkotlin/jvm/functions/Function0;

.field public final synthetic P:Lׅ/d71;

.field public final synthetic p:I

.field public final synthetic О:Z

.field public final synthetic р:Landroid/view/View;


# direct methods
.method public constructor <init>(Lׅ/d71;Landroid/view/View;IZLkotlin/jvm/functions/Function0;Landroid/view/animation/DecelerateInterpolator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/b71;->P:Lׅ/d71;

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/b71;->р:Landroid/view/View;

    .line 4
    .line 5
    iput p3, p0, Lׅ/b71;->p:I

    .line 6
    .line 7
    iput-boolean p4, p0, Lׅ/b71;->О:Z

    .line 8
    .line 9
    iput-object p5, p0, Lׅ/b71;->O:Lkotlin/jvm/functions/Function0;

    .line 10
    .line 11
    invoke-direct {p0, p6}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/b71;->P:Lׅ/d71;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/b71;->р:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lׅ/d71;->A(Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1, p1}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    double-to-float p1, p1

    .line 21
    iget p2, v0, Lׅ/d71;->x:I

    .line 22
    .line 23
    iget v0, p0, Lׅ/b71;->p:I

    .line 24
    .line 25
    invoke-static {p2, v0, p1}, Lcom/maxmpz/utils/Utils;->X(IIF)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput p1, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/view/View;->requestLayout()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final А(Z)V
    .locals 4

    .line 1
    iget-object p1, p0, Lׅ/b71;->P:Lׅ/d71;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/b71;->р:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lׅ/d71;->A(Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setHasTransientState(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget v3, p1, Lׅ/d71;->y:I

    .line 17
    .line 18
    iput v3, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 19
    .line 20
    iget-boolean v2, p0, Lׅ/b71;->О:Z

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    iput-boolean v1, p1, Lׅ/d71;->р:Z

    .line 25
    .line 26
    :cond_0
    invoke-static {v0}, Lׅ/d71;->X(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    iput v1, p1, Lׅ/d71;->x:I

    .line 30
    .line 31
    iput v1, p1, Lׅ/d71;->H:I

    .line 32
    .line 33
    iput v1, p1, Lׅ/d71;->y:I

    .line 34
    .line 35
    iget-boolean v0, p1, Lׅ/d71;->P:Z

    .line 36
    .line 37
    if-nez v0, :cond_4

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget-object v0, p1, Lׅ/d71;->B:Lcom/maxmpz/audioplayer/preference/PrefBase;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    const-string v2, "pref"

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    iget-object p1, p1, Lׅ/d71;->B:Lcom/maxmpz/audioplayer/preference/PrefBase;

    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v1

    .line 66
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v1

    .line 70
    :cond_3
    :goto_0
    iget-object p1, p0, Lׅ/b71;->O:Lkotlin/jvm/functions/Function0;

    .line 71
    .line 72
    if-eqz p1, :cond_4

    .line 73
    .line 74
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    :cond_4
    return-void
.end method
