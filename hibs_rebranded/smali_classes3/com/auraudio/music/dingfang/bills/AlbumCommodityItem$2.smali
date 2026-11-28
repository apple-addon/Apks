.class Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->getMusicInfo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

.field final synthetic val$parseLong:J


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$2;->val$parseLong:J

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$000(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 10
    .line 11
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-wide v1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$2;->val$parseLong:J

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v1, ""

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "contentid"

    .line 34
    .line 35
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$2;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$000(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method
