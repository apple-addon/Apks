.class public interface abstract Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008f\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J-\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u00072\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\tH&\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH&\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J/\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u001cH&\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&\u00a2\u0006\u0004\u0008 \u0010!J-\u0010)\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\'0&H&\u00a2\u0006\u0004\u0008)\u0010*J\'\u0010/\u001a\u00020.2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\nH&\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00102\u001a\u000201H&\u00a2\u0006\u0004\u00082\u00103J\u000f\u00105\u001a\u000204H&\u00a2\u0006\u0004\u00085\u00106J\u0017\u00108\u001a\u0002072\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u00088\u00109J7\u0010B\u001a\u00020A2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020\n2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?H&\u00a2\u0006\u0004\u0008B\u0010CJ\u0017\u0010E\u001a\u00020D2\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008E\u0010FJ\u0017\u0010H\u001a\u00020G2\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008H\u0010IJ\u0018\u0010L\u001a\u00020K2\u0006\u0010J\u001a\u00020\u000cH\u00a6@\u00a2\u0006\u0004\u0008L\u0010M\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006N\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;",
        "",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;",
        "events",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "makeView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
        "webClientContext",
        "",
        "",
        "scripts",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;",
        "makeWebView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;)Lcom/apple/mediaservices/amskit/webcontainers/IWebView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;",
        "name",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;",
        "makeColorFromName",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;",
        "Lai/v;",
        "r",
        "g",
        "b",
        "a",
        "makeColorFromRGBA-bW95L_I",
        "(BBBB)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;",
        "makeColorFromRGBA",
        "Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;",
        "makeActivityIndicatorView",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
        "makeBackBarButtonItem",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;",
        "button",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;",
        "navigationBar",
        "Lkotlin/Function0;",
        "",
        "action",
        "makeBarButtonItem",
        "(Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;Loi/a;)Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;",
        "frame",
        "title",
        "Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;",
        "makeErrorView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;",
        "makeMessageLoadingView",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;",
        "makeNavigationBar",
        "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;",
        "makeNavigationView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;",
        "appearance",
        "scheme",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "data",
        "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;",
        "handler",
        "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;",
        "makeSandboxedWebView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;",
        "makeWebCameraReaderInfoView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;",
        "makeWebContainerView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;",
        "view",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;",
        "makeWebSnapshotView",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract makeActivityIndicatorView()Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;
.end method

.method public abstract makeBackBarButtonItem()Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;
.end method

.method public abstract makeBarButtonItem(Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;Loi/a;)Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;"
        }
    .end annotation
.end method

.method public abstract makeColorFromName(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;
.end method

.method public abstract makeColorFromRGBA-bW95L_I(BBBB)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;
.end method

.method public abstract makeErrorView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;
.end method

.method public abstract makeMessageLoadingView()Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;
.end method

.method public abstract makeNavigationBar()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;
.end method

.method public abstract makeNavigationView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;
.end method

.method public abstract makeSandboxedWebView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;
.end method

.method public abstract makeView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IView;
.end method

.method public abstract makeWebCameraReaderInfoView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;
.end method

.method public abstract makeWebContainerView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;
.end method

.method public abstract makeWebSnapshotView(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract makeWebView(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;)Lcom/apple/mediaservices/amskit/webcontainers/IWebView;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;"
        }
    .end annotation
.end method
