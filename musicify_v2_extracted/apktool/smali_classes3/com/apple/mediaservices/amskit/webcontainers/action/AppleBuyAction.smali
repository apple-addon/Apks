.class final Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0002\u0018\u0000 \u000c2\u00020\u0001:\u0001\u000cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00072\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)V",
        "runAction",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
        "webActionContext",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;",
        "(Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction;->internal:Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public runAction(Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/AppleBuyAction;->internal:Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;->run(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
