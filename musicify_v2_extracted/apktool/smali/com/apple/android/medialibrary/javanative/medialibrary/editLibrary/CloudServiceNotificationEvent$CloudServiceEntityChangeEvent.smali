.class public Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceEntityChangeEvent;
.super Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventNative;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CloudServiceEntityChangeEvent"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "mlcore::CloudServiceEntityChangeEvent"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventNative;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native error()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native eventType()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "uint8_t"
        }
    .end annotation
.end method

.method public native result()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaCloudEntityChangeResult$CloudEntityChangeResult;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
