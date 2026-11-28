.class public final Lb9/y;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb9/y$b;
    }
.end annotation


# instance fields
.field public final a:Lb9/s;

.field public final b:Ljava/lang/String;

.field public final c:Lb9/r;

.field public final d:Lb9/z;

.field public final e:Ljava/lang/Object;

.field public volatile f:Ljava/net/URL;

.field public volatile g:Ljava/net/URI;

.field public volatile h:Lb9/d;


# direct methods
.method public constructor <init>(Lb9/y$b;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Lb9/y$b;->a(Lb9/y$b;)Lb9/s;

    move-result-object v0

    iput-object v0, p0, Lb9/y;->a:Lb9/s;

    .line 4
    invoke-static {p1}, Lb9/y$b;->b(Lb9/y$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lb9/y;->b:Ljava/lang/String;

    .line 5
    invoke-static {p1}, Lb9/y$b;->c(Lb9/y$b;)Lb9/r$b;

    move-result-object v0

    invoke-virtual {v0}, Lb9/r$b;->f()Lb9/r;

    move-result-object v0

    iput-object v0, p0, Lb9/y;->c:Lb9/r;

    .line 6
    invoke-static {p1}, Lb9/y$b;->d(Lb9/y$b;)Lb9/z;

    move-result-object v0

    iput-object v0, p0, Lb9/y;->d:Lb9/z;

    .line 7
    invoke-static {p1}, Lb9/y$b;->e(Lb9/y$b;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {p1}, Lb9/y$b;->e(Lb9/y$b;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object p1, p0

    :goto_0
    iput-object p1, p0, Lb9/y;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lb9/y$b;Lb9/y$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lb9/y;-><init>(Lb9/y$b;)V

    return-void
.end method

.method public static synthetic a(Lb9/y;)Lb9/r;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/y;->c:Lb9/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lb9/y;)Lb9/s;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/y;->a:Lb9/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lb9/y;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/y;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lb9/y;)Lb9/z;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/y;->d:Lb9/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Lb9/y;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/y;->e:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public f()Lb9/z;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/y;->d:Lb9/z;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Lb9/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/y;->h:Lb9/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lb9/y;->c:Lb9/r;

    .line 7
    .line 8
    invoke-static {v0}, Lb9/d;->l(Lb9/r;)Lb9/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lb9/y;->h:Lb9/d;

    .line 13
    .line 14
    :goto_0
    return-object v0
.end method

.method public h(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/y;->c:Lb9/r;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lb9/r;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public i()Lb9/r;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/y;->c:Lb9/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public j(Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb9/y;->c:Lb9/r;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lb9/r;->l(Ljava/lang/String;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public k()Lb9/s;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/y;->a:Lb9/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/y;->a:Lb9/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb9/s;->v()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public m()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/y;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Lb9/y$b;
    .locals 2

    .line 1
    new-instance v0, Lb9/y$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lb9/y$b;-><init>(Lb9/y;Lb9/y$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public o()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/y;->e:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()Ljava/net/URI;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lb9/y;->g:Ljava/net/URI;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lb9/y;->a:Lb9/s;

    .line 7
    .line 8
    invoke-virtual {v0}, Lb9/s;->S()Ljava/net/URI;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lb9/y;->g:Ljava/net/URI;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    :goto_0
    return-object v0

    .line 15
    :catch_0
    move-exception v0

    .line 16
    new-instance v1, Ljava/io/IOException;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v1
.end method

.method public q()Ljava/net/URL;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/y;->f:Ljava/net/URL;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lb9/y;->a:Lb9/s;

    .line 7
    .line 8
    invoke-virtual {v0}, Lb9/s;->T()Ljava/net/URL;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lb9/y;->f:Ljava/net/URL;

    .line 13
    .line 14
    :goto_0
    return-object v0
.end method

.method public r()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/y;->a:Lb9/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb9/s;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Request{method="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lb9/y;->b:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", url="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lb9/y;->a:Lb9/s;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", tag="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lb9/y;->e:Ljava/lang/Object;

    .line 32
    .line 33
    if-eq v1, p0, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v1, 0x0

    .line 37
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const/16 v1, 0x7d

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method
