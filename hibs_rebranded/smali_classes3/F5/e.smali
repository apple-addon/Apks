.class public LF5/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK5/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF5/e$f;,
        LF5/e$g;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LK5/g<",
        "Ljava/util/List<",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation


# static fields
.field public static final f:Ljava/lang/String; = "WeightMusicLrcFetchHelper"

.field public static final g:I = 0x1

.field public static final h:I = 0x6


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

.field public e:LF5/e$f;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, LF5/e$e;

    invoke-direct {v0, p0}, LF5/e$e;-><init>(LF5/e;)V

    iput-object v0, p0, LF5/e;->e:LF5/e$f;

    return-void
.end method

.method public synthetic constructor <init>(LF5/e$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LF5/e;-><init>()V

    return-void
.end method

.method public static synthetic c(LF5/e;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 0

    .line 1
    iget-object p0, p0, LF5/e;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static f()LF5/e;
    .locals 1

    .line 1
    invoke-static {}, LF5/e$g;->a()LF5/e;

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
    invoke-virtual {p0}, LF5/e;->d()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b()Lja/B;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/B<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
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
    iget-object v0, p0, LF5/e;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicNameSearch()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, LF5/e;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSingerNameSearch()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v4, 0x1

    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    iget-object v2, p0, LF5/e;->d:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v0, 0x0

    .line 42
    :goto_0
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_1

    .line 47
    .line 48
    iget-object v2, p0, LF5/e;->d:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_1

    .line 55
    .line 56
    const/4 v3, 0x1

    .line 57
    :cond_1
    iget-object v1, p0, LF5/e;->e:LF5/e$f;

    .line 58
    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    iget-object v2, p0, LF5/e;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 62
    .line 63
    iget-object v4, p0, LF5/e;->c:LF5/c;

    .line 64
    .line 65
    invoke-interface {v1, v2, v4, v0, v3}, LF5/e$f;->a(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LF5/c;ZZ)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    const/4 v0, 0x0

    .line 71
    :goto_1
    if-eqz v0, :cond_4

    .line 72
    .line 73
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_3

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    invoke-static {v0}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    new-instance v1, LF5/e$c;

    .line 85
    .line 86
    invoke-direct {v1, p0}, LF5/e$c;-><init>(LF5/e;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v1}, Lja/B;->concatMap(Lra/o;)Lja/B;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    new-instance v1, LF5/e$b;

    .line 102
    .line 103
    invoke-direct {v1, p0}, LF5/e$b;-><init>(LF5/e;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v1}, Lja/B;->doOnSubscribe(Lra/g;)Lja/B;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    new-instance v1, LF5/e$a;

    .line 111
    .line 112
    invoke-direct {v1, p0}, LF5/e$a;-><init>(LF5/e;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    return-object v0

    .line 120
    :cond_4
    :goto_2
    invoke-virtual {p0}, LF5/e;->e()Lja/B;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    return-object v0

    .line 125
    :cond_5
    invoke-virtual {p0}, LF5/e;->e()Lja/B;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    return-object v0
.end method

.method public d()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public e()Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/B<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LF5/e$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LF5/e$d;-><init>(LF5/e;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public g(LF5/e$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF5/e;->e:LF5/e$f;

    .line 2
    .line 3
    return-void
.end method

.method public h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LF5/e;
    .locals 1

    .line 1
    iput-object p1, p0, LF5/e;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LF5/e;->c:LF5/c;

    .line 8
    .line 9
    invoke-static {}, LOa/f;->k()LOa/f;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LF5/e;->b:LOa/f;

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
    iput-object p1, p0, LF5/e;->d:Ljava/lang/String;

    .line 30
    .line 31
    return-object p0
.end method
