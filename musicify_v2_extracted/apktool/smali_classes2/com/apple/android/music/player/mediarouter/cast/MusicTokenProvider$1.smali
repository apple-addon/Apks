.class Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lkotlin/coroutines/Continuation;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->fetchApiToken(LDh/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/coroutines/Continuation<",
        "Lcom/apple/android/music/storeapi/model/responses/DeveloperToken;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

.field final synthetic val$apiTokenConsumer:LDh/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;LDh/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$1;->val$apiTokenConsumer:LDh/e;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getContext()Lei/e;
    .locals 0

    .line 1
    sget-object p0, Lei/f;->a:Lei/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public resumeWith(Ljava/lang/Object;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/storeapi/model/responses/DeveloperToken;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/DeveloperToken;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/DeveloperToken;->getToken()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const-string v0, "com.apple.music.Chromecast"

    .line 19
    .line 20
    invoke-static {v0, p1}, Lja/T;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$1;->val$apiTokenConsumer:LDh/e;

    .line 24
    .line 25
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->d(LDh/e;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$1;->val$apiTokenConsumer:LDh/e;

    .line 30
    .line 31
    invoke-static {p0, v1}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->d(LDh/e;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$1;->val$apiTokenConsumer:LDh/e;

    .line 39
    .line 40
    invoke-static {p0, v1}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->d(LDh/e;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
