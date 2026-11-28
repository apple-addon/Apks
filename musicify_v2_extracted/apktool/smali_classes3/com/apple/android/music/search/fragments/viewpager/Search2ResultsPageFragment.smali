.class public final Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;
.super Lcom/apple/android/music/search/fragments/viewpager/v;
.source "MusicApp"

# interfaces
.implements LHa/b;
.implements LHa/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$a;,
        Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\rB\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\t\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;",
        "Lcom/apple/android/music/search/fragments/viewpager/v;",
        "LHa/b;",
        "LHa/c;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/events/ConnectedToCellularEvent;",
        "e",
        "",
        "onEventMainThread",
        "(Lcom/apple/android/music/events/ConnectedToCellularEvent;)V",
        "Lcom/apple/android/music/events/ConnectedToWifiEvent;",
        "(Lcom/apple/android/music/events/ConnectedToWifiEvent;)V",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic p0:I


# instance fields
.field public f0:Lq8/m5;

.field public g0:Lz9/f;

.field public h0:I

.field public i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

.field public j0:Z

.field public k0:Lcom/apple/android/music/metrics/d;

.field public l0:Z

.field public m0:Lcom/apple/android/music/radio2/v;

.field public n0:Lcom/apple/android/music/library3/l;

.field public o0:Lcom/apple/android/music/common/actionsheet/b0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/search/fragments/viewpager/v;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lz9/f;->NONE:Lz9/f;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final B1()Lt8/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->getContainerDownloadProgressListener()Lt8/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final C0(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 2

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getPlaylistSession()LJ9/a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    const/16 v0, 0x8

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {p0, p1, v1, p2, v0}, LJ9/a;->e(LJ9/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public final F1(LDa/a$a;)V
    .locals 2

    .line 1
    const-string v0, "searchType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 7
    .line 8
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LDa/a;->X:Landroid/view/View;

    .line 12
    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LDa/a;->W:Lcom/apple/android/music/common/views/Loader;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object p1, p0, LDa/a;->Y:Landroid/view/View;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, LDa/a;->Z:Landroid/view/View;

    .line 31
    .line 32
    const v0, 0x7f0a0985

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Landroid/widget/TextView;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 42
    .line 43
    sget-object v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$b;->b:[I

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    aget v0, v1, v0

    .line 50
    .line 51
    packed-switch v0, :pswitch_data_0

    .line 52
    .line 53
    .line 54
    const v0, 0x7f1408f1

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :pswitch_0
    const v0, 0x7f1408ed

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :pswitch_1
    const v0, 0x7f1408ea

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :pswitch_2
    const v0, 0x7f1408e9

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :pswitch_3
    const v0, 0x7f1408f4

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :pswitch_4
    const v0, 0x7f1408eb

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :pswitch_5
    const v0, 0x7f1408f3

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :pswitch_6
    const v0, 0x7f1408ee

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :pswitch_7
    const v0, 0x7f1408ef

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :pswitch_8
    const v0, 0x7f1408ec

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :pswitch_9
    const v0, 0x7f1408f2

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :pswitch_a
    const v0, 0x7f1408e7

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :pswitch_b
    const v0, 0x7f1408e8

    .line 103
    .line 104
    .line 105
    :goto_0
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 106
    .line 107
    .line 108
    iget-object p0, p0, LDa/a;->Z:Landroid/view/View;

    .line 109
    .line 110
    const/4 p1, 0x0

    .line 111
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final H1(LDa/a$a;)V
    .locals 1

    .line 1
    const-string v0, "searchType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LDa/a;->H1(LDa/a$a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final I1(Ljava/lang/String;LDa/a$a;)V
    .locals 0

    .line 1
    const-string p0, "searchType"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final J1(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$b;->b:[I

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    aget p0, v0, p0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    packed-switch p0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    return-object v0

    .line 23
    :pswitch_0
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getRecord_label()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_1
    return-object v0

    .line 31
    :pswitch_1
    if-eqz p1, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getTv_movies()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_2
    return-object v0

    .line 39
    :pswitch_2
    if-eqz p1, :cond_3

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getComposer()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_3
    return-object v0

    .line 47
    :pswitch_3
    if-eqz p1, :cond_4

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getProfile()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_4
    return-object v0

    .line 55
    :pswitch_4
    if-eqz p1, :cond_5

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getCurator()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_5
    return-object v0

    .line 63
    :pswitch_5
    if-eqz p1, :cond_6

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getCategory()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :cond_6
    return-object v0

    .line 71
    :pswitch_6
    if-eqz p1, :cond_7

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getVideo_extra()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0

    .line 78
    :cond_7
    return-object v0

    .line 79
    :pswitch_7
    if-eqz p1, :cond_8

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getMusic_video()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :cond_8
    return-object v0

    .line 87
    :pswitch_8
    if-eqz p1, :cond_9

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getStation()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :cond_9
    return-object v0

    .line 95
    :pswitch_9
    if-eqz p1, :cond_a

    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getRadio_episode()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    :cond_a
    return-object v0

    .line 103
    :pswitch_a
    if-eqz p1, :cond_b

    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getRadio_show()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :cond_b
    return-object v0

    .line 111
    :pswitch_b
    if-eqz p1, :cond_c

    .line 112
    .line 113
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    return-object p0

    .line 118
    :cond_c
    return-object v0

    .line 119
    :pswitch_c
    if-eqz p1, :cond_d

    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getSong()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0

    .line 126
    :cond_d
    return-object v0

    .line 127
    :pswitch_d
    if-eqz p1, :cond_e

    .line 128
    .line 129
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getAlbum()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    return-object p0

    .line 134
    :cond_e
    return-object v0

    .line 135
    :pswitch_e
    if-eqz p1, :cond_f

    .line 136
    .line 137
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getArtist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    return-object p0

    .line 142
    :cond_f
    return-object v0

    .line 143
    :pswitch_f
    if-eqz p1, :cond_10

    .line 144
    .line 145
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    return-object p0

    .line 150
    :cond_10
    return-object v0

    .line 151
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final U0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getPlaylistSession()LJ9/a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-interface {p0, p1, v0}, LJ9/a;->n(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final Y(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    cmp-long v0, v0, v2

    .line 14
    .line 15
    if-gtz v0, :cond_1

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/Search2ViewModel;->getPid(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public final adapterAllowsExternalRefresh()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final c0()V
    .locals 3

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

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
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    new-instance v0, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 27
    .line 28
    const-string v1, "subscribe"

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const/16 v1, 0xf

    .line 35
    .line 36
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final getMetricImpressionLogger()LN8/d;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->l0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->k0:Lcom/apple/android/music/metrics/d;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz9/f;->g()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "Search_"

    .line 8
    .line 9
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->hasResults()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v3, 0x1

    .line 16
    if-ne v1, v3, :cond_0

    .line 17
    .line 18
    move v2, v3

    .line 19
    :cond_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-string v2, "hasResults"

    .line 24
    .line 25
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getSearchResultsMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    if-eqz p0, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getDataSetId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const/4 p0, 0x0

    .line 52
    :goto_0
    if-eqz p0, :cond_2

    .line 53
    .line 54
    const-string v1, "dataSetId"

    .line 55
    .line 56
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    :cond_2
    return-object v0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz9/f;->g()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getMetricPageSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/search/SearchViewModel;->getNewSearchTerm()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->j0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->getCurrentPageUrl()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move-object v0, v1

    .line 17
    :goto_0
    if-nez v0, :cond_3

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getPageUrl()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_2
    return-object v1

    .line 31
    :cond_3
    return-object v0
.end method

.method public final isItemInSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getPlaylistSession()LJ9/a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-interface {p0, p1}, LJ9/a;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public final isMetricEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->l0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->l0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final j0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final l0(Lcom/apple/android/music/mediaapi/models/Search2Hint;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 21
    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->s0:Landroidx/lifecycle/d0;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p0, 0x0

    .line 34
    :goto_0
    if-eqz p0, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->addToRecentlySearched(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    :goto_1
    return-void
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const v1, 0x7f03001f

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    const-string v1, "search2_results_section_type"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v0, 0x0

    .line 33
    :goto_0
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.mediaapi.others.SearchSectionType"

    .line 34
    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    check-cast v0, Lz9/f;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    const-string v1, "search2_results_section_type_position"

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iput v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->h0:I

    .line 55
    .line 56
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const/4 v1, 0x1

    .line 61
    const/4 v2, 0x0

    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    const-string v3, "search2_results_is_library"

    .line 65
    .line 66
    invoke-virtual {v0, v3, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-ne v0, v1, :cond_3

    .line 71
    .line 72
    move v0, v1

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    move v0, v2

    .line 75
    :goto_1
    iput-boolean v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->j0:Z

    .line 76
    .line 77
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 78
    .line 79
    sget-object v3, Lz9/f;->TOP_RESULTS:Lz9/f;

    .line 80
    .line 81
    if-ne v0, v3, :cond_4

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    move v1, v2

    .line 85
    :goto_2
    iput-boolean v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->l0:Z

    .line 86
    .line 87
    invoke-super {p0, p1}, LDa/a;->onCreate(Landroid/os/Bundle;)V

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 91
    .line 92
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, LDa/a;->d0:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 96
    .line 97
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 98
    .line 99
    .line 100
    move-result-wide v0

    .line 101
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPageRequestTime(J)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    if-eqz p1, :cond_5

    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 118
    .line 119
    .line 120
    move-result p0

    .line 121
    invoke-virtual {p1, p0}, Lcom/apple/android/music/search/Search2ViewModel;->setAddMusicMode(Z)V

    .line 122
    .line 123
    .line 124
    :cond_5
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 8

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 10
    .line 11
    const v0, 0x7f0d0257

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lq8/m5;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->f0:Lq8/m5;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-static {p1}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/4 p2, 0x1

    .line 34
    if-ne p1, p2, :cond_0

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const p2, 0x7f070194

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    const p3, 0x7f070527

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    iget-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->f0:Lq8/m5;

    .line 59
    .line 60
    if-eqz p3, :cond_0

    .line 61
    .line 62
    sub-float/2addr p2, p1

    .line 63
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p3, p1}, Lq8/m5;->o0(Ljava/lang/Float;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_1

    .line 75
    .line 76
    const-string p2, "intent_key_fragments_to_pop"

    .line 77
    .line 78
    invoke-virtual {p1, p2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    :cond_1
    new-instance v5, LGa/a;

    .line 83
    .line 84
    iget-boolean p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->j0:Z

    .line 85
    .line 86
    invoke-direct {v5, p1, p0}, LGa/a;-><init>(ZLcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;)V

    .line 87
    .line 88
    .line 89
    iput v1, v5, Lcom/apple/android/music/common/r;->y:I

    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    const/4 p2, 0x0

    .line 96
    if-eqz p1, :cond_2

    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/apple/android/music/search/Search2ViewModel;->getPlaylistSession()LJ9/a;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    goto :goto_0

    .line 103
    :cond_2
    move-object p1, p2

    .line 104
    :goto_0
    if-eqz p1, :cond_3

    .line 105
    .line 106
    iput-object p1, v5, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 107
    .line 108
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 109
    .line 110
    invoke-virtual {p1}, Lz9/f;->e()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    iput-object p1, v5, LGa/a;->Y:Ljava/lang/String;

    .line 115
    .line 116
    iget p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->h0:I

    .line 117
    .line 118
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iput-object p1, v5, LGa/a;->Z:Ljava/lang/Integer;

    .line 123
    .line 124
    new-instance v2, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 125
    .line 126
    iget-boolean v6, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->j0:Z

    .line 127
    .line 128
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    const-string p1, "getViewLifecycleOwner(...)"

    .line 133
    .line 134
    invoke-static {v7, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    move-object v4, p0

    .line 138
    move-object v3, p0

    .line 139
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;-><init>(LHa/b;LHa/c;LGa/a;ZLandroidx/lifecycle/C;)V

    .line 140
    .line 141
    .line 142
    iput-object v2, v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 143
    .line 144
    invoke-virtual {v3}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 145
    .line 146
    .line 147
    move-result p0

    .line 148
    invoke-virtual {v2, p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->setAddMusicMode(Z)V

    .line 149
    .line 150
    .line 151
    iget-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 152
    .line 153
    if-eqz p0, :cond_4

    .line 154
    .line 155
    iget-object p1, v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 156
    .line 157
    invoke-virtual {p1}, Lz9/f;->e()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->setMParentId(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    :cond_4
    iget-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 165
    .line 166
    if-eqz p0, :cond_5

    .line 167
    .line 168
    iget-object p1, v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 169
    .line 170
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->setMSearchSectionType(Lz9/f;)V

    .line 171
    .line 172
    .line 173
    :cond_5
    new-instance p0, Lcom/apple/android/music/radio2/v;

    .line 174
    .line 175
    const/4 p1, 0x1

    .line 176
    invoke-direct {p0, v3, p1}, Lcom/apple/android/music/radio2/v;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 177
    .line 178
    .line 179
    iput-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->m0:Lcom/apple/android/music/radio2/v;

    .line 180
    .line 181
    new-instance p0, Lcom/apple/android/music/library3/l;

    .line 182
    .line 183
    const/4 p1, 0x2

    .line 184
    invoke-direct {p0, v3, p1}, Lcom/apple/android/music/library3/l;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 185
    .line 186
    .line 187
    iput-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->n0:Lcom/apple/android/music/library3/l;

    .line 188
    .line 189
    new-instance p0, Lcom/apple/android/music/common/actionsheet/b0;

    .line 190
    .line 191
    const/4 p1, 0x3

    .line 192
    invoke-direct {p0, v3, p1}, Lcom/apple/android/music/common/actionsheet/b0;-><init>(Landroidx/fragment/app/o;I)V

    .line 193
    .line 194
    .line 195
    iput-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->o0:Lcom/apple/android/music/common/actionsheet/b0;

    .line 196
    .line 197
    iget-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->f0:Lq8/m5;

    .line 198
    .line 199
    if-eqz p0, :cond_6

    .line 200
    .line 201
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 202
    .line 203
    return-object p0

    .line 204
    :cond_6
    return-object p2
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->f0:Lq8/m5;

    .line 5
    .line 6
    invoke-super {p0}, LDa/a;->onDestroyView()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/events/ConnectedToCellularEvent;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->reload()V

    :cond_0
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/events/ConnectedToWifiEvent;)V
    .locals 0

    .line 4
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    if-eqz p1, :cond_0

    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->reload()V

    :cond_0
    return-void
.end method

.method public final onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onResume()V
    .locals 5

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    .line 14
    .line 15
    .line 16
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v1, Ljava/util/ArrayList;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 28
    .line 29
    invoke-virtual {v2}, Lz9/f;->e()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    new-instance v3, LN8/c;

    .line 34
    .line 35
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 36
    .line 37
    .line 38
    new-instance v4, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v2, v3, LN8/c;->a:Ljava/lang/String;

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    iput v2, v3, LN8/c;->b:I

    .line 47
    .line 48
    const-string v4, "SearchResultSection"

    .line 49
    .line 50
    iput-object v4, v3, LN8/c;->c:Ljava/lang/String;

    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    iput-object v4, v3, LN8/c;->d:Ljava/lang/String;

    .line 54
    .line 55
    iput v2, v3, LN8/c;->e:I

    .line 56
    .line 57
    iput-object v0, v3, LN8/c;->f:Ljava/util/List;

    .line 58
    .line 59
    iput-object v4, v3, LN8/c;->g:Ljava/lang/Integer;

    .line 60
    .line 61
    iput-object v4, v3, LN8/c;->i:Ljava/util/Map;

    .line 62
    .line 63
    iput-object v4, v3, LN8/c;->j:Ljava/util/Map;

    .line 64
    .line 65
    iput-object v4, v3, LN8/c;->n:Ljava/lang/String;

    .line 66
    .line 67
    iput-object v4, v3, LN8/c;->o:Ljava/lang/String;

    .line 68
    .line 69
    iput-object v1, v3, LN8/c;->k:Ljava/util/List;

    .line 70
    .line 71
    iput-object v4, v3, LN8/c;->p:Ljava/lang/String;

    .line 72
    .line 73
    iput-object v4, v3, LN8/c;->q:Ljava/lang/String;

    .line 74
    .line 75
    iput-boolean v2, v3, LN8/c;->r:Z

    .line 76
    .line 77
    iput-boolean v2, v3, LN8/c;->s:Z

    .line 78
    .line 79
    iput-object v4, v3, LN8/c;->l:LN8/c$d;

    .line 80
    .line 81
    iput-object v4, v3, LN8/c;->m:Ljava/lang/String;

    .line 82
    .line 83
    iput-object v4, v3, LN8/c;->h:Ljava/lang/String;

    .line 84
    .line 85
    iput-object v4, v3, LN8/c;->t:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->getMetricImpressionLogger()LN8/d;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    if-eqz p0, :cond_1

    .line 92
    .line 93
    const-string v0, "SearchResults"

    .line 94
    .line 95
    invoke-virtual {p0, v3, v0}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    :cond_1
    return-void
.end method

.method public final onStart()V
    .locals 5

    .line 1
    invoke-super {p0}, LDa/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->k0:Lcom/apple/android/music/metrics/d;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/metrics/d;

    .line 9
    .line 10
    invoke-direct {v0}, LN8/d;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->k0:Lcom/apple/android/music/metrics/d;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->k0:Lcom/apple/android/music/metrics/d;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->k0:Lcom/apple/android/music/metrics/d;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->setImpressionLogger(LN8/d;)V

    .line 31
    .line 32
    .line 33
    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    new-instance v1, Ljava/util/ArrayList;

    .line 39
    .line 40
    const/4 v2, 0x1

    .line 41
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 42
    .line 43
    .line 44
    new-instance v2, LN8/c;

    .line 45
    .line 46
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    new-instance v3, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 52
    .line 53
    .line 54
    const-string v3, "SearchResults"

    .line 55
    .line 56
    iput-object v3, v2, LN8/c;->a:Ljava/lang/String;

    .line 57
    .line 58
    const/4 v4, 0x0

    .line 59
    iput v4, v2, LN8/c;->b:I

    .line 60
    .line 61
    iput-object v3, v2, LN8/c;->c:Ljava/lang/String;

    .line 62
    .line 63
    const/4 v3, 0x0

    .line 64
    iput-object v3, v2, LN8/c;->d:Ljava/lang/String;

    .line 65
    .line 66
    iput v4, v2, LN8/c;->e:I

    .line 67
    .line 68
    iput-object v0, v2, LN8/c;->f:Ljava/util/List;

    .line 69
    .line 70
    iput-object v3, v2, LN8/c;->g:Ljava/lang/Integer;

    .line 71
    .line 72
    iput-object v3, v2, LN8/c;->i:Ljava/util/Map;

    .line 73
    .line 74
    iput-object v3, v2, LN8/c;->j:Ljava/util/Map;

    .line 75
    .line 76
    iput-object v3, v2, LN8/c;->n:Ljava/lang/String;

    .line 77
    .line 78
    iput-object v3, v2, LN8/c;->o:Ljava/lang/String;

    .line 79
    .line 80
    iput-object v1, v2, LN8/c;->k:Ljava/util/List;

    .line 81
    .line 82
    iput-object v3, v2, LN8/c;->p:Ljava/lang/String;

    .line 83
    .line 84
    iput-object v3, v2, LN8/c;->q:Ljava/lang/String;

    .line 85
    .line 86
    iput-boolean v4, v2, LN8/c;->r:Z

    .line 87
    .line 88
    iput-boolean v4, v2, LN8/c;->s:Z

    .line 89
    .line 90
    iput-object v3, v2, LN8/c;->l:LN8/c$d;

    .line 91
    .line 92
    iput-object v3, v2, LN8/c;->m:Ljava/lang/String;

    .line 93
    .line 94
    iput-object v3, v2, LN8/c;->h:Ljava/lang/String;

    .line 95
    .line 96
    iput-object v3, v2, LN8/c;->t:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->getMetricImpressionLogger()LN8/d;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-eqz p0, :cond_3

    .line 103
    .line 104
    const-string v0, "SearchResultsController"

    .line 105
    .line 106
    invoke-virtual {p0, v2, v0}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    :cond_3
    return-void
.end method

.method public final onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, LDa/a;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->k0:Lcom/apple/android/music/metrics/d;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, LN8/d;->m(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, LDa/a;->d0:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 19
    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->collectData()V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0, p0}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 5

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/search/fragments/viewpager/v;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, LDa/a;->D1()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 13
    .line 14
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->m0:Lcom/apple/android/music/radio2/v;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    invoke-virtual {p2}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getSearchResultsPageLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p2, v0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->n0:Lcom/apple/android/music/library3/l;

    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    if-eqz p2, :cond_1

    .line 49
    .line 50
    invoke-virtual {p2}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getParsedEntitiesLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    if-eqz p2, :cond_1

    .line 55
    .line 56
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p2, v0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->o0:Lcom/apple/android/music/common/actionsheet/b0;

    .line 64
    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    if-eqz p2, :cond_2

    .line 72
    .line 73
    invoke-virtual {p2}, Lcom/apple/android/music/search/Search2ViewModel;->getPidLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    if-eqz p2, :cond_2

    .line 78
    .line 79
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p2, v0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 84
    .line 85
    .line 86
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-eqz p1, :cond_3

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    invoke-virtual {p1, p2}, Lcom/apple/android/music/search/Search2ViewModel;->setAddMusicMode(Z)V

    .line 97
    .line 98
    .line 99
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const p2, 0x7f07050c

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    new-instance p2, LV7/c;

    .line 111
    .line 112
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-direct {p2, p1, v0}, LV7/c;-><init>(FLandroid/content/Context;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    if-eqz p1, :cond_4

    .line 124
    .line 125
    const v0, 0x7f06044c

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, v0}, Landroid/content/Context;->getColor(I)I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    iget-object v0, p2, LV7/c;->a:Landroid/graphics/Paint;

    .line 133
    .line 134
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 135
    .line 136
    .line 137
    :cond_4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    const/high16 v0, 0x3f000000    # 0.5f

    .line 146
    .line 147
    const/4 v1, 0x1

    .line 148
    invoke-static {v1, v0, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    float-to-int p1, p1

    .line 153
    int-to-float p1, p1

    .line 154
    iput p1, p2, LV7/c;->b:F

    .line 155
    .line 156
    iget-object p1, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 157
    .line 158
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 159
    .line 160
    .line 161
    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 162
    .line 163
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 164
    .line 165
    .line 166
    invoke-direct {p1, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 167
    .line 168
    .line 169
    iget-object p2, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 170
    .line 171
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p2, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 175
    .line 176
    .line 177
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 178
    .line 179
    const/4 v0, 0x0

    .line 180
    if-eqz p1, :cond_5

    .line 181
    .line 182
    invoke-virtual {p1}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    goto :goto_0

    .line 187
    :cond_5
    move-object p1, v0

    .line 188
    :goto_0
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 192
    .line 193
    .line 194
    move-result p1

    .line 195
    const/4 v2, 0x0

    .line 196
    if-nez p1, :cond_6

    .line 197
    .line 198
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    const-string v3, "getViewLifecycleOwner(...)"

    .line 203
    .line 204
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    invoke-virtual {v3}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    const/16 v4, 0x18

    .line 216
    .line 217
    invoke-static {p2, p1, v3, v2, v4}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;ZI)V

    .line 218
    .line 219
    .line 220
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 221
    .line 222
    .line 223
    move-result p1

    .line 224
    if-nez p1, :cond_7

    .line 225
    .line 226
    sget-object p1, LIa/d;->a:Landroid/graphics/drawable/Drawable;

    .line 227
    .line 228
    iget-object p1, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 229
    .line 230
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 231
    .line 232
    invoke-static {p1, p2}, LIa/d$a;->b(Landroidx/recyclerview/widget/RecyclerView;LHa/a;)V

    .line 233
    .line 234
    .line 235
    :cond_7
    sget-object p1, Lcom/apple/android/music/player/e;->g:LQj/l0;

    .line 236
    .line 237
    const/4 p2, 0x3

    .line 238
    invoke-static {p1, v0, p2}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 243
    .line 244
    .line 245
    move-result-object p2

    .line 246
    new-instance v3, Lb9/m;

    .line 247
    .line 248
    const/4 v4, 0x4

    .line 249
    invoke-direct {v3, p0, v4}, Lb9/m;-><init>(Ljava/lang/Object;I)V

    .line 250
    .line 251
    .line 252
    new-instance v4, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$sam$androidx_lifecycle_Observer$0;

    .line 253
    .line 254
    invoke-direct {v4, v3}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {p1, p2, v4}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->refreshViews()V

    .line 261
    .line 262
    .line 263
    new-instance p1, Ljava/util/ArrayList;

    .line 264
    .line 265
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 266
    .line 267
    .line 268
    new-instance p2, Ljava/util/ArrayList;

    .line 269
    .line 270
    invoke-direct {p2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 271
    .line 272
    .line 273
    new-instance v1, LN8/c;

    .line 274
    .line 275
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 276
    .line 277
    .line 278
    new-instance v3, Ljava/util/ArrayList;

    .line 279
    .line 280
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 281
    .line 282
    .line 283
    const-string v3, "SearchResultsController"

    .line 284
    .line 285
    iput-object v3, v1, LN8/c;->a:Ljava/lang/String;

    .line 286
    .line 287
    iput v2, v1, LN8/c;->b:I

    .line 288
    .line 289
    iput-object v3, v1, LN8/c;->c:Ljava/lang/String;

    .line 290
    .line 291
    iput-object v0, v1, LN8/c;->d:Ljava/lang/String;

    .line 292
    .line 293
    iput v2, v1, LN8/c;->e:I

    .line 294
    .line 295
    iput-object p1, v1, LN8/c;->f:Ljava/util/List;

    .line 296
    .line 297
    iput-object v0, v1, LN8/c;->g:Ljava/lang/Integer;

    .line 298
    .line 299
    iput-object v0, v1, LN8/c;->i:Ljava/util/Map;

    .line 300
    .line 301
    iput-object v0, v1, LN8/c;->j:Ljava/util/Map;

    .line 302
    .line 303
    iput-object v0, v1, LN8/c;->n:Ljava/lang/String;

    .line 304
    .line 305
    iput-object v0, v1, LN8/c;->o:Ljava/lang/String;

    .line 306
    .line 307
    iput-object p2, v1, LN8/c;->k:Ljava/util/List;

    .line 308
    .line 309
    iput-object v0, v1, LN8/c;->p:Ljava/lang/String;

    .line 310
    .line 311
    iput-object v0, v1, LN8/c;->q:Ljava/lang/String;

    .line 312
    .line 313
    iput-boolean v2, v1, LN8/c;->r:Z

    .line 314
    .line 315
    iput-boolean v2, v1, LN8/c;->s:Z

    .line 316
    .line 317
    iput-object v0, v1, LN8/c;->l:LN8/c$d;

    .line 318
    .line 319
    iput-object v0, v1, LN8/c;->m:Ljava/lang/String;

    .line 320
    .line 321
    iput-object v0, v1, LN8/c;->h:Ljava/lang/String;

    .line 322
    .line 323
    iput-object v0, v1, LN8/c;->t:Ljava/lang/String;

    .line 324
    .line 325
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->getMetricImpressionLogger()LN8/d;

    .line 326
    .line 327
    .line 328
    move-result-object p0

    .line 329
    if-eqz p0, :cond_8

    .line 330
    .line 331
    const-string p1, "-1"

    .line 332
    .line 333
    invoke-virtual {p0, v1, p1}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    :cond_8
    return-void
.end method

.method public final refreshViews()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_5

    .line 12
    .line 13
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->isSearchSectionFetched(Lz9/f;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v2, 0x1

    .line 20
    if-ne v0, v2, :cond_5

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 29
    .line 30
    invoke-virtual {v0, v3}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getCacheEntities(Lz9/f;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v0, v1

    .line 36
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    if-eqz v4, :cond_1

    .line 45
    .line 46
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    :cond_1
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    if-eqz v4, :cond_2

    .line 60
    .line 61
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    move v4, v3

    .line 67
    :goto_1
    if-eqz v0, :cond_3

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    if-eqz v5, :cond_3

    .line 74
    .line 75
    invoke-static {v5}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 80
    .line 81
    if-eqz v5, :cond_3

    .line 82
    .line 83
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    :cond_3
    if-eqz v1, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    move v2, v3

    .line 91
    :goto_2
    if-lez v4, :cond_7

    .line 92
    .line 93
    if-eqz v2, :cond_7

    .line 94
    .line 95
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 96
    .line 97
    if-eqz p0, :cond_7

    .line 98
    .line 99
    sget-object v1, Lcom/apple/android/music/common/U0;->CACHED:Lcom/apple/android/music/common/U0;

    .line 100
    .line 101
    invoke-virtual {p0, v0, v1}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 106
    .line 107
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    if-eqz v0, :cond_6

    .line 115
    .line 116
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getCacheEntities(Lz9/f;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    if-eqz v0, :cond_7

    .line 127
    .line 128
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 129
    .line 130
    invoke-virtual {v0, v1, p0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->fetchEntities(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lz9/f;)V

    .line 131
    .line 132
    .line 133
    :cond_7
    return-void
.end method

.method public final reload()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    if-eqz p0, :cond_1

    .line 15
    .line 16
    instance-of v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    :goto_1
    const/4 v0, 0x0

    .line 27
    if-nez p0, :cond_2

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_2
    instance-of v1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    move-object v0, p0

    .line 35
    check-cast v0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 36
    .line 37
    :cond_3
    :goto_2
    if-eqz v0, :cond_4

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->reload()V

    .line 40
    .line 41
    .line 42
    :cond_4
    return-void
.end method

.method public final uncheckCheckboxItemAtPosition(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/r;->notifyModelChanged(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
