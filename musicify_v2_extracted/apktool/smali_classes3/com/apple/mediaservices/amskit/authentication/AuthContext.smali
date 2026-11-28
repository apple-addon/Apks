.class public final Lcom/apple/mediaservices/amskit/authentication/AuthContext;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;,
        Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u0000 \u00172\u00020\u0001:\u0002\u0016\u0017B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0011\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0008J\u0006\u0010\u0013\u001a\u00020\u0014J\u0008\u0010\u0015\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00078F@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u0008R\u0011\u0010\u000f\u001a\u00020\u00108F\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/authentication/AuthContext;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/AuthContext;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)V",
        "origin",
        "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;",
        "(Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/AuthContext;",
        "value",
        "getOrigin",
        "()Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;",
        "setOrigin",
        "authContextId",
        "",
        "getAuthContextId",
        "()Ljava/lang/String;",
        "toAnyMap",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "toString",
        "Origin",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/AuthContext;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->Companion:Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;)V
    .locals 1

    const-string v0, "origin"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->Companion:Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;

    invoke-static {v0, p1}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;->access$makeBinding(Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;)Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/authentication/AuthContext;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    return-void
.end method


# virtual methods
.method public final getAuthContextId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->getAuthContextId(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lorg/bytedeco/javacpp/BytePointer;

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

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AuthContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOrigin()Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->Companion:Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;->access$readOrigin(Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final setOrigin(Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;)V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    const-string p0, "value"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lai/o;

    .line 7
    .line 8
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 9
    .line 10
    .line 11
    throw p0
.end method

.method public final toAnyMap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->internal:Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AuthContext;->toAnyMap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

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

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "AuthContext(origin="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->getOrigin()Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, ", authContextId="

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->getAuthContextId()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const/16 p0, 0x29

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method
