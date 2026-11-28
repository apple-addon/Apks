.class public Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundlePtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/content/ContentBundle;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ContentBundlePtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<mediaplatform::ContentBundle>"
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

.method public static create(Lcom/apple/android/mediaservices/javanative/FilePath;Lcom/apple/android/mediaservices/javanative/FilePath;Lcom/apple/android/mediaservices/javanative/FilePath;[Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundlePtr;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 2
    .line 3
    invoke-direct {v0, p3}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;-><init>([Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, p2, v0}, Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundlePtr;->createSharedPtr(Lcom/apple/android/mediaservices/javanative/FilePath;Lcom/apple/android/mediaservices/javanative/FilePath;Lcom/apple/android/mediaservices/javanative/FilePath;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;)Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundlePtr;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method private static native createSharedPtr(Lcom/apple/android/mediaservices/javanative/FilePath;Lcom/apple/android/mediaservices/javanative/FilePath;Lcom/apple/android/mediaservices/javanative/FilePath;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;)Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundlePtr;
    .param p0    # Lcom/apple/android/mediaservices/javanative/FilePath;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # Lcom/apple/android/mediaservices/javanative/FilePath;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/mediaservices/javanative/FilePath;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::make_shared<mediaplatform::ContentBundle>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method


# virtual methods
.method public native get()Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundleNative;
.end method
