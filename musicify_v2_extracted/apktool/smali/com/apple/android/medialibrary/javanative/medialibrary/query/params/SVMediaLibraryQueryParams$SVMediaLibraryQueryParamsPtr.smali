.class public Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SVMediaLibraryQueryParamsPtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<SVMediaLibraryQueryParams>"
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


# virtual methods
.method public native get()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsNative;
.end method
