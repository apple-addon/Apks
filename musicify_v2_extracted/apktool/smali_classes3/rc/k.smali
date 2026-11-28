.class public final Lrc/k;
.super Lmc/m;
.source "MusicApp"


# static fields
.field public static final c:Lrc/k;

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

.field public static volatile h:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lrc/k;

    .line 2
    .line 3
    invoke-direct {v0}, Lrc/k;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lrc/k;->c:Lrc/k;

    .line 7
    .line 8
    const-class v0, Lrc/k;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lrc/k;->d:Ljava/lang/String;

    .line 15
    .line 16
    const-string v0, "pins-widget-cache"

    .line 17
    .line 18
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lrc/k;->e:LO2/e$a;

    .line 23
    .line 24
    sput-object v0, Lrc/k;->f:LO2/e$a;

    .line 25
    .line 26
    const-class v0, Lcom/apple/android/music/widget/PinsWidgetReceiver;

    .line 27
    .line 28
    sput-object v0, Lrc/k;->g:Ljava/lang/Class;

    .line 29
    .line 30
    new-instance v0, Lcom/apple/android/music/common/B;

    .line 31
    .line 32
    invoke-direct {v0}, Lcom/apple/android/music/common/B;-><init>()V

    .line 33
    .line 34
    .line 35
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 36
    .line 37
    sput-object v1, Lrc/k;->h:Ljava/lang/Object;

    .line 38
    .line 39
    new-instance v1, Lcom/apple/android/music/data/emoji/db/dao/d;

    .line 40
    .line 41
    const/4 v2, 0x5

    .line 42
    invoke-direct {v1, v2}, Lcom/apple/android/music/data/emoji/db/dao/d;-><init>(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/B;->b(Loi/l;)V

    .line 46
    .line 47
    .line 48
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
    sget-object p0, Lrc/k;->f:LO2/e$a;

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
    sget-object p0, Lrc/k;->g:Ljava/lang/Class;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lrc/k;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()LZ2/f0;
    .locals 0

    .line 1
    sget-object p0, Lrc/d;->c:Lrc/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f(ZLmc/i;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lrc/k;->l(Lgi/c;)Ljava/io/Serializable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final i(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p2, Lrc/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lrc/f;

    .line 7
    .line 8
    iget v1, v0, Lrc/f;->e:I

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
    iput v1, v0, Lrc/f;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lrc/f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lrc/f;-><init>(Lrc/k;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lrc/f;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lrc/f;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x2

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    iget-object p1, v0, Lrc/f;->b:Ljava/lang/String;

    .line 40
    .line 41
    iget-object p0, v0, Lrc/f;->a:Lrc/k;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_4

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    iget-object p1, v0, Lrc/f;->b:Ljava/lang/String;

    .line 56
    .line 57
    iget-object p0, v0, Lrc/f;->a:Lrc/k;

    .line 58
    .line 59
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    sget-object p2, Lrc/k;->h:Ljava/lang/Object;

    .line 67
    .line 68
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 73
    .line 74
    if-eqz p2, :cond_4

    .line 75
    .line 76
    return-object p2

    .line 77
    :cond_4
    :try_start_2
    new-instance p2, Lrc/g;

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    invoke-direct {p2, v4, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 81
    .line 82
    .line 83
    iput-object p0, v0, Lrc/f;->a:Lrc/k;

    .line 84
    .line 85
    iput-object p1, v0, Lrc/f;->b:Ljava/lang/String;

    .line 86
    .line 87
    iput v3, v0, Lrc/f;->e:I

    .line 88
    .line 89
    const-wide/16 v2, 0x7530

    .line 90
    .line 91
    invoke-static {v2, v3, p2, v0}, LNj/S0;->d(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    if-ne p2, v1, :cond_5

    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_5
    :goto_1
    iput-object p0, v0, Lrc/f;->a:Lrc/k;

    .line 99
    .line 100
    iput-object p1, v0, Lrc/f;->b:Ljava/lang/String;

    .line 101
    .line 102
    iput v4, v0, Lrc/f;->e:I

    .line 103
    .line 104
    invoke-virtual {p0, v0}, Lrc/k;->k(Lgi/c;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    if-ne p2, v1, :cond_6

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_6
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 112
    .line 113
    :goto_2
    if-ne p2, v1, :cond_7

    .line 114
    .line 115
    :goto_3
    return-object v1

    .line 116
    :catch_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    :cond_7
    :goto_4
    sget-object p0, Lrc/k;->h:Ljava/lang/Object;

    .line 120
    .line 121
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0
.end method

.method public final j(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 12

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_9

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
    if-eqz v1, :cond_8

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
    sget-object v1, Lrc/k;->c:Lrc/k;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    if-nez v3, :cond_2

    .line 47
    .line 48
    :cond_1
    :goto_1
    move-object v2, p0

    .line 49
    goto :goto_6

    .line 50
    :cond_2
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-nez v2, :cond_3

    .line 61
    .line 62
    move-object v4, v1

    .line 63
    goto :goto_2

    .line 64
    :cond_3
    move-object v4, p0

    .line 65
    :goto_2
    if-nez v4, :cond_4

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    instance-of v1, v6, Lcom/apple/android/music/mediaapi/models/Song;

    .line 69
    .line 70
    if-eqz v1, :cond_6

    .line 71
    .line 72
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCloudId()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    if-eqz v1, :cond_6

    .line 77
    .line 78
    sget-object v2, Lrc/k;->h:Ljava/lang/Object;

    .line 79
    .line 80
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 85
    .line 86
    if-eqz v1, :cond_5

    .line 87
    .line 88
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    goto :goto_3

    .line 93
    :cond_5
    move-object v1, p0

    .line 94
    :goto_3
    move-object v11, v1

    .line 95
    goto :goto_4

    .line 96
    :cond_6
    move-object v11, p0

    .line 97
    :goto_4
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    if-eqz v1, :cond_7

    .line 110
    .line 111
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPinAction()I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    move-object v10, v1

    .line 120
    goto :goto_5

    .line 121
    :cond_7
    move-object v10, p0

    .line 122
    :goto_5
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 123
    .line 124
    .line 125
    move-result v8

    .line 126
    new-instance v2, Lmc/F;

    .line 127
    .line 128
    const/4 v7, 0x0

    .line 129
    invoke-direct/range {v2 .. v11}, Lmc/F;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    :goto_6
    if-eqz v2, :cond_0

    .line 133
    .line 134
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_8
    return-object v0

    .line 139
    :cond_9
    return-object p0
.end method

.method public final k(Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, Lrc/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lrc/h;

    .line 7
    .line 8
    iget v1, v0, Lrc/h;->e:I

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
    iput v1, v0, Lrc/h;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lrc/h;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lrc/h;-><init>(Lrc/k;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lrc/h;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lrc/h;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x2

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v3, :cond_2

    .line 37
    .line 38
    if-ne v2, v5, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lrc/h;->b:Ljava/util/ArrayList;

    .line 41
    .line 42
    iget-object v0, v0, Lrc/h;->a:Lrc/k;

    .line 43
    .line 44
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p0, v0, Lrc/h;->a:Lrc/k;

    .line 57
    .line 58
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    new-instance p1, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 66
    .line 67
    invoke-direct {p1, v4}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryPins()Lzh/m;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iput-object p0, v0, Lrc/h;->a:Lrc/k;

    .line 75
    .line 76
    iput v3, v0, Lrc/h;->e:I

    .line 77
    .line 78
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-ne p1, v1, :cond_4

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_4
    :goto_1
    const-string v2, "toSuspendable(...)"

    .line 86
    .line 87
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 91
    .line 92
    new-instance v2, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    :goto_2
    if-ge v4, v3, :cond_5

    .line 102
    .line 103
    invoke-virtual {p1, v4}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    add-int/lit8 v4, v4, 0x1

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_5
    iput-object p0, v0, Lrc/h;->a:Lrc/k;

    .line 117
    .line 118
    iput-object v2, v0, Lrc/h;->b:Ljava/util/ArrayList;

    .line 119
    .line 120
    iput v5, v0, Lrc/h;->e:I

    .line 121
    .line 122
    invoke-virtual {p0, v2, v0}, Lrc/k;->m(Ljava/util/ArrayList;Lgi/c;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    if-ne p1, v1, :cond_6

    .line 127
    .line 128
    :goto_3
    return-object v1

    .line 129
    :cond_6
    move-object v0, p0

    .line 130
    move-object p0, v2

    .line 131
    :goto_4
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 132
    .line 133
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    :cond_7
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-eqz v2, :cond_8

    .line 145
    .line 146
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 151
    .line 152
    invoke-static {v2}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCloudId()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    if-eqz v3, :cond_7

    .line 161
    .line 162
    invoke-interface {p1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    goto :goto_5

    .line 166
    :cond_8
    sput-object p1, Lrc/k;->h:Ljava/lang/Object;

    .line 167
    .line 168
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    sget-object p1, Lrc/k;->h:Ljava/lang/Object;

    .line 172
    .line 173
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 174
    .line 175
    .line 176
    return-object p0
.end method

.method public final l(Lgi/c;)Ljava/io/Serializable;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lrc/i;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lrc/i;

    .line 11
    .line 12
    iget v3, v2, Lrc/i;->c:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lrc/i;->c:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lrc/i;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lrc/i;-><init>(Lrc/k;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lrc/i;->a:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lrc/i;->c:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    if-ne v4, v5, :cond_1

    .line 39
    .line 40
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw v0

    .line 52
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-static {}, LF9/o;->t()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_3

    .line 60
    .line 61
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 62
    .line 63
    return-object v0

    .line 64
    :cond_3
    iput v5, v2, Lrc/i;->c:I

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Lrc/k;->k(Lgi/c;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    if-ne v1, v3, :cond_4

    .line 71
    .line 72
    return-object v3

    .line 73
    :cond_4
    :goto_1
    check-cast v1, Ljava/util/List;

    .line 74
    .line 75
    check-cast v1, Ljava/lang/Iterable;

    .line 76
    .line 77
    new-instance v0, Ljava/util/ArrayList;

    .line 78
    .line 79
    const/16 v2, 0xa

    .line 80
    .line 81
    invoke-static {v1, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_6

    .line 97
    .line 98
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 103
    .line 104
    sget-object v3, Lrc/k;->c:Lrc/k;

    .line 105
    .line 106
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    invoke-static {v2}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    const/4 v5, 0x6

    .line 127
    if-ne v4, v5, :cond_5

    .line 128
    .line 129
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    if-eqz v4, :cond_5

    .line 134
    .line 135
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    if-nez v4, :cond_5

    .line 140
    .line 141
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    if-eqz v4, :cond_5

    .line 146
    .line 147
    new-instance v5, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 148
    .line 149
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    const/16 v19, 0x0

    .line 154
    .line 155
    const/16 v20, 0x0

    .line 156
    .line 157
    const/4 v6, 0x0

    .line 158
    const/4 v7, 0x0

    .line 159
    const/4 v9, 0x0

    .line 160
    const/4 v10, 0x0

    .line 161
    const/4 v11, 0x0

    .line 162
    const/4 v12, 0x0

    .line 163
    const/4 v13, 0x0

    .line 164
    const/4 v14, 0x0

    .line 165
    const/4 v15, 0x0

    .line 166
    const/16 v16, 0x0

    .line 167
    .line 168
    const/16 v17, 0x0

    .line 169
    .line 170
    const/16 v18, 0x0

    .line 171
    .line 172
    const/16 v21, 0x7ffb

    .line 173
    .line 174
    const/16 v22, 0x0

    .line 175
    .line 176
    invoke-direct/range {v5 .. v22}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V

    .line 180
    .line 181
    .line 182
    :cond_5
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_6
    return-object v0
.end method

.method public final m(Ljava/util/ArrayList;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Lrc/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lrc/j;

    .line 7
    .line 8
    iget v1, v0, Lrc/j;->g:I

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
    iput v1, v0, Lrc/j;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lrc/j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lrc/j;-><init>(Lrc/k;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lrc/j;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lrc/j;->g:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lrc/j;->d:LM6/d;

    .line 37
    .line 38
    iget-object v1, v0, Lrc/j;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 39
    .line 40
    iget-object v3, v0, Lrc/j;->b:Ljava/util/Iterator;

    .line 41
    .line 42
    iget-object v4, v0, Lrc/j;->a:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-nez p0, :cond_3

    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 66
    .line 67
    .line 68
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_3
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    move-object v4, p0

    .line 76
    move-object v3, p1

    .line 77
    :cond_4
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-eqz p0, :cond_6

    .line 82
    .line 83
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    move-object v1, p0

    .line 88
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 89
    .line 90
    invoke-static {v1}, LM6/d;->a(Lcom/apple/android/music/model/CollectionItemView;)LM6/d;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-eqz p1, :cond_4

    .line 95
    .line 96
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-interface {v4, p0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->q(Ljava/util/List;)Lzh/m;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    iput-object v4, v0, Lrc/j;->a:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 105
    .line 106
    iput-object v3, v0, Lrc/j;->b:Ljava/util/Iterator;

    .line 107
    .line 108
    iput-object v1, v0, Lrc/j;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 109
    .line 110
    iput-object p1, v0, Lrc/j;->d:LM6/d;

    .line 111
    .line 112
    iput v2, v0, Lrc/j;->g:I

    .line 113
    .line 114
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    if-ne p0, p2, :cond_5

    .line 119
    .line 120
    return-object p2

    .line 121
    :cond_5
    :goto_2
    const-string v5, "toSuspendable(...)"

    .line 122
    .line 123
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    check-cast p0, Lv6/a;

    .line 127
    .line 128
    invoke-virtual {p0, p1}, Lv6/a;->a(LM6/d;)Ljava/util/Vector;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    if-eqz p0, :cond_4

    .line 133
    .line 134
    const/4 p1, 0x0

    .line 135
    invoke-static {p1, p0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    check-cast p0, Lv6/a$a;

    .line 140
    .line 141
    if-eqz p0, :cond_4

    .line 142
    .line 143
    iget-object p0, p0, Lv6/a$a;->b:Ljava/lang/String;

    .line 144
    .line 145
    if-eqz p0, :cond_4

    .line 146
    .line 147
    invoke-interface {v1, p0}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 152
    .line 153
    return-object p0
.end method
