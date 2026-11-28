.class public final synthetic LG8/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LC3/w$a;
.implements LTf/e;
.implements LDh/g;
.implements Lug/b;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LG8/p;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LG8/p;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lug/a;)V
    .locals 1

    .line 1
    iget-object p0, p0, LG8/p;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lrg/a;

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object v0, p0, Lrg/a;->b:Lug/b;

    .line 7
    .line 8
    instance-of v0, v0, Lug/c;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lrg/a;->c:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    iget-object v0, p0, Lrg/a;->b:Lug/b;

    .line 21
    .line 22
    invoke-interface {v0, p1}, Lug/b;->a(Lug/a;)V

    .line 23
    .line 24
    .line 25
    monitor-exit p0

    .line 26
    return-void

    .line 27
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw p1
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LG8/p;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LG8/p;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    :pswitch_0
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    check-cast v1, [I

    .line 16
    .line 17
    aput p0, v1, v0

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_1
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 24
    .line 25
    check-cast v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$a;

    .line 26
    .line 27
    iget-object p0, v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$a;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->X:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 30
    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void

    .line 37
    :pswitch_2
    check-cast v1, Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 38
    .line 39
    check-cast p1, Ljava/lang/Throwable;

    .line 40
    .line 41
    invoke-static {v1, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->i(Lcom/apple/android/music/library/LibraryBaseViewModel;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/model/ConnectPostResponse;

    .line 46
    .line 47
    sget p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->W0:I

    .line 48
    .line 49
    check-cast v1, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/model/ConnectPostResponse;->getPost()Lcom/apple/android/music/model/ConnectPost;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    if-eqz p0, :cond_2

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseStorePlatformResponse;->getStorePlatformData()Ljava/util/Map;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-eqz p0, :cond_2

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/model/ConnectPostResponse;->getPost()Lcom/apple/android/music/model/ConnectPost;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    iput-object p0, v1, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->T0:Lcom/apple/android/music/model/ConnectPost;

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseStorePlatformResponse;->getStorePlatformData()Ljava/util/Map;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    iget-object p1, v1, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->T0:Lcom/apple/android/music/model/ConnectPost;

    .line 79
    .line 80
    iget-object p1, p1, Lcom/apple/android/music/model/ConnectPost;->targetId:Ljava/lang/String;

    .line 81
    .line 82
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    check-cast p0, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 87
    .line 88
    if-eqz p0, :cond_1

    .line 89
    .line 90
    iget-object p1, v1, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->T0:Lcom/apple/android/music/model/ConnectPost;

    .line 91
    .line 92
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/ConnectPost;->setPostItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getUrl()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    iput-object p0, v1, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->S0:Ljava/lang/String;

    .line 100
    .line 101
    :cond_1
    iget-object p0, v1, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->T0:Lcom/apple/android/music/model/ConnectPost;

    .line 102
    .line 103
    invoke-virtual {v1, p0}, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->Y0(Lcom/apple/android/music/model/ConnectPost;)V

    .line 104
    .line 105
    .line 106
    :cond_2
    return-void

    .line 107
    :pswitch_4
    check-cast p1, Ljava/lang/Boolean;

    .line 108
    .line 109
    sget-object p0, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 110
    .line 111
    new-instance p0, Landroid/os/Bundle;

    .line 112
    .line 113
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v0, "com.apple.android.music.playback.command.COMMAND_ARGUMENT_OVERWRITE_CAST_REMOTE_QUEUE"

    .line 117
    .line 118
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 123
    .line 124
    .line 125
    new-instance p1, LJ4/r4;

    .line 126
    .line 127
    const-string v0, "com.apple.android.music.playback.command.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE"

    .line 128
    .line 129
    invoke-direct {p1, v0, p0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 130
    .line 131
    .line 132
    check-cast v1, LJ4/B;

    .line 133
    .line 134
    invoke-virtual {v1, p1, p0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :pswitch_5
    check-cast p1, Ljava/lang/Throwable;

    .line 139
    .line 140
    const-string p0, "it"

    .line 141
    .line 142
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    const-string p0, "handleContainerItemDownloadComplete query operation resulted in ERROR"

    .line 146
    .line 147
    check-cast v1, LG8/x;

    .line 148
    .line 149
    invoke-virtual {v1, p0}, LG8/x;->k(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LG8/p;->a:I

    .line 2
    .line 3
    iget-object p0, p0, LG8/p;->b:Ljava/lang/Object;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/common/O;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/common/N;->g(Lcom/apple/android/music/common/N;Lcom/apple/android/music/common/O;)LIh/j;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :pswitch_0
    check-cast p0, LJ4/z4;

    .line 18
    .line 19
    check-cast p1, Landroid/graphics/Bitmap;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget p0, p0, LJ4/z4;->b:I

    .line 29
    .line 30
    if-gt v0, p0, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-le v0, p0, :cond_1

    .line 37
    .line 38
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    int-to-float p0, p0

    .line 47
    int-to-float v0, v0

    .line 48
    div-float v2, p0, v0

    .line 49
    .line 50
    int-to-float v1, v1

    .line 51
    div-float/2addr p0, v1

    .line 52
    invoke-static {v2, p0}, Ljava/lang/Math;->min(FF)F

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    mul-float/2addr v0, p0

    .line 57
    float-to-int v0, v0

    .line 58
    mul-float/2addr v1, p0

    .line 59
    float-to-int p0, v1

    .line 60
    const/4 v1, 0x1

    .line 61
    invoke-static {p1, v0, p0, v1}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    :cond_1
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 66
    .line 67
    const/16 v0, 0x1f

    .line 68
    .line 69
    if-lt p0, v0, :cond_2

    .line 70
    .line 71
    invoke-static {p1}, LC3/D;->b(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :cond_2
    return-object p1

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LG8/p;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lz3/D;

    .line 6
    .line 7
    invoke-interface {p1, p0}, Lz3/F$c;->onPlayerErrorChanged(Lz3/D;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
