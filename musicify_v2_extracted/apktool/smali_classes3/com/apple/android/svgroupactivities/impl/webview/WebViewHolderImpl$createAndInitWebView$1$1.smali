.class public final Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->createAndInitWebView(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0019\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000b*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0007J\u0010\u0010\u0008\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H\u0007J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\u0005H\u0007J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H\u0007\u00a8\u0006\u0010"
    }
    d2 = {
        "com/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1",
        "",
        "heartbeat",
        "",
        "beat",
        "",
        "onSessionError",
        "error",
        "onSessionEvent",
        "event",
        "onSessionMessage",
        "participantId",
        "message",
        "onParticipantsAdded",
        "participantsIds",
        "onParticipantsRemoved",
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


# instance fields
.field final synthetic this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->onSessionError$lambda$0(Ljava/lang/String;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/util/List;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->onParticipantsRemoved$lambda$4(Ljava/util/List;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->onSessionMessage$lambda$2(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Ljava/lang/String;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->onSessionEvent$lambda$1(Ljava/lang/String;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Ljava/util/List;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->onParticipantsAdded$lambda$3(Ljava/util/List;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final onParticipantsAdded$lambda$3(Ljava/util/List;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;->onHandleParticipantsAdded(Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final onParticipantsRemoved$lambda$4(Ljava/util/List;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;->onHandleParticipantsRemoved(Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final onSessionError$lambda$0(Ljava/lang/String;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;->onHandleError(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final onSessionEvent$lambda$1(Ljava/lang/String;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;->onHandleEvent(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final onSessionMessage$lambda$2(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p2, p0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;->onHandleMessage(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method


# virtual methods
.method public final heartbeat(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string p0, "beat"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onParticipantsAdded(Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "participantsIds"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    const-string v0, "|"

    .line 10
    .line 11
    filled-new-array {v0}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x6

    .line 16
    invoke-static {p1, v0, v1}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 41
    .line 42
    new-instance v0, LSb/K1;

    .line 43
    .line 44
    const/16 v1, 0x9

    .line 45
    .line 46
    invoke-direct {v0, p1, v1}, LSb/K1;-><init>(Ljava/lang/Object;I)V

    .line 47
    .line 48
    .line 49
    invoke-static {p0, v0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$notifyListeners(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;Loi/l;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final onParticipantsRemoved(Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "participantsIds"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    const-string v0, "|"

    .line 10
    .line 11
    filled-new-array {v0}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x6

    .line 16
    invoke-static {p1, v0, v1}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 41
    .line 42
    new-instance v0, LSb/J1;

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    invoke-direct {v0, p1, v1}, LSb/J1;-><init>(Ljava/util/List;I)V

    .line 46
    .line 47
    .line 48
    invoke-static {p0, v0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$notifyListeners(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;Loi/l;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final onSessionError(Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 10
    .line 11
    new-instance v0, LSb/F5;

    .line 12
    .line 13
    const/16 v1, 0xb

    .line 14
    .line 15
    invoke-direct {v0, p1, v1}, LSb/F5;-><init>(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0, v0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$notifyListeners(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;Loi/l;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final onSessionEvent(Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 10
    .line 11
    new-instance v0, LZ/k;

    .line 12
    .line 13
    const/16 v1, 0x8

    .line 14
    .line 15
    invoke-direct {v0, p1, v1}, LZ/k;-><init>(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0, v0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$notifyListeners(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;Loi/l;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final onSessionMessage(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "participantId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "message"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->this$0:Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;

    .line 15
    .line 16
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/J1;

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    invoke-direct {v0, p1, v1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/J1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0, v0}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;->access$notifyListeners(Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl;Loi/l;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
