.class public Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsSRef;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SVPlaylistItemsQueryResultsSRef"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<SVMediaLibraryPlaylistItemsQueryResults>"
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

.method private static native castToPlaylistItemsQueryResults(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsSRef;
    .param p0    # Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::dynamic_pointer_cast<SVMediaLibraryPlaylistItemsQueryResults>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method

.method public static create(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsSRef;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsSRef;->castToPlaylistItemsQueryResults(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsSRef;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public native get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsNative;
.end method
