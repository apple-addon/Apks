.class public Lcom/auraudio/music/ui/fragment/DownloadedFragment;
.super Lcom/auraudio/music/ui/fragment/DownloadingFragment;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/DownloadedFragment$c;,
        Lcom/auraudio/music/ui/fragment/DownloadedFragment$UpdateUiReceiver;
    }
.end annotation


# instance fields
.field public k:Ljava/lang/String;

.field public l:Landroid/view/View;

.field public m:Landroid/widget/ListView;

.field public n:Lcom/auraudio/music/ui/adapters/DownloadedAdapter;

.field public o:Landroid/widget/TextView;

.field public p:Landroid/os/Handler;

.field public q:Landroid/content/Context;

.field public r:Landroid/view/View;

.field public s:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public t:Lcom/auraudio/music/ui/fragment/DownloadedFragment$UpdateUiReceiver;

.field public u:[Ljava/io/File;

.field public v:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field public w:I

.field public x:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/DownloadingFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "BCSSTRING"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->k:Ljava/lang/String;

    .line 7
    .line 8
    new-instance v0, Landroid/os/Handler;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->p:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->w:I

    .line 24
    .line 25
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->x:Z

    .line 26
    .line 27
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->v:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->q:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->x:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)Lcom/auraudio/music/ui/adapters/DownloadedAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->n:Lcom/auraudio/music/ui/adapters/DownloadedAdapter;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final F1(Ljava/lang/String;)Z
    .locals 5

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    const-string v1, ""

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_AudioFile:[Ljava/lang/String;

    .line 17
    .line 18
    array-length v2, v1

    .line 19
    const/4 v3, 0x0

    .line 20
    :goto_0
    if-ge v3, v2, :cond_1

    .line 21
    .line 22
    aget-object v4, v1, v3

    .line 23
    .line 24
    invoke-virtual {p1, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    return p1

    .line 32
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return v0
.end method

.method public G1()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->q:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {v0}, Lh5/i;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ljava/io/File;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lh5/d;->getAllPathFromSd()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x0

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->u:[Ljava/io/File;

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->u:[Ljava/io/File;

    .line 41
    .line 42
    array-length v4, v2

    .line 43
    if-ge v1, v4, :cond_1

    .line 44
    .line 45
    aget-object v2, v2, v1

    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-interface {v0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-nez v2, :cond_0

    .line 56
    .line 57
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->u:[Ljava/io/File;

    .line 58
    .line 59
    aget-object v2, v2, v1

    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    const-string v4, "HIBY_EXTENSION"

    .line 66
    .line 67
    invoke-virtual {v2, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-nez v2, :cond_0

    .line 72
    .line 73
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->u:[Ljava/io/File;

    .line 74
    .line 75
    aget-object v2, v2, v1

    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/io/File;->isFile()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_0

    .line 82
    .line 83
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->u:[Ljava/io/File;

    .line 84
    .line 85
    aget-object v2, v2, v1

    .line 86
    .line 87
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->F1(Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_0

    .line 96
    .line 97
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 98
    .line 99
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->u:[Ljava/io/File;

    .line 100
    .line 101
    aget-object v4, v4, v1

    .line 102
    .line 103
    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 120
    .line 121
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 122
    .line 123
    .line 124
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 125
    .line 126
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 130
    .line 131
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_2

    .line 136
    .line 137
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->o:Landroid/widget/TextView;

    .line 138
    .line 139
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->o:Landroid/widget/TextView;

    .line 144
    .line 145
    const/4 v1, 0x4

    .line 146
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 147
    .line 148
    .line 149
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->n:Lcom/auraudio/music/ui/adapters/DownloadedAdapter;

    .line 150
    .line 151
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 152
    .line 153
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/util/List;)V

    .line 154
    .line 155
    .line 156
    return-void
.end method

.method public final H1()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lh5/g;->n:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "ADD_TO_PLAYLIST_FINISH"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lcom/auraudio/music/ui/fragment/DownloadedFragment$UpdateUiReceiver;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/DownloadedFragment$UpdateUiReceiver;-><init>(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->t:Lcom/auraudio/music/ui/fragment/DownloadedFragment$UpdateUiReceiver;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->q:Landroid/content/Context;

    .line 24
    .line 25
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->t:Lcom/auraudio/music/ui/fragment/DownloadedFragment$UpdateUiReceiver;

    .line 30
    .line 31
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const p2, 0x7f0d0125

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->l:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->q:Landroid/content/Context;

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->l:Landroid/view/View;

    .line 18
    .line 19
    const p2, 0x7f0a00fa

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->r:Landroid/view/View;

    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->l:Landroid/view/View;

    .line 29
    .line 30
    const p2, 0x7f0a04a4

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroid/widget/ListView;

    .line 38
    .line 39
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->m:Landroid/widget/ListView;

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->l:Landroid/view/View;

    .line 42
    .line 43
    const p2, 0x7f0a04ad

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Landroid/widget/TextView;

    .line 51
    .line 52
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->o:Landroid/widget/TextView;

    .line 53
    .line 54
    new-instance p1, Lcom/auraudio/music/ui/adapters/DownloadedAdapter;

    .line 55
    .line 56
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-direct {p1, p2, p0}, Lcom/auraudio/music/ui/adapters/DownloadedAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/ui/fragment/DownloadedFragment;)V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->n:Lcom/auraudio/music/ui/adapters/DownloadedAdapter;

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getCurPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->v:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->n:Lcom/auraudio/music/ui/adapters/DownloadedAdapter;

    .line 72
    .line 73
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->r:Landroid/view/View;

    .line 74
    .line 75
    const/4 v0, 0x3

    .line 76
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setFootView(Landroid/view/View;I)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->m:Landroid/widget/ListView;

    .line 80
    .line 81
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->n:Lcom/auraudio/music/ui/adapters/DownloadedAdapter;

    .line 82
    .line 83
    invoke-virtual {p1, p2}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->m:Landroid/widget/ListView;

    .line 87
    .line 88
    invoke-virtual {p1, p0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->m:Landroid/widget/ListView;

    .line 92
    .line 93
    new-instance p2, Lcom/auraudio/music/ui/fragment/DownloadedFragment$c;

    .line 94
    .line 95
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/ui/fragment/DownloadedFragment$c;-><init>(Lcom/auraudio/music/ui/fragment/DownloadedFragment;Lcom/auraudio/music/ui/fragment/DownloadedFragment$a;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->G1()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->H1()V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->l:Landroid/view/View;

    .line 108
    .line 109
    return-object p1
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->t:Lcom/auraudio/music/ui/fragment/DownloadedFragment$UpdateUiReceiver;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->q:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->t:Lcom/auraudio/music/ui/fragment/DownloadedFragment$UpdateUiReceiver;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->n:Lcom/auraudio/music/ui/adapters/DownloadedAdapter;

    .line 2
    .line 3
    iget-boolean p2, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 4
    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->size()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-le p1, p3, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->n:Lcom/auraudio/music/ui/adapters/DownloadedAdapter;

    .line 18
    .line 19
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 20
    .line 21
    invoke-virtual {p1, p3}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->n:Lcom/auraudio/music/ui/adapters/DownloadedAdapter;

    .line 26
    .line 27
    invoke-virtual {p2, p3, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkboxOnclick(IZ)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void

    .line 31
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 32
    .line 33
    invoke-virtual {p0, p1, p3}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->z1(Ljava/util/List;I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final z1(Ljava/util/List;I)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;I)V"
        }
    .end annotation

    .line 1
    const-string v0, "/"

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->v:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 12
    .line 13
    if-eqz p1, :cond_d

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-gt v1, p2, :cond_0

    .line 20
    .line 21
    goto/16 :goto_6

    .line 22
    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Ljava/io/File;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Ljava/io/File;

    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    new-instance v4, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v5, "5"

    .line 50
    .line 51
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    new-instance v5, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    iput-boolean v1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->x:Z

    .line 79
    .line 80
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->v:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 81
    .line 82
    const/4 v5, 0x0

    .line 83
    const/4 v6, 0x1

    .line 84
    if-eqz v4, :cond_2

    .line 85
    .line 86
    sget-boolean v7, Lcom/auraudio/music/tools/Recorder;->Playlist_update:Z

    .line 87
    .line 88
    if-nez v7, :cond_2

    .line 89
    .line 90
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    iget v7, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->w:I

    .line 95
    .line 96
    if-eq v4, v7, :cond_1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_1
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->v:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 100
    .line 101
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-nez v4, :cond_3

    .line 110
    .line 111
    invoke-static {v2, v3, v5, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    iput-object v2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->v:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 116
    .line 117
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    iput v2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->w:I

    .line 122
    .line 123
    iput-boolean v6, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->x:Z

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_2
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->setPlaylistNotUpdate()V

    .line 127
    .line 128
    .line 129
    invoke-static {v2, v3, v5, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    iput-object v2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->v:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 134
    .line 135
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    iput v2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->w:I

    .line 140
    .line 141
    iput-boolean v6, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->x:Z

    .line 142
    .line 143
    :cond_3
    :goto_1
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    check-cast p1, Ljava/io/File;

    .line 148
    .line 149
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-virtual {v2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-static {v2}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    if-eqz v2, :cond_c

    .line 162
    .line 163
    const-string v3, "cue"

    .line 164
    .line 165
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    const-string v4, "m3u8"

    .line 170
    .line 171
    const-string v5, "m3u"

    .line 172
    .line 173
    if-nez v3, :cond_4

    .line 174
    .line 175
    const-string v3, "iso"

    .line 176
    .line 177
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 178
    .line 179
    .line 180
    move-result v3

    .line 181
    if-nez v3, :cond_4

    .line 182
    .line 183
    invoke-virtual {v2, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    if-nez v3, :cond_4

    .line 188
    .line 189
    invoke-virtual {v2, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    if-eqz v3, :cond_c

    .line 194
    .line 195
    :cond_4
    new-instance v3, LP6/A;

    .line 196
    .line 197
    iget-object v7, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->q:Landroid/content/Context;

    .line 198
    .line 199
    const v8, 0x7f140154

    .line 200
    .line 201
    .line 202
    invoke-direct {v3, v7, v8, v6}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v3, v6}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 206
    .line 207
    .line 208
    const/4 v7, 0x6

    .line 209
    invoke-virtual {v3, v7}, LP6/A;->O(I)V

    .line 210
    .line 211
    .line 212
    const v7, 0x7f0d00e4

    .line 213
    .line 214
    .line 215
    invoke-virtual {v3, v7}, LP6/A;->o(I)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v3}, LP6/A;->s()Landroid/view/View;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    const v8, 0x7f0a0258

    .line 223
    .line 224
    .line 225
    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 226
    .line 227
    .line 228
    move-result-object v7

    .line 229
    check-cast v7, Landroid/widget/ListView;

    .line 230
    .line 231
    iget-object v8, v3, LP6/A;->c:Landroid/widget/TextView;

    .line 232
    .line 233
    iget-object v9, v3, LP6/A;->f:Landroid/widget/TextView;

    .line 234
    .line 235
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v10

    .line 239
    invoke-virtual {v9, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 240
    .line 241
    .line 242
    new-instance v9, Lcom/auraudio/music/ui/fragment/DownloadedFragment$a;

    .line 243
    .line 244
    invoke-direct {v9, p0, v3}, Lcom/auraudio/music/ui/fragment/DownloadedFragment$a;-><init>(Lcom/auraudio/music/ui/fragment/DownloadedFragment;LP6/A;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v8, v9}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 248
    .line 249
    .line 250
    new-instance v8, Ljava/util/ArrayList;

    .line 251
    .line 252
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v2, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 256
    .line 257
    .line 258
    move-result v5

    .line 259
    if-nez v5, :cond_7

    .line 260
    .line 261
    invoke-virtual {v2, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 262
    .line 263
    .line 264
    move-result v2

    .line 265
    if-eqz v2, :cond_5

    .line 266
    .line 267
    goto :goto_3

    .line 268
    :cond_5
    invoke-interface {v8}, Ljava/util/List;->clear()V

    .line 269
    .line 270
    .line 271
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->v:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 272
    .line 273
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioListByOriginalIndex(I)Ljava/util/List;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    if-eqz p1, :cond_b

    .line 278
    .line 279
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    :cond_6
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_b

    .line 288
    .line 289
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 294
    .line 295
    if-eqz v0, :cond_6

    .line 296
    .line 297
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 298
    .line 299
    invoke-interface {v8, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    goto :goto_2

    .line 303
    :cond_7
    :goto_3
    :try_start_0
    invoke-interface {v8}, Ljava/util/List;->clear()V

    .line 304
    .line 305
    .line 306
    new-instance v2, Ljava/io/FileInputStream;

    .line 307
    .line 308
    invoke-direct {v2, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 309
    .line 310
    .line 311
    new-instance v4, Ljava/io/BufferedReader;

    .line 312
    .line 313
    new-instance v5, Ljava/io/InputStreamReader;

    .line 314
    .line 315
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v9

    .line 319
    invoke-static {v9}, Lcom/auraudio/music/smartplayer/utils/Util;->converfile(Ljava/lang/String;)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v9

    .line 323
    invoke-direct {v5, v2, v9}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    invoke-direct {v4, v5}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 327
    .line 328
    .line 329
    :cond_8
    :goto_4
    invoke-virtual {v4}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    if-eqz v2, :cond_b

    .line 334
    .line 335
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v5

    .line 339
    const-string v9, "#"

    .line 340
    .line 341
    invoke-virtual {v5, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 342
    .line 343
    .line 344
    move-result v5

    .line 345
    if-nez v5, :cond_8

    .line 346
    .line 347
    invoke-virtual {v2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 348
    .line 349
    .line 350
    move-result v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 351
    const-string v9, "\\."

    .line 352
    .line 353
    if-eqz v5, :cond_9

    .line 354
    .line 355
    :try_start_1
    invoke-virtual {v2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v2

    .line 359
    array-length v5, v2

    .line 360
    sub-int/2addr v5, v6

    .line 361
    aget-object v2, v2, v5

    .line 362
    .line 363
    invoke-virtual {v2, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    aget-object v2, v2, v1

    .line 368
    .line 369
    invoke-interface {v8, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    goto :goto_4

    .line 373
    :cond_9
    invoke-virtual {p1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    const-string v5, "."

    .line 377
    .line 378
    invoke-virtual {v2, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 379
    .line 380
    .line 381
    move-result v5

    .line 382
    if-eqz v5, :cond_a

    .line 383
    .line 384
    invoke-virtual {v2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    array-length v5, v2

    .line 389
    sub-int/2addr v5, v6

    .line 390
    aget-object v2, v2, v5

    .line 391
    .line 392
    invoke-virtual {v2, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v2

    .line 396
    aget-object v2, v2, v1

    .line 397
    .line 398
    goto :goto_5

    .line 399
    :cond_a
    invoke-virtual {v2, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    aget-object v2, v2, v1

    .line 404
    .line 405
    :goto_5
    invoke-interface {v8, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 406
    .line 407
    .line 408
    goto :goto_4

    .line 409
    :catch_0
    :cond_b
    new-instance p1, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 410
    .line 411
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->q:Landroid/content/Context;

    .line 412
    .line 413
    invoke-direct {p1, v0, v8}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {v7, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 417
    .line 418
    .line 419
    new-instance p1, Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;

    .line 420
    .line 421
    invoke-direct {p1, p0, p2, v3}, Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;-><init>(Lcom/auraudio/music/ui/fragment/DownloadedFragment;ILP6/A;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v7, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v3}, LP6/A;->show()V

    .line 428
    .line 429
    .line 430
    goto :goto_6

    .line 431
    :cond_c
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->v:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 432
    .line 433
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->originalIndex2RealIndex(I)I

    .line 434
    .line 435
    .line 436
    move-result p1

    .line 437
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->q:Landroid/content/Context;

    .line 438
    .line 439
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->x:Z

    .line 440
    .line 441
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->v:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 442
    .line 443
    invoke-static {p2, v0, v1, v2, p1}, Lcom/auraudio/music/tools/Util;->checkInfo_Player_Playlist(Landroid/content/Context;ZZLcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z

    .line 444
    .line 445
    .line 446
    move-result p2

    .line 447
    if-nez p2, :cond_d

    .line 448
    .line 449
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 450
    .line 451
    .line 452
    move-result-object p2

    .line 453
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->v:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 454
    .line 455
    invoke-virtual {p2, v0, p1, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->playRealIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;II)Z

    .line 456
    .line 457
    .line 458
    :cond_d
    :goto_6
    return-void
.end method
