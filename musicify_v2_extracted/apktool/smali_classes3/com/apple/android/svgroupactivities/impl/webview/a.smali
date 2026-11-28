.class public final synthetic Lcom/apple/android/svgroupactivities/impl/webview/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/webkit/ValueCallback;


# instance fields
.field public final synthetic a:Loi/l;


# direct methods
.method public synthetic constructor <init>(Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/impl/webview/a;->a:Loi/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onReceiveValue(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/a;->a:Loi/l;

    .line 2
    .line 3
    check-cast p1, Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p1, p0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$evaluateJavaScript$2;->c(Ljava/lang/String;Loi/l;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
