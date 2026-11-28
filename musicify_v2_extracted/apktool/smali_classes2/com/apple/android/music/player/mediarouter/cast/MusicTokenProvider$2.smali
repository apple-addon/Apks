.class Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lkotlin/coroutines/Continuation;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->fetchUserToken(Ljava/lang/String;LDh/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/coroutines/Continuation<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

.field final synthetic val$userTokenConsumer:LDh/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;LDh/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$2;->this$0:Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$2;->val$userTokenConsumer:LDh/e;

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
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$2;->val$userTokenConsumer:LDh/e;

    .line 8
    .line 9
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->d(LDh/e;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$2;->val$userTokenConsumer:LDh/e;

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->d(LDh/e;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
