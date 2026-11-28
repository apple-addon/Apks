.class public Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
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

.field public final synthetic b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d$a;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d$a;->a:I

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d$a;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->x3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget p1, p1, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$e;->b:I

    .line 10
    .line 11
    iget v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d$a;->a:I

    .line 12
    .line 13
    if-ne p1, v0, :cond_1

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d$a;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;

    .line 26
    .line 27
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivity()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->play()Z

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void

    .line 41
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d$a;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;

    .line 42
    .line 43
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 44
    .line 45
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->y3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;I)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d$a;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;

    .line 49
    .line 50
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 51
    .line 52
    iget v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d$a;->a:I

    .line 53
    .line 54
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->z3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;I)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d$a;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d;->a:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 4
    .line 5
    const v0, 0x7f1306d2

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$d$a;->a(Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
