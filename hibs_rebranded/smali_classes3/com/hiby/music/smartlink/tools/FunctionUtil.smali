.class public Lcom/hiby/music/smartlink/tools/FunctionUtil;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static mInstance:Lcom/hiby/music/smartlink/tools/FunctionUtil;


# instance fields
.field private isAppDebugMode:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/tools/FunctionUtil;->isAppDebugMode:Z

    .line 6
    .line 7
    return-void
.end method

.method public static getInstance()Lcom/hiby/music/smartlink/tools/FunctionUtil;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/tools/FunctionUtil;->mInstance:Lcom/hiby/music/smartlink/tools/FunctionUtil;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/hiby/music/smartlink/tools/FunctionUtil;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/hiby/music/smartlink/tools/FunctionUtil;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/hiby/music/smartlink/tools/FunctionUtil;->mInstance:Lcom/hiby/music/smartlink/tools/FunctionUtil;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/hiby/music/smartlink/tools/FunctionUtil;->mInstance:Lcom/hiby/music/smartlink/tools/FunctionUtil;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public checkIsEnableHeartbeatCheck()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public isAppDebugMode()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/tools/FunctionUtil;->isAppDebugMode:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAppDebugMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/tools/FunctionUtil;->isAppDebugMode:Z

    .line 2
    .line 3
    return-void
.end method
