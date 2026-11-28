.class public final Lp7/d;
.super Landroidx/paging/e0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/e0<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic g:I


# instance fields
.field public final c:Lu3/a;

.field public final d:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field public final e:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;


# direct methods
.method public constructor <init>(Lu3/a;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Landroidx/lifecycle/MutableLiveData;)V
    .locals 1

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playlistLoadLiveData"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Landroidx/paging/e0;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lp7/d;->c:Lu3/a;

    .line 15
    .line 16
    iput-object p2, p0, Lp7/d;->d:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 17
    .line 18
    iput-object p3, p0, Lp7/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final g(Landroidx/paging/e0$b;Landroidx/paging/e0$a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e0$b;",
            "Landroidx/paging/e0$a<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    iget-object v0, p0, Lp7/d;->d:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v1, p1

    .line 20
    :goto_0
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    :cond_1
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    :cond_2
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    if-eqz v0, :cond_b

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_b

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getFromCache()Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    iget-object v2, p0, Lp7/d;->c:Lu3/a;

    .line 45
    .line 46
    invoke-static {v2}, LNj/H;->g(LNj/G;)Z

    .line 47
    .line 48
    .line 49
    array-length v1, v1

    .line 50
    const/4 v2, 0x0

    .line 51
    if-nez v1, :cond_3

    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    move v1, v2

    .line 56
    :goto_1
    iget-object v3, p0, Lp7/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 57
    .line 58
    if-nez v1, :cond_a

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_b

    .line 65
    .line 66
    array-length v1, v1

    .line 67
    if-nez v1, :cond_4

    .line 68
    .line 69
    goto :goto_5

    .line 70
    :cond_4
    iput-object v0, p0, Lp7/d;->f:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-eqz p0, :cond_5

    .line 77
    .line 78
    invoke-static {v2, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_5
    move-object p0, p1

    .line 86
    :goto_2
    instance-of v1, p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 87
    .line 88
    if-eqz v1, :cond_6

    .line 89
    .line 90
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_6
    move-object p0, p1

    .line 94
    :goto_3
    invoke-virtual {v3, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    if-eqz p0, :cond_7

    .line 98
    .line 99
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    if-eqz p0, :cond_7

    .line 104
    .line 105
    const-string v0, "tracks"

    .line 106
    .line 107
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 112
    .line 113
    if-eqz p0, :cond_7

    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    goto :goto_4

    .line 120
    :cond_7
    move-object p0, p1

    .line 121
    :goto_4
    if-eqz p0, :cond_8

    .line 122
    .line 123
    invoke-static {p0}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    :cond_8
    if-eqz p1, :cond_9

    .line 128
    .line 129
    invoke-virtual {p2, v2, p1}, Landroidx/paging/e0$a;->b(ILjava/util/List;)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :cond_9
    new-instance p0, Ljava/util/ArrayList;

    .line 134
    .line 135
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p2, v2, p0}, Landroidx/paging/e0$a;->a(ILjava/util/List;)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :cond_a
    invoke-virtual {v3, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    :cond_b
    :goto_5
    return-void
.end method

.method public final h(Landroidx/paging/e0$d;Landroidx/paging/e0$c;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e0$d;",
            "Landroidx/paging/e0$c<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lp7/d;->f:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->hasAdditionalPages()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 13
    .line 14
    sget-object v0, LXj/b;->b:LXj/b;

    .line 15
    .line 16
    new-instance v1, Lp7/d$a;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-direct {v1, p2, p1, v2, p0}, Lp7/d$a;-><init>(Landroidx/paging/e0$c;Landroidx/paging/e0$d;Lkotlin/coroutines/Continuation;Lp7/d;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x2

    .line 23
    iget-object p0, p0, Lp7/d;->c:Lu3/a;

    .line 24
    .line 25
    invoke-static {p0, v0, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    :goto_0
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 30
    .line 31
    invoke-virtual {p2, p0}, Landroidx/paging/e0$c;->a(Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
