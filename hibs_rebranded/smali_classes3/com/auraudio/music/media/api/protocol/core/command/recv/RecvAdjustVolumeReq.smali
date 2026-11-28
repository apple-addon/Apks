.class public Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq;
.super Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/ParameterGetter;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq$ReqParams;
    }
.end annotation


# instance fields
.field private req:Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq$ReqParams;


# direct methods
.method public constructor <init>([B[BI)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;-><init>([B[BI)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/lang/String;

    .line 5
    .line 6
    invoke-direct {p1, p2}, Ljava/lang/String;-><init>([B)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/GsonUtil;->getInstance()Lcom/auraudio/music/tools/GsonUtil;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const-class p3, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq$ReqParams;

    .line 14
    .line 15
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/tools/GsonUtil;->parseJsonStrToObj(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq$ReqParams;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq;->req:Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq$ReqParams;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public getValue(Ljava/lang/String;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "getValue: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq;->req:Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq$ReqParams;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    return-object v1

    .line 27
    :cond_0
    const-string v0, "delta"

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq;->req:Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq$ReqParams;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq$ReqParams;->access$000(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAdjustVolumeReq$ReqParams;)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1

    .line 46
    :cond_1
    return-object v1
.end method
