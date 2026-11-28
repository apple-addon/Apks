.class public LF5/d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF5/d;->b()Lja/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/E<",
        "Ljava/util/List<",
        "Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LF5/d;


# direct methods
.method public constructor <init>(LF5/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF5/d$b;->a:LF5/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/util/List<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;",
            ">;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, LH5/a;->c()LH5/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LF5/d$b;->a:LF5/d;

    .line 6
    .line 7
    invoke-static {v1}, LF5/d;->c(LF5/d;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, LH5/a;->d(Ljava/lang/String;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-lez v2, :cond_0

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;

    .line 47
    .line 48
    new-instance v3, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;

    .line 49
    .line 50
    invoke-direct {v3}, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicCover;->getUrl()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v3, v2}, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;->setUri(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string v2, "LOCAL"

    .line 61
    .line 62
    invoke-virtual {v3, v2}, Lcom/auraudio/music/musicinfofetchermaster/model/CoverComfromModel;->setBelong(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    invoke-interface {p1, v1}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-interface {p1}, Lja/k;->onComplete()V

    .line 73
    .line 74
    .line 75
    return-void
.end method
