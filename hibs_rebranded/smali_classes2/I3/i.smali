.class public abstract LI3/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO3/t$a;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "LI3/i<",
        "TT;>;>",
        "Ljava/lang/Object;",
        "LO3/t$a;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field public static final c:Lv3/u$b;

.field public static final d:Lv3/n$d;

.field private static final serialVersionUID:J = 0x2L


# instance fields
.field public final a:I

.field public final b:LI3/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lv3/u$b;->d()Lv3/u$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LI3/i;->c:Lv3/u$b;

    .line 6
    .line 7
    invoke-static {}, Lv3/n$d;->c()Lv3/n$d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, LI3/i;->d:Lv3/n$d;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(LI3/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LI3/i;->b:LI3/a;

    .line 3
    iput p2, p0, LI3/i;->a:I

    return-void
.end method

.method public constructor <init>(LI3/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "TT;>;)V"
        }
    .end annotation

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iget-object v0, p1, LI3/i;->b:LI3/a;

    iput-object v0, p0, LI3/i;->b:LI3/a;

    .line 12
    iget p1, p1, LI3/i;->a:I

    iput p1, p0, LI3/i;->a:I

    return-void
.end method

.method public constructor <init>(LI3/i;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "TT;>;I)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iget-object p1, p1, LI3/i;->b:LI3/a;

    iput-object p1, p0, LI3/i;->b:LI3/a;

    .line 6
    iput p2, p0, LI3/i;->a:I

    return-void
.end method

.method public constructor <init>(LI3/i;LI3/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "TT;>;",
            "LI3/a;",
            ")V"
        }
    .end annotation

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p2, p0, LI3/i;->b:LI3/a;

    .line 9
    iget p1, p1, LI3/i;->a:I

    iput p1, p0, LI3/i;->a:I

    return-void
.end method

.method public static c(Ljava/lang/Class;)I
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<F:",
            "Ljava/lang/Enum<",
            "TF;>;:",
            "LI3/b;",
            ">(",
            "Ljava/lang/Class<",
            "TF;>;)I"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, [Ljava/lang/Enum;

    .line 6
    .line 7
    array-length v0, p0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_1

    .line 11
    .line 12
    aget-object v3, p0, v1

    .line 13
    .line 14
    check-cast v3, LI3/b;

    .line 15
    .line 16
    invoke-interface {v3}, LI3/b;->b()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    invoke-interface {v3}, LI3/b;->a()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    or-int/2addr v2, v3

    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return v2
.end method


# virtual methods
.method public A(Ljava/lang/Class;Lv3/u$b;)Lv3/u$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Lv3/u$b;",
            ")",
            "Lv3/u$b;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LI3/i;->p(Ljava/lang/Class;)LI3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, LI3/c;->d()Lv3/u$b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    return-object p2
.end method

.method public abstract B()Lv3/C$a;
.end method

.method public final C(LG3/j;)LS3/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            ")",
            "LS3/g<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {p1}, LI3/a;->m()LS3/g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public abstract D()LO3/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO3/F<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract E(Ljava/lang/Class;LO3/b;)LO3/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LO3/b;",
            ")",
            "LO3/F<",
            "*>;"
        }
    .end annotation
.end method

.method public final F()LI3/g;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/a;->g()LI3/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final G()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/a;->h()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public H()LS3/c;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/a;->i()LS3/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final I()LG3/z;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/a;->j()LG3/z;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public abstract K()LS3/d;
.end method

.method public final L()Ljava/util/TimeZone;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/a;->k()Ljava/util/TimeZone;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final M()LZ3/n;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/a;->l()LZ3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final N(I)Z
    .locals 1

    .line 1
    iget v0, p0, LI3/i;->a:I

    .line 2
    .line 3
    and-int/2addr v0, p1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public O(LG3/j;)LG3/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI3/i;->o()LO3/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0, p1, p0}, LO3/t;->b(LI3/i;LG3/j;LO3/t$a;)LG3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public P(Ljava/lang/Class;)LG3/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/c;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LI3/i;->O(LG3/j;)LG3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final Q(LG3/j;)LG3/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI3/i;->o()LO3/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0, p1, p0}, LO3/t;->f(LI3/i;LG3/j;LO3/t$a;)LG3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public R(Ljava/lang/Class;)LG3/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/c;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LI3/i;->Q(LG3/j;)LG3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final S()Z
    .locals 1

    .line 1
    sget-object v0, LG3/q;->c:LG3/q;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI3/i;->T(LG3/q;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final T(LG3/q;)Z
    .locals 1

    .line 1
    iget v0, p0, LI3/i;->a:I

    .line 2
    .line 3
    invoke-virtual {p1}, LG3/q;->a()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    and-int/2addr p1, v0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return p1
.end method

.method public final U()Z
    .locals 1

    .line 1
    sget-object v0, LG3/q;->t:LG3/q;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI3/i;->T(LG3/q;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public V(LO3/a;Ljava/lang/Class;)LS3/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/a;",
            "Ljava/lang/Class<",
            "+",
            "LS3/f;",
            ">;)",
            "LS3/f;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI3/i;->F()LI3/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p1, p2}, LI3/g;->i(LI3/i;LO3/a;Ljava/lang/Class;)LS3/f;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-virtual {p0}, LI3/i;->b()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-static {p2, p1}, La4/h;->l(Ljava/lang/Class;Z)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, LS3/f;

    .line 23
    .line 24
    return-object p1
.end method

.method public W(LO3/a;Ljava/lang/Class;)LS3/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/a;",
            "Ljava/lang/Class<",
            "+",
            "LS3/g<",
            "*>;>;)",
            "LS3/g<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI3/i;->F()LI3/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p1, p2}, LI3/g;->j(LI3/i;LO3/a;Ljava/lang/Class;)LS3/g;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-virtual {p0}, LI3/i;->b()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-static {p2, p1}, La4/h;->l(Ljava/lang/Class;Z)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, LS3/g;

    .line 23
    .line 24
    return-object p1
.end method

.method public abstract X()Z
.end method

.method public abstract Y(LG3/q;Z)LI3/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/q;",
            "Z)TT;"
        }
    .end annotation
.end method

.method public varargs abstract Z([LG3/q;)LI3/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LG3/q;",
            ")TT;"
        }
    .end annotation
.end method

.method public final b()Z
    .locals 1

    .line 1
    sget-object v0, LG3/q;->o:LG3/q;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI3/i;->T(LG3/q;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public varargs abstract b0([LG3/q;)LI3/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LG3/q;",
            ")TT;"
        }
    .end annotation
.end method

.method public d(Ljava/lang/String;)Lcom/fasterxml/jackson/core/u;
    .locals 1

    .line 1
    new-instance v0, LA3/m;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LA3/m;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public e(LG3/j;Ljava/lang/Class;)LG3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI3/i;->M()LZ3/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, LZ3/n;->W(LG3/j;Ljava/lang/Class;)LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final f(LE3/b;)LG3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE3/b<",
            "*>;)",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI3/i;->M()LZ3/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, LE3/b;->b()Ljava/lang/reflect/Type;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final g(Ljava/lang/Class;)LG3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI3/i;->M()LZ3/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public abstract h(Ljava/lang/Class;)LI3/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LI3/c;"
        }
    .end annotation
.end method

.method public abstract i(LG3/j;)LG3/y;
.end method

.method public abstract j(Ljava/lang/Class;)LG3/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/y;"
        }
    .end annotation
.end method

.method public abstract k()Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end method

.method public l()LG3/b;
    .locals 1

    .line 1
    sget-object v0, LG3/q;->c:LG3/q;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI3/i;->T(LG3/q;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 10
    .line 11
    invoke-virtual {v0}, LI3/a;->c()LG3/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    sget-object v0, LO3/y;->a:LO3/y;

    .line 17
    .line 18
    return-object v0
.end method

.method public abstract m()LI3/e;
.end method

.method public n()Lcom/fasterxml/jackson/core/a;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/a;->d()Lcom/fasterxml/jackson/core/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o()LO3/t;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/a;->e()LO3/t;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public abstract p(Ljava/lang/Class;)LI3/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LI3/c;"
        }
    .end annotation
.end method

.method public final q()Ljava/text/DateFormat;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/a;->f()Ljava/text/DateFormat;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public abstract r(Ljava/lang/Class;Ljava/lang/Class;)Lv3/u$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/u$b;"
        }
    .end annotation
.end method

.method public s(Ljava/lang/Class;Ljava/lang/Class;Lv3/u$b;)Lv3/u$b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Lv3/u$b;",
            ")",
            "Lv3/u$b;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LI3/i;->p(Ljava/lang/Class;)LI3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, LI3/c;->d()Lv3/u$b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p2}, LI3/i;->p(Ljava/lang/Class;)LI3/c;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p2}, LI3/c;->e()Lv3/u$b;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const/4 v0, 0x3

    .line 18
    new-array v0, v0, [Lv3/u$b;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    aput-object p3, v0, v1

    .line 22
    .line 23
    const/4 p3, 0x1

    .line 24
    aput-object p1, v0, p3

    .line 25
    .line 26
    const/4 p1, 0x2

    .line 27
    aput-object p2, v0, p1

    .line 28
    .line 29
    invoke-static {v0}, Lv3/u$b;->k([Lv3/u$b;)Lv3/u$b;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public abstract t()Ljava/lang/Boolean;
.end method

.method public abstract u(Ljava/lang/Class;)Ljava/lang/Boolean;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/Boolean;"
        }
    .end annotation
.end method

.method public abstract v(Ljava/lang/Class;)Lv3/n$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/n$d;"
        }
    .end annotation
.end method

.method public abstract w(Ljava/lang/Class;)Lv3/s$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/s$a;"
        }
    .end annotation
.end method

.method public abstract x(Ljava/lang/Class;LO3/b;)Lv3/s$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LO3/b;",
            ")",
            "Lv3/s$a;"
        }
    .end annotation
.end method

.method public abstract y()Lv3/u$b;
.end method

.method public abstract z(Ljava/lang/Class;)Lv3/u$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/u$b;"
        }
    .end annotation
.end method
