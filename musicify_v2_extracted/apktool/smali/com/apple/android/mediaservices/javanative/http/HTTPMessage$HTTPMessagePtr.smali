.class public Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$HTTPMessagePtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/http/HTTPMessage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "HTTPMessagePtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<mediaplatform::HTTPMessage>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static create(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$HTTPMessagePtr;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$HTTPMessagePtr;->createSharedPtr(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$HTTPMessagePtr;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static native createSharedPtr(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$HTTPMessagePtr;
    .param p0    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::make_shared<mediaplatform::HTTPMessage>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method


# virtual methods
.method public native get()Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$HTTPMessageNative;
.end method
