.class final Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->evaluateJavaScript(Ljava/lang/String;Loi/l;)V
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
    c = "com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$evaluateJavaScript$2"
    f = "WebViewHolderImpl.kt"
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
.field final synthetic $call:Ljava/lang/String;

.field final synthetic $callback:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field label:I

.field final synthetic this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->$call:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->$callback:Loi/l;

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

.method public static synthetic c(Ljava/lang/String;Loi/l;)V
    .locals 0

    .line 1
    invoke-static {p1, p0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->invokeSuspend$lambda$0(Loi/l;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final invokeSuspend$lambda$0(Loi/l;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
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
    new-instance p1, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->$call:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->$callback:Loi/l;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;-><init>(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)V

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
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$getWebView$p(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;)Landroid/webkit/WebView;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->$call:Ljava/lang/String;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->$callback:Loi/l;

    .line 21
    .line 22
    new-instance v1, Lcom/apple/android/svgroupactivities/impl/webview/a;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/apple/android/svgroupactivities/impl/webview/a;-><init>(Loi/l;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0, v1}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 36
    .line 37
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0
.end method
