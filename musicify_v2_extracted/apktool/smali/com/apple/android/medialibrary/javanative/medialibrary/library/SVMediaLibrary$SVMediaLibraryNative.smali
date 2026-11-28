.class public Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SVMediaLibraryNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "SVMediaLibrary"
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

.method public static native createLibrary(Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundlePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;)Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;
    .param p0    # Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundlePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p5    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p6    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p7    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p8    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::make_shared<SVMediaLibraryImpl>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method

.method public static native createLibrary(Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundlePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;Ljava/lang/String;ZLcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;)Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;
    .param p0    # Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundlePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p4    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p5    # Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p6    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p7    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p8    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p9    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p10    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p11    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::make_shared<SVMediaLibraryImpl>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method


# virtual methods
.method public native addArtworkRecipeToPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Ljava/lang/String;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native addArtworkURLToPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Ljava/lang/String;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native addCollaborators(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVPersonNative$SVPersonVector;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVPersonNative$SVPersonVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native addItemToHistoryPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native addItemToPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;Ljava/lang/String;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native addItemsToLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;ZLcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;)V
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native addItemsToPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;Ljava/lang/String;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native addStoreItemToLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native approveCollaboration(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ApproveCollaborationCallback;)V
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p4    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ApproveCollaborationCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native changeCollaborationInviteType(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;ZLcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ChangeCollaborationInviteTypeCallback;)V
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ChangeCollaborationInviteTypeCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native changePlaylistSortDescriptor(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;II)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native checkContext(ILorg/bytedeco/javacpp/BytePointer;ILcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;)V
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "uint32_t"
            }
        .end annotation
    .end param
    .param p4    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native checkLibraryIntegrity(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native clearDownloadedItems(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native clearDownloadingItems()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native clearHistoryPlaylist()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native clearItemDownloadState(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;I)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "SVMediaLibrary::SVDownloadSource"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native crash()V
.end method

.method public native deleteFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native deorphanLibraryItems(Ljava/lang/String;ZLcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native endCollaboration(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/EndCollaborationCallback;)V
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/EndCollaborationCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native flushPendingChanges()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getAddToFavoritesBehavior()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "mlcore::AddToFavoritesBehavior"
        }
    .end annotation
.end method

.method public native getAddToPlaylistBehavior()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "mlcore::AddToPlaylistBehavior"
        }
    .end annotation
.end method

.method public native incrementPlayCount(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native incrementSkipCount(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native initialize(Ljava/lang/String;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/InitializeLibraryErrorCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVInitialLibraryRevisionStepsStatusNative;ZZ)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/InitializeLibraryErrorCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p5    # Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVInitialLibraryRevisionStepsStatusNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p6    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p7    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native isEmpty(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Z
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public native joinCollaboration(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/JoinCollaborationCallback;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/JoinCollaborationCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native leaveCollaboration(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LeaveCollaborationCallback;)V
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LeaveCollaborationCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native libraryDownloadRevisionNumber()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native libraryRevisionNumber()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native lookupAndRefreshCatalogItemsInLibrary()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native pinLimitReached()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native privateListening()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native publishPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/PublishPlaylistCallback;)V
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/PublishPlaylistCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native publishPlaylists(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/PlaylistsVisibleStateUpdates;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/PlaylistsVisibleStateUpdates;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryAlbumsForComposer(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryAlbumsForGenre(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryAlbumsFromArtist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryAlbumsFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryArtistsFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryArtworkTokens(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;IZ)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "mlcore::Artwork::Type"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryCollaboratorsFromPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryComposersFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryEntitiesFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVEntitiesQueryParams;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVEntitiesQueryParams;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryEntitiesMetadata(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryEntitiesMetadata(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryGenresFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryItemsFromAlbum(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryItemsFromArtist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryItemsFromComposer(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryItemsFromEntities(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryItemsFromHistoryPlaylist()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryItemsFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryItemsFromPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryPinsFromLibrary()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryPlaylistItemReactions(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryPlaylistsFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryReactionsFromPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryTVEpisodesFromSeason(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryTVSeasonsFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryTVSeasonsFromShow(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryTVShowsFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native queryTotalDownloadedSpace(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)J
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public native reactionToPlaylistItem(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native refreshPrereleaseAlbumItemsMetadata(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;I)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "uint32_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native removeCollaboration(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Ljava/lang/String;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/RemoveCollaborationCallback;)V
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/RemoveCollaborationCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native removeItemFromPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;I)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native reset()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native resetCollaborationInviteUrl(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ResetCollaborationInviteUrlCallback;)V
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ResetCollaborationInviteUrlCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native searchForPattern(Ljava/lang/String;ILcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "mlcore::EntityType"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native searchForPlaylistItemsWithPattern(Ljava/lang/String;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native setAddToFavoritesBehavior(I)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "mlcore::AddToFavoritesBehavior"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native setAddToPlaylistBehavior(I)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "mlcore::AddToPlaylistBehavior"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native setCachedAssetItem(Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;IZ)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native setCollectionPartiallyDownloaded(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;I)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "SVMediaLibrary::SVDownloadSource"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native setEntitiesLikeState(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native setItemDownloadPath(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Ljava/lang/String;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native setItemDownloaded(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Ljava/lang/String;JJIZJ)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p3    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p5    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p7    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p8    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p9    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native setPinState(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native setPrivateListening(Z)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native startCollaboration(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;ZLcom/apple/android/medialibrary/javanative/medialibrary/callbacks/StartCollaborationCallback;)V
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/StartCollaborationCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native subscribeToPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native syncPlaylistToCloud(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native updateAlbumItemsAvailability(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native updateEntitiesMetadata(Ljava/lang/String;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native updateLibrary(ILcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UpdateLibraryReason"
            }
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native updateSubscribedPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;I)Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistUpdateResult;
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UpdateLibraryReason"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
