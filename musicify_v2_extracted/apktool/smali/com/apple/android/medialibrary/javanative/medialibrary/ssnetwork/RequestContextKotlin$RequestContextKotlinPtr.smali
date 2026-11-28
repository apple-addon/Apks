.class public Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RequestContextKotlinPtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<RequestContextKotlin>"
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

.method public static create()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;->createSharedPtr()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static native createSharedPtr()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::make_shared<RequestContextKotlin>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method


# virtual methods
.method public native get()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinNative;
.end method
