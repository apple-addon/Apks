.class public final Luc/J;
.super Lmc/m;
.source "MusicApp"


# static fields
.field public static final c:Luc/J;

.field public static final d:Ljava/lang/String;

.field public static final e:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final h:Luc/J$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Luc/J;

    .line 2
    .line 3
    invoke-direct {v0}, Luc/J;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Luc/J;->c:Luc/J;

    .line 7
    .line 8
    const-class v0, Luc/J;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Luc/J;->d:Ljava/lang/String;

    .line 15
    .line 16
    const-string v0, "recently-played-widget-cache"

    .line 17
    .line 18
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Luc/J;->e:LO2/e$a;

    .line 23
    .line 24
    sput-object v0, Luc/J;->f:LO2/e$a;

    .line 25
    .line 26
    const-class v0, Lcom/apple/android/music/widget/RecentlyPlayedWidgetProvider;

    .line 27
    .line 28
    sput-object v0, Luc/J;->g:Ljava/lang/Class;

    .line 29
    .line 30
    new-instance v0, Luc/J$a;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    sput-object v0, Luc/J;->h:Luc/J$a;

    .line 36
    .line 37
    :try_start_0
    invoke-static {}, Luc/J;->i()V

    .line 38
    .line 39
    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    invoke-static {v0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    :goto_0
    invoke-static {v0}, Lai/q;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    sget-object v0, Luc/J;->c:Luc/J;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    :cond_0
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lmc/m;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static i()V
    .locals 3

    .line 1
    sget-object v0, Lmc/O;->a:Lmc/O;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v0, Luc/J;->g:Ljava/lang/Class;

    .line 13
    .line 14
    invoke-static {v1, v0}, Lmc/O;->d(Landroid/content/Context;Ljava/lang/Class;)[I

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    array-length v0, v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v1, Luc/J;->h:Luc/J$a;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-virtual {v0, v2, v1, v2}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public final a()LO2/e$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Luc/J;->f:LO2/e$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object p0, Luc/J;->g:Ljava/lang/Class;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Luc/J;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()LZ2/f0;
    .locals 0

    .line 1
    sget-object p0, Luc/e;->c:Luc/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f(ZLmc/i;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Luc/J;->k(ZLgi/c;)Ljava/io/Serializable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final j(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 9

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_6

    .line 3
    .line 4
    check-cast p1, Ljava/lang/Iterable;

    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_5

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    move-object v6, v1

    .line 26
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 27
    .line 28
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-nez v3, :cond_2

    .line 33
    .line 34
    :cond_1
    :goto_1
    move-object v2, p0

    .line 35
    goto :goto_3

    .line 36
    :cond_2
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_3

    .line 47
    .line 48
    move-object v4, v1

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    move-object v4, p0

    .line 51
    :goto_2
    if-nez v4, :cond_4

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_4
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    new-instance v2, Lmc/H;

    .line 67
    .line 68
    invoke-direct/range {v2 .. v8}, Lmc/H;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :goto_3
    if-eqz v2, :cond_0

    .line 72
    .line 73
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_5
    return-object v0

    .line 78
    :cond_6
    return-object p0
.end method

.method public final k(ZLgi/c;)Ljava/io/Serializable;
    .locals 7

    .line 1
    instance-of v0, p2, Luc/I;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Luc/I;

    .line 7
    .line 8
    iget v1, v0, Luc/I;->c:I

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
    iput v1, v0, Luc/I;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Luc/I;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Luc/I;-><init>(Luc/J;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Luc/I;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Luc/I;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    const/4 v3, 0x2

    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    if-eq v1, v2, :cond_2

    .line 36
    .line 37
    if-ne v1, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Lmc/O;->a:Lmc/O;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    sget-object p0, LQb/a;->a:LQb/a;

    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    invoke-static {}, LQb/a;->h()Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    if-nez p0, :cond_4

    .line 73
    .line 74
    goto/16 :goto_7

    .line 75
    .line 76
    :cond_4
    new-instance p0, Lkotlin/Pair;

    .line 77
    .line 78
    const-string v1, "types"

    .line 79
    .line 80
    const-string v4, "albums,playlists,stations"

    .line 81
    .line 82
    invoke-direct {p0, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    new-instance v1, Lkotlin/Pair;

    .line 86
    .line 87
    const-string v4, "displayFilter[kind]"

    .line 88
    .line 89
    const-string v5, "MusicSuperHeroShelf,MusicNotesHeroShelf,MusicCoverShelf,MusicUpsellShelf"

    .line 90
    .line 91
    invoke-direct {v1, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    new-instance v4, Lkotlin/Pair;

    .line 95
    .line 96
    const-string v5, "extend"

    .line 97
    .line 98
    const-string v6, "canonicalKind"

    .line 99
    .line 100
    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    filled-new-array {p0, v1, v4}, [Lkotlin/Pair;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-static {p0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;

    .line 112
    .line 113
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;->getInstance()Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    if-nez v1, :cond_5

    .line 118
    .line 119
    goto :goto_7

    .line 120
    :cond_5
    if-eqz p1, :cond_7

    .line 121
    .line 122
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->RECENTLY_PLAYED:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 123
    .line 124
    iput v2, v0, Luc/I;->c:I

    .line 125
    .line 126
    invoke-interface {v1, p1, p0, v0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;->refreshRecommendationsByType(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    if-ne p0, p2, :cond_6

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_6
    :goto_1
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_7
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->RECENTLY_PLAYED:Lcom/apple/android/music/mediaapi/repository/RecommendationType;

    .line 137
    .line 138
    iput v3, v0, Luc/I;->c:I

    .line 139
    .line 140
    invoke-interface {v1, p1, p0, v0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;->queryRecommendationsByType(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    if-ne p0, p2, :cond_8

    .line 145
    .line 146
    :goto_2
    return-object p2

    .line 147
    :cond_8
    :goto_3
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 148
    .line 149
    :goto_4
    if-eqz p0, :cond_d

    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    if-eqz p0, :cond_d

    .line 156
    .line 157
    new-instance p1, Ljava/util/ArrayList;

    .line 158
    .line 159
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 160
    .line 161
    .line 162
    array-length p2, p0

    .line 163
    const/4 v0, 0x0

    .line 164
    :goto_5
    if-ge v0, p2, :cond_c

    .line 165
    .line 166
    aget-object v1, p0, v0

    .line 167
    .line 168
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 169
    .line 170
    if-nez v2, :cond_9

    .line 171
    .line 172
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 173
    .line 174
    if-nez v2, :cond_9

    .line 175
    .line 176
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 177
    .line 178
    if-eqz v2, :cond_b

    .line 179
    .line 180
    :cond_9
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    if-eqz v2, :cond_b

    .line 185
    .line 186
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-eqz v2, :cond_a

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_a
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    :cond_b
    :goto_6
    add-int/lit8 v0, v0, 0x1

    .line 197
    .line 198
    goto :goto_5

    .line 199
    :cond_c
    return-object p1

    .line 200
    :cond_d
    :goto_7
    const/4 p0, 0x0

    .line 201
    return-object p0
.end method
