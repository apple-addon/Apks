.class Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->getArtistListByGroudId(JII)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$5;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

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
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Lcom/google/gson/Gson;

    .line 4
    .line 5
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$5;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const-class v1, Lcom/auraudio/music/dingfang/ClassifyInfo;

    .line 15
    .line 16
    invoke-virtual {p1, p2, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/auraudio/music/dingfang/ClassifyInfo;

    .line 21
    .line 22
    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$302(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;Lcom/auraudio/music/dingfang/ClassifyInfo;)Lcom/auraudio/music/dingfang/ClassifyInfo;

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$5;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$000(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Ljava/util/ArrayList;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$5;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 32
    .line 33
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$300(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Lcom/auraudio/music/dingfang/ClassifyInfo;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    iget-object p2, p2, Lcom/auraudio/music/dingfang/ClassifyInfo;->list:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$5;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$600(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$5;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 49
    .line 50
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$300(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Lcom/auraudio/music/dingfang/ClassifyInfo;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    iget-object p2, p2, Lcom/auraudio/music/dingfang/ClassifyInfo;->list:Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$MyGridViewAdapter;->serDatas(Ljava/util/List;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$5;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 60
    .line 61
    const/4 p2, 0x0

    .line 62
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$502(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;Z)Z

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$5;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 66
    .line 67
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$700(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Landroid/widget/ProgressBar;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const/16 p2, 0x8

    .line 72
    .line 73
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 74
    .line 75
    .line 76
    :cond_0
    return-void
.end method
