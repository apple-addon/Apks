.class public Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "SSLookupJNIConnectorKotlin"


# instance fields
.field private final ssLookupInterface:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/b;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;->ssLookupInterface:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/b;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;->allocate()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public call(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;
    .locals 0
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
    .param p4    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;->ssLookupInterface:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/b;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3, p4}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/b;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
