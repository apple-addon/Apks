.class public final Ldf/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lrf/A$b;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldf/c;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 5
    .line 6
    iput-boolean p2, p0, Ldf/c;->a:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(Landroid/view/View;Lx2/V;Lrf/A$c;)Lx2/V;
    .locals 11

    .line 1
    iget-object v0, p2, Lx2/V;->a:Lx2/V$k;

    .line 2
    .line 3
    const/16 v1, 0x207

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lx2/V$k;->g(I)Ln2/b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/16 v2, 0x20

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Lx2/V$k;->g(I)Ln2/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget v2, v1, Ln2/b;->b:I

    .line 16
    .line 17
    iget-object v3, p0, Ldf/c;->b:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 18
    .line 19
    iput v2, v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Y:I

    .line 20
    .line 21
    invoke-static {p1}, Lrf/A;->d(Landroid/view/View;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    iget-boolean v7, v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->L:Z

    .line 38
    .line 39
    if-eqz v7, :cond_0

    .line 40
    .line 41
    invoke-virtual {p2}, Lx2/V;->a()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    iput v4, v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->X:I

    .line 46
    .line 47
    iget v7, p3, Lrf/A$c;->d:I

    .line 48
    .line 49
    add-int/2addr v4, v7

    .line 50
    :cond_0
    iget-boolean v7, v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M:Z

    .line 51
    .line 52
    iget v8, v1, Ln2/b;->a:I

    .line 53
    .line 54
    if-eqz v7, :cond_2

    .line 55
    .line 56
    if-eqz v2, :cond_1

    .line 57
    .line 58
    iget v5, p3, Lrf/A$c;->c:I

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iget v5, p3, Lrf/A$c;->a:I

    .line 62
    .line 63
    :goto_0
    add-int/2addr v5, v8

    .line 64
    :cond_2
    iget-boolean v7, v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Q:Z

    .line 65
    .line 66
    iget v9, v1, Ln2/b;->c:I

    .line 67
    .line 68
    if-eqz v7, :cond_4

    .line 69
    .line 70
    if-eqz v2, :cond_3

    .line 71
    .line 72
    iget p3, p3, Lrf/A$c;->a:I

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    iget p3, p3, Lrf/A$c;->c:I

    .line 76
    .line 77
    :goto_1
    add-int v6, p3, v9

    .line 78
    .line 79
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    check-cast p3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 84
    .line 85
    iget-boolean v2, v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->U:Z

    .line 86
    .line 87
    const/4 v7, 0x0

    .line 88
    const/4 v10, 0x1

    .line 89
    if-eqz v2, :cond_5

    .line 90
    .line 91
    iget v2, p3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 92
    .line 93
    if-eq v2, v8, :cond_5

    .line 94
    .line 95
    iput v8, p3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 96
    .line 97
    move v2, v10

    .line 98
    goto :goto_2

    .line 99
    :cond_5
    move v2, v7

    .line 100
    :goto_2
    iget-boolean v8, v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->V:Z

    .line 101
    .line 102
    if-eqz v8, :cond_6

    .line 103
    .line 104
    iget v8, p3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 105
    .line 106
    if-eq v8, v9, :cond_6

    .line 107
    .line 108
    iput v9, p3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 109
    .line 110
    move v2, v10

    .line 111
    :cond_6
    iget-boolean v8, v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->W:Z

    .line 112
    .line 113
    if-eqz v8, :cond_7

    .line 114
    .line 115
    iget v8, p3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 116
    .line 117
    iget v1, v1, Ln2/b;->b:I

    .line 118
    .line 119
    if-eq v8, v1, :cond_7

    .line 120
    .line 121
    iput v1, p3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_7
    move v10, v2

    .line 125
    :goto_3
    if-eqz v10, :cond_8

    .line 126
    .line 127
    invoke-virtual {p1, p3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 128
    .line 129
    .line 130
    :cond_8
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 131
    .line 132
    .line 133
    move-result p3

    .line 134
    invoke-virtual {p1, v5, p3, v6, v4}, Landroid/view/View;->setPadding(IIII)V

    .line 135
    .line 136
    .line 137
    iget-boolean p0, p0, Ldf/c;->a:Z

    .line 138
    .line 139
    if-eqz p0, :cond_9

    .line 140
    .line 141
    iget p1, v0, Ln2/b;->d:I

    .line 142
    .line 143
    iput p1, v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->y:I

    .line 144
    .line 145
    :cond_9
    iget-boolean p1, v3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->L:Z

    .line 146
    .line 147
    if-nez p1, :cond_b

    .line 148
    .line 149
    if-eqz p0, :cond_a

    .line 150
    .line 151
    goto :goto_4

    .line 152
    :cond_a
    return-object p2

    .line 153
    :cond_b
    :goto_4
    invoke-virtual {v3, v7}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->T(Z)V

    .line 154
    .line 155
    .line 156
    return-object p2
.end method
