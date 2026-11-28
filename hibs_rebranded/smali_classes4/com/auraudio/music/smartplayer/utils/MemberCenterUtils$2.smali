.class Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getUserProfile(JILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

.field final synthetic val$plantype:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$2;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$2;->val$plantype:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 2

    .line 1
    const/4 v0, 0x3

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$2;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 5
    .line 6
    iget v1, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$2;->val$plantype:I

    .line 7
    .line 8
    invoke-interface {p1, p2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;->success(Ljava/lang/Object;II)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->access$000()Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testUserProfile Success !!!!!!!!!!!!!!!"

    .line 16
    .line 17
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$2;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 22
    .line 23
    invoke-interface {p1, v0, p2}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;->onError(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->access$000()Lorg/apache/log4j/Logger;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testUserProfile error !!!!!!!!!!!!!!!"

    .line 31
    .line 32
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method
