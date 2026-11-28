.class public Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;
    }
.end annotation


# static fields
.field public static final UPDATE_PLUGINLIST:Ljava/lang/String; = "updata_pluginlist"


# instance fields
.field private isOnline:Z

.field private mContext:Landroid/content/Context;

.field private mData:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mInflater:Landroid/view/LayoutInflater;

.field private model:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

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
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mData:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->model:I

    .line 13
    .line 14
    iput-boolean p2, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->isOnline:Z

    .line 15
    .line 16
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mContext:Landroid/content/Context;

    .line 17
    .line 18
    const-string p2, "layout_inflater"

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroid/view/LayoutInflater;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 27
    .line 28
    return-void
.end method

.method private SetFocusLisener(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic a(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->lambda$showDescribeDialog$0(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;LH4/i;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->showDescribeDialog(LH4/i;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkDescribeState(LH4/i;Ljava/lang/String;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1}, LH4/i;->a()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    return v0

    .line 12
    :cond_1
    invoke-virtual {p1}, LH4/i;->a()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    return v0

    .line 23
    :cond_2
    const/4 v1, 0x0

    .line 24
    :goto_0
    invoke-virtual {p1}, LH4/i;->a()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-ge v1, v2, :cond_4

    .line 33
    .line 34
    invoke-virtual {p1}, LH4/i;->a()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lh5/h;

    .line 43
    .line 44
    invoke-virtual {v2}, Lh5/h;->b()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    if-eqz v2, :cond_3

    .line 49
    .line 50
    invoke-virtual {p1}, LH4/i;->a()Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Lh5/h;

    .line 59
    .line 60
    invoke-virtual {v2}, Lh5/h;->b()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_3

    .line 69
    .line 70
    const/4 p1, 0x1

    .line 71
    return p1

    .line 72
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_4
    return v0
.end method

.method private static synthetic lambda$showDescribeDialog$0(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private showDescribeDialog(LH4/i;I)V
    .locals 6

    .line 11
    new-instance v0, LP6/A;

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mContext:Landroid/content/Context;

    const v2, 0x7f140154

    const/16 v3, 0x5d

    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mData:Ljava/util/List;

    invoke-interface {v3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/tools/DspPluginItemInfo;

    invoke-virtual {v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v2, 0x7f0d02d3

    .line 14
    invoke-virtual {v0, v2}, LP6/A;->o(I)V

    .line 15
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    move-result-object v2

    const v3, 0x7f0a0881

    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    .line 16
    iget v3, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->model:I

    if-ne v3, v1, :cond_1

    if-eqz p1, :cond_2

    .line 17
    invoke-virtual {p1}, LH4/i;->a()Ljava/util/List;

    move-result-object v3

    if-eqz v3, :cond_2

    .line 18
    invoke-virtual {p1}, LH4/i;->a()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-lez v3, :cond_2

    const/4 v3, 0x0

    .line 19
    :goto_0
    invoke-virtual {p1}, LH4/i;->a()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_2

    .line 20
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mData:Ljava/util/List;

    invoke-interface {v4, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/auraudio/music/tools/DspPluginItemInfo;

    invoke-virtual {v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, LH4/i;->a()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lh5/h;

    invoke-virtual {v5}, Lh5/h;->b()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 21
    invoke-virtual {p1}, LH4/i;->a()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lh5/h;

    invoke-virtual {p1}, Lh5/h;->a()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x2

    if-ne v3, p1, :cond_2

    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mData:Ljava/util/List;

    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getDescribes()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    :goto_1
    const/high16 p1, 0x41700000    # 15.0f

    .line 23
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 24
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p2, 0x7f0603e2

    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 25
    invoke-virtual {v2, v1}, Landroid/view/View;->setScrollbarFadingEnabled(Z)V

    .line 26
    invoke-static {}, Landroid/text/method/ScrollingMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    move-result-object p1

    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 27
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    new-instance p2, Lcom/auraudio/music/ui/adapters/n;

    invoke-direct {p2, v0}, Lcom/auraudio/music/ui/adapters/n;-><init>(LP6/A;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 28
    invoke-virtual {v0}, LP6/A;->show()V

    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getData()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_1

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 5
    .line 6
    const v1, 0x7f0d0129

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, v1, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    new-instance p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;

    .line 14
    .line 15
    invoke-direct {p3, p0}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;)V

    .line 16
    .line 17
    .line 18
    const v1, 0x7f0a02a4

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->dspName:Landroid/widget/TextView;

    .line 28
    .line 29
    const v1, 0x7f0a02a7

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Landroid/widget/TextView;

    .line 37
    .line 38
    iput-object v1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->version:Landroid/widget/TextView;

    .line 39
    .line 40
    const v1, 0x7f0a02a3

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Landroid/widget/TextView;

    .line 48
    .line 49
    iput-object v1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->newVersion:Landroid/widget/TextView;

    .line 50
    .line 51
    const v1, 0x7f0a02a2

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Landroid/widget/TextView;

    .line 59
    .line 60
    iput-object v1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->itemExist:Landroid/widget/TextView;

    .line 61
    .line 62
    const v1, 0x7f0a06ca

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Landroid/widget/ImageView;

    .line 70
    .line 71
    iput-object v1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->imageQuestion:Landroid/widget/ImageView;

    .line 72
    .line 73
    iget-boolean v1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->isOnline:Z

    .line 74
    .line 75
    if-nez v1, :cond_0

    .line 76
    .line 77
    const v1, 0x7f0a02a5

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Landroid/widget/TextView;

    .line 85
    .line 86
    iput-object v1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->dspName2:Landroid/widget/TextView;

    .line 87
    .line 88
    :cond_0
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p3

    .line 96
    check-cast p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;

    .line 97
    .line 98
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mData:Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    check-cast v1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 105
    .line 106
    iget-object v2, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->dspName:Landroid/widget/TextView;

    .line 107
    .line 108
    invoke-virtual {v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 113
    .line 114
    .line 115
    iget-object v2, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->version:Landroid/widget/TextView;

    .line 116
    .line 117
    invoke-virtual {v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getVersionNumber()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 122
    .line 123
    .line 124
    iget-object v2, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->imageQuestion:Landroid/widget/ImageView;

    .line 125
    .line 126
    invoke-virtual {p0, v2, p1}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->showDescribeDialog(Landroid/widget/ImageView;I)V

    .line 127
    .line 128
    .line 129
    iget-boolean p1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->isOnline:Z

    .line 130
    .line 131
    const/4 v2, 0x4

    .line 132
    if-eqz p1, :cond_4

    .line 133
    .line 134
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->itemExist:Landroid/widget/TextView;

    .line 135
    .line 136
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 137
    .line 138
    .line 139
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->itemExist:Landroid/widget/TextView;

    .line 140
    .line 141
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mContext:Landroid/content/Context;

    .line 142
    .line 143
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    const v4, 0x7f130243

    .line 148
    .line 149
    .line 150
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 155
    .line 156
    .line 157
    invoke-static {v1}, Lcom/auraudio/music/tools/DspManagerUtils;->checkIsDownloaded(Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    if-eqz p1, :cond_2

    .line 162
    .line 163
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->itemExist:Landroid/widget/TextView;

    .line 164
    .line 165
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mContext:Landroid/content/Context;

    .line 166
    .line 167
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    const v4, 0x7f13022c

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 179
    .line 180
    .line 181
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mContext:Landroid/content/Context;

    .line 182
    .line 183
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-static {p1, v1}, Lcom/auraudio/music/tools/DspManagerUtils;->checkIsHaveNewVersion(Landroid/content/Context;Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    if-eqz p1, :cond_3

    .line 192
    .line 193
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->newVersion:Landroid/widget/TextView;

    .line 194
    .line 195
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 196
    .line 197
    .line 198
    goto :goto_1

    .line 199
    :cond_3
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->newVersion:Landroid/widget/TextView;

    .line 200
    .line 201
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 202
    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_4
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->itemExist:Landroid/widget/TextView;

    .line 206
    .line 207
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 208
    .line 209
    .line 210
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->dspName:Landroid/widget/TextView;

    .line 211
    .line 212
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 213
    .line 214
    .line 215
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->newVersion:Landroid/widget/TextView;

    .line 216
    .line 217
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 218
    .line 219
    .line 220
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->version:Landroid/widget/TextView;

    .line 221
    .line 222
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 223
    .line 224
    .line 225
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->dspName2:Landroid/widget/TextView;

    .line 226
    .line 227
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 228
    .line 229
    .line 230
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$ViewHolder;->dspName2:Landroid/widget/TextView;

    .line 231
    .line 232
    invoke-virtual {v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p3

    .line 236
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 237
    .line 238
    .line 239
    :goto_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 240
    .line 241
    .line 242
    move-result p1

    .line 243
    if-eqz p1, :cond_5

    .line 244
    .line 245
    invoke-direct {p0, p2}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->SetFocusLisener(Landroid/view/View;)V

    .line 246
    .line 247
    .line 248
    :cond_5
    return-object p2
.end method

.method public setData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mData:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->model:I

    .line 2
    .line 3
    return-void
.end method

.method public showDescribeDialog(Landroid/widget/ImageView;I)V
    .locals 6

    .line 1
    const-string v0, "Description"

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mContext:Landroid/content/Context;

    invoke-static {v0, v1}, Lcom/auraudio/music/tools/Util;->getDescription(Ljava/lang/String;Landroid/content/Context;)LH4/i;

    move-result-object v0

    .line 2
    iget v1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->model:I

    const/4 v2, 0x4

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-ne v1, v4, :cond_1

    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mData:Ljava/util/List;

    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    invoke-virtual {v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->checkDescribeState(LH4/i;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    invoke-virtual {p1, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_0

    :cond_1
    const/4 v5, 0x2

    if-ne v1, v5, :cond_3

    .line 6
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->mData:Ljava/util/List;

    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    invoke-virtual {v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getDescribes()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2

    .line 7
    invoke-virtual {p1, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_0

    .line 8
    :cond_2
    invoke-virtual {p1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 9
    :cond_3
    :goto_0
    invoke-virtual {p1, v4}, Landroid/view/View;->setClickable(Z)V

    .line 10
    new-instance v1, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$2;

    invoke-direct {v1, p0, v0, p2}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter$2;-><init>(Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;LH4/i;I)V

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
