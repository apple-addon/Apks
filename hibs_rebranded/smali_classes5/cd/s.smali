.class public final Lcd/s;
.super Lcd/t;
.source "SourceFile"


# annotations
.annotation build Lac/b0;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Lcd/t<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final h:LRc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRc/q<",
            "TR;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljc/d;)V
    .locals 2
    .param p1    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljc/d<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljc/d;->getContext()Ljc/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcd/t;-><init>(Ljc/g;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LRc/q;

    .line 9
    .line 10
    invoke-static {p1}, Llc/b;->d(Ljc/d;)Ljc/d;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-direct {v0, p1, v1}, LRc/q;-><init>(Ljc/d;I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcd/s;->h:LRc/q;

    .line 19
    .line 20
    return-void
.end method

.method public static final synthetic t0(Lcd/s;)LRc/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcd/s;->h:LRc/q;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final u0(Ljava/lang/Throwable;)V
    .locals 2
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lac/b0;
    .end annotation

    .line 1
    iget-object v0, p0, Lcd/s;->h:LRc/q;

    .line 2
    .line 3
    sget-object v1, Lac/e0;->b:Lac/e0$a;

    .line 4
    .line 5
    invoke-static {p1}, Lac/f0;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lac/e0;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {v0, p1}, Ljc/d;->resumeWith(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final v0()Ljava/lang/Object;
    .locals 7
    .annotation build Lac/b0;
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Lcd/s;->h:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0}, LRc/q;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcd/s;->h:LRc/q;

    .line 10
    .line 11
    invoke-virtual {v0}, LRc/q;->A()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcd/l;->getContext()Ljc/g;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, LRc/U;->a(Ljc/g;)LRc/T;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    sget-object v3, LRc/V;->d:LRc/V;

    .line 25
    .line 26
    new-instance v4, Lcd/s$a;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-direct {v4, p0, v0}, Lcd/s$a;-><init>(Lcd/s;Ljc/d;)V

    .line 30
    .line 31
    .line 32
    const/4 v5, 0x1

    .line 33
    const/4 v6, 0x0

    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-static/range {v1 .. v6}, LRc/i;->e(LRc/T;Ljc/g;LRc/V;Lyc/p;ILjava/lang/Object;)LRc/M0;

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcd/s;->h:LRc/q;

    .line 39
    .line 40
    invoke-virtual {v0}, LRc/q;->A()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0
.end method
