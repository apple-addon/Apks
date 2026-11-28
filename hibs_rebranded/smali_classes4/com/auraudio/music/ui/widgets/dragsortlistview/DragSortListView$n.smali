.class public Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;
.super Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$p;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "n"
.end annotation


# instance fields
.field public j:F

.field public k:F

.field public l:F

.field public m:I

.field public n:I

.field public o:I

.field public p:I

.field public q:I

.field public final synthetic r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;FI)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$p;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;FI)V

    .line 4
    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->m:I

    .line 8
    .line 9
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->n:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public b()V
    .locals 6

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->m:I

    .line 3
    .line 4
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->n:I

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 7
    .line 8
    invoke-static {v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->o:I

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->p:I

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 23
    .line 24
    invoke-static {v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->J(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->q:I

    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-static {v1, v2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->d(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;I)I

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 37
    .line 38
    invoke-static {v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->F(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)Landroid/graphics/Point;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget v1, v1, Landroid/graphics/Point;->x:I

    .line 43
    .line 44
    int-to-float v1, v1

    .line 45
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->j:F

    .line 46
    .line 47
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 48
    .line 49
    invoke-static {v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->i(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_3

    .line 54
    .line 55
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    int-to-float v1, v1

    .line 62
    const/high16 v3, 0x40000000    # 2.0f

    .line 63
    .line 64
    mul-float v1, v1, v3

    .line 65
    .line 66
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 67
    .line 68
    invoke-static {v4}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)F

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    const/4 v5, 0x0

    .line 73
    cmpl-float v4, v4, v5

    .line 74
    .line 75
    if-nez v4, :cond_1

    .line 76
    .line 77
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 78
    .line 79
    iget v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->j:F

    .line 80
    .line 81
    cmpg-float v4, v4, v5

    .line 82
    .line 83
    if-gez v4, :cond_0

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    const/4 v0, 0x1

    .line 87
    :goto_0
    int-to-float v0, v0

    .line 88
    mul-float v0, v0, v1

    .line 89
    .line 90
    invoke-static {v3, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;F)F

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_1
    mul-float v1, v1, v3

    .line 95
    .line 96
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 97
    .line 98
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)F

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    cmpg-float v0, v0, v5

    .line 103
    .line 104
    if-gez v0, :cond_2

    .line 105
    .line 106
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 107
    .line 108
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)F

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    neg-float v2, v1

    .line 113
    cmpl-float v0, v0, v2

    .line 114
    .line 115
    if-lez v0, :cond_2

    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 118
    .line 119
    invoke-static {v0, v2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;F)F

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 124
    .line 125
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)F

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    cmpl-float v0, v0, v5

    .line 130
    .line 131
    if-lez v0, :cond_4

    .line 132
    .line 133
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 134
    .line 135
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)F

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    cmpg-float v0, v0, v1

    .line 140
    .line 141
    if-gez v0, :cond_4

    .line 142
    .line 143
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 144
    .line 145
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;F)F

    .line 146
    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 150
    .line 151
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V

    .line 152
    .line 153
    .line 154
    :cond_4
    :goto_1
    return-void
.end method

.method public c()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->o(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(FF)V
    .locals 9

    .line 1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 2
    .line 3
    sub-float/2addr p1, p2

    .line 4
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 11
    .line 12
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->o:I

    .line 13
    .line 14
    sub-int/2addr v1, p2

    .line 15
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->i(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, -0x1

    .line 26
    const/4 v3, 0x1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide v4

    .line 33
    iget-wide v6, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$p;->a:J

    .line 34
    .line 35
    sub-long/2addr v4, v6

    .line 36
    long-to-float v1, v4

    .line 37
    const/high16 v4, 0x447a0000    # 1000.0f

    .line 38
    .line 39
    div-float/2addr v1, v4

    .line 40
    const/4 v4, 0x0

    .line 41
    cmpl-float v5, v1, v4

    .line 42
    .line 43
    if-nez v5, :cond_0

    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    iget-object v5, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 47
    .line 48
    invoke-static {v5}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)F

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    mul-float v5, v5, v1

    .line 53
    .line 54
    iget-object v6, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 55
    .line 56
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    iget-object v7, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 61
    .line 62
    invoke-static {v7}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)F

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    cmpl-float v4, v8, v4

    .line 67
    .line 68
    if-lez v4, :cond_1

    .line 69
    .line 70
    const/4 v4, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    const/4 v4, -0x1

    .line 73
    :goto_0
    int-to-float v4, v4

    .line 74
    mul-float v4, v4, v1

    .line 75
    .line 76
    int-to-float v1, v6

    .line 77
    mul-float v4, v4, v1

    .line 78
    .line 79
    invoke-static {v7, v4}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->l(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;F)F

    .line 80
    .line 81
    .line 82
    iget v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->j:F

    .line 83
    .line 84
    add-float/2addr v4, v5

    .line 85
    iput v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->j:F

    .line 86
    .line 87
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 88
    .line 89
    invoke-static {v4}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->F(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)Landroid/graphics/Point;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    iget v5, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->j:F

    .line 94
    .line 95
    float-to-int v7, v5

    .line 96
    iput v7, v4, Landroid/graphics/Point;->x:I

    .line 97
    .line 98
    cmpg-float v1, v5, v1

    .line 99
    .line 100
    if-gez v1, :cond_2

    .line 101
    .line 102
    neg-int v1, v6

    .line 103
    int-to-float v1, v1

    .line 104
    cmpl-float v1, v5, v1

    .line 105
    .line 106
    if-lez v1, :cond_2

    .line 107
    .line 108
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 109
    .line 110
    .line 111
    move-result-wide p1

    .line 112
    iput-wide p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$p;->a:J

    .line 113
    .line 114
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 115
    .line 116
    invoke-static {p1, v3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->H(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;Z)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_2
    const/4 v1, 0x0

    .line 121
    if-eqz v0, :cond_4

    .line 122
    .line 123
    iget v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->m:I

    .line 124
    .line 125
    if-ne v4, v2, :cond_3

    .line 126
    .line 127
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 128
    .line 129
    iget v5, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->o:I

    .line 130
    .line 131
    invoke-static {v4, v5, v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->n(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;ILandroid/view/View;Z)I

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    iput v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->m:I

    .line 136
    .line 137
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    iget v5, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->m:I

    .line 142
    .line 143
    sub-int/2addr v4, v5

    .line 144
    int-to-float v4, v4

    .line 145
    iput v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->k:F

    .line 146
    .line 147
    :cond_3
    iget v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->k:F

    .line 148
    .line 149
    mul-float v4, v4, p1

    .line 150
    .line 151
    float-to-int v4, v4

    .line 152
    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    iget v6, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->m:I

    .line 161
    .line 162
    add-int/2addr v6, v4

    .line 163
    iput v6, v5, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 164
    .line 165
    invoke-virtual {v0, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 166
    .line 167
    .line 168
    :cond_4
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->p:I

    .line 169
    .line 170
    iget v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->o:I

    .line 171
    .line 172
    if-eq v0, v4, :cond_6

    .line 173
    .line 174
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 175
    .line 176
    sub-int/2addr v0, p2

    .line 177
    invoke-virtual {v4, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    if-eqz p2, :cond_6

    .line 182
    .line 183
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->n:I

    .line 184
    .line 185
    if-ne v0, v2, :cond_5

    .line 186
    .line 187
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 188
    .line 189
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->p:I

    .line 190
    .line 191
    invoke-static {v0, v2, p2, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->n(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;ILandroid/view/View;Z)I

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->n:I

    .line 196
    .line 197
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->n:I

    .line 202
    .line 203
    sub-int/2addr v0, v1

    .line 204
    int-to-float v0, v0

    .line 205
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->l:F

    .line 206
    .line 207
    :cond_5
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->l:F

    .line 208
    .line 209
    mul-float p1, p1, v0

    .line 210
    .line 211
    float-to-int p1, p1

    .line 212
    invoke-static {p1, v3}, Ljava/lang/Math;->max(II)I

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;->n:I

    .line 221
    .line 222
    add-int/2addr v1, p1

    .line 223
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 224
    .line 225
    invoke-virtual {p2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 226
    .line 227
    .line 228
    :cond_6
    return-void
.end method
