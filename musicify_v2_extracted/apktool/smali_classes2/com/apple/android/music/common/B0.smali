.class public final Lcom/apple/android/music/common/B0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# static fields
.field public static g:I


# instance fields
.field public a:Landroidx/recyclerview/widget/RecyclerView;

.field public b:Landroid/view/View;

.field public c:Z

.field public d:Z

.field public e:F

.field public f:F


# virtual methods
.method public final a(Landroid/view/View;Landroid/view/MotionEvent;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/B0;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    sub-int/2addr v0, v1

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    sub-int/2addr p0, v1

    .line 23
    int-to-float v1, v0

    .line 24
    int-to-float v2, p0

    .line 25
    invoke-virtual {p2, v1, v2}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 29
    .line 30
    .line 31
    neg-int p1, v0

    .line 32
    int-to-float p1, p1

    .line 33
    neg-int p0, p0

    .line 34
    int-to-float p0, p0

    .line 35
    invoke-virtual {p2, p1, p0}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 12

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x1

    .line 15
    if-eqz v1, :cond_5

    .line 16
    .line 17
    if-eq v1, v3, :cond_3

    .line 18
    .line 19
    const/4 v4, 0x2

    .line 20
    if-eq v1, v4, :cond_0

    .line 21
    .line 22
    const/4 p1, 0x3

    .line 23
    if-eq v1, p1, :cond_3

    .line 24
    .line 25
    goto/16 :goto_0

    .line 26
    .line 27
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/common/B0;->b:Landroid/view/View;

    .line 28
    .line 29
    if-eqz v1, :cond_6

    .line 30
    .line 31
    iget-boolean v1, p0, Lcom/apple/android/music/common/B0;->d:Z

    .line 32
    .line 33
    if-nez v1, :cond_2

    .line 34
    .line 35
    iget v1, p0, Lcom/apple/android/music/common/B0;->e:F

    .line 36
    .line 37
    sub-float/2addr p1, v1

    .line 38
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    sget v1, Lcom/apple/android/music/common/B0;->g:I

    .line 43
    .line 44
    int-to-float v1, v1

    .line 45
    cmpl-float p1, p1, v1

    .line 46
    .line 47
    if-lez p1, :cond_1

    .line 48
    .line 49
    iput-boolean v3, p0, Lcom/apple/android/music/common/B0;->c:Z

    .line 50
    .line 51
    iput-boolean v3, p0, Lcom/apple/android/music/common/B0;->d:Z

    .line 52
    .line 53
    :cond_1
    iget p1, p0, Lcom/apple/android/music/common/B0;->f:F

    .line 54
    .line 55
    sub-float/2addr v0, p1

    .line 56
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    sget v0, Lcom/apple/android/music/common/B0;->g:I

    .line 61
    .line 62
    int-to-float v0, v0

    .line 63
    cmpl-float p1, p1, v0

    .line 64
    .line 65
    if-lez p1, :cond_2

    .line 66
    .line 67
    iput-boolean v2, p0, Lcom/apple/android/music/common/B0;->c:Z

    .line 68
    .line 69
    iput-boolean v3, p0, Lcom/apple/android/music/common/B0;->d:Z

    .line 70
    .line 71
    iget-object p1, p0, Lcom/apple/android/music/common/B0;->b:Landroid/view/View;

    .line 72
    .line 73
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getDownTime()J

    .line 74
    .line 75
    .line 76
    move-result-wide v4

    .line 77
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getEventTime()J

    .line 78
    .line 79
    .line 80
    move-result-wide v6

    .line 81
    iget v9, p0, Lcom/apple/android/music/common/B0;->e:F

    .line 82
    .line 83
    iget v10, p0, Lcom/apple/android/music/common/B0;->f:F

    .line 84
    .line 85
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getMetaState()I

    .line 86
    .line 87
    .line 88
    move-result v11

    .line 89
    const/4 v8, 0x3

    .line 90
    invoke-static/range {v4 .. v11}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/B0;->a(Landroid/view/View;Landroid/view/MotionEvent;)V

    .line 95
    .line 96
    .line 97
    :cond_2
    iget-boolean p1, p0, Lcom/apple/android/music/common/B0;->c:Z

    .line 98
    .line 99
    if-eqz p1, :cond_6

    .line 100
    .line 101
    iget-object p1, p0, Lcom/apple/android/music/common/B0;->b:Landroid/view/View;

    .line 102
    .line 103
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/B0;->a(Landroid/view/View;Landroid/view/MotionEvent;)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/common/B0;->b:Landroid/view/View;

    .line 108
    .line 109
    if-eqz p1, :cond_6

    .line 110
    .line 111
    iget-boolean v0, p0, Lcom/apple/android/music/common/B0;->c:Z

    .line 112
    .line 113
    if-nez v0, :cond_4

    .line 114
    .line 115
    iget-boolean v0, p0, Lcom/apple/android/music/common/B0;->d:Z

    .line 116
    .line 117
    if-nez v0, :cond_6

    .line 118
    .line 119
    :cond_4
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/B0;->a(Landroid/view/View;Landroid/view/MotionEvent;)V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_5
    iput p1, p0, Lcom/apple/android/music/common/B0;->e:F

    .line 124
    .line 125
    iput v0, p0, Lcom/apple/android/music/common/B0;->f:F

    .line 126
    .line 127
    iput-boolean v2, p0, Lcom/apple/android/music/common/B0;->d:Z

    .line 128
    .line 129
    iput-boolean v2, p0, Lcom/apple/android/music/common/B0;->c:Z

    .line 130
    .line 131
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    iget-object v1, p0, Lcom/apple/android/music/common/B0;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 140
    .line 141
    invoke-virtual {v1, p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->E(FF)Landroid/view/View;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iput-object p1, p0, Lcom/apple/android/music/common/B0;->b:Landroid/view/View;

    .line 146
    .line 147
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getDownTime()J

    .line 148
    .line 149
    .line 150
    move-result-wide v4

    .line 151
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getEventTime()J

    .line 152
    .line 153
    .line 154
    move-result-wide v6

    .line 155
    iget v9, p0, Lcom/apple/android/music/common/B0;->e:F

    .line 156
    .line 157
    iget v10, p0, Lcom/apple/android/music/common/B0;->f:F

    .line 158
    .line 159
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getMetaState()I

    .line 160
    .line 161
    .line 162
    move-result v11

    .line 163
    const/4 v8, 0x3

    .line 164
    invoke-static/range {v4 .. v11}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/B0;->a(Landroid/view/View;Landroid/view/MotionEvent;)V

    .line 169
    .line 170
    .line 171
    iget-object p1, p0, Lcom/apple/android/music/common/B0;->b:Landroid/view/View;

    .line 172
    .line 173
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/B0;->a(Landroid/view/View;Landroid/view/MotionEvent;)V

    .line 174
    .line 175
    .line 176
    :cond_6
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/common/B0;->b:Landroid/view/View;

    .line 177
    .line 178
    if-eqz p1, :cond_7

    .line 179
    .line 180
    iget-boolean p0, p0, Lcom/apple/android/music/common/B0;->c:Z

    .line 181
    .line 182
    if-eqz p0, :cond_7

    .line 183
    .line 184
    return v3

    .line 185
    :cond_7
    return v2
.end method
