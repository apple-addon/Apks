.class public Lcom/apple/android/music/data/storeplatform/ContentTypeToMediaLibraryEntityType;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final mapContentTypeToEntityType(I)Lcom/apple/android/medialibrary/library/MediaLibrary$e;
    .locals 1

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    if-eq p0, v0, :cond_2

    .line 4
    .line 5
    const/16 v0, 0x1b

    .line 6
    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    .line 9
    const/16 v0, 0x1e

    .line 10
    .line 11
    if-eq p0, v0, :cond_1

    .line 12
    .line 13
    const/16 v0, 0x21

    .line 14
    .line 15
    if-eq p0, v0, :cond_0

    .line 16
    .line 17
    packed-switch p0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeUnknown:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_0
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeGenre:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 24
    .line 25
    return-object p0

    .line 26
    :pswitch_1
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeComposer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_2
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    :pswitch_3
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbumArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_1
    :pswitch_4
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_2
    :pswitch_5
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_4
        :pswitch_5
        :pswitch_2
        :pswitch_5
        :pswitch_3
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
