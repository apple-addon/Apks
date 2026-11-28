.class public final Lcom/apple/android/music/player/fragment/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final a:I

.field public final b:Ljava/util/LinkedList;

.field public c:F

.field public d:Z

.field public e:Landroid/view/MotionEvent;

.field public final synthetic f:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/z;->f:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput p1, p0, Lcom/apple/android/music/player/fragment/z;->a:I

    .line 22
    .line 23
    new-instance p1, Ljava/util/LinkedList;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/z;->b:Ljava/util/LinkedList;

    .line 29
    .line 30
    const/high16 p1, -0x40800000    # -1.0f

    .line 31
    .line 32
    iput p1, p0, Lcom/apple/android/music/player/fragment/z;->c:F

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    const-string v0, "v"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "event"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->isClickable()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v0, 0x0

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    return v0

    .line 19
    :cond_0
    invoke-static {p2}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/z;->e:Landroid/view/MotionEvent;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    neg-float v1, v1

    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-virtual {p1, v1, v2}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/z;->b:Ljava/util/LinkedList;

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    if-eqz p1, :cond_c

    .line 44
    .line 45
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/z;->f:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 46
    .line 47
    const/high16 v4, -0x40800000    # -1.0f

    .line 48
    .line 49
    if-eq p1, v2, :cond_9

    .line 50
    .line 51
    const/4 v5, 0x2

    .line 52
    if-eq p1, v5, :cond_2

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/z;->d:Z

    .line 56
    .line 57
    if-nez p1, :cond_5

    .line 58
    .line 59
    iget p1, p0, Lcom/apple/android/music/player/fragment/z;->c:F

    .line 60
    .line 61
    cmpg-float p1, p1, v4

    .line 62
    .line 63
    if-nez p1, :cond_3

    .line 64
    .line 65
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    iput p1, p0, Lcom/apple/android/music/player/fragment/z;->c:F

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    iget p2, p0, Lcom/apple/android/music/player/fragment/z;->c:F

    .line 77
    .line 78
    sub-float/2addr p1, p2

    .line 79
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    iget p2, p0, Lcom/apple/android/music/player/fragment/z;->a:I

    .line 84
    .line 85
    int-to-float p2, p2

    .line 86
    cmpl-float p1, p1, p2

    .line 87
    .line 88
    if-lez p1, :cond_4

    .line 89
    .line 90
    move v0, v2

    .line 91
    :cond_4
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/z;->d:Z

    .line 92
    .line 93
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/z;->e:Landroid/view/MotionEvent;

    .line 94
    .line 95
    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    :cond_5
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/z;->d:Z

    .line 99
    .line 100
    if-eqz p1, :cond_8

    .line 101
    .line 102
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-nez p1, :cond_7

    .line 107
    .line 108
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_6

    .line 117
    .line 118
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Landroid/view/MotionEvent;

    .line 123
    .line 124
    invoke-virtual {v3}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    invoke-virtual {p2, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 129
    .line 130
    .line 131
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_6
    invoke-virtual {v1}, Ljava/util/LinkedList;->clear()V

    .line 139
    .line 140
    .line 141
    return v2

    .line 142
    :cond_7
    invoke-virtual {v3}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/z;->e:Landroid/view/MotionEvent;

    .line 147
    .line 148
    invoke-virtual {p1, p2}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 149
    .line 150
    .line 151
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/z;->e:Landroid/view/MotionEvent;

    .line 152
    .line 153
    if-eqz p0, :cond_8

    .line 154
    .line 155
    invoke-virtual {p0}, Landroid/view/MotionEvent;->recycle()V

    .line 156
    .line 157
    .line 158
    :cond_8
    :goto_2
    return v2

    .line 159
    :cond_9
    invoke-virtual {v1}, Ljava/util/LinkedList;->clear()V

    .line 160
    .line 161
    .line 162
    iput v4, p0, Lcom/apple/android/music/player/fragment/z;->c:F

    .line 163
    .line 164
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/z;->d:Z

    .line 165
    .line 166
    if-nez p1, :cond_a

    .line 167
    .line 168
    invoke-virtual {v3}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->S1()Landroid/view/View;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {p1}, Landroid/view/View;->performClick()Z

    .line 173
    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_a
    invoke-virtual {v3}, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/z;->e:Landroid/view/MotionEvent;

    .line 181
    .line 182
    invoke-virtual {p1, p2}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 183
    .line 184
    .line 185
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/z;->e:Landroid/view/MotionEvent;

    .line 186
    .line 187
    if-eqz p1, :cond_b

    .line 188
    .line 189
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 190
    .line 191
    .line 192
    :cond_b
    :goto_3
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/z;->d:Z

    .line 193
    .line 194
    return v2

    .line 195
    :cond_c
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/z;->d:Z

    .line 196
    .line 197
    invoke-virtual {v1}, Ljava/util/LinkedList;->clear()V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 201
    .line 202
    .line 203
    move-result p1

    .line 204
    iput p1, p0, Lcom/apple/android/music/player/fragment/z;->c:F

    .line 205
    .line 206
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/z;->e:Landroid/view/MotionEvent;

    .line 207
    .line 208
    invoke-virtual {v1, p0}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    return v2
.end method
