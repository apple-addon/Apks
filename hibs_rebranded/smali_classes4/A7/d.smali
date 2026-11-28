.class public abstract LA7/d;
.super Lr7/P;
.source "SourceFile"

# interfaces
.implements LA7/c;
.implements Ls7/a;


# instance fields
.field public h:Ljava/lang/String;

.field public i:Lv7/B;

.field public j:Lr7/A;

.field public k:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public l:Ls7/a;

.field public m:Lr7/T$a;

.field public n:Ljava/lang/String;

.field public o:Lw7/a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lr7/P;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lv7/B;

    .line 5
    .line 6
    invoke-direct {v0}, Lv7/B;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LA7/d;->i:Lv7/B;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LA7/d;->k:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, LA7/d$a;

    .line 19
    .line 20
    invoke-direct {v0, p0}, LA7/d$a;-><init>(LA7/d;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LA7/d;->l:Ls7/a;

    .line 24
    .line 25
    new-instance v0, LA7/d$b;

    .line 26
    .line 27
    invoke-direct {v0, p0}, LA7/d$b;-><init>(LA7/d;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, LA7/d;->m:Lr7/T$a;

    .line 31
    .line 32
    return-void
.end method

.method public static synthetic O(LA7/d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LA7/d;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P(LA7/d;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, LA7/d;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic Q(LA7/d;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lr7/J;->N(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic R(LA7/d;)Lv7/B;
    .locals 0

    .line 1
    iget-object p0, p0, LA7/d;->i:Lv7/B;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic S(LA7/d;)Ls7/a;
    .locals 0

    .line 1
    iget-object p0, p0, LA7/d;->l:Ls7/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public K()Ls7/d;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/d;->j:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->K()Ls7/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public T()Ljava/util/HashMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA7/d;->k:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object v0
.end method

.method public U()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/d;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public V(Lv7/B;)Lw7/a;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public abstract W()V
.end method

.method public X()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "not http!"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Y(Lv7/B;)Lw7/a;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public get(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-interface {p0}, LA7/c;->d()Lv7/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lv7/G;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-virtual {p0}, LA7/d;->getBody()Lw7/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lw7/a;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    instance-of v1, v0, Lv7/G;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    check-cast v0, Lv7/G;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lv7/G;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    return-object p1
.end method

.method public getBody()Lw7/a;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/d;->o:Lw7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHeaders()Lv7/B;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/d;->i:Lv7/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMethod()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/d;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSocket()Lr7/A;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/d;->j:Lr7/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic getState()Ljava/util/Map;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA7/d;->T()Ljava/util/HashMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public isChunked()Z
    .locals 1

    .line 1
    iget-object v0, p0, LA7/d;->j:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->isChunked()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isPaused()Z
    .locals 1

    .line 1
    iget-object v0, p0, LA7/d;->j:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->isPaused()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public m(Ls7/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA7/d;->j:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lr7/I;->m(Ls7/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onCompleted(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lr7/J;->N(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public pause()V
    .locals 1

    .line 1
    iget-object v0, p0, LA7/d;->j:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->pause()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public resume()V
    .locals 1

    .line 1
    iget-object v0, p0, LA7/d;->j:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->resume()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSocket(Lr7/A;)V
    .locals 1

    .line 1
    iput-object p1, p0, LA7/d;->j:Lr7/A;

    .line 2
    .line 3
    new-instance p1, Lr7/T;

    .line 4
    .line 5
    invoke-direct {p1}, Lr7/T;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LA7/d;->j:Lr7/A;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lr7/I;->m(Ls7/d;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LA7/d;->m:Lr7/T$a;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lr7/T;->b(Lr7/T$a;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LA7/d;->j:Lr7/A;

    .line 19
    .line 20
    new-instance v0, Ls7/a$a;

    .line 21
    .line 22
    invoke-direct {v0}, Ls7/a$a;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-interface {p1, v0}, Lr7/I;->L(Ls7/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LA7/d;->i:Lv7/B;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v1, p0, LA7/d;->h:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lv7/B;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method
