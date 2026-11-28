.class final Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Ljava/lang/Boolean;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4$1"
    f = "MediaApiResponse.kt"
    l = {
        0x100
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "it",
        ""
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $allPagesLoaded:Lkotlin/jvm/internal/B;

.field final synthetic $channel:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $loadRequestNumber:Lkotlin/jvm/internal/D;

.field synthetic Z$0:Z

.field label:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/D;LPj/h;Lkotlin/jvm/internal/B;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/D;",
            "LPj/h<",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/internal/B;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->$loadRequestNumber:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->$channel:LPj/h;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->$allPagesLoaded:Lkotlin/jvm/internal/B;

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
    .locals 3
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
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->$loadRequestNumber:Lkotlin/jvm/internal/D;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->$channel:LPj/h;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->$allPagesLoaded:Lkotlin/jvm/internal/B;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;-><init>(Lkotlin/jvm/internal/D;LPj/h;Lkotlin/jvm/internal/B;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    check-cast p1, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    iput-boolean p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->Z$0:Z

    .line 19
    .line 20
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->invoke(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->label:I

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
    iget-boolean v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->Z$0:Z

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-boolean p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->Z$0:Z

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->$loadRequestNumber:Lkotlin/jvm/internal/D;

    .line 30
    .line 31
    iget v3, v1, Lkotlin/jvm/internal/D;->a:I

    .line 32
    .line 33
    add-int/2addr v3, v2

    .line 34
    iput v3, v1, Lkotlin/jvm/internal/D;->a:I

    .line 35
    .line 36
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->$channel:LPj/h;

    .line 37
    .line 38
    new-instance v4, Ljava/lang/Integer;

    .line 39
    .line 40
    invoke-direct {v4, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 41
    .line 42
    .line 43
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->Z$0:Z

    .line 44
    .line 45
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->label:I

    .line 46
    .line 47
    invoke-interface {v1, v4, p0}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    if-ne v1, v0, :cond_2

    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_2
    move v0, p1

    .line 55
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;->$allPagesLoaded:Lkotlin/jvm/internal/B;

    .line 56
    .line 57
    iput-boolean v0, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 58
    .line 59
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    return-object p0
.end method
