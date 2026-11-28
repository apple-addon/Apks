.class public final Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DeepLink"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001:\u0001\u0019B\u0015\u0008\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B\u0019\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0005\u0010\u000bJ\u0006\u0010\u000e\u001a\u00020\u000fR\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR$\u0010\u0007\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u00088F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0011\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014R$\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DeepLinkBinding;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;)V",
        "url",
        "Ljava/net/URL;",
        "behavior",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;",
        "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;",
        "inferDestination",
        "",
        "value",
        "getUrl",
        "()Ljava/net/URL;",
        "setUrl",
        "(Ljava/net/URL;)V",
        "getBehavior",
        "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;",
        "setBehavior",
        "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;)V",
        "Behavior",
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


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;

    return-void
.end method

.method public constructor <init>(Ljava/net/URL;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;)V
    .locals 1

    const-string v0, "url"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "behavior"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;

    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AMSURLKt;->toAMSURL(Ljava/net/URL;)Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    move-result-object p1

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;->getValue$AMSKit_fullRelease()B

    move-result p2

    invoke-direct {v0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;-><init>(Lcom/apple/mediaservices/amskit/bindings/AMSURL;B)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;-><init>(Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;)V

    return-void
.end method


# virtual methods
.method public final getBehavior()Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;->getEntries()Lhi/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;->behavior()B

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;->getValue$AMSKit_fullRelease()B

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-ne v2, v3, :cond_0

    .line 32
    .line 33
    return-object v1

    .line 34
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 35
    .line 36
    const-string v0, "Collection contains no element matching the predicate."

    .line 37
    .line 38
    invoke-direct {p0, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUrl()Ljava/net/URL;
    .locals 1

    .line 1
    new-instance v0, Ljava/net/URL;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;->url()Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->getStringRepresentation()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final inferDestination()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;->inferDestination()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final setBehavior(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;->getValue$AMSKit_fullRelease()B

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;->behavior(B)Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setUrl(Ljava/net/URL;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AMSURLKt;->toAMSURL(Ljava/net/URL;)Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;->url(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;

    .line 13
    .line 14
    .line 15
    return-void
.end method
