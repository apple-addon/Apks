.class public final Lcom/apple/android/music/commerce/fragments/j$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/fragments/j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$loadStudentReverifiedPage$1$1"
    f = "GoogleWelcomeUpsellFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

.field public final synthetic b:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;",
            "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/fragments/j$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/j$a;->a:Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/j$a;->b:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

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
    new-instance p1, Lcom/apple/android/music/commerce/fragments/j$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/j$a;->a:Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/j$a;->b:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/commerce/fragments/j$a;-><init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/fragments/j$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/commerce/fragments/j$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/j$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/j$a;->a:Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p1}, Lcom/apple/android/music/commerce/fragments/p;->showLoader(ZZ)V

    .line 10
    .line 11
    .line 12
    new-instance p1, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 13
    .line 14
    invoke-direct {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;->p1(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, v0, Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;->Q:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    new-instance v1, Lcom/apple/android/music/commerce/fragments/i;

    .line 25
    .line 26
    invoke-direct {v1, v0}, Lcom/apple/android/music/commerce/fragments/i;-><init>(Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/j$a;->b:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 40
    .line 41
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method
