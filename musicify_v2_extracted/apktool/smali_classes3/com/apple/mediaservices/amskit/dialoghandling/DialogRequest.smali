.class public final Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u0015\u0008\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B3\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0008\u0002\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0004\u0008\u0005\u0010\u000fJ\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00130\rJ\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0008J\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0008J\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0008J\u0014\u0010\u001a\u001a\u00020\u001b2\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00130\rJ\u0010\u0010\u001d\u001a\u00020\u001b2\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u0008J\u000e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!J\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rR\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequestBinding;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)V",
        "title",
        "",
        "message",
        "metric",
        "Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;",
        "dialogTextFields",
        "",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;Ljava/util/List;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/DialogRequest;",
        "getActions",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
        "getDefaultAction",
        "getMessage",
        "getMetricsEvent",
        "getUserInfo",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "getTitle",
        "setActions",
        "",
        "actions",
        "setDefaultAction",
        "identifier",
        "setPreventsCancelActionStyle",
        "preventsCancelActionStyle",
        "",
        "getTextFields",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/DialogRequest;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;",
            ">;)V"
        }
    .end annotation

    const-string v0, "title"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "message"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dialogTextFields"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p3, :cond_0

    .line 4
    new-instance p3, Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;

    invoke-direct {p3}, Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;-><init>()V

    goto :goto_0

    .line 5
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;

    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;

    move-result-object p3

    invoke-direct {v0, p3}, Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;-><init>(Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;)V

    move-object p3, v0

    .line 6
    :goto_0
    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p4, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    invoke-interface {p4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p4

    :goto_1
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 8
    check-cast v1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;

    .line 9
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/DialogTextField;

    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 11
    :cond_1
    new-instance p4, Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;

    invoke-direct {p4, v0}, Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;-><init>(Ljava/util/Collection;)V

    .line 12
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;)V

    .line 13
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;-><init>(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;Ljava/util/List;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    .line 2
    sget-object p4, Lbi/x;->a:Lbi/x;

    .line 3
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public final getActions()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;->getActions()Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getActions(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    const/16 v1, 0xa

    .line 15
    .line 16
    invoke-static {p0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    .line 38
    .line 39
    new-instance v2, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 40
    .line 41
    invoke-direct {v2, v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;-><init>(Lcom/apple/mediaservices/amskit/bindings/DialogAction;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-static {v0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method public final getDefaultAction()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;->getDefaultAction()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/DialogRequest;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMessage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;->getMessage()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrNull(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getMetricsEvent()Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;->getMetricsEvent()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;->has_value()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;->get()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string v1, "get(...)"

    .line 27
    .line 28
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;-><init>(Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;)V

    .line 32
    .line 33
    .line 34
    return-object v0

    .line 35
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 36
    return-object p0
.end method

.method public final getTextFields()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;->getTextFields()Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getTextFields(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    const/16 v1, 0xa

    .line 15
    .line 16
    invoke-static {p0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/DialogTextField;

    .line 38
    .line 39
    new-instance v2, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;

    .line 40
    .line 41
    invoke-direct {v2, v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;-><init>(Lcom/apple/mediaservices/amskit/bindings/DialogTextField;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    return-object v0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;->getTitle()Lorg/bytedeco/javacpp/BytePointer;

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
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;->getUserInfo()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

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

.method public final setActions(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "actions"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    int-to-long v1, v1

    .line 16
    invoke-virtual {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;->reserve(J)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;->pushBack(Lcom/apple/mediaservices/amskit/bindings/DialogAction;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;->setActions(Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final setDefaultAction(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;->setDefaultAction(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setPreventsCancelActionStyle(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;->setPreventsCancelActionStyle(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
