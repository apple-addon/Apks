.class public final Lcom/apple/android/music/player/fragment/a;
.super Landroidx/recyclerview/widget/RecyclerView$s;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/a;->a:Lcom/apple/android/music/player/fragment/e;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$s;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/a;->a:Lcom/apple/android/music/player/fragment/e;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    if-eq p2, p1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->O1()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->a2()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final c(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/a;->a:Lcom/apple/android/music/player/fragment/e;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/e;->b0:Landroid/animation/AnimatorSet;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_6

    .line 8
    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->S1()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget p2, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    if-lez p2, :cond_1

    .line 17
    .line 18
    if-ltz p3, :cond_2

    .line 19
    .line 20
    :cond_1
    if-gez p2, :cond_3

    .line 21
    .line 22
    if-lez p3, :cond_3

    .line 23
    .line 24
    :cond_2
    iput v0, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 25
    .line 26
    :cond_3
    iget-boolean p2, p0, Lcom/apple/android/music/player/fragment/e;->g0:Z

    .line 27
    .line 28
    const/4 v1, -0x1

    .line 29
    const/4 v2, 0x4

    .line 30
    if-nez p2, :cond_8

    .line 31
    .line 32
    if-lez p3, :cond_5

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-eq p2, v2, :cond_5

    .line 39
    .line 40
    iget p1, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 41
    .line 42
    if-ltz p1, :cond_4

    .line 43
    .line 44
    add-int/2addr p1, p3

    .line 45
    iput p1, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_4
    iput p3, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_5
    if-gez p3, :cond_7

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_7

    .line 58
    .line 59
    iget p1, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 60
    .line 61
    if-gtz p1, :cond_6

    .line 62
    .line 63
    add-int/2addr p1, p3

    .line 64
    iput p1, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_6
    iput p3, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 68
    .line 69
    :goto_0
    move v2, v0

    .line 70
    goto :goto_1

    .line 71
    :cond_7
    move v2, v1

    .line 72
    goto :goto_1

    .line 73
    :cond_8
    if-gez p3, :cond_a

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    if-eq p2, v2, :cond_a

    .line 80
    .line 81
    iget p1, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 82
    .line 83
    if-gtz p1, :cond_9

    .line 84
    .line 85
    add-int/2addr p1, p3

    .line 86
    iput p1, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_9
    iput p3, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_a
    if-lez p3, :cond_7

    .line 93
    .line 94
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_7

    .line 99
    .line 100
    iget p1, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 101
    .line 102
    if-ltz p1, :cond_b

    .line 103
    .line 104
    add-int/2addr p1, p3

    .line 105
    iput p1, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_b
    iput p3, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :goto_1
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/e;->g0:Z

    .line 112
    .line 113
    const/16 p2, 0xfa

    .line 114
    .line 115
    const/16 p3, 0x96

    .line 116
    .line 117
    if-eqz p1, :cond_c

    .line 118
    .line 119
    move v3, p3

    .line 120
    goto :goto_2

    .line 121
    :cond_c
    move v3, p2

    .line 122
    :goto_2
    if-eqz p1, :cond_d

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_d
    move p2, p3

    .line 126
    :goto_3
    iget p1, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 127
    .line 128
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    iget p3, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 133
    .line 134
    if-lez p3, :cond_e

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_e
    move v3, p2

    .line 138
    :goto_4
    if-le p1, v3, :cond_f

    .line 139
    .line 140
    const/4 p1, 0x1

    .line 141
    goto :goto_5

    .line 142
    :cond_f
    move p1, v0

    .line 143
    :goto_5
    if-eq v2, v1, :cond_10

    .line 144
    .line 145
    if-eqz p1, :cond_10

    .line 146
    .line 147
    iput v0, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 148
    .line 149
    const/16 p1, 0x64

    .line 150
    .line 151
    filled-new-array {p1}, [I

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-virtual {p0, v2, p1}, Lcom/apple/android/music/player/fragment/e;->N1(I[I)V

    .line 156
    .line 157
    .line 158
    :cond_10
    :goto_6
    return-void
.end method
