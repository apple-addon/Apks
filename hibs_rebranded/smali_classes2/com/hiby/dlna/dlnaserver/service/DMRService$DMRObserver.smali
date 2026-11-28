.class Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/dlna/dlnaserver/service/DMRService$IDMRObserver;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/dlna/dlnaserver/service/DMRService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DMRObserver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;


# direct methods
.method private constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMRService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMRService;Lcom/hiby/dlna/dlnaserver/service/DMRService$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMRService;)V

    return-void
.end method


# virtual methods
.method public getPosition()I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 3
    .line 4
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 11
    .line 12
    invoke-interface {v1}, Lcom/hiby/dlna/dlnaserver/IDMRCallback;->getPosition()I

    .line 13
    .line 14
    .line 15
    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    :catch_0
    :cond_0
    return v0
.end method

.method public pause()I
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 3
    .line 4
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 11
    .line 12
    invoke-interface {v1}, Lcom/hiby/dlna/dlnaserver/IDMRCallback;->pause()I

    .line 13
    .line 14
    .line 15
    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    :catch_0
    :cond_0
    return v0
.end method

.method public play()I
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 3
    .line 4
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 11
    .line 12
    invoke-interface {v1}, Lcom/hiby/dlna/dlnaserver/IDMRCallback;->play()I

    .line 13
    .line 14
    .line 15
    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    :catch_0
    :cond_0
    return v0
.end method

.method public seek(Ljava/lang/String;)I
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 3
    .line 4
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 11
    .line 12
    invoke-interface {v1, p1}, Lcom/hiby/dlna/dlnaserver/IDMRCallback;->seek(Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return p1

    .line 17
    :catch_0
    :cond_0
    return v0
.end method

.method public setDataSource(Ljava/lang/String;)I
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 3
    .line 4
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 11
    .line 12
    invoke-interface {v1, p1}, Lcom/hiby/dlna/dlnaserver/IDMRCallback;->setDataSource(Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return p1

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 18
    .line 19
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    return v0

    .line 24
    :cond_1
    :try_start_1
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 25
    .line 26
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 27
    .line 28
    invoke-interface {v1, p1}, Lcom/hiby/dlna/dlnaserver/IDMRCallback;->setDataSource(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 32
    return p1

    .line 33
    :catch_0
    return v0
.end method

.method public setShowDatainfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
    .locals 7

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 8
    .line 9
    iget-object v1, v0, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 10
    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move-object v4, p3

    .line 14
    move-object v5, p4

    .line 15
    move-object v6, p5

    .line 16
    invoke-interface/range {v1 .. v6}, Lcom/hiby/dlna/dlnaserver/IDMRCallback;->setShowDatainfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    return p1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return p1

    .line 23
    :catch_0
    const/4 p1, -0x1

    .line 24
    return p1
.end method

.method public stop()I
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 3
    .line 4
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMRService$DMRObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMRService;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/service/DMRService;->outDMRCallback:Lcom/hiby/dlna/dlnaserver/IDMRCallback;

    .line 11
    .line 12
    invoke-interface {v1}, Lcom/hiby/dlna/dlnaserver/IDMRCallback;->stop()I

    .line 13
    .line 14
    .line 15
    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    :catch_0
    :cond_0
    return v0
.end method
