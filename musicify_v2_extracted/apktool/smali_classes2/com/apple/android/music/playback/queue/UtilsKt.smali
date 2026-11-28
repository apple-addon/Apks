.class public final Lcom/apple/android/music/playback/queue/UtilsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\t\u001a\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0005\u0010\u000b\u001a&\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000c\u001a\u00020\u00042\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rH\u0086@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a\u001d\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/android/medialibrary/results/l;",
        "queryResults",
        "",
        "index",
        "",
        "collectDebugInformation",
        "(Lcom/apple/android/medialibrary/results/l;I)Ljava/lang/String;",
        "Lcom/apple/android/music/model/PlaybackItem;",
        "item",
        "(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;",
        "Lcom/apple/android/music/playback/model/LibraryMediaItem;",
        "(Lcom/apple/android/music/playback/model/LibraryMediaItem;)Ljava/lang/String;",
        "type",
        "",
        "Lcom/apple/android/music/playback/model/StoreMediaItem;",
        "items",
        "",
        "enrichMediaItems",
        "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/model/RadioStation;",
        "radioStation",
        "Lcom/apple/android/music/playback/model/PlayerRadioStation;",
        "convertToPlaybackRadioStation",
        "(Lcom/apple/android/music/model/RadioStation;)Lcom/apple/android/music/playback/model/PlayerRadioStation;",
        "containerType",
        "itemType",
        "convertTypesForQueueItemsAdded",
        "(II)I",
        "app_fuseRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final collectDebugInformation(Lcom/apple/android/medialibrary/results/l;I)Ljava/lang/String;
    .locals 1

    const-string v0, "queryResults"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    const-string p1, "getItemAtIndex(...)"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p1, p0, Lcom/apple/android/music/model/PlaybackItem;

    if-eqz p1, :cond_0

    .line 3
    check-cast p0, Lcom/apple/android/music/model/PlaybackItem;

    invoke-static {p0}, Lcom/apple/android/music/playback/queue/UtilsKt;->collectDebugInformation(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final collectDebugInformation(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;
    .locals 16

    const-string v0, "item"

    move-object/from16 v1, p0

    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-interface {v1}, Lcom/apple/android/music/model/PlaybackItem;->isAvailable()Z

    move-result v0

    .line 5
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    move-result v2

    .line 6
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    move-result v3

    .line 7
    invoke-interface {v1}, Lcom/apple/android/music/model/PlaybackItem;->getCloudId()J

    move-result-wide v4

    .line 8
    invoke-interface {v1}, Lcom/apple/android/music/model/PlaybackItem;->getCloudLibraryUniversalId()Ljava/lang/String;

    move-result-object v10

    .line 9
    invoke-interface {v1}, Lcom/apple/android/music/model/PlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    move-result-object v14

    .line 10
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getReportingAdamId()J

    move-result-wide v6

    if-nez v2, :cond_0

    .line 11
    invoke-static {v14}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_0

    const-wide/16 v8, 0x0

    cmp-long v8, v6, v8

    if-nez v8, :cond_0

    .line 12
    invoke-static {v14}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v6

    .line 13
    :cond_0
    invoke-interface {v1}, Lcom/apple/android/music/model/PlaybackItem;->shouldReportPlayActivity()Z

    move-result v1

    .line 14
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object v8

    const/4 v9, 0x0

    if-eqz v8, :cond_1

    .line 15
    move-object v11, v8

    check-cast v11, Lcom/apple/android/medialibrary/library/a;

    invoke-virtual {v11}, Lcom/apple/android/medialibrary/library/a;->q0()J

    move-result-wide v11

    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v11

    goto :goto_0

    :cond_1
    move-object v11, v9

    :goto_0
    if-eqz v8, :cond_2

    .line 16
    check-cast v8, Lcom/apple/android/medialibrary/library/a;

    invoke-virtual {v8}, Lcom/apple/android/medialibrary/library/a;->h0()J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    :cond_2
    move-object v12, v9

    .line 17
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v8

    .line 18
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 19
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    .line 20
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    .line 21
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    .line 22
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v13

    .line 23
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    move-object v6, v0

    move-object v7, v2

    move-object v0, v8

    move-object v8, v3

    filled-new-array/range {v6 .. v15}, [Ljava/lang/Object;

    move-result-object v1

    const/16 v2, 0xa

    .line 24
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    const-string v2, "cloud-asset-available:%b,in-library:%b,is-downloaded:%b,cloud-id:%d,universal-cloud-id:%s,cloud-revision:%d,last-cloud-sync-date:%d,reporting-adam-id:%d,adam-id:%s,needs-reporting:%b"

    invoke-static {v0, v2, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static final collectDebugInformation(Lcom/apple/android/music/playback/model/LibraryMediaItem;)Ljava/lang/String;
    .locals 17

    const-string v0, "item"

    move-object/from16 v1, p0

    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->isAvailable()Z

    move-result v0

    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->inLibrary()Z

    move-result v2

    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->isDownloaded()Z

    move-result v3

    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->getCloudId()J

    move-result-wide v4

    .line 29
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->getCloudLibraryUniversalId()Ljava/lang/String;

    move-result-object v10

    .line 30
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->getReportingAdamId()J

    move-result-wide v6

    .line 31
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    move-result-object v14

    .line 32
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->shouldReportPlayActivity()Z

    move-result v1

    .line 33
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object v8

    const-wide/16 v11, 0x0

    if-eqz v8, :cond_0

    .line 34
    move-object v9, v8

    check-cast v9, Lcom/apple/android/medialibrary/library/a;

    invoke-virtual {v9}, Lcom/apple/android/medialibrary/library/a;->q0()J

    move-result-wide v15

    goto :goto_0

    :cond_0
    move-wide v15, v11

    :goto_0
    if-eqz v8, :cond_1

    .line 35
    check-cast v8, Lcom/apple/android/medialibrary/library/a;

    invoke-virtual {v8}, Lcom/apple/android/medialibrary/library/a;->h0()J

    move-result-wide v11

    .line 36
    :cond_1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v8

    .line 37
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 38
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    .line 39
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    .line 40
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    .line 41
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    .line 42
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    .line 43
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v13

    .line 44
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    move-object v6, v0

    move-object v7, v2

    move-object v11, v4

    move-object v0, v8

    move-object v8, v3

    filled-new-array/range {v6 .. v15}, [Ljava/lang/Object;

    move-result-object v1

    const/16 v2, 0xa

    .line 45
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    const-string v2, "cloud-asset-available:%b,in-library:%b,is-downloaded:%b,cloud-id:%d,universal-cloud-id:%s,cloud-revision:%d,last-cloud-sync-date:%d,reporting-adam-id:%d,adam-id:%s,needs-reporting:%b"

    invoke-static {v0, v2, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static final convertToPlaybackRadioStation(Lcom/apple/android/music/model/RadioStation;)Lcom/apple/android/music/playback/model/PlayerRadioStation;
    .locals 12

    .line 1
    const-string v0, "radioStation"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/playback/model/PlayerRadioStation;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getUrl()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioStation;->getStationProviderName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioStation;->isExplicit()Z

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioStation;->getIsMediaKindVideo()Z

    .line 33
    .line 34
    .line 35
    move-result v8

    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioStation;->hasWidevineEncryption()Z

    .line 37
    .line 38
    .line 39
    move-result v9

    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioStation;->isLiveRadio()Z

    .line 41
    .line 42
    .line 43
    move-result v10

    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioStation;->getStreamingRadioSubType()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v11

    .line 48
    invoke-direct/range {v1 .. v11}, Lcom/apple/android/music/playback/model/PlayerRadioStation;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-object v1
.end method

.method public static final convertTypesForQueueItemsAdded(II)I
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    if-eq p0, v1, :cond_0

    .line 6
    .line 7
    packed-switch p1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :pswitch_0
    const/16 p0, 0x1f

    .line 13
    .line 14
    return p0

    .line 15
    :pswitch_1
    const/16 p0, 0xe

    .line 16
    .line 17
    return p0

    .line 18
    :pswitch_2
    const/16 p0, 0x2a

    .line 19
    .line 20
    return p0

    .line 21
    :pswitch_3
    const/16 p0, 0x1b

    .line 22
    .line 23
    return p0

    .line 24
    :pswitch_4
    const/16 p0, 0x1e

    .line 25
    .line 26
    return p0

    .line 27
    :pswitch_5
    return v1

    .line 28
    :pswitch_6
    return v0

    .line 29
    :cond_0
    const/4 p0, 0x4

    .line 30
    return p0

    .line 31
    :cond_1
    const/4 p0, 0x3

    .line 32
    return p0

    .line 33
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final enrichMediaItems(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/playback/queue/UtilsKt$enrichMediaItems$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/queue/UtilsKt$enrichMediaItems$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/queue/UtilsKt$enrichMediaItems$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/queue/UtilsKt$enrichMediaItems$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/queue/UtilsKt$enrichMediaItems$1;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lcom/apple/android/music/playback/queue/UtilsKt$enrichMediaItems$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/playback/queue/UtilsKt$enrichMediaItems$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/playback/queue/UtilsKt$enrichMediaItems$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/playback/queue/UtilsKt$enrichMediaItems$1;->L$0:Ljava/lang/Object;

    .line 37
    .line 38
    move-object p1, p0

    .line 39
    check-cast p1, Ljava/util/List;

    .line 40
    .line 41
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    if-eqz p2, :cond_3

    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_3
    move-object p2, p1

    .line 66
    check-cast p2, Ljava/lang/Iterable;

    .line 67
    .line 68
    new-instance v2, Ljava/util/ArrayList;

    .line 69
    .line 70
    const/16 v4, 0xa

    .line 71
    .line 72
    invoke-static {p2, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-eqz v4, :cond_4

    .line 88
    .line 89
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    check-cast v4, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 94
    .line 95
    invoke-virtual {v4}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_4
    new-instance p2, Lkotlin/Pair;

    .line 104
    .line 105
    const-string v4, "fields[albums]"

    .line 106
    .line 107
    const-string v5, "editorialVideo"

    .line 108
    .line 109
    invoke-direct {p2, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    new-instance v4, Lkotlin/Pair;

    .line 113
    .line 114
    const-string v5, "include[songs]"

    .line 115
    .line 116
    const-string v6, "albums"

    .line 117
    .line 118
    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    filled-new-array {p2, v4}, [Lkotlin/Pair;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-static {p2}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    iput-object p1, v0, Lcom/apple/android/music/playback/queue/UtilsKt$enrichMediaItems$1;->L$0:Ljava/lang/Object;

    .line 134
    .line 135
    iput v3, v0, Lcom/apple/android/music/playback/queue/UtilsKt$enrichMediaItems$1;->label:I

    .line 136
    .line 137
    check-cast v4, Lw9/Q;

    .line 138
    .line 139
    invoke-virtual {v4, p0, v2, p2, v0}, Lw9/Q;->H(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    if-ne p2, v1, :cond_5

    .line 144
    .line 145
    return-object v1

    .line 146
    :cond_5
    :goto_2
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 147
    .line 148
    check-cast p1, Ljava/lang/Iterable;

    .line 149
    .line 150
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    :cond_6
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    if-eqz p1, :cond_a

    .line 159
    .line 160
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    check-cast p1, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 165
    .line 166
    const/4 v0, 0x0

    .line 167
    if-eqz p2, :cond_8

    .line 168
    .line 169
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    if-eqz v1, :cond_8

    .line 174
    .line 175
    array-length v2, v1

    .line 176
    const/4 v3, 0x0

    .line 177
    move v4, v3

    .line 178
    :goto_4
    if-ge v4, v2, :cond_8

    .line 179
    .line 180
    aget-object v5, v1, v4

    .line 181
    .line 182
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    invoke-static {v6, v7, v3}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 191
    .line 192
    .line 193
    move-result v6

    .line 194
    if-eqz v6, :cond_7

    .line 195
    .line 196
    move-object v0, v5

    .line 197
    goto :goto_5

    .line 198
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_8
    :goto_5
    if-eqz v0, :cond_9

    .line 202
    .line 203
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideos()Ljava/util/Map;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    if-eqz v1, :cond_9

    .line 208
    .line 209
    invoke-static {p1, v1}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->applyEditorialVideo(Lcom/apple/android/music/playback/model/StoreMediaItem;Ljava/util/Map;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 210
    .line 211
    .line 212
    :cond_9
    if-eqz v0, :cond_6

    .line 213
    .line 214
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkJoeColors()[Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    if-eqz v0, :cond_6

    .line 219
    .line 220
    invoke-static {p1, v0}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->applyArtworkJoeColors(Lcom/apple/android/music/playback/model/StoreMediaItem;[Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    goto :goto_3

    .line 224
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 225
    .line 226
    return-object p0
.end method
