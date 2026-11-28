.class public final Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001:\u0001\u000cB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage;",
        "",
        "type",
        "Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;",
        "message",
        "",
        "<init>",
        "(Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;Ljava/lang/String;)V",
        "getType",
        "()Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;",
        "getMessage",
        "()Ljava/lang/String;",
        "Type",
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
.field private final message:Ljava/lang/String;

.field private final type:Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;


# direct methods
.method public constructor <init>(Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;Ljava/lang/String;)V
    .locals 1

    const-string v0, "type"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage;->type:Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;

    iput-object p2, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage;->message:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;Ljava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage;-><init>(Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final getMessage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage;->message:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getType()Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage;->type:Lcom/apple/android/svgroupactivities/impl/webview/WebViewMessage$Type;

    .line 2
    .line 3
    return-object p0
.end method
