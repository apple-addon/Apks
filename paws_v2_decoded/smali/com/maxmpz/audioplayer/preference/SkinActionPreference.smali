.class public Lcom/maxmpz/audioplayer/preference/SkinActionPreference;
.super Landroid/preference/Preference;
.source "_"


# instance fields
.field public A:Z

.field public B:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

.field public X:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Landroid/preference/Preference;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v0, 0x1a

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/preference/Preference;->setSingleLineTitle(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0, v1}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final getSkinInfo()Lcom/maxmpz/audioplayer/plugin/SkinInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->B:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public final onBindView(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onBindView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->A:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const v1, 0x7f01062f

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->z(Landroid/content/Context;I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const v0, 0x7f0d03c1

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "null cannot be cast to non-null type kotlin.Int"

    .line 28
    .line 29
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast v0, Ljava/lang/Integer;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 51
    .line 52
    .line 53
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->X:Z

    .line 54
    .line 55
    invoke-static {p1, v0}, Lׅ/ls0;->W(Landroid/view/View;Z)V

    .line 56
    .line 57
    .line 58
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 59
    .line 60
    const/16 v1, 0x18

    .line 61
    .line 62
    if-lt v0, v1, :cond_1

    .line 63
    .line 64
    const v0, 0x102003e

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/widget/LinearLayout;

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    const/4 v0, 0x0

    .line 75
    :goto_1
    if-eqz v0, :cond_2

    .line 76
    .line 77
    move-object p1, v0

    .line 78
    :cond_2
    const v1, 0x1020006

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Landroid/widget/ImageView;

    .line 86
    .line 87
    if-nez v0, :cond_3

    .line 88
    .line 89
    if-eqz p1, :cond_3

    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    instance-of v1, p1, Landroid/widget/LinearLayout;

    .line 96
    .line 97
    if-eqz v1, :cond_3

    .line 98
    .line 99
    check-cast p1, Landroid/widget/LinearLayout;

    .line 100
    .line 101
    const v1, 0x1020016

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    if-nez v1, :cond_3

    .line 109
    .line 110
    move-object v0, p1

    .line 111
    :cond_3
    if-eqz v0, :cond_4

    .line 112
    .line 113
    const/16 p1, 0x11

    .line 114
    .line 115
    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 116
    .line 117
    .line 118
    :cond_4
    return-void
.end method

.method public final onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lׅ/ls0;->b0(Landroid/view/View;Landroid/view/ViewGroup;)Lcom/maxmpz/widget/base/FastLayout;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const v1, 0x7f0d03c1

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-object p1
.end method

.method public final setIndent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->A:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setShowOwnDivider(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->X:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setSkinInfo(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->B:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 2
    .line 3
    return-void
.end method
