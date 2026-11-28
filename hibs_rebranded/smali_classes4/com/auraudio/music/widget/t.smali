.class public Lcom/auraudio/music/widget/t;
.super Landroid/widget/PopupWindow;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/widget/t$f;
    }
.end annotation


# static fields
.field public static final n:I = 0x1

.field public static final o:I = 0x2

.field public static final p:I = 0x3


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/view/View;

.field public c:Landroid/widget/PopupWindow;

.field public d:Landroid/content/res/Resources;

.field public e:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

.field public f:LC5/d;

.field public g:Landroid/widget/GridView;

.field public h:Lcom/auraudio/music/ui/adapters/SwapItemAdapter;

.field public i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public l:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;

.field public m:I


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/widget/PopupWindow;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/widget/t;->m:I

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/auraudio/music/widget/t;->d:Landroid/content/res/Resources;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/widget/t;->q()V

    .line 15
    .line 16
    .line 17
    new-instance p1, LC5/d;

    .line 18
    .line 19
    iget-object p2, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->e:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 22
    .line 23
    invoke-direct {p1, p2, v0, p0}, LC5/d;-><init>(Landroid/content/Context;Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;Lcom/auraudio/music/widget/t;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/auraudio/music/widget/t;->f:LC5/d;

    .line 27
    .line 28
    iget-object p2, p0, Lcom/auraudio/music/widget/t;->e:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 29
    .line 30
    invoke-virtual {p2, p1}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->setAdapter(Lx1/d;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/widget/t;->e:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Landroid/widget/LinearLayout$LayoutParams;

    .line 40
    .line 41
    const/4 p2, 0x0

    .line 42
    invoke-virtual {p1, p2, p2, p2, p2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 43
    .line 44
    .line 45
    iget-object p2, p0, Lcom/auraudio/music/widget/t;->e:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 46
    .line 47
    invoke-virtual {p2, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 48
    .line 49
    .line 50
    new-instance p1, Lcom/auraudio/music/ui/adapters/SwapItemAdapter;

    .line 51
    .line 52
    iget-object p2, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 53
    .line 54
    invoke-direct {p1, p2}, Lcom/auraudio/music/ui/adapters/SwapItemAdapter;-><init>(Landroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lcom/auraudio/music/widget/t;->h:Lcom/auraudio/music/ui/adapters/SwapItemAdapter;

    .line 58
    .line 59
    iget-object p2, p0, Lcom/auraudio/music/widget/t;->g:Landroid/widget/GridView;

    .line 60
    .line 61
    invoke-virtual {p2, p1}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/widget/t;->g:Landroid/widget/GridView;

    .line 65
    .line 66
    new-instance p2, Lcom/auraudio/music/widget/t$f;

    .line 67
    .line 68
    const/4 v0, 0x0

    .line 69
    invoke-direct {p2, p0, v0}, Lcom/auraudio/music/widget/t$f;-><init>(Lcom/auraudio/music/widget/t;Lcom/auraudio/music/widget/t$a;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/auraudio/music/widget/t;->c()V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/widget/t;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/t;->u(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/widget/t;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/t;->t(Ljava/util/List;)V

    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/widget/t;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/t;->k:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Lcom/auraudio/music/widget/t;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/t;->k:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic f(Lcom/auraudio/music/widget/t;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/t;->n(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lcom/auraudio/music/widget/t;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/t;->p(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(Lcom/auraudio/music/widget/t;)LC5/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/t;->f:LC5/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic j(Lcom/auraudio/music/widget/t;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(Lcom/auraudio/music/widget/t;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/widget/t;->m:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic l(Lcom/auraudio/music/widget/t;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public c()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/widget/t;->m:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/auraudio/music/widget/s;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/s;-><init>(Lcom/auraudio/music/widget/t;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MenuListTool;->getLocalAudioMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x2

    .line 20
    if-ne v0, v1, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lcom/auraudio/music/widget/t$a;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/t$a;-><init>(Lcom/auraudio/music/widget/t;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MenuListTool;->getListMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v1, 0x3

    .line 36
    if-ne v0, v1, :cond_2

    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, Lcom/auraudio/music/widget/t$b;

    .line 43
    .line 44
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/t$b;-><init>(Lcom/auraudio/music/widget/t;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MenuListTool;->getOnlineSourceMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_0
    return-void
.end method

.method public m()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/widget/t;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public final n(Ljava/util/List;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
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
    iput-object v0, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 16
    .line 17
    const v1, 0x7f130448

    .line 18
    .line 19
    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 29
    .line 30
    const v3, 0x7f13056f

    .line 31
    .line 32
    .line 33
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-static {v1, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v3, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 42
    .line 43
    const v5, 0x7f13056c

    .line 44
    .line 45
    .line 46
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    invoke-static {v3, v5}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    iget-object v5, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 55
    .line 56
    const v7, 0x7f130633

    .line 57
    .line 58
    .line 59
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    invoke-static {v5, v7}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    iget-object v7, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 68
    .line 69
    const v9, 0x7f130003

    .line 70
    .line 71
    .line 72
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v10

    .line 76
    invoke-static {v7, v9}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    if-eqz p1, :cond_0

    .line 81
    .line 82
    invoke-interface {p1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v9

    .line 86
    if-nez v9, :cond_0

    .line 87
    .line 88
    iget-object v9, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 89
    .line 90
    invoke-interface {v9, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 94
    .line 95
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    :cond_0
    if-eqz p1, :cond_1

    .line 99
    .line 100
    invoke-interface {p1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_1

    .line 105
    .line 106
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 107
    .line 108
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 112
    .line 113
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    :cond_1
    if-eqz p1, :cond_2

    .line 117
    .line 118
    invoke-interface {p1, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-nez v0, :cond_2

    .line 123
    .line 124
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 125
    .line 126
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 130
    .line 131
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    :cond_2
    if-eqz p1, :cond_3

    .line 135
    .line 136
    invoke-interface {p1, v10}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-nez v0, :cond_3

    .line 141
    .line 142
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 143
    .line 144
    invoke-interface {v0, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 148
    .line 149
    invoke-interface {v0, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    :cond_3
    if-eqz p1, :cond_4

    .line 153
    .line 154
    invoke-interface {p1, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    if-nez p1, :cond_4

    .line 159
    .line 160
    iget-object p1, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 161
    .line 162
    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    iget-object p1, p0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 166
    .line 167
    invoke-interface {p1, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 171
    .line 172
    return-object p1
.end method

.method public final o(Ljava/util/List;)Ljava/util/List;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 6
    .line 7
    const v3, 0x7f130628

    .line 8
    .line 9
    .line 10
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    iget-object v3, v0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 19
    .line 20
    const v5, 0x7f130091

    .line 21
    .line 22
    .line 23
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    invoke-static {v3, v5}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    iget-object v5, v0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 32
    .line 33
    const v7, 0x7f130692

    .line 34
    .line 35
    .line 36
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v8

    .line 40
    invoke-static {v5, v7}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    iget-object v7, v0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 45
    .line 46
    const v9, 0x7f130065

    .line 47
    .line 48
    .line 49
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v10

    .line 53
    invoke-static {v7, v9}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    iget-object v9, v0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 58
    .line 59
    const v11, 0x7f1302d1

    .line 60
    .line 61
    .line 62
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v12

    .line 66
    invoke-static {v9, v11}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v9

    .line 70
    iget-object v11, v0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 71
    .line 72
    const v13, 0x7f130553

    .line 73
    .line 74
    .line 75
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v14

    .line 79
    invoke-static {v11, v13}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    iget-object v13, v0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 84
    .line 85
    const v15, 0x7f130068

    .line 86
    .line 87
    .line 88
    move-object/from16 v16, v11

    .line 89
    .line 90
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v11

    .line 94
    invoke-static {v13, v15}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v13

    .line 98
    new-instance v15, Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 101
    .line 102
    .line 103
    iput-object v15, v0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 104
    .line 105
    new-instance v15, Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 108
    .line 109
    .line 110
    iput-object v15, v0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 111
    .line 112
    if-eqz v1, :cond_0

    .line 113
    .line 114
    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v15

    .line 118
    if-nez v15, :cond_0

    .line 119
    .line 120
    iget-object v15, v0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 121
    .line 122
    invoke-interface {v15, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    iget-object v2, v0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 126
    .line 127
    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    :cond_0
    if-eqz v1, :cond_1

    .line 131
    .line 132
    invoke-interface {v1, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-nez v2, :cond_1

    .line 137
    .line 138
    iget-object v2, v0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 139
    .line 140
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    iget-object v2, v0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 144
    .line 145
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    :cond_1
    if-eqz v1, :cond_2

    .line 149
    .line 150
    invoke-interface {v1, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-nez v2, :cond_2

    .line 155
    .line 156
    iget-object v2, v0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 157
    .line 158
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    iget-object v2, v0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 162
    .line 163
    invoke-interface {v2, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    :cond_2
    if-eqz v1, :cond_3

    .line 167
    .line 168
    invoke-interface {v1, v10}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    if-nez v2, :cond_3

    .line 173
    .line 174
    iget-object v2, v0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 175
    .line 176
    invoke-interface {v2, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    iget-object v2, v0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 180
    .line 181
    invoke-interface {v2, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    :cond_3
    if-eqz v1, :cond_4

    .line 185
    .line 186
    invoke-interface {v1, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-nez v2, :cond_4

    .line 191
    .line 192
    iget-object v2, v0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 193
    .line 194
    invoke-interface {v2, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    iget-object v2, v0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 198
    .line 199
    invoke-interface {v2, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    :cond_4
    if-eqz v1, :cond_5

    .line 203
    .line 204
    invoke-interface {v1, v14}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-nez v2, :cond_5

    .line 209
    .line 210
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    if-nez v2, :cond_5

    .line 215
    .line 216
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    if-nez v2, :cond_5

    .line 221
    .line 222
    iget-object v2, v0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 223
    .line 224
    move-object/from16 v3, v16

    .line 225
    .line 226
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    iget-object v2, v0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 230
    .line 231
    invoke-interface {v2, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    :cond_5
    if-eqz v1, :cond_6

    .line 235
    .line 236
    invoke-interface {v1, v11}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v1

    .line 240
    if-nez v1, :cond_6

    .line 241
    .line 242
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsEnableAlbumArtistListDisplay()Z

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    if-eqz v1, :cond_6

    .line 247
    .line 248
    iget-object v1, v0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 249
    .line 250
    invoke-interface {v1, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    iget-object v1, v0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 254
    .line 255
    invoke-interface {v1, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    :cond_6
    iget-object v1, v0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 259
    .line 260
    return-object v1
.end method

.method public final p(Ljava/util/List;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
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
    iput-object v0, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 16
    .line 17
    const v1, 0x7f130315

    .line 18
    .line 19
    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 29
    .line 30
    const v3, 0x7f13064a

    .line 31
    .line 32
    .line 33
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-static {v1, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v3, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 42
    .line 43
    const v5, 0x7f130643

    .line 44
    .line 45
    .line 46
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    invoke-static {v3, v5}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    iget-object v5, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 55
    .line 56
    const v7, 0x7f1306ce

    .line 57
    .line 58
    .line 59
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    invoke-static {v5, v7}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    iget-object v7, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 68
    .line 69
    const v9, 0x7f130559

    .line 70
    .line 71
    .line 72
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v10

    .line 76
    invoke-static {v7, v9}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    if-eqz p1, :cond_0

    .line 81
    .line 82
    invoke-interface {p1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v9

    .line 86
    if-nez v9, :cond_0

    .line 87
    .line 88
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiFiMusic()Z

    .line 89
    .line 90
    .line 91
    move-result v9

    .line 92
    if-eqz v9, :cond_0

    .line 93
    .line 94
    iget-object v9, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 95
    .line 96
    invoke-interface {v9, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 100
    .line 101
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    :cond_0
    if-eqz p1, :cond_1

    .line 105
    .line 106
    invoke-interface {p1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-nez v0, :cond_1

    .line 111
    .line 112
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasSonyHires()Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_1

    .line 117
    .line 118
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 119
    .line 120
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 124
    .line 125
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    :cond_1
    if-eqz p1, :cond_2

    .line 129
    .line 130
    invoke-interface {p1, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-nez v0, :cond_2

    .line 135
    .line 136
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasSonyHires()Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_2

    .line 141
    .line 142
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 143
    .line 144
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 148
    .line 149
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    :cond_2
    if-eqz p1, :cond_3

    .line 153
    .line 154
    invoke-interface {p1, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-nez v0, :cond_3

    .line 159
    .line 160
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasTidalMusic()Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-eqz v0, :cond_3

    .line 165
    .line 166
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 167
    .line 168
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 172
    .line 173
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    :cond_3
    if-eqz p1, :cond_4

    .line 177
    .line 178
    invoke-interface {p1, v10}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-nez p1, :cond_4

    .line 183
    .line 184
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasQobuzMusic()Z

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    if-eqz p1, :cond_4

    .line 189
    .line 190
    iget-object p1, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 191
    .line 192
    invoke-interface {p1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    iget-object p1, p0, Lcom/auraudio/music/widget/t;->j:Ljava/util/List;

    .line 196
    .line 197
    invoke-interface {p1, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/widget/t;->i:Ljava/util/List;

    .line 201
    .line 202
    return-object p1
.end method

.method public final q()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f0d02f7

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/widget/t;->b:Landroid/view/View;

    .line 16
    .line 17
    const v1, 0x7f0a08a7

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroid/widget/ImageView;

    .line 25
    .line 26
    new-instance v1, Lcom/auraudio/music/widget/t$c;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/t$c;-><init>(Lcom/auraudio/music/widget/t;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->b:Landroid/view/View;

    .line 35
    .line 36
    const v1, 0x7f0a01fa

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;

    .line 44
    .line 45
    iput-object v0, p0, Lcom/auraudio/music/widget/t;->l:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;

    .line 46
    .line 47
    new-instance v1, Lcom/auraudio/music/widget/t$d;

    .line 48
    .line 49
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/t$d;-><init>(Lcom/auraudio/music/widget/t;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForBToTLayout$a;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/auraudio/music/widget/t;->r()V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->b:Landroid/view/View;

    .line 59
    .line 60
    invoke-virtual {p0, v0}, Lcom/auraudio/music/widget/t;->s(Landroid/view/View;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final r()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/widget/t$e;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/widget/t;->b:Landroid/view/View;

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    invoke-direct {v0, p0, v1, v2, v2}, Lcom/auraudio/music/widget/t$e;-><init>(Lcom/auraudio/music/widget/t;Landroid/view/View;II)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 10
    .line 11
    const v1, 0x7f1404bc

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setFocusable(Z)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setOutsideTouchable(Z)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 29
    .line 30
    new-instance v1, Landroid/graphics/drawable/PaintDrawable;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-direct {v1, v2}, Landroid/graphics/drawable/PaintDrawable;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public s(Landroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a0391

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/widget/t;->e:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 11
    .line 12
    const v0, 0x7f0a055c

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/GridView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/widget/t;->g:Landroid/widget/GridView;

    .line 22
    .line 23
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setSelector(Landroid/graphics/drawable/Drawable;)V

    .line 30
    .line 31
    .line 32
    const v0, 0x7f0a03c7

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v0, Lcom/auraudio/music/widget/r;

    .line 40
    .line 41
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/r;-><init>(Lcom/auraudio/music/widget/t;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final synthetic t(Ljava/util/List;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/MenuListTool;->stringList2IntegerList(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/widget/t;->k:Ljava/util/List;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/widget/t;->h:Lcom/auraudio/music/ui/adapters/SwapItemAdapter;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/t;->o(Ljava/util/List;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SwapItemAdapter;->setData(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final synthetic u(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/PopupWindow;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public v(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/widget/t;->m:I

    .line 2
    .line 3
    return-void
.end method
