.class public final LWc/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWc/U;
.implements LWc/c;
.implements LXc/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LWc/U<",
        "TT;>;",
        "LWc/c<",
        "TT;>;",
        "LXc/r<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LRc/M0;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final synthetic b:LWc/U;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWc/U<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LWc/U;LRc/M0;)V
    .locals 0
    .param p1    # LWc/U;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # LRc/M0;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWc/U<",
            "+TT;>;",
            "LRc/M0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LWc/G;->a:LRc/M0;

    .line 5
    .line 6
    iput-object p1, p0, LWc/G;->b:LWc/U;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LWc/j;Ljc/d;)Ljava/lang/Object;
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
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LWc/G;->b:LWc/U;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LWc/I;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LWc/G;->b:LWc/U;

    .line 2
    .line 3
    invoke-interface {v0}, LWc/I;->b()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c(Ljc/g;ILTc/i;)LWc/i;
    .locals 0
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
            "LWc/i<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, LWc/W;->d(LWc/U;Ljc/g;ILTc/i;)LWc/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getValue()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LWc/G;->b:LWc/U;

    .line 2
    .line 3
    invoke-interface {v0}, LWc/U;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
