.class public final Lcom/google/protobuf/s;
.super Lcom/google/protobuf/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/s$c;
    }
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/q$b;

.field public final b:Lcom/google/protobuf/D;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/D<",
            "Lcom/google/protobuf/q$g;",
            ">;"
        }
    .end annotation
.end field

.field public final c:[Lcom/google/protobuf/q$g;

.field public final d:Lcom/google/protobuf/M0;

.field public e:I


# direct methods
.method public constructor <init>(Lcom/google/protobuf/q$b;Lcom/google/protobuf/D;[Lcom/google/protobuf/q$g;Lcom/google/protobuf/M0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/q$b;",
            "Lcom/google/protobuf/D<",
            "Lcom/google/protobuf/q$g;",
            ">;[",
            "Lcom/google/protobuf/q$g;",
            "Lcom/google/protobuf/M0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/a;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/google/protobuf/s;->e:I

    .line 6
    .line 7
    iput-object p1, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    .line 8
    .line 9
    iput-object p2, p0, Lcom/google/protobuf/s;->b:Lcom/google/protobuf/D;

    .line 10
    .line 11
    iput-object p3, p0, Lcom/google/protobuf/s;->c:[Lcom/google/protobuf/q$g;

    .line 12
    .line 13
    iput-object p4, p0, Lcom/google/protobuf/s;->d:Lcom/google/protobuf/M0;

    .line 14
    .line 15
    return-void
.end method

.method public static a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/s;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/protobuf/p$a;->h:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    new-array v0, v0, [Lcom/google/protobuf/q$g;

    .line 10
    .line 11
    new-instance v1, Lcom/google/protobuf/s;

    .line 12
    .line 13
    sget-object v2, Lcom/google/protobuf/D;->d:Lcom/google/protobuf/D;

    .line 14
    .line 15
    sget-object v3, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 16
    .line 17
    invoke-direct {v1, p0, v2, v0, v3}, Lcom/google/protobuf/s;-><init>(Lcom/google/protobuf/q$b;Lcom/google/protobuf/D;[Lcom/google/protobuf/q$g;Lcom/google/protobuf/M0;)V

    .line 18
    .line 19
    .line 20
    return-object v1
.end method


# virtual methods
.method public final getAllFields()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/google/protobuf/q$g;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/s;->b:Lcom/google/protobuf/D;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/D;->g()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    invoke-static {p0}, Lcom/google/protobuf/s;->a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/s;

    move-result-object p0

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    invoke-static {p0}, Lcom/google/protobuf/s;->a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/s;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    .line 4
    .line 5
    if-ne v0, v1, :cond_3

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/protobuf/s;->b:Lcom/google/protobuf/D;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/D;->h(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_2

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->i()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    iget-object p0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object v0, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 31
    .line 32
    if-ne p0, v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-static {p0}, Lcom/google/protobuf/s;->a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/s;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_1
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->p()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    :cond_2
    return-object p0

    .line 48
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 49
    .line 50
    const-string p1, "FieldDescriptor does not match message type."

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0
.end method

.method public final getOneofFieldDescriptor(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/q$g;
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$k;->e:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/protobuf/s;->c:[Lcom/google/protobuf/q$g;

    .line 8
    .line 9
    iget p1, p1, Lcom/google/protobuf/q$k;->a:I

    .line 10
    .line 11
    aget-object p0, p0, p1

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string p1, "OneofDescriptor does not match message type."

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public final getParserForType()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/google/protobuf/s;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/protobuf/s$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/protobuf/s$a;-><init>(Lcom/google/protobuf/s;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final getSerializedSize()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/protobuf/s;->e:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/protobuf/p$a;->a()Lcom/google/protobuf/p$k;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-boolean v0, v0, Lcom/google/protobuf/p$k;->c:Z

    .line 16
    .line 17
    iget-object v1, p0, Lcom/google/protobuf/s;->d:Lcom/google/protobuf/M0;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/google/protobuf/s;->b:Lcom/google/protobuf/D;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/google/protobuf/D;->i()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->a()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    :goto_0
    add-int/2addr v1, v0

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-virtual {v2}, Lcom/google/protobuf/D;->k()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    goto :goto_0

    .line 42
    :goto_1
    iput v1, p0, Lcom/google/protobuf/s;->e:I

    .line 43
    .line 44
    return v1
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/s;->d:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hasField(Lcom/google/protobuf/q$g;)Z
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/protobuf/s;->b:Lcom/google/protobuf/D;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/D;->l(Lcom/google/protobuf/q$g;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string p1, "FieldDescriptor does not match message type."

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public final hasOneof(Lcom/google/protobuf/q$k;)Z
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$k;->e:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/protobuf/s;->c:[Lcom/google/protobuf/q$g;

    .line 8
    .line 9
    iget p1, p1, Lcom/google/protobuf/q$k;->a:I

    .line 10
    .line 11
    aget-object p0, p0, p1

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 20
    .line 21
    const-string p1, "OneofDescriptor does not match message type."

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0
.end method

.method public final isInitialized()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->s()Ljava/util/List;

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
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-object v2, p0, Lcom/google/protobuf/s;->b:Lcom/google/protobuf/D;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/google/protobuf/q$g;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/google/protobuf/q$g;->v()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v2, v1}, Lcom/google/protobuf/D;->l(Lcom/google/protobuf/q$g;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    const/4 p0, 0x0

    .line 38
    return p0

    .line 39
    :cond_1
    invoke-virtual {v2}, Lcom/google/protobuf/D;->m()Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    return p0
.end method

.method public final newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/protobuf/s$c;

    .line 2
    iget-object p0, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    invoke-direct {v0, p0}, Lcom/google/protobuf/s$c;-><init>(Lcom/google/protobuf/q$b;)V

    return-object v0
.end method

.method public final newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 1

    .line 3
    new-instance v0, Lcom/google/protobuf/s$c;

    .line 4
    iget-object p0, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    invoke-direct {v0, p0}, Lcom/google/protobuf/s$c;-><init>(Lcom/google/protobuf/q$b;)V

    return-object v0
.end method

.method public final toBuilder()Lcom/google/protobuf/d0$a;
    .locals 2

    .line 1
    new-instance v0, Lcom/google/protobuf/s$c;

    .line 2
    iget-object v1, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    invoke-direct {v0, v1}, Lcom/google/protobuf/s$c;-><init>(Lcom/google/protobuf/q$b;)V

    .line 3
    invoke-virtual {v0, p0}, Lcom/google/protobuf/s$c;->e(Lcom/google/protobuf/d0;)Lcom/google/protobuf/s$c;

    move-result-object p0

    return-object p0
.end method

.method public final toBuilder()Lcom/google/protobuf/g0$a;
    .locals 2

    .line 4
    new-instance v0, Lcom/google/protobuf/s$c;

    .line 5
    iget-object v1, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    invoke-direct {v0, v1}, Lcom/google/protobuf/s$c;-><init>(Lcom/google/protobuf/q$b;)V

    .line 6
    invoke-virtual {v0, p0}, Lcom/google/protobuf/s$c;->e(Lcom/google/protobuf/d0;)Lcom/google/protobuf/s$c;

    move-result-object p0

    return-object p0
.end method

.method public final writeTo(Lcom/google/protobuf/k;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/p$a;->a()Lcom/google/protobuf/p$k;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-boolean v0, v0, Lcom/google/protobuf/p$k;->c:Z

    .line 10
    .line 11
    iget-object v1, p0, Lcom/google/protobuf/s;->d:Lcom/google/protobuf/M0;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    iget-object p0, p0, Lcom/google/protobuf/s;->b:Lcom/google/protobuf/D;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    :goto_0
    iget-object v0, p0, Lcom/google/protobuf/D;->a:Lcom/google/protobuf/E0;

    .line 19
    .line 20
    iget-object v3, v0, Lcom/google/protobuf/E0;->b:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-ge v2, v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lcom/google/protobuf/E0;->c(I)Ljava/util/Map$Entry;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0, p1}, Lcom/google/protobuf/D;->x(Ljava/util/Map$Entry;Lcom/google/protobuf/k;)V

    .line 33
    .line 34
    .line 35
    add-int/lit8 v2, v2, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/E0;->d()Ljava/lang/Iterable;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Ljava/util/Map$Entry;

    .line 57
    .line 58
    invoke-static {v0, p1}, Lcom/google/protobuf/D;->x(Ljava/util/Map$Entry;Lcom/google/protobuf/k;)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {v1, p1}, Lcom/google/protobuf/M0;->b(Lcom/google/protobuf/k;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    :goto_2
    iget-object v0, p0, Lcom/google/protobuf/D;->a:Lcom/google/protobuf/E0;

    .line 67
    .line 68
    iget-object v3, v0, Lcom/google/protobuf/E0;->b:Ljava/util/List;

    .line 69
    .line 70
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-ge v2, v3, :cond_3

    .line 75
    .line 76
    invoke-virtual {v0, v2}, Lcom/google/protobuf/E0;->c(I)Ljava/util/Map$Entry;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    check-cast v3, Lcom/google/protobuf/D$c;

    .line 85
    .line 86
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {v3, v0, p1}, Lcom/google/protobuf/D;->w(Lcom/google/protobuf/D$c;Ljava/lang/Object;Lcom/google/protobuf/k;)V

    .line 91
    .line 92
    .line 93
    add-int/lit8 v2, v2, 0x1

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_3
    invoke-virtual {v0}, Lcom/google/protobuf/E0;->d()Ljava/lang/Iterable;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_4

    .line 109
    .line 110
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Ljava/util/Map$Entry;

    .line 115
    .line 116
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    check-cast v2, Lcom/google/protobuf/D$c;

    .line 121
    .line 122
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-static {v2, v0, p1}, Lcom/google/protobuf/D;->w(Lcom/google/protobuf/D$c;Ljava/lang/Object;Lcom/google/protobuf/k;)V

    .line 127
    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_4
    invoke-virtual {v1, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 131
    .line 132
    .line 133
    return-void
.end method
