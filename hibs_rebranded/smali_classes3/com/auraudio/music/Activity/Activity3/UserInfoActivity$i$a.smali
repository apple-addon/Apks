.class public Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$i$a;
.super Lcom/bumptech/glide/request/target/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$i;->a(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$i;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$i;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$i$a;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$i;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$i$a;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$i;

    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$i;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-static {v0, p1}, LP/m;->a(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)LP/l;

    move-result-object p1

    const/4 v0, 0x1

    .line 4
    invoke-virtual {p1, v0}, LP/l;->l(Z)V

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$i$a;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$i;

    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$i;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->U3(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;)Landroid/widget/ImageView;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public bridge synthetic setResource(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$i$a;->setResource(Landroid/graphics/Bitmap;)V

    return-void
.end method
