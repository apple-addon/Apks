.class public abstract LUf/J;
.super LUf/K;
.source "MusicApp"

# interfaces
.implements LUf/f0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LUf/J$b;,
        LUf/J$d;,
        LUf/J$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "LUf/K<",
        "TE;>;",
        "LUf/f0<",
        "TE;>;"
    }
.end annotation


# static fields
.field public static final synthetic d:I


# instance fields
.field public transient b:LUf/l0;

.field public transient c:LUf/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/L<",
            "LUf/f0$a<",
            "TE;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LUf/C;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p0, LUf/n0;

    .line 2
    .line 3
    iget-object p0, p0, LUf/n0;->e:LUf/i0;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LUf/i0;->b(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-lez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final d()LUf/E;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUf/E<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LUf/J;->b:LUf/l0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, LUf/C;->d()LUf/E;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, LUf/l0;

    .line 11
    .line 12
    iput-object v1, p0, LUf/J;->b:LUf/l0;

    .line 13
    .line 14
    :cond_0
    return-object v0
.end method

.method public final e(I[Ljava/lang/Object;)I
    .locals 3

    .line 1
    invoke-virtual {p0}, LUf/J;->u()LUf/L;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LUf/C;->r()LUf/z0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LUf/f0$a;

    .line 20
    .line 21
    invoke-interface {v0}, LUf/f0$a;->getCount()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    add-int/2addr v1, p1

    .line 26
    invoke-interface {v0}, LUf/f0$a;->a()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-static {p2, p1, v1, v2}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0}, LUf/f0$a;->getCount()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    add-int/2addr p1, v0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return p1
.end method

.method public bridge synthetic e0()Ljava/util/Set;
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/J;->s()LUf/L;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final bridge synthetic entrySet()Ljava/util/Set;
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/J;->u()LUf/L;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, LUf/g0;->a(LUf/f0;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/J;->u()LUf/L;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LUf/v0;->c(Ljava/util/Set;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final bridge synthetic iterator()Ljava/util/Iterator;
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/J;->r()LUf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final r()LUf/z0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUf/z0<",
            "TE;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LUf/J;->u()LUf/L;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LUf/C;->r()LUf/z0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, LUf/J$a;

    .line 10
    .line 11
    invoke-direct {v0, p0}, LUf/J$a;-><init>(LUf/z0;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public abstract s()LUf/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUf/L<",
            "TE;>;"
        }
    .end annotation
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/J;->u()LUf/L;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final u()LUf/L;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUf/L<",
            "LUf/f0$a<",
            "TE;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LUf/J;->c:LUf/L;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v0, LUf/o0;->k:LUf/o0;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, LUf/J$c;

    .line 15
    .line 16
    invoke-direct {v0, p0}, LUf/J$c;-><init>(LUf/J;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    iput-object v0, p0, LUf/J;->c:LUf/L;

    .line 20
    .line 21
    :cond_1
    return-object v0
.end method

.method public abstract writeReplace()Ljava/lang/Object;
.end method

.method public abstract y(I)LUf/i0$a;
.end method
