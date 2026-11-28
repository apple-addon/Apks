.class public final synthetic Lr1/k;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lr1/l;Lr1/o;)Lr1/j;
    .locals 1
    .param p1    # Lr1/o;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lr1/o;->f()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Lr1/o;->e()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-interface {p0, v0, p1}, Lr1/l;->c(Ljava/lang/String;I)Lr1/j;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static b(Lr1/l;Lr1/o;)V
    .locals 1
    .param p1    # Lr1/o;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lr1/o;->f()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Lr1/o;->e()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-interface {p0, v0, p1}, Lr1/l;->e(Ljava/lang/String;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic c(Lr1/l;Lr1/o;)Lr1/j;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lr1/k;->a(Lr1/l;Lr1/o;)Lr1/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lr1/l;Lr1/o;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lr1/k;->b(Lr1/l;Lr1/o;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
