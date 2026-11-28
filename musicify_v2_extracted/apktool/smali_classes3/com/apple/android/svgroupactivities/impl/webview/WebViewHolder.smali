.class public interface abstract Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008f\u0018\u00002\u00020\u0001:\u0001\u0014J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\u000c\u0010\rJ+\u0010\u000c\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u000eH&\u00a2\u0006\u0004\u0008\u000c\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder;",
        "",
        "Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;",
        "listener",
        "",
        "addListener",
        "(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)V",
        "removeListener",
        "release",
        "()V",
        "",
        "call",
        "evaluateJavaScript",
        "(Ljava/lang/String;)V",
        "Lkotlin/Function1;",
        "callback",
        "(Ljava/lang/String;Loi/l;)V",
        "",
        "isPageLoaded",
        "()Z",
        "Listener",
        "SV_GroupActivities_release"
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
.method public abstract addListener(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)V
.end method

.method public abstract evaluateJavaScript(Ljava/lang/String;)V
.end method

.method public abstract evaluateJavaScript(Ljava/lang/String;Loi/l;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract isPageLoaded()Z
.end method

.method public abstract release()V
.end method

.method public abstract removeListener(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)V
.end method
