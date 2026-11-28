.class public Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ExpiredDataPermission"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission$Hasher;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/NoOffset;
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Loader;->load()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static native notPermitted()Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native permitted()Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native permittedWithMaxExpirationDuration(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method


# virtual methods
.method public native equals(Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;)Z
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator =="
        }
    .end annotation
.end method

.method public native getIsExpiredDataPermitted()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native getMaxExpirationDuration()Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
    .end annotation
.end method

.method public native hash()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::size_t"
        }
    .end annotation
.end method
