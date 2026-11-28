.class public Lcom/auraudio/music/ui/fragment/S0;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"

# interfaces
.implements Lt5/x$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/S0$j;,
        Lcom/auraudio/music/ui/fragment/S0$h;,
        Lcom/auraudio/music/ui/fragment/S0$i;
    }
.end annotation


# static fields
.field public static L:I = 0x0

.field public static M:I = 0x0

.field public static O:Z = false

.field public static Q:Ljava/lang/String; = "/"

.field public static T:Ljava/lang/String;


# instance fields
.field public C:Z

.field public D:Landroid/content/IntentFilter;

.field public E:Lcom/auraudio/music/ui/fragment/S0$j;

.field public H:Z

.field public I:Landroid/app/Activity;

.field public K:Lt5/x;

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

.field public m:Landroid/widget/RelativeLayout;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/TextView;

.field public p:Landroid/widget/ImageView;

.field public q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public r:J

.field public s:J

.field public t:F

.field public u:F

.field public v:F

.field public w:F

.field public x:Z

.field public y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public final z:Z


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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->f:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->k:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->q:Ljava/util/List;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/S0;->x:Z

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    iput-boolean v1, p0, Lcom/auraudio/music/ui/fragment/S0;->z:Z

    .line 30
    .line 31
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/S0;->C:Z

    .line 32
    .line 33
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/S0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/S0;->t:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/S0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/S0;->t:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/S0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/S0;->u:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/S0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/S0;->u:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic F1(Lcom/auraudio/music/ui/fragment/S0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/fragment/S0;->x:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic G1(Lcom/auraudio/music/ui/fragment/S0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/S0;->x:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic H1(Lcom/auraudio/music/ui/fragment/S0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/fragment/S0;->s:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic M1(Lcom/auraudio/music/ui/fragment/S0;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/S0;->s:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic N1(Lcom/auraudio/music/ui/fragment/S0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/S0;->v:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic O1(Lcom/auraudio/music/ui/fragment/S0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/S0;->v:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic P1(Lcom/auraudio/music/ui/fragment/S0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/S0;->w:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic Q1(Lcom/auraudio/music/ui/fragment/S0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/S0;->w:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic S1(Lcom/auraudio/music/ui/fragment/S0;Ljava/lang/String;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/S0;->z2(Ljava/lang/String;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic T1(Lcom/auraudio/music/ui/fragment/S0;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/S0;->n:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic U1(Lcom/auraudio/music/ui/fragment/S0;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/S0;->A2(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic V1(Lcom/auraudio/music/ui/fragment/S0;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/S0;->c2(Ljava/io/File;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic W1(Lcom/auraudio/music/ui/fragment/S0;Ljava/io/File;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/S0;->e2(Ljava/io/File;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic X1(Lcom/auraudio/music/ui/fragment/S0;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/S0;->a2()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic Z1(Lcom/auraudio/music/ui/fragment/S0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object p0
.end method

.method private a2()Z
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/S0;->H:Z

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
    sget-object v0, Lcom/auraudio/music/ui/fragment/S0;->T:Ljava/lang/String;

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
    sget-boolean v0, Lcom/auraudio/music/ui/fragment/S0;->O:Z

    .line 25
    .line 26
    if-nez v0, :cond_4

    .line 27
    .line 28
    sget-object v0, Lcom/auraudio/music/ui/fragment/S0;->T:Ljava/lang/String;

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
    sget-object v2, Lcom/auraudio/music/ui/fragment/S0;->T:Ljava/lang/String;

    .line 40
    .line 41
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance v0, Ljava/io/File;

    .line 45
    .line 46
    sget-object v2, Lcom/auraudio/music/ui/fragment/S0;->T:Ljava/lang/String;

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
    sget-object v2, Lcom/auraudio/music/ui/fragment/S0;->T:Ljava/lang/String;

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
    sget-object v2, Lcom/auraudio/music/ui/fragment/S0;->T:Ljava/lang/String;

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
    sget-boolean v0, Lcom/auraudio/music/ui/fragment/S0;->O:Z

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

.method private q2(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->b:Landroid/widget/ListView;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/ui/fragment/S0$g;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/S0$g;-><init>(Lcom/auraudio/music/ui/fragment/S0;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private r2(Landroid/view/View;)V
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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->b:Landroid/widget/ListView;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->c:Landroid/widget/ProgressBar;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->m:Landroid/widget/RelativeLayout;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->p:Landroid/widget/ImageView;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->n:Landroid/widget/TextView;

    .line 65
    .line 66
    sget-object v1, Landroid/text/TextUtils$TruncateAt;->START:Landroid/text/TextUtils$TruncateAt;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 69
    .line 70
    .line 71
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/S0;->q2(Landroid/view/View;)V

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->o:Landroid/widget/TextView;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->e:Landroid/view/View;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->I:Landroid/app/Activity;

    .line 113
    .line 114
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S0;->b:Landroid/widget/ListView;

    .line 115
    .line 116
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;-><init>(Landroid/content/Context;Landroid/widget/ListView;)V

    .line 117
    .line 118
    .line 119
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 120
    .line 121
    const/4 v0, 0x1

    .line 122
    iput-boolean v0, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->isEsMode:Z

    .line 123
    .line 124
    new-instance v0, Lcom/auraudio/music/ui/fragment/S0$b;

    .line 125
    .line 126
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/S0$b;-><init>(Lcom/auraudio/music/ui/fragment/S0;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setUpdatePlaylistListener(Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;)V

    .line 130
    .line 131
    .line 132
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 133
    .line 134
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getCurPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 139
    .line 140
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 141
    .line 142
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->e:Landroid/view/View;

    .line 143
    .line 144
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setFootView(Landroid/view/View;)V

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 148
    .line 149
    if-eqz p1, :cond_1

    .line 150
    .line 151
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->b:Landroid/widget/ListView;

    .line 152
    .line 153
    invoke-virtual {v0, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 154
    .line 155
    .line 156
    :cond_1
    return-void
.end method

.method public static synthetic s1(Lcom/auraudio/music/ui/fragment/S0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/fragment/S0;->H:Z

    .line 2
    .line 3
    return p0
.end method

.method private s2(Ljava/lang/String;)Z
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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->f:Ljava/util/List;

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

.method public static synthetic t1(Lcom/auraudio/music/ui/fragment/S0;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/S0;->I:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic u1(Lcom/auraudio/music/ui/fragment/S0;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->y:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method private u2()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->h:Lcom/auraudio/music/tools/FileExplorer;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x5

    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/Recorder;->set_which_menu_option(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/S0;->I:Landroid/app/Activity;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/S0;->H:Z

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->b:Landroid/widget/ListView;

    .line 31
    .line 32
    new-instance v1, Lcom/auraudio/music/ui/fragment/S0$h;

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/ui/fragment/S0$h;-><init>(Lcom/auraudio/music/ui/fragment/S0;Lcom/auraudio/music/ui/fragment/S0$a;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->b:Landroid/widget/ListView;

    .line 42
    .line 43
    new-instance v1, Lcom/auraudio/music/ui/fragment/S0$i;

    .line 44
    .line 45
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/ui/fragment/S0$i;-><init>(Lcom/auraudio/music/ui/fragment/S0;Lcom/auraudio/music/ui/fragment/S0$a;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->b:Landroid/widget/ListView;

    .line 52
    .line 53
    new-instance v1, Lcom/auraudio/music/ui/fragment/S0$c;

    .line 54
    .line 55
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/S0$c;-><init>(Lcom/auraudio/music/ui/fragment/S0;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->p:Landroid/widget/ImageView;

    .line 62
    .line 63
    new-instance v1, Lcom/auraudio/music/ui/fragment/S0$d;

    .line 64
    .line 65
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/S0$d;-><init>(Lcom/auraudio/music/ui/fragment/S0;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method private updateDatas()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->K:Lt5/x;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/p;->updateDatas()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic w1(Lcom/auraudio/music/ui/fragment/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/S0;->u2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x1(Lcom/auraudio/music/ui/fragment/S0;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/S0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/fragment/S0;->r:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/S0;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/S0;->r:J

    .line 2
    .line 3
    return-wide p1
.end method


# virtual methods
.method public final A2(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V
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
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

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
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/fragment/S0;->j2(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/S0;->m2()Ljava/io/File;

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
    iget-boolean v3, p0, Lcom/auraudio/music/ui/fragment/S0;->H:Z

    .line 60
    .line 61
    if-nez v3, :cond_3

    .line 62
    .line 63
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/S0;->j:Ljava/util/List;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 67
    .line 68
    iget-object v3, v3, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 69
    .line 70
    :goto_0
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 71
    .line 72
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 106
    .line 107
    const/4 p1, 0x0

    .line 108
    const/4 p3, 0x0

    .line 109
    :goto_1
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-ge p1, v1, :cond_6

    .line 114
    .line 115
    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Ljava/io/File;

    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    if-eqz v6, :cond_4

    .line 126
    .line 127
    add-int/lit8 p3, p3, 0x1

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_4
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    if-eqz v6, :cond_5

    .line 139
    .line 140
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 141
    .line 142
    .line 143
    move-result-wide v6

    .line 144
    new-instance v1, Ljava/io/File;

    .line 145
    .line 146
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 150
    .line 151
    .line 152
    move-result-wide v8

    .line 153
    cmp-long v1, v6, v8

    .line 154
    .line 155
    if-nez v1, :cond_5

    .line 156
    .line 157
    move v2, p1

    .line 158
    goto :goto_3

    .line 159
    :cond_5
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_6
    :goto_3
    sub-int/2addr v2, p3

    .line 163
    sub-int/2addr v4, v5

    .line 164
    add-int/2addr v2, v4

    .line 165
    if-eqz p2, :cond_12

    .line 166
    .line 167
    if-ltz v2, :cond_12

    .line 168
    .line 169
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 170
    .line 171
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 172
    .line 173
    .line 174
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 179
    .line 180
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 181
    .line 182
    .line 183
    goto/16 :goto_8

    .line 184
    .line 185
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 186
    .line 187
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getSelectedPositionmap()Ljava/util/Map;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    new-instance p2, Ljava/util/ArrayList;

    .line 192
    .line 193
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 194
    .line 195
    .line 196
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 197
    .line 198
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getCopyDatas()Ljava/util/List;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    if-nez v1, :cond_8

    .line 207
    .line 208
    return-void

    .line 209
    :cond_8
    invoke-virtual {p0, v0, p3}, Lcom/auraudio/music/ui/fragment/S0;->p2(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    if-nez v3, :cond_9

    .line 218
    .line 219
    return-void

    .line 220
    :cond_9
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    check-cast v3, Ljava/io/File;

    .line 225
    .line 226
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    if-eqz v3, :cond_12

    .line 231
    .line 232
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    iput-object v3, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 241
    .line 242
    const/4 v3, 0x0

    .line 243
    const/4 v5, 0x0

    .line 244
    :goto_4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 245
    .line 246
    .line 247
    move-result v6

    .line 248
    if-ge v3, v6, :cond_b

    .line 249
    .line 250
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v6

    .line 254
    check-cast v6, Ljava/io/File;

    .line 255
    .line 256
    invoke-virtual {v6}, Ljava/io/File;->isDirectory()Z

    .line 257
    .line 258
    .line 259
    move-result v6

    .line 260
    if-eqz v6, :cond_a

    .line 261
    .line 262
    add-int/lit8 v5, v5, 0x1

    .line 263
    .line 264
    :cond_a
    add-int/lit8 v3, v3, 0x1

    .line 265
    .line 266
    goto :goto_4

    .line 267
    :cond_b
    const/4 v1, 0x0

    .line 268
    :goto_5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 269
    .line 270
    .line 271
    move-result v3

    .line 272
    if-ge v1, v3, :cond_e

    .line 273
    .line 274
    new-instance v3, Ljava/lang/StringBuilder;

    .line 275
    .line 276
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    const-string v6, ""

    .line 283
    .line 284
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    invoke-interface {p1, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v3

    .line 295
    if-eqz v3, :cond_d

    .line 296
    .line 297
    new-instance v3, Ljava/lang/StringBuilder;

    .line 298
    .line 299
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    const-string v7, "b"

    .line 306
    .line 307
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v3

    .line 318
    check-cast v3, Ljava/lang/Boolean;

    .line 319
    .line 320
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 321
    .line 322
    .line 323
    move-result v3

    .line 324
    if-eqz v3, :cond_c

    .line 325
    .line 326
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    invoke-interface {p3, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v3

    .line 338
    if-eqz v3, :cond_c

    .line 339
    .line 340
    new-instance v3, Ljava/lang/StringBuilder;

    .line 341
    .line 342
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    invoke-interface {p2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    goto :goto_6

    .line 359
    :cond_c
    add-int/lit8 v5, v5, 0x1

    .line 360
    .line 361
    :cond_d
    :goto_6
    add-int/lit8 v1, v1, 0x1

    .line 362
    .line 363
    goto :goto_5

    .line 364
    :cond_e
    const/4 p1, 0x0

    .line 365
    const/4 p3, 0x0

    .line 366
    :goto_7
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 367
    .line 368
    .line 369
    move-result v0

    .line 370
    if-ge v2, v0, :cond_10

    .line 371
    .line 372
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    check-cast v0, Ljava/lang/String;

    .line 377
    .line 378
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 379
    .line 380
    .line 381
    move-result v0

    .line 382
    sub-int/2addr v0, v5

    .line 383
    sub-int/2addr v0, p3

    .line 384
    if-nez p1, :cond_f

    .line 385
    .line 386
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v1

    .line 390
    check-cast v1, Ljava/lang/String;

    .line 391
    .line 392
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 393
    .line 394
    .line 395
    move-result v1

    .line 396
    sub-int/2addr v1, v5

    .line 397
    if-le v1, v4, :cond_f

    .line 398
    .line 399
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 400
    .line 401
    sub-int v1, v4, p3

    .line 402
    .line 403
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 404
    .line 405
    .line 406
    const/4 p1, 0x1

    .line 407
    :cond_f
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 408
    .line 409
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 410
    .line 411
    .line 412
    add-int/lit8 p3, p3, 0x1

    .line 413
    .line 414
    add-int/lit8 v2, v2, 0x1

    .line 415
    .line 416
    goto :goto_7

    .line 417
    :cond_10
    if-nez p1, :cond_11

    .line 418
    .line 419
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 420
    .line 421
    sub-int/2addr v4, p3

    .line 422
    invoke-virtual {p1, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 423
    .line 424
    .line 425
    :cond_11
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 426
    .line 427
    .line 428
    move-result-object p1

    .line 429
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 430
    .line 431
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 432
    .line 433
    .line 434
    :cond_12
    :goto_8
    return-void
.end method

.method public G0(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->n:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public H0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public X(I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b2(Ljava/io/File;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const-string v0, "cue"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    const-string v0, "iso"

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    const-string v0, "m3u"

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    const-string v0, "m3u8"

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    :cond_0
    const/4 p1, 0x1

    .line 48
    return p1

    .line 49
    :cond_1
    const/4 p1, 0x0

    .line 50
    return p1
.end method

.method public c(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->j:Ljava/util/List;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final c2(Ljava/io/File;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->K:Lt5/x;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lt5/x;->goToDir(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final e2(Ljava/io/File;I)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/S0;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->j:Ljava/util/List;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 13
    .line 14
    iget-object v1, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 19
    .line 20
    move-object v3, v1

    .line 21
    move-object v1, v0

    .line 22
    move-object v0, v3

    .line 23
    :goto_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/S0;->n2(Ljava/util/List;)Ljava/io/File;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_3

    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 v2, 0x0

    .line 37
    iput-boolean v2, p0, Lcom/auraudio/music/ui/fragment/S0;->C:Z

    .line 38
    .line 39
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/fragment/S0;->l2(Ljava/util/List;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/S0;->b2(Ljava/io/File;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/S0;->t2(Ljava/io/File;I)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Lcom/auraudio/music/tools/FileExplorer;->getDirList()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    sub-int/2addr p2, p1

    .line 68
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 69
    .line 70
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->originalIndex2RealIndex(I)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/S0;->I:Landroid/app/Activity;

    .line 75
    .line 76
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/S0;->C:Z

    .line 77
    .line 78
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 79
    .line 80
    invoke-static {p2, v0, v2, v1, p1}, Lcom/auraudio/music/tools/Util;->checkInfo_Player_Playlist(Landroid/content/Context;ZZLcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    if-nez p2, :cond_3

    .line 85
    .line 86
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 91
    .line 92
    invoke-virtual {p2, v0, p1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->playRealIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;II)Z

    .line 93
    .line 94
    .line 95
    :cond_3
    :goto_1
    return-void
.end method

.method public final f2(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)I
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

.method public final g2(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            "I)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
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
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/tools/FileExplorer;->getDirList()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    sub-int/2addr p2, v1

    .line 19
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioListByOriginalIndex(I)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 40
    .line 41
    if-eqz p2, :cond_0

    .line 42
    .line 43
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 44
    .line 45
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    return-object v0
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final h2(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/io/File;I)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            "Ljava/io/File;",
            "I)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "m3u"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    const-string v1, "m3u8"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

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
    invoke-virtual {p0, p1, p3}, Lcom/auraudio/music/ui/fragment/S0;->g2(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/fragment/S0;->i2(Ljava/io/File;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    :goto_1
    return-object p1
.end method

.method public final i2(Ljava/io/File;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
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
    new-instance v1, Ljava/io/FileInputStream;

    .line 7
    .line 8
    invoke-direct {v1, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 9
    .line 10
    .line 11
    new-instance v2, Ljava/io/BufferedReader;

    .line 12
    .line 13
    new-instance v3, Ljava/io/InputStreamReader;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/utils/Util;->converfile(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-direct {v3, v1, v4}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v2, v3}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    :goto_0
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    const-string v4, "#"

    .line 40
    .line 41
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-nez v3, :cond_0

    .line 46
    .line 47
    invoke-virtual {p0, p1, v1}, Lcom/auraudio/music/ui/fragment/S0;->k2(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/S0;->q:Ljava/util/List;

    .line 52
    .line 53
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    return-object v0
.end method

.method public final j2(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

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

.method public final k2(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;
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

.method public final l2(Ljava/util/List;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/S0;->n2(Ljava/util/List;)Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    sget-boolean v3, Lcom/auraudio/music/tools/Recorder;->Playlist_update:Z

    .line 18
    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 32
    .line 33
    invoke-interface {v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Ljava/lang/String;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const-string v3, "null"

    .line 41
    .line 42
    :goto_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {p2}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    :cond_2
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {p1}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {p1, p2, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    iput-boolean v1, p0, Lcom/auraudio/music/ui/fragment/S0;->C:Z

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    :goto_1
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->setPlaylistNotUpdate()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-static {p1}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-static {p1, p2, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    iput-boolean v1, p0, Lcom/auraudio/music/ui/fragment/S0;->C:Z

    .line 97
    .line 98
    :cond_4
    :goto_2
    return-object v2
.end method

.method public final m2()Ljava/io/File;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/S0;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->j:Ljava/util/List;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/S0;->n2(Ljava/util/List;)Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/S0;->n2(Ljava/util/List;)Ljava/io/File;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    return-object v0
.end method

.method public final n2(Ljava/util/List;)Ljava/io/File;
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

.method public final o2(Ljava/lang/String;)LH4/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->k:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LH4/p;

    .line 8
    .line 9
    return-object p1
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->I:Landroid/app/Activity;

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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->D:Landroid/content/IntentFilter;

    .line 10
    .line 11
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/NameString;->Scan_appoint:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Lcom/auraudio/music/ui/fragment/S0$j;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/fragment/S0$j;-><init>(Lcom/auraudio/music/ui/fragment/S0;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->E:Lcom/auraudio/music/ui/fragment/S0$j;

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->I:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-static {p1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->E:Lcom/auraudio/music/ui/fragment/S0$j;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S0;->D:Landroid/content/IntentFilter;

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 34
    .line 35
    .line 36
    new-instance p1, Lcom/auraudio/music/ui/fragment/S0$a;

    .line 37
    .line 38
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/fragment/S0$a;-><init>(Lcom/auraudio/music/ui/fragment/S0;)V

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
    const p3, 0x7f0d014c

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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/S0;->r2(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/S0;->u2()V

    .line 15
    .line 16
    .line 17
    new-instance p1, Lcom/auraudio/music/Presenter/FileFragmentPresenter;

    .line 18
    .line 19
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/FileFragmentPresenter;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->K:Lt5/x;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-interface {p1, p0, p2}, Lt5/x;->getView(Lt5/x$a;Landroid/app/Activity;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/S0;->updateDatas()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->a:Landroid/view/View;

    .line 35
    .line 36
    return-object p1
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->I:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S0;->E:Lcom/auraudio/music/ui/fragment/S0$j;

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
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/S0;->I:Landroid/app/Activity;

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
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/S0;->H:Z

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

.method public final p2(Ljava/util/List;Ljava/util/List;)Ljava/util/List;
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

.method public final t2(Ljava/io/File;I)V
    .locals 5

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S0;->I:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v3}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x6

    .line 16
    invoke-virtual {v0, v1}, LP6/A;->O(I)V

    .line 17
    .line 18
    .line 19
    const v1, 0x7f0d00e4

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const v2, 0x7f0a0258

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Landroid/widget/ListView;

    .line 37
    .line 38
    iget-object v2, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 39
    .line 40
    iget-object v3, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    new-instance v3, Lcom/auraudio/music/ui/fragment/S0$e;

    .line 50
    .line 51
    invoke-direct {v3, p0, v0}, Lcom/auraudio/music/ui/fragment/S0$e;-><init>(Lcom/auraudio/music/ui/fragment/S0;LP6/A;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 55
    .line 56
    .line 57
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/S0;->q:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 60
    .line 61
    .line 62
    :try_start_0
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 63
    .line 64
    invoke-virtual {p0, v2, p1, p2}, Lcom/auraudio/music/ui/fragment/S0;->h2(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/io/File;I)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->q:Ljava/util/List;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :catch_0
    new-instance p1, Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 74
    .line 75
    .line 76
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->q:Ljava/util/List;

    .line 77
    .line 78
    :goto_0
    new-instance p1, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 79
    .line 80
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/S0;->I:Landroid/app/Activity;

    .line 81
    .line 82
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/S0;->q:Ljava/util/List;

    .line 83
    .line 84
    invoke-direct {p1, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 88
    .line 89
    .line 90
    new-instance p1, Lcom/auraudio/music/ui/fragment/S0$f;

    .line 91
    .line 92
    invoke-direct {p1, p0, p2, v0}, Lcom/auraudio/music/ui/fragment/S0$f;-><init>(Lcom/auraudio/music/ui/fragment/S0;ILP6/A;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, LP6/A;->show()V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final v2(Ljava/lang/String;LH4/p;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->k:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public w2()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/auraudio/music/tools/Recorder;->Playlist_update:Z

    .line 3
    .line 4
    return-void
.end method

.method public x2()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 3
    .line 4
    return-void
.end method

.method public final y2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 31
    .line 32
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 33
    .line 34
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 35
    .line 36
    sput-object v0, Lcom/auraudio/music/ui/fragment/S0;->T:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S0;->n:Landroid/widget/TextView;

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->p:Landroid/widget/ImageView;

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
    sput-object v1, Lcom/auraudio/music/ui/fragment/S0;->T:Ljava/lang/String;

    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->n:Landroid/widget/TextView;

    .line 53
    .line 54
    const-string v1, "/storage"

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->p:Landroid/widget/ImageView;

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

.method public final z2(Ljava/lang/String;Ljava/util/List;)V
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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/S0;->m2()Ljava/io/File;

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
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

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
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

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
    iget-boolean v4, p0, Lcom/auraudio/music/ui/fragment/S0;->H:Z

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
    iget-object v7, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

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
    iget-object v7, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 128
    .line 129
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    if-eq v7, v4, :cond_4

    .line 138
    .line 139
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result p2

    .line 143
    if-nez p2, :cond_4

    .line 144
    .line 145
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result p2

    .line 149
    if-eqz p2, :cond_8

    .line 150
    .line 151
    :cond_4
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-static {p2}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    invoke-static {p2, p1, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 164
    .line 165
    iput-boolean v5, p0, Lcom/auraudio/music/ui/fragment/S0;->C:Z

    .line 166
    .line 167
    invoke-virtual {v2, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 168
    .line 169
    .line 170
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 171
    .line 172
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/S0;->f2(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)I

    .line 173
    .line 174
    .line 175
    move-result p2

    .line 176
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 177
    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 181
    .line 182
    iget-object v4, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->filepathss:Ljava/util/List;

    .line 183
    .line 184
    invoke-virtual {p1, v4}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getFileList(Ljava/util/List;)Ljava/util/List;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 189
    .line 190
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    invoke-static {v7}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    if-nez v4, :cond_6

    .line 207
    .line 208
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 209
    .line 210
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 211
    .line 212
    .line 213
    move-result v4

    .line 214
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 215
    .line 216
    .line 217
    move-result p1

    .line 218
    if-eq v4, p1, :cond_6

    .line 219
    .line 220
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result p1

    .line 224
    if-nez p1, :cond_6

    .line 225
    .line 226
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result p1

    .line 230
    if-eqz p1, :cond_8

    .line 231
    .line 232
    :cond_6
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    invoke-static {p1}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 241
    .line 242
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 243
    .line 244
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 245
    .line 246
    invoke-static {p1, p2, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 251
    .line 252
    iput-boolean v5, p0, Lcom/auraudio/music/ui/fragment/S0;->C:Z

    .line 253
    .line 254
    invoke-virtual {v2, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 255
    .line 256
    .line 257
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0;->l:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 258
    .line 259
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/S0;->f2(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)I

    .line 260
    .line 261
    .line 262
    move-result p2

    .line 263
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 264
    .line 265
    .line 266
    goto :goto_2

    .line 267
    :cond_7
    :goto_1
    return-void

    .line 268
    :catch_0
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 269
    .line 270
    const-string p2, "error : update playlist "

    .line 271
    .line 272
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    :cond_8
    :goto_2
    return-void
.end method
