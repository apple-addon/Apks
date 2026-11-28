.class public final LXc/g;
.super LXc/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LXc/e<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final d:LWc/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWc/i<",
            "LWc/i<",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final e:I


# direct methods
.method public constructor <init>(LWc/i;ILjc/g;ILTc/i;)V
    .locals 0
    .param p1    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # LTc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWc/i<",
            "+",
            "LWc/i<",
            "+TT;>;>;I",
            "Ljc/g;",
            "I",
            "LTc/i;",
            ")V"
        }
    .end annotation

    .line 5
    invoke-direct {p0, p3, p4, p5}, LXc/e;-><init>(Ljc/g;ILTc/i;)V

    .line 6
    iput-object p1, p0, LXc/g;->d:LWc/i;

    .line 7
    iput p2, p0, LXc/g;->e:I

    return-void
.end method

.method public synthetic constructor <init>(LWc/i;ILjc/g;ILTc/i;ILzc/w;)V
    .locals 6

    .line 1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    .line 2
    sget-object p3, Ljc/i;->a:Ljc/i;

    :cond_0
    move-object v3, p3

    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    const/4 p4, -0x2

    const/4 v4, -0x2

    goto :goto_0

    :cond_1
    move v4, p4

    :goto_0
    and-int/lit8 p3, p6, 0x10

    if-eqz p3, :cond_2

    .line 3
    sget-object p5, LTc/i;->a:LTc/i;

    :cond_2
    move-object v5, p5

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    .line 4
    invoke-direct/range {v0 .. v5}, LXc/g;-><init>(LWc/i;ILjc/g;ILTc/i;)V

    return-void
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 2
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "concurrency="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, LXc/g;->e:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public h(LTc/D;Ljc/d;)Ljava/lang/Object;
    .locals 5
    .param p1    # LTc/D;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTc/D<",
            "-TT;>;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget v0, p0, LXc/g;->e:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {v0, v3, v1, v2}, Led/f;->b(IIILjava/lang/Object;)Led/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, LXc/y;

    .line 11
    .line 12
    invoke-direct {v1, p1}, LXc/y;-><init>(LTc/G;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p2}, Ljc/d;->getContext()Ljc/g;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget-object v3, LRc/M0;->B2:LRc/M0$b;

    .line 20
    .line 21
    invoke-interface {v2, v3}, Ljc/g;->g(Ljc/g$c;)Ljc/g$b;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, LRc/M0;

    .line 26
    .line 27
    iget-object v3, p0, LXc/g;->d:LWc/i;

    .line 28
    .line 29
    new-instance v4, LXc/g$a;

    .line 30
    .line 31
    invoke-direct {v4, v2, v0, p1, v1}, LXc/g$a;-><init>(LRc/M0;Led/d;LTc/D;LXc/y;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v3, v4, p2}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-ne p1, p2, :cond_0

    .line 43
    .line 44
    return-object p1

    .line 45
    :cond_0
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 46
    .line 47
    return-object p1
.end method

.method public j(Ljc/g;ILTc/i;)LXc/e;
    .locals 7
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # LTc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljc/g;",
            "I",
            "LTc/i;",
            ")",
            "LXc/e<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v6, LXc/g;

    .line 2
    .line 3
    iget-object v1, p0, LXc/g;->d:LWc/i;

    .line 4
    .line 5
    iget v2, p0, LXc/g;->e:I

    .line 6
    .line 7
    move-object v0, v6

    .line 8
    move-object v3, p1

    .line 9
    move v4, p2

    .line 10
    move-object v5, p3

    .line 11
    invoke-direct/range {v0 .. v5}, LXc/g;-><init>(LWc/i;ILjc/g;ILTc/i;)V

    .line 12
    .line 13
    .line 14
    return-object v6
.end method

.method public o(LRc/T;)LTc/F;
    .locals 3
    .param p1    # LRc/T;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/T;",
            ")",
            "LTc/F<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LXc/e;->a:Ljc/g;

    .line 2
    .line 3
    iget v1, p0, LXc/e;->b:I

    .line 4
    .line 5
    invoke-virtual {p0}, LXc/e;->l()Lyc/p;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {p1, v0, v1, v2}, LTc/B;->e(LRc/T;Ljc/g;ILyc/p;)LTc/F;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
