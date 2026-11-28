.class public final Lcom/apple/android/music/replay/ReplayFragment$d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/replay/ReplayFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final a:Landroid/os/Handler;

.field public final synthetic b:Lcom/apple/android/music/replay/ReplayFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/replay/ReplayFragment;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/replay/ReplayFragment$d;->b:Lcom/apple/android/music/replay/ReplayFragment;

    .line 5
    .line 6
    new-instance p1, Landroid/os/Handler;

    .line 7
    .line 8
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/apple/android/music/replay/ReplayFragment$d;->a:Landroid/os/Handler;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final dismissWebSheet()V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayFragment$d;->b:Lcom/apple/android/music/replay/ReplayFragment;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/replay/ReplayFragment;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final lookupMediaWithURL(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "requestURL"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "callbackFn"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/replay/ReplayFragment$d;->a:Landroid/os/Handler;

    .line 12
    .line 13
    new-instance v1, Lcom/apple/android/music/player/d;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayFragment$d;->b:Lcom/apple/android/music/replay/ReplayFragment;

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/android/music/player/d;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final openURLInApp(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayFragment$d;->b:Lcom/apple/android/music/replay/ReplayFragment;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/replay/ReplayFragment;->d1()Lcom/apple/android/music/replay/ReplayViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/replay/ReplayViewModel;->openURLInApp(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final openURLInBrowser(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayFragment$d;->b:Lcom/apple/android/music/replay/ReplayFragment;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/replay/ReplayFragment;->d1()Lcom/apple/android/music/replay/ReplayViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/replay/ReplayViewModel;->openURLInBrowser(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final shareFromReplayWeb(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "base64EncodedString"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "type"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayFragment$d;->b:Lcom/apple/android/music/replay/ReplayFragment;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/replay/ReplayFragment;->d1()Lcom/apple/android/music/replay/ReplayViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/replay/ReplayViewModel;->shareFromWebView(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final shareMetricsDataForReplayWeb(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "callbackFn"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayFragment$d;->b:Lcom/apple/android/music/replay/ReplayFragment;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/replay/ReplayFragment;->d1()Lcom/apple/android/music/replay/ReplayViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/replay/ReplayViewModel;->shareMetricsData(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
