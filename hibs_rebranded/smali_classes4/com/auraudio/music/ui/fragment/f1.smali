.class public Lcom/auraudio/music/ui/fragment/f1;
.super Lcom/auraudio/music/ui/fragment/g1;
.source "SourceFile"


# instance fields
.field public C:Z

.field public D:Z

.field public t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

.field public u:LR6/a;

.field public v:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

.field public w:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

.field public x:I

.field public y:Z

.field public z:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/g1;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/fragment/f1;->x:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/f1;->y:Z

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    iput v1, p0, Lcom/auraudio/music/ui/fragment/f1;->z:I

    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/f1;->C:Z

    .line 14
    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/f1;->D:Z

    .line 16
    .line 17
    return-void
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/f1;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/f1;->F1(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private E1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/f1;->t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/f1;->C1(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)LR6/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/f1;->u:LR6/a;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/f1;->t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setFloatViewManager(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/f1;->t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/f1;->u:LR6/a;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/f1;->t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 22
    .line 23
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/f1;->D:Z

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDragEnabled(Z)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lcom/auraudio/music/ui/fragment/f1$a;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/f1$a;-><init>(Lcom/auraudio/music/ui/fragment/f1;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/f1;->w:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 34
    .line 35
    new-instance v0, Lcom/auraudio/music/ui/fragment/f1$b;

    .line 36
    .line 37
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/f1$b;-><init>(Lcom/auraudio/music/ui/fragment/f1;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/f1;->v:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/f1;->t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/f1;->w:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDropListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/f1;->t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 50
    .line 51
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/f1;->v:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setRemoveListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/f1;->t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 57
    .line 58
    new-instance v1, Lcom/auraudio/music/ui/fragment/f1$c;

    .line 59
    .line 60
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/f1$c;-><init>(Lcom/auraudio/music/ui/fragment/f1;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method


# virtual methods
.method public C1(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)LR6/a;
    .locals 1

    .line 1
    new-instance v0, LR6/a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LR6/a;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a005d

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, LR6/a;->r(I)V

    .line 10
    .line 11
    .line 12
    const p1, 0x7f0a02aa

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, LR6/a;->q(I)V

    .line 16
    .line 17
    .line 18
    iget-boolean p1, p0, Lcom/auraudio/music/ui/fragment/f1;->y:Z

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LR6/a;->v(Z)V

    .line 21
    .line 22
    .line 23
    iget-boolean p1, p0, Lcom/auraudio/music/ui/fragment/f1;->C:Z

    .line 24
    .line 25
    invoke-virtual {v0, p1}, LR6/a;->x(Z)V

    .line 26
    .line 27
    .line 28
    iget p1, p0, Lcom/auraudio/music/ui/fragment/f1;->x:I

    .line 29
    .line 30
    invoke-virtual {v0, p1}, LR6/a;->s(I)V

    .line 31
    .line 32
    .line 33
    iget p1, p0, Lcom/auraudio/music/ui/fragment/f1;->z:I

    .line 34
    .line 35
    invoke-virtual {v0, p1}, LR6/a;->w(I)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

.method public final F1(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 13
    .line 14
    new-instance v3, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v4, "  --  "

    .line 23
    .line 24
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    add-int/lit8 v0, v0, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const p3, 0x7f0d0279

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/f1;->t1(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/g1;->u1()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/g1;->z1()V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->a:Landroid/view/View;

    .line 21
    .line 22
    return-object p1
.end method

.method public t1(Landroid/view/View;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const v0, 0x7f0a0564

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/f1;->t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 14
    .line 15
    const v0, 0x7f0a001b

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/ProgressBar;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->f:Landroid/widget/ProgressBar;

    .line 25
    .line 26
    const v0, 0x7f0a039f

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->j:Landroid/widget/RelativeLayout;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    const v0, 0x7f0a00d2

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Landroid/widget/ImageView;

    .line 49
    .line 50
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->h:Landroid/widget/ImageView;

    .line 51
    .line 52
    const v0, 0x7f0a0991

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Landroid/widget/TextView;

    .line 60
    .line 61
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->b:Landroid/widget/TextView;

    .line 62
    .line 63
    const v0, 0x7f0a0992

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Landroid/widget/TextView;

    .line 71
    .line 72
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->c:Landroid/widget/TextView;

    .line 73
    .line 74
    const v0, 0x7f0a00fa

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->m:Landroid/view/View;

    .line 82
    .line 83
    const v0, 0x7f0a07bb

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Lcom/auraudio/music/sortlistview/SideBar;

    .line 91
    .line 92
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->n:Lcom/auraudio/music/sortlistview/SideBar;

    .line 93
    .line 94
    invoke-virtual {p1, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->n:Lcom/auraudio/music/sortlistview/SideBar;

    .line 98
    .line 99
    invoke-virtual {p1, v1}, Landroid/view/View;->setClickable(Z)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->n:Lcom/auraudio/music/sortlistview/SideBar;

    .line 103
    .line 104
    const/4 v0, 0x4

    .line 105
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 109
    .line 110
    if-eqz p1, :cond_1

    .line 111
    .line 112
    const/4 v0, 0x0

    .line 113
    invoke-virtual {p1, v0, v0, v0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    new-instance v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 118
    .line 119
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/g1;->o:Landroid/app/Activity;

    .line 120
    .line 121
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 122
    .line 123
    invoke-direct {v0, v1, p1, v2, p0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;-><init>(Landroid/app/Activity;Landroid/database/Cursor;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/ui/fragment/g1;)V

    .line 124
    .line 125
    .line 126
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 127
    .line 128
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/f1;->t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 129
    .line 130
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 131
    .line 132
    .line 133
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/f1;->t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 134
    .line 135
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 136
    .line 137
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 138
    .line 139
    .line 140
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 141
    .line 142
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->k:Ljava/lang/String;

    .line 143
    .line 144
    iget v1, p0, Lcom/auraudio/music/ui/fragment/g1;->l:I

    .line 145
    .line 146
    sget-boolean v2, Lcom/auraudio/music/ui/fragment/g1;->s:Z

    .line 147
    .line 148
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/auraudio/music/ui/fragment/g1;->x1(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/lang/String;IZ)V

    .line 149
    .line 150
    .line 151
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/f1;->E1()V

    .line 152
    .line 153
    .line 154
    return-void
.end method
