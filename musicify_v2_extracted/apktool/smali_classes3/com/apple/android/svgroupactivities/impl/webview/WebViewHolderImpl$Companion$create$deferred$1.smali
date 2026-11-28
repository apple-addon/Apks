.class final Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion;->create(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$Companion$create$deferred$1"
    f = "WebViewHolderImpl.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;",
        "<anonymous>",
        "(LNj/G;)Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $clientName:Ljava/lang/String;

.field final synthetic $context:Landroid/content/Context;

.field label:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;->$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;->$clientName:Ljava/lang/String;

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
    new-instance p1, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;->$context:Landroid/content/Context;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;->$clientName:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;-><init>(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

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
            "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;->$context:Landroid/content/Context;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$Companion$create$deferred$1;->$clientName:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {p1, v0, p0, v1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;-><init>(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/internal/g;)V

    .line 18
    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0
.end method
