.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/e0;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/e0;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/e0;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/e0;->b:I

    .line 6
    .line 7
    invoke-static {v0, p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Render$2;->d(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;ILandroid/view/View;)Lkotlin/Unit;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
