.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AccountChangedMetadata"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0013\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\u0008\u001a\u00020\tH\u0087 J\u0013\u0010\u0008\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0008\u001a\u00020\tH\u0087 \u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "allocate",
        "",
        "type",
        "",
        "identity",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AccountChangedMetadata"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "::AMSCore"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private final native allocate()V
.end method


# virtual methods
.method public final native identity()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public final native identity(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation
.end method

.method public final native type()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "int"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public final native type(I)V
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::AccountChangedMetadata::Type"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation
.end method
