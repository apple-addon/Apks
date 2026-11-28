.class Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/OnlineSingerClassify;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyListViewAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter$ViewHolder;
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineSingerClassify;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$100(Lcom/auraudio/music/dingfang/OnlineSingerClassify;)Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$100(Lcom/auraudio/music/dingfang/OnlineSingerClassify;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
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
    new-instance p2, Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter$ViewHolder;

    .line 4
    .line 5
    invoke-direct {p2, p0}, Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter$ViewHolder;-><init>(Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter;)V

    .line 6
    .line 7
    .line 8
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 9
    .line 10
    invoke-virtual {p3}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    invoke-static {p3}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    const v0, 0x7f0d011f

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p3, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    const v0, 0x7f0a07c2

    .line 27
    .line 28
    .line 29
    invoke-virtual {p3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/TextView;

    .line 34
    .line 35
    const v1, 0x7f0a07be

    .line 36
    .line 37
    .line 38
    invoke-virtual {p3, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroid/widget/ImageView;

    .line 43
    .line 44
    iput-object v0, p2, Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter$ViewHolder;->singerclassify_tv:Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v1, p2, Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter$ViewHolder;->singerclassify_iv:Landroid/widget/ImageView;

    .line 47
    .line 48
    invoke-virtual {p3, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    check-cast p3, Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter$ViewHolder;

    .line 57
    .line 58
    move-object v2, p3

    .line 59
    move-object p3, p2

    .line 60
    move-object p2, v2

    .line 61
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 62
    .line 63
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$100(Lcom/auraudio/music/dingfang/OnlineSingerClassify;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    iget-object p2, p2, Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter$ViewHolder;->singerclassify_tv:Landroid/widget/TextView;

    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 72
    .line 73
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$100(Lcom/auraudio/music/dingfang/OnlineSingerClassify;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Lcom/auraudio/music/dingfang/SingerClassifyInfo;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/SingerClassifyInfo;->getName()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 88
    .line 89
    .line 90
    :cond_1
    return-object p3
.end method
