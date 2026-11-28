.class Lcom/auraudio/music/tools/APPSettingTool$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/APPSettingTool;->initRoonServer()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field D:Loa/c;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private cancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/APPSettingTool$5;->D:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/APPSettingTool$5;->D:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/APPSettingTool$5;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/APPSettingTool$5;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onNext(Ljava/lang/Long;)V
    .locals 1

    .line 2
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    move-result-object p1

    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->access$000()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getRoonJsonConfig(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/hiby/music/roon/RoonServer;->startRaatService(Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/APPSettingTool$5;->onNext(Ljava/lang/Long;)V

    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/APPSettingTool$5;->D:Loa/c;

    .line 2
    .line 3
    return-void
.end method
