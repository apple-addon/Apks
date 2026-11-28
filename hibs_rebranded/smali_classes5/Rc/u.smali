.class public final LRc/u;
.super LRc/O0;
.source "SourceFile"


# instance fields
.field public final e:LRc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRc/q<",
            "*>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/e;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LRc/q;)V
    .locals 0
    .param p1    # LRc/q;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/q<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LRc/O0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRc/u;->e:LRc/q;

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
    iget-object p1, p0, LRc/u;->e:LRc/q;

    .line 2
    .line 3
    invoke-virtual {p0}, LRc/T0;->a0()LRc/U0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, LRc/q;->y(LRc/M0;)Ljava/lang/Throwable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, LRc/q;->P(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LRc/u;->W(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 7
    .line 8
    return-object p1
.end method
