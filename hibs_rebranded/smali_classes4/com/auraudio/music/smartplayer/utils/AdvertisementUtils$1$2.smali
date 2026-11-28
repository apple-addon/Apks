.class Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LG2/o$b<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;

.field final synthetic val$wideUrl:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1$2;->this$0:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1$2;->val$wideUrl:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onResponse(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 2
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v1, "success get wide_bitmap -----"

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$202(Z)Z

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1$2;->this$0:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;->val$context:Landroid/content/Context;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$1200(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;->setimageView(Landroid/graphics/Bitmap;)V

    .line 7
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$700()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1$2;->val$wideUrl:Ljava/lang/String;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$600(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$702(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1$2;->this$0:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;->val$responsejson:Ljava/lang/String;

    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$700()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->saveBitmapFile(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1$2;->onResponse(Landroid/graphics/Bitmap;)V

    return-void
.end method
