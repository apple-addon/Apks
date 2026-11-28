.class Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ShowContextMenu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ShowContextMenu"
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ShowContextMenu;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$GetA_P;

    .line 6
    .line 7
    iget p1, p1, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$GetA_P;->pos:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ShowContextMenu;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getDiskNum(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, -0x1

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ShowContextMenu;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 22
    .line 23
    iget-object v1, v1, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->getAlbumPosition(I)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ShowContextMenu;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 30
    .line 31
    iget-object v1, v1, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$1900(Lcom/auraudio/music/dingfang/ClassifyActivity;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lorg/json/JSONObject;

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    const/4 v3, 0x0

    .line 45
    :goto_0
    if-ge v3, v0, :cond_2

    .line 46
    .line 47
    iget-object v4, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ShowContextMenu;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 48
    .line 49
    iget-object v4, v4, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 50
    .line 51
    invoke-static {v4}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$1900(Lcom/auraudio/music/dingfang/ClassifyActivity;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-static {v4}, Lcom/auraudio/music/dingfang/OnlineAlbumDataTool;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    const/4 v5, 0x0

    .line 64
    :goto_1
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    if-ge v5, v6, :cond_1

    .line 69
    .line 70
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    check-cast v6, Ljava/util/List;

    .line 75
    .line 76
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    add-int/lit8 v6, v6, 0x1

    .line 81
    .line 82
    sub-int/2addr p1, v6

    .line 83
    add-int/lit8 v5, v5, 0x1

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter$ShowContextMenu;->this$1:Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 90
    .line 91
    iget-object v0, v0, Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 92
    .line 93
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showOptionMenuForOnlineAlbumInfo(Landroid/content/Context;Lorg/json/JSONObject;I)V

    .line 94
    .line 95
    .line 96
    return-void
.end method
