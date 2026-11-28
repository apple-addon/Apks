.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->onMultiClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

.field public final synthetic b:I

.field public final synthetic c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;

.field public final synthetic d:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;ILcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;->d:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;->a:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;->b:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;->a:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 6
    .line 7
    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;-><init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;->d:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;

    .line 13
    .line 14
    iget-object v1, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 15
    .line 16
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;->b:I

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->setDownloadListener(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->h(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;

    .line 30
    .line 31
    const-string v1, "wait_download"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->j(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;->d:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;

    .line 37
    .line 38
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 39
    .line 40
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;->b:I

    .line 41
    .line 42
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->n(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->addDownloadTask(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;->d:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;

    .line 54
    .line 55
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 56
    .line 57
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->g(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f$a;->d:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;

    .line 62
    .line 63
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 64
    .line 65
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->h(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const v1, 0x7f130655

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :goto_0
    return-void
.end method
