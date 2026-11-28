.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;
.super Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteResult;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$002(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteResult;->mDone:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteResult;->mDoneLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteResult;->mDoneLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteResult;->notifyResult()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public doAsync()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteResult;->mDelete:Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    .line 2
    .line 3
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$2;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$1;

    .line 33
    .line 34
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 38
    .line 39
    .line 40
    return-void
.end method
