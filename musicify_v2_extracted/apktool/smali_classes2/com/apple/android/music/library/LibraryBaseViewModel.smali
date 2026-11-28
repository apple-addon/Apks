.class public abstract Lcom/apple/android/music/library/LibraryBaseViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "LibraryBaseViewModel"


# instance fields
.field protected activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

.field private buttonTextLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private buttonVisibleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private compositeDisposable:LAh/a;

.field private defaultOfflineBannerVisibility:Z

.field private determinateLoaderText:Ljava/lang/String;

.field private errorDescriptionTextLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private errorTitleTextLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private errorTitleVisibleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private finishingUpLoaderText:Ljava/lang/String;

.field private initialLoaderText:Ljava/lang/String;

.field protected isRefreshingLibrary:Z

.field private isReinitializeLibraryPending:Z

.field private latestUpdateEvent:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

.field protected libraryProgressLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected libraryProgressLoaderVisibileLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field protected libraryProgressLoaderisIndeterminateLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field protected libraryProgressTextLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mediaLibraryInitializeTypeLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

.field protected offlineBannerVisible:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field protected parentFragmentAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

.field private showErrorLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private updateToolBarView:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->isRefreshingLibrary:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->defaultOfflineBannerVisibility:Z

    .line 8
    .line 9
    new-instance v1, LAh/a;

    .line 10
    .line 11
    invoke-direct {v1}, LAh/a;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->compositeDisposable:LAh/a;

    .line 15
    .line 16
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->isReinitializeLibraryPending:Z

    .line 17
    .line 18
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLoaderVisibileLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 24
    .line 25
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLoaderisIndeterminateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 38
    .line 39
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 40
    .line 41
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 45
    .line 46
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 47
    .line 48
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 52
    .line 53
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 54
    .line 55
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 59
    .line 60
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 61
    .line 62
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 66
    .line 67
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 68
    .line 69
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorDescriptionTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 73
    .line 74
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 75
    .line 76
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->mediaLibraryInitializeTypeLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 80
    .line 81
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 82
    .line 83
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 87
    .line 88
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 89
    .line 90
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 91
    .line 92
    .line 93
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->offlineBannerVisible:Landroidx/lifecycle/MutableLiveData;

    .line 94
    .line 95
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 96
    .line 97
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 101
    .line 102
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    new-instance v0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 108
    .line 109
    invoke-direct {v0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 110
    .line 111
    .line 112
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateToolBarView:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 113
    .line 114
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/library/LibraryBaseViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->lambda$updateLibrary$9(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/library/LibraryBaseViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)Lzh/q;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->lambda$getRefreshInstanceSingle$6(Lcom/apple/android/medialibrary/results/SVMediaError;)Lzh/q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->lambda$observeForLibraryUpdateEvents$1(Ljava/lang/Boolean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/library/LibraryBaseViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->lambda$resetAndInitializeLibrary$2(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private displayLibraryUpdateErrorInBanner()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    const/16 v1, 0x32

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->refreshLoadingStatusBanner(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private displayNoInternetMessageInBanner()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->refreshLoadingStatusBanner(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/library/LibraryBaseViewModel;Ljava/lang/Boolean;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->lambda$observeForLibraryUpdateEvents$0(Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lcom/apple/android/music/library/LibraryBaseViewModel;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->lambda$getRefreshInstanceSingle$4()Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Ljava/lang/Boolean;)Lzh/q;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->lambda$getRefreshInstanceSingle$5(Ljava/lang/Boolean;)Lzh/q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private getErrorMessageDueToUpdateLibrary()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->latestUpdateEvent:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v1, "Error: "

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->latestUpdateEvent:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 13
    .line 14
    iget v1, v1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x1

    .line 24
    const-string v2, "LF_LoadingErr"

    .line 25
    .line 26
    invoke-static {v2, v0, v1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->latestUpdateEvent:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 30
    .line 31
    iget v0, v0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    if-eq v0, v1, :cond_3

    .line 35
    .line 36
    const/4 v1, 0x3

    .line 37
    if-eq v0, v1, :cond_2

    .line 38
    .line 39
    const/16 v1, 0x32

    .line 40
    .line 41
    if-eq v0, v1, :cond_1

    .line 42
    .line 43
    const/16 v1, 0x33

    .line 44
    .line 45
    if-eq v0, v1, :cond_0

    .line 46
    .line 47
    packed-switch v0, :pswitch_data_0

    .line 48
    .line 49
    .line 50
    packed-switch v0, :pswitch_data_1

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :pswitch_0
    const v0, 0x7f1405e4

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :pswitch_1
    const v0, 0x7f1405e5

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :pswitch_2
    const v0, 0x7f1405e3

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0

    .line 78
    :pswitch_3
    const v0, 0x7f1405e6

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :pswitch_4
    const v0, 0x7f1405e0

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :pswitch_5
    const v0, 0x7f1405df

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    :pswitch_6
    const v0, 0x7f1405e1

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :cond_0
    const v0, 0x7f1405de

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    return-object p0

    .line 118
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getErrorTitleByCloudErrorCode()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0

    .line 123
    :cond_2
    const v0, 0x7f1405d9

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    return-object p0

    .line 131
    :cond_3
    const v0, 0x7f1405e2

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    return-object p0

    .line 139
    :cond_4
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getErrorTitleByCloudErrorCode()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    return-object p0

    .line 144
    nop

    .line 145
    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    :pswitch_data_1
    .packed-switch 0x14
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private getErrorTitleByCloudErrorCode()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f1405de

    .line 6
    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 25
    .line 26
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    sget-object v2, Lcom/apple/android/music/library/LibraryBaseViewModel$c;->a:[I

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    aget v0, v2, v0

    .line 46
    .line 47
    const/4 v2, 0x1

    .line 48
    if-eq v0, v2, :cond_1

    .line 49
    .line 50
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->isInitialImport()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    const v0, 0x7f1405dc

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :cond_0
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :cond_1
    const v0, 0x7f1405e2

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :cond_2
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method

.method private getErrorTitleDueToInitialLoad(Lcom/apple/android/medialibrary/results/h;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object p1, p1, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 7
    .line 8
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->isInitialImport()Z

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->isInitialImport()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    const p1, 0x7f1405e7

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_1
    sget-object v1, Lcom/apple/android/medialibrary/results/h$a;->InitialLoadItemsFailed:Lcom/apple/android/medialibrary/results/h$a;

    .line 29
    .line 30
    const v2, 0x7f140587

    .line 31
    .line 32
    .line 33
    if-ne p1, v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    sget-object v1, Lcom/apple/android/medialibrary/results/h$a;->ValidationFailed:Lcom/apple/android/medialibrary/results/h$a;

    .line 41
    .line 42
    if-ne p1, v1, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    :cond_3
    :goto_0
    return-object v0
.end method

.method private getLibraryStateObserver()Lzh/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/k<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/library/LibraryBaseViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/LibraryBaseViewModel$a;-><init>(Lcom/apple/android/music/library/LibraryBaseViewModel;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private getRefreshInstanceSingle()Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Lcom/apple/android/music/library/a;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/library/a;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    new-instance p0, LMh/j;

    .line 21
    .line 22
    invoke-direct {p0, v0}, LMh/j;-><init>(Ljava/util/concurrent/Callable;)V

    .line 23
    .line 24
    .line 25
    sget-object v0, LWh/a;->c:LOh/f;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    new-instance v0, LH6/c;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_0
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 42
    .line 43
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Lcom/apple/android/medialibrary/library/a;->Y(Landroid/content/Context;)Lzh/m;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v1, LWh/a;->c:LOh/f;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    new-instance v1, LJ4/N0;

    .line 58
    .line 59
    const/16 v2, 0x8

    .line 60
    .line 61
    invoke-direct {v1, p0, v2}, LJ4/N0;-><init>(Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0
.end method

.method private getReinitializeInstanceSingle()Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    new-instance v0, Ljava/lang/Throwable;

    .line 17
    .line 18
    const-string v1, " : getReinitializeInstanceSingle: MediaLibrary is null"

    .line 19
    .line 20
    invoke-static {p0, v1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-direct {v0, p0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 33
    .line 34
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 39
    .line 40
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->c0(Landroid/content/Context;)Lzh/m;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method private getUpdateLibraryObserver()LSh/a;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/library/LibraryBaseViewModel$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/LibraryBaseViewModel$b;-><init>(Lcom/apple/android/music/library/LibraryBaseViewModel;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->compositeDisposable:LAh/a;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static synthetic h(Lcom/apple/android/music/library/LibraryBaseViewModel;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->lambda$resetAndInitializeLibrary$3(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private hideLibraryUpdateBanner()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->refreshLoadingStatusBanner(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic i(Lcom/apple/android/music/library/LibraryBaseViewModel;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->lambda$reinitializeLibrary$8(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private isInitialImport()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 2
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->q0()J

    move-result-wide v0

    goto :goto_0

    :cond_0
    const-wide/16 v0, -0x1

    :goto_0
    const-wide/16 v2, 0x0

    cmp-long p0, v0, v2

    if-gtz p0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static synthetic j(Lcom/apple/android/music/library/LibraryBaseViewModel;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->lambda$updateLibrary$10(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Lcom/apple/android/music/library/LibraryBaseViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->lambda$reinitializeLibrary$7(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/library/LibraryBaseViewModel;)LAh/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->compositeDisposable:LAh/a;

    .line 2
    .line 3
    return-object p0
.end method

.method private synthetic lambda$getRefreshInstanceSingle$4()Ljava/lang/Boolean;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->createInstance()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 5
    .line 6
    return-object p0
.end method

.method private static lambda$getRefreshInstanceSingle$5(Ljava/lang/Boolean;)Lzh/q;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 8
    .line 9
    const-string v0, "Failed to create MediaLibrary instance"

    .line 10
    .line 11
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Lcom/apple/android/medialibrary/library/a;->c0(Landroid/content/Context;)Lzh/m;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method private lambda$getRefreshInstanceSingle$6(Lcom/apple/android/medialibrary/results/SVMediaError;)Lzh/q;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->createInstance()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lja/J;->h()Z

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "Failed to create MediaLibrary instance"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 33
    .line 34
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/library/a;->c0(Landroid/content/Context;)Lzh/m;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method private lambda$observeForLibraryUpdateEvents$0(Ljava/lang/Boolean;)Ljava/lang/Boolean;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    move-object v0, p1

    .line 12
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->q:LXh/c;

    .line 15
    .line 16
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lcom/apple/android/music/common/D0;

    .line 25
    .line 26
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    new-instance v2, LKh/e;

    .line 34
    .line 35
    invoke-direct {v2, v0, v1}, LKh/e;-><init>(Lzh/i;LDh/e;)V

    .line 36
    .line 37
    .line 38
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getUpdateLibraryObserver()LSh/a;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v2, v0}, Lzh/i;->d(Lzh/k;)V

    .line 43
    .line 44
    .line 45
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 46
    .line 47
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    new-instance v0, Lcom/apple/android/music/common/D0;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    new-instance v1, LKh/e;

    .line 67
    .line 68
    invoke-direct {v1, p1, v0}, LKh/e;-><init>(Lzh/i;LDh/e;)V

    .line 69
    .line 70
    .line 71
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getLibraryStateObserver()Lzh/k;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {v1, p0}, Lzh/i;->d(Lzh/k;)V

    .line 76
    .line 77
    .line 78
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 82
    .line 83
    return-object p0
.end method

.method private static synthetic lambda$observeForLibraryUpdateEvents$1(Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    return-void
.end method

.method private synthetic lambda$reinitializeLibrary$7(Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->hideProgressBars()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 9
    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x0

    .line 21
    const-string v2, "LVM_ReInit"

    .line 22
    .line 23
    invoke-static {v2, v0, v1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_0

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 56
    .line 57
    .line 58
    :cond_0
    return-void
.end method

.method private synthetic lambda$reinitializeLibrary$8(Ljava/lang/Throwable;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->hideProgressBars()V

    .line 2
    .line 3
    .line 4
    const-string p1, "Error: "

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const-string v1, "LVM_ReInit"

    .line 8
    .line 9
    invoke-static {v1, p1, v0}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->canLoadContent()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->displayNoInternetMessageInBanner()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->displayLibraryUpdateErrorInBanner()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private synthetic lambda$resetAndInitializeLibrary$2(Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 6
    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v2, "/ "

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    move-object v3, v0

    .line 45
    check-cast v3, Lcom/apple/android/medialibrary/library/a;

    .line 46
    .line 47
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_0

    .line 52
    .line 53
    move v3, v2

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    const/4 v3, 0x0

    .line 56
    :goto_0
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const-string v3, "LVM_Reset"

    .line 64
    .line 65
    invoke-static {v3, v1, v2}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    if-eqz v0, :cond_1

    .line 69
    .line 70
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_1

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->initErrorLayout()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 86
    .line 87
    .line 88
    :cond_1
    return-void
.end method

.method private synthetic lambda$resetAndInitializeLibrary$3(Ljava/lang/Throwable;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x1

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    move p1, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v2, "Error.."

    .line 22
    .line 23
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-string v2, "LVM_Reset"

    .line 34
    .line 35
    invoke-static {v2, v1, v0}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    sget-object p1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->Unknown:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->displayLibraryUpdateErrorInBanner()V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method private synthetic lambda$updateLibrary$10(Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->isRefreshingLibrary:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->hideRefreshAnimation()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private synthetic lambda$updateLibrary$9(Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "updateLibrary :"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/4 v0, 0x1

    .line 24
    const-string v1, "BaseVM"

    .line 25
    .line 26
    invoke-static {v1, p1, v0}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->isRefreshingLibrary:Z

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->hideRefreshAnimation()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/library/LibraryBaseViewModel;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->latestUpdateEvent:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 3
    .line 4
    return-void
.end method

.method private setDisplayOfflineBanner(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->offlineBannerVisible:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private showLibraryLoadingError()V
    .locals 3

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    sget-object v0, LQb/a;->a:LQb/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, LQb/a;->j()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 30
    .line 31
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 32
    .line 33
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 34
    .line 35
    if-eq v0, v1, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getLoadingErrorTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->initErrorLayout()V

    .line 52
    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    invoke-direct {p0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->setDisplayOfflineBanner(Z)V

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 59
    .line 60
    invoke-virtual {v2, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 64
    .line 65
    const v2, 0x7f1405f9

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 76
    .line 77
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->mediaLibraryInitializeTypeLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 83
    .line 84
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_3
    :goto_0
    return-void
.end method

.method private updateToolBarView()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateToolBarView:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public canLoadContent()Z
    .locals 1

    .line 1
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast p0, Lmb/b;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lmb/b;->h(Landroid/content/Context;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public createInstance()V
    .locals 13

    .line 1
    :try_start_0
    invoke-static {}, Lja/c;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Lcom/apple/android/music/download/b;

    .line 14
    .line 15
    invoke-direct {v2}, Lcom/apple/android/music/download/b;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lja/J;->h()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->b()Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-static {}, Lja/Y;->o()Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v6, v0, Lcom/apple/android/music/AppleMusicApplication;->L:Lcom/apple/android/music/AppleMusicApplication$d;

    .line 35
    .line 36
    new-instance v7, Lcom/apple/android/music/X0;

    .line 37
    .line 38
    invoke-direct {v7}, Lcom/apple/android/music/X0;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v8, Lcom/apple/android/music/V0;

    .line 42
    .line 43
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v9, Lcom/apple/android/music/U0;

    .line 47
    .line 48
    invoke-direct {v9}, Lcom/apple/android/music/U0;-><init>()V

    .line 49
    .line 50
    .line 51
    new-instance v10, Lcom/apple/android/music/W0;

    .line 52
    .line 53
    invoke-direct {v10}, Lcom/apple/android/music/W0;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->d()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;

    .line 57
    .line 58
    .line 59
    move-result-object v11

    .line 60
    invoke-static/range {v1 .. v11}, Lcom/apple/android/medialibrary/library/a;->Z(Landroid/content/Context;Lcom/apple/android/music/download/b;ZLcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;ZLcom/apple/android/music/AppleMusicApplication$d;Lcom/apple/android/music/X0;Lcom/apple/android/music/V0;Lcom/apple/android/music/U0;Lcom/apple/android/music/W0;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;)Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :catch_0
    move-exception v0

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 67
    .line 68
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    new-instance v2, Lcom/apple/android/music/download/b;

    .line 73
    .line 74
    invoke-direct {v2}, Lcom/apple/android/music/download/b;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-static {}, Lja/J;->h()Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    invoke-static {}, Lja/Y;->o()Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iget-object v6, v0, Lcom/apple/android/music/AppleMusicApplication;->L:Lcom/apple/android/music/AppleMusicApplication$d;

    .line 90
    .line 91
    new-instance v7, Lcom/apple/android/music/X0;

    .line 92
    .line 93
    invoke-direct {v7}, Lcom/apple/android/music/X0;-><init>()V

    .line 94
    .line 95
    .line 96
    new-instance v8, Lcom/apple/android/music/V0;

    .line 97
    .line 98
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 99
    .line 100
    .line 101
    new-instance v9, Lcom/apple/android/music/U0;

    .line 102
    .line 103
    invoke-direct {v9}, Lcom/apple/android/music/U0;-><init>()V

    .line 104
    .line 105
    .line 106
    new-instance v10, Lcom/apple/android/music/W0;

    .line 107
    .line 108
    invoke-direct {v10}, Lcom/apple/android/music/W0;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->d()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;

    .line 112
    .line 113
    .line 114
    move-result-object v11

    .line 115
    sget-object v0, Lcom/apple/android/medialibrary/library/a;->E:Lcom/apple/android/medialibrary/library/a;

    .line 116
    .line 117
    const-class v12, Lcom/apple/android/medialibrary/library/a;

    .line 118
    .line 119
    monitor-enter v12
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 120
    const/4 v4, 0x0

    .line 121
    :try_start_1
    invoke-static/range {v1 .. v11}, Lcom/apple/android/medialibrary/library/a;->Z(Landroid/content/Context;Lcom/apple/android/music/download/b;ZLcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;ZLcom/apple/android/music/AppleMusicApplication$d;Lcom/apple/android/music/X0;Lcom/apple/android/music/V0;Lcom/apple/android/music/U0;Lcom/apple/android/music/W0;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;)Lcom/apple/android/medialibrary/library/MediaLibrary;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 122
    .line 123
    .line 124
    :try_start_2
    monitor-exit v12
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 125
    goto :goto_2

    .line 126
    :goto_0
    :try_start_3
    monitor-exit v12
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 127
    :try_start_4
    throw v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 128
    :catchall_0
    move-exception v0

    .line 129
    goto :goto_0

    .line 130
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->removeEmptyState()V

    .line 134
    .line 135
    .line 136
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLoaderVisibileLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 137
    .line 138
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 139
    .line 140
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    return-void
.end method

.method public getButtonTextLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getButtonVisibleLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContext()Landroid/content/Context;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getDeterminateLoaderText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->determinateLoaderText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getErrorDescriptionTextLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorDescriptionTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getErrorTitleTextLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getErrorTitleVisibleLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getFinishingUpLoaderText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->finishingUpLoaderText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getInitialLoaderText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->initialLoaderText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLatestUpdateEvent()Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->latestUpdateEvent:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLayoutId()I
    .locals 0

    .line 1
    const p0, 0x7f0d03f9

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public getLibraryProgressLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLibraryProgressLoaderVisibileLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLoaderVisibileLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLibraryProgressLoaderisIndeterminateLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLoaderisIndeterminateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLibraryProgressTextLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLoadingErrorTitle()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->isInitialImport()Z

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->isInitialImport()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 28
    .line 29
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;

    .line 30
    .line 31
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getErrorTitleDueToInitialLoad(Lcom/apple/android/medialibrary/results/h;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getErrorMessageDueToUpdateLibrary()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_1
    const v0, 0x7f1405d9

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public getMediaLibraryInitializeTypeLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->mediaLibraryInitializeTypeLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getOfflineBannerVisible()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->offlineBannerVisible:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getResources()Landroid/content/res/Resources;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getShowErrorLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStatusTextToDisplay(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/library/LibraryBaseViewModel$c;->b:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const v1, 0x7f1405f8

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x2

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x3

    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    if-eq p1, v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showLibraryLoadingError()V

    .line 26
    .line 27
    .line 28
    :goto_0
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    const p1, 0x7f1405f7

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_2
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method

.method public getString(I)Ljava/lang/String;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public varargs getString(I[Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0, p1, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public getUpdateToolBarView()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateToolBarView:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public hideProgressBars()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLoaderVisibileLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public hideRefreshAnimation()V
    .locals 0

    .line 1
    return-void
.end method

.method public init(Lcom/apple/android/music/viewmodel/b;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/viewmodel/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->parentFragmentAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 6
    .line 7
    return-void
.end method

.method public initErrorLayout()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->hideProgressBars()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public abstract initializePage()V
.end method

.method public isInitialImport(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Z
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    if-eq p1, p0, :cond_0

    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    if-eq p1, p0, :cond_0

    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ITEMS_INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    if-eq p1, p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public observeForLibraryUpdateEvents()V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 2
    .line 3
    new-instance v1, LEa/m;

    .line 4
    .line 5
    const/4 v2, 0x5

    .line 6
    invoke-direct {v1, p0, v2}, LEa/m;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    new-instance v2, LKh/o;

    .line 13
    .line 14
    invoke-direct {v2, v0, v1}, LKh/o;-><init>(Lzh/i;LDh/g;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, LJ3/w;

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    invoke-direct {v0, v1}, LJ3/w;-><init>(I)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Lcom/apple/android/music/common/D0;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v2, v0, v1}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->compositeDisposable:LAh/a;

    .line 37
    .line 38
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public onCleared()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->parentFragmentAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 7
    .line 8
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/ConnectedToNetworkEvent;)V
    .locals 2

    .line 3
    iget-boolean p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->isReinitializeLibraryPending:Z

    const/4 v0, 0x1

    .line 4
    const-string v1, "LF_NetworkEvent"

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->isReinitializeLibraryPending:Z

    .line 6
    const-string p1, "recoverLibraryFromStateError: "

    invoke-static {v1, p1, v0}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->recoverLibraryFromStateError()V

    return-void

    .line 8
    :cond_0
    invoke-static {}, LA/b;->g()Z

    move-result p1

    if-eqz p1, :cond_2

    .line 9
    sget-object p1, LQb/a;->a:LQb/a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LQb/a;->j()Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    return-void

    .line 10
    :cond_2
    :goto_0
    const-string p1, "onStart: "

    invoke-static {v1, p1, v0}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->onStart()V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/library/fragments/LibraryFragment$ReinitializeLibraryUpdateEvent;)V
    .locals 2

    .line 1
    const-string p1, "RecoverFromError: "

    const/4 v0, 0x0

    const-string v1, "LF_ReInitEvent"

    invoke-static {v1, p1, v0}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->recoverLibraryFromStateError()V

    return-void
.end method

.method public onMediaLibraryStateUpdate(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->isInitialImport(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 11
    .line 12
    if-ne p1, v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getStatusTextToDisplay(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {p0, v1, p1, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateMainLoader(ZLjava/lang/String;I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->hideProgressBars()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->observeForLibraryUpdateEvents()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->latestUpdateEvent:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->determinateLoaderText:Ljava/lang/String;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->finishingUpLoaderText:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->initialLoaderText:Ljava/lang/String;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->compositeDisposable:LAh/a;

    .line 11
    .line 12
    invoke-virtual {p0}, LAh/a;->d()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onUpdateLibraryEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 4

    .line 1
    iget v0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/16 v1, 0x32

    .line 7
    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->latestUpdateEvent:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 11
    .line 12
    :cond_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 19
    .line 20
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->isInitialImport(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Z

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->isInitialImport(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    iget v3, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 31
    .line 32
    if-eqz v2, :cond_5

    .line 33
    .line 34
    if-eq v3, v1, :cond_2

    .line 35
    .line 36
    packed-switch v3, :pswitch_data_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :pswitch_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showContent()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 49
    .line 50
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->removeEmptyState()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    :goto_0
    :pswitch_1
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 61
    .line 62
    if-ne v0, v1, :cond_4

    .line 63
    .line 64
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showLibraryLoadingError()V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateMainLoaderWithEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_5
    const/16 p1, 0x1e

    .line 73
    .line 74
    if-eq v3, p1, :cond_a

    .line 75
    .line 76
    const/16 p1, 0x1f

    .line 77
    .line 78
    if-eq v3, p1, :cond_8

    .line 79
    .line 80
    if-eq v3, v1, :cond_9

    .line 81
    .line 82
    const/16 p1, 0x33

    .line 83
    .line 84
    if-eq v3, p1, :cond_9

    .line 85
    .line 86
    const/16 p1, 0x3c

    .line 87
    .line 88
    if-eq v3, p1, :cond_7

    .line 89
    .line 90
    const/16 p1, 0x3d

    .line 91
    .line 92
    if-eq v3, p1, :cond_6

    .line 93
    .line 94
    :goto_1
    return-void

    .line 95
    :cond_6
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateToolBarView()V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showContent()V

    .line 100
    .line 101
    .line 102
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateToolBarView()V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showContent()V

    .line 107
    .line 108
    .line 109
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->hideProgressBars()V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showContent()V

    .line 114
    .line 115
    .line 116
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateToolBarView()V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    nop

    .line 121
    :pswitch_data_0
    .packed-switch 0x3d
        :pswitch_0
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public populateErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;ZZZ)V
    .locals 6

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->setDisplayOfflineBanner(Z)V

    .line 10
    .line 11
    .line 12
    const v0, 0x7f140496

    .line 13
    .line 14
    .line 15
    const v2, 0x7f140495

    .line 16
    .line 17
    .line 18
    if-eqz p3, :cond_1

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    invoke-direct {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->setDisplayOfflineBanner(Z)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorDescriptionTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    const p2, 0x7f14049b

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorDescriptionTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 58
    .line 59
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 67
    .line 68
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    sget-object p3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->DeviceOutOfMemory:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 75
    .line 76
    const-string v3, " "

    .line 77
    .line 78
    if-eq p1, p3, :cond_9

    .line 79
    .line 80
    sget-object p3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->ImportFileError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 81
    .line 82
    if-ne p1, p3, :cond_2

    .line 83
    .line 84
    goto/16 :goto_3

    .line 85
    .line 86
    :cond_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    const v4, 0x7f1405fb

    .line 91
    .line 92
    .line 93
    const v5, 0x7f1405fa

    .line 94
    .line 95
    .line 96
    if-eqz p3, :cond_3

    .line 97
    .line 98
    sget-object p3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->CloudServiceSessionNotInitialized:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 99
    .line 100
    if-eq p1, p3, :cond_3

    .line 101
    .line 102
    sget-object p3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->Unknown:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 103
    .line 104
    if-ne p1, p3, :cond_5

    .line 105
    .line 106
    :cond_3
    if-nez p2, :cond_5

    .line 107
    .line 108
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 109
    .line 110
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->isInitialImport()Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_4

    .line 120
    .line 121
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorDescriptionTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 122
    .line 123
    const p2, 0x7f1405dc

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, p2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorDescriptionTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 135
    .line 136
    invoke-virtual {p0, v5}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 144
    .line 145
    invoke-virtual {p0, v4}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 153
    .line 154
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 155
    .line 156
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->mediaLibraryInitializeTypeLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 160
    .line 161
    invoke-virtual {p0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :cond_5
    if-eqz p2, :cond_7

    .line 166
    .line 167
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->canLoadContent()Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-eqz p1, :cond_6

    .line 172
    .line 173
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 174
    .line 175
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorDescriptionTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 183
    .line 184
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p2

    .line 188
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 193
    .line 194
    const p2, 0x7f1405e8

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0, p2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorDescriptionTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 205
    .line 206
    const p2, 0x7f1405dd

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, p2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 217
    .line 218
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 219
    .line 220
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    return-void

    .line 224
    :cond_7
    sget-object p2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->CloudServiceSagaAddComputerError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 225
    .line 226
    if-ne p1, p2, :cond_8

    .line 227
    .line 228
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 229
    .line 230
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 231
    .line 232
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 240
    .line 241
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 242
    .line 243
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 247
    .line 248
    const p2, 0x7f140443

    .line 249
    .line 250
    .line 251
    invoke-virtual {p0, p2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorDescriptionTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 259
    .line 260
    const p2, 0x7f140442

    .line 261
    .line 262
    .line 263
    invoke-virtual {p0, p2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p2

    .line 267
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 271
    .line 272
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 273
    .line 274
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    return-void

    .line 278
    :cond_8
    iget-object p2, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 279
    .line 280
    sget-object p3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 281
    .line 282
    invoke-virtual {p2, p3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    iget-object p2, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorDescriptionTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 286
    .line 287
    new-instance p3, Ljava/lang/StringBuilder;

    .line 288
    .line 289
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 290
    .line 291
    .line 292
    invoke-virtual {p0, v5}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError$a;->a()I

    .line 303
    .line 304
    .line 305
    move-result p1

    .line 306
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 307
    .line 308
    .line 309
    move-result-object p1

    .line 310
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object p1

    .line 314
    const v0, 0x7f140af9

    .line 315
    .line 316
    .line 317
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object p1

    .line 321
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    invoke-virtual {p2, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 329
    .line 330
    .line 331
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 332
    .line 333
    invoke-virtual {p0, v4}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object p2

    .line 337
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 338
    .line 339
    .line 340
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 341
    .line 342
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 343
    .line 344
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->mediaLibraryInitializeTypeLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 348
    .line 349
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 350
    .line 351
    .line 352
    move-result-object p1

    .line 353
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    return-void

    .line 357
    :cond_9
    :goto_3
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorTitleVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 358
    .line 359
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 360
    .line 361
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->errorDescriptionTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 365
    .line 366
    const p2, 0x7f1405fd

    .line 367
    .line 368
    .line 369
    invoke-virtual {p0, p2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object p2

    .line 373
    invoke-virtual {p2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object p2

    .line 377
    const p3, 0x7f140484

    .line 378
    .line 379
    .line 380
    invoke-virtual {p0, p3}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object p3

    .line 384
    invoke-virtual {p2, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object p2

    .line 388
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 392
    .line 393
    const p2, 0x7f1405f9

    .line 394
    .line 395
    .line 396
    invoke-virtual {p0, p2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object p2

    .line 400
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 401
    .line 402
    .line 403
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->buttonVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 404
    .line 405
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 406
    .line 407
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->mediaLibraryInitializeTypeLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 411
    .line 412
    invoke-virtual {p0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 413
    .line 414
    .line 415
    return-void
.end method

.method public recoverLibraryFromStateError()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "LVM"

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v3, "recoverLibraryFromStateError/ "

    .line 13
    .line 14
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Lcom/apple/android/medialibrary/library/a;

    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v1, v0, v2}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const-string v0, "recoverLibraryFromStateError/ MediaLibrary instance is still NULL"

    .line 39
    .line 40
    invoke-static {v1, v0, v2}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->canLoadContent()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    iput-boolean v2, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->isReinitializeLibraryPending:Z

    .line 50
    .line 51
    invoke-static {}, LF9/o;->t()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_1

    .line 56
    .line 57
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Z)V

    .line 58
    .line 59
    .line 60
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->displayNoInternetMessageInBanner()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    if-nez v0, :cond_3

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateLibrary()V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_3
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 85
    .line 86
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 87
    .line 88
    .line 89
    move-result-wide v0

    .line 90
    const-wide/16 v2, 0x0

    .line 91
    .line 92
    cmp-long v0, v0, v2

    .line 93
    .line 94
    if-lez v0, :cond_4

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateLibrary()V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_4
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 105
    .line 106
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 107
    .line 108
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 113
    .line 114
    iget-object v1, v1, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;

    .line 115
    .line 116
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 117
    .line 118
    if-ne v0, v2, :cond_7

    .line 119
    .line 120
    if-eqz v1, :cond_7

    .line 121
    .line 122
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 127
    .line 128
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-eqz v0, :cond_5

    .line 133
    .line 134
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->reinitializeLibrary()V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :cond_5
    sget-object v0, Lcom/apple/android/medialibrary/results/h$a;->InitialLoadItemsFailed:Lcom/apple/android/medialibrary/results/h$a;

    .line 139
    .line 140
    iget-object v1, v1, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 141
    .line 142
    if-ne v1, v0, :cond_6

    .line 143
    .line 144
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->resetAndInitializeLibrary()V

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateLibrary()V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateLibrary()V

    .line 153
    .line 154
    .line 155
    return-void
.end method

.method public refreshLoadingStatusBanner(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public reinitializeLibrary()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->removeEmptyState()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLoaderVisibileLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getReinitializeInstanceSingle()Lzh/m;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, LJ4/Z;

    .line 24
    .line 25
    const/4 v2, 0x5

    .line 26
    invoke-direct {v1, p0, v2}, LJ4/Z;-><init>(Ljava/lang/Object;I)V

    .line 27
    .line 28
    .line 29
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    new-instance v3, LG8/p;

    .line 35
    .line 36
    const/4 v4, 0x6

    .line 37
    invoke-direct {v3, p0, v4}, LG8/p;-><init>(Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    iput-object v3, v2, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public removeEmptyState()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public resetAndInitializeLibrary()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getRefreshInstanceSingle()Lzh/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, LG8/l;

    .line 14
    .line 15
    const/4 v2, 0x4

    .line 16
    invoke-direct {v1, p0, v2}, LG8/l;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v3, LJ4/Y;

    .line 25
    .line 26
    const/16 v4, 0x8

    .line 27
    .line 28
    invoke-direct {v3, p0, v4}, LJ4/Y;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    iput-object v3, v2, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public restoreDisplayOfflineBanner()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->defaultOfflineBannerVisibility:Z

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->setDisplayOfflineBanner(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setDefaultOfflineBannerVisibility(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->defaultOfflineBannerVisibility:Z

    .line 2
    .line 3
    return-void
.end method

.method public showContent()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 9
    .line 10
    iget-object v2, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 11
    .line 12
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IDLE:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 13
    .line 14
    if-ne v2, v3, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 18
    .line 19
    const-string v4, "InitPage "

    .line 20
    .line 21
    if-ne v2, v3, :cond_4

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_4

    .line 28
    .line 29
    iget-object v2, v0, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 30
    .line 31
    if-eqz v2, :cond_3

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget-object v3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->CloudServiceSagaAddComputerError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 38
    .line 39
    if-ne v0, v3, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0, v3}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sget-object v3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->DeviceOutOfMemory:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 50
    .line 51
    if-ne v0, v3, :cond_2

    .line 52
    .line 53
    invoke-virtual {p0, v3}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Z)V

    .line 58
    .line 59
    .line 60
    :goto_0
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    goto :goto_2

    .line 69
    :cond_3
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 70
    .line 71
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->initializePage()V

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 79
    .line 80
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->initializePage()V

    .line 84
    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_5
    :goto_1
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->CloudServiceSessionNotInitialized:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 88
    .line 89
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 90
    .line 91
    .line 92
    const-string v4, "CloudServiceSessionNotInitialized"

    .line 93
    .line 94
    :goto_2
    const-string p0, "LF_SC"

    .line 95
    .line 96
    invoke-static {p0, v4, v1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public showEmptyState(Z)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-virtual {p0, p1, v2, v0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(ZLcom/apple/android/medialibrary/results/SVMediaError$a;ZZ)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, v0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(ZLcom/apple/android/medialibrary/results/SVMediaError$a;ZZ)V

    return-void
.end method

.method public showErrorView(Z)V
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v0, v1, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(ZLcom/apple/android/medialibrary/results/SVMediaError$a;ZZ)V

    return-void
.end method

.method public showErrorView(ZLcom/apple/android/medialibrary/results/SVMediaError$a;ZZ)V
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->initErrorLayout()V

    .line 5
    invoke-virtual {p0, p2, p1, p3, p4}, Lcom/apple/android/music/library/LibraryBaseViewModel;->populateErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;ZZZ)V

    return-void
.end method

.method public showExpiredTokenErrorView()V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v2, v0, v2, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(ZLcom/apple/android/medialibrary/results/SVMediaError$a;ZZ)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public showRefreshAnimation()V
    .locals 0

    .line 1
    return-void
.end method

.method public updateLibrary()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->hideLibraryUpdateBanner()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->isRefreshingLibrary:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showRefreshAnimation()V

    .line 8
    .line 9
    .line 10
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 11
    .line 12
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->UserInitiatedPoll:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 17
    .line 18
    new-instance v2, LJ4/P0;

    .line 19
    .line 20
    const/4 v3, 0x2

    .line 21
    invoke-direct {v2, p0, v3}, LJ4/P0;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    new-instance v3, LG8/r;

    .line 25
    .line 26
    const/4 v4, 0x6

    .line 27
    invoke-direct {v3, p0, v4}, LG8/r;-><init>(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, v3}, Lcom/apple/android/music/AppleMusicApplication;->l(Lcom/apple/android/medialibrary/library/MediaLibrary$g;LDh/e;LDh/e;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public updateMainLoader(ZLjava/lang/String;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLoaderisIndeterminateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLoaderVisibileLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 11
    .line 12
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 18
    .line 19
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-virtual {p1, p3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressTextLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public updateMainLoaderWithEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_7

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    iget v2, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 6
    .line 7
    if-eq v2, v1, :cond_5

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    if-eq v2, v3, :cond_5

    .line 11
    .line 12
    const/4 v3, 0x3

    .line 13
    if-eq v2, v3, :cond_5

    .line 14
    .line 15
    const/16 v3, 0xc

    .line 16
    .line 17
    if-eq v2, v3, :cond_4

    .line 18
    .line 19
    const/16 v3, 0x13

    .line 20
    .line 21
    if-eq v2, v3, :cond_1

    .line 22
    .line 23
    const/16 v3, 0x32

    .line 24
    .line 25
    if-eq v2, v3, :cond_0

    .line 26
    .line 27
    const/16 v3, 0x33

    .line 28
    .line 29
    if-eq v2, v3, :cond_0

    .line 30
    .line 31
    packed-switch v2, :pswitch_data_0

    .line 32
    .line 33
    .line 34
    iget-object p0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->b:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 35
    .line 36
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showLibraryLoadingError()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->latestUpdateEvent:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 45
    .line 46
    iget v1, v1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 47
    .line 48
    const/16 v2, 0x16

    .line 49
    .line 50
    if-ne v1, v2, :cond_2

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    check-cast p1, Ly6/b;

    .line 54
    .line 55
    iget-wide v1, p1, Ly6/b;->d:D

    .line 56
    .line 57
    double-to-int p1, v1

    .line 58
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->determinateLoaderText:Ljava/lang/String;

    .line 59
    .line 60
    if-nez v1, :cond_3

    .line 61
    .line 62
    const v1, 0x7f1405fc

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iput-object v1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->determinateLoaderText:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p0, v0, v1, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateMainLoader(ZLjava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->libraryProgressLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 76
    .line 77
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_4
    :pswitch_0
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->finishingUpLoaderText:Ljava/lang/String;

    .line 86
    .line 87
    if-nez p1, :cond_7

    .line 88
    .line 89
    const p1, 0x7f1405f6

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->finishingUpLoaderText:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {p0, v1, p1, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateMainLoader(ZLjava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->initialLoaderText:Ljava/lang/String;

    .line 103
    .line 104
    if-nez p1, :cond_6

    .line 105
    .line 106
    const p1, 0x7f1405f8

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getString(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->initialLoaderText:Ljava/lang/String;

    .line 114
    .line 115
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/library/LibraryBaseViewModel;->initialLoaderText:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {p0, v1, p1, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateMainLoader(ZLjava/lang/String;I)V

    .line 118
    .line 119
    .line 120
    :cond_7
    :goto_0
    return-void

    .line 121
    :pswitch_data_0
    .packed-switch 0x16
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
