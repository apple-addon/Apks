.class public final LRc/w;
.super LRc/O0;
.source "SourceFile"

# interfaces
.implements LRc/v;


# instance fields
.field public final e:LRc/x;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/e;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LRc/x;)V
    .locals 0
    .param p1    # LRc/x;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, LRc/O0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRc/w;->e:LRc/x;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public W(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, LRc/w;->e:LRc/x;

    .line 2
    .line 3
    invoke-virtual {p0}, LRc/T0;->a0()LRc/U0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, LRc/x;->S0(LRc/e1;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public c(Ljava/lang/Throwable;)Z
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, LRc/T0;->a0()LRc/U0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LRc/U0;->h0(Ljava/lang/Throwable;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public getParent()LRc/M0;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-virtual {p0}, LRc/T0;->a0()LRc/U0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LRc/w;->W(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 7
    .line 8
    return-object p1
.end method
