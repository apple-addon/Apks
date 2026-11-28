.class public Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout$a;
    }
.end annotation


# instance fields
.field public a:Landroid/view/ViewGroup;

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:Landroidx/viewpager/widget/ViewPager;

.field public i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public j:Z

.field public k:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout$a;

.field public l:I

.field public m:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->i:Ljava/util/List;

    const/4 p2, 0x1

    .line 5
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->j:Z

    const/4 p2, 0x0

    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->m:Z

    .line 7
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->l:I

    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->c()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;II)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x2

    .line 6
    new-array v1, v1, [I

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 9
    .line 10
    .line 11
    aget v2, v1, v0

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    aget v1, v1, v3

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    add-int/2addr v4, v2

    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    add-int/2addr p1, v1

    .line 26
    if-lt p3, v1, :cond_1

    .line 27
    .line 28
    if-gt p3, p1, :cond_1

    .line 29
    .line 30
    if-lt p2, v2, :cond_1

    .line 31
    .line 32
    if-gt p2, v4, :cond_1

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    :cond_1
    iget-boolean v3, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->j:Z

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 40
    .line 41
    new-instance v5, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v6, "tag-n debug Sliding    downX   ---  "

    .line 47
    .line 48
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {v3, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    new-instance p2, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v5, "tag-n debug Sliding    downY   ---  "

    .line 67
    .line 68
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {v3, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    new-instance p2, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    const-string p3, "tag-n debug Sliding    vRect.top   ---  "

    .line 87
    .line 88
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {v3, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    new-instance p2, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string p3, "tag-n debug Sliding    vRect.bottom    ---  "

    .line 107
    .line 108
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {v3, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    new-instance p1, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    const-string p2, "tag-n debug Sliding    vRect.left    ---  "

    .line 127
    .line 128
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-virtual {v3, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    new-instance p1, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 144
    .line 145
    .line 146
    const-string p2, "tag-n debug Sliding    vRect.right    ---  "

    .line 147
    .line 148
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {v3, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    new-instance p1, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 164
    .line 165
    .line 166
    const-string p2, "tag-n debug Sliding    isTouch     --   "

    .line 167
    .line 168
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {v3, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    :cond_2
    return v0
.end method

.method public final b()Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->i:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    .line 11
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->i:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroid/view/View;

    .line 18
    .line 19
    iget v3, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->d:I

    .line 20
    .line 21
    iget v4, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->e:I

    .line 22
    .line 23
    invoke-virtual {p0, v2, v3, v4}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->a(Landroid/view/View;II)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return v0
.end method

.method public final c()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public d(Landroid/view/View;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->i:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final e()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, LH4/h;->d()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x1f

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->m:Z

    .line 22
    .line 23
    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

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
    const/4 v2, 0x2

    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_0

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    float-to-int v0, v0

    .line 18
    iput v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->f:I

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    float-to-int v0, v0

    .line 25
    iput v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->g:I

    .line 26
    .line 27
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 28
    .line 29
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v3, "tag-n onInterceptTouchEvent   MotionEvent.ACTION_MOVE-------"

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget v3, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->g:I

    .line 40
    .line 41
    iget v4, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->e:I

    .line 42
    .line 43
    sub-int/2addr v3, v4

    .line 44
    neg-int v3, v3

    .line 45
    const/4 v4, 0x1

    .line 46
    const/16 v5, 0x32

    .line 47
    .line 48
    if-le v3, v5, :cond_1

    .line 49
    .line 50
    iget v3, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->f:I

    .line 51
    .line 52
    iget v6, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->d:I

    .line 53
    .line 54
    sub-int/2addr v3, v6

    .line 55
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-ge v3, v5, :cond_1

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    :cond_1
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->g:I

    .line 73
    .line 74
    iget v1, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->e:I

    .line 75
    .line 76
    sub-int/2addr v0, v1

    .line 77
    neg-int v0, v0

    .line 78
    if-le v0, v5, :cond_4

    .line 79
    .line 80
    iget v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->f:I

    .line 81
    .line 82
    iget v1, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->d:I

    .line 83
    .line 84
    sub-int/2addr v0, v1

    .line 85
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-ge v0, v5, :cond_4

    .line 90
    .line 91
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->h:Landroidx/viewpager/widget/ViewPager;

    .line 92
    .line 93
    iget v1, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->d:I

    .line 94
    .line 95
    iget v2, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->e:I

    .line 96
    .line 97
    invoke-virtual {p0, v0, v1, v2}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->a(Landroid/view/View;II)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_2

    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->h:Landroidx/viewpager/widget/ViewPager;

    .line 104
    .line 105
    if-eqz v0, :cond_2

    .line 106
    .line 107
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-ne v0, v4, :cond_2

    .line 112
    .line 113
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->m:Z

    .line 114
    .line 115
    if-eqz v0, :cond_2

    .line 116
    .line 117
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    return p1

    .line 122
    :cond_2
    return v4

    .line 123
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    float-to-int v0, v0

    .line 128
    iput v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->d:I

    .line 129
    .line 130
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    float-to-int v0, v0

    .line 135
    iput v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->e:I

    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->b()Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-eqz v0, :cond_4

    .line 142
    .line 143
    return v1

    .line 144
    :cond_4
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    return p1
.end method

.method public onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/FrameLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Landroid/view/ViewGroup;

    .line 11
    .line 12
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->a:Landroid/view/ViewGroup;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iput p1, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->b:I

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iput p1, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->c:I

    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    float-to-int v0, v0

    .line 19
    iput v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->f:I

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    float-to-int v0, v0

    .line 26
    iput v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->g:I

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 30
    .line 31
    new-instance v2, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v3, "tag-n debug onTouchEvent     MotionEvent.ACTION_UP-------"

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget v3, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->g:I

    .line 42
    .line 43
    iget v4, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->e:I

    .line 44
    .line 45
    sub-int/2addr v3, v4

    .line 46
    neg-int v3, v3

    .line 47
    const/4 v4, 0x0

    .line 48
    const/16 v5, 0x82

    .line 49
    .line 50
    if-le v3, v5, :cond_2

    .line 51
    .line 52
    iget v3, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->f:I

    .line 53
    .line 54
    iget v6, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->d:I

    .line 55
    .line 56
    sub-int/2addr v3, v6

    .line 57
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-ge v3, v5, :cond_2

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    const/4 v1, 0x0

    .line 65
    :goto_0
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->g:I

    .line 76
    .line 77
    iget v1, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->e:I

    .line 78
    .line 79
    sub-int/2addr v0, v1

    .line 80
    neg-int v0, v0

    .line 81
    if-le v0, v5, :cond_4

    .line 82
    .line 83
    iget v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->f:I

    .line 84
    .line 85
    iget v1, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->d:I

    .line 86
    .line 87
    sub-int/2addr v0, v1

    .line 88
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-ge v0, v5, :cond_4

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->b()Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_3

    .line 99
    .line 100
    return v4

    .line 101
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->k:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout$a;

    .line 102
    .line 103
    if-eqz v0, :cond_4

    .line 104
    .line 105
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->h:Landroidx/viewpager/widget/ViewPager;

    .line 106
    .line 107
    iget v2, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->d:I

    .line 108
    .line 109
    iget v3, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->e:I

    .line 110
    .line 111
    invoke-virtual {p0, v1, v2, v3}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->a(Landroid/view/View;II)Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    invoke-interface {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout$a;->a(Z)V

    .line 116
    .line 117
    .line 118
    :cond_4
    :goto_1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    return p1

    .line 123
    :cond_5
    return v1
.end method

.method public setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->k:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout$a;

    .line 2
    .line 3
    return-void
.end method

.method public setPassView(Landroid/view/View;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->i:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setViewPager(Landroidx/viewpager/widget/ViewPager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->h:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    return-void
.end method
