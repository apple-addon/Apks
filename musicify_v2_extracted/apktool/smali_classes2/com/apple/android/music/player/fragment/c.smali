.class public final Lcom/apple/android/music/player/fragment/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final a:I

.field public final b:Ljava/util/LinkedList;

.field public c:F

.field public d:Z

.field public e:Z

.field public f:Landroid/view/MotionEvent;

.field public final g:Landroid/view/GestureDetector;

.field public final synthetic h:Lcom/apple/android/music/player/fragment/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/e;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/c;->h:Lcom/apple/android/music/player/fragment/e;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput v0, p0, Lcom/apple/android/music/player/fragment/c;->a:I

    .line 19
    .line 20
    new-instance v0, Ljava/util/LinkedList;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/c;->b:Ljava/util/LinkedList;

    .line 26
    .line 27
    const/high16 v0, -0x40800000    # -1.0f

    .line 28
    .line 29
    iput v0, p0, Lcom/apple/android/music/player/fragment/c;->c:F

    .line 30
    .line 31
    new-instance v0, Landroid/view/GestureDetector;

    .line 32
    .line 33
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v1, Lcom/apple/android/music/player/fragment/c$a;

    .line 38
    .line 39
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/c$a;-><init>(Lcom/apple/android/music/player/fragment/c;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {v0, p1, v1}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/c;->g:Landroid/view/GestureDetector;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->isClickable()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    invoke-static {p2}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/c;->g:Landroid/view/GestureDetector;

    .line 16
    .line 17
    invoke-virtual {p1, p2}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x2

    .line 21
    new-array v1, p1, [I

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/c;->h:Lcom/apple/android/music/player/fragment/e;

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/apple/android/music/player/fragment/e;->T1()Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    aget v4, v1, v3

    .line 34
    .line 35
    invoke-virtual {v2}, Lcom/apple/android/music/player/fragment/e;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v5, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 40
    .line 41
    .line 42
    aget v1, v1, v3

    .line 43
    .line 44
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 45
    .line 46
    sub-int/2addr v4, v1

    .line 47
    int-to-float v1, v4

    .line 48
    const/4 v4, 0x0

    .line 49
    invoke-virtual {v5, v4, v1}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/c;->b:Ljava/util/LinkedList;

    .line 57
    .line 58
    const/4 v5, 0x0

    .line 59
    if-eqz v1, :cond_b

    .line 60
    .line 61
    const/high16 v6, -0x40800000    # -1.0f

    .line 62
    .line 63
    if-eq v1, v3, :cond_8

    .line 64
    .line 65
    if-eq v1, p1, :cond_1

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_1
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/c;->d:Z

    .line 69
    .line 70
    if-nez p1, :cond_4

    .line 71
    .line 72
    iget p1, p0, Lcom/apple/android/music/player/fragment/c;->c:F

    .line 73
    .line 74
    cmpl-float p1, p1, v6

    .line 75
    .line 76
    if-eqz p1, :cond_3

    .line 77
    .line 78
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    iget p2, p0, Lcom/apple/android/music/player/fragment/c;->c:F

    .line 83
    .line 84
    sub-float/2addr p1, p2

    .line 85
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    iget p2, p0, Lcom/apple/android/music/player/fragment/c;->a:I

    .line 90
    .line 91
    int-to-float p2, p2

    .line 92
    cmpl-float p1, p1, p2

    .line 93
    .line 94
    if-lez p1, :cond_2

    .line 95
    .line 96
    move v0, v3

    .line 97
    :cond_2
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/c;->d:Z

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_3
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    iput p1, p0, Lcom/apple/android/music/player/fragment/c;->c:F

    .line 105
    .line 106
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 107
    .line 108
    invoke-virtual {v4, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    iput-object v5, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 112
    .line 113
    :cond_4
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/c;->d:Z

    .line 114
    .line 115
    if-eqz p1, :cond_7

    .line 116
    .line 117
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-nez p1, :cond_6

    .line 122
    .line 123
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-eqz p1, :cond_5

    .line 132
    .line 133
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    check-cast p1, Landroid/view/MotionEvent;

    .line 138
    .line 139
    invoke-virtual {v2}, Lcom/apple/android/music/player/fragment/e;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    invoke-virtual {p2, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_5
    invoke-virtual {v4}, Ljava/util/LinkedList;->clear()V

    .line 151
    .line 152
    .line 153
    return v3

    .line 154
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 155
    .line 156
    if-eqz p1, :cond_7

    .line 157
    .line 158
    invoke-virtual {v2}, Lcom/apple/android/music/player/fragment/e;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 163
    .line 164
    invoke-virtual {p1, p2}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 165
    .line 166
    .line 167
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 168
    .line 169
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 170
    .line 171
    .line 172
    iput-object v5, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 173
    .line 174
    :cond_7
    :goto_2
    return v3

    .line 175
    :cond_8
    invoke-virtual {v4}, Ljava/util/LinkedList;->clear()V

    .line 176
    .line 177
    .line 178
    iput v6, p0, Lcom/apple/android/music/player/fragment/c;->c:F

    .line 179
    .line 180
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/c;->d:Z

    .line 181
    .line 182
    if-nez p1, :cond_9

    .line 183
    .line 184
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/c;->e:Z

    .line 185
    .line 186
    if-nez p1, :cond_9

    .line 187
    .line 188
    invoke-virtual {v2}, Lcom/apple/android/music/player/fragment/e;->T1()Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-virtual {p1}, Landroid/view/View;->performClick()Z

    .line 193
    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_9
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 197
    .line 198
    if-eqz p1, :cond_a

    .line 199
    .line 200
    invoke-virtual {v2}, Lcom/apple/android/music/player/fragment/e;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 205
    .line 206
    invoke-virtual {p1, p2}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 207
    .line 208
    .line 209
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 210
    .line 211
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 212
    .line 213
    .line 214
    iput-object v5, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 215
    .line 216
    :cond_a
    :goto_3
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/c;->d:Z

    .line 217
    .line 218
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/c;->e:Z

    .line 219
    .line 220
    return v3

    .line 221
    :cond_b
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/c;->d:Z

    .line 222
    .line 223
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/c;->e:Z

    .line 224
    .line 225
    invoke-virtual {v4}, Ljava/util/LinkedList;->clear()V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 229
    .line 230
    .line 231
    move-result p1

    .line 232
    iput p1, p0, Lcom/apple/android/music/player/fragment/c;->c:F

    .line 233
    .line 234
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 235
    .line 236
    invoke-virtual {v4, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    iput-object v5, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 240
    .line 241
    return v3
.end method
