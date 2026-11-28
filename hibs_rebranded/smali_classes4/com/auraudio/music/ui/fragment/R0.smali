.class public Lcom/auraudio/music/ui/fragment/R0;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/R0$l;,
        Lcom/auraudio/music/ui/fragment/R0$j;,
        Lcom/auraudio/music/ui/fragment/R0$k;,
        Lcom/auraudio/music/ui/fragment/R0$i;
    }
.end annotation


# static fields
.field public static M:I = 0x0

.field public static O:I = 0x0

.field public static Q:Z = true

.field public static T:Ljava/lang/String; = "/"

.field public static X:Ljava/lang/String;


# instance fields
.field public final C:Z

.field public D:Z

.field public E:Ljava/io/FilenameFilter;

.field public H:Landroid/content/IntentFilter;

.field public I:Lcom/auraudio/music/ui/fragment/R0$l;

.field public K:Z

.field public L:Landroid/app/Activity;

.field public a:Landroid/view/View;

.field public b:Landroid/widget/ListView;

.field public c:Landroid/widget/ProgressBar;

.field public d:Lcom/auraudio/music/ui/adapters/FileAdapter;

.field public e:Landroid/view/View;

.field public f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public h:Lcom/auraudio/music/tools/FileExplorer;

.field public i:Lcom/auraudio/music/tools/FileExplorer;

.field public j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public k:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "LH4/p;",
            ">;"
        }
    .end annotation
.end field

.field public l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field public m:I

.field public n:Landroid/widget/RelativeLayout;

.field public o:Landroid/widget/TextView;

.field public p:Landroid/widget/TextView;

.field public q:Landroid/widget/ImageView;

.field public r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public s:J

.field public t:J

.field public u:F

.field public v:F

.field public w:F

.field public x:F

.field public y:Z

.field public z:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->f:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->k:Ljava/util/HashMap;

    .line 17
    .line 18
    const/4 v0, -0x1

    .line 19
    iput v0, p0, Lcom/auraudio/music/ui/fragment/R0;->m:I

    .line 20
    .line 21
    new-instance v0, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->r:Ljava/util/List;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/R0;->y:Z

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    iput-boolean v1, p0, Lcom/auraudio/music/ui/fragment/R0;->C:Z

    .line 33
    .line 34
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/R0;->D:Z

    .line 35
    .line 36
    new-instance v0, Lcom/auraudio/music/ui/fragment/R0$a;

    .line 37
    .line 38
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/R0$a;-><init>(Lcom/auraudio/music/ui/fragment/R0;)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->E:Ljava/io/FilenameFilter;

    .line 42
    .line 43
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object p0
.end method

.method private A2()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x5

    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/Recorder;->set_which_menu_option(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/R0;->K:Z

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R0;->B2()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 34
    .line 35
    new-instance v2, Lcom/auraudio/music/ui/fragment/R0$d;

    .line 36
    .line 37
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/fragment/R0$d;-><init>(Lcom/auraudio/music/ui/fragment/R0;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v2}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->o:Landroid/widget/TextView;

    .line 44
    .line 45
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 46
    .line 47
    invoke-virtual {v2}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 56
    .line 57
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 58
    .line 59
    if-nez v0, :cond_1

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/R0;->p2()V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 65
    .line 66
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 67
    .line 68
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_1
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 80
    .line 81
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 82
    .line 83
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 84
    .line 85
    const-string v2, ""

    .line 86
    .line 87
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_2

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_2
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 95
    .line 96
    const-string v2, "else"

    .line 97
    .line 98
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/R0;->p2()V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 106
    .line 107
    iget-object v2, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 108
    .line 109
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;)V

    .line 112
    .line 113
    .line 114
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 115
    .line 116
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 117
    .line 118
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 119
    .line 120
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 121
    .line 122
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 123
    .line 124
    invoke-virtual {v0, v2}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 128
    .line 129
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0;->e:Landroid/view/View;

    .line 130
    .line 131
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setFootView(Landroid/view/View;)V

    .line 132
    .line 133
    .line 134
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R0;->F2()V

    .line 135
    .line 136
    .line 137
    :cond_4
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 138
    .line 139
    new-instance v2, Lcom/auraudio/music/ui/fragment/R0$j;

    .line 140
    .line 141
    invoke-direct {v2, p0, v1}, Lcom/auraudio/music/ui/fragment/R0$j;-><init>(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/ui/fragment/R0$a;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v2}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 145
    .line 146
    .line 147
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 148
    .line 149
    new-instance v2, Lcom/auraudio/music/ui/fragment/R0$k;

    .line 150
    .line 151
    invoke-direct {v2, p0, v1}, Lcom/auraudio/music/ui/fragment/R0$k;-><init>(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/ui/fragment/R0$a;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0, v2}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 158
    .line 159
    new-instance v2, Lcom/auraudio/music/ui/fragment/R0$i;

    .line 160
    .line 161
    invoke-direct {v2, p0, v1}, Lcom/auraudio/music/ui/fragment/R0$i;-><init>(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/ui/fragment/R0$a;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0, v2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 165
    .line 166
    .line 167
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->q:Landroid/widget/ImageView;

    .line 168
    .line 169
    new-instance v1, Lcom/auraudio/music/ui/fragment/R0$e;

    .line 170
    .line 171
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/R0$e;-><init>(Lcom/auraudio/music/ui/fragment/R0;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 175
    .line 176
    .line 177
    return-void
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object p1
.end method

.method private B2()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/FileTools;->getRecorderFilePath(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-lez v1, :cond_1

    .line 19
    .line 20
    const-string v1, "/"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 29
    .line 30
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/FileTools;->getstate(Landroid/content/Context;Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 37
    .line 38
    invoke-static {v1}, Lcom/auraudio/music/tools/FileTools;->initSDcardList(Landroid/content/Context;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->f:Ljava/util/List;

    .line 43
    .line 44
    sput-boolean v2, Lcom/auraudio/music/ui/fragment/N0;->C1:Z

    .line 45
    .line 46
    sput-boolean v2, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 47
    .line 48
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->q:Landroid/widget/ImageView;

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 58
    .line 59
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/R0;->E:Ljava/io/FilenameFilter;

    .line 60
    .line 61
    invoke-virtual {v1, v0, v3, v2}, Lcom/auraudio/music/tools/FileExplorer;->setFileExplorer(Ljava/lang/String;Ljava/io/FilenameFilter;Z)V

    .line 62
    .line 63
    .line 64
    const/4 v0, 0x1

    .line 65
    return v0

    .line 66
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R0;->x2()V

    .line 67
    .line 68
    .line 69
    return v2

    .line 70
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R0;->x2()V

    .line 71
    .line 72
    .line 73
    return v2
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/R0;Ljava/util/List;)Ljava/io/File;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/R0;->u2(Ljava/util/List;)Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/R0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/R0;->m:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic F1(Lcom/auraudio/music/ui/fragment/R0;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/R0;->m:I

    .line 2
    .line 3
    return p1
.end method

.method private F2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 4
    .line 5
    const-string v1, "/"

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 18
    .line 19
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 31
    .line 32
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 33
    .line 34
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 35
    .line 36
    sput-object v0, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->o:Landroid/widget/TextView;

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->q:Landroid/widget/ImageView;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :goto_0
    sput-object v1, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->o:Landroid/widget/TextView;

    .line 53
    .line 54
    const-string v1, "/storage"

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->q:Landroid/widget/ImageView;

    .line 60
    .line 61
    const/4 v1, 0x4

    .line 62
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    :goto_1
    return-void
.end method

.method public static synthetic G1(Lcom/auraudio/music/ui/fragment/R0;Ljava/lang/String;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/R0;->G2(Ljava/lang/String;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private G2(Ljava/lang/String;Ljava/util/List;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string p2, "null"

    .line 2
    .line 3
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R0;->t2()Ljava/io/File;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_7

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    goto/16 :goto_1

    .line 26
    .line 27
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 28
    .line 29
    if-eqz v1, :cond_7

    .line 30
    .line 31
    sget-boolean v2, Lcom/auraudio/music/tools/Recorder;->Playlist_update:Z

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    goto/16 :goto_1

    .line 36
    .line 37
    :cond_1
    const/4 v2, 0x0

    .line 38
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    new-instance v3, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-nez v1, :cond_2

    .line 60
    .line 61
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    if-eqz v1, :cond_3

    .line 68
    .line 69
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 70
    .line 71
    invoke-interface {v1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    check-cast p2, Ljava/lang/String;

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    iget-object p2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 79
    .line 80
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    .line 81
    .line 82
    if-eqz v1, :cond_3

    .line 83
    .line 84
    move-object v3, v1

    .line 85
    :cond_3
    :goto_0
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    iget-boolean v4, p0, Lcom/auraudio/music/ui/fragment/R0;->K:Z

    .line 94
    .line 95
    const/4 v5, 0x1

    .line 96
    const/4 v6, 0x0

    .line 97
    if-nez v4, :cond_5

    .line 98
    .line 99
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    invoke-virtual {v4}, Lcom/auraudio/music/tools/FileExplorer;->getFileList()Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    iget-object v7, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 108
    .line 109
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    invoke-static {v8}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    if-nez v7, :cond_4

    .line 126
    .line 127
    iget v7, p0, Lcom/auraudio/music/ui/fragment/R0;->m:I

    .line 128
    .line 129
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 130
    .line 131
    .line 132
    move-result v8

    .line 133
    if-eq v7, v8, :cond_4

    .line 134
    .line 135
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    if-nez p2, :cond_4

    .line 140
    .line 141
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result p2

    .line 145
    if-eqz p2, :cond_8

    .line 146
    .line 147
    :cond_4
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    invoke-static {p2}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-static {p2, p1, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 160
    .line 161
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    iput p1, p0, Lcom/auraudio/music/ui/fragment/R0;->m:I

    .line 166
    .line 167
    iput-boolean v5, p0, Lcom/auraudio/music/ui/fragment/R0;->D:Z

    .line 168
    .line 169
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 170
    .line 171
    invoke-virtual {v2, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 172
    .line 173
    .line 174
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 175
    .line 176
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/R0;->q2(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)I

    .line 177
    .line 178
    .line 179
    move-result p2

    .line 180
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 181
    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 185
    .line 186
    iget-object v4, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->filepathss:Ljava/util/List;

    .line 187
    .line 188
    invoke-virtual {p1, v4}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getFileList(Ljava/util/List;)Ljava/util/List;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 193
    .line 194
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    invoke-static {v7}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v7

    .line 206
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v4

    .line 210
    if-nez v4, :cond_6

    .line 211
    .line 212
    iget v4, p0, Lcom/auraudio/music/ui/fragment/R0;->m:I

    .line 213
    .line 214
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 215
    .line 216
    .line 217
    move-result v7

    .line 218
    if-eq v4, v7, :cond_6

    .line 219
    .line 220
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result p2

    .line 224
    if-nez p2, :cond_6

    .line 225
    .line 226
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result p2

    .line 230
    if-eqz p2, :cond_8

    .line 231
    .line 232
    :cond_6
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p2

    .line 236
    invoke-static {p2}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p2

    .line 240
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 241
    .line 242
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 243
    .line 244
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 245
    .line 246
    invoke-static {p2, v0, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 247
    .line 248
    .line 249
    move-result-object p2

    .line 250
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 251
    .line 252
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 253
    .line 254
    .line 255
    move-result p1

    .line 256
    iput p1, p0, Lcom/auraudio/music/ui/fragment/R0;->m:I

    .line 257
    .line 258
    iput-boolean v5, p0, Lcom/auraudio/music/ui/fragment/R0;->D:Z

    .line 259
    .line 260
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 261
    .line 262
    invoke-virtual {v2, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 263
    .line 264
    .line 265
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 266
    .line 267
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/R0;->q2(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)I

    .line 268
    .line 269
    .line 270
    move-result p2

    .line 271
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 272
    .line 273
    .line 274
    goto :goto_2

    .line 275
    :cond_7
    :goto_1
    return-void

    .line 276
    :catch_0
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 277
    .line 278
    const-string p2, "error : update playlist "

    .line 279
    .line 280
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    :cond_8
    :goto_2
    return-void
.end method

.method public static synthetic H1(Lcom/auraudio/music/ui/fragment/R0;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/R0;->r:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method private H2(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-direct {p0, p2}, Lcom/auraudio/music/ui/fragment/R0;->r2(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "/"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_12

    .line 34
    .line 35
    const-string v1, "null"

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    goto/16 :goto_8

    .line 44
    .line 45
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R0;->t2()Ljava/io/File;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_12

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    if-nez v3, :cond_2

    .line 56
    .line 57
    goto/16 :goto_8

    .line 58
    .line 59
    :cond_2
    iget-boolean v3, p0, Lcom/auraudio/music/ui/fragment/R0;->K:Z

    .line 60
    .line 61
    if-nez v3, :cond_3

    .line 62
    .line 63
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 67
    .line 68
    iget-object v3, v3, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 69
    .line 70
    :goto_0
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 71
    .line 72
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 77
    .line 78
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getCurrentPositionOrigIndex()I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    invoke-virtual {v1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-virtual {v6, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    if-eqz v6, :cond_7

    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p3

    .line 96
    invoke-static {p3}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p3

    .line 100
    const/4 v1, 0x0

    .line 101
    invoke-static {p3, p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 106
    .line 107
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    iput p1, p0, Lcom/auraudio/music/ui/fragment/R0;->m:I

    .line 112
    .line 113
    const/4 p1, 0x0

    .line 114
    const/4 p3, 0x0

    .line 115
    :goto_1
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-ge p1, v1, :cond_6

    .line 120
    .line 121
    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    check-cast v1, Ljava/io/File;

    .line 126
    .line 127
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 128
    .line 129
    .line 130
    move-result v6

    .line 131
    if-eqz v6, :cond_4

    .line 132
    .line 133
    add-int/lit8 p3, p3, 0x1

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_4
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v6

    .line 144
    if-eqz v6, :cond_5

    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 147
    .line 148
    .line 149
    move-result-wide v6

    .line 150
    new-instance v1, Ljava/io/File;

    .line 151
    .line 152
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 156
    .line 157
    .line 158
    move-result-wide v8

    .line 159
    cmp-long v1, v6, v8

    .line 160
    .line 161
    if-nez v1, :cond_5

    .line 162
    .line 163
    move v2, p1

    .line 164
    goto :goto_3

    .line 165
    :cond_5
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_6
    :goto_3
    sub-int/2addr v2, p3

    .line 169
    sub-int/2addr v4, v5

    .line 170
    add-int/2addr v2, v4

    .line 171
    if-eqz p2, :cond_12

    .line 172
    .line 173
    if-ltz v2, :cond_12

    .line 174
    .line 175
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 176
    .line 177
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 178
    .line 179
    .line 180
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 185
    .line 186
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 187
    .line 188
    .line 189
    goto/16 :goto_8

    .line 190
    .line 191
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 192
    .line 193
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getSelectedPositionmap()Ljava/util/Map;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    new-instance p2, Ljava/util/ArrayList;

    .line 198
    .line 199
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 200
    .line 201
    .line 202
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 203
    .line 204
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getCopyDatas()Ljava/util/List;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-nez v1, :cond_8

    .line 213
    .line 214
    return-void

    .line 215
    :cond_8
    invoke-direct {p0, v0, p3}, Lcom/auraudio/music/ui/fragment/R0;->v2(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    if-nez v3, :cond_9

    .line 224
    .line 225
    return-void

    .line 226
    :cond_9
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    check-cast v3, Ljava/io/File;

    .line 231
    .line 232
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    if-eqz v3, :cond_12

    .line 237
    .line 238
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    iput-object v3, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 247
    .line 248
    const/4 v3, 0x0

    .line 249
    const/4 v5, 0x0

    .line 250
    :goto_4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 251
    .line 252
    .line 253
    move-result v6

    .line 254
    if-ge v3, v6, :cond_b

    .line 255
    .line 256
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v6

    .line 260
    check-cast v6, Ljava/io/File;

    .line 261
    .line 262
    invoke-virtual {v6}, Ljava/io/File;->isDirectory()Z

    .line 263
    .line 264
    .line 265
    move-result v6

    .line 266
    if-eqz v6, :cond_a

    .line 267
    .line 268
    add-int/lit8 v5, v5, 0x1

    .line 269
    .line 270
    :cond_a
    add-int/lit8 v3, v3, 0x1

    .line 271
    .line 272
    goto :goto_4

    .line 273
    :cond_b
    const/4 v1, 0x0

    .line 274
    :goto_5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 275
    .line 276
    .line 277
    move-result v3

    .line 278
    if-ge v1, v3, :cond_e

    .line 279
    .line 280
    new-instance v3, Ljava/lang/StringBuilder;

    .line 281
    .line 282
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    const-string v6, ""

    .line 289
    .line 290
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    invoke-interface {p1, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    move-result v3

    .line 301
    if-eqz v3, :cond_d

    .line 302
    .line 303
    new-instance v3, Ljava/lang/StringBuilder;

    .line 304
    .line 305
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    const-string v7, "b"

    .line 312
    .line 313
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v3

    .line 320
    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    check-cast v3, Ljava/lang/Boolean;

    .line 325
    .line 326
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 327
    .line 328
    .line 329
    move-result v3

    .line 330
    if-eqz v3, :cond_c

    .line 331
    .line 332
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 333
    .line 334
    .line 335
    move-result-object v3

    .line 336
    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    invoke-interface {p3, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v3

    .line 344
    if-eqz v3, :cond_c

    .line 345
    .line 346
    new-instance v3, Ljava/lang/StringBuilder;

    .line 347
    .line 348
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    invoke-interface {p2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    goto :goto_6

    .line 365
    :cond_c
    add-int/lit8 v5, v5, 0x1

    .line 366
    .line 367
    :cond_d
    :goto_6
    add-int/lit8 v1, v1, 0x1

    .line 368
    .line 369
    goto :goto_5

    .line 370
    :cond_e
    const/4 p1, 0x0

    .line 371
    const/4 p3, 0x0

    .line 372
    :goto_7
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    if-ge v2, v0, :cond_10

    .line 377
    .line 378
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    check-cast v0, Ljava/lang/String;

    .line 383
    .line 384
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 385
    .line 386
    .line 387
    move-result v0

    .line 388
    sub-int/2addr v0, v5

    .line 389
    sub-int/2addr v0, p3

    .line 390
    if-nez p1, :cond_f

    .line 391
    .line 392
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    check-cast v1, Ljava/lang/String;

    .line 397
    .line 398
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 399
    .line 400
    .line 401
    move-result v1

    .line 402
    sub-int/2addr v1, v5

    .line 403
    if-le v1, v4, :cond_f

    .line 404
    .line 405
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 406
    .line 407
    sub-int v1, v4, p3

    .line 408
    .line 409
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 410
    .line 411
    .line 412
    const/4 p1, 0x1

    .line 413
    :cond_f
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 414
    .line 415
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 416
    .line 417
    .line 418
    add-int/lit8 p3, p3, 0x1

    .line 419
    .line 420
    add-int/lit8 v2, v2, 0x1

    .line 421
    .line 422
    goto :goto_7

    .line 423
    :cond_10
    if-nez p1, :cond_11

    .line 424
    .line 425
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 426
    .line 427
    sub-int/2addr v4, p3

    .line 428
    invoke-virtual {p1, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 429
    .line 430
    .line 431
    :cond_11
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 432
    .line 433
    .line 434
    move-result-object p1

    .line 435
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 436
    .line 437
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 438
    .line 439
    .line 440
    :cond_12
    :goto_8
    return-void
.end method

.method public static synthetic M1(Lcom/auraudio/music/ui/fragment/R0;Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/R0;->s2(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic N1(Lcom/auraudio/music/ui/fragment/R0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R0;->A2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic O1(Lcom/auraudio/music/ui/fragment/R0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/fragment/R0;->s:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic P1(Lcom/auraudio/music/ui/fragment/R0;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/R0;->s:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic Q1(Lcom/auraudio/music/ui/fragment/R0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/R0;->u:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic S1(Lcom/auraudio/music/ui/fragment/R0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/R0;->u:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic T1(Lcom/auraudio/music/ui/fragment/R0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/R0;->v:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic U1(Lcom/auraudio/music/ui/fragment/R0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/R0;->v:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic V1(Lcom/auraudio/music/ui/fragment/R0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/fragment/R0;->y:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic W1(Lcom/auraudio/music/ui/fragment/R0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/R0;->y:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic X1(Lcom/auraudio/music/ui/fragment/R0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/fragment/R0;->t:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic Z1(Lcom/auraudio/music/ui/fragment/R0;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/R0;->t:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic a2(Lcom/auraudio/music/ui/fragment/R0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/R0;->w:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic b2(Lcom/auraudio/music/ui/fragment/R0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/R0;->w:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic c2(Lcom/auraudio/music/ui/fragment/R0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/R0;->x:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic e2(Lcom/auraudio/music/ui/fragment/R0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/R0;->x:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic f2(Lcom/auraudio/music/ui/fragment/R0;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/R0;->H2(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g2(Lcom/auraudio/music/ui/fragment/R0;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/R0;->c:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h2(Lcom/auraudio/music/ui/fragment/R0;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/R0;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i2(Lcom/auraudio/music/ui/fragment/R0;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic j2(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/tools/FileExplorer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/R0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k2(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/tools/FileExplorer;)Lcom/auraudio/music/tools/FileExplorer;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic l2(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/tools/FileExplorer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/R0;->i:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic m2(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/tools/FileExplorer;)Lcom/auraudio/music/tools/FileExplorer;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->i:Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic n2(Lcom/auraudio/music/ui/fragment/R0;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method private o2()Z
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/R0;->K:Z

    .line 2
    .line 3
    const-string v1, "/storage/emulated"

    .line 4
    .line 5
    const-string v2, "/storage"

    .line 6
    .line 7
    const-string v3, "/sdcard"

    .line 8
    .line 9
    const-string v4, "/"

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x1

    .line 13
    if-eqz v0, :cond_5

    .line 14
    .line 15
    sget-object v0, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    return v5

    .line 24
    :cond_0
    sget-boolean v0, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 25
    .line 26
    if-nez v0, :cond_4

    .line 27
    .line 28
    sget-object v0, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    new-instance v0, Ljava/io/File;

    .line 38
    .line 39
    sget-object v2, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 40
    .line 41
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance v0, Ljava/io/File;

    .line 45
    .line 46
    sget-object v2, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-nez v0, :cond_2

    .line 56
    .line 57
    return v6

    .line 58
    :cond_2
    new-instance v0, Ljava/io/File;

    .line 59
    .line 60
    sget-object v2, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 61
    .line 62
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_3

    .line 74
    .line 75
    return v6

    .line 76
    :cond_3
    new-instance v0, Ljava/io/File;

    .line 77
    .line 78
    sget-object v2, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 79
    .line 80
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_b

    .line 92
    .line 93
    :cond_4
    :goto_0
    return v6

    .line 94
    :cond_5
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 95
    .line 96
    .line 97
    sget-object v0, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_6

    .line 108
    .line 109
    return v5

    .line 110
    :cond_6
    sget-boolean v0, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 111
    .line 112
    if-nez v0, :cond_c

    .line 113
    .line 114
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 115
    .line 116
    .line 117
    sget-object v0, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 118
    .line 119
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_7

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_7
    new-instance v0, Ljava/io/File;

    .line 131
    .line 132
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 133
    .line 134
    .line 135
    sget-object v2, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 136
    .line 137
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    if-nez v2, :cond_8

    .line 149
    .line 150
    return v6

    .line 151
    :cond_8
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    if-eqz v2, :cond_9

    .line 160
    .line 161
    return v6

    .line 162
    :cond_9
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-eqz v2, :cond_a

    .line 171
    .line 172
    return v6

    .line 173
    :cond_a
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    if-eqz v0, :cond_b

    .line 182
    .line 183
    return v6

    .line 184
    :cond_b
    return v5

    .line 185
    :cond_c
    :goto_1
    return v6
.end method

.method private q2(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)I
    .locals 9

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz p1, :cond_7

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    goto/16 :goto_3

    .line 25
    .line 26
    :cond_0
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    if-eqz v1, :cond_2

    .line 34
    .line 35
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 36
    .line 37
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/lang/String;

    .line 42
    .line 43
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 44
    .line 45
    invoke-virtual {v1, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Ljava/lang/String;

    .line 50
    .line 51
    move-object v8, v1

    .line 52
    move-object v1, v0

    .line 53
    move-object v0, v8

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const-string v1, ""

    .line 56
    .line 57
    move-object v0, v1

    .line 58
    :goto_0
    const/4 v3, 0x0

    .line 59
    :goto_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-ge v3, v4, :cond_7

    .line 64
    .line 65
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    if-nez v4, :cond_3

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    sget-object v6, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 77
    .line 78
    invoke-interface {v4, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    check-cast v6, Ljava/lang/String;

    .line 83
    .line 84
    if-eqz v5, :cond_5

    .line 85
    .line 86
    const-string v7, "cue"

    .line 87
    .line 88
    invoke-virtual {v5, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    if-nez v7, :cond_4

    .line 93
    .line 94
    const-string v7, "iso"

    .line 95
    .line 96
    invoke-virtual {v5, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-eqz v5, :cond_5

    .line 101
    .line 102
    :cond_4
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 103
    .line 104
    invoke-interface {v4, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    check-cast v4, Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    if-eqz v4, :cond_6

    .line 115
    .line 116
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    if-eqz v4, :cond_6

    .line 121
    .line 122
    return v3

    .line 123
    :cond_5
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    if-eqz v4, :cond_6

    .line 128
    .line 129
    return v3

    .line 130
    :cond_6
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_7
    :goto_3
    return v2
.end method

.method private r2(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 13
    .line 14
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/lang/String;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string p1, "null"

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 25
    .line 26
    :goto_0
    return-object p1
.end method

.method public static synthetic s1(Lcom/auraudio/music/ui/fragment/R0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/fragment/R0;->K:Z

    .line 2
    .line 3
    return p0
.end method

.method private s2(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "\\\\"

    .line 2
    .line 3
    const-string v1, "/"

    .line 4
    .line 5
    invoke-virtual {p2, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x0

    .line 14
    const-string v3, "\\."

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p2, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    array-length p2, p1

    .line 23
    add-int/lit8 p2, p2, -0x1

    .line 24
    .line 25
    aget-object p1, p1, p2

    .line 26
    .line 27
    invoke-virtual {p1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    aget-object p1, p1, v2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    sget-object p1, Ljava/io/File;->separator:Ljava/lang/String;

    .line 38
    .line 39
    const-string p1, "."

    .line 40
    .line 41
    invoke-virtual {p2, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    invoke-virtual {p2, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    array-length p2, p1

    .line 52
    add-int/lit8 p2, p2, -0x1

    .line 53
    .line 54
    aget-object p1, p1, p2

    .line 55
    .line 56
    invoke-virtual {p1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    aget-object p1, p1, v2

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    invoke-virtual {p2, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    array-length p2, p1

    .line 68
    add-int/lit8 p2, p2, -0x1

    .line 69
    .line 70
    aget-object p1, p1, p2

    .line 71
    .line 72
    invoke-virtual {p1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    aget-object p1, p1, v2

    .line 77
    .line 78
    :goto_0
    return-object p1
.end method

.method public static synthetic t1(Lcom/auraudio/music/ui/fragment/R0;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->z:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method private t2()Ljava/io/File;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/R0;->K:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/fragment/R0;->u2(Ljava/util/List;)Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 15
    .line 16
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/fragment/R0;->u2(Ljava/util/List;)Ljava/io/File;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    return-object v0
.end method

.method public static synthetic u1(Lcom/auraudio/music/ui/fragment/R0;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R0;->o2()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private u2(Ljava/util/List;)Ljava/io/File;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)",
            "Ljava/io/File;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/io/File;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    :goto_0
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_2

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-ge v2, v1, :cond_1

    .line 32
    .line 33
    add-int/lit8 v1, v2, 0x1

    .line 34
    .line 35
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/io/File;

    .line 40
    .line 41
    move-object v4, v2

    .line 42
    move v2, v1

    .line 43
    move-object v1, v4

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move-object v1, v0

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    return-object v1

    .line 48
    :cond_3
    :goto_1
    return-object v0
.end method

.method private v2(Ljava/util/List;Ljava/util/List;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/io/File;

    .line 21
    .line 22
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    const/4 v1, 0x0

    .line 28
    :goto_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-ge v1, v2, :cond_3

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    :goto_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-ge v2, v3, :cond_2

    .line 40
    .line 41
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/lang/String;

    .line 46
    .line 47
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Ljava/io/File;

    .line 52
    .line 53
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_1

    .line 62
    .line 63
    invoke-interface {v0, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    return-object v0
.end method

.method public static synthetic w1(Lcom/auraudio/music/ui/fragment/R0;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/R0;->q:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method private w2(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/ui/fragment/R0$h;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/R0$h;-><init>(Lcom/auraudio/music/ui/fragment/R0;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic x1(Lcom/auraudio/music/ui/fragment/R0;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/R0;->o:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method private x2()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->E:Ljava/io/FilenameFilter;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/FileExplorer;->setFileNameFilter(Ljava/io/FilenameFilter;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 13
    .line 14
    .line 15
    new-instance v0, Ljava/io/File;

    .line 16
    .line 17
    const-string v1, "/"

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/auraudio/music/tools/FileExplorer;->mCurrentDirectory:Ljava/io/File;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->f:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    sput v0, Lcom/auraudio/music/ui/fragment/R0;->M:I

    .line 31
    .line 32
    sput v0, Lcom/auraudio/music/ui/fragment/R0;->O:I

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->q:Landroid/widget/ImageView;

    .line 35
    .line 36
    const/16 v1, 0x8

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    sput-boolean v0, Lcom/auraudio/music/ui/fragment/N0;->C1:Z

    .line 43
    .line 44
    sput-boolean v0, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 47
    .line 48
    invoke-static {v0}, Lcom/auraudio/music/tools/FileTools;->initSDcardList(Landroid/content/Context;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->f:Ljava/util/List;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 57
    .line 58
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/util/List;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->o:Landroid/widget/TextView;

    .line 62
    .line 63
    const-string v1, "/storage"

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/R0;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/R0;->k:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method private y2(Landroid/view/View;)V
    .locals 2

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->c:Landroid/widget/ProgressBar;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->n:Landroid/widget/RelativeLayout;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->q:Landroid/widget/ImageView;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    const v0, 0x7f0a0991

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/TextView;

    .line 63
    .line 64
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->o:Landroid/widget/TextView;

    .line 65
    .line 66
    sget-object v1, Landroid/text/TextUtils$TruncateAt;->START:Landroid/text/TextUtils$TruncateAt;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 69
    .line 70
    .line 71
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/R0;->w2(Landroid/view/View;)V

    .line 72
    .line 73
    .line 74
    const v0, 0x7f0a0992

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Landroid/widget/TextView;

    .line 82
    .line 83
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->p:Landroid/widget/TextView;

    .line 84
    .line 85
    const/16 v1, 0x8

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 88
    .line 89
    .line 90
    const v0, 0x7f0a00fa

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->e:Landroid/view/View;

    .line 98
    .line 99
    const v0, 0x7f0a07bb

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    const/4 v0, 0x4

    .line 107
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 108
    .line 109
    .line 110
    new-instance p1, Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 113
    .line 114
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 115
    .line 116
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;-><init>(Landroid/content/Context;Landroid/widget/ListView;)V

    .line 117
    .line 118
    .line 119
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 120
    .line 121
    const/4 v0, 0x1

    .line 122
    iput-boolean v0, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->isEsMode:Z

    .line 123
    .line 124
    new-instance v0, Lcom/auraudio/music/ui/fragment/R0$c;

    .line 125
    .line 126
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/R0$c;-><init>(Lcom/auraudio/music/ui/fragment/R0;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setUpdatePlaylistListener(Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;)V

    .line 130
    .line 131
    .line 132
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 133
    .line 134
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getCurPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 139
    .line 140
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 141
    .line 142
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->e:Landroid/view/View;

    .line 143
    .line 144
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setFootView(Landroid/view/View;)V

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 148
    .line 149
    if-eqz p1, :cond_1

    .line 150
    .line 151
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 152
    .line 153
    invoke-virtual {v0, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 154
    .line 155
    .line 156
    :cond_1
    return-void
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/R0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R0;->F2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private z2(Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->f:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_2

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/io/File;

    .line 26
    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_2
    return v1
.end method


# virtual methods
.method public C2()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/auraudio/music/tools/Recorder;->Playlist_update:Z

    .line 3
    .line 4
    return-void
.end method

.method public D2()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 3
    .line 4
    return-void
.end method

.method public E2()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/R0;->K:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_4

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->cancelSelect()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 12
    .line 13
    iget-boolean v2, v0, Lcom/auraudio/music/tools/FileExplorer;->LOADING_END:Z

    .line 14
    .line 15
    if-eqz v2, :cond_5

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/fragment/R0;->z2(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R0;->x2()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 32
    .line 33
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Lcom/auraudio/music/tools/FileExplorer;->back(Landroid/content/Context;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const/16 v3, 0x8

    .line 40
    .line 41
    const/4 v4, 0x1

    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0;->c:Landroid/widget/ProgressBar;

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 50
    .line 51
    new-instance v2, Lcom/auraudio/music/ui/fragment/R0$g;

    .line 52
    .line 53
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/ui/fragment/R0$g;-><init>(Lcom/auraudio/music/ui/fragment/R0;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->f:Ljava/util/List;

    .line 60
    .line 61
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-le v0, v4, :cond_1

    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sget-object v1, Lcom/auraudio/music/ui/fragment/R0;->T:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_2

    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->q:Landroid/widget/ImageView;

    .line 90
    .line 91
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 92
    .line 93
    .line 94
    sput-boolean v4, Lcom/auraudio/music/ui/fragment/N0;->C1:Z

    .line 95
    .line 96
    sput-boolean v4, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 100
    .line 101
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v0}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    sget-object v1, Lcom/auraudio/music/ui/fragment/R0;->T:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_2

    .line 120
    .line 121
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->q:Landroid/widget/ImageView;

    .line 122
    .line 123
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 124
    .line 125
    .line 126
    sput-boolean v4, Lcom/auraudio/music/ui/fragment/N0;->C1:Z

    .line 127
    .line 128
    sput-boolean v4, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 129
    .line 130
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->o:Landroid/widget/TextView;

    .line 131
    .line 132
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 133
    .line 134
    invoke-virtual {v1}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->q:Landroid/widget/ImageView;

    .line 143
    .line 144
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 145
    .line 146
    .line 147
    sput-boolean v4, Lcom/auraudio/music/ui/fragment/N0;->C1:Z

    .line 148
    .line 149
    sput-boolean v4, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 150
    .line 151
    sput v1, Lcom/auraudio/music/ui/fragment/R0;->M:I

    .line 152
    .line 153
    sput v1, Lcom/auraudio/music/ui/fragment/R0;->O:I

    .line 154
    .line 155
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 156
    .line 157
    check-cast v0, Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 158
    .line 159
    if-eqz v0, :cond_5

    .line 160
    .line 161
    iget-object v0, v0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 162
    .line 163
    sget v1, Lcom/auraudio/music/Activity/MainMusicActivity;->v:I

    .line 164
    .line 165
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 170
    .line 171
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->myFile_onkeyback()Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    sput-boolean v0, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 176
    .line 177
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R0;->F2()V

    .line 178
    .line 179
    .line 180
    sget-boolean v0, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 181
    .line 182
    if-eqz v0, :cond_5

    .line 183
    .line 184
    sput v1, Lcom/auraudio/music/ui/fragment/R0;->M:I

    .line 185
    .line 186
    sput v1, Lcom/auraudio/music/ui/fragment/R0;->O:I

    .line 187
    .line 188
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 189
    .line 190
    check-cast v0, Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 191
    .line 192
    if-eqz v0, :cond_5

    .line 193
    .line 194
    iget-object v0, v0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 195
    .line 196
    sget v1, Lcom/auraudio/music/Activity/MainMusicActivity;->v:I

    .line 197
    .line 198
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 199
    .line 200
    .line 201
    :cond_5
    :goto_1
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Landroid/content/IntentFilter;

    .line 5
    .line 6
    invoke-direct {p1}, Landroid/content/IntentFilter;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->H:Landroid/content/IntentFilter;

    .line 10
    .line 11
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/NameString;->Scan_appoint:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Lcom/auraudio/music/ui/fragment/R0$l;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/fragment/R0$l;-><init>(Lcom/auraudio/music/ui/fragment/R0;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->I:Lcom/auraudio/music/ui/fragment/R0$l;

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-static {p1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->I:Lcom/auraudio/music/ui/fragment/R0$l;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->H:Landroid/content/IntentFilter;

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 34
    .line 35
    .line 36
    new-instance p1, Lcom/auraudio/music/ui/fragment/R0$b;

    .line 37
    .line 38
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/fragment/R0$b;-><init>(Lcom/auraudio/music/ui/fragment/R0;)V

    .line 39
    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->getInstance(Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;)Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;

    .line 42
    .line 43
    .line 44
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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/R0;->y2(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R0;->A2()V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0;->a:Landroid/view/View;

    .line 18
    .line 19
    return-object p1
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->I:Lcom/auraudio/music/ui/fragment/R0$l;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/R0;->K:Z

    .line 18
    .line 19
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

.method public final p2()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/R0;->K:Z

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/tools/FileTools;->getRecorderFilePath(Landroid/content/Context;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const-string v4, "PATH"

    .line 30
    .line 31
    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/R0;->L:Landroid/app/Activity;

    .line 32
    .line 33
    invoke-virtual {v2, v4, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getSringArraySharedPreference(Ljava/lang/String;Landroid/content/Context;)[Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-lez v4, :cond_0

    .line 44
    .line 45
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 46
    .line 47
    new-instance v2, Lcom/auraudio/music/ui/fragment/R0$f;

    .line 48
    .line 49
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/fragment/R0$f;-><init>(Lcom/auraudio/music/ui/fragment/R0;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    aget-object v0, v2, v3

    .line 57
    .line 58
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_1

    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata([Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 71
    .line 72
    const-string v2, "/"

    .line 73
    .line 74
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 87
    .line 88
    invoke-virtual {v2, v0, v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;)V

    .line 89
    .line 90
    .line 91
    :goto_0
    return-void
.end method
