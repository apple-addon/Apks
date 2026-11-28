.class public final Lcom/apple/mediaservices/amskit/itfe/ITFEProvider;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0011\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0008J\u0012\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b0\nJ\u0014\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u000f\u001a\u00020\u000cJ\u001a\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\n2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bJ\u0014\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u000f\u001a\u00020\u000cJ\u001a\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\n2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bJ\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/itfe/ITFEProvider;",
        "",
        "provider",
        "Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;)V",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;)V",
        "getITFEs",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
        "",
        "enableITFE",
        "",
        "itfe",
        "enableITFEs",
        "itfes",
        "disableITFE",
        "disableITFEs",
        "clearITFEs",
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
.field private final provider:Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;)V
    .locals 1

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getItfeProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;

    move-result-object p1

    const-string v0, "<get-itfeProvider>(...)"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/itfe/ITFEProvider;-><init>(Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;)V

    return-void
.end method

.method private constructor <init>(Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/itfe/ITFEProvider;->provider:Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;

    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/itfe/ITFEProvider;->getITFEs$lambda$0(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getITFEs$lambda$0(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVectorUtilsKt;->asSequence(Lcom/apple/mediaservices/amskit/bindings/StringVector;)LFj/i;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-static {p0}, LFj/t;->M(LFj/i;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method


# virtual methods
.method public final clearITFEs()Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/itfe/ITFEProvider;->provider:Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;->clearITFEs()Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final disableITFE(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "itfe"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/itfe/ITFEProvider;->provider:Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;->disableITFE(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final disableITFEs(Ljava/util/List;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "itfes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    int-to-long v1, v1

    .line 13
    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/StringVector;-><init>(J)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v1, 0x0

    .line 21
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    add-int/lit8 v3, v1, 0x1

    .line 32
    .line 33
    if-ltz v1, :cond_0

    .line 34
    .line 35
    check-cast v2, Ljava/lang/String;

    .line 36
    .line 37
    int-to-long v4, v1

    .line 38
    invoke-virtual {v0, v4, v5, v2}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->put(JLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 39
    .line 40
    .line 41
    move v1, v3

    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    invoke-static {}, Lbi/o;->z()V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x0

    .line 49
    throw p0

    .line 50
    :cond_1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/itfe/ITFEProvider;->provider:Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;->disableITFEs(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 57
    .line 58
    .line 59
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 61
    .line 62
    .line 63
    return-object p0

    .line 64
    :goto_1
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 65
    :catchall_1
    move-exception p1

    .line 66
    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    throw p1
.end method

.method public final enableITFE(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "itfe"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/itfe/ITFEProvider;->provider:Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;->enableITFE(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final enableITFEs(Ljava/util/List;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "itfes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    int-to-long v1, v1

    .line 13
    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/StringVector;-><init>(J)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v1, 0x0

    .line 21
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    add-int/lit8 v3, v1, 0x1

    .line 32
    .line 33
    if-ltz v1, :cond_0

    .line 34
    .line 35
    check-cast v2, Ljava/lang/String;

    .line 36
    .line 37
    int-to-long v4, v1

    .line 38
    invoke-virtual {v0, v4, v5, v2}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->put(JLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 39
    .line 40
    .line 41
    move v1, v3

    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    invoke-static {}, Lbi/o;->z()V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x0

    .line 49
    throw p0

    .line 50
    :cond_1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/itfe/ITFEProvider;->provider:Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;->enableITFEs(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 57
    .line 58
    .line 59
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 61
    .line 62
    .line 63
    return-object p0

    .line 64
    :goto_1
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 65
    :catchall_1
    move-exception p1

    .line 66
    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    throw p1
.end method

.method public final getITFEs()Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/itfe/ITFEProvider;->provider:Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;->getITFEs()Lcom/apple/mediaservices/amskit/bindings/ExpectedStringVector;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance v0, LDc/a;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, v1}, LDc/a;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
