.class public final Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;,
        Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\u0015\u0008\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B\u0019\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0005\u0010\nB!\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\u000c\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0005\u0010\rJ\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0012\u001a\u00020\u0008J\u0006\u0010\u0013\u001a\u00020\u000cJ\u0006\u0010\u0014\u001a\u00020\u0008J\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u001a\u001a\u00020\u0008R\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/DialogAction;",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogActionBinding;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/DialogAction;)V",
        "title",
        "",
        "targetIdForMetrics",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "style",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;Ljava/lang/String;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/DialogAction;",
        "getDeepLink",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;",
        "getIdentifier",
        "getStyle",
        "getTitle",
        "getUserInfo",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "setDeepLink",
        "",
        "deepLink",
        "getTargetId",
        "Style",
        "DeepLink",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/DialogAction;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;Ljava/lang/String;)V
    .locals 3

    const-string v0, "title"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "style"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "targetIdForMetrics"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StringView;->Companion:Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;

    .line 10
    new-instance v0, Lorg/bytedeco/javacpp/BytePointer;

    invoke-direct {v0, p1}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;)V

    .line 11
    :try_start_0
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/StringView;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2}, Lcom/apple/mediaservices/amskit/bindings/StringView;-><init>(Lorg/bytedeco/javacpp/BytePointer;ILkotlin/jvm/internal/g;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 12
    :try_start_1
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;->getValue$AMSKit_fullRelease()B

    move-result p2

    invoke-direct {p1, v1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/DialogAction;-><init>(Lcom/apple/mediaservices/amskit/bindings/StringView;BLjava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    :try_start_2
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 14
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;-><init>(Lcom/apple/mediaservices/amskit/bindings/DialogAction;)V

    return-void

    :catchall_0
    move-exception p0

    .line 15
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p1

    :try_start_4
    invoke-static {v1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception p0

    :try_start_5
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :catchall_3
    move-exception p1

    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    const-string v0, "title"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "targetIdForMetrics"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StringView;->Companion:Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;

    .line 3
    new-instance v0, Lorg/bytedeco/javacpp/BytePointer;

    invoke-direct {v0, p1}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;)V

    .line 4
    :try_start_0
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/StringView;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2}, Lcom/apple/mediaservices/amskit/bindings/StringView;-><init>(Lorg/bytedeco/javacpp/BytePointer;ILkotlin/jvm/internal/g;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 5
    :try_start_1
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    invoke-direct {p1, v1, p2}, Lcom/apple/mediaservices/amskit/bindings/DialogAction;-><init>(Lcom/apple/mediaservices/amskit/bindings/StringView;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 6
    :try_start_2
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 7
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;-><init>(Lcom/apple/mediaservices/amskit/bindings/DialogAction;)V

    return-void

    :catchall_0
    move-exception p0

    .line 8
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p1

    :try_start_4
    invoke-static {v1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception p0

    :try_start_5
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :catchall_3
    move-exception p1

    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p1
.end method


# virtual methods
.method public final getDeepLink()Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogAction;->getDeepLink()Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;->has_value()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;->get()Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v1, "get(...)"

    .line 22
    .line 23
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;-><init>(Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public final getIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogAction;->getIdentifier()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/DialogAction;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStyle()Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;->getEntries()Lhi/a;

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
    check-cast v1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;->getValue$AMSKit_fullRelease()B

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    .line 26
    .line 27
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/bindings/DialogAction;->getStyle()B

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

.method public final getTargetId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogAction;->getTargetId()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogAction;->getTitle()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getUserInfo()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogAction;->getUserInfo()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final setDeepLink(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;-><init>(Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;-><init>()V

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/DialogAction;->setDeepLink(Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
