.class Lcom/auraudio/music/dingfang/OnlineSingerClassify$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineSingerClassify;->testGetArtistGroup()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineSingerClassify;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$1;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$000()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "code = "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v2, ", data="

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    const/16 v0, 0x8

    .line 38
    .line 39
    if-nez p1, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$1;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 42
    .line 43
    check-cast p2, Lorg/json/JSONArray;

    .line 44
    .line 45
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$200(Lcom/auraudio/music/dingfang/OnlineSingerClassify;Lorg/json/JSONArray;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$102(Lcom/auraudio/music/dingfang/OnlineSingerClassify;Ljava/util/List;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$1;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$300(Lcom/auraudio/music/dingfang/OnlineSingerClassify;)Lcom/auraudio/music/dingfang/OnlineSingerClassify$MyListViewAdapter;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$1;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$400(Lcom/auraudio/music/dingfang/OnlineSingerClassify;)Landroid/widget/ListView;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const/4 p2, 0x0

    .line 68
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$1;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 72
    .line 73
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$500(Lcom/auraudio/music/dingfang/OnlineSingerClassify;)Landroid/widget/ProgressBar;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 78
    .line 79
    .line 80
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$000()Lorg/apache/log4j/Logger;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testGetArtistGroup Success !!!!!!!!!!!!!!!"

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$1;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 91
    .line 92
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$500(Lcom/auraudio/music/dingfang/OnlineSingerClassify;)Landroid/widget/ProgressBar;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 97
    .line 98
    .line 99
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$000()Lorg/apache/log4j/Logger;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testGetArtistGroup error !!!!!!!!!!!!!!!"

    .line 104
    .line 105
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :goto_0
    return-void
.end method
