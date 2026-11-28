.class public Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MediaError"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "mlcore::MediaError"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->this$0:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr;

    .line 2
    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public native errorCode()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "mlcore::MediaErrorCode"
        }
    .end annotation
.end method

.method public getMediaErrorCode()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->values()[Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    array-length v1, v0

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_1

    .line 12
    .line 13
    aget-object v3, v0, v2

    .line 14
    .line 15
    invoke-static {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->a(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;)I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-ne v4, p0, :cond_0

    .line 20
    .line 21
    return-object v3

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    sget-object p0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->Unknown:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 26
    .line 27
    return-object p0
.end method

.method public native platformErrorCondition()Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$ErrorCondition;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method
