.class public Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SVPlaylistItemsQueryResultsNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "SVMediaLibraryPlaylistItemsQueryResults"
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
.method public native getPlaylistItemPersistentIDs()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorPtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
