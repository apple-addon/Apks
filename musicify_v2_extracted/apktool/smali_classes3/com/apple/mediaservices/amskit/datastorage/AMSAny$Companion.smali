.class public final Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/datastorage/AMSAny;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0086\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0012H\u0086\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0010\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;",
        "",
        "<init>",
        "()V",
        "",
        "json",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
        "fromJson",
        "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "string",
        "fromString",
        "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
        "Lai/z;",
        "value",
        "invoke-VKZWuLQ",
        "(J)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
        "invoke",
        "LHj/a;",
        "invoke-LRDsOJo",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->fromJson$lambda$0(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final fromJson$lambda$0(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final fromJson(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "json"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl$Companion;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl$Companion;->decode(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;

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
    new-instance p1, LBc/a;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-direct {p1, v0}, LBc/a;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public final fromString(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;
    .locals 1

    .line 1
    const-string p0, "string"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl$Companion;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl$Companion;->fromString(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public final invoke-LRDsOJo(J)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;
    .locals 2

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p1, p2, v1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;-><init>(JLkotlin/jvm/internal/g;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final invoke-VKZWuLQ(J)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl$Companion;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl$Companion;->fromULong(J)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
