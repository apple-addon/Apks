.class public Lcom/auraudio/music/ui/widgets/ProgressWebView$a;
.super Landroid/webkit/WebChromeClient;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/ProgressWebView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/ProgressWebView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/ProgressWebView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/ProgressWebView$a;->a:Lcom/auraudio/music/ui/widgets/ProgressWebView;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/webkit/WebChromeClient;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/webkit/WebView;I)V
    .locals 2

    .line 1
    const/16 v0, 0x64

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    if-ne p2, v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ProgressWebView$a;->a:Lcom/auraudio/music/ui/widgets/ProgressWebView;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/ProgressWebView;->a(Lcom/auraudio/music/ui/widgets/ProgressWebView;)Landroid/widget/ProgressBar;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ProgressWebView$a;->a:Lcom/auraudio/music/ui/widgets/ProgressWebView;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/ProgressWebView;->a(Lcom/auraudio/music/ui/widgets/ProgressWebView;)Landroid/widget/ProgressBar;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ProgressWebView$a;->a:Lcom/auraudio/music/ui/widgets/ProgressWebView;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/ProgressWebView;->a(Lcom/auraudio/music/ui/widgets/ProgressWebView;)Landroid/widget/ProgressBar;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/ProgressWebView$a;->a:Lcom/auraudio/music/ui/widgets/ProgressWebView;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/ProgressWebView;->a(Lcom/auraudio/music/ui/widgets/ProgressWebView;)Landroid/widget/ProgressBar;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0, p2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 46
    .line 47
    .line 48
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/webkit/WebChromeClient;->onProgressChanged(Landroid/webkit/WebView;I)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
