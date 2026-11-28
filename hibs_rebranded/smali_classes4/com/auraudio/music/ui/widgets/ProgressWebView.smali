.class public Lcom/auraudio/music/ui/widgets/ProgressWebView;
.super Landroid/webkit/WebView;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/ProgressWebView$a;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/ProgressBar;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    new-instance p2, Landroid/widget/ProgressBar;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const v1, 0x1010078

    .line 8
    .line 9
    .line 10
    invoke-direct {p2, p1, v0, v1}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 11
    .line 12
    .line 13
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/ProgressWebView;->a:Landroid/widget/ProgressBar;

    .line 14
    .line 15
    new-instance p1, Landroid/widget/AbsoluteLayout$LayoutParams;

    .line 16
    .line 17
    const/4 v0, 0x5

    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, -0x1

    .line 20
    invoke-direct {p1, v2, v0, v1, v1}, Landroid/widget/AbsoluteLayout$LayoutParams;-><init>(IIII)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/ProgressWebView;->a:Landroid/widget/ProgressBar;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    new-instance p1, Lcom/auraudio/music/ui/widgets/ProgressWebView$a;

    .line 32
    .line 33
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/widgets/ProgressWebView$a;-><init>(Lcom/auraudio/music/ui/widgets/ProgressWebView;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p1}, Landroid/webkit/WebView;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/widgets/ProgressWebView;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/ProgressWebView;->a:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method
