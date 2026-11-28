.class public final Lcom/apple/android/music/ui/fragment/WebViewFragment$a;
.super Landroid/webkit/WebViewClient;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/ui/fragment/WebViewFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(Lz0/t0;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/ui/fragment/WebViewFragment$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/ui/fragment/WebViewFragment$a;->b:Lz0/t0;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    sget v0, Lcom/apple/android/music/ui/fragment/WebViewFragment;->a:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/ui/fragment/WebViewFragment$a;->b:Lz0/t0;

    .line 10
    .line 11
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p1, v0, p2}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/ui/fragment/WebViewFragment$a;->a:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p1, p0, p2}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method
