.class public final Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0004\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000cJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000cJ\u0018\u0010\u000e\u001a\u00020\u000f2\u000e\u0008\u0002\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u0011H\u0007J\u0008\u0010\u0013\u001a\u00020\u000fH\u0016J\u0013\u0010\u0014\u001a\u00020\u00152\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010\u0017\u001a\u00020\u0018H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)V",
        "()V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;",
        "add",
        "",
        "value",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
        "addByMove",
        "toJson",
        "",
        "option",
        "Ljava/util/EnumSet;",
        "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;",
        "toString",
        "equals",
        "",
        "other",
        "hashCode",
        "",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector$Companion;


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;

    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;-><init>()V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;->internal:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;

    return-void
.end method

.method public static synthetic toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;->None:Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 6
    .line 7
    invoke-static {p1}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;->toJson(Ljava/util/EnumSet;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method


# virtual methods
.method public final add(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;->internal:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;->pushBack(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final addByMove(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;->internal:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;->pushBack(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;->internal:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;

    .line 10
    .line 11
    check-cast p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;

    .line 12
    .line 13
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;->internal:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;->isEqualTo(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_1
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;->internal:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl$Companion;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;->internal:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl$Companion;->hash(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final toJson(Ljava/util/EnumSet;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/EnumSet<",
            "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    const-string v0, "option"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;->internal:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptionsKt;->toByte(Ljava/util/EnumSet;)B

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->encode(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;B)Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;->intoString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {p0, v0, v1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
