.class public final LTc/z;
.super LTc/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "LTc/a<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public e:Ljc/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljc/g;LTc/l;Lyc/p;)V
    .locals 1
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # LTc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljc/g;",
            "LTc/l<",
            "TE;>;",
            "Lyc/p<",
            "-",
            "LTc/c<",
            "TE;>;-",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, LTc/a;-><init>(Ljc/g;LTc/l;Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {p3, p0, p0}, Llc/b;->c(Lyc/p;Ljava/lang/Object;Ljc/d;)Ljc/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LTc/z;->e:Ljc/d;

    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic F1(LTc/z;Lcd/m;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LTc/z;->J1(Lcd/m;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H1()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public E(Ljava/lang/Throwable;)Z
    .locals 0
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, LTc/m;->E(Ljava/lang/Throwable;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, LRc/U0;->start()Z

    .line 6
    .line 7
    .line 8
    return p1
.end method

.method public final J1(Lcd/m;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcd/m<",
            "*>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LTc/z;->f1()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, LTc/m;->h()Lcd/i;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Lcd/k;->a()Lyc/q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p0, p1, p2}, Lyc/q;->N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public b(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
    .locals 0
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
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
    invoke-virtual {p0}, LRc/U0;->start()Z

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1, p2}, LTc/m;->b(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    if-ne p1, p2, :cond_0

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 16
    .line 17
    return-object p1
.end method

.method public f1()V
    .locals 1

    .line 1
    iget-object v0, p0, LTc/z;->e:Ljc/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lad/a;->c(Ljc/d;Ljc/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public h()Lcd/i;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcd/i<",
            "TE;",
            "LTc/G<",
            "TE;>;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v7, Lcd/j;

    .line 2
    .line 3
    sget-object v0, LTc/z$a;->j:LTc/z$a;

    .line 4
    .line 5
    const-string v1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'select\')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \'param\')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lzc/L;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    invoke-static {v0, v1}, Lzc/v0;->q(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    move-object v2, v0

    .line 16
    check-cast v2, Lyc/q;

    .line 17
    .line 18
    invoke-super {p0}, LTc/m;->h()Lcd/i;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Lcd/k;->c()Lyc/q;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const/16 v5, 0x8

    .line 27
    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    move-object v0, v7

    .line 31
    move-object v1, p0

    .line 32
    invoke-direct/range {v0 .. v6}, Lcd/j;-><init>(Ljava/lang/Object;Lyc/q;Lyc/q;Lyc/q;ILzc/w;)V

    .line 33
    .line 34
    .line 35
    return-object v7
.end method

.method public offer(Ljava/lang/Object;)Z
    .locals 0
    .annotation runtime Lac/k;
        level = .enum Lac/m;->b:Lac/m;
        message = "Deprecated in the favour of \'trySend\' method"
        replaceWith = .subannotation Lac/c0;
            expression = "trySend(element).isSuccess"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LRc/U0;->start()Z

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, LTc/m;->offer(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public q(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-virtual {p0}, LRc/U0;->start()Z

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, LTc/m;->q(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method
