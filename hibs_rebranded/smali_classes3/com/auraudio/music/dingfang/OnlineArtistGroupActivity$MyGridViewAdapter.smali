.class Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyGridViewAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter$ViewHolder;
    }
.end annotation


# instance fields
.field private list_songers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;->list_songers:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;->list_songers:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;->list_songers:Ljava/util/List;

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
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 4
    .line 5
    invoke-virtual {p2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const p3, 0x7f0d0117

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance p3, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter$ViewHolder;

    .line 22
    .line 23
    invoke-direct {p3, p0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter$ViewHolder;-><init>(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;)V

    .line 24
    .line 25
    .line 26
    const v0, 0x7f0a0017

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/ImageView;

    .line 34
    .line 35
    iput-object v0, p3, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter$ViewHolder;->a_img:Landroid/widget/ImageView;

    .line 36
    .line 37
    const v0, 0x7f0a0016

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v0, p3, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter$ViewHolder;->a_count:Landroid/widget/TextView;

    .line 47
    .line 48
    const v0, 0x7f0a0019

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v0, p3, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter$ViewHolder;->a_name:Landroid/widget/TextView;

    .line 58
    .line 59
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    check-cast p3, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter$ViewHolder;

    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 69
    .line 70
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$300(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Lcom/auraudio/music/dingfang/ClassifyInfo;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 77
    .line 78
    invoke-static {v0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;->list_songers:Ljava/util/List;

    .line 83
    .line 84
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;

    .line 89
    .line 90
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->getSmallimg()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v0, v1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    const v1, 0x7f080491

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v1}, LI2/f;->x0(I)LI2/f;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    sget-object v1, LO2/c;->f:LO2/c;

    .line 106
    .line 107
    invoke-virtual {v0, v1}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iget-object v1, p3, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter$ViewHolder;->a_img:Landroid/widget/ImageView;

    .line 112
    .line 113
    invoke-virtual {v0, v1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 114
    .line 115
    .line 116
    iget-object v0, p3, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter$ViewHolder;->a_name:Landroid/widget/TextView;

    .line 117
    .line 118
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;->list_songers:Ljava/util/List;

    .line 119
    .line 120
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->getName()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 131
    .line 132
    .line 133
    iget-object p1, p3, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter$ViewHolder;->a_count:Landroid/widget/TextView;

    .line 134
    .line 135
    const/16 p3, 0x8

    .line 136
    .line 137
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 138
    .line 139
    .line 140
    :cond_1
    return-object p2
.end method

.method public serDatas(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;->list_songers:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
