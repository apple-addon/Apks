.class public final Lcom/google/protobuf/I$f$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/I$f$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/I$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/q$g;

.field public final b:Lcom/google/protobuf/V;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/q$g;Ljava/lang/Class;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/I$f$b;->a:Lcom/google/protobuf/q$g;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    new-array v1, v0, [Ljava/lang/Class;

    .line 8
    .line 9
    const-string v2, "getDefaultInstance"

    .line 10
    .line 11
    invoke-static {p2, v2, v1}, Lcom/google/protobuf/I;->access$1000(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const/4 v1, 0x0

    .line 16
    new-array v0, v0, [Ljava/lang/Object;

    .line 17
    .line 18
    invoke-static {p2, v1, v0}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Lcom/google/protobuf/I;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 25
    .line 26
    iget p1, p1, Lcom/google/protobuf/p$g;->c:I

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Lcom/google/protobuf/I;->internalGetMapField(I)Lcom/google/protobuf/X;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p1, p1, Lcom/google/protobuf/X;->e:Lcom/google/protobuf/X$a;

    .line 33
    .line 34
    iget-object p1, p1, Lcom/google/protobuf/X$a;->a:Lcom/google/protobuf/V;

    .line 35
    .line 36
    iput-object p1, p0, Lcom/google/protobuf/I$f$b;->b:Lcom/google/protobuf/V;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/protobuf/I$b;I)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "Map fields cannot be repeated"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final b(Lcom/google/protobuf/I;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$f$b;->k(Lcom/google/protobuf/I;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final c(Lcom/google/protobuf/I$b;)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I$f$b;->a:Lcom/google/protobuf/q$g;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 4
    .line 5
    iget p0, p0, Lcom/google/protobuf/p$g;->c:I

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Lcom/google/protobuf/I$b;->internalGetMapField(I)Lcom/google/protobuf/X;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/X;->d()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public final d(Lcom/google/protobuf/I$b;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I$f$b;->a:Lcom/google/protobuf/q$g;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 4
    .line 5
    iget p0, p0, Lcom/google/protobuf/p$g;->c:I

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Lcom/google/protobuf/I$b;->internalGetMutableMapField(I)Lcom/google/protobuf/X;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/X;->f()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final e(ILcom/google/protobuf/I;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I$f$b;->a:Lcom/google/protobuf/q$g;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 4
    .line 5
    iget p0, p0, Lcom/google/protobuf/p$g;->c:I

    .line 6
    .line 7
    invoke-virtual {p2, p0}, Lcom/google/protobuf/I;->internalGetMapField(I)Lcom/google/protobuf/X;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/X;->d()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final f(Lcom/google/protobuf/I;)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I$f$b;->a:Lcom/google/protobuf/q$g;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 4
    .line 5
    iget p0, p0, Lcom/google/protobuf/p$g;->c:I

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Lcom/google/protobuf/I;->internalGetMapField(I)Lcom/google/protobuf/X;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/X;->d()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public final g(Lcom/google/protobuf/I$b;Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$f$b;->d(Lcom/google/protobuf/I$b;)V

    .line 2
    .line 3
    .line 4
    check-cast p2, Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/I$f$b;->i(Lcom/google/protobuf/I$b;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public final h(Lcom/google/protobuf/I$b;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "Nested builder not supported for map fields."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final i(Lcom/google/protobuf/I$b;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/I$f$b;->a:Lcom/google/protobuf/q$g;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 4
    .line 5
    iget v0, v0, Lcom/google/protobuf/p$g;->c:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/google/protobuf/I$b;->internalGetMutableMapField(I)Lcom/google/protobuf/X;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/google/protobuf/X;->f()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p2, Lcom/google/protobuf/d0;

    .line 16
    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    const/4 p2, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p0, p0, Lcom/google/protobuf/I$f$b;->b:Lcom/google/protobuf/V;

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0, p2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    new-instance p0, Lcom/google/protobuf/V$a;

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    invoke-direct {p0, v0, v0}, Lcom/google/protobuf/V$a;-><init>(ZZ)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p0, p2}, Lcom/google/protobuf/d0$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-interface {p0}, Lcom/google/protobuf/d0$a;->build()Lcom/google/protobuf/d0;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    :goto_0
    check-cast p1, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final j()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I$f$b;->b:Lcom/google/protobuf/V;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    throw p0
.end method

.method public final k(Lcom/google/protobuf/I;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$f$b;->f(Lcom/google/protobuf/I;)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v1, p1}, Lcom/google/protobuf/I$f$b;->e(ILcom/google/protobuf/I;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public final l(Lcom/google/protobuf/I;)Z
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "hasField() is not supported for repeated fields."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final m(Lcom/google/protobuf/I$b;ILjava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/I$f$b;->a:Lcom/google/protobuf/q$g;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 4
    .line 5
    iget v0, v0, Lcom/google/protobuf/p$g;->c:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/google/protobuf/I$b;->internalGetMutableMapField(I)Lcom/google/protobuf/X;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/google/protobuf/X;->f()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p3, Lcom/google/protobuf/d0;

    .line 16
    .line 17
    if-nez p3, :cond_0

    .line 18
    .line 19
    const/4 p3, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p0, p0, Lcom/google/protobuf/I$f$b;->b:Lcom/google/protobuf/V;

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0, p3}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    new-instance p0, Lcom/google/protobuf/V$a;

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    invoke-direct {p0, v0, v0}, Lcom/google/protobuf/V$a;-><init>(ZZ)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p0, p3}, Lcom/google/protobuf/d0$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-interface {p0}, Lcom/google/protobuf/d0$a;->build()Lcom/google/protobuf/d0;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    :goto_0
    check-cast p1, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {p1, p2, p3}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final n(Lcom/google/protobuf/I$b;I)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I$f$b;->a:Lcom/google/protobuf/q$g;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 4
    .line 5
    iget p0, p0, Lcom/google/protobuf/p$g;->c:I

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Lcom/google/protobuf/I$b;->internalGetMapField(I)Lcom/google/protobuf/X;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/X;->d()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final o(Lcom/google/protobuf/I$b;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$f$b;->c(Lcom/google/protobuf/I$b;)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, v1}, Lcom/google/protobuf/I$f$b;->n(Lcom/google/protobuf/I$b;I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public final p(Lcom/google/protobuf/I$b;)Z
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "hasField() is not supported for repeated fields."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method
