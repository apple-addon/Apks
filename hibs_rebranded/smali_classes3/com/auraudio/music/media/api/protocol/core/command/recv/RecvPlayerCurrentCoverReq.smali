.class public Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq;
.super Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvBase;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/ParameterGetter;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;
    }
.end annotation


# instance fields
.field private req:Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;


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
    const-class p3, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;

    .line 14
    .line 15
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/tools/GsonUtil;->parseJsonStrToObj(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq;->req:Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;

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
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq;->req:Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;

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
    const-string v0, "page"

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq;->req:Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;->access$000(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;)I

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
    const-string v0, "pageSize"

    .line 47
    .line 48
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq;->req:Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;->access$100(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;)I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    return-object p1

    .line 65
    :cond_2
    const-string v0, "id"

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    iget-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq;->req:Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;

    .line 74
    .line 75
    invoke-static {p1}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;->access$200(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvPlayerCurrentCoverReq$ReqParams;)J

    .line 76
    .line 77
    .line 78
    move-result-wide v0

    .line 79
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    return-object p1

    .line 84
    :cond_3
    return-object v1
.end method
