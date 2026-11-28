.class Lcom/auraudio/music/dingfang/ClassifyActivity$mOnItemClickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/ClassifyActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "mOnItemClickListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$mOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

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
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$mOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 4
    .line 5
    const-class p4, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 6
    .line 7
    invoke-direct {p1, p2, p4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    new-instance p2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object p4, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$mOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 16
    .line 17
    invoke-static {p4}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    iget-object p4, p4, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    check-cast p3, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;

    .line 28
    .line 29
    invoke-virtual {p3}, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;->getId()J

    .line 30
    .line 31
    .line 32
    move-result-wide p3

    .line 33
    invoke-virtual {p2, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p3, ""

    .line 37
    .line 38
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const-string p3, "contentid"

    .line 46
    .line 47
    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 48
    .line 49
    .line 50
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$mOnItemClickListener;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 51
    .line 52
    invoke-virtual {p2, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
