.class final Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/queue/LookupHelper;->lookupMLCoreBlocking([Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Response;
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
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.playback.queue.LookupHelper$lookupMLCoreBlocking$1"
    f = "LookupHelper.kt"
    l = {
        0x25
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "<anonymous>",
        "(LNj/G;)Lcom/apple/android/music/storeapi/modelprivate/Response;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $caller:Ljava/lang/String;

.field final synthetic $itemIds:[Ljava/lang/String;

.field final synthetic $lookupType:Ljava/lang/String;

.field final synthetic $personalized:Z

.field label:I


# direct methods
.method public constructor <init>([Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->$itemIds:[Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->$lookupType:Ljava/lang/String;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->$personalized:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->$caller:Ljava/lang/String;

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
    new-instance v0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->$itemIds:[Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->$lookupType:Ljava/lang/String;

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->$personalized:Z

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->$caller:Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;-><init>([Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->label:I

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
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->$itemIds:[Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    iget-object v7, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->$lookupType:Ljava/lang/String;

    .line 35
    .line 36
    iget-boolean v5, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->$personalized:Z

    .line 37
    .line 38
    iget-object v6, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->$caller:Ljava/lang/String;

    .line 39
    .line 40
    iput v2, p0, Lcom/apple/android/music/playback/queue/LookupHelper$lookupMLCoreBlocking$1;->label:I

    .line 41
    .line 42
    new-instance v3, Lzb/i;

    .line 43
    .line 44
    const/4 v8, 0x0

    .line 45
    invoke-direct/range {v3 .. v8}, Lzb/i;-><init>(Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v3, p0}, LPb/e;->b(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-ne p1, v0, :cond_2

    .line 53
    .line 54
    return-object v0

    .line 55
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 56
    .line 57
    if-eqz p1, :cond_3

    .line 58
    .line 59
    return-object p1

    .line 60
    :cond_3
    new-instance p0, Ljava/io/IOException;

    .line 61
    .line 62
    const-string p1, "Lookup request failed"

    .line 63
    .line 64
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0
.end method
