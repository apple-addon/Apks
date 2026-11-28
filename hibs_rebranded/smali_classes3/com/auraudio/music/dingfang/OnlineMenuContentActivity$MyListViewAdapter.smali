.class Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyListViewAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;
    }
.end annotation


# instance fields
.field private albumListAdapter:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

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
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->albumListAdapter:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->setData(Ljava/util/List;)V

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
            "Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->albumListAdapter:Ljava/util/List;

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


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->albumListAdapter:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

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
    const p3, 0x7f0d01a2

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
    new-instance p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;

    .line 22
    .line 23
    invoke-direct {p3, p0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;-><init>(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;)V

    .line 24
    .line 25
    .line 26
    const v0, 0x7f0a04b4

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
    iput-object v0, p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;->singerclassify_title_iv:Landroid/widget/ImageView;

    .line 36
    .line 37
    const v0, 0x7f0a04b5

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
    iput-object v0, p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 47
    .line 48
    const v0, 0x7f0a04b7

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
    iput-object v0, p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;->singerclassify_title_tv:Landroid/widget/TextView;

    .line 58
    .line 59
    const v0, 0x7f0a01fb

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iput-object v0, p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;->view_container_format:Landroid/view/View;

    .line 67
    .line 68
    const v0, 0x7f0a06cc

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Landroid/widget/ImageView;

    .line 76
    .line 77
    iput-object v0, p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;->singerclassify_arrow:Landroid/widget/ImageView;

    .line 78
    .line 79
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    check-cast p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;

    .line 88
    .line 89
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 90
    .line 91
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->albumListAdapter:Ljava/util/List;

    .line 92
    .line 93
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;

    .line 98
    .line 99
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;->getSmallimg()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    iget-object v2, p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;->singerclassify_title_iv:Landroid/widget/ImageView;

    .line 104
    .line 105
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$1200(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 106
    .line 107
    .line 108
    iget-object v0, p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 109
    .line 110
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->albumListAdapter:Ljava/util/List;

    .line 111
    .line 112
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    check-cast v1, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;

    .line 117
    .line 118
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;->getName()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;->singerclassify_title_tv:Landroid/widget/TextView;

    .line 126
    .line 127
    new-instance v1, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->albumListAdapter:Ljava/util/List;

    .line 133
    .line 134
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    check-cast v2, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;

    .line 139
    .line 140
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;->getArtist()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v2, ""

    .line 148
    .line 149
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 157
    .line 158
    .line 159
    iget-object v0, p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;->view_container_format:Landroid/view/View;

    .line 160
    .line 161
    const/16 v1, 0x8

    .line 162
    .line 163
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 164
    .line 165
    .line 166
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    iget-object v1, p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;->singerclassify_arrow:Landroid/widget/ImageView;

    .line 171
    .line 172
    const v2, 0x7f080429

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 176
    .line 177
    .line 178
    iget-object v0, p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;->singerclassify_arrow:Landroid/widget/ImageView;

    .line 179
    .line 180
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$1;

    .line 181
    .line 182
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$1;-><init>(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;I)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 186
    .line 187
    .line 188
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    if-eqz p1, :cond_1

    .line 197
    .line 198
    iget-object p1, p3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter$ViewHolder;->singerclassify_arrow:Landroid/widget/ImageView;

    .line 199
    .line 200
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 201
    .line 202
    const v0, 0x7f130113

    .line 203
    .line 204
    .line 205
    invoke-virtual {p3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p3

    .line 209
    invoke-virtual {p1, p3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 210
    .line 211
    .line 212
    :cond_1
    return-object p2
.end method
