.class public abstract Lcom/auraudio/music/smartplayer/meta/playlist/Component;
.super Landroid/os/HandlerThread;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;,
        Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;
    }
.end annotation


# static fields
.field public static final ERR_SUCCESS:I = 0x0

.field public static final ERR_UNKNOWN:I = -0x64

.field private static final MSG_START_UPDATE:I = 0x1

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field protected mComponentManager:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

.field protected mContext:Landroid/content/Context;

.field protected mH:Landroid/os/Handler;

.field private mRunning:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->mRunning:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public checkUpdate()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->mComponentManager:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->componentName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->getComponentVersion(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "checkUpdate oldVersion:"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, " ;version:"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->version()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v2, "lwp"

    .line 41
    .line 42
    invoke-static {v2, v1}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->version()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-le v1, v0, :cond_0

    .line 50
    .line 51
    const/4 v0, 0x1

    .line 52
    return v0

    .line 53
    :cond_0
    const/4 v0, 0x0

    .line 54
    return v0
.end method

.method public componentInit(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->onInit(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public abstract componentName()Ljava/lang/String;
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 4

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->logger:Lorg/apache/log4j/Logger;

    .line 7
    .line 8
    new-instance v2, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v3, "unknown msg "

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget p1, p1, Landroid/os/Message;->what:I

    .line 19
    .line 20
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 32
    .line 33
    iget v2, p1, Landroid/os/Message;->arg2:I

    .line 34
    .line 35
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;

    .line 38
    .line 39
    invoke-virtual {p0, v0, v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->onUpdate(IILcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    return v1
.end method

.method public abstract isAvailable()Z
.end method

.method public notifyUpdateComplete(Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;->onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/Component;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public notifyUpdateError(Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;I)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;->onError(Lcom/auraudio/music/smartplayer/meta/playlist/Component;I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public notifyUpdateProgress(Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;->onProgress(Lcom/auraudio/music/smartplayer/meta/playlist/Component;Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public notifyUpdateStart(Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;->onStart(Lcom/auraudio/music/smartplayer/meta/playlist/Component;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onInit(Landroid/content/Context;)V
    .locals 0

    return-void
.end method

.method public onStart()V
    .locals 0

    return-void
.end method

.method public onStop()V
    .locals 0

    return-void
.end method

.method public abstract onUpdate(IILcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;)V
.end method

.method public setComponentManager(Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->mComponentManager:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public startComponent()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public stopComponent()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->onStop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public update(Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->mComponentManager:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->componentName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->getComponentVersion(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->version()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0, v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->onUpdate(IILcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public abstract version()I
.end method
