.class final Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/playback/model/StoreMediaItem;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask$run$1$items$1"
    f = "RadioQueueSourceImpl.kt"
    l = {
        0x10d
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LNj/G;",
        "",
        "Lcom/apple/android/music/playback/model/StoreMediaItem;",
        "<anonymous>",
        "(LNj/G;)Ljava/util/List;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $numItemsFetched:Lkotlin/jvm/internal/D;

.field final synthetic $numItemsToFetch:Lkotlin/jvm/internal/D;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;",
            "Lkotlin/jvm/internal/D;",
            "Lkotlin/jvm/internal/D;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->this$0:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->$numItemsToFetch:Lkotlin/jvm/internal/D;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->$numItemsFetched:Lkotlin/jvm/internal/D;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->this$0:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->$numItemsToFetch:Lkotlin/jvm/internal/D;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->$numItemsFetched:Lkotlin/jvm/internal/D;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;-><init>(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->this$0:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getConfigInformation$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getReasonType()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->$numItemsToFetch:Lkotlin/jvm/internal/D;

    .line 36
    .line 37
    iget v3, v3, Lkotlin/jvm/internal/D;->a:I

    .line 38
    .line 39
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->$numItemsFetched:Lkotlin/jvm/internal/D;

    .line 40
    .line 41
    iget v4, v4, Lkotlin/jvm/internal/D;->a:I

    .line 42
    .line 43
    sub-int/2addr v3, v4

    .line 44
    iput v2, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;->label:I

    .line 45
    .line 46
    invoke-virtual {p1, v1, v3, p0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->fetchTracks(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-ne p0, v0, :cond_2

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_2
    return-object p0
.end method
