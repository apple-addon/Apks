.class public final LHc/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/bumptech/glide/load/data/d;
.implements Ljk/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/bumptech/glide/load/data/d<",
        "Ljava/io/InputStream;",
        ">;",
        "Ljk/f;"
    }
.end annotation


# instance fields
.field public final a:Ljk/y;

.field public final b:LOc/j;

.field public c:Led/c;

.field public d:Ljk/F;

.field public e:Lcom/bumptech/glide/load/data/d$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/load/data/d$a<",
            "-",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field

.field public volatile f:Ljk/e;


# direct methods
.method public constructor <init>(Ljk/y;LOc/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LHc/a;->a:Ljk/y;

    .line 5
    .line 6
    iput-object p2, p0, LHc/a;->b:LOc/j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    const-class p0, Ljava/io/InputStream;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, LHc/a;->c:Led/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    :catch_0
    :cond_0
    iget-object v0, p0, LHc/a;->d:Ljk/F;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Ljk/F;->close()V

    .line 13
    .line 14
    .line 15
    :cond_1
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, LHc/a;->e:Lcom/bumptech/glide/load/data/d$a;

    .line 17
    .line 18
    return-void
.end method

.method public final cancel()V
    .locals 0

    .line 1
    iget-object p0, p0, LHc/a;->f:Ljk/e;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Ljk/e;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final d()LIc/a;
    .locals 0

    .line 1
    sget-object p0, LIc/a;->REMOTE:LIc/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e(Lcom/bumptech/glide/g;Lcom/bumptech/glide/load/data/d$a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/g;",
            "Lcom/bumptech/glide/load/data/d$a<",
            "-",
            "Ljava/io/InputStream;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance p1, Ljk/A$a;

    .line 2
    .line 3
    invoke-direct {p1}, Ljk/A$a;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LHc/a;->b:LOc/j;

    .line 7
    .line 8
    invoke-virtual {v0}, LOc/j;->d()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1, v0}, Ljk/A$a;->h(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LHc/a;->b:LOc/j;

    .line 16
    .line 17
    iget-object v0, v0, LOc/j;->b:LOc/m;

    .line 18
    .line 19
    invoke-virtual {v0}, LOc/m;->b()Ljava/util/Map;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Ljava/util/Map$Entry;

    .line 42
    .line 43
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Ljava/lang/String;

    .line 48
    .line 49
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p1, v2, v1}, Ljk/A$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-virtual {p1}, Ljk/A$a;->b()Ljk/A;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p2, p0, LHc/a;->e:Lcom/bumptech/glide/load/data/d$a;

    .line 64
    .line 65
    iget-object p2, p0, LHc/a;->a:Ljk/y;

    .line 66
    .line 67
    invoke-virtual {p2, p1}, Ljk/y;->a(Ljk/A;)Lnk/e;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p1, p0, LHc/a;->f:Ljk/e;

    .line 72
    .line 73
    iget-object p1, p0, LHc/a;->f:Ljk/e;

    .line 74
    .line 75
    invoke-interface {p1, p0}, Ljk/e;->z0(Ljk/f;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final onFailure(Ljk/e;Ljava/io/IOException;)V
    .locals 1

    .line 1
    const-string p1, "OkHttpFetcher"

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    invoke-static {p1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LHc/a;->e:Lcom/bumptech/glide/load/data/d$a;

    .line 8
    .line 9
    invoke-interface {p0, p2}, Lcom/bumptech/glide/load/data/d$a;->c(Ljava/lang/Exception;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onResponse(Ljk/e;Ljk/D;)V
    .locals 2

    .line 1
    iget-object p1, p2, Ljk/D;->g:Ljk/F;

    .line 2
    .line 3
    iput-object p1, p0, LHc/a;->d:Ljk/F;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljk/D;->c()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LHc/a;->d:Ljk/F;

    .line 12
    .line 13
    const-string p2, "Argument must not be null"

    .line 14
    .line 15
    invoke-static {p1, p2}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Ljk/F;->b()J

    .line 19
    .line 20
    .line 21
    move-result-wide p1

    .line 22
    iget-object v0, p0, LHc/a;->d:Ljk/F;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljk/F;->a()Ljava/io/InputStream;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Led/c;

    .line 29
    .line 30
    invoke-direct {v1, v0, p1, p2}, Led/c;-><init>(Ljava/io/InputStream;J)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, LHc/a;->c:Led/c;

    .line 34
    .line 35
    iget-object p0, p0, LHc/a;->e:Lcom/bumptech/glide/load/data/d$a;

    .line 36
    .line 37
    invoke-interface {p0, v1}, Lcom/bumptech/glide/load/data/d$a;->f(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    iget-object p0, p0, LHc/a;->e:Lcom/bumptech/glide/load/data/d$a;

    .line 42
    .line 43
    new-instance p1, LIc/e;

    .line 44
    .line 45
    iget-object v0, p2, Ljk/D;->c:Ljava/lang/String;

    .line 46
    .line 47
    iget p2, p2, Ljk/D;->d:I

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-direct {p1, p2, v1, v0}, LIc/e;-><init>(ILjava/io/IOException;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {p0, p1}, Lcom/bumptech/glide/load/data/d$a;->c(Ljava/lang/Exception;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method
