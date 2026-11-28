.class public final LEa/b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LEa/b$a;,
        LEa/b$b;,
        LEa/b$c;,
        LEa/b$d;
    }
.end annotation


# static fields
.field public static final a:LEa/b;

.field public static final b:Ljava/lang/String;

.field public static c:Ljava/lang/String;

.field public static d:Ljava/lang/String;

.field public static e:Ljava/lang/String;

.field public static f:Z

.field public static g:Ljava/lang/String;

.field public static final h:LUj/d;

.field public static i:LNj/J0;

.field public static j:Ljava/lang/String;

.field public static final k:Lai/t;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LEa/b;

    .line 2
    .line 3
    invoke-direct {v0}, LEa/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LEa/b;->a:LEa/b;

    .line 7
    .line 8
    const-class v0, LEa/b;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, LEa/b;->b:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 21
    .line 22
    sget-object v1, LXj/b;->b:LXj/b;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 29
    .line 30
    new-instance v2, LEa/b$f;

    .line 31
    .line 32
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, v2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, LEa/b;->h:LUj/d;

    .line 44
    .line 45
    new-instance v0, LCk/v0;

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    invoke-direct {v0, v1}, LCk/v0;-><init>(I)V

    .line 49
    .line 50
    .line 51
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, LEa/b;->k:Lai/t;

    .line 56
    .line 57
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final a(LEa/b;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p3, LEa/c;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p3

    .line 9
    check-cast v0, LEa/c;

    .line 10
    .line 11
    iget v1, v0, LEa/c;->d:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LEa/c;->d:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LEa/c;

    .line 24
    .line 25
    invoke-direct {v0, p0, p3}, LEa/c;-><init>(LEa/b;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p0, v0, LEa/c;->b:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v1, v0, LEa/c;->d:I

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    if-ne v1, v2, :cond_1

    .line 38
    .line 39
    iget-object p1, v0, LEa/c;->a:Lkotlin/jvm/internal/F;

    .line 40
    .line 41
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p0}, LJ3/y;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/F;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    new-instance v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 58
    .line 59
    invoke-direct {v1, p2}, Lcom/apple/android/music/mediaapi/models/Album;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 63
    .line 64
    invoke-direct {v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    new-instance v3, Ljava/lang/Integer;

    .line 72
    .line 73
    invoke-direct {v3, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 74
    .line 75
    .line 76
    invoke-static {v3}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v1, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    sget-object v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 89
    .line 90
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    if-eqz v4, :cond_4

    .line 99
    .line 100
    check-cast v4, Lcom/apple/android/medialibrary/library/a;

    .line 101
    .line 102
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-ne v4, v2, :cond_4

    .line 107
    .line 108
    invoke-interface {v3, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    new-instance v3, LEa/d;

    .line 113
    .line 114
    invoke-direct {v3, p1, p0, p2}, LEa/d;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/F;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    iput-object p0, v0, LEa/c;->a:Lkotlin/jvm/internal/F;

    .line 118
    .line 119
    iput v2, v0, LEa/c;->d:I

    .line 120
    .line 121
    invoke-interface {v1, v3, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    if-ne p1, p3, :cond_3

    .line 126
    .line 127
    return-object p3

    .line 128
    :cond_3
    move-object p1, p0

    .line 129
    :goto_1
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 130
    .line 131
    return-object p0

    .line 132
    :cond_4
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    if-eqz p1, :cond_5

    .line 137
    .line 138
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 139
    .line 140
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_5
    const/4 p1, 0x0

    .line 144
    :goto_2
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 148
    .line 149
    return-object p0
.end method

.method public static final b(LEa/b;)Lw9/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object p0, LEa/b;->k:Lai/t;

    .line 5
    .line 6
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lw9/a;

    .line 11
    .line 12
    return-object p0
.end method

.method public static final c(LEa/b;LEa/b$b;LEa/n$a;Ljava/lang/String;Ljava/util/HashMap;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p5, LEa/e;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p5

    .line 9
    check-cast v0, LEa/e;

    .line 10
    .line 11
    iget v1, v0, LEa/e;->d:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LEa/e;->d:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LEa/e;

    .line 24
    .line 25
    invoke-direct {v0, p0, p5}, LEa/e;-><init>(LEa/b;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p0, v0, LEa/e;->b:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object p5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v1, v0, LEa/e;->d:I

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    if-ne v1, v2, :cond_1

    .line 38
    .line 39
    iget-object p1, v0, LEa/e;->a:LEa/b$b;

    .line 40
    .line 41
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iput-object p1, v0, LEa/e;->a:LEa/b$b;

    .line 57
    .line 58
    iput v2, v0, LEa/e;->d:I

    .line 59
    .line 60
    invoke-interface {p2, p3, p4, v0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    if-ne p0, p5, :cond_3

    .line 65
    .line 66
    return-object p5

    .line 67
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 68
    .line 69
    const/4 p2, 0x0

    .line 70
    if-eqz p0, :cond_4

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    goto :goto_2

    .line 77
    :cond_4
    move-object p0, p2

    .line 78
    :goto_2
    if-eqz p0, :cond_5

    .line 79
    .line 80
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    check-cast p3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_5
    move-object p3, p2

    .line 88
    :goto_3
    sget-object p4, LEa/b;->b:Ljava/lang/String;

    .line 89
    .line 90
    if-eqz p3, :cond_8

    .line 91
    .line 92
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    array-length p0, p0

    .line 99
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    invoke-static {p3, p2, v2, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    instance-of p5, p0, Lcom/apple/android/music/model/RadioStation;

    .line 107
    .line 108
    if-eqz p5, :cond_6

    .line 109
    .line 110
    move-object p2, p0

    .line 111
    check-cast p2, Lcom/apple/android/music/model/RadioStation;

    .line 112
    .line 113
    :cond_6
    if-eqz p2, :cond_7

    .line 114
    .line 115
    if-eqz p1, :cond_9

    .line 116
    .line 117
    invoke-interface {p1, p2}, LEa/b$b;->a(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 118
    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_7
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    new-instance p1, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    const-string p2, "makeOldRequest() unable to cast result to station (not RadioStation); id: "

    .line 128
    .line 129
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-static {p4, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    move-result p0

    .line 143
    invoke-static {p0}, LNj/K;->c(I)V

    .line 144
    .line 145
    .line 146
    goto :goto_4

    .line 147
    :cond_8
    const-string p0, "No data result for makeOldRequest()"

    .line 148
    .line 149
    invoke-static {p4, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    invoke-static {p0}, LNj/K;->c(I)V

    .line 154
    .line 155
    .line 156
    :cond_9
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 157
    .line 158
    return-object p0
.end method

.method public static final d(LEa/b;LEa/b$a;Lkotlin/jvm/internal/k;Ljava/lang/String;Ljava/util/HashMap;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p5, LEa/f;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p5

    .line 9
    check-cast v0, LEa/f;

    .line 10
    .line 11
    iget v1, v0, LEa/f;->e:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LEa/f;->e:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LEa/f;

    .line 24
    .line 25
    invoke-direct {v0, p0, p5}, LEa/f;-><init>(LEa/b;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p5, v0, LEa/f;->c:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LEa/f;->e:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p1, v0, LEa/f;->b:LEa/b$a;

    .line 40
    .line 41
    iget-object p0, v0, LEa/f;->a:LEa/b;

    .line 42
    .line 43
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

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
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    check-cast p2, Loi/q;

    .line 59
    .line 60
    iput-object p0, v0, LEa/f;->a:LEa/b;

    .line 61
    .line 62
    iput-object p1, v0, LEa/f;->b:LEa/b$a;

    .line 63
    .line 64
    iput v3, v0, LEa/f;->e:I

    .line 65
    .line 66
    invoke-interface {p2, p3, p4, v0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p5

    .line 70
    if-ne p5, v1, :cond_3

    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_3
    :goto_1
    check-cast p5, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 74
    .line 75
    const/4 p2, 0x0

    .line 76
    if-eqz p5, :cond_4

    .line 77
    .line 78
    invoke-virtual {p5}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    goto :goto_2

    .line 83
    :cond_4
    move-object p3, p2

    .line 84
    :goto_2
    if-eqz p3, :cond_5

    .line 85
    .line 86
    invoke-static {p3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 91
    .line 92
    :cond_5
    if-eqz p2, :cond_7

    .line 93
    .line 94
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p4

    .line 98
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    array-length p3, p3

    .line 102
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary()Ljava/lang/Boolean;

    .line 106
    .line 107
    .line 108
    move-result-object p3

    .line 109
    if-eqz p3, :cond_6

    .line 110
    .line 111
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result p3

    .line 115
    goto :goto_3

    .line 116
    :cond_6
    const/4 p3, 0x0

    .line 117
    :goto_3
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    const-string p5, "stations"

    .line 122
    .line 123
    invoke-static {p2, p5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    invoke-static {p4, p3, p2}, LEa/b;->h(Ljava/lang/String;ZZ)Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    invoke-interface {p1, p0}, LEa/b$a;->a(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 135
    .line 136
    .line 137
    goto :goto_4

    .line 138
    :cond_7
    sget-object p0, LEa/b;->b:Ljava/lang/String;

    .line 139
    .line 140
    const-string p1, "No data result for makeRequest()"

    .line 141
    .line 142
    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    invoke-static {p0}, LNj/K;->c(I)V

    .line 147
    .line 148
    .line 149
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0
.end method

.method public static final e(LEa/b;LEa/b$a;LEa/b$e$b;Ljava/util/HashMap;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p4, LEa/g;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p4

    .line 9
    check-cast v0, LEa/g;

    .line 10
    .line 11
    iget v1, v0, LEa/g;->e:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LEa/g;->e:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LEa/g;

    .line 24
    .line 25
    invoke-direct {v0, p0, p4}, LEa/g;-><init>(LEa/b;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p4, v0, LEa/g;->c:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LEa/g;->e:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p1, v0, LEa/g;->b:LEa/b$a;

    .line 40
    .line 41
    iget-object p0, v0, LEa/g;->a:LEa/b;

    .line 42
    .line 43
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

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
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iput-object p0, v0, LEa/g;->a:LEa/b;

    .line 59
    .line 60
    iput-object p1, v0, LEa/g;->b:LEa/b$a;

    .line 61
    .line 62
    iput v3, v0, LEa/g;->e:I

    .line 63
    .line 64
    invoke-interface {p2, p3, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p4

    .line 68
    if-ne p4, v1, :cond_3

    .line 69
    .line 70
    return-object v1

    .line 71
    :cond_3
    :goto_1
    check-cast p4, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 72
    .line 73
    const/4 p2, 0x0

    .line 74
    if-eqz p4, :cond_4

    .line 75
    .line 76
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    move-object p3, p2

    .line 82
    :goto_2
    if-eqz p3, :cond_5

    .line 83
    .line 84
    invoke-static {p3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 89
    .line 90
    :cond_5
    if-eqz p2, :cond_7

    .line 91
    .line 92
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p4

    .line 96
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    array-length p3, p3

    .line 100
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFromLibrary()Ljava/lang/Boolean;

    .line 101
    .line 102
    .line 103
    move-result-object p3

    .line 104
    if-eqz p3, :cond_6

    .line 105
    .line 106
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 107
    .line 108
    .line 109
    move-result p3

    .line 110
    goto :goto_3

    .line 111
    :cond_6
    const/4 p3, 0x0

    .line 112
    :goto_3
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    const-string v0, "stations"

    .line 117
    .line 118
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    invoke-static {p4, p3, p2}, LEa/b;->h(Ljava/lang/String;ZZ)Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-interface {p1, p0}, LEa/b$a;->a(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 130
    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_7
    sget-object p0, LEa/b;->b:Ljava/lang/String;

    .line 134
    .line 135
    const-string p1, "No data result for makeSearchRequest()"

    .line 136
    .line 137
    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 138
    .line 139
    .line 140
    move-result p0

    .line 141
    invoke-static {p0}, LNj/K;->c(I)V

    .line 142
    .line 143
    .line 144
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    .line 146
    return-object p0
.end method

.method public static final f(LEa/b;Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchResponse;LEa/b$b;Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchResponse;->getDataList()Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    move-object p1, p0

    .line 9
    check-cast p1, Ljava/util/Collection;

    .line 10
    .line 11
    if-eqz p1, :cond_4

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    if-nez p3, :cond_2

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;

    .line 28
    .line 29
    sget-object p1, LEa/b;->i:LNj/J0;

    .line 30
    .line 31
    const/4 p3, 0x0

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1, p3}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    sget-object p1, LEa/b;->h:LUj/d;

    .line 38
    .line 39
    new-instance v0, LEa/n;

    .line 40
    .line 41
    invoke-direct {v0, p0, p2, p3}, LEa/n;-><init>(Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;LEa/b$b;Lkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    const/4 p0, 0x3

    .line 45
    invoke-static {p1, p3, p3, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    sput-object p0, LEa/b;->i:LNj/J0;

    .line 50
    .line 51
    return-void

    .line 52
    :cond_2
    new-instance p1, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result p3

    .line 65
    if-eqz p3, :cond_3

    .line 66
    .line 67
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    check-cast p3, Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;

    .line 72
    .line 73
    invoke-virtual {p3}, Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;->getId()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    invoke-static {p1}, Lkb/l;->b(Ljava/util/Collection;)LMh/a;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    new-instance p1, LEa/h;

    .line 86
    .line 87
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 88
    .line 89
    .line 90
    new-instance p3, LEa/i;

    .line 91
    .line 92
    invoke-direct {p3, p2}, LEa/i;-><init>(LEa/b$b;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, p1, p3}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_4
    :goto_1
    sget-object p0, LEa/b;->c:Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {p0, p2}, LEa/b;->k(Ljava/lang/String;LEa/b$b;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public static g(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;
    .locals 4

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    :cond_0
    const-string p0, "music"

    .line 10
    .line 11
    :cond_1
    if-eqz p2, :cond_5

    .line 12
    .line 13
    const-string v0, ""

    .line 14
    .line 15
    const-string v1, "android.intent.extra.title"

    .line 16
    .line 17
    if-nez p1, :cond_2

    .line 18
    .line 19
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_5

    .line 24
    .line 25
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-nez p0, :cond_5

    .line 30
    .line 31
    :goto_0
    move-object p0, v0

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    const-string v2, "android.intent.extra.artist"

    .line 34
    .line 35
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    sput-object v2, LEa/b;->e:Ljava/lang/String;

    .line 46
    .line 47
    :cond_3
    const-string v2, "PLAYLIST"

    .line 48
    .line 49
    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_5

    .line 54
    .line 55
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-nez p0, :cond_5

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_4
    const-string p1, " playlist"

    .line 69
    .line 70
    invoke-static {p0, p1, v0}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    :cond_5
    :goto_1
    invoke-static {p2}, LEa/b;->j(Landroid/os/Bundle;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    return-object p0
.end method

.method public static h(Ljava/lang/String;ZZ)Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance p1, Lcom/apple/android/music/model/RadioStation;

    .line 4
    .line 5
    invoke-direct {p1}, Lcom/apple/android/music/model/RadioStation;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    if-eqz p1, :cond_1

    .line 29
    .line 30
    new-instance p1, Lcom/apple/android/music/model/Playlist;

    .line 31
    .line 32
    invoke-direct {p1}, Lcom/apple/android/music/model/Playlist;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/Playlist;->setCloudLibraryUniversalId(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 39
    .line 40
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_1
    new-instance p1, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 52
    .line 53
    filled-new-array {p0}, [Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;-><init>([Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-object p0
.end method

.method public static final i(Landroid/net/Uri;LEa/b$a;)V
    .locals 3

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LEa/b;->i:LNj/J0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    sget-object v0, LEa/b;->h:LUj/d;

    .line 15
    .line 16
    new-instance v2, LEa/b$e;

    .line 17
    .line 18
    invoke-direct {v2, p0, p1, v1}, LEa/b$e;-><init>(Landroid/net/Uri;LEa/b$a;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x3

    .line 22
    invoke-static {v0, v1, v1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    sput-object p0, LEa/b;->i:LNj/J0;

    .line 27
    .line 28
    return-void
.end method

.method public static j(Landroid/os/Bundle;)Ljava/lang/String;
    .locals 3

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-static {p0}, LEa/b;->l(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "android.intent.extra.focus"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const-string v1, "android.intent.extra.user_query"

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    const-string v2, "playlist"

    .line 24
    .line 25
    invoke-static {p0, v2, v1}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    const/4 v1, 0x1

    .line 30
    if-ne p0, v1, :cond_0

    .line 31
    .line 32
    const-string p0, "vnd.android.cursor.item/playlist"

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_0
    return-object v0

    .line 36
    :cond_1
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public static k(Ljava/lang/String;LEa/b$b;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1, p0}, LEa/b$b;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public static l(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "android.intent.extra.focus"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "vnd.android.cursor.item/*"

    .line 8
    .line 9
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const-string v1, "android.intent.extra.artist"

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    const-string v1, "vnd.android.cursor.item/album"

    .line 24
    .line 25
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v0, "android.intent.extra.title"

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "android.intent.extra.album"

    .line 35
    .line 36
    invoke-virtual {p0, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/String;Ljava/lang/String;ZLgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p4, LEa/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LEa/j;

    .line 7
    .line 8
    iget v1, v0, LEa/j;->e:I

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
    iput v1, v0, LEa/j;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LEa/j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, LEa/j;-><init>(LEa/b;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, LEa/j;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LEa/j;->e:I

    .line 30
    .line 31
    const-string v3, ""

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x3

    .line 36
    const/4 v7, 0x2

    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    if-eq v2, v4, :cond_3

    .line 40
    .line 41
    if-eq v2, v7, :cond_2

    .line 42
    .line 43
    if-ne v2, v6, :cond_1

    .line 44
    .line 45
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-object p4

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return-object p4

    .line 61
    :cond_3
    iget-boolean p3, v0, LEa/j;->b:Z

    .line 62
    .line 63
    iget-object p0, v0, LEa/j;->a:LEa/b;

    .line 64
    .line 65
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto/16 :goto_5

    .line 69
    .line 70
    :cond_4
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    sget-object p4, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 74
    .line 75
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 76
    .line 77
    .line 78
    move-result-object p4

    .line 79
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 80
    .line 81
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 82
    .line 83
    .line 84
    if-eqz p2, :cond_a

    .line 85
    .line 86
    const-string v8, "ARTIST"

    .line 87
    .line 88
    invoke-virtual {p2, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    if-eqz v8, :cond_5

    .line 93
    .line 94
    const-string v8, "include[artists]"

    .line 95
    .line 96
    const-string v9, "default-playable-content"

    .line 97
    .line 98
    invoke-interface {v2, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move v8, v5

    .line 102
    goto :goto_1

    .line 103
    :cond_5
    move v8, v4

    .line 104
    :goto_1
    const-string v9, "songs"

    .line 105
    .line 106
    invoke-virtual {p2, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v9

    .line 110
    if-nez v9, :cond_6

    .line 111
    .line 112
    const-string v9, "albums"

    .line 113
    .line 114
    invoke-virtual {p2, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v9

    .line 118
    if-eqz v9, :cond_7

    .line 119
    .line 120
    :cond_6
    sget-object v9, LEa/b;->e:Ljava/lang/String;

    .line 121
    .line 122
    if-eqz v9, :cond_7

    .line 123
    .line 124
    const-string v10, "filter[artists]"

    .line 125
    .line 126
    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    :cond_7
    const-string v9, "PLAYLIST"

    .line 130
    .line 131
    invoke-virtual {p2, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v9

    .line 135
    if-eqz v9, :cond_9

    .line 136
    .line 137
    sget-object v9, LEa/b;->d:Ljava/lang/String;

    .line 138
    .line 139
    if-eqz v9, :cond_9

    .line 140
    .line 141
    const-string v10, "mix"

    .line 142
    .line 143
    invoke-static {v9, v10, v5}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 144
    .line 145
    .line 146
    move-result v9

    .line 147
    if-eqz v9, :cond_9

    .line 148
    .line 149
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    invoke-static {p1, v10, v5}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 153
    .line 154
    .line 155
    move-result v8

    .line 156
    if-nez v8, :cond_8

    .line 157
    .line 158
    invoke-virtual {p1, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    goto :goto_2

    .line 163
    :cond_8
    move-object v8, p1

    .line 164
    :goto_2
    const-string v9, " "

    .line 165
    .line 166
    invoke-static {v8, v9, v3}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v8

    .line 170
    sget-object v9, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 171
    .line 172
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    .line 174
    .line 175
    invoke-static {}, Lcom/apple/android/music/utils/i;->a()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    invoke-static {v8, v10, v9}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    const-string v9, "filter[modules]"

    .line 184
    .line 185
    invoke-interface {v2, v9, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move v8, v5

    .line 189
    move v9, v8

    .line 190
    goto :goto_3

    .line 191
    :cond_9
    move v9, v4

    .line 192
    :goto_3
    if-eqz v8, :cond_b

    .line 193
    .line 194
    const-string v8, "entity"

    .line 195
    .line 196
    invoke-interface {v2, v8, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    goto :goto_4

    .line 200
    :cond_a
    move v9, v4

    .line 201
    :cond_b
    :goto_4
    if-eqz v9, :cond_c

    .line 202
    .line 203
    if-eqz p1, :cond_c

    .line 204
    .line 205
    const-string p2, "term"

    .line 206
    .line 207
    invoke-interface {v2, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    :cond_c
    invoke-static {v2}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    const-string p2, "with"

    .line 215
    .line 216
    const-string v2, "broadcastStations"

    .line 217
    .line 218
    invoke-interface {p1, p2, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    iput-object p0, v0, LEa/j;->a:LEa/b;

    .line 222
    .line 223
    iput-boolean p3, v0, LEa/j;->b:Z

    .line 224
    .line 225
    iput v4, v0, LEa/j;->e:I

    .line 226
    .line 227
    invoke-interface {p4, p1, v0}, Lw9/a;->z(Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object p4

    .line 231
    if-ne p4, v1, :cond_d

    .line 232
    .line 233
    goto/16 :goto_11

    .line 234
    .line 235
    :cond_d
    :goto_5
    check-cast p4, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 236
    .line 237
    if-eqz p4, :cond_e

    .line 238
    .line 239
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    if-eqz p1, :cond_e

    .line 244
    .line 245
    array-length p1, p1

    .line 246
    new-instance p2, Ljava/lang/Integer;

    .line 247
    .line 248
    invoke-direct {p2, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 249
    .line 250
    .line 251
    :cond_e
    const/4 p1, 0x0

    .line 252
    if-eqz p4, :cond_f

    .line 253
    .line 254
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 255
    .line 256
    .line 257
    move-result-object p2

    .line 258
    goto :goto_6

    .line 259
    :cond_f
    move-object p2, p1

    .line 260
    :goto_6
    if-eqz p2, :cond_12

    .line 261
    .line 262
    array-length p2, p2

    .line 263
    if-nez p2, :cond_10

    .line 264
    .line 265
    move p2, v4

    .line 266
    goto :goto_7

    .line 267
    :cond_10
    move p2, v5

    .line 268
    :goto_7
    if-eqz p2, :cond_11

    .line 269
    .line 270
    goto :goto_8

    .line 271
    :cond_11
    move p2, v5

    .line 272
    goto :goto_9

    .line 273
    :cond_12
    :goto_8
    move p2, v4

    .line 274
    :goto_9
    if-nez p2, :cond_24

    .line 275
    .line 276
    sget-object p2, Lbi/y;->a:Lbi/y;

    .line 277
    .line 278
    if-nez p3, :cond_1b

    .line 279
    .line 280
    if-eqz p4, :cond_13

    .line 281
    .line 282
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 283
    .line 284
    .line 285
    move-result-object p3

    .line 286
    if-eqz p3, :cond_13

    .line 287
    .line 288
    invoke-static {v5, p3}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object p3

    .line 292
    check-cast p3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 293
    .line 294
    goto :goto_a

    .line 295
    :cond_13
    move-object p3, p1

    .line 296
    :goto_a
    if-eqz p3, :cond_24

    .line 297
    .line 298
    iput-object p1, v0, LEa/j;->a:LEa/b;

    .line 299
    .line 300
    iput v7, v0, LEa/j;->e:I

    .line 301
    .line 302
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 303
    .line 304
    .line 305
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object p0

    .line 309
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object p1

    .line 313
    if-eqz p1, :cond_15

    .line 314
    .line 315
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 316
    .line 317
    .line 318
    move-result p3

    .line 319
    if-nez p3, :cond_14

    .line 320
    .line 321
    goto :goto_b

    .line 322
    :cond_14
    sget-object p3, LEa/b$c;->ARTIST:LEa/b$c;

    .line 323
    .line 324
    invoke-virtual {p3}, LEa/b$c;->g()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object p3

    .line 328
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result p3

    .line 332
    if-eqz p3, :cond_15

    .line 333
    .line 334
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 335
    .line 336
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 337
    .line 338
    .line 339
    move-result-object p0

    .line 340
    invoke-interface {p0, p1, v0}, Lw9/a;->g(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object p0

    .line 344
    goto :goto_d

    .line 345
    :cond_15
    :goto_b
    new-instance p3, Ljava/util/LinkedHashMap;

    .line 346
    .line 347
    invoke-direct {p3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 348
    .line 349
    .line 350
    if-eqz p0, :cond_19

    .line 351
    .line 352
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 353
    .line 354
    .line 355
    move-result p4

    .line 356
    if-nez p4, :cond_16

    .line 357
    .line 358
    goto :goto_c

    .line 359
    :cond_16
    if-eqz p1, :cond_19

    .line 360
    .line 361
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 362
    .line 363
    .line 364
    move-result p4

    .line 365
    if-nez p4, :cond_17

    .line 366
    .line 367
    goto :goto_c

    .line 368
    :cond_17
    invoke-interface {p3, p0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result p4

    .line 372
    if-nez p4, :cond_18

    .line 373
    .line 374
    new-instance p4, Ljava/util/ArrayList;

    .line 375
    .line 376
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 377
    .line 378
    .line 379
    invoke-interface {p3, p0, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    :cond_18
    invoke-virtual {p3, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object p0

    .line 386
    check-cast p0, Ljava/util/List;

    .line 387
    .line 388
    if-eqz p0, :cond_19

    .line 389
    .line 390
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    :cond_19
    :goto_c
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 394
    .line 395
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 396
    .line 397
    .line 398
    move-result-object p0

    .line 399
    invoke-interface {p0, p3, p2, v0}, Lw9/a;->Y(Ljava/util/LinkedHashMap;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object p0

    .line 403
    :goto_d
    if-ne p0, v1, :cond_1a

    .line 404
    .line 405
    goto/16 :goto_11

    .line 406
    .line 407
    :cond_1a
    return-object p0

    .line 408
    :cond_1b
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 409
    .line 410
    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 411
    .line 412
    .line 413
    if-eqz p4, :cond_22

    .line 414
    .line 415
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 416
    .line 417
    .line 418
    move-result-object p3

    .line 419
    if-eqz p3, :cond_22

    .line 420
    .line 421
    new-instance p4, Ljava/util/ArrayList;

    .line 422
    .line 423
    array-length v2, p3

    .line 424
    invoke-direct {p4, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 425
    .line 426
    .line 427
    array-length v2, p3

    .line 428
    move v7, v5

    .line 429
    :goto_e
    if-ge v7, v2, :cond_22

    .line 430
    .line 431
    aget-object v8, p3, v7

    .line 432
    .line 433
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v9

    .line 437
    if-nez v9, :cond_1c

    .line 438
    .line 439
    move-object v9, v3

    .line 440
    :cond_1c
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v8

    .line 444
    if-nez v8, :cond_1d

    .line 445
    .line 446
    move-object v8, v3

    .line 447
    :cond_1d
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 448
    .line 449
    .line 450
    move-result v10

    .line 451
    if-lez v10, :cond_1e

    .line 452
    .line 453
    move v10, v4

    .line 454
    goto :goto_f

    .line 455
    :cond_1e
    move v10, v5

    .line 456
    :goto_f
    if-eqz v10, :cond_21

    .line 457
    .line 458
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 459
    .line 460
    .line 461
    move-result v10

    .line 462
    if-lez v10, :cond_1f

    .line 463
    .line 464
    move v10, v4

    .line 465
    goto :goto_10

    .line 466
    :cond_1f
    move v10, v5

    .line 467
    :goto_10
    if-eqz v10, :cond_21

    .line 468
    .line 469
    invoke-interface {p0, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    move-result v10

    .line 473
    if-nez v10, :cond_20

    .line 474
    .line 475
    new-instance v10, Ljava/util/ArrayList;

    .line 476
    .line 477
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 478
    .line 479
    .line 480
    invoke-interface {p0, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    :cond_20
    invoke-virtual {p0, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object v9

    .line 487
    check-cast v9, Ljava/util/List;

    .line 488
    .line 489
    if-eqz v9, :cond_21

    .line 490
    .line 491
    invoke-interface {v9, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 492
    .line 493
    .line 494
    :cond_21
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 495
    .line 496
    invoke-virtual {p4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 497
    .line 498
    .line 499
    add-int/lit8 v7, v7, 0x1

    .line 500
    .line 501
    goto :goto_e

    .line 502
    :cond_22
    sget-object p3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 503
    .line 504
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 505
    .line 506
    .line 507
    move-result-object p3

    .line 508
    iput-object p1, v0, LEa/j;->a:LEa/b;

    .line 509
    .line 510
    iput v6, v0, LEa/j;->e:I

    .line 511
    .line 512
    invoke-interface {p3, p0, p2, v0}, Lw9/a;->Y(Ljava/util/LinkedHashMap;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object p0

    .line 516
    if-ne p0, v1, :cond_23

    .line 517
    .line 518
    :goto_11
    return-object v1

    .line 519
    :cond_23
    return-object p0

    .line 520
    :cond_24
    return-object p1
.end method
