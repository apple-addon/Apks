.class public Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "NetworkResponseKotlinNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "mlcore::NetworkResponseKotlin"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;->allocate()V

    return-void
.end method

.method public constructor <init>(ILcom/apple/android/mediaservices/javanative/common/Data$DataPtr;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;->allocate()V

    .line 5
    new-instance v0, Lz6/a;

    invoke-direct {v0, p0}, Lz6/a;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;)V

    invoke-interface {p3, v0}, Ljava/util/Map;->forEach(Ljava/util/function/BiConsumer;)V

    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;->setHttpStatusCode(I)V

    .line 7
    invoke-virtual {p0, p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;->setBodyResponse(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)V

    return-void
.end method

.method private native allocate()V
.end method

.method private synthetic lambda$new$0(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;->setHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public static synthetic u(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;->lambda$new$0(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native getBodyResponse()Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getBodySize()I
.end method

.method public native getHeadersKeys()Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getHeadersValues()Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getHttpStatusCode()I
.end method

.method public native setBodyResponse(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)V
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native setHeader(Ljava/lang/String;Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public native setHttpStatusCode(I)V
.end method
