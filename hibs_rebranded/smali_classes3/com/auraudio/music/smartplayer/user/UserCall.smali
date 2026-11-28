.class public Lcom/auraudio/music/smartplayer/user/UserCall;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Call;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Call<",
        "TT;>;"
    }
.end annotation


# instance fields
.field mCall:Loa/c;

.field resp:Lja/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/B<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/B;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/B<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserCall;->resp:Lja/B;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public call(Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "TT;>;)V"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/UserCall;->resp:Lja/B;

    .line 3
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object v0

    .line 4
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/user/UserCall$1;

    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/user/UserCall$1;-><init>(Lcom/auraudio/music/smartplayer/user/UserCall;Lcom/auraudio/music/smartplayer/user/Callback;)V

    new-instance v2, Lcom/auraudio/music/smartplayer/user/UserCall$2;

    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/smartplayer/user/UserCall$2;-><init>(Lcom/auraudio/music/smartplayer/user/UserCall;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 5
    invoke-virtual {v0, v1, v2}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserCall;->mCall:Loa/c;

    return-void
.end method

.method public call(ZLcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "TT;>;)V"
        }
    .end annotation

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/UserCall;->resp:Lja/B;

    .line 7
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object v0

    if-eqz p1, :cond_0

    .line 8
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object p1

    :goto_0
    invoke-virtual {v0, p1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/user/UserCall$3;

    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/user/UserCall$3;-><init>(Lcom/auraudio/music/smartplayer/user/UserCall;Lcom/auraudio/music/smartplayer/user/Callback;)V

    new-instance v1, Lcom/auraudio/music/smartplayer/user/UserCall$4;

    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/smartplayer/user/UserCall$4;-><init>(Lcom/auraudio/music/smartplayer/user/UserCall;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 9
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserCall;->mCall:Loa/c;

    return-void
.end method

.method public cancel()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/UserCall;->mCall:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    return v0
.end method
