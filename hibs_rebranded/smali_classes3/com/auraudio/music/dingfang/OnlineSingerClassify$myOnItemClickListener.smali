.class Lcom/auraudio/music/dingfang/OnlineSingerClassify$myOnItemClickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/OnlineSingerClassify;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "myOnItemClickListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineSingerClassify;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$myOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$myOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 4
    .line 5
    const-class p4, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 6
    .line 7
    invoke-direct {p1, p2, p4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$myOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 11
    .line 12
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$100(Lcom/auraudio/music/dingfang/OnlineSingerClassify;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Lcom/auraudio/music/dingfang/SingerClassifyInfo;

    .line 21
    .line 22
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/SingerClassifyInfo;->getId()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    const-string p4, "ClassifyID"

    .line 27
    .line 28
    invoke-virtual {p1, p4, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$myOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 32
    .line 33
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineSingerClassify;->access$100(Lcom/auraudio/music/dingfang/OnlineSingerClassify;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    check-cast p2, Lcom/auraudio/music/dingfang/SingerClassifyInfo;

    .line 42
    .line 43
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/SingerClassifyInfo;->getName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    const-string p3, "name"

    .line 48
    .line 49
    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 50
    .line 51
    .line 52
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineSingerClassify$myOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 53
    .line 54
    invoke-virtual {p2, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
