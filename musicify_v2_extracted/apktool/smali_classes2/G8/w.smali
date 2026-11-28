.class public final synthetic LG8/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LJ4/e1$c;
.implements LJ4/a3$g;
.implements LDh/g;
.implements Lcom/airbnb/epoxy/g0;
.implements Lcom/airbnb/epoxy/i0;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LG8/w;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LG8/w;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget-object v0, p0, LG8/w;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LG8/w;->a:I

    .line 4
    .line 5
    sparse-switch p0, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Ljava/lang/Throwable;

    .line 9
    .line 10
    const-string p0, "error"

    .line 11
    .line 12
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    instance-of p0, p1, Lcom/apple/android/music/model/ServerException;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    move-object p0, p1

    .line 20
    check-cast p0, Lcom/apple/android/music/model/ServerException;

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/model/ServerException;->getErrorCode()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/16 p0, 0x190

    .line 28
    .line 29
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    check-cast v0, Lcom/apple/android/music/utils/y;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iput p0, v0, Lcom/apple/android/music/utils/y;->p:I

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/apple/android/music/utils/y;->c()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :sswitch_0
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    sget-object p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->J0:Ljava/lang/String;

    .line 46
    .line 47
    const-string p0, "collectionItemView"

    .line 48
    .line 49
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    check-cast v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 53
    .line 54
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 55
    .line 56
    if-eqz p0, :cond_5

    .line 57
    .line 58
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 59
    .line 60
    .line 61
    move-result-wide v1

    .line 62
    const-wide/16 v3, 0x0

    .line 63
    .line 64
    cmp-long p0, v1, v3

    .line 65
    .line 66
    if-eqz p0, :cond_1

    .line 67
    .line 68
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 69
    .line 70
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 71
    .line 72
    .line 73
    move-result-wide v1

    .line 74
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 75
    .line 76
    .line 77
    move-result-wide v3

    .line 78
    cmp-long p0, v1, v3

    .line 79
    .line 80
    if-eqz p0, :cond_2

    .line 81
    .line 82
    :cond_1
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 83
    .line 84
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    if-eqz p0, :cond_5

    .line 89
    .line 90
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 91
    .line 92
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-eqz p0, :cond_5

    .line 105
    .line 106
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 107
    .line 108
    if-eqz p0, :cond_3

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_3
    const/4 p0, 0x0

    .line 112
    :goto_1
    if-eqz p0, :cond_4

    .line 113
    .line 114
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 115
    .line 116
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->overwriteLibraryDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 117
    .line 118
    .line 119
    :cond_4
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 120
    .line 121
    const/high16 p1, -0x40800000    # -1.0f

    .line 122
    .line 123
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setProgress(F)V

    .line 124
    .line 125
    .line 126
    :cond_5
    return-void

    .line 127
    :sswitch_1
    check-cast v0, Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 128
    .line 129
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 130
    .line 131
    invoke-static {v0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->b(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :sswitch_2
    check-cast p1, Ljava/lang/Throwable;

    .line 136
    .line 137
    const-string p0, "it"

    .line 138
    .line 139
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    const-string p0, "removeDownloadableAlbum query operation resulted in ERROR "

    .line 143
    .line 144
    check-cast v0, LG8/x;

    .line 145
    .line 146
    invoke-virtual {v0, p0}, LG8/x;->k(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    nop

    .line 151
    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_2
        0x4 -> :sswitch_1
        0x6 -> :sswitch_0
    .end sparse-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LG8/w;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 4
    .line 5
    check-cast p1, Ljava/util/List;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/common/N;->p(Lcom/apple/android/music/common/N;Ljava/util/List;)LIh/q;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/v1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LG8/w;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->g(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LG8/w;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/e1;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LJ4/r;->j0(LJ4/q;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public f(LJ4/q2$e;)V
    .locals 0

    .line 1
    iget-object p0, p0, LG8/w;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/a3;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/G2;->t:LJ4/n4;

    .line 8
    .line 9
    invoke-virtual {p0}, LJ4/n4;->n()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/x0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LG8/w;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/radio2/RadioEpoxyController;->f(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/Q;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LG8/w;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->K(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/Q;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
