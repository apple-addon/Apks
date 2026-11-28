.class final Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1;->handleOpenUrl(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Lyb/d;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $cont:LNj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/j<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $url:Ljava/net/URL;


# direct methods
.method public constructor <init>(Ljava/net/URL;LNj/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "LNj/j<",
            "-",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$2;->$url:Ljava/net/URL;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$2;->$cont:LNj/j;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lyb/d;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$2;->invoke(Lyb/d;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lyb/d;)V
    .locals 1

    const-string v0, "result"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$2;->$url:Ljava/net/URL;

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 3
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$2;->$cont:LNj/j;

    invoke-interface {p1}, LNj/j;->isActive()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 4
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$2;->$cont:LNj/j;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-interface {p0, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
