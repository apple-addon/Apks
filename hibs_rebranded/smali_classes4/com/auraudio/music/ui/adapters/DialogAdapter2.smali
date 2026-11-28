.class public Lcom/auraudio/music/ui/adapters/DialogAdapter2;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;
    }
.end annotation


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
            "Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;",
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
            "Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowLine_end:Z

    const/4 v1, 0x1

    .line 3
    iput-boolean v1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowLeft_ic:Z

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mContext:Landroid/content/Context;

    .line 5
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mItems:Ljava/util/List;

    .line 6
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mInflater:Landroid/view/LayoutInflater;

    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowingPlaylist:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/List;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;",
            ">;Z)V"
        }
    .end annotation

    .line 8
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowLine_end:Z

    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowLeft_ic:Z

    .line 11
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mContext:Landroid/content/Context;

    .line 12
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mItems:Ljava/util/List;

    .line 13
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mInflater:Landroid/view/LayoutInflater;

    .line 14
    iput-boolean p3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowingPlaylist:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/List;ZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;",
            ">;ZZ)V"
        }
    .end annotation

    .line 15
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowLine_end:Z

    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowLeft_ic:Z

    .line 18
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mContext:Landroid/content/Context;

    .line 19
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mItems:Ljava/util/List;

    .line 20
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mInflater:Landroid/view/LayoutInflater;

    .line 21
    iput-boolean p3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowingPlaylist:Z

    .line 22
    iput-boolean p4, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowLine_end:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/List;ZZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;",
            ">;ZZZ)V"
        }
    .end annotation

    .line 23
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    const/4 v0, 0x0

    .line 24
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowLine_end:Z

    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowLeft_ic:Z

    .line 26
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mContext:Landroid/content/Context;

    .line 27
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mItems:Ljava/util/List;

    .line 28
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mInflater:Landroid/view/LayoutInflater;

    .line 29
    iput-boolean p3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowingPlaylist:Z

    .line 30
    iput-boolean p4, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowLine_end:Z

    .line 31
    iput-boolean p5, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowLeft_ic:Z

    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mItems:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mItems:Ljava/util/List;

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
    .locals 6

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mInflater:Landroid/view/LayoutInflater;

    .line 4
    .line 5
    const p3, 0x7f0d01ae

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    :cond_0
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mItems:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    check-cast p3, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;

    .line 20
    .line 21
    const v0, 0x7f0a022f

    .line 22
    .line 23
    .line 24
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/widget/TextView;

    .line 29
    .line 30
    const v1, 0x7f0a0230

    .line 31
    .line 32
    .line 33
    invoke-static {p2, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Landroid/widget/ImageView;

    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const v3, 0x7f080177

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v1, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 47
    .line 48
    .line 49
    iget-boolean v2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowLeft_ic:Z

    .line 50
    .line 51
    const/16 v3, 0x8

    .line 52
    .line 53
    const/4 v4, 0x0

    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/16 v2, 0x8

    .line 59
    .line 60
    :goto_0
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    const v2, 0x7f0a025d

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->mItems:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    add-int/lit8 v5, v5, -0x1

    .line 77
    .line 78
    if-ne v5, p1, :cond_2

    .line 79
    .line 80
    iget-boolean p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowLine_end:Z

    .line 81
    .line 82
    if-nez p1, :cond_2

    .line 83
    .line 84
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 89
    .line 90
    .line 91
    :goto_1
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;->text:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 94
    .line 95
    .line 96
    iget-boolean p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2;->isShowingPlaylist:Z

    .line 97
    .line 98
    if-nez p1, :cond_4

    .line 99
    .line 100
    iget p1, p3, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;->icResId:I

    .line 101
    .line 102
    if-eqz p1, :cond_3

    .line 103
    .line 104
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    iget p3, p3, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;->icResId:I

    .line 109
    .line 110
    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const p3, 0x7f0803fe

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, v1, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 122
    .line 123
    .line 124
    :cond_4
    :goto_2
    return-object p2
.end method
