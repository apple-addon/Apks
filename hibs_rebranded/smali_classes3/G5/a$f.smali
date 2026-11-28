.class public LG5/a$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG5/a;->C(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/util/List<",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LG5/a;


# direct methods
.method public constructor <init>(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LG5/a$f;->c:LG5/a;

    .line 2
    .line 3
    iput-object p2, p0, LG5/a$f;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 4
    .line 5
    iput-object p3, p0, LG5/a$f;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)V
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LG5/a$f;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LG5/a$f;->c:LG5/a;

    .line 14
    .line 15
    invoke-static {v1}, LG5/a;->j(LG5/a;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, LG5/a$f;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLrc()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Ljava/lang/String;

    .line 52
    .line 53
    iget-object v1, p0, LG5/a$f;->c:LG5/a;

    .line 54
    .line 55
    invoke-static {v1, v0}, LG5/a;->o(LG5/a;Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_0

    .line 60
    .line 61
    iget-object p1, p0, LG5/a$f;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setLrc(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, LG5/a$f;->c:LG5/a;

    .line 67
    .line 68
    iget-object v0, p0, LG5/a$f;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 69
    .line 70
    iget-object v1, p0, LG5/a$f;->b:Ljava/lang/String;

    .line 71
    .line 72
    invoke-static {p1, v0, v1}, LG5/a;->p(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :cond_1
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG5/a$f;->a(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
