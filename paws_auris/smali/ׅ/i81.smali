.class public final Lׅ/i81;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/n81;


# instance fields
.field public A:I

.field public B:Lcom/auris/audioplayer/preference/PrefBase;

.field public H:I

.field public K:I

.field public P:Z

.field public X:Lׅ/h5;

.field public x:I

.field public y:I

.field public Р:Ljava/lang/ref/WeakReference;

.field public р:Z


# direct methods
.method public static X(Landroid/view/View;)V
    .locals 3

    .line 1
    const-class v0, Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p0, v0, v1}, Lcom/auris/utils/AUtils;->O(Landroid/view/View;Ljava/lang/Class;Landroid/view/ViewGroup;)Landroid/view/ViewGroup;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, Landroid/widget/ListView;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    new-instance v0, Lׅ/u70;

    .line 13
    .line 14
    const/16 v1, 0x18

    .line 15
    .line 16
    invoke-direct {v0, v1, p0}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    const-wide/16 v1, 0x20

    .line 20
    .line 21
    invoke-virtual {p0, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method


# virtual methods
.method public final A(Landroid/view/View;)Z
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->isShown()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_3

    .line 13
    .line 14
    const v0, 0x7f0d0112

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0, p0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const-class v0, Landroid/widget/ListView;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-static {p1, v0, v2}, Lcom/auris/utils/AUtils;->O(Landroid/view/View;Ljava/lang/Class;Landroid/view/ViewGroup;)Landroid/view/ViewGroup;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroid/widget/ListView;

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/4 v3, 0x0

    .line 45
    :goto_0
    if-ge v3, v2, :cond_3

    .line 46
    .line 47
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    if-ne v4, p1, :cond_2

    .line 52
    .line 53
    const/4 p1, 0x1

    .line 54
    return p1

    .line 55
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    :goto_1
    return v1
.end method

.method public final B(I)J
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/i81;->B:Lcom/auris/audioplayer/preference/PrefBase;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lcom/auris/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    instance-of v2, v0, Lׅ/k81;

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    move-object v0, v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    check-cast v0, Lׅ/k81;

    .line 21
    .line 22
    invoke-interface {v0}, Lׅ/k81;->getPrefHost()Lׅ/l81;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :goto_0
    instance-of v2, v0, Lׅ/bq1;

    .line 27
    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    move-object v1, v0

    .line 31
    check-cast v1, Lׅ/bq1;

    .line 32
    .line 33
    :cond_1
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1, p1}, Lׅ/bq1;->F(I)J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    return-wide v0

    .line 40
    :cond_2
    int-to-long v0, p1

    .line 41
    return-wide v0

    .line 42
    :cond_3
    const-string p1, "pref"

    .line 43
    .line 44
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v1
.end method

.method public final animateAppearanceOnceOnBind()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/i81;->x()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lׅ/i81;->A:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lׅ/i81;->р:Z

    .line 9
    .line 10
    return-void
.end method

.method public final animateRemoval(Lkotlin/jvm/functions/Function0;)Z
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    invoke-virtual {p0, v0, v0, p1}, Lׅ/i81;->В(IZLkotlin/jvm/functions/Function0;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final animateSizeChangeOnBind()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/i81;->x()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/i81;->А()Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    iput v0, p0, Lׅ/i81;->A:I

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iput v1, p0, Lׅ/i81;->A:I

    .line 16
    .line 17
    :goto_0
    iput-boolean v1, p0, Lׅ/i81;->р:Z

    .line 18
    .line 19
    return-void
.end method

.method public final isAimatingRemoval()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/i81;->р:Z

    .line 2
    .line 3
    return v0
.end method

.method public final x()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/i81;->X:Lׅ/h5;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/h5;->A()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_1

    .line 11
    .line 12
    iget v1, p0, Lׅ/i81;->A:I

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/h5;->H()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v0}, Lׅ/h5;->B()Lׅ/h5;

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 24
    iput v0, p0, Lׅ/i81;->A:I

    .line 25
    .line 26
    return-void
.end method

.method public final А()Landroid/view/View;
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/i81;->Р:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/view/View;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lׅ/i81;->A(Landroid/view/View;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    iget-object v0, p0, Lׅ/i81;->B:Lcom/auris/audioplayer/preference/PrefBase;

    .line 24
    .line 25
    const-string v2, "pref"

    .line 26
    .line 27
    if-eqz v0, :cond_8

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, Lcom/auris/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    instance-of v3, v0, Lׅ/k81;

    .line 38
    .line 39
    if-nez v3, :cond_2

    .line 40
    .line 41
    move-object v0, v1

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    check-cast v0, Lׅ/k81;

    .line 44
    .line 45
    invoke-interface {v0}, Lׅ/k81;->getPrefHost()Lׅ/l81;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :goto_1
    instance-of v3, v0, Lׅ/bq1;

    .line 50
    .line 51
    if-eqz v3, :cond_3

    .line 52
    .line 53
    check-cast v0, Lׅ/bq1;

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    move-object v0, v1

    .line 57
    :goto_2
    const-string v3, "null cannot be cast to non-null type com.auris.preference.PrefHost"

    .line 58
    .line 59
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    check-cast v0, Lׅ/l81;

    .line 63
    .line 64
    iget-object v3, p0, Lׅ/i81;->B:Lcom/auris/audioplayer/preference/PrefBase;

    .line 65
    .line 66
    if-eqz v3, :cond_7

    .line 67
    .line 68
    check-cast v0, Lׅ/js1;

    .line 69
    .line 70
    iget-object v2, v0, Lׅ/js1;->K:Lׅ/is1;

    .line 71
    .line 72
    instance-of v4, v2, Landroid/preference/PreferenceFragment;

    .line 73
    .line 74
    if-eqz v4, :cond_5

    .line 75
    .line 76
    check-cast v2, Landroid/preference/PreferenceFragment;

    .line 77
    .line 78
    invoke-virtual {v2}, Landroid/app/Fragment;->getView()Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    if-eqz v2, :cond_5

    .line 83
    .line 84
    const v4, 0x102000a

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    check-cast v2, Landroid/widget/ListView;

    .line 92
    .line 93
    const/4 v4, 0x0

    .line 94
    :goto_3
    iget-object v5, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 95
    .line 96
    invoke-virtual {v5}, Landroid/preference/PreferenceGroup;->getPreferenceCount()I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-ge v4, v5, :cond_5

    .line 101
    .line 102
    iget-object v5, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 103
    .line 104
    invoke-virtual {v5, v4}, Landroid/preference/PreferenceGroup;->getPreference(I)Landroid/preference/Preference;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    if-ne v5, v3, :cond_4

    .line 109
    .line 110
    invoke-virtual {v2}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    sub-int v5, v4, v5

    .line 115
    .line 116
    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    if-eqz v5, :cond_4

    .line 121
    .line 122
    invoke-virtual {v5}, Landroid/view/View;->isShown()Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    if-eqz v6, :cond_4

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_5
    move-object v5, v1

    .line 133
    :goto_4
    if-eqz v5, :cond_6

    .line 134
    .line 135
    invoke-virtual {p0, v5}, Lׅ/i81;->A(Landroid/view/View;)Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_6

    .line 140
    .line 141
    return-object v5

    .line 142
    :cond_6
    return-object v1

    .line 143
    :cond_7
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw v1

    .line 147
    :cond_8
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw v1
.end method

.method public final В(IZLkotlin/jvm/functions/Function0;)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/i81;->B:Lcom/auris/audioplayer/preference/PrefBase;

    .line 2
    .line 3
    if-eqz v0, :cond_10

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/i81;->x()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lׅ/i81;->А()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    const-string v0, "pref"

    .line 13
    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v3, :cond_c

    .line 17
    .line 18
    iget v2, p0, Lׅ/i81;->x:I

    .line 19
    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    iput v2, p0, Lׅ/i81;->x:I

    .line 27
    .line 28
    :cond_0
    iget v2, p0, Lׅ/i81;->y:I

    .line 29
    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget v2, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 37
    .line 38
    iput v2, p0, Lׅ/i81;->y:I

    .line 39
    .line 40
    :cond_1
    iget v2, p0, Lׅ/i81;->x:I

    .line 41
    .line 42
    if-eq p1, v2, :cond_b

    .line 43
    .line 44
    const/4 v9, 0x1

    .line 45
    invoke-virtual {v3, v9}, Landroid/view/View;->setHasTransientState(Z)V

    .line 46
    .line 47
    .line 48
    const-class v2, Landroid/widget/ListView;

    .line 49
    .line 50
    invoke-static {v3, v2, v8}, Lcom/auris/utils/AUtils;->O(Landroid/view/View;Ljava/lang/Class;Landroid/view/ViewGroup;)Landroid/view/ViewGroup;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Landroid/widget/ListView;

    .line 55
    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    invoke-virtual {v2, v1}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 59
    .line 60
    .line 61
    :cond_2
    iput-boolean v1, p0, Lׅ/i81;->P:Z

    .line 62
    .line 63
    if-eqz p2, :cond_3

    .line 64
    .line 65
    iput-boolean v9, p0, Lׅ/i81;->р:Z

    .line 66
    .line 67
    :cond_3
    const v2, 0x1020010

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    instance-of v4, v2, Landroid/widget/TextView;

    .line 75
    .line 76
    if-eqz v4, :cond_4

    .line 77
    .line 78
    check-cast v2, Landroid/widget/TextView;

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_4
    move-object v2, v8

    .line 82
    :goto_0
    if-eqz v2, :cond_6

    .line 83
    .line 84
    invoke-virtual {v2}, Landroid/widget/TextView;->hasSelection()Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-eqz v4, :cond_6

    .line 89
    .line 90
    invoke-virtual {v2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    instance-of v5, v4, Landroid/text/Spannable;

    .line 95
    .line 96
    if-eqz v5, :cond_5

    .line 97
    .line 98
    check-cast v4, Landroid/text/Spannable;

    .line 99
    .line 100
    invoke-static {v4}, Landroid/text/Selection;->removeSelection(Landroid/text/Spannable;)V

    .line 101
    .line 102
    .line 103
    :cond_5
    invoke-virtual {v2, v1}, Landroid/view/View;->setScrollY(I)V

    .line 104
    .line 105
    .line 106
    :cond_6
    new-instance v7, Landroid/view/animation/DecelerateInterpolator;

    .line 107
    .line 108
    invoke-direct {v7}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 109
    .line 110
    .line 111
    new-instance v1, Lׅ/g81;

    .line 112
    .line 113
    move-object v2, p0

    .line 114
    move v4, p1

    .line 115
    move v5, p2

    .line 116
    move-object v6, p3

    .line 117
    invoke-direct/range {v1 .. v7}, Lׅ/g81;-><init>(Lׅ/i81;Landroid/view/View;IZLkotlin/jvm/functions/Function0;Landroid/view/animation/DecelerateInterpolator;)V

    .line 118
    .line 119
    .line 120
    const/16 p1, 0x12c

    .line 121
    .line 122
    int-to-long p1, p1

    .line 123
    invoke-virtual {v1, p1, p2}, Lׅ/h5;->у(J)V

    .line 124
    .line 125
    .line 126
    iput-object v1, v2, Lׅ/i81;->X:Lׅ/h5;

    .line 127
    .line 128
    iget-object p1, v2, Lׅ/i81;->B:Lcom/auris/audioplayer/preference/PrefBase;

    .line 129
    .line 130
    if-eqz p1, :cond_a

    .line 131
    .line 132
    invoke-virtual {p1}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-static {p1}, Lcom/auris/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    instance-of p2, p1, Lׅ/k81;

    .line 141
    .line 142
    if-nez p2, :cond_7

    .line 143
    .line 144
    move-object p1, v8

    .line 145
    goto :goto_1

    .line 146
    :cond_7
    check-cast p1, Lׅ/k81;

    .line 147
    .line 148
    invoke-interface {p1}, Lׅ/k81;->getPrefHost()Lׅ/l81;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    :goto_1
    instance-of p2, p1, Lׅ/bq1;

    .line 153
    .line 154
    if-eqz p2, :cond_8

    .line 155
    .line 156
    move-object v8, p1

    .line 157
    check-cast v8, Lׅ/bq1;

    .line 158
    .line 159
    :cond_8
    if-eqz v8, :cond_9

    .line 160
    .line 161
    invoke-virtual {v8}, Lׅ/bq1;->S()V

    .line 162
    .line 163
    .line 164
    :cond_9
    return v9

    .line 165
    :cond_a
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw v8

    .line 169
    :cond_b
    move-object v2, p0

    .line 170
    goto :goto_3

    .line 171
    :cond_c
    move-object v2, p0

    .line 172
    move v5, p2

    .line 173
    move-object v6, p3

    .line 174
    if-eqz v5, :cond_e

    .line 175
    .line 176
    iget-object p1, v2, Lׅ/i81;->B:Lcom/auris/audioplayer/preference/PrefBase;

    .line 177
    .line 178
    if-eqz p1, :cond_d

    .line 179
    .line 180
    invoke-virtual {p1}, Lcom/auris/audioplayer/preference/PrefBase;->removePreference()V

    .line 181
    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_d
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    throw v8

    .line 188
    :cond_e
    :goto_2
    if-eqz v6, :cond_f

    .line 189
    .line 190
    invoke-interface {v6}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    :cond_f
    :goto_3
    return v1

    .line 194
    :cond_10
    move-object v2, p0

    .line 195
    new-instance p1, Ljava/lang/AssertionError;

    .line 196
    .line 197
    invoke-direct {p1, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    throw p1
.end method

.method public final Х(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/i81;->Р:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/view/View;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    if-eq v0, p1, :cond_1

    .line 15
    .line 16
    goto :goto_3

    .line 17
    :cond_1
    iget-object v0, p0, Lׅ/i81;->X:Lׅ/h5;

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/h5;->A()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x1

    .line 26
    if-ne v2, v3, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, Lׅ/h5;->H()V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_2
    iget v0, p0, Lׅ/i81;->y:I

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget v2, p0, Lׅ/i81;->y:I

    .line 41
    .line 42
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    .line 45
    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-virtual {p1, v0}, Landroid/view/View;->setHasTransientState(Z)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, Lׅ/i81;->X(Landroid/view/View;)V

    .line 52
    .line 53
    .line 54
    iput v0, p0, Lׅ/i81;->x:I

    .line 55
    .line 56
    iput v0, p0, Lׅ/i81;->y:I

    .line 57
    .line 58
    :cond_3
    :goto_1
    iget-object v0, p0, Lׅ/i81;->Р:Ljava/lang/ref/WeakReference;

    .line 59
    .line 60
    if-eqz v0, :cond_4

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Landroid/view/View;

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_4
    move-object v0, v1

    .line 70
    :goto_2
    if-ne v0, p1, :cond_5

    .line 71
    .line 72
    iput-object v1, p0, Lׅ/i81;->Р:Ljava/lang/ref/WeakReference;

    .line 73
    .line 74
    :cond_5
    :goto_3
    return-void
.end method

.method public final х(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/i81;->B:Lcom/auris/audioplayer/preference/PrefBase;

    .line 2
    .line 3
    if-eqz v0, :cond_a

    .line 4
    .line 5
    const v0, 0x7f0d0112

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    instance-of v2, v1, Lׅ/i81;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    check-cast v1, Lׅ/i81;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v1, v3

    .line 21
    :goto_0
    if-eq v1, p0, :cond_1

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Lׅ/i81;->Х(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-object v1, p0, Lׅ/i81;->Р:Ljava/lang/ref/WeakReference;

    .line 29
    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Landroid/view/View;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object v1, v3

    .line 40
    :goto_1
    if-eqz v1, :cond_3

    .line 41
    .line 42
    if-eq v1, p1, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lׅ/i81;->Х(Landroid/view/View;)V

    .line 45
    .line 46
    .line 47
    :cond_3
    iget-object v1, p0, Lׅ/i81;->Р:Ljava/lang/ref/WeakReference;

    .line 48
    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    move-object v3, v1

    .line 56
    check-cast v3, Landroid/view/View;

    .line 57
    .line 58
    :cond_4
    if-eq v3, p1, :cond_5

    .line 59
    .line 60
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 61
    .line 62
    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iput-object v1, p0, Lׅ/i81;->Р:Ljava/lang/ref/WeakReference;

    .line 66
    .line 67
    :cond_5
    invoke-virtual {p1, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    iget v1, p0, Lׅ/i81;->H:I

    .line 75
    .line 76
    if-nez v1, :cond_6

    .line 77
    .line 78
    iput v0, p0, Lׅ/i81;->H:I

    .line 79
    .line 80
    :cond_6
    iget v1, p0, Lׅ/i81;->A:I

    .line 81
    .line 82
    if-eqz v1, :cond_9

    .line 83
    .line 84
    const/4 v2, 0x2

    .line 85
    if-ne v1, v2, :cond_7

    .line 86
    .line 87
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-nez v3, :cond_7

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_7
    const/4 v3, 0x0

    .line 95
    iput v3, p0, Lׅ/i81;->A:I

    .line 96
    .line 97
    if-ne v1, v2, :cond_8

    .line 98
    .line 99
    iput v0, p0, Lׅ/i81;->K:I

    .line 100
    .line 101
    if-nez v0, :cond_8

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_8
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    new-instance v2, Lׅ/h81;

    .line 109
    .line 110
    invoke-direct {v2, p1, p0, v1}, Lׅ/h81;-><init>(Landroid/view/View;Lׅ/i81;I)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v2}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 114
    .line 115
    .line 116
    :cond_9
    :goto_2
    return-void

    .line 117
    :cond_a
    new-instance p1, Ljava/lang/AssertionError;

    .line 118
    .line 119
    invoke-direct {p1, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    throw p1
.end method
