.class public LC7/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/I;


# instance fields
.field public a:Lr7/y;

.field public b:Ljava/io/InputStream;

.field public c:Ls7/d;

.field public d:Z

.field public e:I

.field public f:Lr7/G;

.field public g:Ljava/lang/Runnable;

.field public h:Ls7/a;


# direct methods
.method public constructor <init>(Lr7/y;Ljava/io/InputStream;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LC7/c;->e:I

    .line 6
    .line 7
    new-instance v0, Lr7/G;

    .line 8
    .line 9
    invoke-direct {v0}, Lr7/G;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LC7/c;->f:Lr7/G;

    .line 13
    .line 14
    new-instance v0, LC7/c$b;

    .line 15
    .line 16
    invoke-direct {v0, p0}, LC7/c$b;-><init>(LC7/c;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LC7/c;->g:Ljava/lang/Runnable;

    .line 20
    .line 21
    iput-object p1, p0, LC7/c;->a:Lr7/y;

    .line 22
    .line 23
    iput-object p2, p0, LC7/c;->b:Ljava/io/InputStream;

    .line 24
    .line 25
    invoke-direct {p0}, LC7/c;->f()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public static synthetic e(LC7/c;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LC7/c;->l(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private f()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    iget-object v1, p0, LC7/c;->g:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private l(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LC7/c;->getServer()Lr7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LC7/c$a;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, LC7/c$a;-><init>(LC7/c;Ljava/lang/Exception;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public K()Ls7/d;
    .locals 1

    .line 1
    iget-object v0, p0, LC7/c;->c:Ls7/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public L(Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC7/c;->h:Ls7/a;

    .line 2
    .line 3
    return-void
.end method

.method public close()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LC7/c;->l(Ljava/lang/Exception;)V

    .line 3
    .line 4
    .line 5
    :try_start_0
    iget-object v0, p0, LC7/c;->b:Ljava/io/InputStream;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    :catch_0
    return-void
.end method

.method public getServer()Lr7/y;
    .locals 1

    .line 1
    iget-object v0, p0, LC7/c;->a:Lr7/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Ls7/a;
    .locals 1

    .line 1
    iget-object v0, p0, LC7/c;->h:Ls7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public isChunked()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public isPaused()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LC7/c;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public m(Ls7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC7/c;->c:Ls7/d;

    .line 2
    .line 3
    return-void
.end method

.method public pause()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LC7/c;->d:Z

    .line 3
    .line 4
    return-void
.end method

.method public resume()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LC7/c;->d:Z

    .line 3
    .line 4
    invoke-direct {p0}, LC7/c;->f()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public v()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
