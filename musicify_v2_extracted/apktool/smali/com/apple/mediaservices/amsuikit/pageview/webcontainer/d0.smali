.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/d0;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/d0;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;

    .line 2
    .line 3
    check-cast p1, Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->c(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;Landroid/content/Context;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
