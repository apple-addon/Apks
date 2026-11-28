.class public final Lׅ/u20;
.super Lׅ/d32;
.source "_"


# static fields
.field public static final g:[Ljava/lang/String;


# instance fields
.field public final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "android:visibility:visibility"

    .line 2
    .line 3
    const-string v1, "android:visibility:parent"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lׅ/u20;->g:[Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lׅ/d32;-><init>()V

    const/4 v0, 0x3

    .line 4
    iput v0, p0, Lׅ/u20;->f:I

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lׅ/u20;-><init>()V

    .line 2
    iput p1, p0, Lׅ/u20;->f:I

    return-void
.end method

.method public static i(Lׅ/p32;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/p32;->B:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object p0, p0, Lׅ/p32;->В:Ljava/util/HashMap;

    .line 8
    .line 9
    const-string v2, "android:visibility:visibility"

    .line 10
    .line 11
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    const-string v1, "android:visibility:parent"

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {p0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    new-array v1, v1, [I

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 31
    .line 32
    .line 33
    const-string v0, "android:visibility:screenLocation"

    .line 34
    .line 35
    invoke-virtual {p0, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static k(Lׅ/p32;Lׅ/p32;)Lׅ/t82;
    .locals 8

    .line 1
    new-instance v0, Lׅ/t82;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lׅ/t82;->В:Z

    .line 8
    .line 9
    iput-boolean v1, v0, Lׅ/t82;->B:Z

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, -0x1

    .line 13
    const-string v4, "android:visibility:parent"

    .line 14
    .line 15
    const-string v5, "android:visibility:visibility"

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    iget-object v6, p0, Lׅ/p32;->В:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v7

    .line 25
    if-eqz v7, :cond_0

    .line 26
    .line 27
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    check-cast v7, Ljava/lang/Integer;

    .line 32
    .line 33
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    iput v7, v0, Lׅ/t82;->А:I

    .line 38
    .line 39
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    check-cast v6, Landroid/view/ViewGroup;

    .line 44
    .line 45
    iput-object v6, v0, Lׅ/t82;->х:Landroid/view/ViewGroup;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iput v3, v0, Lׅ/t82;->А:I

    .line 49
    .line 50
    iput-object v2, v0, Lׅ/t82;->х:Landroid/view/ViewGroup;

    .line 51
    .line 52
    :goto_0
    if-eqz p1, :cond_1

    .line 53
    .line 54
    iget-object v6, p1, Lׅ/p32;->В:Ljava/util/HashMap;

    .line 55
    .line 56
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    if-eqz v7, :cond_1

    .line 61
    .line 62
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Ljava/lang/Integer;

    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    iput v2, v0, Lׅ/t82;->A:I

    .line 73
    .line 74
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    check-cast v2, Landroid/view/ViewGroup;

    .line 79
    .line 80
    iput-object v2, v0, Lׅ/t82;->Х:Landroid/view/ViewGroup;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    iput v3, v0, Lׅ/t82;->A:I

    .line 84
    .line 85
    iput-object v2, v0, Lׅ/t82;->Х:Landroid/view/ViewGroup;

    .line 86
    .line 87
    :goto_1
    const/4 v2, 0x1

    .line 88
    if-eqz p0, :cond_6

    .line 89
    .line 90
    if-eqz p1, :cond_6

    .line 91
    .line 92
    iget p0, v0, Lׅ/t82;->А:I

    .line 93
    .line 94
    iget p1, v0, Lׅ/t82;->A:I

    .line 95
    .line 96
    if-ne p0, p1, :cond_2

    .line 97
    .line 98
    iget-object v3, v0, Lׅ/t82;->х:Landroid/view/ViewGroup;

    .line 99
    .line 100
    iget-object v4, v0, Lׅ/t82;->Х:Landroid/view/ViewGroup;

    .line 101
    .line 102
    if-ne v3, v4, :cond_2

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_2
    if-eq p0, p1, :cond_4

    .line 106
    .line 107
    if-nez p0, :cond_3

    .line 108
    .line 109
    iput-boolean v1, v0, Lׅ/t82;->B:Z

    .line 110
    .line 111
    iput-boolean v2, v0, Lׅ/t82;->В:Z

    .line 112
    .line 113
    return-object v0

    .line 114
    :cond_3
    if-nez p1, :cond_8

    .line 115
    .line 116
    iput-boolean v2, v0, Lׅ/t82;->B:Z

    .line 117
    .line 118
    iput-boolean v2, v0, Lׅ/t82;->В:Z

    .line 119
    .line 120
    return-object v0

    .line 121
    :cond_4
    iget-object p0, v0, Lׅ/t82;->Х:Landroid/view/ViewGroup;

    .line 122
    .line 123
    if-nez p0, :cond_5

    .line 124
    .line 125
    iput-boolean v1, v0, Lׅ/t82;->B:Z

    .line 126
    .line 127
    iput-boolean v2, v0, Lׅ/t82;->В:Z

    .line 128
    .line 129
    return-object v0

    .line 130
    :cond_5
    iget-object p0, v0, Lׅ/t82;->х:Landroid/view/ViewGroup;

    .line 131
    .line 132
    if-nez p0, :cond_8

    .line 133
    .line 134
    iput-boolean v2, v0, Lׅ/t82;->B:Z

    .line 135
    .line 136
    iput-boolean v2, v0, Lׅ/t82;->В:Z

    .line 137
    .line 138
    return-object v0

    .line 139
    :cond_6
    if-nez p0, :cond_7

    .line 140
    .line 141
    iget p0, v0, Lׅ/t82;->A:I

    .line 142
    .line 143
    if-nez p0, :cond_7

    .line 144
    .line 145
    iput-boolean v2, v0, Lׅ/t82;->B:Z

    .line 146
    .line 147
    iput-boolean v2, v0, Lׅ/t82;->В:Z

    .line 148
    .line 149
    return-object v0

    .line 150
    :cond_7
    if-nez p1, :cond_8

    .line 151
    .line 152
    iget p0, v0, Lׅ/t82;->А:I

    .line 153
    .line 154
    if-nez p0, :cond_8

    .line 155
    .line 156
    iput-boolean v1, v0, Lׅ/t82;->B:Z

    .line 157
    .line 158
    iput-boolean v2, v0, Lׅ/t82;->В:Z

    .line 159
    .line 160
    :cond_8
    :goto_2
    return-object v0
.end method


# virtual methods
.method public final A(Lׅ/p32;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lׅ/u20;->i(Lׅ/p32;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final P()[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lׅ/u20;->g:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final X(Lׅ/p32;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lׅ/u20;->i(Lׅ/p32;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lׅ/p32;->В:Ljava/util/HashMap;

    .line 5
    .line 6
    iget-object p1, p1, Lׅ/p32;->B:Landroid/view/View;

    .line 7
    .line 8
    sget-object v1, Lׅ/h82;->В:Lׅ/j82;

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Lׅ/j82;->a(Landroid/view/View;)F

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v1, "android:fade:transitionAlpha"

    .line 19
    .line 20
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final j(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;
    .locals 2

    .line 1
    cmpl-float v0, p2, p3

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    sget-object v0, Lׅ/h82;->В:Lׅ/j82;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2}, Lׅ/j82;->b(Landroid/view/View;F)V

    .line 10
    .line 11
    .line 12
    sget-object p2, Lׅ/h82;->B:Lׅ/mk;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    new-array v0, v0, [F

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    aput p3, v0, v1

    .line 19
    .line 20
    invoke-static {p1, p2, v0}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    new-instance p3, Lׅ/t20;

    .line 25
    .line 26
    invoke-direct {p3, p1}, Lׅ/t20;-><init>(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, p3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 30
    .line 31
    .line 32
    new-instance p3, Lׅ/s20;

    .line 33
    .line 34
    invoke-direct {p3, v1, p1}, Lׅ/s20;-><init>(ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p3}, Lׅ/d32;->В(Lׅ/c32;)V

    .line 38
    .line 39
    .line 40
    return-object p2
.end method

.method public final p(Lׅ/p32;Lׅ/p32;)Z
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    if-eqz p2, :cond_1

    .line 9
    .line 10
    iget-object v0, p2, Lׅ/p32;->В:Ljava/util/HashMap;

    .line 11
    .line 12
    const-string v1, "android:visibility:visibility"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v2, p1, Lׅ/p32;->В:Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {p1, p2}, Lׅ/u20;->k(Lׅ/p32;Lׅ/p32;)Lׅ/t82;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-boolean p2, p1, Lׅ/t82;->В:Z

    .line 32
    .line 33
    if-eqz p2, :cond_3

    .line 34
    .line 35
    iget p2, p1, Lׅ/t82;->А:I

    .line 36
    .line 37
    if-eqz p2, :cond_2

    .line 38
    .line 39
    iget p1, p1, Lׅ/t82;->A:I

    .line 40
    .line 41
    if-nez p1, :cond_3

    .line 42
    .line 43
    :cond_2
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 46
    return p1
.end method

.method public final К(Landroid/view/ViewGroup;Lׅ/p32;Lׅ/p32;)Landroid/animation/Animator;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    invoke-static/range {p2 .. p3}, Lׅ/u20;->k(Lׅ/p32;Lׅ/p32;)Lׅ/t82;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    iget-boolean v5, v4, Lׅ/t82;->В:Z

    .line 14
    .line 15
    if-eqz v5, :cond_0

    .line 16
    .line 17
    iget-object v5, v4, Lׅ/t82;->х:Landroid/view/ViewGroup;

    .line 18
    .line 19
    if-nez v5, :cond_1

    .line 20
    .line 21
    iget-object v5, v4, Lׅ/t82;->Х:Landroid/view/ViewGroup;

    .line 22
    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    const/16 v16, 0x0

    .line 27
    .line 28
    goto/16 :goto_d

    .line 29
    .line 30
    :cond_1
    :goto_1
    iget-boolean v5, v4, Lׅ/t82;->B:Z

    .line 31
    .line 32
    iget v7, v0, Lׅ/u20;->f:I

    .line 33
    .line 34
    const/high16 v8, 0x3f800000    # 1.0f

    .line 35
    .line 36
    const-string v9, "android:fade:transitionAlpha"

    .line 37
    .line 38
    const/4 v10, 0x0

    .line 39
    const/4 v11, 0x1

    .line 40
    const/4 v12, 0x0

    .line 41
    if-eqz v5, :cond_6

    .line 42
    .line 43
    and-int/lit8 v1, v7, 0x1

    .line 44
    .line 45
    if-ne v1, v11, :cond_0

    .line 46
    .line 47
    if-nez v3, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    iget-object v1, v3, Lׅ/p32;->B:Landroid/view/View;

    .line 51
    .line 52
    if-nez v2, :cond_3

    .line 53
    .line 54
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Landroid/view/View;

    .line 59
    .line 60
    invoke-virtual {v0, v3, v12}, Lׅ/d32;->H(Landroid/view/View;Z)Lׅ/p32;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v0, v3, v12}, Lׅ/d32;->р(Landroid/view/View;Z)Lׅ/p32;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-static {v4, v3}, Lׅ/u20;->k(Lׅ/p32;Lׅ/p32;)Lׅ/t82;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    iget-boolean v3, v3, Lׅ/t82;->В:Z

    .line 73
    .line 74
    if-eqz v3, :cond_3

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_3
    if-eqz v2, :cond_4

    .line 78
    .line 79
    iget-object v2, v2, Lׅ/p32;->В:Ljava/util/HashMap;

    .line 80
    .line 81
    invoke-virtual {v2, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Ljava/lang/Float;

    .line 86
    .line 87
    if-eqz v2, :cond_4

    .line 88
    .line 89
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    goto :goto_2

    .line 94
    :cond_4
    const/4 v2, 0x0

    .line 95
    :goto_2
    cmpl-float v3, v2, v8

    .line 96
    .line 97
    if-nez v3, :cond_5

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_5
    move v10, v2

    .line 101
    :goto_3
    invoke-virtual {v0, v1, v10, v8}, Lׅ/u20;->j(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    return-object v1

    .line 106
    :cond_6
    iget v4, v4, Lׅ/t82;->A:I

    .line 107
    .line 108
    const/4 v5, 0x2

    .line 109
    and-int/2addr v7, v5

    .line 110
    if-eq v7, v5, :cond_7

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_7
    if-nez v2, :cond_8

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_8
    iget-object v7, v2, Lׅ/p32;->В:Ljava/util/HashMap;

    .line 117
    .line 118
    iget-object v2, v2, Lׅ/p32;->B:Landroid/view/View;

    .line 119
    .line 120
    if-eqz v3, :cond_9

    .line 121
    .line 122
    iget-object v3, v3, Lׅ/p32;->B:Landroid/view/View;

    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_9
    const/4 v3, 0x0

    .line 126
    :goto_4
    const v13, 0x7f0d0673

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2, v13}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v14

    .line 133
    check-cast v14, Landroid/view/View;

    .line 134
    .line 135
    if-eqz v14, :cond_a

    .line 136
    .line 137
    const/4 v3, 0x1

    .line 138
    const/4 v6, 0x0

    .line 139
    const/16 v16, 0x0

    .line 140
    .line 141
    goto/16 :goto_a

    .line 142
    .line 143
    :cond_a
    if-eqz v3, :cond_e

    .line 144
    .line 145
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 146
    .line 147
    .line 148
    move-result-object v14

    .line 149
    if-nez v14, :cond_b

    .line 150
    .line 151
    goto :goto_7

    .line 152
    :cond_b
    const/4 v14, 0x4

    .line 153
    if-ne v4, v14, :cond_c

    .line 154
    .line 155
    goto :goto_5

    .line 156
    :cond_c
    if-ne v2, v3, :cond_d

    .line 157
    .line 158
    :goto_5
    move-object v14, v3

    .line 159
    const/4 v3, 0x0

    .line 160
    :goto_6
    const/4 v15, 0x0

    .line 161
    goto :goto_8

    .line 162
    :cond_d
    const/4 v3, 0x0

    .line 163
    const/4 v14, 0x0

    .line 164
    const/4 v15, 0x1

    .line 165
    goto :goto_8

    .line 166
    :cond_e
    :goto_7
    if-eqz v3, :cond_d

    .line 167
    .line 168
    const/4 v14, 0x0

    .line 169
    goto :goto_6

    .line 170
    :goto_8
    if-eqz v15, :cond_12

    .line 171
    .line 172
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 173
    .line 174
    .line 175
    move-result-object v15

    .line 176
    if-nez v15, :cond_f

    .line 177
    .line 178
    move-object v6, v14

    .line 179
    const/4 v3, 0x0

    .line 180
    const/16 v16, 0x0

    .line 181
    .line 182
    move-object v14, v2

    .line 183
    goto :goto_a

    .line 184
    :cond_f
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 185
    .line 186
    .line 187
    move-result-object v15

    .line 188
    instance-of v15, v15, Landroid/view/View;

    .line 189
    .line 190
    if-eqz v15, :cond_12

    .line 191
    .line 192
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 193
    .line 194
    .line 195
    move-result-object v15

    .line 196
    check-cast v15, Landroid/view/View;

    .line 197
    .line 198
    const/16 v16, 0x0

    .line 199
    .line 200
    invoke-virtual {v0, v15, v11}, Lׅ/d32;->р(Landroid/view/View;Z)Lׅ/p32;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    invoke-virtual {v0, v15, v11}, Lׅ/d32;->H(Landroid/view/View;Z)Lׅ/p32;

    .line 205
    .line 206
    .line 207
    move-result-object v8

    .line 208
    invoke-static {v6, v8}, Lׅ/u20;->k(Lׅ/p32;Lׅ/p32;)Lׅ/t82;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    iget-boolean v6, v6, Lׅ/t82;->В:Z

    .line 213
    .line 214
    if-nez v6, :cond_11

    .line 215
    .line 216
    invoke-static {v1, v2, v15}, Lׅ/o32;->В(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)Landroid/widget/ImageView;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    :cond_10
    :goto_9
    move-object v6, v14

    .line 221
    move-object v14, v3

    .line 222
    const/4 v3, 0x0

    .line 223
    goto :goto_a

    .line 224
    :cond_11
    invoke-virtual {v15}, Landroid/view/View;->getId()I

    .line 225
    .line 226
    .line 227
    move-result v6

    .line 228
    invoke-virtual {v15}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 229
    .line 230
    .line 231
    move-result-object v8

    .line 232
    if-nez v8, :cond_10

    .line 233
    .line 234
    const/4 v8, -0x1

    .line 235
    if-eq v6, v8, :cond_10

    .line 236
    .line 237
    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 238
    .line 239
    .line 240
    goto :goto_9

    .line 241
    :cond_12
    const/16 v16, 0x0

    .line 242
    .line 243
    goto :goto_9

    .line 244
    :goto_a
    if-eqz v14, :cond_17

    .line 245
    .line 246
    if-nez v3, :cond_13

    .line 247
    .line 248
    const-string v4, "android:visibility:screenLocation"

    .line 249
    .line 250
    invoke-virtual {v7, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    check-cast v4, [I

    .line 255
    .line 256
    aget v6, v4, v12

    .line 257
    .line 258
    aget v4, v4, v11

    .line 259
    .line 260
    new-array v5, v5, [I

    .line 261
    .line 262
    invoke-virtual {v1, v5}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 263
    .line 264
    .line 265
    aget v8, v5, v12

    .line 266
    .line 267
    sub-int/2addr v6, v8

    .line 268
    invoke-virtual {v14}, Landroid/view/View;->getLeft()I

    .line 269
    .line 270
    .line 271
    move-result v8

    .line 272
    sub-int/2addr v6, v8

    .line 273
    invoke-virtual {v14, v6}, Landroid/view/View;->offsetLeftAndRight(I)V

    .line 274
    .line 275
    .line 276
    aget v5, v5, v11

    .line 277
    .line 278
    sub-int/2addr v4, v5

    .line 279
    invoke-virtual {v14}, Landroid/view/View;->getTop()I

    .line 280
    .line 281
    .line 282
    move-result v5

    .line 283
    sub-int/2addr v4, v5

    .line 284
    invoke-virtual {v14, v4}, Landroid/view/View;->offsetTopAndBottom(I)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    invoke-virtual {v4, v14}, Landroid/view/ViewGroupOverlay;->add(Landroid/view/View;)V

    .line 292
    .line 293
    .line 294
    :cond_13
    sget-object v4, Lׅ/h82;->В:Lׅ/j82;

    .line 295
    .line 296
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v7, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    check-cast v4, Ljava/lang/Float;

    .line 304
    .line 305
    if-eqz v4, :cond_14

    .line 306
    .line 307
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 308
    .line 309
    .line 310
    move-result v8

    .line 311
    goto :goto_b

    .line 312
    :cond_14
    const/high16 v8, 0x3f800000    # 1.0f

    .line 313
    .line 314
    :goto_b
    invoke-virtual {v0, v14, v8, v10}, Lׅ/u20;->j(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;

    .line 315
    .line 316
    .line 317
    move-result-object v4

    .line 318
    if-nez v3, :cond_16

    .line 319
    .line 320
    if-nez v4, :cond_15

    .line 321
    .line 322
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    invoke-virtual {v1, v14}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    .line 327
    .line 328
    .line 329
    return-object v4

    .line 330
    :cond_15
    invoke-virtual {v2, v13, v14}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    new-instance v3, Lׅ/r82;

    .line 334
    .line 335
    invoke-direct {v3, v0, v1, v14, v2}, Lׅ/r82;-><init>(Lׅ/u20;Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v0, v3}, Lׅ/d32;->В(Lׅ/c32;)V

    .line 339
    .line 340
    .line 341
    :cond_16
    return-object v4

    .line 342
    :cond_17
    if-eqz v6, :cond_1a

    .line 343
    .line 344
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    sget-object v2, Lׅ/h82;->В:Lׅ/j82;

    .line 349
    .line 350
    invoke-virtual {v2, v6, v12}, Lׅ/yy1;->О(Landroid/view/View;I)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 354
    .line 355
    .line 356
    invoke-virtual {v7, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    check-cast v3, Ljava/lang/Float;

    .line 361
    .line 362
    if-eqz v3, :cond_18

    .line 363
    .line 364
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 365
    .line 366
    .line 367
    move-result v8

    .line 368
    goto :goto_c

    .line 369
    :cond_18
    const/high16 v8, 0x3f800000    # 1.0f

    .line 370
    .line 371
    :goto_c
    invoke-virtual {v0, v6, v8, v10}, Lׅ/u20;->j(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    if-eqz v3, :cond_19

    .line 376
    .line 377
    new-instance v1, Lׅ/s82;

    .line 378
    .line 379
    invoke-direct {v1, v6, v4}, Lׅ/s82;-><init>(Landroid/view/View;I)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v3, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v3, v1}, Landroid/animation/Animator;->addPauseListener(Landroid/animation/Animator$AnimatorPauseListener;)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v0, v1}, Lׅ/d32;->В(Lׅ/c32;)V

    .line 389
    .line 390
    .line 391
    return-object v3

    .line 392
    :cond_19
    invoke-virtual {v2, v6, v1}, Lׅ/yy1;->О(Landroid/view/View;I)V

    .line 393
    .line 394
    .line 395
    return-object v3

    .line 396
    :cond_1a
    :goto_d
    return-object v16
.end method
