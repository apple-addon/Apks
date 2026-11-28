.class final Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $authViewModel:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

.field final synthetic $onComplete:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $onDismiss:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1$1;->$onComplete:Loi/l;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1$1;->$authViewModel:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1$1;->$onDismiss:Loi/a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final emit(Lcom/apple/mediaservices/amsfacade/ErrorCode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    iget-object p2, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1$1;->$onComplete:Loi/l;

    invoke-interface {p2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1$1;->$authViewModel:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->reset()V

    .line 4
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1$1;->$onDismiss:Loi/a;

    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1$1;->emit(Lcom/apple/mediaservices/amsfacade/ErrorCode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
