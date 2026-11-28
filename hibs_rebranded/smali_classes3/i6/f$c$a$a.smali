.class public Li6/f$c$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li6/f$c$a;->isLogin()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Li6/f$c$a;


# direct methods
.method public constructor <init>(Li6/f$c$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li6/f$c$a$a;->a:Li6/f$c$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onLoad()V
    .locals 0

    .line 1
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 2

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 2
    .line 3
    iget-object p2, p0, Li6/f$c$a$a;->a:Li6/f$c$a;

    .line 4
    .line 5
    iget-object p2, p2, Li6/f$c$a;->c:Li6/f$c;

    .line 6
    .line 7
    iget-object p2, p2, Li6/f$c;->b:Li6/f;

    .line 8
    .line 9
    invoke-static {p2}, Li6/f;->g(Li6/f;)Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iget-object p3, p0, Li6/f$c$a$a;->a:Li6/f$c$a;

    .line 14
    .line 15
    iget p3, p3, Li6/f$c$a;->b:I

    .line 16
    .line 17
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-interface {p2, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Landroid/widget/ImageView;

    .line 26
    .line 27
    new-instance p3, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 28
    .line 29
    invoke-direct {p3, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;-><init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const v0, 0x7f0801c1

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 40
    .line 41
    .line 42
    new-instance p1, Li6/f$b;

    .line 43
    .line 44
    iget-object p2, p0, Li6/f$c$a$a;->a:Li6/f$c$a;

    .line 45
    .line 46
    iget-object p2, p2, Li6/f$c$a;->c:Li6/f$c;

    .line 47
    .line 48
    iget-object v0, p2, Li6/f$c;->b:Li6/f;

    .line 49
    .line 50
    invoke-static {p2}, Li6/f$c;->a(Li6/f$c;)Li6/f$d;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    const/4 v1, 0x0

    .line 55
    invoke-direct {p1, v0, p2, v1}, Li6/f$b;-><init>(Li6/f;Li6/f$d;Li6/f$a;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p3, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->setDownloadListener(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1, p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->addDownloadTask(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method
