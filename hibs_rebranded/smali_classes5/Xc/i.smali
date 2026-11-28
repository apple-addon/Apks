.class public final LXc/i;
.super LXc/h;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LXc/h<",
        "TT;TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(LWc/i;Ljc/g;ILTc/i;)V
    .locals 0
    .param p1    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # LTc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWc/i<",
            "+TT;>;",
            "Ljc/g;",
            "I",
            "LTc/i;",
            ")V"
        }
    .end annotation

    .line 5
    invoke-direct {p0, p1, p2, p3, p4}, LXc/h;-><init>(LWc/i;Ljc/g;ILTc/i;)V

    return-void
.end method

.method public synthetic constructor <init>(LWc/i;Ljc/g;ILTc/i;ILzc/w;)V
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    .line 2
    sget-object p2, Ljc/i;->a:Ljc/i;

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    const/4 p3, -0x3

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    .line 3
    sget-object p4, LTc/i;->a:LTc/i;

    .line 4
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, LXc/i;-><init>(LWc/i;Ljc/g;ILTc/i;)V

    return-void
.end method


# virtual methods
.method public j(Ljc/g;ILTc/i;)LXc/e;
    .locals 2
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
    new-instance v0, LXc/i;

    .line 2
    .line 3
    iget-object v1, p0, LXc/h;->d:LWc/i;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p2, p3}, LXc/i;-><init>(LWc/i;Ljc/g;ILTc/i;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public k()LWc/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LWc/i<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LXc/h;->d:LWc/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public t(LWc/j;Ljc/d;)Ljava/lang/Object;
    .locals 1
    .param p1    # LWc/j;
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
            "LWc/j<",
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
    iget-object v0, p0, LXc/h;->d:LWc/i;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    if-ne p1, p2, :cond_0

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 15
    .line 16
    return-object p1
.end method
