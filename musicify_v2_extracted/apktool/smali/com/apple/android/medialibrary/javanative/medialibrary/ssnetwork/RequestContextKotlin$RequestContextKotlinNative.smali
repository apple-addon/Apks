.class public Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RequestContextKotlinNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "RequestContextKotlin"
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


# virtual methods
.method public native setDeviceFPGUID(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "setDeviceFPGUID"
        }
    .end annotation
.end method

.method public native setPreferredAccountDSID(J)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "setPreferredAccountDSID"
        }
    .end annotation
.end method

.method public native setShowDuplicatesDialog(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "setShowDuplicatesDialog"
        }
    .end annotation
.end method

.method public native setStoreFrontIdentifier(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "setStoreFrontIdentifier"
        }
    .end annotation
.end method
