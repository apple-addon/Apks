.class public final LY9/n;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$onLocalQueueItemsAdded$1"
    f = "WranglerPlayerController.kt"
    l = {
        0xa3
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

.field public final synthetic c:LY9/f;

.field public final synthetic d:Ljava/util/ArrayList;

.field public final synthetic e:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;LY9/f;Ljava/util/ArrayList;ILkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY9/n;->b:Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 2
    .line 3
    iput-object p2, p0, LY9/n;->c:LY9/f;

    .line 4
    .line 5
    iput-object p3, p0, LY9/n;->d:Ljava/util/ArrayList;

    .line 6
    .line 7
    iput p4, p0, LY9/n;->e:I

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LY9/n;

    .line 2
    .line 3
    iget-object v3, p0, LY9/n;->d:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v1, p0, LY9/n;->b:Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 6
    .line 7
    iget-object v2, p0, LY9/n;->c:LY9/f;

    .line 8
    .line 9
    iget v4, p0, LY9/n;->e:I

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LY9/n;-><init>(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;LY9/f;Ljava/util/ArrayList;ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LY9/n;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LY9/n;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LY9/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LY9/n;->a:I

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
    goto :goto_0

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
    sget-object v4, Lsa/b;->Specified:Lsa/b;

    .line 26
    .line 27
    iget-object p1, p0, LY9/n;->b:Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v4, p1}, Lsa/b;->n(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, LY9/n;->c:LY9/f;

    .line 37
    .line 38
    iget-object v1, p1, LY9/f;->f:Lpa/e;

    .line 39
    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    move v3, v2

    .line 43
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 44
    .line 45
    iget-object p1, p1, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 46
    .line 47
    iget v5, p0, LY9/n;->e:I

    .line 48
    .line 49
    invoke-interface {p1, v5}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getFeatureNameAtIndex(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-nez p1, :cond_2

    .line 54
    .line 55
    const-string p1, ""

    .line 56
    .line 57
    :cond_2
    move-object v5, p1

    .line 58
    iput v3, p0, LY9/n;->a:I

    .line 59
    .line 60
    iget-object v3, p0, LY9/n;->d:Ljava/util/ArrayList;

    .line 61
    .line 62
    move-object v6, p0

    .line 63
    invoke-virtual/range {v1 .. v6}, Lpa/e;->g(Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;Ljava/util/ArrayList;Lsa/b;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    if-ne p0, v0, :cond_3

    .line 68
    .line 69
    return-object v0

    .line 70
    :cond_3
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    .line 72
    return-object p0
.end method
