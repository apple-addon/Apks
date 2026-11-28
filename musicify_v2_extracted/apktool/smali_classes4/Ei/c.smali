.class public final LEi/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LEi/g0;


# instance fields
.field public final a:LEi/g0;

.field public final b:LEi/i;

.field public final c:I


# direct methods
.method public constructor <init>(LEi/g0;LEi/i;I)V
    .locals 1

    .line 1
    const-string v0, "declarationDescriptor"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LEi/c;->a:LEi/g0;

    .line 10
    .line 11
    iput-object p2, p0, LEi/c;->b:LEi/i;

    .line 12
    .line 13
    iput p3, p0, LEi/c;->c:I

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final B()Luj/p0;
    .locals 1

    .line 1
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    .line 2
    .line 3
    invoke-interface {p0}, LEi/g0;->B()Luj/p0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getVariance(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final D0(LEi/m;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "LEi/m<",
            "TR;TD;>;TD;)TR;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LEi/k;->D0(LEi/m;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final M()Ltj/l;
    .locals 1

    .line 1
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    .line 2
    .line 3
    invoke-interface {p0}, LEi/g0;->M()Ltj/l;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getStorageManager(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final Q()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final a()LEi/g0;
    .locals 0

    .line 3
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    invoke-interface {p0}, LEi/g0;->a()LEi/g0;

    move-result-object p0

    return-object p0
.end method

.method public final a()LEi/h;
    .locals 0

    .line 1
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    invoke-interface {p0}, LEi/g0;->a()LEi/g0;

    move-result-object p0

    return-object p0
.end method

.method public final a()LEi/k;
    .locals 0

    .line 2
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    invoke-interface {p0}, LEi/g0;->a()LEi/g0;

    move-result-object p0

    return-object p0
.end method

.method public final d()LEi/k;
    .locals 0

    .line 1
    iget-object p0, p0, LEi/c;->b:LEi/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAnnotations()LFi/g;
    .locals 0

    .line 1
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    .line 2
    .line 3
    invoke-interface {p0}, LFi/a;->getAnnotations()LFi/g;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getIndex()I
    .locals 1

    .line 1
    iget-object v0, p0, LEi/c;->a:LEi/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LEi/g0;->getIndex()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget p0, p0, LEi/c;->c:I

    .line 8
    .line 9
    add-int/2addr v0, p0

    .line 10
    return v0
.end method

.method public final getName()Ldj/f;
    .locals 1

    .line 1
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    .line 2
    .line 3
    invoke-interface {p0}, LEi/k;->getName()Ldj/f;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getName(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getUpperBounds()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Luj/z;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    .line 2
    .line 3
    invoke-interface {p0}, LEi/g0;->getUpperBounds()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getUpperBounds(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final h()LEi/b0;
    .locals 1

    .line 1
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    .line 2
    .line 3
    invoke-interface {p0}, LEi/n;->h()LEi/b0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getSource(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final i()Luj/Y;
    .locals 1

    .line 1
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    .line 2
    .line 3
    invoke-interface {p0}, LEi/g0;->i()Luj/Y;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getTypeConstructor(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final m()Luj/H;
    .locals 1

    .line 1
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    .line 2
    .line 3
    invoke-interface {p0}, LEi/h;->m()Luj/H;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getDefaultType(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p0, "[inner-copy]"

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final x()Z
    .locals 0

    .line 1
    iget-object p0, p0, LEi/c;->a:LEi/g0;

    .line 2
    .line 3
    invoke-interface {p0}, LEi/g0;->x()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
