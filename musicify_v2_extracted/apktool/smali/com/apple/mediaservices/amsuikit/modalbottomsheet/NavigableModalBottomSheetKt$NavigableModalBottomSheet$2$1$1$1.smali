.class final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->invoke(Lz0/n;I)V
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
    c = "com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1"
    f = "NavigableModalBottomSheet.kt"
    l = {}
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
.field final synthetic $modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;"
        }
    .end annotation
.end field

.field final synthetic $onClose:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $sheetState:LI/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/b0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $state:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState<",
            "TPageState;TR;>;"
        }
    .end annotation
.end field

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;LI/b0;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;",
            "LI/b0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState<",
            "TPageState;TR;>;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$sheetState:LI/b0;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$state:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$onClose:Loi/a;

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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$sheetState:LI/b0;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$state:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$onClose:Loi/a;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;LI/b0;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Lkotlin/coroutines/Continuation;)V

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
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->isClosing$AMSUIKit_release()Lz0/D1;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$sheetState:LI/b0;

    .line 29
    .line 30
    iget-object p1, p1, LI/b0;->b:Lz0/C0;

    .line 31
    .line 32
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-nez p1, :cond_0

    .line 43
    .line 44
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$sheetState:LI/b0;

    .line 45
    .line 46
    iget-object p1, p1, LI/b0;->c:Lz0/C0;

    .line 47
    .line 48
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-nez p1, :cond_0

    .line 59
    .line 60
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$state:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 61
    .line 62
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->remove$AMSUIKit_release(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_0

    .line 69
    .line 70
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;->$onClose:Loi/a;

    .line 71
    .line 72
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 79
    .line 80
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 81
    .line 82
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw p0
.end method
