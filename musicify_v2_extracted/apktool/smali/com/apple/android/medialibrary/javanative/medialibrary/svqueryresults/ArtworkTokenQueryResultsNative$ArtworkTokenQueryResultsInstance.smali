.class public Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsInstance;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/ArtworkTokenQueryResultsNative;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ArtworkTokenQueryResultsInstance"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "ArtworkTokenQueryResults"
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
.method public native getAlbumPids()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getAllArtworkInfo()Lcom/apple/android/medialibrary/javanative/medialibrary/utils/SVArtworkInfoVector$SVArtworkInfoVectorPtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getArtworkInfoForPersistentID(J)Lcom/apple/android/medialibrary/javanative/medialibrary/utils/SVArtworkInfoVector$SVArtworkInfoVectorPtr;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "int64_t"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native numOfTokens()I
.end method
