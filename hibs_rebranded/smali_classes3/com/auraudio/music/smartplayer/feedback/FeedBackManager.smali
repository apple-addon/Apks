.class public Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final TYPE_APP_BUG:Ljava/lang/String; = "2"

.field public static final TYPE_PRODUCT:Ljava/lang/String; = "1"

.field public static final TYPE_Recommend:Ljava/lang/String; = "3"


# instance fields
.field mFeedbackService:Lcom/auraudio/music/smartplayer/feedback/FeedbackService;

.field private mUser:Lcom/auraudio/music/smartplayer/user/HibyUser;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->initFeedbackService()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private checkUserLogin()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->mUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->mUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->mUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->hasLogin()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v0, 0x0

    .line 25
    :goto_0
    return v0
.end method

.method private feedback(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/user/Call<",
            "Lcom/auraudio/music/smartplayer/user/Response;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->mFeedbackService:Lcom/auraudio/music/smartplayer/feedback/FeedbackService;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move-object v6, p6

    .line 9
    move-object v7, p7

    .line 10
    invoke-interface/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/feedback/FeedbackService;->feedback(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance p2, Lcom/auraudio/music/smartplayer/user/UserCall;

    .line 15
    .line 16
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/user/UserCall;-><init>(Lja/B;)V

    .line 17
    .line 18
    .line 19
    return-object p2
.end method

.method private getEmail()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->checkUserLogin()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->mUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method private getFromChannel()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/ApIConfig;->getChannel()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private getMac()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->getDeviceId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private initFeedbackService()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->mFeedbackService:Lcom/auraudio/music/smartplayer/feedback/FeedbackService;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/RetrofitHelper;->get()Lretrofit2/Retrofit;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, Lcom/auraudio/music/smartplayer/feedback/FeedbackService;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/auraudio/music/smartplayer/feedback/FeedbackService;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->mFeedbackService:Lcom/auraudio/music/smartplayer/feedback/FeedbackService;

    .line 18
    .line 19
    :cond_0
    return-void
.end method


# virtual methods
.method public feedbackForAppError(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/user/Call<",
            "Lcom/auraudio/music/smartplayer/user/Response;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->getEmail()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v7

    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->getMac()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->getFromChannel()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const/4 v4, 0x0

    .line 14
    const-string v5, "2"

    .line 15
    .line 16
    move-object v0, p0

    .line 17
    move-object v1, v7

    .line 18
    move-object v6, p1

    .line 19
    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->feedback(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public feedbackForProduct(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/user/Call<",
            "Lcom/auraudio/music/smartplayer/user/Response;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->getEmail()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v7

    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->getMac()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->getFromChannel()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const/4 v4, 0x0

    .line 14
    const-string v5, "1"

    .line 15
    .line 16
    move-object v0, p0

    .line 17
    move-object v1, v7

    .line 18
    move-object v6, p1

    .line 19
    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->feedback(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public feedbackForRecommend(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/user/Call<",
            "Lcom/auraudio/music/smartplayer/user/Response;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->getEmail()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v7

    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->getMac()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->getFromChannel()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const/4 v4, 0x0

    .line 14
    const-string v5, "3"

    .line 15
    .line 16
    move-object v0, p0

    .line 17
    move-object v1, v7

    .line 18
    move-object v6, p1

    .line 19
    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->feedback(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
