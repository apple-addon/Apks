.class public final Lcom/apple/mediaservices/amskit/authentication/AccountCredential;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0018\u00002\u00020\u0001:\u0001\u0016B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0019\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0004\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00078F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000e\u0010\u000f\"\u0004\u0008\u0010\u0010\u0011R$\u0010\u0008\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/authentication/AccountCredential;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/AccountCredential;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/AccountCredential;)V",
        "token",
        "",
        "type",
        "Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/AccountCredential;",
        "value",
        "getToken",
        "()Ljava/lang/String;",
        "setToken",
        "(Ljava/lang/String;)V",
        "getType",
        "()Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;",
        "setType",
        "(Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;)V",
        "Type",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/AccountCredential;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AccountCredential;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/AccountCredential;->internal:Lcom/apple/mediaservices/amskit/bindings/AccountCredential;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;)V
    .locals 1

    const-string v0, "token"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AccountCredential;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;->getInternal$AMSKit_fullRelease()B

    move-result p2

    invoke-direct {v0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/AccountCredential;-><init>(Ljava/lang/String;B)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/authentication/AccountCredential;-><init>(Lcom/apple/mediaservices/amskit/bindings/AccountCredential;)V

    return-void
.end method


# virtual methods
.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AccountCredential;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AccountCredential;->internal:Lcom/apple/mediaservices/amskit/bindings/AccountCredential;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AccountCredential;->internal:Lcom/apple/mediaservices/amskit/bindings/AccountCredential;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AccountCredential;->token()Lorg/bytedeco/javacpp/BytePointer;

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

.method public final getType()Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;->Companion:Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type$Companion;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AccountCredential;->internal:Lcom/apple/mediaservices/amskit/bindings/AccountCredential;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AccountCredential;->type()B

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type$Companion;->fromByte$AMSKit_fullRelease(B)Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final setToken(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lorg/bytedeco/javacpp/BytePointer;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AccountCredential;->internal:Lcom/apple/mediaservices/amskit/bindings/AccountCredential;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/AccountCredential;->token(Lorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/AccountCredential;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 22
    :catchall_1
    move-exception p1

    .line 23
    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    throw p1
.end method

.method public final setType(Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/AccountCredential;->internal:Lcom/apple/mediaservices/amskit/bindings/AccountCredential;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;->getInternal$AMSKit_fullRelease()B

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AccountCredential;->type(B)Lcom/apple/mediaservices/amskit/bindings/AccountCredential;

    .line 13
    .line 14
    .line 15
    return-void
.end method
