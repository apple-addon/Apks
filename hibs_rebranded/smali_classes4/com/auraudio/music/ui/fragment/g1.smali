.class public Lcom/auraudio/music/ui/fragment/g1;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/g1$e;
    }
.end annotation


# static fields
.field public static s:Z = false


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/widget/TextView;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/ListView;

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LF6/e;",
            ">;"
        }
    .end annotation
.end field

.field public f:Landroid/widget/ProgressBar;

.field public g:Lcom/auraudio/music/sortlistview/a;

.field public h:Landroid/widget/ImageView;

.field public i:Lcom/auraudio/music/ui/fragment/N0;

.field public j:Landroid/widget/RelativeLayout;

.field public k:Ljava/lang/String;

.field public l:I

.field public m:Landroid/view/View;

.field public n:Lcom/auraudio/music/sortlistview/SideBar;

.field public o:Landroid/app/Activity;

.field public p:Landroid/os/Handler;

.field public q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

.field public r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/fragment/g1;->l:I

    .line 6
    .line 7
    new-instance v0, Landroid/os/Handler;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->p:Landroid/os/Handler;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public A1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/auraudio/music/ui/fragment/g1;->l:I

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->p:Landroid/os/Handler;

    .line 8
    .line 9
    new-instance v0, Lcom/auraudio/music/ui/fragment/g1$d;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/g1$d;-><init>(Lcom/auraudio/music/ui/fragment/g1;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->o:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const p3, 0x7f0d007c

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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/g1;->t1(Landroid/view/View;)V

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

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onDestroyView()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->removePlayStateListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->addPlayStateListener()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->o:Landroid/app/Activity;

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/ui/fragment/g1$a;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/g1$a;-><init>(Lcom/auraudio/music/ui/fragment/g1;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onStart()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/sortlistview/a;->O()Lcom/auraudio/music/sortlistview/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->g:Lcom/auraudio/music/sortlistview/a;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/g1;->a:Landroid/view/View;

    .line 11
    .line 12
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/g1;->d:Landroid/widget/ListView;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/sortlistview/a;->V(Landroid/view/View;Landroid/widget/ListView;Landroid/os/Handler;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public s1(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->e:Ljava/util/List;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->getCount()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-ge v1, v2, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-le v2, v1, :cond_0

    .line 26
    .line 27
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/g1;->e:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, LF6/e;

    .line 34
    .line 35
    invoke-virtual {v2}, LF6/e;->e()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-ne v2, p1, :cond_0

    .line 48
    .line 49
    return v1

    .line 50
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 p1, -0x1

    .line 54
    return p1
.end method

.method public setUserVisibleHint(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->setUserVisibleHint(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/g1;->w1()V

    .line 5
    .line 6
    .line 7
    return-void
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
    check-cast v0, Landroid/widget/ListView;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->d:Landroid/widget/ListView;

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
    const/16 v1, 0x8

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    const v0, 0x7f0a039f

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->j:Landroid/widget/RelativeLayout;

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    const v0, 0x7f0a00d2

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Landroid/widget/ImageView;

    .line 54
    .line 55
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->h:Landroid/widget/ImageView;

    .line 56
    .line 57
    const v0, 0x7f0a0991

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Landroid/widget/TextView;

    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->b:Landroid/widget/TextView;

    .line 67
    .line 68
    const v0, 0x7f0a0992

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Landroid/widget/TextView;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->c:Landroid/widget/TextView;

    .line 78
    .line 79
    const v0, 0x7f0a00fa

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->m:Landroid/view/View;

    .line 87
    .line 88
    const v0, 0x7f0a07bb

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, Lcom/auraudio/music/sortlistview/SideBar;

    .line 96
    .line 97
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->n:Lcom/auraudio/music/sortlistview/SideBar;

    .line 98
    .line 99
    invoke-virtual {p1, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->n:Lcom/auraudio/music/sortlistview/SideBar;

    .line 103
    .line 104
    invoke-virtual {p1, v1}, Landroid/view/View;->setClickable(Z)V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->n:Lcom/auraudio/music/sortlistview/SideBar;

    .line 108
    .line 109
    const/4 v0, 0x4

    .line 110
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 111
    .line 112
    .line 113
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 114
    .line 115
    if-eqz p1, :cond_1

    .line 116
    .line 117
    const/4 v0, 0x0

    .line 118
    invoke-virtual {p1, v0, v0, v0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    new-instance v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 123
    .line 124
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/g1;->o:Landroid/app/Activity;

    .line 125
    .line 126
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 127
    .line 128
    invoke-direct {v0, v1, p1, v2, p0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;-><init>(Landroid/app/Activity;Landroid/database/Cursor;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/ui/fragment/g1;)V

    .line 129
    .line 130
    .line 131
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 132
    .line 133
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->d:Landroid/widget/ListView;

    .line 134
    .line 135
    invoke-virtual {p1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 136
    .line 137
    .line 138
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->d:Landroid/widget/ListView;

    .line 139
    .line 140
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 141
    .line 142
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 143
    .line 144
    .line 145
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->d:Landroid/widget/ListView;

    .line 146
    .line 147
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 148
    .line 149
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 150
    .line 151
    .line 152
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 153
    .line 154
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->k:Ljava/lang/String;

    .line 155
    .line 156
    iget v1, p0, Lcom/auraudio/music/ui/fragment/g1;->l:I

    .line 157
    .line 158
    sget-boolean v2, Lcom/auraudio/music/ui/fragment/g1;->s:Z

    .line 159
    .line 160
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/auraudio/music/ui/fragment/g1;->x1(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/lang/String;IZ)V

    .line 161
    .line 162
    .line 163
    :cond_1
    return-void
.end method

.method public u1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->h:Landroid/widget/ImageView;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/ui/fragment/g1$b;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/g1$b;-><init>(Lcom/auraudio/music/ui/fragment/g1;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public w1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, v0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mShowCheckBox:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->cancelSelect()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->cancelDialog()V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public x1(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/lang/String;IZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->updateData(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->resumeGetItems()V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/ui/fragment/g1$c;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/g1$c;-><init>(Lcom/auraudio/music/ui/fragment/g1;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setSizeChangeCallBack(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;)V

    .line 21
    .line 22
    .line 23
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/g1;->k:Ljava/lang/String;

    .line 24
    .line 25
    iput p3, p0, Lcom/auraudio/music/ui/fragment/g1;->l:I

    .line 26
    .line 27
    sput-boolean p4, Lcom/auraudio/music/ui/fragment/g1;->s:Z

    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->b:Landroid/widget/TextView;

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/g1;->c:Landroid/widget/TextView;

    .line 34
    .line 35
    if-eqz p3, :cond_1

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->c:Landroid/widget/TextView;

    .line 41
    .line 42
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/g1;->o:Landroid/app/Activity;

    .line 43
    .line 44
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    iget p3, p0, Lcom/auraudio/music/ui/fragment/g1;->l:I

    .line 49
    .line 50
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    const/4 p4, 0x1

    .line 55
    new-array p4, p4, [Ljava/lang/Object;

    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    aput-object p3, p4, v0

    .line 59
    .line 60
    const p3, 0x7f1306e6

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, p3, p4}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    return-void
.end method

.method public y1(Lcom/auraudio/music/ui/fragment/N0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/g1;->i:Lcom/auraudio/music/ui/fragment/N0;

    .line 2
    .line 3
    return-void
.end method

.method public z1()V
    .locals 0

    .line 1
    return-void
.end method
