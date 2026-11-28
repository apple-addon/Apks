.class public final Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J.\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\n2\u000e\u0008\u0002\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u000cH\u0007\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;",
        "",
        "<init>",
        "()V",
        "make",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
        "originalRequest",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
        "selectedActionIdentifier",
        "",
        "textFields",
        "",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/DialogResult;)Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;->make$lambda$1(Lcom/apple/mediaservices/amskit/bindings/DialogResult;)Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic make$default(Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Ljava/lang/String;Ljava/util/List;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    sget-object p3, Lbi/x;->a:Lbi/x;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;->make(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Ljava/lang/String;Ljava/util/List;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static final make$lambda$1(Lcom/apple/mediaservices/amskit/bindings/DialogResult;)Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/DialogResult;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final make(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Ljava/lang/String;Ljava/util/List;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "originalRequest"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "selectedActionIdentifier"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "textFields"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/DialogRequest;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 21
    .line 22
    invoke-direct {p1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->push_back(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    sget-object p3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    invoke-static {p0, p2, p1}, Lcom/apple/mediaservices/amskit/bindings/DialogResult;->make(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/ExpectedDialogResult;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    new-instance p1, LCc/a;

    .line 56
    .line 57
    const/4 p2, 0x0

    .line 58
    invoke-direct {p1, p2}, LCc/a;-><init>(I)V

    .line 59
    .line 60
    .line 61
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0
.end method
