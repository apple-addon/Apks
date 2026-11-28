.class public Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$c;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->L3(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/bumptech/glide/request/target/j<",
        "[B>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$c;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Lcom/bumptech/glide/request/target/j;-><init>(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a([BLi3/c;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Li3/c<",
            "-[B>;)V"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$c;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->E3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v0, 0x1

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$c;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 9
    .line 10
    invoke-static {p2, v0, v1}, Lcom/auraudio/music/tools/Util;->getSendHlPath(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;ZLandroid/content/Context;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p2, "[transferFilePath=]"

    .line 23
    .line 24
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$c;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 32
    .line 33
    invoke-static {v0, p2, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->F3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Ljava/lang/String;[B)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$c;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->K3()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$c;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const v0, 0x7f130210

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$c;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->K3()V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$c;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 23
    .line 24
    const/4 p2, 0x1

    .line 25
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->G3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;I)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, [B

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$c;->a([BLi3/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
