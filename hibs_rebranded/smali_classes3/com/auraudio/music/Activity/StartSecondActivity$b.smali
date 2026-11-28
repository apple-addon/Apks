.class public Lcom/auraudio/music/Activity/StartSecondActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/StartSecondActivity;->x3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/StartSecondActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/StartSecondActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/StartSecondActivity$b;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getImageError()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductAP200()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StartSecondActivity$b;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 15
    .line 16
    new-instance v1, Lcom/auraudio/music/Activity/StartSecondActivity$b$d;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/StartSecondActivity$b$d;-><init>(Lcom/auraudio/music/Activity/StartSecondActivity$b;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StartSecondActivity$b;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/Activity/StartSecondActivity;->v3(Lcom/auraudio/music/Activity/StartSecondActivity;)LP6/c;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, LP6/c;->r()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public onError()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductAP200()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StartSecondActivity$b;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 15
    .line 16
    new-instance v1, Lcom/auraudio/music/Activity/StartSecondActivity$b$c;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/StartSecondActivity$b$c;-><init>(Lcom/auraudio/music/Activity/StartSecondActivity$b;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StartSecondActivity$b;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/Activity/StartSecondActivity;->v3(Lcom/auraudio/music/Activity/StartSecondActivity;)LP6/c;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, LP6/c;->r()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public setimageView(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductAP200()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StartSecondActivity$b;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 15
    .line 16
    new-instance v1, Lcom/auraudio/music/Activity/StartSecondActivity$b$b;

    .line 17
    .line 18
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Activity/StartSecondActivity$b$b;-><init>(Lcom/auraudio/music/Activity/StartSecondActivity$b;Landroid/graphics/Bitmap;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/StartSecondActivity$b;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/Activity/StartSecondActivity;->v3(Lcom/auraudio/music/Activity/StartSecondActivity;)LP6/c;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, LP6/c;->r()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public showOldImageView()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductAP200()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StartSecondActivity$b;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 15
    .line 16
    new-instance v1, Lcom/auraudio/music/Activity/StartSecondActivity$b$a;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/StartSecondActivity$b$a;-><init>(Lcom/auraudio/music/Activity/StartSecondActivity$b;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StartSecondActivity$b;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/Activity/StartSecondActivity;->v3(Lcom/auraudio/music/Activity/StartSecondActivity;)LP6/c;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, LP6/c;->r()V

    .line 32
    .line 33
    .line 34
    return-void
.end method
