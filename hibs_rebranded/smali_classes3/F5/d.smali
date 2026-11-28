.class public LF5/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK5/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF5/d$d;,
        LF5/d$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LK5/g<",
        "Ljava/util/List<",
        "Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;",
        ">;>;"
    }
.end annotation


# static fields
.field public static final f:I = 0x1

.field public static final g:I = 0x2

.field public static final h:I = 0x3

.field public static final i:I = 0x4

.field public static final j:I = 0x5

.field public static final k:I = 0x6

.field public static final l:Ljava/lang/String; = "WeightMusicCoverFetchH"


# instance fields
.field public a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public b:LOa/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOa/f<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public c:LF5/c;

.field public d:Ljava/lang/String;

.field public e:LF5/d$d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, LF5/d$c;

    invoke-direct {v0, p0}, LF5/d$c;-><init>(LF5/d;)V

    iput-object v0, p0, LF5/d;->e:LF5/d$d;

    return-void
.end method

.method public synthetic constructor <init>(LF5/d$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LF5/d;-><init>()V

    return-void
.end method

.method public static synthetic c(LF5/d;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 0

    .line 1
    iget-object p0, p0, LF5/d;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static f()LF5/d;
    .locals 1

    .line 1
    invoke-static {}, LF5/d$e;->a()LF5/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public bridge synthetic a()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LF5/d;->d()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b()Lja/B;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/B<",
            "Ljava/util/List<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    iget-object v0, p0, LF5/d;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicNameSearch()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, LF5/d;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSingerNameSearch()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, LF5/d;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getAlbumNameSearch()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x1

    .line 35
    if-nez v3, :cond_0

    .line 36
    .line 37
    iget-object v3, p0, LF5/d;->d:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    const/4 v9, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v9, 0x0

    .line 48
    :goto_0
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_1

    .line 53
    .line 54
    iget-object v0, p0, LF5/d;->d:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_1

    .line 61
    .line 62
    const/4 v10, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const/4 v10, 0x0

    .line 65
    :goto_1
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_2

    .line 70
    .line 71
    iget-object v0, p0, LF5/d;->d:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_2

    .line 78
    .line 79
    const/4 v11, 0x1

    .line 80
    goto :goto_2

    .line 81
    :cond_2
    const/4 v11, 0x0

    .line 82
    :goto_2
    iget-object v6, p0, LF5/d;->e:LF5/d$d;

    .line 83
    .line 84
    if-eqz v6, :cond_3

    .line 85
    .line 86
    iget-object v7, p0, LF5/d;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 87
    .line 88
    iget-object v8, p0, LF5/d;->c:LF5/c;

    .line 89
    .line 90
    invoke-interface/range {v6 .. v11}, LF5/d$d;->a(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LF5/c;ZZZ)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    goto :goto_3

    .line 95
    :cond_3
    const/4 v0, 0x0

    .line 96
    :goto_3
    if-nez v0, :cond_4

    .line 97
    .line 98
    new-instance v0, Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 101
    .line 102
    .line 103
    :cond_4
    invoke-static {v0}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    new-instance v1, LF5/d$a;

    .line 108
    .line 109
    invoke-direct {v1, p0}, LF5/d$a;-><init>(LF5/d;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v1}, Lja/B;->concatMap(Lra/o;)Lja/B;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    return-object v0

    .line 117
    :cond_5
    new-instance v0, LF5/d$b;

    .line 118
    .line 119
    invoke-direct {v0, p0}, LF5/d$b;-><init>(LF5/d;)V

    .line 120
    .line 121
    .line 122
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    return-object v0
.end method

.method public d()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public e(Ljava/lang/String;Ljava/lang/String;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lja/B<",
            "Ljava/util/List<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF5/d;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setMusicName(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LF5/d;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setSinger(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LF5/d;->b()Lja/B;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public g(LF5/d$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF5/d;->e:LF5/d$d;

    .line 2
    .line 3
    return-void
.end method

.method public h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LF5/d;
    .locals 1

    .line 1
    iput-object p1, p0, LF5/d;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LF5/d;->c:LF5/c;

    .line 8
    .line 9
    invoke-static {}, LOa/f;->k()LOa/f;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LF5/d;->b:LOa/f;

    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, LF5/d;->d:Ljava/lang/String;

    .line 30
    .line 31
    return-object p0
.end method

.method public i(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LF5/d;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setImgUrl(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LF5/d;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setFetchId(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, LF5/d;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, LH5/e;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
