.class Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2$1;
.super Lcom/bumptech/glide/request/target/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;->onSuccess(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2$1;->this$1:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/bumptech/glide/request/target/c;-><init>(Landroid/widget/ImageView;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public setResource(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2$1;->this$1:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;

    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-static {v0, p1}, LP/m;->a(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)LP/l;

    move-result-object p1

    const/4 v0, 0x1

    .line 4
    invoke-virtual {p1, v0}, LP/l;->l(Z)V

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2$1;->this$1:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;

    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$100(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Landroid/widget/ImageView;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public bridge synthetic setResource(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$2$1;->setResource(Landroid/graphics/Bitmap;)V

    return-void
.end method
