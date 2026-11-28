.class public final Lcom/google/protobuf/p$m$b;
.super Lcom/google/protobuf/I$d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p$m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$d<",
        "Lcom/google/protobuf/p$m;",
        "Lcom/google/protobuf/p$m$b;",
        ">;"
    }
.end annotation


# instance fields
.field public b:I

.field public c:Z

.field public d:I

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$s;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lcom/google/protobuf/z0;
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
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/protobuf/p$m$b;->d:I

    .line 6
    .line 7
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 10
    .line 11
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
    check-cast p0, Lcom/google/protobuf/p$m$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final bridge synthetic b()Lcom/google/protobuf/I$d;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$m$b;->l()V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final build()Lcom/google/protobuf/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$m$b;->k()Lcom/google/protobuf/p$m;

    move-result-object p0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$m;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$m$b;->k()Lcom/google/protobuf/p$m;

    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/p$m;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$m$b;->k()Lcom/google/protobuf/p$m;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$m$b;->k()Lcom/google/protobuf/p$m;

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
    check-cast p0, Lcom/google/protobuf/p$m$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$m$b;->l()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$m$b;->l()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$m$b;->l()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/p$m$b;->l()V

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$d;->c(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$d;->c(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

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

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$m;->g:Lcom/google/protobuf/p$m;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$m;->g:Lcom/google/protobuf/p$m;

    return-object p0
.end method

.method public final getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->M:Lcom/google/protobuf/q$b;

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
    check-cast p0, Lcom/google/protobuf/p$m$b;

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
    check-cast p0, Lcom/google/protobuf/p$m$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->N:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/google/protobuf/p$m;

    .line 4
    .line 5
    const-class v1, Lcom/google/protobuf/p$m$b;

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
    iget-object v2, p0, Lcom/google/protobuf/p$m$b;->f:Lcom/google/protobuf/z0;

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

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
    iget-object v2, p0, Lcom/google/protobuf/p$m$b;->f:Lcom/google/protobuf/z0;

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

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

.method public final k()Lcom/google/protobuf/p$m;
    .locals 4

    .line 1
    new-instance v0, Lcom/google/protobuf/p$m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/protobuf/I$e;-><init>(Lcom/google/protobuf/I$d;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lcom/google/protobuf/p$m;->c:Z

    .line 8
    .line 9
    iput v1, v0, Lcom/google/protobuf/p$m;->d:I

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    iput-byte v2, v0, Lcom/google/protobuf/p$m;->f:B

    .line 13
    .line 14
    iget-object v2, p0, Lcom/google/protobuf/p$m$b;->f:Lcom/google/protobuf/z0;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    iget v2, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 19
    .line 20
    and-int/lit8 v2, v2, 0x4

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    iget-object v2, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 25
    .line 26
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iput-object v2, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 31
    .line 32
    iget v2, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 33
    .line 34
    and-int/lit8 v2, v2, -0x5

    .line 35
    .line 36
    iput v2, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 37
    .line 38
    :cond_0
    iget-object v2, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 39
    .line 40
    iput-object v2, v0, Lcom/google/protobuf/p$m;->e:Ljava/util/List;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {v2}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iput-object v2, v0, Lcom/google/protobuf/p$m;->e:Ljava/util/List;

    .line 48
    .line 49
    :goto_0
    iget v2, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 50
    .line 51
    if-eqz v2, :cond_4

    .line 52
    .line 53
    and-int/lit8 v3, v2, 0x1

    .line 54
    .line 55
    if-eqz v3, :cond_2

    .line 56
    .line 57
    iget-boolean v1, p0, Lcom/google/protobuf/p$m$b;->c:Z

    .line 58
    .line 59
    iput-boolean v1, v0, Lcom/google/protobuf/p$m;->c:Z

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    :cond_2
    and-int/lit8 v2, v2, 0x2

    .line 63
    .line 64
    if-eqz v2, :cond_3

    .line 65
    .line 66
    iget v2, p0, Lcom/google/protobuf/p$m$b;->d:I

    .line 67
    .line 68
    iput v2, v0, Lcom/google/protobuf/p$m;->d:I

    .line 69
    .line 70
    or-int/lit8 v1, v1, 0x2

    .line 71
    .line 72
    :cond_3
    iget v2, v0, Lcom/google/protobuf/p$m;->b:I

    .line 73
    .line 74
    or-int/2addr v1, v2

    .line 75
    iput v1, v0, Lcom/google/protobuf/p$m;->b:I

    .line 76
    .line 77
    :cond_4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    .line 78
    .line 79
    .line 80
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
    iput v0, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/google/protobuf/p$m$b;->c:Z

    .line 8
    .line 9
    iput v0, p0, Lcom/google/protobuf/p$m$b;->d:I

    .line 10
    .line 11
    iget-object v0, p0, Lcom/google/protobuf/p$m$b;->f:Lcom/google/protobuf/z0;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    iput-object v1, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget v0, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 27
    .line 28
    and-int/lit8 v0, v0, -0x5

    .line 29
    .line 30
    iput v0, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 31
    .line 32
    return-void
.end method

.method public final m(Lcom/google/protobuf/p$m;)V
    .locals 6

    .line 1
    sget-object v0, Lcom/google/protobuf/p$m;->g:Lcom/google/protobuf/p$m;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, Lcom/google/protobuf/p$m;->b:I

    .line 7
    .line 8
    and-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-boolean v0, p1, Lcom/google/protobuf/p$m;->c:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/google/protobuf/p$m$b;->c:Z

    .line 15
    .line 16
    iget v0, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    iput v0, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p1}, Lcom/google/protobuf/p$m;->b()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    iget v0, p1, Lcom/google/protobuf/p$m;->d:I

    .line 32
    .line 33
    invoke-static {v0}, Lcom/google/protobuf/p$m$c;->a(I)Lcom/google/protobuf/p$m$c;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    sget-object v0, Lcom/google/protobuf/p$m$c;->IDEMPOTENCY_UNKNOWN:Lcom/google/protobuf/p$m$c;

    .line 40
    .line 41
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    iget v1, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x2

    .line 47
    .line 48
    iput v1, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/google/protobuf/p$m$c;->getNumber()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iput v0, p0, Lcom/google/protobuf/p$m$b;->d:I

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 57
    .line 58
    .line 59
    :cond_3
    iget-object v0, p0, Lcom/google/protobuf/p$m$b;->f:Lcom/google/protobuf/z0;

    .line 60
    .line 61
    if-nez v0, :cond_6

    .line 62
    .line 63
    iget-object v0, p1, Lcom/google/protobuf/p$m;->e:Ljava/util/List;

    .line 64
    .line 65
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_9

    .line 70
    .line 71
    iget-object v0, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 72
    .line 73
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_4

    .line 78
    .line 79
    iget-object v0, p1, Lcom/google/protobuf/p$m;->e:Ljava/util/List;

    .line 80
    .line 81
    iput-object v0, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 82
    .line 83
    iget v0, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 84
    .line 85
    and-int/lit8 v0, v0, -0x5

    .line 86
    .line 87
    iput v0, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    iget v0, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 91
    .line 92
    and-int/lit8 v0, v0, 0x4

    .line 93
    .line 94
    if-nez v0, :cond_5

    .line 95
    .line 96
    new-instance v0, Ljava/util/ArrayList;

    .line 97
    .line 98
    iget-object v1, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 99
    .line 100
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 101
    .line 102
    .line 103
    iput-object v0, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 104
    .line 105
    iget v0, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 106
    .line 107
    or-int/lit8 v0, v0, 0x4

    .line 108
    .line 109
    iput v0, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 110
    .line 111
    :cond_5
    iget-object v0, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 112
    .line 113
    iget-object v1, p1, Lcom/google/protobuf/p$m;->e:Ljava/util/List;

    .line 114
    .line 115
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 116
    .line 117
    .line 118
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_6
    iget-object v0, p1, Lcom/google/protobuf/p$m;->e:Ljava/util/List;

    .line 123
    .line 124
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-nez v0, :cond_9

    .line 129
    .line 130
    iget-object v0, p0, Lcom/google/protobuf/p$m$b;->f:Lcom/google/protobuf/z0;

    .line 131
    .line 132
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 133
    .line 134
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_8

    .line 139
    .line 140
    iget-object v0, p0, Lcom/google/protobuf/p$m$b;->f:Lcom/google/protobuf/z0;

    .line 141
    .line 142
    const/4 v1, 0x0

    .line 143
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 144
    .line 145
    iput-object v1, p0, Lcom/google/protobuf/p$m$b;->f:Lcom/google/protobuf/z0;

    .line 146
    .line 147
    iget-object v0, p1, Lcom/google/protobuf/p$m;->e:Ljava/util/List;

    .line 148
    .line 149
    iput-object v0, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 150
    .line 151
    iget v2, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 152
    .line 153
    and-int/lit8 v2, v2, -0x5

    .line 154
    .line 155
    iput v2, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 156
    .line 157
    sget-boolean v2, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 158
    .line 159
    if-eqz v2, :cond_7

    .line 160
    .line 161
    new-instance v2, Lcom/google/protobuf/z0;

    .line 162
    .line 163
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    const/4 v5, 0x0

    .line 172
    invoke-direct {v2, v0, v5, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 173
    .line 174
    .line 175
    iput-object v2, p0, Lcom/google/protobuf/p$m$b;->f:Lcom/google/protobuf/z0;

    .line 176
    .line 177
    iput-object v1, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 178
    .line 179
    move-object v1, v2

    .line 180
    :cond_7
    iput-object v1, p0, Lcom/google/protobuf/p$m$b;->f:Lcom/google/protobuf/z0;

    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_8
    iget-object v0, p0, Lcom/google/protobuf/p$m$b;->f:Lcom/google/protobuf/z0;

    .line 184
    .line 185
    iget-object v1, p1, Lcom/google/protobuf/p$m;->e:Ljava/util/List;

    .line 186
    .line 187
    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 188
    .line 189
    .line 190
    :cond_9
    :goto_1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->g(Lcom/google/protobuf/I$e;)V

    .line 191
    .line 192
    .line 193
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 194
    .line 195
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    check-cast p1, Lcom/google/protobuf/p$m$b;

    .line 200
    .line 201
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 202
    .line 203
    .line 204
    return-void
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 1

    .line 5
    instance-of v0, p1, Lcom/google/protobuf/p$m;

    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Lcom/google/protobuf/p$m;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$m$b;->m(Lcom/google/protobuf/p$m;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$m$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$m$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 8
    instance-of v0, p1, Lcom/google/protobuf/p$m;

    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Lcom/google/protobuf/p$m;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$m$b;->m(Lcom/google/protobuf/p$m;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$m$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$m$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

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
    if-nez v0, :cond_8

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
    if-eq v1, v3, :cond_7

    .line 17
    .line 18
    const/16 v3, 0x110

    .line 19
    .line 20
    if-eq v1, v3, :cond_5

    .line 21
    .line 22
    const/16 v3, 0x1f3a

    .line 23
    .line 24
    if-eq v1, v3, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/protobuf/I$d;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_0

    .line 31
    .line 32
    :cond_1
    move v0, v2

    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_2

    .line 36
    :catch_0
    move-exception p1

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    sget-object v1, Lcom/google/protobuf/p$s;->l:Lcom/google/protobuf/p$s$a;

    .line 39
    .line 40
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Lcom/google/protobuf/p$s;

    .line 45
    .line 46
    iget-object v2, p0, Lcom/google/protobuf/p$m$b;->f:Lcom/google/protobuf/z0;

    .line 47
    .line 48
    if-nez v2, :cond_4

    .line 49
    .line 50
    iget v2, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 51
    .line 52
    and-int/lit8 v2, v2, 0x4

    .line 53
    .line 54
    if-nez v2, :cond_3

    .line 55
    .line 56
    new-instance v2, Ljava/util/ArrayList;

    .line 57
    .line 58
    iget-object v3, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 59
    .line 60
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 61
    .line 62
    .line 63
    iput-object v2, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 64
    .line 65
    iget v2, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 66
    .line 67
    or-int/lit8 v2, v2, 0x4

    .line 68
    .line 69
    iput v2, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 70
    .line 71
    :cond_3
    iget-object v2, p0, Lcom/google/protobuf/p$m$b;->e:Ljava/util/List;

    .line 72
    .line 73
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_4
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-static {v1}, Lcom/google/protobuf/p$m$c;->a(I)Lcom/google/protobuf/p$m$c;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    if-nez v2, :cond_6

    .line 90
    .line 91
    const/16 v2, 0x22

    .line 92
    .line 93
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_6
    iput v1, p0, Lcom/google/protobuf/p$m$b;->d:I

    .line 98
    .line 99
    iget v1, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 100
    .line 101
    or-int/lit8 v1, v1, 0x2

    .line 102
    .line 103
    iput v1, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    iput-boolean v1, p0, Lcom/google/protobuf/p$m$b;->c:Z

    .line 111
    .line 112
    iget v1, p0, Lcom/google/protobuf/p$m$b;->b:I

    .line 113
    .line 114
    or-int/2addr v1, v2

    .line 115
    iput v1, p0, Lcom/google/protobuf/p$m$b;->b:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 123
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 124
    .line 125
    .line 126
    throw p1

    .line 127
    :cond_8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 128
    .line 129
    .line 130
    return-void
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->h(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->h(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$d;->i(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$d;->i(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$m$b;

    return-object p0
.end method
