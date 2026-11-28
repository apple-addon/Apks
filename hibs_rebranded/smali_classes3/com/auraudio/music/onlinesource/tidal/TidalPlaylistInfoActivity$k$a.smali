.class public Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k$a;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k$a;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k$a;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->z3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;)Lo6/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget p1, p1, Lo6/g;->c:I

    .line 10
    .line 11
    iget v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k$a;->a:I

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k$a;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;

    .line 26
    .line 27
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivity()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k$a;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;

    .line 34
    .line 35
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 36
    .line 37
    iget v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k$a;->a:I

    .line 38
    .line 39
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;->x3(Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;I)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onError: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v0, "TidalPlaylistInfoActivi"

    .line 23
    .line 24
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k$a;->b:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;

    .line 28
    .line 29
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k;->a:Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 30
    .line 31
    const v0, 0x7f1306d2

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity$k$a;->a(Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
