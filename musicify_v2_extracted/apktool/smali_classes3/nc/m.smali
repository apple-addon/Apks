.class public final Lnc/m;
.super Lmc/h;
.source "MusicApp"


# static fields
.field public static final c:Lnc/m;

.field public static final d:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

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

.field public static final g:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lnc/m;

    .line 2
    .line 3
    invoke-direct {v0}, Lnc/m;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lnc/m;->c:Lnc/m;

    .line 7
    .line 8
    const-string v0, "charts-widget-playlist"

    .line 9
    .line 10
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lnc/m;->d:LO2/e$a;

    .line 15
    .line 16
    const-string v1, "charts-widget-playlist-id"

    .line 17
    .line 18
    invoke-static {v1}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sput-object v1, Lnc/m;->e:LO2/e$a;

    .line 23
    .line 24
    sput-object v0, Lnc/m;->f:LO2/e$a;

    .line 25
    .line 26
    sput-object v1, Lnc/m;->g:LO2/e$a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lmc/h;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static j(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;)V
    .locals 12

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    const/4 v1, 0x0

    .line 5
    move v2, v1

    .line 6
    :goto_0
    if-ge v2, v0, :cond_4

    .line 7
    .line 8
    aget-object v3, p1, v2

    .line 9
    .line 10
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    if-eqz v4, :cond_3

    .line 15
    .line 16
    new-instance v5, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    array-length v6, v4

    .line 22
    move v7, v1

    .line 23
    :goto_1
    if-ge v7, v6, :cond_2

    .line 24
    .line 25
    aget-object v8, v4, v7

    .line 26
    .line 27
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v9

    .line 31
    const-string v10, "toUpperCase(...)"

    .line 32
    .line 33
    if-eqz v9, :cond_0

    .line 34
    .line 35
    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 36
    .line 37
    invoke-virtual {v9, v11}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v9

    .line 41
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_0
    const-string v9, ""

    .line 46
    .line 47
    :goto_2
    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 48
    .line 49
    invoke-virtual {p0, v11}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v11

    .line 53
    invoke-static {v11, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v9, v11, v1}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    if-eqz v9, :cond_1

    .line 61
    .line 62
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    new-array v4, v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    check-cast v4, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_3
    const/4 v4, 0x0

    .line 78
    :goto_3
    invoke-virtual {v3, v4}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 79
    .line 80
    .line 81
    add-int/lit8 v2, v2, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    return-void
.end method

.method public static l(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;
    .locals 15

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v2, "tracks"

    .line 9
    .line 10
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-static {v0}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/lang/Iterable;

    .line 29
    .line 30
    const/16 v2, 0x19

    .line 31
    .line 32
    invoke-static {v0, v2}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move-object v0, v1

    .line 38
    :goto_0
    if-eqz v0, :cond_8

    .line 39
    .line 40
    check-cast v0, Ljava/lang/Iterable;

    .line 41
    .line 42
    new-instance v2, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v3, 0x0

    .line 52
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_7

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    add-int/lit8 v5, v3, 0x1

    .line 63
    .line 64
    if-ltz v3, :cond_6

    .line 65
    .line 66
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 67
    .line 68
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    if-nez v7, :cond_2

    .line 73
    .line 74
    :cond_1
    :goto_2
    move-object v10, p0

    .line 75
    move-object v6, v1

    .line 76
    goto :goto_4

    .line 77
    :cond_2
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    if-eqz v6, :cond_1

    .line 82
    .line 83
    invoke-static {v6}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    if-nez v8, :cond_3

    .line 88
    .line 89
    move-object v8, v6

    .line 90
    goto :goto_3

    .line 91
    :cond_3
    move-object v8, v1

    .line 92
    :goto_3
    if-nez v8, :cond_4

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v13

    .line 99
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v9

    .line 103
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 104
    .line 105
    .line 106
    move-result v12

    .line 107
    new-instance v6, Lmc/o;

    .line 108
    .line 109
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v14

    .line 113
    const/4 v11, 0x0

    .line 114
    move-object v10, p0

    .line 115
    invoke-direct/range {v6 .. v14}, Lmc/o;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLjava/lang/String;Ljava/lang/Integer;)V

    .line 116
    .line 117
    .line 118
    :goto_4
    if-eqz v6, :cond_5

    .line 119
    .line 120
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    :cond_5
    move v3, v5

    .line 124
    move-object p0, v10

    .line 125
    goto :goto_1

    .line 126
    :cond_6
    invoke-static {}, Lbi/o;->z()V

    .line 127
    .line 128
    .line 129
    throw v1

    .line 130
    :cond_7
    return-object v2

    .line 131
    :cond_8
    return-object v1
.end method


# virtual methods
.method public final c()LO2/e$a;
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
    sget-object p0, Lnc/m;->f:LO2/e$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()LO2/e$a;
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
    sget-object p0, Lnc/m;->g:LO2/e$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()LZ2/f0;
    .locals 0

    .line 1
    sget-object p0, Lnc/d;->c:Lnc/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f(Ljava/lang/String;Lmc/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lnc/m;->m(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final h(I)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lja/h1;->c()Lja/E0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lja/h1;->a:LO2/e$a;

    .line 6
    .line 7
    iget-object v0, v0, LO2/e$a;->a:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v0, ""

    .line 29
    .line 30
    invoke-virtual {p0, p1, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_0

    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    :cond_0
    return-object p0
.end method

.method public final k(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, Lnc/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lnc/k;

    .line 7
    .line 8
    iget v1, v0, Lnc/k;->e:I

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
    iput v1, v0, Lnc/k;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lnc/k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lnc/k;-><init>(Lnc/m;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lnc/k;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lnc/k;->e:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-object p1, v0, Lnc/k;->b:Ljava/lang/String;

    .line 38
    .line 39
    iget-object p0, v0, Lnc/k;->a:Lnc/m;

    .line 40
    .line 41
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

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
    new-instance p2, Lkotlin/Pair;

    .line 57
    .line 58
    const-string v2, "types"

    .line 59
    .line 60
    const-string v5, "playlists"

    .line 61
    .line 62
    invoke-direct {p2, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    new-instance v2, Lkotlin/Pair;

    .line 66
    .line 67
    const-string v5, "with"

    .line 68
    .line 69
    const-string v6, "cityCharts,dailyGlobalTopCharts"

    .line 70
    .line 71
    invoke-direct {v2, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const/16 v5, 0xc8

    .line 75
    .line 76
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    new-instance v6, Lkotlin/Pair;

    .line 81
    .line 82
    const-string v7, "limit"

    .line 83
    .line 84
    invoke-direct {v6, v7, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    filled-new-array {p2, v2, v6}, [Lkotlin/Pair;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-static {p2}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    sget-object v2, Lmc/O;->a:Lmc/O;

    .line 96
    .line 97
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;

    .line 101
    .line 102
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;->getInstance()Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    if-eqz v2, :cond_4

    .line 107
    .line 108
    iput-object p0, v0, Lnc/k;->a:Lnc/m;

    .line 109
    .line 110
    iput-object p1, v0, Lnc/k;->b:Ljava/lang/String;

    .line 111
    .line 112
    iput v4, v0, Lnc/k;->e:I

    .line 113
    .line 114
    invoke-interface {v2, p2, v0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;->queryTopCharts(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    if-ne p2, v1, :cond_3

    .line 119
    .line 120
    return-object v1

    .line 121
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;

    .line 122
    .line 123
    if-eqz p2, :cond_4

    .line 124
    .line 125
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    goto :goto_2

    .line 130
    :cond_4
    move-object p2, v3

    .line 131
    :goto_2
    if-eqz p1, :cond_c

    .line 132
    .line 133
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-nez v0, :cond_5

    .line 138
    .line 139
    goto :goto_8

    .line 140
    :cond_5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 144
    .line 145
    .line 146
    new-instance p0, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;

    .line 147
    .line 148
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;-><init>()V

    .line 149
    .line 150
    .line 151
    if-eqz p2, :cond_6

    .line 152
    .line 153
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->getSongs()[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    goto :goto_3

    .line 158
    :cond_6
    move-object v0, v3

    .line 159
    :goto_3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->setSongs([Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;)V

    .line 160
    .line 161
    .line 162
    if-eqz p2, :cond_7

    .line 163
    .line 164
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->getAlbums()[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    goto :goto_4

    .line 169
    :cond_7
    move-object v0, v3

    .line 170
    :goto_4
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->setAlbums([Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;)V

    .line 171
    .line 172
    .line 173
    if-eqz p2, :cond_8

    .line 174
    .line 175
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->getMusicVideos()[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    goto :goto_5

    .line 180
    :cond_8
    move-object v0, v3

    .line 181
    :goto_5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->setMusicVideos([Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;)V

    .line 182
    .line 183
    .line 184
    if-eqz p2, :cond_9

    .line 185
    .line 186
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->getPlaylists()[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    goto :goto_6

    .line 191
    :cond_9
    move-object v0, v3

    .line 192
    :goto_6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->setPlaylists([Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;)V

    .line 193
    .line 194
    .line 195
    if-eqz p2, :cond_a

    .line 196
    .line 197
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->getCityCharts()[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    goto :goto_7

    .line 202
    :cond_a
    move-object v0, v3

    .line 203
    :goto_7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->setCityCharts([Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;)V

    .line 204
    .line 205
    .line 206
    if-eqz p2, :cond_b

    .line 207
    .line 208
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->getDailyGlobalTopCharts()[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    :cond_b
    invoke-virtual {p0, v3}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->setDailyGlobalTopCharts([Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->getCityCharts()[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 216
    .line 217
    .line 218
    move-result-object p2

    .line 219
    invoke-static {p1, p2}, Lnc/m;->j(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->getDailyGlobalTopCharts()[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 223
    .line 224
    .line 225
    move-result-object p2

    .line 226
    invoke-static {p1, p2}, Lnc/m;->j(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;)V

    .line 227
    .line 228
    .line 229
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 230
    .line 231
    .line 232
    return-object p0

    .line 233
    :cond_c
    :goto_8
    return-object p2
.end method

.method public final m(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;
    .locals 8

    .line 1
    instance-of v0, p2, Lnc/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lnc/l;

    .line 7
    .line 8
    iget v1, v0, Lnc/l;->d:I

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
    iput v1, v0, Lnc/l;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lnc/l;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lnc/l;-><init>(Lnc/m;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lnc/l;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lnc/l;->d:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x2

    .line 34
    const/4 v6, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v6, :cond_2

    .line 38
    .line 39
    if-ne v2, v5, :cond_1

    .line 40
    .line 41
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_4

    .line 45
    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    iget-object p0, v0, Lnc/l;->a:Lkotlin/jvm/internal/F;

    .line 55
    .line 56
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-static {p2}, LJ3/y;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/F;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    iput-object p1, p2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 65
    .line 66
    if-eqz p1, :cond_4

    .line 67
    .line 68
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_7

    .line 73
    .line 74
    :cond_4
    iput-object p2, v0, Lnc/l;->a:Lkotlin/jvm/internal/F;

    .line 75
    .line 76
    iput v6, v0, Lnc/l;->d:I

    .line 77
    .line 78
    invoke-virtual {p0, v3, v0}, Lnc/m;->k(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-ne p0, v1, :cond_5

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_5
    move-object v7, p2

    .line 86
    move-object p2, p0

    .line 87
    move-object p0, v7

    .line 88
    :goto_1
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;

    .line 89
    .line 90
    if-eqz p2, :cond_6

    .line 91
    .line 92
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->getDailyGlobalTopCharts()[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-eqz p1, :cond_6

    .line 97
    .line 98
    invoke-static {v4, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 103
    .line 104
    if-eqz p1, :cond_6

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    if-eqz p1, :cond_6

    .line 111
    .line 112
    invoke-static {v4, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 117
    .line 118
    if-eqz p1, :cond_6

    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    goto :goto_2

    .line 125
    :cond_6
    move-object p1, v3

    .line 126
    :goto_2
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 127
    .line 128
    move-object p2, p0

    .line 129
    :cond_7
    iget-object p0, p2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast p0, Ljava/lang/String;

    .line 132
    .line 133
    if-eqz p0, :cond_9

    .line 134
    .line 135
    new-instance p0, Lw9/Q;

    .line 136
    .line 137
    invoke-direct {p0, v4}, Lw9/Q;-><init>(Z)V

    .line 138
    .line 139
    .line 140
    iget-object p1, p2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 141
    .line 142
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    iput-object v3, v0, Lnc/l;->a:Lkotlin/jvm/internal/F;

    .line 147
    .line 148
    iput v5, v0, Lnc/l;->d:I

    .line 149
    .line 150
    sget-object p2, Lbi/y;->a:Lbi/y;

    .line 151
    .line 152
    const-string v2, "playlists"

    .line 153
    .line 154
    invoke-virtual {p0, v2, p1, p2, v0}, Lw9/Q;->H(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    if-ne p2, v1, :cond_8

    .line 159
    .line 160
    :goto_3
    return-object v1

    .line 161
    :cond_8
    :goto_4
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 162
    .line 163
    if-eqz p2, :cond_9

    .line 164
    .line 165
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    if-eqz p0, :cond_9

    .line 170
    .line 171
    invoke-static {v4, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 176
    .line 177
    return-object p0

    .line 178
    :cond_9
    return-object v3
.end method
