.class Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getTrack(JLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$7;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 2

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$7;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    invoke-interface {p1, p2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;->success(Ljava/lang/Object;II)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$7;->val$mResponse:Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;

    .line 13
    .line 14
    invoke-interface {p1, v0, p2}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;->onError(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method
