.class Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyListViewAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;
    }
.end annotation


# instance fields
.field private albumList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/CustomPlaylistInfo;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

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
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;->albumList:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;->setData(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private setData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/CustomPlaylistInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;->albumList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;->albumList:Ljava/util/List;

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


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;->albumList:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;->albumList:Ljava/util/List;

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

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 4

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 4
    .line 5
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const p3, 0x7f0d0188

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    new-instance p3, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;

    .line 18
    .line 19
    invoke-direct {p3, p0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;-><init>(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;)V

    .line 20
    .line 21
    .line 22
    const v0, 0x7f0a04b4

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroid/widget/ImageView;

    .line 30
    .line 31
    iput-object v0, p3, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;->singerclassify_title_iv:Landroid/widget/ImageView;

    .line 32
    .line 33
    const v0, 0x7f0a04b5

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/widget/TextView;

    .line 41
    .line 42
    iput-object v0, p3, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 43
    .line 44
    const v0, 0x7f0a04b7

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Landroid/widget/TextView;

    .line 52
    .line 53
    iput-object v0, p3, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;->singerclassify_title_tv:Landroid/widget/TextView;

    .line 54
    .line 55
    const v0, 0x7f0a06cc

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/ImageView;

    .line 63
    .line 64
    iput-object v0, p3, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;->singerclassify_arrow:Landroid/widget/ImageView;

    .line 65
    .line 66
    const v0, 0x7f0a01fb

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Landroid/widget/LinearLayout;

    .line 74
    .line 75
    iput-object v0, p3, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;->container_songformat:Landroid/widget/LinearLayout;

    .line 76
    .line 77
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    check-cast p3, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;

    .line 86
    .line 87
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 88
    .line 89
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$700(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;

    .line 98
    .line 99
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 100
    .line 101
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;->imgurl()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    iget-object v3, p3, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;->singerclassify_title_iv:Landroid/widget/ImageView;

    .line 106
    .line 107
    invoke-static {v1, v2, v3}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$1000(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 108
    .line 109
    .line 110
    iget-object v1, p3, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;->singerclassify_arrow:Landroid/widget/ImageView;

    .line 111
    .line 112
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 113
    .line 114
    .line 115
    iget-object v1, p3, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;->singerclassify_arrow:Landroid/widget/ImageView;

    .line 116
    .line 117
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {v1, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    iget-object p1, p3, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 125
    .line 126
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;->name()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 131
    .line 132
    .line 133
    iget-object p1, p3, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter$ViewHolder;->singerclassify_title_tv:Landroid/widget/TextView;

    .line 134
    .line 135
    new-instance p3, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;->count()I

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v0, "\u9996\u6b4c\u66f2"

    .line 148
    .line 149
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p3

    .line 156
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 157
    .line 158
    .line 159
    return-object p2
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;->access$700(Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiCustomPlaylistActivity;

    .line 24
    .line 25
    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showOptionMenuForCustomPlaylist(Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
