.class final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->startClosing(Ljava/lang/Object;)V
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal$startClosing$1"
    f = "ModalBottomSheetState.kt"
    l = {
        0x76
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $beforeModalClose:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose<",
            "TR;>;"
        }
    .end annotation
.end field

.field final synthetic $result:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TR;"
        }
    .end annotation
.end field

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose<",
            "TR;>;TR;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;->$beforeModalClose:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;->$result:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;->$beforeModalClose:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;->$result:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;->label:I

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
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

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
    :try_start_1
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;->$beforeModalClose:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;->getAction()Loi/p;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;->$result:Ljava/lang/Object;

    .line 32
    .line 33
    iput v2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;->label:I

    .line 34
    .line 35
    invoke-interface {p1, v1, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 39
    if-ne p0, v0, :cond_2

    .line 40
    .line 41
    return-object v0

    .line 42
    :catch_0
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :catch_1
    move-exception p0

    .line 46
    throw p0
.end method
