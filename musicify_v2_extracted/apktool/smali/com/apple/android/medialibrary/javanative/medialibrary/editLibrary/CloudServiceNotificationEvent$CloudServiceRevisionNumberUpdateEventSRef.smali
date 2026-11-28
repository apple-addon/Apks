.class public Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEventSRef;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CloudServiceRevisionNumberUpdateEventSRef"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<mlcore::CloudServiceRevisionNumberUpdateEvent>"
    }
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

.method public static native castToRevisionNumberUpdateEvent(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventSRef;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEventSRef;
    .param p0    # Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceNotificationEventSRef;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::static_pointer_cast<mlcore::CloudServiceRevisionNumberUpdateEvent>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method


# virtual methods
.method public native get()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/CloudServiceNotificationEvent$CloudServiceRevisionNumberUpdateEvent;
.end method
