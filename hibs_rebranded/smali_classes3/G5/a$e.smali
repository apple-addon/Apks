.class public LG5/a$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG5/a;->B()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/E<",
        "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public final synthetic b:LG5/a;


# direct methods
.method public constructor <init>(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LG5/a$e;->b:LG5/a;

    .line 2
    .line 3
    iput-object p2, p0, LG5/a$e;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG5/a$e;->b:LG5/a;

    .line 2
    .line 3
    iget-object v1, p0, LG5/a$e;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 4
    .line 5
    invoke-static {v0, v1}, LG5/a;->n(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LK5/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, LK5/g;->a()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, LG5/a$e;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, LG5/a$e;->b:LG5/a;

    .line 24
    .line 25
    invoke-static {v2}, LG5/a;->j(LG5/a;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    iget-object v1, p0, LG5/a$e;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setImgUrl(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, LG5/a$e;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 45
    .line 46
    invoke-interface {p1, v0}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method
