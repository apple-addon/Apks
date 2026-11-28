.class public Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ChangeRequestResult"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "mlcore::ChangeRequestResult"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;->this$0:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult;

    .line 2
    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public native getCloudCommandID()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getMediaError()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public getMediaErrorCode()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;->getMediaError()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->values()[Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    array-length v1, v0

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v1, :cond_1

    .line 16
    .line 17
    aget-object v3, v0, v2

    .line 18
    .line 19
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->e()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-ne v4, p0, :cond_0

    .line 24
    .line 25
    return-object v3

    .line 26
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    sget-object p0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->Unknown:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 30
    .line 31
    return-object p0
.end method

.method public native hasCloudCommandID()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method
