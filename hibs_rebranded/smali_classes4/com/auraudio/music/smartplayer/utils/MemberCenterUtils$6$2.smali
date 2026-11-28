.class Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$6$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$6;->onSuccess(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$6;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$6;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$6$2;->this$0:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$6;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onErrorResponse(LG2/t;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->access$000()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "error : "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$6$2;->this$0:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$6;

    .line 30
    .line 31
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$6;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 32
    .line 33
    const/16 v1, 0xa

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;->onError(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->access$000()Lorg/apache/log4j/Logger;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-string v0, "!!!!!!!!!!!!!!!!!!!! testDownloadAudio3 error !!!!!!!!!!!!!!!"

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
