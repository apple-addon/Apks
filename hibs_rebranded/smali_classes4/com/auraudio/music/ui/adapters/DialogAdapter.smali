.class public Lcom/auraudio/music/ui/adapters/DialogAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# instance fields
.field private isShowLeft_ic:Z

.field private isShowLine_end:Z

.field private isShowingPlaylist:Z

.field private mContext:Landroid/content/Context;

.field private mInflater:Landroid/view/LayoutInflater;

.field private mItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowingPlaylist:Z

    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowLine_end:Z

    const/4 v1, 0x1

    .line 5
    iput-boolean v1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowLeft_ic:Z

    .line 6
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    .line 7
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mItems:Ljava/util/List;

    .line 8
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowingPlaylist:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/List;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    .line 10
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowingPlaylist:Z

    .line 13
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowLine_end:Z

    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowLeft_ic:Z

    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    .line 16
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mItems:Ljava/util/List;

    .line 17
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 18
    iput-boolean p3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowingPlaylist:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/List;ZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;ZZ)V"
        }
    .end annotation

    .line 19
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 20
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowingPlaylist:Z

    .line 22
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowLine_end:Z

    const/4 v0, 0x1

    .line 23
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowLeft_ic:Z

    .line 24
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    .line 25
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mItems:Ljava/util/List;

    .line 26
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 27
    iput-boolean p3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowingPlaylist:Z

    .line 28
    iput-boolean p4, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowLine_end:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/List;ZZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;ZZZ)V"
        }
    .end annotation

    .line 29
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 30
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v0, 0x0

    .line 31
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowingPlaylist:Z

    .line 32
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowLine_end:Z

    const/4 v0, 0x1

    .line 33
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowLeft_ic:Z

    .line 34
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    .line 35
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mItems:Ljava/util/List;

    .line 36
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 37
    iput-boolean p3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowingPlaylist:Z

    .line 38
    iput-boolean p4, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowLine_end:Z

    .line 39
    iput-boolean p5, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowLeft_ic:Z

    return-void
.end method

.method private getSkinColor()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "green"

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const v0, 0x7f0600d3

    .line 16
    .line 17
    .line 18
    return v0

    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/skinloader/a;->G()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const v2, 0x7f060030

    .line 28
    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    return v2

    .line 33
    :cond_1
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->i(Landroid/content/Context;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_2

    .line 46
    .line 47
    return v2

    .line 48
    :cond_2
    const v0, 0x7f060414

    .line 49
    .line 50
    .line 51
    return v0
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mItems:Ljava/util/List;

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

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mItems:Ljava/util/List;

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
    .locals 8

    if-nez p2, :cond_0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mInflater:Landroid/view/LayoutInflater;

    const p3, 0x7f0d01ae

    const/4 v0, 0x0

    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p2

    .line 2
    :cond_0
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mItems:Ljava/util/List;

    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    const v0, 0x7f0a022f

    .line 3
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    const v1, 0x7f0a0230

    .line 4
    invoke-static {p2, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    .line 5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object v2

    const v3, 0x7f080177

    invoke-virtual {v2, v1, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 6
    iget-boolean v2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowLeft_ic:Z

    const/16 v3, 0x8

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    const/4 v2, 0x0

    goto :goto_0

    :cond_1
    const/16 v2, 0x8

    :goto_0
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    const v2, 0x7f0a025d

    .line 7
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    .line 8
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mItems:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    add-int/lit8 v5, v5, -0x1

    if-ne v5, p1, :cond_2

    iget-boolean p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowLine_end:Z

    if-nez p1, :cond_2

    .line 9
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    .line 10
    :cond_2
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 11
    :goto_1
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz p3, :cond_3

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v0, 0x7f130448

    .line 13
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p1

    .line 14
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 15
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const v0, 0x7f0803d1

    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 16
    :cond_3
    iget-boolean p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->isShowingPlaylist:Z

    if-nez p1, :cond_2c

    const p1, 0x7f0803fe

    if-eqz p3, :cond_4

    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v2, 0x7f130631

    .line 18
    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    .line 19
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 20
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p3

    invoke-virtual {p3, v1, p1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_4
    const v0, 0x7f0803d4

    if-eqz p3, :cond_6

    .line 21
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v3, 0x7f130057

    .line 22
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    .line 23
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v3, 0x7f130045

    .line 24
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    .line 25
    :cond_5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_6
    const v2, 0x7f0803e5

    if-eqz p3, :cond_7

    .line 26
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f1301e5

    .line 27
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p3, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_7

    .line 28
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_7
    if-eqz p3, :cond_8

    .line 29
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f1301ef

    .line 30
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v3

    .line 31
    invoke-virtual {p3, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    .line 32
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_8
    if-eqz p3, :cond_9

    .line 33
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f1300b6

    .line 34
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v3

    .line 35
    invoke-virtual {p3, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_9

    .line 36
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f080093

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_9
    if-eqz p3, :cond_a

    .line 37
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f1301ee

    .line 38
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v3

    .line 39
    invoke-virtual {p3, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a

    .line 40
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_a
    if-eqz p3, :cond_b

    .line 41
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f1300b5

    .line 42
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v3

    .line 43
    invoke-virtual {p3, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    .line 44
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f0801d6

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_b
    if-eqz p3, :cond_c

    .line 45
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f1301b1

    .line 46
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v3

    .line 47
    invoke-virtual {p3, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_c

    .line 48
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f080290

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_c
    if-eqz p3, :cond_d

    .line 49
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f1301c5

    .line 50
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v3

    .line 51
    invoke-virtual {p3, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_d

    .line 52
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f080291

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_d
    if-eqz p3, :cond_e

    .line 53
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f1301cd

    .line 54
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v3

    .line 55
    invoke-virtual {p3, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_e

    .line 56
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f080292

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_e
    if-eqz p3, :cond_f

    .line 57
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f1304c4

    .line 58
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v3

    .line 59
    invoke-virtual {p3, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_f

    const p1, 0x7f08029a

    .line 60
    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    goto/16 :goto_2

    :cond_f
    const v3, 0x7f08029d

    if-eqz p3, :cond_10

    .line 61
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v5, 0x7f13058c

    .line 62
    invoke-static {v4, v5}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v4

    .line 63
    invoke-virtual {p3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_10

    .line 64
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_10
    if-eqz p3, :cond_11

    .line 65
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v5, 0x7f1301de

    .line 66
    invoke-static {v4, v5}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_11

    .line 67
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_11
    if-eqz p3, :cond_12

    .line 68
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v5, 0x7f130054

    .line 69
    invoke-static {v4, v5}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_12

    .line 70
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f0803f0

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_12
    const v4, 0x7f0803d5

    if-eqz p3, :cond_13

    .line 71
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v6, 0x7f13005a

    .line 72
    invoke-static {v5, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_13

    .line 73
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v4}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_13
    if-eqz p3, :cond_14

    .line 74
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v6, 0x7f13060b

    .line 75
    invoke-static {v5, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_14

    .line 76
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f0803fd

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_14
    if-eqz p3, :cond_15

    .line 77
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v6, 0x7f13007d

    .line 78
    invoke-static {v5, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_15

    .line 79
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v4}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_15
    const v4, 0x7f0803fc

    if-eqz p3, :cond_16

    .line 80
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v6, 0x7f130609

    .line 81
    invoke-static {v5, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_16

    .line 82
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v4}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_16
    if-eqz p3, :cond_17

    .line 83
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v6, 0x7f130600

    .line 84
    invoke-static {v5, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_17

    .line 85
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f0803e7

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_17
    if-eqz p3, :cond_19

    .line 86
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v6, 0x7f130227

    .line 87
    invoke-static {v5, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_18

    .line 88
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v6, 0x7f13020e

    .line 89
    invoke-static {v5, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_19

    .line 90
    :cond_18
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f080295

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_19
    if-eqz p3, :cond_1a

    .line 91
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v6, 0x7f1301ed

    .line 92
    invoke-static {v5, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1a

    .line 93
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_1a
    const v5, 0x7f0803dd

    if-eqz p3, :cond_1b

    .line 94
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v7, 0x7f1303a2

    .line 95
    invoke-static {v6, v7}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1b

    .line 96
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v5}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_1b
    if-eqz p3, :cond_1c

    .line 97
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v7, 0x7f1305f3

    .line 98
    invoke-static {v6, v7}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1c

    .line 99
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v4}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_1c
    const v4, 0x7f0803e0

    if-eqz p3, :cond_1d

    .line 100
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v7, 0x7f1300b2

    .line 101
    invoke-static {v6, v7}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1d

    .line 102
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v4}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_1d
    if-eqz p3, :cond_1e

    .line 103
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v7, 0x7f1300b3

    .line 104
    invoke-static {v6, v7}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1e

    .line 105
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v4}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_1e
    if-eqz p3, :cond_1f

    .line 106
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v6, 0x7f13058b

    .line 107
    invoke-static {v4, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1f

    .line 108
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_1f
    if-eqz p3, :cond_20

    .line 109
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f130059

    .line 110
    invoke-static {v2, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_20

    .line 111
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_20
    const v0, 0x7f0803cf

    if-eqz p3, :cond_21

    .line 112
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f130058

    .line 113
    invoke-static {v2, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_21

    .line 114
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_21
    if-eqz p3, :cond_22

    .line 115
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f1306cf

    .line 116
    invoke-static {v2, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_22

    .line 117
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f080400

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_22
    if-eqz p3, :cond_23

    .line 118
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f1300a8

    .line 119
    invoke-static {v2, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_23

    .line 120
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f080090

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_23
    if-eqz p3, :cond_24

    .line 121
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v4, 0x7f130047

    .line 122
    invoke-static {v2, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_24

    .line 123
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_24
    if-eqz p3, :cond_25

    .line 124
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v2, 0x7f1301a4

    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_25

    .line 125
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f080218

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_25
    if-eqz p3, :cond_26

    .line 126
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v2, 0x7f13024b

    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_26

    .line 127
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_26
    if-eqz p3, :cond_27

    .line 128
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v2, 0x7f130152

    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_27

    .line 129
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f08054c

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto/16 :goto_2

    :cond_27
    if-eqz p3, :cond_28

    .line 130
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v2, 0x7f13060c

    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_28

    .line 131
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1, v1, v5}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto :goto_2

    :cond_28
    if-eqz p3, :cond_29

    .line 132
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v2, 0x7f130312

    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_29

    .line 133
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f0803ea

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto :goto_2

    :cond_29
    if-eqz p3, :cond_2a

    .line 134
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v2, 0x7f1304a7

    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2a

    .line 135
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p3

    invoke-virtual {p3, v1, p1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    goto :goto_2

    :cond_2a
    if-eqz p3, :cond_2b

    .line 136
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    const v2, 0x7f130207

    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_2b

    .line 137
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    const p3, 0x7f08022d

    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 138
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;->mContext:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/DialogAdapter;->getSkinColor()I

    move-result p3

    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getColor(I)I

    move-result p1

    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setColorFilter(I)V

    goto :goto_2

    .line 139
    :cond_2b
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p3

    invoke-virtual {p3, v1, p1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    :cond_2c
    :goto_2
    return-object p2
.end method
