.class public Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "SSNetworkJNIConnectorKotlin"


# instance fields
.field private final ssNetworkInterface:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/c;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;->ssNetworkInterface:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/c;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;->allocate()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public call(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;IZ)Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p4    # Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p5    # Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p6    # Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p7    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p8    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .line 1
    invoke-virtual {p5}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->size()J

    .line 2
    .line 3
    .line 4
    invoke-virtual {p6}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->size()J

    .line 5
    .line 6
    .line 7
    invoke-virtual {p4}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;->ssNetworkInterface:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/c;

    .line 15
    .line 16
    invoke-interface/range {p0 .. p8}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;IZ)Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
