.class Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getUserProfile(ILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

.field final synthetic val$plantype:I


# direct methods
.method public constructor <init>(ILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$3;->val$plantype:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$3;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$3;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;->onError(ILjava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public success(Ljava/lang/Object;II)V
    .locals 4

    .line 1
    move-object p3, p1

    .line 2
    check-cast p3, Lorg/json/JSONObject;

    .line 3
    .line 4
    const-string v0, "accountNo"

    .line 5
    .line 6
    invoke-static {p3, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->access$102(J)J

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->access$100()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    const-wide/16 v2, -0x1

    .line 18
    .line 19
    cmp-long p3, v0, v2

    .line 20
    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->access$100()J

    .line 24
    .line 25
    .line 26
    move-result-wide p1

    .line 27
    iget p3, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$3;->val$plantype:I

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$3;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 30
    .line 31
    invoke-static {p1, p2, p3, v0}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->access$200(JILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    sget-object p3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 36
    .line 37
    const-string v0, "getUserProfile getAccountNo is -1"

    .line 38
    .line 39
    invoke-virtual {p3, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$3;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 43
    .line 44
    invoke-interface {p3, p2, p1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;->onError(ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    return-void
.end method
