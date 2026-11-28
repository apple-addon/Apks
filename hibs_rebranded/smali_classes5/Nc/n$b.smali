.class public final LNc/n$b;
.super Lcc/a;
.source "SourceFile"

# interfaces
.implements LNc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LNc/n;-><init>(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcc/a<",
        "LNc/j;",
        ">;",
        "LNc/l;"
    }
.end annotation


# instance fields
.field public final synthetic a:LNc/n;


# direct methods
.method public constructor <init>(LNc/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LNc/n$b;->a:LNc/n;

    .line 2
    .line 3
    invoke-direct {p0}, Lcc/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge a(LNc/j;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcc/a;->contains(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final bridge contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, LNc/j;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return p1

    .line 10
    :cond_1
    :goto_0
    check-cast p1, LNc/j;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LNc/n$b;->a(LNc/j;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public get(I)LNc/j;
    .locals 3
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 3
    iget-object v0, p0, LNc/n$b;->a:LNc/n;

    invoke-static {v0}, LNc/n;->e(LNc/n;)Ljava/util/regex/MatchResult;

    move-result-object v0

    invoke-static {v0, p1}, LNc/p;->d(Ljava/util/regex/MatchResult;I)LIc/l;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, LIc/l;->n()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ltz v1, :cond_0

    .line 5
    new-instance v1, LNc/j;

    iget-object v2, p0, LNc/n$b;->a:LNc/n;

    invoke-static {v2}, LNc/n;->e(LNc/n;)Ljava/util/regex/MatchResult;

    move-result-object v2

    invoke-interface {v2, p1}, Ljava/util/regex/MatchResult;->group(I)Ljava/lang/String;

    move-result-object p1

    const-string v2, "matchResult.group(index)"

    invoke-static {p1, v2}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, p1, v0}, LNc/j;-><init>(Ljava/lang/String;LIc/l;)V

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return-object v1
.end method

.method public get(Ljava/lang/String;)LNc/j;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    const-string v0, "name"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lpc/m;->a:Lpc/l;

    iget-object v1, p0, LNc/n$b;->a:LNc/n;

    invoke-static {v1}, LNc/n;->e(LNc/n;)Ljava/util/regex/MatchResult;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lpc/l;->c(Ljava/util/regex/MatchResult;Ljava/lang/String;)LNc/j;

    move-result-object p1

    return-object p1
.end method

.method public getSize()I
    .locals 1

    .line 1
    iget-object v0, p0, LNc/n$b;->a:LNc/n;

    .line 2
    .line 3
    invoke-static {v0}, LNc/n;->e(LNc/n;)Ljava/util/regex/MatchResult;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/regex/MatchResult;->groupCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    return v0
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "LNc/j;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {p0}, Lcc/u;->F(Ljava/util/Collection;)LIc/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcc/u;->v1(Ljava/lang/Iterable;)LKc/m;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LNc/n$b$a;

    .line 10
    .line 11
    invoke-direct {v1, p0}, LNc/n$b$a;-><init>(LNc/n$b;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, LKc/p;->k1(LKc/m;Lyc/l;)LKc/m;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, LKc/m;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method
