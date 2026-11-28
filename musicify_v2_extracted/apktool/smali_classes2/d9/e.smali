.class public final Ld9/e;
.super Landroidx/recyclerview/widget/p$d;
.source "MusicApp"


# instance fields
.field public final d:Ld9/g;


# direct methods
.method public constructor <init>(Ld9/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/p$d;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld9/e;->d:Ld9/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Landroidx/recyclerview/widget/RecyclerView$D;Ljava/util/ArrayList;II)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 10

    .line 1
    iget-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    add-int/2addr p0, p3

    .line 8
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    add-int/2addr p3, p4

    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    sub-int v0, p4, v0

    .line 23
    .line 24
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, -0x1

    .line 30
    const/4 v4, 0x0

    .line 31
    :goto_0
    if-ge v4, v1, :cond_3

    .line 32
    .line 33
    invoke-virtual {p2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    check-cast v5, Landroidx/recyclerview/widget/RecyclerView$D;

    .line 38
    .line 39
    iget-object v6, v5, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 40
    .line 41
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    sub-int/2addr v6, p0

    .line 46
    if-eqz v6, :cond_0

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    iget-object v6, v5, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 50
    .line 51
    if-gez v0, :cond_1

    .line 52
    .line 53
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    sub-int/2addr v7, p4

    .line 58
    if-lez v7, :cond_1

    .line 59
    .line 60
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 65
    .line 66
    .line 67
    move-result v9

    .line 68
    if-ge v8, v9, :cond_1

    .line 69
    .line 70
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    if-le v7, v3, :cond_1

    .line 75
    .line 76
    move-object v2, v5

    .line 77
    move v3, v7

    .line 78
    :cond_1
    if-lez v0, :cond_2

    .line 79
    .line 80
    invoke-virtual {v6}, Landroid/view/View;->getBottom()I

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    sub-int/2addr v7, p3

    .line 85
    if-gez v7, :cond_2

    .line 86
    .line 87
    invoke-virtual {v6}, Landroid/view/View;->getBottom()I

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 92
    .line 93
    .line 94
    move-result v8

    .line 95
    if-le v6, v8, :cond_2

    .line 96
    .line 97
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    if-le v6, v3, :cond_2

    .line 102
    .line 103
    move-object v2, v5

    .line 104
    move v3, v6

    .line 105
    :cond_2
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_3
    return-object v2
.end method

.method public final c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/p$d;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Ld9/e;->d:Ld9/g;

    .line 8
    .line 9
    check-cast p0, Ld9/d;

    .line 10
    .line 11
    iget-object p1, p0, Ld9/d;->u:Ljava/util/BitSet;

    .line 12
    .line 13
    if-eqz p1, :cond_3

    .line 14
    .line 15
    iget-object p1, p0, Ld9/d;->t:Ld9/h;

    .line 16
    .line 17
    if-eqz p1, :cond_3

    .line 18
    .line 19
    invoke-interface {p1}, Ld9/h;->v0()V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Ld9/d;->u:Ljava/util/BitSet;

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-virtual {p1, p2}, Ljava/util/BitSet;->nextSetBit(I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    :goto_0
    const/4 p2, -0x1

    .line 30
    if-eq p1, p2, :cond_2

    .line 31
    .line 32
    iget-object p2, p0, Ld9/d;->v:Landroidx/recyclerview/widget/RecyclerView;

    .line 33
    .line 34
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->T()Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-eqz p2, :cond_1

    .line 39
    .line 40
    iget-object p2, p0, Ld9/d;->w:Landroid/os/Handler;

    .line 41
    .line 42
    if-nez p2, :cond_0

    .line 43
    .line 44
    new-instance p2, Landroid/os/Handler;

    .line 45
    .line 46
    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p2, p0, Ld9/d;->w:Landroid/os/Handler;

    .line 50
    .line 51
    :cond_0
    iget-object p2, p0, Ld9/d;->w:Landroid/os/Handler;

    .line 52
    .line 53
    new-instance v0, Ld9/b;

    .line 54
    .line 55
    invoke-direct {v0, p0, p1}, Ld9/b;-><init>(Ld9/d;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 63
    .line 64
    .line 65
    :goto_1
    iget-object p2, p0, Ld9/d;->u:Ljava/util/BitSet;

    .line 66
    .line 67
    add-int/lit8 p1, p1, 0x1

    .line 68
    .line 69
    invoke-virtual {p2, p1}, Ljava/util/BitSet;->nextSetBit(I)I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    iget-object p0, p0, Ld9/d;->u:Ljava/util/BitSet;

    .line 75
    .line 76
    invoke-virtual {p0}, Ljava/util/BitSet;->clear()V

    .line 77
    .line 78
    .line 79
    :cond_3
    return-void
.end method

.method public final g(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)I
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/e;->d:Ld9/g;

    .line 2
    .line 3
    check-cast p0, Ld9/d;

    .line 4
    .line 5
    iget-object p0, p0, Ld9/d;->t:Ld9/h;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0}, Ld9/h;->v0()V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move p0, p1

    .line 16
    :goto_0
    invoke-static {p0, p1}, Landroidx/recyclerview/widget/p$d;->n(II)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public final k(Landroidx/recyclerview/widget/RecyclerView;IIIJ)I
    .locals 0

    .line 1
    int-to-float p0, p3

    .line 2
    invoke-static {p0}, Ljava/lang/Math;->signum(F)F

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    float-to-int p0, p0

    .line 7
    mul-int/lit8 p0, p0, 0xa

    .line 8
    .line 9
    return p0
.end method

.method public final q(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;Landroidx/recyclerview/widget/RecyclerView$D;)Z
    .locals 10

    .line 1
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    iget-object p0, p0, Ld9/e;->d:Ld9/g;

    .line 10
    .line 11
    check-cast p0, Ld9/d;

    .line 12
    .line 13
    const/4 p3, 0x1

    .line 14
    if-lez p2, :cond_2

    .line 15
    .line 16
    iget-object v0, p0, Ld9/d;->s:Lf9/i;

    .line 17
    .line 18
    invoke-interface {v0}, LZ6/f;->getItemCount()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    sub-int/2addr v0, p3

    .line 23
    if-gt p2, v0, :cond_3

    .line 24
    .line 25
    iget-object v0, p0, Ld9/d;->s:Lf9/i;

    .line 26
    .line 27
    invoke-interface {v0, p1, p2}, Lf9/i;->moveItemToIdx(II)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$f;->a:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 34
    .line 35
    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$g;->c(II)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Ld9/d;->u:Ljava/util/BitSet;

    .line 39
    .line 40
    if-nez v0, :cond_0

    .line 41
    .line 42
    new-instance v0, Ljava/util/BitSet;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/util/BitSet;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Ld9/d;->u:Ljava/util/BitSet;

    .line 48
    .line 49
    :cond_0
    iget-object v0, p0, Ld9/d;->u:Ljava/util/BitSet;

    .line 50
    .line 51
    invoke-virtual {v0, p2}, Ljava/util/BitSet;->set(I)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Ld9/d;->v:Landroidx/recyclerview/widget/RecyclerView;

    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const-string v1, "accessibility"

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Landroid/view/accessibility/AccessibilityManager;

    .line 67
    .line 68
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_4

    .line 73
    .line 74
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->interrupt()V

    .line 75
    .line 76
    .line 77
    invoke-static {}, Landroid/view/accessibility/AccessibilityEvent;->obtain()Landroid/view/accessibility/AccessibilityEvent;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const/16 v2, 0x4000

    .line 82
    .line 83
    invoke-virtual {v1, v2}, Landroid/view/accessibility/AccessibilityEvent;->setEventType(I)V

    .line 84
    .line 85
    .line 86
    iget-object v2, p0, Ld9/d;->s:Lf9/i;

    .line 87
    .line 88
    invoke-interface {v2, p1}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    if-ge p1, p2, :cond_1

    .line 97
    .line 98
    iget-object p0, p0, Ld9/d;->v:Landroidx/recyclerview/widget/RecyclerView;

    .line 99
    .line 100
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    const p1, 0x7f140187

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    goto :goto_0

    .line 112
    :cond_1
    iget-object p0, p0, Ld9/d;->v:Landroidx/recyclerview/widget/RecyclerView;

    .line 113
    .line 114
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    const p1, 0x7f140267

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    :goto_0
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    new-instance p2, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string p0, " "

    .line 138
    .line 139
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityManager;->sendAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 153
    .line 154
    .line 155
    return p3

    .line 156
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    :cond_3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 160
    .line 161
    .line 162
    move-result-wide v2

    .line 163
    new-instance p1, Landroid/graphics/Rect;

    .line 164
    .line 165
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 166
    .line 167
    .line 168
    const/4 v6, 0x1

    .line 169
    const/4 v7, 0x0

    .line 170
    const/4 v8, 0x0

    .line 171
    const/4 v9, 0x0

    .line 172
    move-wide v4, v2

    .line 173
    invoke-static/range {v2 .. v9}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    iget-object v0, p0, Ld9/d;->v:Landroidx/recyclerview/widget/RecyclerView;

    .line 178
    .line 179
    if-eqz v0, :cond_4

    .line 180
    .line 181
    invoke-virtual {v0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 182
    .line 183
    .line 184
    iget-object p1, p0, Ld9/d;->v:Landroidx/recyclerview/widget/RecyclerView;

    .line 185
    .line 186
    new-instance v0, Ld9/a;

    .line 187
    .line 188
    const/4 v1, 0x0

    .line 189
    invoke-direct {v0, p2, v1, p0}, Ld9/a;-><init>(IILjava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 193
    .line 194
    .line 195
    :cond_4
    return p3
.end method

.method public final t(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object p0, p0, Ld9/e;->d:Ld9/g;

    .line 6
    .line 7
    check-cast p0, Ld9/d;

    .line 8
    .line 9
    iget-object p0, p0, Ld9/d;->s:Lf9/i;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Lf9/i;->removeItem(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
