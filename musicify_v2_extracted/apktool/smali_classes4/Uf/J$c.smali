.class public final LUf/J$c;
.super LUf/M;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/J;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LUf/M<",
        "LUf/f0$a<",
        "TE;>;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J


# instance fields
.field public final synthetic d:LUf/J;


# direct methods
.method public constructor <init>(LUf/J;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUf/J$c;->d:LUf/J;

    .line 2
    .line 3
    invoke-direct {p0}, LUf/L;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LUf/f0$a;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, LUf/f0$a;

    .line 6
    .line 7
    invoke-interface {p1}, LUf/f0$a;->getCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-gtz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1}, LUf/f0$a;->a()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object p0, p0, LUf/J$c;->d:LUf/J;

    .line 19
    .line 20
    check-cast p0, LUf/n0;

    .line 21
    .line 22
    iget-object p0, p0, LUf/n0;->e:LUf/i0;

    .line 23
    .line 24
    invoke-virtual {p0, v0}, LUf/i0;->b(Ljava/lang/Object;)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    invoke-interface {p1}, LUf/f0$a;->getCount()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-ne p0, p1, :cond_1

    .line 33
    .line 34
    const/4 p0, 0x1

    .line 35
    return p0

    .line 36
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 37
    return p0
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LUf/J$c;->d:LUf/J;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LUf/J;->y(I)LUf/i0$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LUf/J$c;->d:LUf/J;

    .line 2
    .line 3
    invoke-virtual {p0}, LUf/J;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final q()Z
    .locals 0

    .line 1
    iget-object p0, p0, LUf/J$c;->d:LUf/J;

    .line 2
    .line 3
    invoke-virtual {p0}, LUf/C;->q()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final size()I
    .locals 0

    .line 1
    iget-object p0, p0, LUf/J$c;->d:LUf/J;

    .line 2
    .line 3
    invoke-virtual {p0}, LUf/J;->s()LUf/L;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public writeReplace()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, LUf/J$d;

    .line 2
    .line 3
    iget-object p0, p0, LUf/J$c;->d:LUf/J;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LUf/J$d;-><init>(LUf/J;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
