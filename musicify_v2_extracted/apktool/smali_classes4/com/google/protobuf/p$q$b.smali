.class public final Lcom/google/protobuf/p$q$b;
.super Lcom/google/protobuf/I$d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p$q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$d<",
        "Lcom/google/protobuf/p$q;",
        "Lcom/google/protobuf/p$q$b;",
        ">;"
    }
.end annotation


# instance fields
.field public b:I

.field public c:Z

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$s;",
            ">;"
        }
    .end annotation
.end field

.field public e:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/google/protobuf/p$s;",
            "Lcom/google/protobuf/p$s$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I$d;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/google/protobuf/p$q$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final bridge synthetic b()Lcom/google/protobuf/I$d;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$q$b;->l()V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final build()Lcom/google/protobuf/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$q$b;->k()Lcom/google/protobuf/p$q;

    move-result-object p0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$q;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    .line 3
    :cond_0
    invoke-static {p0}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method

.method public final build()Lcom/google/protobuf/g0;
    .locals 1

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/p$q$b;->k()Lcom/google/protobuf/p$q;

    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/p$q;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    .line 6
    :cond_0
    invoke-static {p0}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$q$b;->k()Lcom/google/protobuf/p$q;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$q$b;->k()Lcom/google/protobuf/p$q;

    move-result-object p0

    return-object p0
.end method

.method public final c(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$d;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$d;->c(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/google/protobuf/p$q$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$q$b;->l()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$q$b;->l()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$q$b;->l()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/p$q$b;->l()V

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$d;->c(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$d;->c(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 6
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$q;->f:Lcom/google/protobuf/p$q;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$q;->f:Lcom/google/protobuf/p$q;

    return-object p0
.end method

.method public final getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->K:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->h(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/google/protobuf/p$q$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final i(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$d;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$d;->i(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/google/protobuf/p$q$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->L:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/google/protobuf/p$q;

    .line 4
    .line 5
    const-class v1, Lcom/google/protobuf/p$q$b;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/google/protobuf/p$q$b;->e:Lcom/google/protobuf/z0;

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v2, v2, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    :goto_1
    if-ge v1, v2, :cond_3

    .line 21
    .line 22
    iget-object v2, p0, Lcom/google/protobuf/p$q$b;->e:Lcom/google/protobuf/z0;

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lcom/google/protobuf/p$s;

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    invoke-virtual {v2, v1, v0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Lcom/google/protobuf/p$s;

    .line 40
    .line 41
    :goto_2
    invoke-virtual {v2}, Lcom/google/protobuf/p$s;->isInitialized()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    return v0

    .line 48
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->f()Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-nez p0, :cond_4

    .line 56
    .line 57
    return v0

    .line 58
    :cond_4
    const/4 p0, 0x1

    .line 59
    return p0
.end method

.method public final k()Lcom/google/protobuf/p$q;
    .locals 4

    .line 1
    new-instance v0, Lcom/google/protobuf/p$q;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/protobuf/I$e;-><init>(Lcom/google/protobuf/I$d;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lcom/google/protobuf/p$q;->c:Z

    .line 8
    .line 9
    const/4 v2, -0x1

    .line 10
    iput-byte v2, v0, Lcom/google/protobuf/p$q;->e:B

    .line 11
    .line 12
    iget-object v2, p0, Lcom/google/protobuf/p$q$b;->e:Lcom/google/protobuf/z0;

    .line 13
    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    iget v2, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 17
    .line 18
    and-int/lit8 v2, v2, 0x2

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    iget-object v2, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 23
    .line 24
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iput-object v2, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 29
    .line 30
    iget v2, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 31
    .line 32
    and-int/lit8 v2, v2, -0x3

    .line 33
    .line 34
    iput v2, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 35
    .line 36
    :cond_0
    iget-object v2, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 37
    .line 38
    iput-object v2, v0, Lcom/google/protobuf/p$q;->d:Ljava/util/List;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {v2}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iput-object v2, v0, Lcom/google/protobuf/p$q;->d:Ljava/util/List;

    .line 46
    .line 47
    :goto_0
    iget v2, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 48
    .line 49
    if-eqz v2, :cond_3

    .line 50
    .line 51
    const/4 v3, 0x1

    .line 52
    and-int/2addr v2, v3

    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    iget-boolean v1, p0, Lcom/google/protobuf/p$q$b;->c:Z

    .line 56
    .line 57
    iput-boolean v1, v0, Lcom/google/protobuf/p$q;->c:Z

    .line 58
    .line 59
    move v1, v3

    .line 60
    :cond_2
    iget v2, v0, Lcom/google/protobuf/p$q;->b:I

    .line 61
    .line 62
    or-int/2addr v1, v2

    .line 63
    iput v1, v0, Lcom/google/protobuf/p$q;->b:I

    .line 64
    .line 65
    :cond_3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    .line 66
    .line 67
    .line 68
    return-object v0
.end method

.method public final l()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$d;->b()Lcom/google/protobuf/I$d;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/google/protobuf/p$q$b;->c:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/protobuf/p$q$b;->e:Lcom/google/protobuf/z0;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    iput-object v1, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 22
    .line 23
    .line 24
    :goto_0
    iget v0, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 25
    .line 26
    and-int/lit8 v0, v0, -0x3

    .line 27
    .line 28
    iput v0, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 29
    .line 30
    return-void
.end method

.method public final m(Lcom/google/protobuf/p$q;)V
    .locals 6

    .line 1
    sget-object v0, Lcom/google/protobuf/p$q;->f:Lcom/google/protobuf/p$q;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, Lcom/google/protobuf/p$q;->b:I

    .line 7
    .line 8
    and-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-boolean v0, p1, Lcom/google/protobuf/p$q;->c:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/google/protobuf/p$q$b;->c:Z

    .line 15
    .line 16
    iget v0, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    iput v0, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lcom/google/protobuf/p$q$b;->e:Lcom/google/protobuf/z0;

    .line 26
    .line 27
    if-nez v0, :cond_4

    .line 28
    .line 29
    iget-object v0, p1, Lcom/google/protobuf/p$q;->d:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_7

    .line 36
    .line 37
    iget-object v0, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-object v0, p1, Lcom/google/protobuf/p$q;->d:Ljava/util/List;

    .line 46
    .line 47
    iput-object v0, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 48
    .line 49
    iget v0, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 50
    .line 51
    and-int/lit8 v0, v0, -0x3

    .line 52
    .line 53
    iput v0, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    iget v0, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 57
    .line 58
    and-int/lit8 v0, v0, 0x2

    .line 59
    .line 60
    if-nez v0, :cond_3

    .line 61
    .line 62
    new-instance v0, Ljava/util/ArrayList;

    .line 63
    .line 64
    iget-object v1, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 67
    .line 68
    .line 69
    iput-object v0, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 70
    .line 71
    iget v0, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 72
    .line 73
    or-int/lit8 v0, v0, 0x2

    .line 74
    .line 75
    iput v0, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 76
    .line 77
    :cond_3
    iget-object v0, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 78
    .line 79
    iget-object v1, p1, Lcom/google/protobuf/p$q;->d:Ljava/util/List;

    .line 80
    .line 81
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 82
    .line 83
    .line 84
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_4
    iget-object v0, p1, Lcom/google/protobuf/p$q;->d:Ljava/util/List;

    .line 89
    .line 90
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_7

    .line 95
    .line 96
    iget-object v0, p0, Lcom/google/protobuf/p$q$b;->e:Lcom/google/protobuf/z0;

    .line 97
    .line 98
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    iget-object v0, p0, Lcom/google/protobuf/p$q$b;->e:Lcom/google/protobuf/z0;

    .line 107
    .line 108
    const/4 v1, 0x0

    .line 109
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 110
    .line 111
    iput-object v1, p0, Lcom/google/protobuf/p$q$b;->e:Lcom/google/protobuf/z0;

    .line 112
    .line 113
    iget-object v0, p1, Lcom/google/protobuf/p$q;->d:Ljava/util/List;

    .line 114
    .line 115
    iput-object v0, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 116
    .line 117
    iget v2, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 118
    .line 119
    and-int/lit8 v2, v2, -0x3

    .line 120
    .line 121
    iput v2, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 122
    .line 123
    sget-boolean v2, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 124
    .line 125
    if-eqz v2, :cond_5

    .line 126
    .line 127
    new-instance v2, Lcom/google/protobuf/z0;

    .line 128
    .line 129
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    const/4 v5, 0x0

    .line 138
    invoke-direct {v2, v0, v5, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 139
    .line 140
    .line 141
    iput-object v2, p0, Lcom/google/protobuf/p$q$b;->e:Lcom/google/protobuf/z0;

    .line 142
    .line 143
    iput-object v1, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 144
    .line 145
    move-object v1, v2

    .line 146
    :cond_5
    iput-object v1, p0, Lcom/google/protobuf/p$q$b;->e:Lcom/google/protobuf/z0;

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_6
    iget-object v0, p0, Lcom/google/protobuf/p$q$b;->e:Lcom/google/protobuf/z0;

    .line 150
    .line 151
    iget-object v1, p1, Lcom/google/protobuf/p$q;->d:Ljava/util/List;

    .line 152
    .line 153
    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 154
    .line 155
    .line 156
    :cond_7
    :goto_1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->g(Lcom/google/protobuf/I$e;)V

    .line 157
    .line 158
    .line 159
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 160
    .line 161
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    check-cast p1, Lcom/google/protobuf/p$q$b;

    .line 166
    .line 167
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 168
    .line 169
    .line 170
    return-void
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 1

    .line 5
    instance-of v0, p1, Lcom/google/protobuf/p$q;

    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Lcom/google/protobuf/p$q;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$q$b;->m(Lcom/google/protobuf/p$q;)V

    return-object p0

    .line 7
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$q$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/b$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$q$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 8
    instance-of v0, p1, Lcom/google/protobuf/p$q;

    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Lcom/google/protobuf/p$q;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$q$b;->m(Lcom/google/protobuf/p$q;)V

    return-object p0

    .line 10
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$q$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$q$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :cond_0
    :goto_0
    if-nez v0, :cond_6

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    const/16 v3, 0x108

    .line 15
    .line 16
    if-eq v1, v3, :cond_5

    .line 17
    .line 18
    const/16 v3, 0x1f3a

    .line 19
    .line 20
    if-eq v1, v3, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/protobuf/I$d;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    :cond_1
    move v0, v2

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_2

    .line 32
    :catch_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_2
    sget-object v1, Lcom/google/protobuf/p$s;->l:Lcom/google/protobuf/p$s$a;

    .line 35
    .line 36
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/google/protobuf/p$s;

    .line 41
    .line 42
    iget-object v2, p0, Lcom/google/protobuf/p$q$b;->e:Lcom/google/protobuf/z0;

    .line 43
    .line 44
    if-nez v2, :cond_4

    .line 45
    .line 46
    iget v2, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 47
    .line 48
    and-int/lit8 v2, v2, 0x2

    .line 49
    .line 50
    if-nez v2, :cond_3

    .line 51
    .line 52
    new-instance v2, Ljava/util/ArrayList;

    .line 53
    .line 54
    iget-object v3, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 55
    .line 56
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 57
    .line 58
    .line 59
    iput-object v2, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 60
    .line 61
    iget v2, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 62
    .line 63
    or-int/lit8 v2, v2, 0x2

    .line 64
    .line 65
    iput v2, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 66
    .line 67
    :cond_3
    iget-object v2, p0, Lcom/google/protobuf/p$q$b;->d:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_4
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    iput-boolean v1, p0, Lcom/google/protobuf/p$q$b;->c:Z

    .line 82
    .line 83
    iget v1, p0, Lcom/google/protobuf/p$q$b;->b:I

    .line 84
    .line 85
    or-int/2addr v1, v2

    .line 86
    iput v1, p0, Lcom/google/protobuf/p$q$b;->b:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 95
    .line 96
    .line 97
    throw p1

    .line 98
    :cond_6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->h(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->h(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$d;->i(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$d;->i(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$q$b;

    return-object p0
.end method
