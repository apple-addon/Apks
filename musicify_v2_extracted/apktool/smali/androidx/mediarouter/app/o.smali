.class public final Landroidx/mediarouter/app/o;
.super Lk/r;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/mediarouter/app/o$c;,
        Landroidx/mediarouter/app/o$d;,
        Landroidx/mediarouter/app/o$e;
    }
.end annotation


# instance fields
.field public H:LN4/m$g;

.field public final L:J

.field public M:J

.field public final Q:Landroidx/mediarouter/app/o$a;

.field public final f:LN4/m;

.field public final g:Landroidx/mediarouter/app/o$c;

.field public final h:Landroid/content/Context;

.field public j:LN4/l;

.field public k:Ljava/util/ArrayList;

.field public l:Landroidx/mediarouter/app/o$d;

.field public x:Landroidx/recyclerview/widget/RecyclerView;

.field public y:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1, v0}, Landroidx/mediarouter/app/s;->a(ILandroid/content/Context;Z)Landroid/view/ContextThemeWrapper;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    const v0, 0x7f0403e8

    .line 7
    .line 8
    .line 9
    invoke-static {p1, v0}, Landroidx/mediarouter/app/s;->g(Landroid/content/Context;I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Landroidx/mediarouter/app/s;->e(Landroid/content/Context;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    :cond_0
    invoke-direct {p0, p1, v0}, Lk/r;-><init>(Landroid/content/Context;I)V

    .line 20
    .line 21
    .line 22
    sget-object p1, LN4/l;->c:LN4/l;

    .line 23
    .line 24
    iput-object p1, p0, Landroidx/mediarouter/app/o;->j:LN4/l;

    .line 25
    .line 26
    new-instance p1, Landroidx/mediarouter/app/o$a;

    .line 27
    .line 28
    invoke-direct {p1, p0}, Landroidx/mediarouter/app/o$a;-><init>(Landroidx/mediarouter/app/o;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Landroidx/mediarouter/app/o;->Q:Landroidx/mediarouter/app/o$a;

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1}, LN4/m;->d(Landroid/content/Context;)LN4/m;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Landroidx/mediarouter/app/o;->f:LN4/m;

    .line 42
    .line 43
    new-instance v0, Landroidx/mediarouter/app/o$c;

    .line 44
    .line 45
    invoke-direct {v0, p0}, Landroidx/mediarouter/app/o$c;-><init>(Landroidx/mediarouter/app/o;)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Landroidx/mediarouter/app/o;->g:Landroidx/mediarouter/app/o$c;

    .line 49
    .line 50
    iput-object p1, p0, Landroidx/mediarouter/app/o;->h:Landroid/content/Context;

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const v0, 0x7f0b0054

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    int-to-long v0, p1

    .line 64
    iput-wide v0, p0, Landroidx/mediarouter/app/o;->L:J

    .line 65
    .line 66
    return-void
.end method


# virtual methods
.method public final e()V
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/o;->H:LN4/m$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    iget-boolean v0, p0, Landroidx/mediarouter/app/o;->y:Z

    .line 7
    .line 8
    if-eqz v0, :cond_4

    .line 9
    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    iget-object v1, p0, Landroidx/mediarouter/app/o;->f:LN4/m;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {}, LN4/m;->f()Ljava/util/ArrayList;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    :goto_0
    add-int/lit8 v2, v1, -0x1

    .line 29
    .line 30
    if-lez v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, LN4/m$g;

    .line 37
    .line 38
    invoke-virtual {v1}, LN4/m$g;->d()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_1

    .line 43
    .line 44
    iget-boolean v3, v1, LN4/m$g;->g:Z

    .line 45
    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    iget-object v3, p0, Landroidx/mediarouter/app/o;->j:LN4/l;

    .line 49
    .line 50
    invoke-virtual {v1, v3}, LN4/m$g;->h(LN4/l;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    :goto_1
    move v1, v2

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    sget-object v1, Landroidx/mediarouter/app/o$e;->a:Landroidx/mediarouter/app/o$e;

    .line 63
    .line 64
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 68
    .line 69
    .line 70
    move-result-wide v1

    .line 71
    iget-wide v3, p0, Landroidx/mediarouter/app/o;->M:J

    .line 72
    .line 73
    sub-long/2addr v1, v3

    .line 74
    iget-wide v3, p0, Landroidx/mediarouter/app/o;->L:J

    .line 75
    .line 76
    cmp-long v1, v1, v3

    .line 77
    .line 78
    if-ltz v1, :cond_3

    .line 79
    .line 80
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 81
    .line 82
    .line 83
    move-result-wide v1

    .line 84
    iput-wide v1, p0, Landroidx/mediarouter/app/o;->M:J

    .line 85
    .line 86
    iget-object v1, p0, Landroidx/mediarouter/app/o;->k:Ljava/util/ArrayList;

    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 89
    .line 90
    .line 91
    iget-object v1, p0, Landroidx/mediarouter/app/o;->k:Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Landroidx/mediarouter/app/o;->l:Landroidx/mediarouter/app/o$d;

    .line 97
    .line 98
    invoke-virtual {p0}, Landroidx/mediarouter/app/o$d;->w()V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_3
    iget-object v1, p0, Landroidx/mediarouter/app/o;->Q:Landroidx/mediarouter/app/o$a;

    .line 103
    .line 104
    const/4 v2, 0x1

    .line 105
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1, v2, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iget-wide v5, p0, Landroidx/mediarouter/app/o;->M:J

    .line 113
    .line 114
    add-long/2addr v5, v3

    .line 115
    invoke-virtual {v1, v0, v5, v6}, Landroid/os/Handler;->sendMessageAtTime(Landroid/os/Message;J)Z

    .line 116
    .line 117
    .line 118
    :cond_4
    :goto_2
    return-void
.end method

.method public final f(LN4/l;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/mediarouter/app/o;->j:LN4/l;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LN4/l;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iput-object p1, p0, Landroidx/mediarouter/app/o;->j:LN4/l;

    .line 12
    .line 13
    iget-boolean v0, p0, Landroidx/mediarouter/app/o;->y:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Landroidx/mediarouter/app/o;->f:LN4/m;

    .line 18
    .line 19
    iget-object v1, p0, Landroidx/mediarouter/app/o;->g:Landroidx/mediarouter/app/o$c;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LN4/m;->j(LN4/m$a;)V

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    invoke-virtual {v0, p1, v1, v2}, LN4/m;->a(LN4/l;LN4/m$a;I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-virtual {p0}, Landroidx/mediarouter/app/o;->e()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void

    .line 32
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 33
    .line 34
    const-string p1, "selector must not be null"

    .line 35
    .line 36
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p0
.end method

.method public final onAttachedToWindow()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Landroidx/mediarouter/app/o;->y:Z

    .line 6
    .line 7
    iget-object v1, p0, Landroidx/mediarouter/app/o;->j:LN4/l;

    .line 8
    .line 9
    iget-object v2, p0, Landroidx/mediarouter/app/o;->g:Landroidx/mediarouter/app/o$c;

    .line 10
    .line 11
    iget-object v3, p0, Landroidx/mediarouter/app/o;->f:LN4/m;

    .line 12
    .line 13
    invoke-virtual {v3, v1, v2, v0}, LN4/m;->a(LN4/l;LN4/m$a;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/mediarouter/app/o;->e()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lk/r;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0452

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lk/r;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Landroidx/mediarouter/app/o;->h:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1}, Landroidx/mediarouter/app/s;->h(Landroid/content/Context;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    const v1, 0x7f06037c

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const v1, 0x7f06037b

    .line 31
    .line 32
    .line 33
    :goto_0
    invoke-virtual {p1, v1}, Landroid/content/Context;->getColor(I)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 38
    .line 39
    .line 40
    new-instance p1, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Landroidx/mediarouter/app/o;->k:Ljava/util/ArrayList;

    .line 46
    .line 47
    const p1, 0x7f0a07ee

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p1}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Landroid/widget/ImageButton;

    .line 55
    .line 56
    new-instance v0, Landroidx/mediarouter/app/o$b;

    .line 57
    .line 58
    invoke-direct {v0, p0}, Landroidx/mediarouter/app/o$b;-><init>(Landroidx/mediarouter/app/o;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 62
    .line 63
    .line 64
    new-instance p1, Landroidx/mediarouter/app/o$d;

    .line 65
    .line 66
    invoke-direct {p1, p0}, Landroidx/mediarouter/app/o$d;-><init>(Landroidx/mediarouter/app/o;)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Landroidx/mediarouter/app/o;->l:Landroidx/mediarouter/app/o$d;

    .line 70
    .line 71
    const p1, 0x7f0a07f0

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, p1}, Lk/r;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 79
    .line 80
    iput-object p1, p0, Landroidx/mediarouter/app/o;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 81
    .line 82
    iget-object v0, p0, Landroidx/mediarouter/app/o;->l:Landroidx/mediarouter/app/o$d;

    .line 83
    .line 84
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, Landroidx/mediarouter/app/o;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 88
    .line 89
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 90
    .line 91
    const/4 v1, 0x1

    .line 92
    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Landroidx/mediarouter/app/o;->h:Landroid/content/Context;

    .line 99
    .line 100
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const v1, 0x7f050015

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    const/4 v2, -0x1

    .line 112
    if-nez v0, :cond_1

    .line 113
    .line 114
    move v0, v2

    .line 115
    goto :goto_1

    .line 116
    :cond_1
    invoke-static {p1}, Landroidx/mediarouter/app/n;->a(Landroid/content/Context;)I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    :goto_1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    if-nez p1, :cond_2

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_2
    const/4 v2, -0x2

    .line 132
    :goto_2
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-virtual {p0, v0, v2}, Landroid/view/Window;->setLayout(II)V

    .line 137
    .line 138
    .line 139
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/mediarouter/app/o;->y:Z

    .line 6
    .line 7
    iget-object v0, p0, Landroidx/mediarouter/app/o;->f:LN4/m;

    .line 8
    .line 9
    iget-object v1, p0, Landroidx/mediarouter/app/o;->g:Landroidx/mediarouter/app/o$c;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LN4/m;->j(LN4/m$a;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Landroidx/mediarouter/app/o;->Q:Landroidx/mediarouter/app/o$a;

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
