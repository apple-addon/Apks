.class Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$3$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/billingclient/api/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$3;->onQueryPurchasesResponse(Lcom/android/billingclient/api/o;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$3;

.field final synthetic val$purchase:Lcom/android/billingclient/api/Purchase;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$3;Lcom/android/billingclient/api/Purchase;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$3$1;->this$1:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$3;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$3$1;->val$purchase:Lcom/android/billingclient/api/Purchase;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onConsumeResponse(Lcom/android/billingclient/api/o;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/android/billingclient/api/o;->c()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string p2, "onQueryPurchasesResponse : old purchase Consume SUccess"

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$3$1;->this$1:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$3;

    .line 15
    .line 16
    iget-object p2, p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$3$1;->val$purchase:Lcom/android/billingclient/api/Purchase;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$3;->val$hibyUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 21
    .line 22
    invoke-static {p2, v0, p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Lcom/android/billingclient/api/Purchase;Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
