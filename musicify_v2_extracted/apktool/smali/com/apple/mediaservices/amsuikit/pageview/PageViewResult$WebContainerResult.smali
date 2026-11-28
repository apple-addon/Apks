.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "WebContainerResult"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u0015\u0012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\u000c2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0017\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
        "result",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/Expected;)V",
        "getResult",
        "()Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "component1",
        "copy",
        "equals",
        "",
        "other",
        "",
        "hashCode",
        "",
        "toString",
        "",
        "AMSUIKit_release"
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
.field public static final $stable:I = 0x8


# instance fields
.field private final result:Lcom/apple/mediaservices/amskit/bindings/Expected;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/Expected;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "result"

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
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;->result:Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;Lcom/apple/mediaservices/amskit/bindings/Expected;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;->result:Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;->copy(Lcom/apple/mediaservices/amskit/bindings/Expected;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;->result:Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Lcom/apple/mediaservices/amskit/bindings/Expected;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;)",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;"
        }
    .end annotation

    .line 1
    const-string p0, "result"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/Expected;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;->result:Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;->result:Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public final getResult()Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;->result:Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;->result:Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "WebContainerResult(result="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;->result:Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 p0, 0x29

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
