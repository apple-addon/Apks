.class public final LF0/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final synthetic a(LF0/c;Lyc/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<VM:",
            "Landroidx/lifecycle/Z;",
            ">(",
            "LF0/c;",
            "Lyc/l<",
            "-",
            "LF0/a;",
            "+TVM;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "initializer"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x4

    .line 12
    const-string v1, "VM"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lzc/L;->y(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-class v0, Landroidx/lifecycle/Z;

    .line 18
    .line 19
    invoke-static {v0}, Lzc/m0;->d(Ljava/lang/Class;)LJc/d;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0, p1}, LF0/c;->a(LJc/d;Lyc/l;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static final b(Lyc/l;)Landroidx/lifecycle/b0$b;
    .locals 1
    .param p0    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyc/l<",
            "-",
            "LF0/c;",
            "Lac/T0;",
            ">;)",
            "Landroidx/lifecycle/b0$b;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "builder"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LF0/c;

    .line 7
    .line 8
    invoke-direct {v0}, LF0/c;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, v0}, Lyc/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, LF0/c;->b()Landroidx/lifecycle/b0$b;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
