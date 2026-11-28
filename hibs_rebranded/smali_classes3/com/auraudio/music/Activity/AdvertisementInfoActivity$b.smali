.class public Lcom/auraudio/music/Activity/AdvertisementInfoActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AdvertisementInfoActivity;->v3(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AdvertisementInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AdvertisementInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AdvertisementInfoActivity$b;->a:Lcom/auraudio/music/Activity/AdvertisementInfoActivity;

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
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AdvertisementInfoActivity$b;->a:Lcom/auraudio/music/Activity/AdvertisementInfoActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/AdvertisementInfoActivity;->u3(Lcom/auraudio/music/Activity/AdvertisementInfoActivity;)Landroid/webkit/WebView;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/webkit/WebView;->canGoBack()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/AdvertisementInfoActivity$b;->a:Lcom/auraudio/music/Activity/AdvertisementInfoActivity;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/Activity/AdvertisementInfoActivity;->u3(Lcom/auraudio/music/Activity/AdvertisementInfoActivity;)Landroid/webkit/WebView;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Landroid/webkit/WebView;->goBack()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AdvertisementInfoActivity$b;->a:Lcom/auraudio/music/Activity/AdvertisementInfoActivity;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method
