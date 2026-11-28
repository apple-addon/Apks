.class public abstract LY3/d;
.super LY3/M;
.source "SourceFile"

# interfaces
.implements LW3/j;
.implements LW3/p;
.implements LQ3/e;
.implements LR3/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/M<",
        "Ljava/lang/Object;",
        ">;",
        "LW3/j;",
        "LW3/p;",
        "LQ3/e;",
        "LR3/c;"
    }
.end annotation


# static fields
.field public static final k:LG3/y;

.field public static final l:[LW3/d;


# instance fields
.field public final c:LG3/j;

.field public final d:[LW3/d;

.field public final e:[LW3/d;

.field public final f:LW3/a;

.field public final g:Ljava/lang/Object;

.field public final h:LO3/h;

.field public final i:LX3/i;

.field public final j:Lv3/n$c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LG3/y;

    .line 2
    .line 3
    const-string v1, "#object-ref"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LG3/y;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LY3/d;->k:LG3/y;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    new-array v0, v0, [LW3/d;

    .line 12
    .line 13
    sput-object v0, LY3/d;->l:[LW3/d;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(LG3/j;LW3/f;[LW3/d;[LW3/d;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LY3/M;-><init>(LG3/j;)V

    .line 2
    iput-object p1, p0, LY3/d;->c:LG3/j;

    .line 3
    iput-object p3, p0, LY3/d;->d:[LW3/d;

    .line 4
    iput-object p4, p0, LY3/d;->e:[LW3/d;

    const/4 p1, 0x0

    if-nez p2, :cond_0

    .line 5
    iput-object p1, p0, LY3/d;->h:LO3/h;

    .line 6
    iput-object p1, p0, LY3/d;->f:LW3/a;

    .line 7
    iput-object p1, p0, LY3/d;->g:Ljava/lang/Object;

    .line 8
    iput-object p1, p0, LY3/d;->i:LX3/i;

    .line 9
    iput-object p1, p0, LY3/d;->j:Lv3/n$c;

    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p2}, LW3/f;->j()LO3/h;

    move-result-object p3

    iput-object p3, p0, LY3/d;->h:LO3/h;

    .line 11
    invoke-virtual {p2}, LW3/f;->c()LW3/a;

    move-result-object p3

    iput-object p3, p0, LY3/d;->f:LW3/a;

    .line 12
    invoke-virtual {p2}, LW3/f;->f()Ljava/lang/Object;

    move-result-object p3

    iput-object p3, p0, LY3/d;->g:Ljava/lang/Object;

    .line 13
    invoke-virtual {p2}, LW3/f;->h()LX3/i;

    move-result-object p3

    iput-object p3, p0, LY3/d;->i:LX3/i;

    .line 14
    invoke-virtual {p2}, LW3/f;->d()LG3/c;

    move-result-object p2

    invoke-virtual {p2, p1}, LG3/c;->l(Lv3/n$d;)Lv3/n$d;

    move-result-object p2

    if-nez p2, :cond_1

    goto :goto_0

    .line 15
    :cond_1
    invoke-virtual {p2}, Lv3/n$d;->m()Lv3/n$c;

    move-result-object p1

    :goto_0
    iput-object p1, p0, LY3/d;->j:Lv3/n$c;

    :goto_1
    return-void
.end method

.method public constructor <init>(LY3/d;)V
    .locals 2

    .line 54
    iget-object v0, p1, LY3/d;->d:[LW3/d;

    iget-object v1, p1, LY3/d;->e:[LW3/d;

    invoke-direct {p0, p1, v0, v1}, LY3/d;-><init>(LY3/d;[LW3/d;[LW3/d;)V

    return-void
.end method

.method public constructor <init>(LY3/d;LX3/i;)V
    .locals 1

    .line 25
    iget-object v0, p1, LY3/d;->g:Ljava/lang/Object;

    invoke-direct {p0, p1, p2, v0}, LY3/d;-><init>(LY3/d;LX3/i;Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(LY3/d;LX3/i;Ljava/lang/Object;)V
    .locals 1

    .line 26
    iget-object v0, p1, LY3/M;->a:Ljava/lang/Class;

    invoke-direct {p0, v0}, LY3/M;-><init>(Ljava/lang/Class;)V

    .line 27
    iget-object v0, p1, LY3/d;->c:LG3/j;

    iput-object v0, p0, LY3/d;->c:LG3/j;

    .line 28
    iget-object v0, p1, LY3/d;->d:[LW3/d;

    iput-object v0, p0, LY3/d;->d:[LW3/d;

    .line 29
    iget-object v0, p1, LY3/d;->e:[LW3/d;

    iput-object v0, p0, LY3/d;->e:[LW3/d;

    .line 30
    iget-object v0, p1, LY3/d;->h:LO3/h;

    iput-object v0, p0, LY3/d;->h:LO3/h;

    .line 31
    iget-object v0, p1, LY3/d;->f:LW3/a;

    iput-object v0, p0, LY3/d;->f:LW3/a;

    .line 32
    iput-object p2, p0, LY3/d;->i:LX3/i;

    .line 33
    iput-object p3, p0, LY3/d;->g:Ljava/lang/Object;

    .line 34
    iget-object p1, p1, LY3/d;->j:Lv3/n$c;

    iput-object p1, p0, LY3/d;->j:Lv3/n$c;

    return-void
.end method

.method public constructor <init>(LY3/d;La4/s;)V
    .locals 2

    .line 55
    iget-object v0, p1, LY3/d;->d:[LW3/d;

    invoke-static {v0, p2}, LY3/d;->G([LW3/d;La4/s;)[LW3/d;

    move-result-object v0

    iget-object v1, p1, LY3/d;->e:[LW3/d;

    invoke-static {v1, p2}, LY3/d;->G([LW3/d;La4/s;)[LW3/d;

    move-result-object p2

    invoke-direct {p0, p1, v0, p2}, LY3/d;-><init>(LY3/d;[LW3/d;[LW3/d;)V

    return-void
.end method

.method public constructor <init>(LY3/d;Ljava/util/Set;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY3/d;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 36
    iget-object v0, p1, LY3/M;->a:Ljava/lang/Class;

    invoke-direct {p0, v0}, LY3/M;-><init>(Ljava/lang/Class;)V

    .line 37
    iget-object v0, p1, LY3/d;->c:LG3/j;

    iput-object v0, p0, LY3/d;->c:LG3/j;

    .line 38
    iget-object v0, p1, LY3/d;->d:[LW3/d;

    .line 39
    iget-object v1, p1, LY3/d;->e:[LW3/d;

    .line 40
    array-length v2, v0

    .line 41
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v4, 0x0

    if-nez v1, :cond_0

    move-object v5, v4

    goto :goto_0

    .line 42
    :cond_0
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5, v2}, Ljava/util/ArrayList;-><init>(I)V

    :goto_0
    const/4 v6, 0x0

    :goto_1
    if-ge v6, v2, :cond_3

    .line 43
    aget-object v7, v0, v6

    if-eqz p2, :cond_1

    .line 44
    invoke-virtual {v7}, LW3/d;->getName()Ljava/lang/String;

    move-result-object v8

    invoke-interface {p2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1

    goto :goto_2

    .line 45
    :cond_1
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz v1, :cond_2

    .line 46
    aget-object v7, v1, v6

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    .line 47
    :cond_3
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result p2

    new-array p2, p2, [LW3/d;

    invoke-virtual {v3, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [LW3/d;

    iput-object p2, p0, LY3/d;->d:[LW3/d;

    if-nez v5, :cond_4

    goto :goto_3

    .line 48
    :cond_4
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result p2

    new-array p2, p2, [LW3/d;

    invoke-virtual {v5, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    move-object v4, p2

    check-cast v4, [LW3/d;

    :goto_3
    iput-object v4, p0, LY3/d;->e:[LW3/d;

    .line 49
    iget-object p2, p1, LY3/d;->h:LO3/h;

    iput-object p2, p0, LY3/d;->h:LO3/h;

    .line 50
    iget-object p2, p1, LY3/d;->f:LW3/a;

    iput-object p2, p0, LY3/d;->f:LW3/a;

    .line 51
    iget-object p2, p1, LY3/d;->i:LX3/i;

    iput-object p2, p0, LY3/d;->i:LX3/i;

    .line 52
    iget-object p2, p1, LY3/d;->g:Ljava/lang/Object;

    iput-object p2, p0, LY3/d;->g:Ljava/lang/Object;

    .line 53
    iget-object p1, p1, LY3/d;->j:Lv3/n$c;

    iput-object p1, p0, LY3/d;->j:Lv3/n$c;

    return-void
.end method

.method public constructor <init>(LY3/d;[LW3/d;[LW3/d;)V
    .locals 1

    .line 16
    iget-object v0, p1, LY3/M;->a:Ljava/lang/Class;

    invoke-direct {p0, v0}, LY3/M;-><init>(Ljava/lang/Class;)V

    .line 17
    iget-object v0, p1, LY3/d;->c:LG3/j;

    iput-object v0, p0, LY3/d;->c:LG3/j;

    .line 18
    iput-object p2, p0, LY3/d;->d:[LW3/d;

    .line 19
    iput-object p3, p0, LY3/d;->e:[LW3/d;

    .line 20
    iget-object p2, p1, LY3/d;->h:LO3/h;

    iput-object p2, p0, LY3/d;->h:LO3/h;

    .line 21
    iget-object p2, p1, LY3/d;->f:LW3/a;

    iput-object p2, p0, LY3/d;->f:LW3/a;

    .line 22
    iget-object p2, p1, LY3/d;->i:LX3/i;

    iput-object p2, p0, LY3/d;->i:LX3/i;

    .line 23
    iget-object p2, p1, LY3/d;->g:Ljava/lang/Object;

    iput-object p2, p0, LY3/d;->g:Ljava/lang/Object;

    .line 24
    iget-object p1, p1, LY3/d;->j:Lv3/n$c;

    iput-object p1, p0, LY3/d;->j:Lv3/n$c;

    return-void
.end method

.method public constructor <init>(LY3/d;[Ljava/lang/String;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 35
    invoke-static {p2}, La4/c;->a([Ljava/lang/Object;)Ljava/util/HashSet;

    move-result-object p2

    invoke-direct {p0, p1, p2}, LY3/d;-><init>(LY3/d;Ljava/util/Set;)V

    return-void
.end method

.method public static final G([LW3/d;La4/s;)[LW3/d;
    .locals 4

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    sget-object v0, La4/s;->a:La4/s;

    .line 9
    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    array-length v0, p0

    .line 14
    new-array v1, v0, [LW3/d;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    :goto_0
    if-ge v2, v0, :cond_2

    .line 18
    .line 19
    aget-object v3, p0, v2

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {v3, p1}, LW3/d;->N(La4/s;)LW3/d;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    aput-object v3, v1, v2

    .line 28
    .line 29
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    return-object v1

    .line 33
    :cond_3
    :goto_1
    return-object p0
.end method


# virtual methods
.method public A(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;LX3/u;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/d;->i:LX3/i;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    invoke-virtual {p0, p4, p1, v1}, LY3/d;->D(LS3/h;Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p4, p2, v1}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p5, p2, p3, v0}, LX3/u;->b(Lcom/fasterxml/jackson/core/i;LG3/E;LX3/i;)V

    .line 13
    .line 14
    .line 15
    iget-object p5, p0, LY3/d;->g:Ljava/lang/Object;

    .line 16
    .line 17
    if-eqz p5, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2, p3}, LY3/d;->I(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LY3/d;->H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    invoke-virtual {p4, p2, v1}, LS3/h;->v(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final B(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/d;->i:LX3/i;

    .line 2
    .line 3
    iget-object v1, v0, LX3/i;->c:Lv3/L;

    .line 4
    .line 5
    invoke-virtual {p3, p1, v1}, LG3/E;->Y(Ljava/lang/Object;Lv3/L;)LX3/u;

    .line 6
    .line 7
    .line 8
    move-result-object v7

    .line 9
    invoke-virtual {v7, p2, p3, v0}, LX3/u;->c(Lcom/fasterxml/jackson/core/i;LG3/E;LX3/i;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v7, p1}, LX3/u;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-boolean v2, v0, LX3/i;->e:Z

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    iget-object p1, v0, LX3/i;->d:LG3/o;

    .line 25
    .line 26
    invoke-virtual {p1, v1, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    move-object v2, p0

    .line 31
    move-object v3, p1

    .line 32
    move-object v4, p2

    .line 33
    move-object v5, p3

    .line 34
    move-object v6, p4

    .line 35
    invoke-virtual/range {v2 .. v7}, LY3/d;->A(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;LX3/u;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final C(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/d;->i:LX3/i;

    .line 2
    .line 3
    iget-object v1, v0, LX3/i;->c:Lv3/L;

    .line 4
    .line 5
    invoke-virtual {p3, p1, v1}, LG3/E;->Y(Ljava/lang/Object;Lv3/L;)LX3/u;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p2, p3, v0}, LX3/u;->c(Lcom/fasterxml/jackson/core/i;LG3/E;LX3/i;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v1, p1}, LX3/u;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget-boolean v3, v0, LX3/i;->e:Z

    .line 21
    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    iget-object p1, v0, LX3/i;->d:LG3/o;

    .line 25
    .line 26
    invoke-virtual {p1, v2, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    if-eqz p4, :cond_2

    .line 31
    .line 32
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->X3(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    invoke-virtual {v1, p2, p3, v0}, LX3/u;->b(Lcom/fasterxml/jackson/core/i;LG3/E;LX3/i;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, LY3/d;->g:Ljava/lang/Object;

    .line 39
    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0, p1, p2, p3}, LY3/d;->I(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    invoke-virtual {p0, p1, p2, p3}, LY3/d;->H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    if-eqz p4, :cond_4

    .line 50
    .line 51
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->i3()V

    .line 52
    .line 53
    .line 54
    :cond_4
    return-void
.end method

.method public final D(LS3/h;Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;
    .locals 1

    .line 1
    iget-object v0, p0, LY3/d;->h:LO3/h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, p2, p3}, LS3/h;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {v0, p2}, LO3/h;->s(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    const-string v0, ""

    .line 17
    .line 18
    :cond_1
    invoke-virtual {p1, p2, p3, v0}, LS3/h;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;Ljava/lang/Object;)LE3/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public abstract E()LY3/d;
.end method

.method public F(LG3/E;LW3/d;)LG3/o;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LW3/d;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/E;->o()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p2}, LW3/d;->e()LO3/h;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, v2}, LG3/b;->d0(LO3/a;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p2}, LW3/d;->e()LO3/h;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {p1, v2, v0}, LG3/e;->m(LO3/a;Ljava/lang/Object;)La4/j;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p1}, LG3/E;->u()LZ3/n;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {v0, v2}, La4/j;->a(LZ3/n;)LG3/j;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2}, LG3/j;->X()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {p1, v2, p2}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :goto_0
    new-instance p1, LY3/H;

    .line 48
    .line 49
    invoke-direct {p1, v0, v2, v1}, LY3/H;-><init>(La4/j;LG3/j;LG3/o;)V

    .line 50
    .line 51
    .line 52
    return-object p1

    .line 53
    :cond_1
    return-object v1
.end method

.method public H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "[anySetter]"

    .line 2
    .line 3
    iget-object v1, p0, LY3/d;->e:[LW3/d;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p3}, LG3/E;->n()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, LY3/d;->e:[LW3/d;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v1, p0, LY3/d;->d:[LW3/d;

    .line 17
    .line 18
    :goto_0
    const/4 v2, 0x0

    .line 19
    :try_start_0
    array-length v3, v1

    .line 20
    :goto_1
    if-ge v2, v3, :cond_2

    .line 21
    .line 22
    aget-object v4, v1, v2

    .line 23
    .line 24
    if-eqz v4, :cond_1

    .line 25
    .line 26
    invoke-virtual {v4, p1, p2, p3}, LW3/d;->n(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 27
    .line 28
    .line 29
    goto :goto_2

    .line 30
    :catch_0
    move-exception p3

    .line 31
    goto :goto_3

    .line 32
    :catch_1
    move-exception p2

    .line 33
    goto :goto_5

    .line 34
    :cond_1
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    iget-object v3, p0, LY3/d;->f:LW3/a;

    .line 38
    .line 39
    if-eqz v3, :cond_5

    .line 40
    .line 41
    invoke-virtual {v3, p1, p2, p3}, LW3/a;->c(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/StackOverflowError; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_7

    .line 45
    :goto_3
    new-instance v3, LG3/l;

    .line 46
    .line 47
    const-string v4, "Infinite recursion (StackOverflowError)"

    .line 48
    .line 49
    invoke-direct {v3, p2, v4, p3}, LG3/l;-><init>(Ljava/io/Closeable;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    array-length p2, v1

    .line 53
    if-ne v2, p2, :cond_3

    .line 54
    .line 55
    goto :goto_4

    .line 56
    :cond_3
    aget-object p2, v1, v2

    .line 57
    .line 58
    invoke-virtual {p2}, LW3/d;->getName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    :goto_4
    new-instance p2, LG3/l$a;

    .line 63
    .line 64
    invoke-direct {p2, p1, v0}, LG3/l$a;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3, p2}, LG3/l;->t(LG3/l$a;)V

    .line 68
    .line 69
    .line 70
    throw v3

    .line 71
    :goto_5
    array-length v3, v1

    .line 72
    if-ne v2, v3, :cond_4

    .line 73
    .line 74
    goto :goto_6

    .line 75
    :cond_4
    aget-object v0, v1, v2

    .line 76
    .line 77
    invoke-virtual {v0}, LW3/d;->getName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    :goto_6
    invoke-virtual {p0, p3, p2, p1, v0}, LY3/M;->y(LG3/E;Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :cond_5
    :goto_7
    return-void
.end method

.method public I(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/h;
        }
    .end annotation

    .line 1
    const-string v0, "[anySetter]"

    .line 2
    .line 3
    iget-object v1, p0, LY3/d;->e:[LW3/d;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p3}, LG3/E;->n()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, LY3/d;->e:[LW3/d;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v1, p0, LY3/d;->d:[LW3/d;

    .line 17
    .line 18
    :goto_0
    iget-object v2, p0, LY3/d;->g:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-virtual {p0, p3, v2, p1}, LY3/M;->o(LG3/E;Ljava/lang/Object;Ljava/lang/Object;)LW3/n;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2, p3}, LY3/d;->H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    const/4 v3, 0x0

    .line 31
    :try_start_0
    array-length v4, v1

    .line 32
    :goto_1
    if-ge v3, v4, :cond_3

    .line 33
    .line 34
    aget-object v5, v1, v3

    .line 35
    .line 36
    if-eqz v5, :cond_2

    .line 37
    .line 38
    invoke-interface {v2, p1, p2, p3, v5}, LW3/n;->a(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LW3/o;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :catch_0
    move-exception p3

    .line 43
    goto :goto_3

    .line 44
    :catch_1
    move-exception p2

    .line 45
    goto :goto_5

    .line 46
    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    iget-object v4, p0, LY3/d;->f:LW3/a;

    .line 50
    .line 51
    if-eqz v4, :cond_6

    .line 52
    .line 53
    invoke-virtual {v4, p1, p2, p3, v2}, LW3/a;->b(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LW3/n;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/StackOverflowError; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    goto :goto_7

    .line 57
    :goto_3
    new-instance v2, LG3/l;

    .line 58
    .line 59
    const-string v4, "Infinite recursion (StackOverflowError)"

    .line 60
    .line 61
    invoke-direct {v2, p2, v4, p3}, LG3/l;-><init>(Ljava/io/Closeable;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    array-length p2, v1

    .line 65
    if-ne v3, p2, :cond_4

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    aget-object p2, v1, v3

    .line 69
    .line 70
    invoke-virtual {p2}, LW3/d;->getName()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    :goto_4
    new-instance p2, LG3/l$a;

    .line 75
    .line 76
    invoke-direct {p2, p1, v0}, LG3/l$a;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, p2}, LG3/l;->t(LG3/l$a;)V

    .line 80
    .line 81
    .line 82
    throw v2

    .line 83
    :goto_5
    array-length v2, v1

    .line 84
    if-ne v3, v2, :cond_5

    .line 85
    .line 86
    goto :goto_6

    .line 87
    :cond_5
    aget-object v0, v1, v3

    .line 88
    .line 89
    invoke-virtual {v0}, LW3/d;->getName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :goto_6
    invoke-virtual {p0, p3, p2, p1, v0}, LY3/M;->y(LG3/E;Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :cond_6
    :goto_7
    return-void
.end method

.method public abstract K(Ljava/lang/Object;)LY3/d;
.end method

.method public abstract L(Ljava/util/Set;)LY3/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "LY3/d;"
        }
    .end annotation
.end method

.method public M([Ljava/lang/String;)LY3/d;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p1}, La4/c;->a([Ljava/lang/Object;)Ljava/util/HashSet;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LY3/d;->L(Ljava/util/Set;)LY3/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public abstract N(LX3/i;)LY3/d;
.end method

.method public a(LG3/E;Ljava/lang/reflect/Type;)LG3/m;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-string p2, "object"

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, p2, v0}, LY3/M;->h(Ljava/lang/String;Z)LV3/v;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    iget-object v0, p0, LY3/M;->a:Ljava/lang/Class;

    .line 9
    .line 10
    const-class v1, LR3/b;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, LR3/b;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, LR3/b;->id()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-lez v1, :cond_0

    .line 31
    .line 32
    const-string v1, "id"

    .line 33
    .line 34
    invoke-virtual {p2, v1, v0}, LV3/v;->X1(Ljava/lang/String;Ljava/lang/String;)LV3/v;

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-virtual {p2}, LV3/f;->L()LV3/v;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, LY3/d;->g:Ljava/lang/Object;

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0, p1, v1, v2}, LY3/M;->o(LG3/E;Ljava/lang/Object;Ljava/lang/Object;)LW3/n;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    :cond_1
    const/4 v1, 0x0

    .line 51
    :goto_0
    iget-object v3, p0, LY3/d;->d:[LW3/d;

    .line 52
    .line 53
    array-length v4, v3

    .line 54
    if-ge v1, v4, :cond_3

    .line 55
    .line 56
    aget-object v3, v3, v1

    .line 57
    .line 58
    if-nez v2, :cond_2

    .line 59
    .line 60
    invoke-virtual {v3, v0, p1}, LW3/d;->k(LV3/v;LG3/E;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    invoke-interface {v2, v3, v0, p1}, LW3/n;->d(LW3/o;LV3/v;LG3/E;)V

    .line 65
    .line 66
    .line 67
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    const-string p1, "properties"

    .line 71
    .line 72
    invoke-virtual {p2, p1, v0}, LV3/v;->q2(Ljava/lang/String;LG3/m;)LG3/m;

    .line 73
    .line 74
    .line 75
    return-object p2
.end method

.method public acceptJsonFormatVisitor(LQ3/g;LG3/j;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-interface {p1, p2}, LQ3/g;->s(LG3/j;)LQ3/l;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    if-nez p2, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    invoke-interface {p1}, LQ3/f;->b()LG3/E;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, LY3/d;->g:Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-interface {p1}, LQ3/f;->b()LG3/E;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-object v1, p0, LY3/d;->g:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-virtual {p0, p1, v1, v3}, LY3/M;->o(LG3/E;Ljava/lang/Object;Ljava/lang/Object;)LW3/n;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v1, p0, LY3/d;->d:[LW3/d;

    .line 32
    .line 33
    array-length v1, v1

    .line 34
    :goto_0
    if-ge v2, v1, :cond_7

    .line 35
    .line 36
    iget-object v3, p0, LY3/d;->d:[LW3/d;

    .line 37
    .line 38
    aget-object v3, v3, v2

    .line 39
    .line 40
    invoke-interface {p1, v3, p2, v0}, LW3/n;->f(LW3/o;LQ3/l;LG3/E;)V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    iget-object p1, p0, LY3/d;->e:[LW3/d;

    .line 47
    .line 48
    if-eqz p1, :cond_4

    .line 49
    .line 50
    if-nez v0, :cond_3

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    invoke-virtual {v0}, LG3/E;->n()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    :cond_4
    :goto_1
    if-eqz v3, :cond_5

    .line 58
    .line 59
    iget-object p1, p0, LY3/d;->e:[LW3/d;

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_5
    iget-object p1, p0, LY3/d;->d:[LW3/d;

    .line 63
    .line 64
    :goto_2
    array-length v1, p1

    .line 65
    :goto_3
    if-ge v2, v1, :cond_7

    .line 66
    .line 67
    aget-object v3, p1, v2

    .line 68
    .line 69
    if-eqz v3, :cond_6

    .line 70
    .line 71
    invoke-virtual {v3, p2, v0}, LW3/d;->h(LQ3/l;LG3/E;)V

    .line 72
    .line 73
    .line 74
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_7
    return-void
.end method

.method public c(LG3/E;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/d;->e:[LW3/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    array-length v0, v0

    .line 9
    :goto_0
    iget-object v2, p0, LY3/d;->d:[LW3/d;

    .line 10
    .line 11
    array-length v2, v2

    .line 12
    :goto_1
    if-ge v1, v2, :cond_9

    .line 13
    .line 14
    iget-object v3, p0, LY3/d;->d:[LW3/d;

    .line 15
    .line 16
    aget-object v3, v3, v1

    .line 17
    .line 18
    invoke-virtual {v3}, LW3/d;->R()Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-nez v4, :cond_1

    .line 23
    .line 24
    invoke-virtual {v3}, LW3/d;->I()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-nez v4, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1, v3}, LG3/E;->X(LG3/d;)LG3/o;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    invoke-virtual {v3, v4}, LW3/d;->u(LG3/o;)V

    .line 37
    .line 38
    .line 39
    if-ge v1, v0, :cond_1

    .line 40
    .line 41
    iget-object v5, p0, LY3/d;->e:[LW3/d;

    .line 42
    .line 43
    aget-object v5, v5, v1

    .line 44
    .line 45
    if-eqz v5, :cond_1

    .line 46
    .line 47
    invoke-virtual {v5, v4}, LW3/d;->u(LG3/o;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    invoke-virtual {v3}, LW3/d;->K()Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-eqz v4, :cond_2

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_2
    invoke-virtual {p0, p1, v3}, LY3/d;->F(LG3/E;LW3/d;)LG3/o;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    if-nez v4, :cond_6

    .line 62
    .line 63
    invoke-virtual {v3}, LW3/d;->D()LG3/j;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    if-nez v4, :cond_4

    .line 68
    .line 69
    invoke-virtual {v3}, LW3/d;->getType()LG3/j;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-virtual {v4}, LG3/j;->s()Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-nez v5, :cond_4

    .line 78
    .line 79
    invoke-virtual {v4}, LG3/j;->q()Z

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-nez v5, :cond_3

    .line 84
    .line 85
    invoke-virtual {v4}, LG3/j;->b()I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-lez v5, :cond_8

    .line 90
    .line 91
    :cond_3
    invoke-virtual {v3, v4}, LW3/d;->P(LG3/j;)V

    .line 92
    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_4
    invoke-virtual {p1, v4, v3}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    invoke-virtual {v4}, LG3/j;->q()Z

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    if-eqz v6, :cond_5

    .line 104
    .line 105
    invoke-virtual {v4}, LG3/j;->G()LG3/j;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-virtual {v4}, LG3/j;->S()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    check-cast v4, LS3/h;

    .line 114
    .line 115
    if-eqz v4, :cond_5

    .line 116
    .line 117
    instance-of v6, v5, LW3/i;

    .line 118
    .line 119
    if-eqz v6, :cond_5

    .line 120
    .line 121
    check-cast v5, LW3/i;

    .line 122
    .line 123
    invoke-virtual {v5, v4}, LW3/i;->E(LS3/h;)LW3/i;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    goto :goto_2

    .line 128
    :cond_5
    move-object v4, v5

    .line 129
    :cond_6
    :goto_2
    if-ge v1, v0, :cond_7

    .line 130
    .line 131
    iget-object v5, p0, LY3/d;->e:[LW3/d;

    .line 132
    .line 133
    aget-object v5, v5, v1

    .line 134
    .line 135
    if-eqz v5, :cond_7

    .line 136
    .line 137
    invoke-virtual {v5, v4}, LW3/d;->v(LG3/o;)V

    .line 138
    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_7
    invoke-virtual {v3, v4}, LW3/d;->v(LG3/o;)V

    .line 142
    .line 143
    .line 144
    :cond_8
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 145
    .line 146
    goto/16 :goto_1

    .line 147
    .line 148
    :cond_9
    iget-object v0, p0, LY3/d;->f:LW3/a;

    .line 149
    .line 150
    if-eqz v0, :cond_a

    .line 151
    .line 152
    invoke-virtual {v0, p1}, LW3/a;->d(LG3/E;)V

    .line 153
    .line 154
    .line 155
    :cond_a
    return-void
.end method

.method public d(LG3/E;LG3/d;)LG3/o;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x1

    .line 10
    invoke-virtual/range {p1 .. p1}, LG3/E;->o()LG3/b;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    const/4 v6, 0x0

    .line 15
    if-eqz v9, :cond_1

    .line 16
    .line 17
    if-nez v5, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-interface/range {p2 .. p2}, LG3/d;->e()LO3/h;

    .line 21
    .line 22
    .line 23
    move-result-object v7

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    move-object v7, v6

    .line 26
    :goto_1
    invoke-virtual/range {p1 .. p1}, LG3/E;->j0()LG3/C;

    .line 27
    .line 28
    .line 29
    move-result-object v8

    .line 30
    invoke-virtual/range {p0 .. p0}, LY3/M;->handledType()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object v10

    .line 34
    invoke-virtual {v0, v1, v9, v10}, LY3/M;->m(LG3/E;LG3/d;Ljava/lang/Class;)Lv3/n$d;

    .line 35
    .line 36
    .line 37
    move-result-object v10

    .line 38
    if-eqz v10, :cond_5

    .line 39
    .line 40
    invoke-virtual {v10}, Lv3/n$d;->r()Z

    .line 41
    .line 42
    .line 43
    move-result v11

    .line 44
    if-eqz v11, :cond_5

    .line 45
    .line 46
    invoke-virtual {v10}, Lv3/n$d;->m()Lv3/n$c;

    .line 47
    .line 48
    .line 49
    move-result-object v11

    .line 50
    sget-object v12, Lv3/n$c;->a:Lv3/n$c;

    .line 51
    .line 52
    if-eq v11, v12, :cond_6

    .line 53
    .line 54
    iget-object v12, v0, LY3/d;->j:Lv3/n$c;

    .line 55
    .line 56
    if-eq v11, v12, :cond_6

    .line 57
    .line 58
    iget-object v12, v0, LY3/M;->a:Ljava/lang/Class;

    .line 59
    .line 60
    invoke-static {v12}, La4/h;->V(Ljava/lang/Class;)Z

    .line 61
    .line 62
    .line 63
    move-result v12

    .line 64
    if-eqz v12, :cond_3

    .line 65
    .line 66
    sget-object v12, LY3/d$a;->a:[I

    .line 67
    .line 68
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    .line 69
    .line 70
    .line 71
    move-result v13

    .line 72
    aget v12, v12, v13

    .line 73
    .line 74
    if-eq v12, v4, :cond_2

    .line 75
    .line 76
    if-eq v12, v2, :cond_2

    .line 77
    .line 78
    const/4 v13, 0x3

    .line 79
    if-eq v12, v13, :cond_2

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    iget-object v2, v0, LY3/d;->c:LG3/j;

    .line 83
    .line 84
    invoke-virtual {v8, v2}, LI3/i;->O(LG3/j;)LG3/c;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    iget-object v3, v0, LY3/d;->c:LG3/j;

    .line 89
    .line 90
    invoke-virtual {v3}, LG3/j;->g()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-virtual/range {p1 .. p1}, LG3/E;->j0()LG3/C;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-static {v3, v4, v2, v10}, LY3/m;->B(Ljava/lang/Class;LG3/C;LG3/c;Lv3/n$d;)LY3/m;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {v1, v2, v9}, LG3/E;->s0(LG3/o;LG3/d;)LG3/o;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    return-object v1

    .line 107
    :cond_3
    sget-object v8, Lv3/n$c;->b:Lv3/n$c;

    .line 108
    .line 109
    if-ne v11, v8, :cond_6

    .line 110
    .line 111
    iget-object v8, v0, LY3/d;->c:LG3/j;

    .line 112
    .line 113
    invoke-virtual {v8}, LG3/j;->u()Z

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    if-eqz v8, :cond_4

    .line 118
    .line 119
    const-class v8, Ljava/util/Map;

    .line 120
    .line 121
    iget-object v10, v0, LY3/M;->a:Ljava/lang/Class;

    .line 122
    .line 123
    invoke-virtual {v8, v10}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    if-eqz v8, :cond_4

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_4
    iget-object v8, v0, LY3/M;->a:Ljava/lang/Class;

    .line 131
    .line 132
    const-class v10, Ljava/util/Map$Entry;

    .line 133
    .line 134
    invoke-virtual {v10, v8}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    if-eqz v8, :cond_6

    .line 139
    .line 140
    iget-object v2, v0, LY3/d;->c:LG3/j;

    .line 141
    .line 142
    invoke-virtual {v2, v10}, LG3/j;->C(Ljava/lang/Class;)LG3/j;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v2, v3}, LG3/j;->B(I)LG3/j;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-virtual {v2, v4}, LG3/j;->B(I)LG3/j;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    new-instance v10, LX3/h;

    .line 155
    .line 156
    iget-object v3, v0, LY3/d;->c:LG3/j;

    .line 157
    .line 158
    const/4 v7, 0x0

    .line 159
    const/4 v8, 0x0

    .line 160
    move-object v2, v10

    .line 161
    move-object v4, v5

    .line 162
    move-object v5, v6

    .line 163
    move v6, v7

    .line 164
    move-object v7, v8

    .line 165
    move-object/from16 v8, p2

    .line 166
    .line 167
    invoke-direct/range {v2 .. v8}, LX3/h;-><init>(LG3/j;LG3/j;LG3/j;ZLS3/h;LG3/d;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, v10, v9}, LG3/E;->s0(LG3/o;LG3/d;)LG3/o;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    return-object v1

    .line 175
    :cond_5
    move-object v11, v6

    .line 176
    :cond_6
    :goto_2
    iget-object v8, v0, LY3/d;->i:LX3/i;

    .line 177
    .line 178
    if-eqz v7, :cond_10

    .line 179
    .line 180
    invoke-virtual {v5, v7}, LG3/b;->U(LO3/a;)Lv3/s$a;

    .line 181
    .line 182
    .line 183
    move-result-object v10

    .line 184
    if-eqz v10, :cond_7

    .line 185
    .line 186
    invoke-virtual {v10}, Lv3/s$a;->i()Ljava/util/Set;

    .line 187
    .line 188
    .line 189
    move-result-object v10

    .line 190
    goto :goto_3

    .line 191
    :cond_7
    move-object v10, v6

    .line 192
    :goto_3
    invoke-virtual {v5, v7}, LG3/b;->I(LO3/a;)LO3/z;

    .line 193
    .line 194
    .line 195
    move-result-object v12

    .line 196
    if-nez v12, :cond_8

    .line 197
    .line 198
    if-eqz v8, :cond_d

    .line 199
    .line 200
    invoke-virtual {v5, v7, v6}, LG3/b;->K(LO3/a;LO3/z;)LO3/z;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    if-eqz v2, :cond_d

    .line 205
    .line 206
    iget-object v3, v0, LY3/d;->i:LX3/i;

    .line 207
    .line 208
    invoke-virtual {v2}, LO3/z;->b()Z

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    invoke-virtual {v3, v2}, LX3/i;->b(Z)LX3/i;

    .line 213
    .line 214
    .line 215
    move-result-object v8

    .line 216
    goto/16 :goto_5

    .line 217
    .line 218
    :cond_8
    invoke-virtual {v5, v7, v12}, LG3/b;->K(LO3/a;LO3/z;)LO3/z;

    .line 219
    .line 220
    .line 221
    move-result-object v8

    .line 222
    invoke-virtual {v8}, LO3/z;->c()Ljava/lang/Class;

    .line 223
    .line 224
    .line 225
    move-result-object v12

    .line 226
    invoke-virtual {v1, v12}, LG3/e;->l(Ljava/lang/reflect/Type;)LG3/j;

    .line 227
    .line 228
    .line 229
    move-result-object v13

    .line 230
    invoke-virtual/range {p1 .. p1}, LG3/E;->u()LZ3/n;

    .line 231
    .line 232
    .line 233
    move-result-object v14

    .line 234
    const-class v15, Lv3/L;

    .line 235
    .line 236
    invoke-virtual {v14, v13, v15}, LZ3/n;->f0(LG3/j;Ljava/lang/Class;)[LG3/j;

    .line 237
    .line 238
    .line 239
    move-result-object v13

    .line 240
    aget-object v13, v13, v3

    .line 241
    .line 242
    const-class v14, Lv3/M$d;

    .line 243
    .line 244
    if-ne v12, v14, :cond_c

    .line 245
    .line 246
    invoke-virtual {v8}, LO3/z;->d()LG3/y;

    .line 247
    .line 248
    .line 249
    move-result-object v12

    .line 250
    invoke-virtual {v12}, LG3/y;->d()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v12

    .line 254
    iget-object v13, v0, LY3/d;->d:[LW3/d;

    .line 255
    .line 256
    array-length v14, v13

    .line 257
    const/4 v13, 0x0

    .line 258
    :goto_4
    if-ne v13, v14, :cond_9

    .line 259
    .line 260
    iget-object v15, v0, LY3/d;->c:LG3/j;

    .line 261
    .line 262
    invoke-virtual/range {p0 .. p0}, LY3/M;->handledType()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    move-result-object v16

    .line 266
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v16

    .line 270
    new-array v6, v2, [Ljava/lang/Object;

    .line 271
    .line 272
    aput-object v16, v6, v3

    .line 273
    .line 274
    aput-object v12, v6, v4

    .line 275
    .line 276
    const-string v2, "Invalid Object Id definition for %s: cannot find property with name \'%s\'"

    .line 277
    .line 278
    invoke-static {v2, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v2

    .line 282
    invoke-virtual {v1, v15, v2}, LG3/E;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    :cond_9
    iget-object v2, v0, LY3/d;->d:[LW3/d;

    .line 286
    .line 287
    aget-object v2, v2, v13

    .line 288
    .line 289
    invoke-virtual {v2}, LW3/d;->getName()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v6

    .line 293
    invoke-virtual {v12, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v6

    .line 297
    if-eqz v6, :cond_b

    .line 298
    .line 299
    if-lez v13, :cond_a

    .line 300
    .line 301
    iget-object v6, v0, LY3/d;->d:[LW3/d;

    .line 302
    .line 303
    invoke-static {v6, v3, v6, v4, v13}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 304
    .line 305
    .line 306
    iget-object v6, v0, LY3/d;->d:[LW3/d;

    .line 307
    .line 308
    aput-object v2, v6, v3

    .line 309
    .line 310
    iget-object v6, v0, LY3/d;->e:[LW3/d;

    .line 311
    .line 312
    if-eqz v6, :cond_a

    .line 313
    .line 314
    aget-object v12, v6, v13

    .line 315
    .line 316
    invoke-static {v6, v3, v6, v4, v13}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 317
    .line 318
    .line 319
    iget-object v4, v0, LY3/d;->e:[LW3/d;

    .line 320
    .line 321
    aput-object v12, v4, v3

    .line 322
    .line 323
    :cond_a
    invoke-virtual {v2}, LW3/d;->getType()LG3/j;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    new-instance v4, LX3/j;

    .line 328
    .line 329
    invoke-direct {v4, v8, v2}, LX3/j;-><init>(LO3/z;LW3/d;)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v8}, LO3/z;->b()Z

    .line 333
    .line 334
    .line 335
    move-result v2

    .line 336
    const/4 v6, 0x0

    .line 337
    invoke-static {v3, v6, v4, v2}, LX3/i;->a(LG3/j;LG3/y;Lv3/L;Z)LX3/i;

    .line 338
    .line 339
    .line 340
    move-result-object v8

    .line 341
    goto :goto_5

    .line 342
    :cond_b
    const/4 v6, 0x0

    .line 343
    add-int/2addr v13, v4

    .line 344
    const/4 v2, 0x2

    .line 345
    goto :goto_4

    .line 346
    :cond_c
    invoke-virtual {v1, v7, v8}, LG3/e;->x(LO3/a;LO3/z;)Lv3/L;

    .line 347
    .line 348
    .line 349
    move-result-object v2

    .line 350
    invoke-virtual {v8}, LO3/z;->d()LG3/y;

    .line 351
    .line 352
    .line 353
    move-result-object v3

    .line 354
    invoke-virtual {v8}, LO3/z;->b()Z

    .line 355
    .line 356
    .line 357
    move-result v4

    .line 358
    invoke-static {v13, v3, v2, v4}, LX3/i;->a(LG3/j;LG3/y;Lv3/L;Z)LX3/i;

    .line 359
    .line 360
    .line 361
    move-result-object v8

    .line 362
    :cond_d
    :goto_5
    invoke-virtual {v5, v7}, LG3/b;->v(LO3/a;)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    if-eqz v2, :cond_f

    .line 367
    .line 368
    iget-object v3, v0, LY3/d;->g:Ljava/lang/Object;

    .line 369
    .line 370
    if-eqz v3, :cond_e

    .line 371
    .line 372
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v3

    .line 376
    if-nez v3, :cond_f

    .line 377
    .line 378
    :cond_e
    :goto_6
    move-object v6, v10

    .line 379
    goto :goto_7

    .line 380
    :cond_f
    move-object v2, v6

    .line 381
    goto :goto_6

    .line 382
    :cond_10
    move-object v2, v6

    .line 383
    :goto_7
    if-eqz v8, :cond_11

    .line 384
    .line 385
    iget-object v3, v8, LX3/i;->a:LG3/j;

    .line 386
    .line 387
    invoke-virtual {v1, v3, v9}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    invoke-virtual {v8, v1}, LX3/i;->c(LG3/o;)LX3/i;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    iget-object v3, v0, LY3/d;->i:LX3/i;

    .line 396
    .line 397
    if-eq v1, v3, :cond_11

    .line 398
    .line 399
    invoke-virtual {v0, v1}, LY3/d;->N(LX3/i;)LY3/d;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    goto :goto_8

    .line 404
    :cond_11
    move-object v1, v0

    .line 405
    :goto_8
    if-eqz v6, :cond_12

    .line 406
    .line 407
    invoke-interface {v6}, Ljava/util/Set;->isEmpty()Z

    .line 408
    .line 409
    .line 410
    move-result v3

    .line 411
    if-nez v3, :cond_12

    .line 412
    .line 413
    invoke-virtual {v1, v6}, LY3/d;->L(Ljava/util/Set;)LY3/d;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    :cond_12
    if-eqz v2, :cond_13

    .line 418
    .line 419
    invoke-virtual {v1, v2}, LY3/d;->K(Ljava/lang/Object;)LY3/d;

    .line 420
    .line 421
    .line 422
    move-result-object v1

    .line 423
    :cond_13
    if-nez v11, :cond_14

    .line 424
    .line 425
    iget-object v11, v0, LY3/d;->j:Lv3/n$c;

    .line 426
    .line 427
    :cond_14
    sget-object v2, Lv3/n$c;->d:Lv3/n$c;

    .line 428
    .line 429
    if-ne v11, v2, :cond_15

    .line 430
    .line 431
    invoke-virtual {v1}, LY3/d;->E()LY3/d;

    .line 432
    .line 433
    .line 434
    move-result-object v1

    .line 435
    :cond_15
    return-object v1
.end method

.method public properties()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "LW3/o;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/d;->d:[LW3/d;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public abstract serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY3/d;->i:LX3/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->H1(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, p3, p4}, LY3/d;->B(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->H1(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    invoke-virtual {p0, p4, p1, v0}, LY3/d;->D(LS3/h;Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p4, p2, v0}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, LY3/d;->g:Ljava/lang/Object;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0, p1, p2, p3}, LY3/d;->I(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, LY3/d;->H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    invoke-virtual {p4, p2, v0}, LS3/h;->v(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public usesObjectId()Z
    .locals 1

    .line 1
    iget-object v0, p0, LY3/d;->i:LX3/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public bridge synthetic withFilterId(Ljava/lang/Object;)LG3/o;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LY3/d;->K(Ljava/lang/Object;)LY3/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final z(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LY3/d;->h:LO3/h;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LO3/h;->s(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const-string p1, ""

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    instance-of v0, p1, Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p1, Ljava/lang/String;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    return-object p1
.end method
