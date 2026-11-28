.class public final Lׅ/av1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/bv1;


# instance fields
.field public A:Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

.field public final B:Landroid/preference/Preference;

.field public H:Lׅ/c20;

.field public K:Z

.field public X:I

.field public x:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

.field public y:Z

.field public Р:I


# direct methods
.method public constructor <init>(Landroid/preference/Preference;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/av1;->B:Landroid/preference/Preference;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final A(Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/av1;->B:Landroid/preference/Preference;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x10103bd

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->z(Landroid/content/Context;I)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const v2, 0x10103be

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v2}, Lcom/maxmpz/utils/AUtils;->z(Landroid/content/Context;I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    iget-boolean v3, p0, Lׅ/av1;->y:Z

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    const v3, 0x7f010c23

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v3}, Lcom/maxmpz/utils/AUtils;->z(Landroid/content/Context;I)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    sub-int/2addr v0, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    invoke-virtual {p1, v0, v3, v5, v6}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 49
    .line 50
    .line 51
    instance-of v0, p1, Lcom/maxmpz/widget/base/FastLayout;

    .line 52
    .line 53
    if-eqz v0, :cond_5

    .line 54
    .line 55
    move-object v0, p1

    .line 56
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 57
    .line 58
    const v3, 0x7f0d0020

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v3}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    check-cast v5, Lׅ/f30;

    .line 70
    .line 71
    iget-boolean v6, p0, Lׅ/av1;->y:Z

    .line 72
    .line 73
    if-eqz v6, :cond_1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    const/4 v1, 0x0

    .line 77
    :goto_1
    invoke-virtual {v5, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 78
    .line 79
    .line 80
    iget-boolean v1, p0, Lׅ/av1;->y:Z

    .line 81
    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    const/4 v2, 0x0

    .line 86
    :goto_2
    invoke-virtual {v5, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 87
    .line 88
    .line 89
    iget-boolean v1, p0, Lׅ/av1;->K:Z

    .line 90
    .line 91
    if-eqz v1, :cond_3

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_3
    const/16 v4, 0x8

    .line 95
    .line 96
    :goto_3
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    add-int/lit8 v1, v1, -0x1

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    if-eqz v0, :cond_5

    .line 110
    .line 111
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    instance-of v1, v0, Lׅ/f30;

    .line 116
    .line 117
    if-eqz v1, :cond_5

    .line 118
    .line 119
    iget-object v1, p0, Lׅ/av1;->A:Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 120
    .line 121
    iget-boolean v1, v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->x:Z

    .line 122
    .line 123
    if-eqz v1, :cond_4

    .line 124
    .line 125
    check-cast v0, Lׅ/f30;

    .line 126
    .line 127
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 136
    .line 137
    const/high16 v1, 0x40800000    # 4.0f

    .line 138
    .line 139
    mul-float p1, p1, v1

    .line 140
    .line 141
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 146
    .line 147
    return-void

    .line 148
    :cond_4
    check-cast v0, Lׅ/f30;

    .line 149
    .line 150
    iget p1, p0, Lׅ/av1;->Р:I

    .line 151
    .line 152
    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 153
    .line 154
    :cond_5
    return-void
.end method

.method public final B(I)I
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/av1;->A:Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_3

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 23
    .line 24
    iget v4, p0, Lׅ/av1;->X:I

    .line 25
    .line 26
    invoke-virtual {v3, v4}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A(I)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_2

    .line 31
    .line 32
    return v2

    .line 33
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    :goto_1
    return p1
.end method

.method public final setIndent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lׅ/av1;->y:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setShowOwnDivider(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lׅ/av1;->K:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setSkinOptions(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;I)V
    .locals 0

    .line 1
    iput-object p2, p0, Lׅ/av1;->x:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 2
    .line 3
    iput-object p3, p0, Lׅ/av1;->A:Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 4
    .line 5
    iput p4, p0, Lׅ/av1;->X:I

    .line 6
    .line 7
    iput-object p1, p0, Lׅ/av1;->H:Lׅ/c20;

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/av1;->B:Landroid/preference/Preference;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p3, p2}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p1, p2}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    iget-object p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/preference/Preference;->setKey(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-virtual {p1, p2}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final А()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/av1;->A:Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/av1;->x:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, Lׅ/av1;->B:Landroid/preference/Preference;

    .line 18
    .line 19
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setDependency(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final В(Lcom/maxmpz/audioplayer/plugin/SkinOption;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/av1;->H:Lׅ/c20;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_3

    .line 6
    :cond_0
    iget-boolean v1, v0, Lׅ/l20;->А:Z

    .line 7
    .line 8
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 9
    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    new-instance v2, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v2, 0x0

    .line 20
    :goto_0
    iget v3, p1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->Х:I

    .line 21
    .line 22
    if-eqz v3, :cond_2

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_2
    iget v3, p1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->х:I

    .line 26
    .line 27
    :goto_1
    iget-object p1, p1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 28
    .line 29
    if-nez p1, :cond_3

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_3
    invoke-virtual {v0, v3, p1}, Lׅ/l20;->Х(ILjava/lang/String;)Lׅ/g20;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    if-eqz v1, :cond_4

    .line 37
    .line 38
    if-eqz v4, :cond_4

    .line 39
    .line 40
    if-eqz v2, :cond_4

    .line 41
    .line 42
    invoke-interface {v2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    :cond_4
    :goto_2
    invoke-virtual {v0}, Lׅ/c20;->Н()V

    .line 46
    .line 47
    .line 48
    iput v3, p0, Lׅ/av1;->X:I

    .line 49
    .line 50
    sget-object p1, Lׅ/q20;->H:Lׅ/fi0;

    .line 51
    .line 52
    iget-object p1, p1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v0, p0, Lׅ/av1;->x:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 55
    .line 56
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {p1, v0}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_5

    .line 63
    .line 64
    sget-object p1, Lׅ/q20;->Р:Lׅ/ci0;

    .line 65
    .line 66
    iget p1, p1, Lׅ/zf0;->А:I

    .line 67
    .line 68
    iget-object v0, p0, Lׅ/av1;->x:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 69
    .line 70
    iget v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 71
    .line 72
    if-ne p1, v0, :cond_5

    .line 73
    .line 74
    iget-object p1, p0, Lׅ/av1;->B:Landroid/preference/Preference;

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    const-string v0, "__ThemeManager"

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Lׅ/sv1;

    .line 91
    .line 92
    iget-object v0, p0, Lׅ/av1;->x:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 93
    .line 94
    iget-object v1, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 95
    .line 96
    iget v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 97
    .line 98
    invoke-virtual {p1, v0, v1}, Lׅ/sv1;->C(ILjava/lang/String;)V

    .line 99
    .line 100
    .line 101
    :cond_5
    :goto_3
    return-void
.end method
