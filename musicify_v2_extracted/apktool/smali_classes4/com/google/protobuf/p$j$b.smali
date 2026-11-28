.class public final Lcom/google/protobuf/p$j$b;
.super Lcom/google/protobuf/I$d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p$j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$d<",
        "Lcom/google/protobuf/p$j;",
        "Lcom/google/protobuf/p$j$b;",
        ">;"
    }
.end annotation


# instance fields
.field public H:Z

.field public L:Z

.field public M:Ljava/io/Serializable;

.field public Q:Ljava/io/Serializable;

.field public T:Ljava/io/Serializable;

.field public U:Ljava/io/Serializable;

.field public V:Ljava/io/Serializable;

.field public W:Ljava/io/Serializable;

.field public X:Ljava/io/Serializable;

.field public Y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$s;",
            ">;"
        }
    .end annotation
.end field

.field public Z:Lcom/google/protobuf/z0;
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

.field public b:I

.field public c:Ljava/io/Serializable;

.field public d:Ljava/io/Serializable;

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:I

.field public j:Ljava/io/Serializable;

.field public k:Z

.field public l:Z

.field public x:Z

.field public y:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I$d;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->c:Ljava/io/Serializable;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->d:Ljava/io/Serializable;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    iput v1, p0, Lcom/google/protobuf/p$j$b;->h:I

    .line 12
    .line 13
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->j:Ljava/io/Serializable;

    .line 14
    .line 15
    iput-boolean v1, p0, Lcom/google/protobuf/p$j$b;->L:Z

    .line 16
    .line 17
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->M:Ljava/io/Serializable;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->Q:Ljava/io/Serializable;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->T:Ljava/io/Serializable;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->U:Ljava/io/Serializable;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->V:Ljava/io/Serializable;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->W:Ljava/io/Serializable;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->X:Ljava/io/Serializable;

    .line 30
    .line 31
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 34
    .line 35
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
    check-cast p0, Lcom/google/protobuf/p$j$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final bridge synthetic b()Lcom/google/protobuf/I$d;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$j$b;->l()V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final build()Lcom/google/protobuf/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$j$b;->k()Lcom/google/protobuf/p$j;

    move-result-object p0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$j;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$j$b;->k()Lcom/google/protobuf/p$j;

    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/p$j;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$j$b;->k()Lcom/google/protobuf/p$j;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$j$b;->k()Lcom/google/protobuf/p$j;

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
    check-cast p0, Lcom/google/protobuf/p$j$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$j$b;->l()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$j$b;->l()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$j$b;->l()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/p$j$b;->l()V

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$d;->c(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$d;->c(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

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

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$j;->a0:Lcom/google/protobuf/p$j;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$j;->a0:Lcom/google/protobuf/p$j;

    return-object p0
.end method

.method public final getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->y:Lcom/google/protobuf/q$b;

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
    check-cast p0, Lcom/google/protobuf/p$j$b;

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
    check-cast p0, Lcom/google/protobuf/p$j$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->z:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/google/protobuf/p$j;

    .line 4
    .line 5
    const-class v1, Lcom/google/protobuf/p$j$b;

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
    iget-object v2, p0, Lcom/google/protobuf/p$j$b;->Z:Lcom/google/protobuf/z0;

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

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
    iget-object v2, p0, Lcom/google/protobuf/p$j$b;->Z:Lcom/google/protobuf/z0;

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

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

.method public final k()Lcom/google/protobuf/p$j;
    .locals 5

    .line 1
    new-instance v0, Lcom/google/protobuf/p$j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/protobuf/I$e;-><init>(Lcom/google/protobuf/I$d;)V

    .line 4
    .line 5
    .line 6
    const-string v1, ""

    .line 7
    .line 8
    iput-object v1, v0, Lcom/google/protobuf/p$j;->c:Ljava/io/Serializable;

    .line 9
    .line 10
    iput-object v1, v0, Lcom/google/protobuf/p$j;->d:Ljava/io/Serializable;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    iput-boolean v2, v0, Lcom/google/protobuf/p$j;->e:Z

    .line 14
    .line 15
    iput-boolean v2, v0, Lcom/google/protobuf/p$j;->f:Z

    .line 16
    .line 17
    iput-boolean v2, v0, Lcom/google/protobuf/p$j;->g:Z

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    iput v3, v0, Lcom/google/protobuf/p$j;->h:I

    .line 21
    .line 22
    iput-object v1, v0, Lcom/google/protobuf/p$j;->j:Ljava/io/Serializable;

    .line 23
    .line 24
    iput-boolean v2, v0, Lcom/google/protobuf/p$j;->k:Z

    .line 25
    .line 26
    iput-boolean v2, v0, Lcom/google/protobuf/p$j;->l:Z

    .line 27
    .line 28
    iput-boolean v2, v0, Lcom/google/protobuf/p$j;->x:Z

    .line 29
    .line 30
    iput-boolean v2, v0, Lcom/google/protobuf/p$j;->y:Z

    .line 31
    .line 32
    iput-boolean v2, v0, Lcom/google/protobuf/p$j;->H:Z

    .line 33
    .line 34
    iput-boolean v3, v0, Lcom/google/protobuf/p$j;->L:Z

    .line 35
    .line 36
    iput-object v1, v0, Lcom/google/protobuf/p$j;->M:Ljava/io/Serializable;

    .line 37
    .line 38
    iput-object v1, v0, Lcom/google/protobuf/p$j;->Q:Ljava/io/Serializable;

    .line 39
    .line 40
    iput-object v1, v0, Lcom/google/protobuf/p$j;->T:Ljava/io/Serializable;

    .line 41
    .line 42
    iput-object v1, v0, Lcom/google/protobuf/p$j;->U:Ljava/io/Serializable;

    .line 43
    .line 44
    iput-object v1, v0, Lcom/google/protobuf/p$j;->V:Ljava/io/Serializable;

    .line 45
    .line 46
    iput-object v1, v0, Lcom/google/protobuf/p$j;->W:Ljava/io/Serializable;

    .line 47
    .line 48
    iput-object v1, v0, Lcom/google/protobuf/p$j;->X:Ljava/io/Serializable;

    .line 49
    .line 50
    const/4 v1, -0x1

    .line 51
    iput-byte v1, v0, Lcom/google/protobuf/p$j;->Z:B

    .line 52
    .line 53
    iget-object v1, p0, Lcom/google/protobuf/p$j$b;->Z:Lcom/google/protobuf/z0;

    .line 54
    .line 55
    if-nez v1, :cond_1

    .line 56
    .line 57
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 58
    .line 59
    const/high16 v4, 0x100000

    .line 60
    .line 61
    and-int/2addr v1, v4

    .line 62
    if-eqz v1, :cond_0

    .line 63
    .line 64
    iget-object v1, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 65
    .line 66
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 71
    .line 72
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 73
    .line 74
    const v4, -0x100001

    .line 75
    .line 76
    .line 77
    and-int/2addr v1, v4

    .line 78
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 79
    .line 80
    :cond_0
    iget-object v1, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 81
    .line 82
    iput-object v1, v0, Lcom/google/protobuf/p$j;->Y:Ljava/util/List;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    invoke-virtual {v1}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iput-object v1, v0, Lcom/google/protobuf/p$j;->Y:Ljava/util/List;

    .line 90
    .line 91
    :goto_0
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 92
    .line 93
    if-eqz v1, :cond_16

    .line 94
    .line 95
    and-int/lit8 v4, v1, 0x1

    .line 96
    .line 97
    if-eqz v4, :cond_2

    .line 98
    .line 99
    iget-object v2, p0, Lcom/google/protobuf/p$j$b;->c:Ljava/io/Serializable;

    .line 100
    .line 101
    iput-object v2, v0, Lcom/google/protobuf/p$j;->c:Ljava/io/Serializable;

    .line 102
    .line 103
    move v2, v3

    .line 104
    :cond_2
    and-int/lit8 v3, v1, 0x2

    .line 105
    .line 106
    if-eqz v3, :cond_3

    .line 107
    .line 108
    iget-object v3, p0, Lcom/google/protobuf/p$j$b;->d:Ljava/io/Serializable;

    .line 109
    .line 110
    iput-object v3, v0, Lcom/google/protobuf/p$j;->d:Ljava/io/Serializable;

    .line 111
    .line 112
    or-int/lit8 v2, v2, 0x2

    .line 113
    .line 114
    :cond_3
    and-int/lit8 v3, v1, 0x4

    .line 115
    .line 116
    if-eqz v3, :cond_4

    .line 117
    .line 118
    iget-boolean v3, p0, Lcom/google/protobuf/p$j$b;->e:Z

    .line 119
    .line 120
    iput-boolean v3, v0, Lcom/google/protobuf/p$j;->e:Z

    .line 121
    .line 122
    or-int/lit8 v2, v2, 0x4

    .line 123
    .line 124
    :cond_4
    and-int/lit8 v3, v1, 0x8

    .line 125
    .line 126
    if-eqz v3, :cond_5

    .line 127
    .line 128
    iget-boolean v3, p0, Lcom/google/protobuf/p$j$b;->f:Z

    .line 129
    .line 130
    iput-boolean v3, v0, Lcom/google/protobuf/p$j;->f:Z

    .line 131
    .line 132
    or-int/lit8 v2, v2, 0x8

    .line 133
    .line 134
    :cond_5
    and-int/lit8 v3, v1, 0x10

    .line 135
    .line 136
    if-eqz v3, :cond_6

    .line 137
    .line 138
    iget-boolean v3, p0, Lcom/google/protobuf/p$j$b;->g:Z

    .line 139
    .line 140
    iput-boolean v3, v0, Lcom/google/protobuf/p$j;->g:Z

    .line 141
    .line 142
    or-int/lit8 v2, v2, 0x10

    .line 143
    .line 144
    :cond_6
    and-int/lit8 v3, v1, 0x20

    .line 145
    .line 146
    if-eqz v3, :cond_7

    .line 147
    .line 148
    iget v3, p0, Lcom/google/protobuf/p$j$b;->h:I

    .line 149
    .line 150
    iput v3, v0, Lcom/google/protobuf/p$j;->h:I

    .line 151
    .line 152
    or-int/lit8 v2, v2, 0x20

    .line 153
    .line 154
    :cond_7
    and-int/lit8 v3, v1, 0x40

    .line 155
    .line 156
    if-eqz v3, :cond_8

    .line 157
    .line 158
    iget-object v3, p0, Lcom/google/protobuf/p$j$b;->j:Ljava/io/Serializable;

    .line 159
    .line 160
    iput-object v3, v0, Lcom/google/protobuf/p$j;->j:Ljava/io/Serializable;

    .line 161
    .line 162
    or-int/lit8 v2, v2, 0x40

    .line 163
    .line 164
    :cond_8
    and-int/lit16 v3, v1, 0x80

    .line 165
    .line 166
    if-eqz v3, :cond_9

    .line 167
    .line 168
    iget-boolean v3, p0, Lcom/google/protobuf/p$j$b;->k:Z

    .line 169
    .line 170
    iput-boolean v3, v0, Lcom/google/protobuf/p$j;->k:Z

    .line 171
    .line 172
    or-int/lit16 v2, v2, 0x80

    .line 173
    .line 174
    :cond_9
    and-int/lit16 v3, v1, 0x100

    .line 175
    .line 176
    if-eqz v3, :cond_a

    .line 177
    .line 178
    iget-boolean v3, p0, Lcom/google/protobuf/p$j$b;->l:Z

    .line 179
    .line 180
    iput-boolean v3, v0, Lcom/google/protobuf/p$j;->l:Z

    .line 181
    .line 182
    or-int/lit16 v2, v2, 0x100

    .line 183
    .line 184
    :cond_a
    and-int/lit16 v3, v1, 0x200

    .line 185
    .line 186
    if-eqz v3, :cond_b

    .line 187
    .line 188
    iget-boolean v3, p0, Lcom/google/protobuf/p$j$b;->x:Z

    .line 189
    .line 190
    iput-boolean v3, v0, Lcom/google/protobuf/p$j;->x:Z

    .line 191
    .line 192
    or-int/lit16 v2, v2, 0x200

    .line 193
    .line 194
    :cond_b
    and-int/lit16 v3, v1, 0x400

    .line 195
    .line 196
    if-eqz v3, :cond_c

    .line 197
    .line 198
    iget-boolean v3, p0, Lcom/google/protobuf/p$j$b;->y:Z

    .line 199
    .line 200
    iput-boolean v3, v0, Lcom/google/protobuf/p$j;->y:Z

    .line 201
    .line 202
    or-int/lit16 v2, v2, 0x400

    .line 203
    .line 204
    :cond_c
    and-int/lit16 v3, v1, 0x800

    .line 205
    .line 206
    if-eqz v3, :cond_d

    .line 207
    .line 208
    iget-boolean v3, p0, Lcom/google/protobuf/p$j$b;->H:Z

    .line 209
    .line 210
    iput-boolean v3, v0, Lcom/google/protobuf/p$j;->H:Z

    .line 211
    .line 212
    or-int/lit16 v2, v2, 0x800

    .line 213
    .line 214
    :cond_d
    and-int/lit16 v3, v1, 0x1000

    .line 215
    .line 216
    if-eqz v3, :cond_e

    .line 217
    .line 218
    iget-boolean v3, p0, Lcom/google/protobuf/p$j$b;->L:Z

    .line 219
    .line 220
    iput-boolean v3, v0, Lcom/google/protobuf/p$j;->L:Z

    .line 221
    .line 222
    or-int/lit16 v2, v2, 0x1000

    .line 223
    .line 224
    :cond_e
    and-int/lit16 v3, v1, 0x2000

    .line 225
    .line 226
    if-eqz v3, :cond_f

    .line 227
    .line 228
    iget-object v3, p0, Lcom/google/protobuf/p$j$b;->M:Ljava/io/Serializable;

    .line 229
    .line 230
    iput-object v3, v0, Lcom/google/protobuf/p$j;->M:Ljava/io/Serializable;

    .line 231
    .line 232
    or-int/lit16 v2, v2, 0x2000

    .line 233
    .line 234
    :cond_f
    and-int/lit16 v3, v1, 0x4000

    .line 235
    .line 236
    if-eqz v3, :cond_10

    .line 237
    .line 238
    iget-object v3, p0, Lcom/google/protobuf/p$j$b;->Q:Ljava/io/Serializable;

    .line 239
    .line 240
    iput-object v3, v0, Lcom/google/protobuf/p$j;->Q:Ljava/io/Serializable;

    .line 241
    .line 242
    or-int/lit16 v2, v2, 0x4000

    .line 243
    .line 244
    :cond_10
    const v3, 0x8000

    .line 245
    .line 246
    .line 247
    and-int v4, v1, v3

    .line 248
    .line 249
    if-eqz v4, :cond_11

    .line 250
    .line 251
    iget-object v4, p0, Lcom/google/protobuf/p$j$b;->T:Ljava/io/Serializable;

    .line 252
    .line 253
    iput-object v4, v0, Lcom/google/protobuf/p$j;->T:Ljava/io/Serializable;

    .line 254
    .line 255
    or-int/2addr v2, v3

    .line 256
    :cond_11
    const/high16 v3, 0x10000

    .line 257
    .line 258
    and-int v4, v1, v3

    .line 259
    .line 260
    if-eqz v4, :cond_12

    .line 261
    .line 262
    iget-object v4, p0, Lcom/google/protobuf/p$j$b;->U:Ljava/io/Serializable;

    .line 263
    .line 264
    iput-object v4, v0, Lcom/google/protobuf/p$j;->U:Ljava/io/Serializable;

    .line 265
    .line 266
    or-int/2addr v2, v3

    .line 267
    :cond_12
    const/high16 v3, 0x20000

    .line 268
    .line 269
    and-int v4, v1, v3

    .line 270
    .line 271
    if-eqz v4, :cond_13

    .line 272
    .line 273
    iget-object v4, p0, Lcom/google/protobuf/p$j$b;->V:Ljava/io/Serializable;

    .line 274
    .line 275
    iput-object v4, v0, Lcom/google/protobuf/p$j;->V:Ljava/io/Serializable;

    .line 276
    .line 277
    or-int/2addr v2, v3

    .line 278
    :cond_13
    const/high16 v3, 0x40000

    .line 279
    .line 280
    and-int v4, v1, v3

    .line 281
    .line 282
    if-eqz v4, :cond_14

    .line 283
    .line 284
    iget-object v4, p0, Lcom/google/protobuf/p$j$b;->W:Ljava/io/Serializable;

    .line 285
    .line 286
    iput-object v4, v0, Lcom/google/protobuf/p$j;->W:Ljava/io/Serializable;

    .line 287
    .line 288
    or-int/2addr v2, v3

    .line 289
    :cond_14
    const/high16 v3, 0x80000

    .line 290
    .line 291
    and-int/2addr v1, v3

    .line 292
    if-eqz v1, :cond_15

    .line 293
    .line 294
    iget-object v1, p0, Lcom/google/protobuf/p$j$b;->X:Ljava/io/Serializable;

    .line 295
    .line 296
    iput-object v1, v0, Lcom/google/protobuf/p$j;->X:Ljava/io/Serializable;

    .line 297
    .line 298
    or-int/2addr v2, v3

    .line 299
    :cond_15
    iget v1, v0, Lcom/google/protobuf/p$j;->b:I

    .line 300
    .line 301
    or-int/2addr v1, v2

    .line 302
    iput v1, v0, Lcom/google/protobuf/p$j;->b:I

    .line 303
    .line 304
    :cond_16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    .line 305
    .line 306
    .line 307
    return-object v0
.end method

.method public final l()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$d;->b()Lcom/google/protobuf/I$d;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 6
    .line 7
    const-string v1, ""

    .line 8
    .line 9
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->c:Ljava/io/Serializable;

    .line 10
    .line 11
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->d:Ljava/io/Serializable;

    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->e:Z

    .line 14
    .line 15
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->f:Z

    .line 16
    .line 17
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->g:Z

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    iput v2, p0, Lcom/google/protobuf/p$j$b;->h:I

    .line 21
    .line 22
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->j:Ljava/io/Serializable;

    .line 23
    .line 24
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->k:Z

    .line 25
    .line 26
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->l:Z

    .line 27
    .line 28
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->x:Z

    .line 29
    .line 30
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->y:Z

    .line 31
    .line 32
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->H:Z

    .line 33
    .line 34
    iput-boolean v2, p0, Lcom/google/protobuf/p$j$b;->L:Z

    .line 35
    .line 36
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->M:Ljava/io/Serializable;

    .line 37
    .line 38
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->Q:Ljava/io/Serializable;

    .line 39
    .line 40
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->T:Ljava/io/Serializable;

    .line 41
    .line 42
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->U:Ljava/io/Serializable;

    .line 43
    .line 44
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->V:Ljava/io/Serializable;

    .line 45
    .line 46
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->W:Ljava/io/Serializable;

    .line 47
    .line 48
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->X:Ljava/io/Serializable;

    .line 49
    .line 50
    iget-object v0, p0, Lcom/google/protobuf/p$j$b;->Z:Lcom/google/protobuf/z0;

    .line 51
    .line 52
    if-nez v0, :cond_0

    .line 53
    .line 54
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 55
    .line 56
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    const/4 v1, 0x0

    .line 60
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 63
    .line 64
    .line 65
    :goto_0
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 66
    .line 67
    const v1, -0x100001

    .line 68
    .line 69
    .line 70
    and-int/2addr v0, v1

    .line 71
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 72
    .line 73
    return-void
.end method

.method public final m(Lcom/google/protobuf/p$j;)V
    .locals 6

    .line 1
    sget-object v0, Lcom/google/protobuf/p$j;->a0:Lcom/google/protobuf/p$j;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, Lcom/google/protobuf/p$j;->b:I

    .line 7
    .line 8
    and-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p1, Lcom/google/protobuf/p$j;->c:Ljava/io/Serializable;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->c:Ljava/io/Serializable;

    .line 15
    .line 16
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->t()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget-object v0, p1, Lcom/google/protobuf/p$j;->d:Ljava/io/Serializable;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->d:Ljava/io/Serializable;

    .line 34
    .line 35
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 36
    .line 37
    or-int/lit8 v0, v0, 0x2

    .line 38
    .line 39
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->s()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    iget-boolean v0, p1, Lcom/google/protobuf/p$j;->e:Z

    .line 51
    .line 52
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->e:Z

    .line 53
    .line 54
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 55
    .line 56
    or-int/lit8 v0, v0, 0x4

    .line 57
    .line 58
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 61
    .line 62
    .line 63
    :cond_3
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->q()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    iget-boolean v0, p1, Lcom/google/protobuf/p$j;->f:Z

    .line 70
    .line 71
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->f:Z

    .line 72
    .line 73
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 74
    .line 75
    or-int/lit8 v0, v0, 0x8

    .line 76
    .line 77
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 80
    .line 81
    .line 82
    :cond_4
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->u()Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_5

    .line 87
    .line 88
    iget-boolean v0, p1, Lcom/google/protobuf/p$j;->g:Z

    .line 89
    .line 90
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->g:Z

    .line 91
    .line 92
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 93
    .line 94
    or-int/lit8 v0, v0, 0x10

    .line 95
    .line 96
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 99
    .line 100
    .line 101
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->w()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_7

    .line 106
    .line 107
    iget v0, p1, Lcom/google/protobuf/p$j;->h:I

    .line 108
    .line 109
    invoke-static {v0}, Lcom/google/protobuf/p$j$c;->a(I)Lcom/google/protobuf/p$j$c;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-nez v0, :cond_6

    .line 114
    .line 115
    sget-object v0, Lcom/google/protobuf/p$j$c;->SPEED:Lcom/google/protobuf/p$j$c;

    .line 116
    .line 117
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 121
    .line 122
    or-int/lit8 v1, v1, 0x20

    .line 123
    .line 124
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 125
    .line 126
    invoke-virtual {v0}, Lcom/google/protobuf/p$j$c;->getNumber()I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    iput v0, p0, Lcom/google/protobuf/p$j$b;->h:I

    .line 131
    .line 132
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 133
    .line 134
    .line 135
    :cond_7
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->p()Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_8

    .line 140
    .line 141
    iget-object v0, p1, Lcom/google/protobuf/p$j;->j:Ljava/io/Serializable;

    .line 142
    .line 143
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->j:Ljava/io/Serializable;

    .line 144
    .line 145
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 146
    .line 147
    or-int/lit8 v0, v0, 0x40

    .line 148
    .line 149
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 152
    .line 153
    .line 154
    :cond_8
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->m()Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_9

    .line 159
    .line 160
    iget-boolean v0, p1, Lcom/google/protobuf/p$j;->k:Z

    .line 161
    .line 162
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->k:Z

    .line 163
    .line 164
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 165
    .line 166
    or-int/lit16 v0, v0, 0x80

    .line 167
    .line 168
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 169
    .line 170
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 171
    .line 172
    .line 173
    :cond_9
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->r()Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_a

    .line 178
    .line 179
    iget-boolean v0, p1, Lcom/google/protobuf/p$j;->l:Z

    .line 180
    .line 181
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->l:Z

    .line 182
    .line 183
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 184
    .line 185
    or-int/lit16 v0, v0, 0x100

    .line 186
    .line 187
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 188
    .line 189
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 190
    .line 191
    .line 192
    :cond_a
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->B()Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_b

    .line 197
    .line 198
    iget-boolean v0, p1, Lcom/google/protobuf/p$j;->x:Z

    .line 199
    .line 200
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->x:Z

    .line 201
    .line 202
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 203
    .line 204
    or-int/lit16 v0, v0, 0x200

    .line 205
    .line 206
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 207
    .line 208
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 209
    .line 210
    .line 211
    :cond_b
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->y()Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_c

    .line 216
    .line 217
    iget-boolean v0, p1, Lcom/google/protobuf/p$j;->y:Z

    .line 218
    .line 219
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->y:Z

    .line 220
    .line 221
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 222
    .line 223
    or-int/lit16 v0, v0, 0x400

    .line 224
    .line 225
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 226
    .line 227
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 228
    .line 229
    .line 230
    :cond_c
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->o()Z

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    if-eqz v0, :cond_d

    .line 235
    .line 236
    iget-boolean v0, p1, Lcom/google/protobuf/p$j;->H:Z

    .line 237
    .line 238
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->H:Z

    .line 239
    .line 240
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 241
    .line 242
    or-int/lit16 v0, v0, 0x800

    .line 243
    .line 244
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 245
    .line 246
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 247
    .line 248
    .line 249
    :cond_d
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->l()Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_e

    .line 254
    .line 255
    iget-boolean v0, p1, Lcom/google/protobuf/p$j;->L:Z

    .line 256
    .line 257
    iput-boolean v0, p0, Lcom/google/protobuf/p$j$b;->L:Z

    .line 258
    .line 259
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 260
    .line 261
    or-int/lit16 v0, v0, 0x1000

    .line 262
    .line 263
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 264
    .line 265
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 266
    .line 267
    .line 268
    :cond_e
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->v()Z

    .line 269
    .line 270
    .line 271
    move-result v0

    .line 272
    if-eqz v0, :cond_f

    .line 273
    .line 274
    iget-object v0, p1, Lcom/google/protobuf/p$j;->M:Ljava/io/Serializable;

    .line 275
    .line 276
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->M:Ljava/io/Serializable;

    .line 277
    .line 278
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 279
    .line 280
    or-int/lit16 v0, v0, 0x2000

    .line 281
    .line 282
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 283
    .line 284
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 285
    .line 286
    .line 287
    :cond_f
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->n()Z

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    if-eqz v0, :cond_10

    .line 292
    .line 293
    iget-object v0, p1, Lcom/google/protobuf/p$j;->Q:Ljava/io/Serializable;

    .line 294
    .line 295
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->Q:Ljava/io/Serializable;

    .line 296
    .line 297
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 298
    .line 299
    or-int/lit16 v0, v0, 0x4000

    .line 300
    .line 301
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 302
    .line 303
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 304
    .line 305
    .line 306
    :cond_10
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->D()Z

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    if-eqz v0, :cond_11

    .line 311
    .line 312
    iget-object v0, p1, Lcom/google/protobuf/p$j;->T:Ljava/io/Serializable;

    .line 313
    .line 314
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->T:Ljava/io/Serializable;

    .line 315
    .line 316
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 317
    .line 318
    const v1, 0x8000

    .line 319
    .line 320
    .line 321
    or-int/2addr v0, v1

    .line 322
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 323
    .line 324
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 325
    .line 326
    .line 327
    :cond_11
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->x()Z

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    if-eqz v0, :cond_12

    .line 332
    .line 333
    iget-object v0, p1, Lcom/google/protobuf/p$j;->U:Ljava/io/Serializable;

    .line 334
    .line 335
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->U:Ljava/io/Serializable;

    .line 336
    .line 337
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 338
    .line 339
    const/high16 v1, 0x10000

    .line 340
    .line 341
    or-int/2addr v0, v1

    .line 342
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 343
    .line 344
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 345
    .line 346
    .line 347
    :cond_12
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->A()Z

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    if-eqz v0, :cond_13

    .line 352
    .line 353
    iget-object v0, p1, Lcom/google/protobuf/p$j;->V:Ljava/io/Serializable;

    .line 354
    .line 355
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->V:Ljava/io/Serializable;

    .line 356
    .line 357
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 358
    .line 359
    const/high16 v1, 0x20000

    .line 360
    .line 361
    or-int/2addr v0, v1

    .line 362
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 363
    .line 364
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 365
    .line 366
    .line 367
    :cond_13
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->z()Z

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    if-eqz v0, :cond_14

    .line 372
    .line 373
    iget-object v0, p1, Lcom/google/protobuf/p$j;->W:Ljava/io/Serializable;

    .line 374
    .line 375
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->W:Ljava/io/Serializable;

    .line 376
    .line 377
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 378
    .line 379
    const/high16 v1, 0x40000

    .line 380
    .line 381
    or-int/2addr v0, v1

    .line 382
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 383
    .line 384
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 385
    .line 386
    .line 387
    :cond_14
    invoke-virtual {p1}, Lcom/google/protobuf/p$j;->C()Z

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    if-eqz v0, :cond_15

    .line 392
    .line 393
    iget-object v0, p1, Lcom/google/protobuf/p$j;->X:Ljava/io/Serializable;

    .line 394
    .line 395
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->X:Ljava/io/Serializable;

    .line 396
    .line 397
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 398
    .line 399
    const/high16 v1, 0x80000

    .line 400
    .line 401
    or-int/2addr v0, v1

    .line 402
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 403
    .line 404
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 405
    .line 406
    .line 407
    :cond_15
    iget-object v0, p0, Lcom/google/protobuf/p$j$b;->Z:Lcom/google/protobuf/z0;

    .line 408
    .line 409
    const v1, -0x100001

    .line 410
    .line 411
    .line 412
    if-nez v0, :cond_18

    .line 413
    .line 414
    iget-object v0, p1, Lcom/google/protobuf/p$j;->Y:Ljava/util/List;

    .line 415
    .line 416
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    if-nez v0, :cond_1b

    .line 421
    .line 422
    iget-object v0, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 423
    .line 424
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 425
    .line 426
    .line 427
    move-result v0

    .line 428
    if-eqz v0, :cond_16

    .line 429
    .line 430
    iget-object v0, p1, Lcom/google/protobuf/p$j;->Y:Ljava/util/List;

    .line 431
    .line 432
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 433
    .line 434
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 435
    .line 436
    and-int/2addr v0, v1

    .line 437
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 438
    .line 439
    goto :goto_0

    .line 440
    :cond_16
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 441
    .line 442
    const/high16 v1, 0x100000

    .line 443
    .line 444
    and-int/2addr v0, v1

    .line 445
    if-nez v0, :cond_17

    .line 446
    .line 447
    new-instance v0, Ljava/util/ArrayList;

    .line 448
    .line 449
    iget-object v2, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 450
    .line 451
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 452
    .line 453
    .line 454
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 455
    .line 456
    iget v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 457
    .line 458
    or-int/2addr v0, v1

    .line 459
    iput v0, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 460
    .line 461
    :cond_17
    iget-object v0, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 462
    .line 463
    iget-object v1, p1, Lcom/google/protobuf/p$j;->Y:Ljava/util/List;

    .line 464
    .line 465
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 466
    .line 467
    .line 468
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 469
    .line 470
    .line 471
    goto :goto_1

    .line 472
    :cond_18
    iget-object v0, p1, Lcom/google/protobuf/p$j;->Y:Ljava/util/List;

    .line 473
    .line 474
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 475
    .line 476
    .line 477
    move-result v0

    .line 478
    if-nez v0, :cond_1b

    .line 479
    .line 480
    iget-object v0, p0, Lcom/google/protobuf/p$j$b;->Z:Lcom/google/protobuf/z0;

    .line 481
    .line 482
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 483
    .line 484
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 485
    .line 486
    .line 487
    move-result v0

    .line 488
    if-eqz v0, :cond_1a

    .line 489
    .line 490
    iget-object v0, p0, Lcom/google/protobuf/p$j$b;->Z:Lcom/google/protobuf/z0;

    .line 491
    .line 492
    const/4 v2, 0x0

    .line 493
    iput-object v2, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 494
    .line 495
    iput-object v2, p0, Lcom/google/protobuf/p$j$b;->Z:Lcom/google/protobuf/z0;

    .line 496
    .line 497
    iget-object v0, p1, Lcom/google/protobuf/p$j;->Y:Ljava/util/List;

    .line 498
    .line 499
    iput-object v0, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 500
    .line 501
    iget v3, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 502
    .line 503
    and-int/2addr v1, v3

    .line 504
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 505
    .line 506
    sget-boolean v1, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 507
    .line 508
    if-eqz v1, :cond_19

    .line 509
    .line 510
    new-instance v1, Lcom/google/protobuf/z0;

    .line 511
    .line 512
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 513
    .line 514
    .line 515
    move-result-object v3

    .line 516
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 517
    .line 518
    .line 519
    move-result v4

    .line 520
    const/4 v5, 0x0

    .line 521
    invoke-direct {v1, v0, v5, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 522
    .line 523
    .line 524
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->Z:Lcom/google/protobuf/z0;

    .line 525
    .line 526
    iput-object v2, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 527
    .line 528
    move-object v2, v1

    .line 529
    :cond_19
    iput-object v2, p0, Lcom/google/protobuf/p$j$b;->Z:Lcom/google/protobuf/z0;

    .line 530
    .line 531
    goto :goto_1

    .line 532
    :cond_1a
    iget-object v0, p0, Lcom/google/protobuf/p$j$b;->Z:Lcom/google/protobuf/z0;

    .line 533
    .line 534
    iget-object v1, p1, Lcom/google/protobuf/p$j;->Y:Ljava/util/List;

    .line 535
    .line 536
    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 537
    .line 538
    .line 539
    :cond_1b
    :goto_1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->g(Lcom/google/protobuf/I$e;)V

    .line 540
    .line 541
    .line 542
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 543
    .line 544
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    .line 545
    .line 546
    .line 547
    move-result-object p1

    .line 548
    check-cast p1, Lcom/google/protobuf/p$j$b;

    .line 549
    .line 550
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 551
    .line 552
    .line 553
    return-void
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 1

    .line 5
    instance-of v0, p1, Lcom/google/protobuf/p$j;

    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Lcom/google/protobuf/p$j;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$j$b;->m(Lcom/google/protobuf/p$j;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$j$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$j$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 8
    instance-of v0, p1, Lcom/google/protobuf/p$j;

    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Lcom/google/protobuf/p$j;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$j$b;->m(Lcom/google/protobuf/p$j;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$j$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$j$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
    .locals 5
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
    if-nez v0, :cond_4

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
    sparse-switch v1, :sswitch_data_0

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/protobuf/I$d;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    :sswitch_0
    move v0, v2

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :catch_0
    move-exception p1

    .line 27
    goto/16 :goto_1

    .line 28
    .line 29
    :sswitch_1
    sget-object v1, Lcom/google/protobuf/p$s;->l:Lcom/google/protobuf/p$s$a;

    .line 30
    .line 31
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Lcom/google/protobuf/p$s;

    .line 36
    .line 37
    iget-object v2, p0, Lcom/google/protobuf/p$j$b;->Z:Lcom/google/protobuf/z0;

    .line 38
    .line 39
    if-nez v2, :cond_2

    .line 40
    .line 41
    iget v2, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 42
    .line 43
    const/high16 v3, 0x100000

    .line 44
    .line 45
    and-int/2addr v2, v3

    .line 46
    if-nez v2, :cond_1

    .line 47
    .line 48
    new-instance v2, Ljava/util/ArrayList;

    .line 49
    .line 50
    iget-object v4, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 51
    .line 52
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 53
    .line 54
    .line 55
    iput-object v2, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 56
    .line 57
    iget v2, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 58
    .line 59
    or-int/2addr v2, v3

    .line 60
    iput v2, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 61
    .line 62
    :cond_1
    iget-object v2, p0, Lcom/google/protobuf/p$j$b;->Y:Ljava/util/List;

    .line 63
    .line 64
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :sswitch_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->X:Ljava/io/Serializable;

    .line 77
    .line 78
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 79
    .line 80
    const/high16 v2, 0x80000

    .line 81
    .line 82
    or-int/2addr v1, v2

    .line 83
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :sswitch_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->W:Ljava/io/Serializable;

    .line 91
    .line 92
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 93
    .line 94
    const/high16 v2, 0x40000

    .line 95
    .line 96
    or-int/2addr v1, v2

    .line 97
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :sswitch_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    iput-boolean v1, p0, Lcom/google/protobuf/p$j$b;->y:Z

    .line 105
    .line 106
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 107
    .line 108
    or-int/lit16 v1, v1, 0x400

    .line 109
    .line 110
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :sswitch_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->V:Ljava/io/Serializable;

    .line 118
    .line 119
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 120
    .line 121
    const/high16 v2, 0x20000

    .line 122
    .line 123
    or-int/2addr v1, v2

    .line 124
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :sswitch_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->U:Ljava/io/Serializable;

    .line 132
    .line 133
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 134
    .line 135
    const/high16 v2, 0x10000

    .line 136
    .line 137
    or-int/2addr v1, v2

    .line 138
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 139
    .line 140
    goto/16 :goto_0

    .line 141
    .line 142
    :sswitch_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->T:Ljava/io/Serializable;

    .line 147
    .line 148
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 149
    .line 150
    const v2, 0x8000

    .line 151
    .line 152
    .line 153
    or-int/2addr v1, v2

    .line 154
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 155
    .line 156
    goto/16 :goto_0

    .line 157
    .line 158
    :sswitch_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->Q:Ljava/io/Serializable;

    .line 163
    .line 164
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 165
    .line 166
    or-int/lit16 v1, v1, 0x4000

    .line 167
    .line 168
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 169
    .line 170
    goto/16 :goto_0

    .line 171
    .line 172
    :sswitch_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->M:Ljava/io/Serializable;

    .line 177
    .line 178
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 179
    .line 180
    or-int/lit16 v1, v1, 0x2000

    .line 181
    .line 182
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 183
    .line 184
    goto/16 :goto_0

    .line 185
    .line 186
    :sswitch_a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    iput-boolean v1, p0, Lcom/google/protobuf/p$j$b;->L:Z

    .line 191
    .line 192
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 193
    .line 194
    or-int/lit16 v1, v1, 0x1000

    .line 195
    .line 196
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 197
    .line 198
    goto/16 :goto_0

    .line 199
    .line 200
    :sswitch_b
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    iput-boolean v1, p0, Lcom/google/protobuf/p$j$b;->g:Z

    .line 205
    .line 206
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 207
    .line 208
    or-int/lit8 v1, v1, 0x10

    .line 209
    .line 210
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 211
    .line 212
    goto/16 :goto_0

    .line 213
    .line 214
    :sswitch_c
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    iput-boolean v1, p0, Lcom/google/protobuf/p$j$b;->H:Z

    .line 219
    .line 220
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 221
    .line 222
    or-int/lit16 v1, v1, 0x800

    .line 223
    .line 224
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 225
    .line 226
    goto/16 :goto_0

    .line 227
    .line 228
    :sswitch_d
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    iput-boolean v1, p0, Lcom/google/protobuf/p$j$b;->f:Z

    .line 233
    .line 234
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 235
    .line 236
    or-int/lit8 v1, v1, 0x8

    .line 237
    .line 238
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 239
    .line 240
    goto/16 :goto_0

    .line 241
    .line 242
    :sswitch_e
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    iput-boolean v1, p0, Lcom/google/protobuf/p$j$b;->x:Z

    .line 247
    .line 248
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 249
    .line 250
    or-int/lit16 v1, v1, 0x200

    .line 251
    .line 252
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 253
    .line 254
    goto/16 :goto_0

    .line 255
    .line 256
    :sswitch_f
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    iput-boolean v1, p0, Lcom/google/protobuf/p$j$b;->l:Z

    .line 261
    .line 262
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 263
    .line 264
    or-int/lit16 v1, v1, 0x100

    .line 265
    .line 266
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 267
    .line 268
    goto/16 :goto_0

    .line 269
    .line 270
    :sswitch_10
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 271
    .line 272
    .line 273
    move-result v1

    .line 274
    iput-boolean v1, p0, Lcom/google/protobuf/p$j$b;->k:Z

    .line 275
    .line 276
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 277
    .line 278
    or-int/lit16 v1, v1, 0x80

    .line 279
    .line 280
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 281
    .line 282
    goto/16 :goto_0

    .line 283
    .line 284
    :sswitch_11
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->j:Ljava/io/Serializable;

    .line 289
    .line 290
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 291
    .line 292
    or-int/lit8 v1, v1, 0x40

    .line 293
    .line 294
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 295
    .line 296
    goto/16 :goto_0

    .line 297
    .line 298
    :sswitch_12
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    iput-boolean v1, p0, Lcom/google/protobuf/p$j$b;->e:Z

    .line 303
    .line 304
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 305
    .line 306
    or-int/lit8 v1, v1, 0x4

    .line 307
    .line 308
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 309
    .line 310
    goto/16 :goto_0

    .line 311
    .line 312
    :sswitch_13
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    .line 313
    .line 314
    .line 315
    move-result v1

    .line 316
    invoke-static {v1}, Lcom/google/protobuf/p$j$c;->a(I)Lcom/google/protobuf/p$j$c;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    if-nez v2, :cond_3

    .line 321
    .line 322
    const/16 v2, 0x9

    .line 323
    .line 324
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    .line 325
    .line 326
    .line 327
    goto/16 :goto_0

    .line 328
    .line 329
    :cond_3
    iput v1, p0, Lcom/google/protobuf/p$j$b;->h:I

    .line 330
    .line 331
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 332
    .line 333
    or-int/lit8 v1, v1, 0x20

    .line 334
    .line 335
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 336
    .line 337
    goto/16 :goto_0

    .line 338
    .line 339
    :sswitch_14
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->d:Ljava/io/Serializable;

    .line 344
    .line 345
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 346
    .line 347
    or-int/lit8 v1, v1, 0x2

    .line 348
    .line 349
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 350
    .line 351
    goto/16 :goto_0

    .line 352
    .line 353
    :sswitch_15
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    iput-object v1, p0, Lcom/google/protobuf/p$j$b;->c:Ljava/io/Serializable;

    .line 358
    .line 359
    iget v1, p0, Lcom/google/protobuf/p$j$b;->b:I

    .line 360
    .line 361
    or-int/2addr v1, v2

    .line 362
    iput v1, p0, Lcom/google/protobuf/p$j$b;->b:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 363
    .line 364
    goto/16 :goto_0

    .line 365
    .line 366
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    .line 367
    .line 368
    .line 369
    move-result-object p1

    .line 370
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 371
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 372
    .line 373
    .line 374
    throw p1

    .line 375
    :cond_4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 376
    .line 377
    .line 378
    return-void

    .line 379
    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0xa -> :sswitch_15
        0x42 -> :sswitch_14
        0x48 -> :sswitch_13
        0x50 -> :sswitch_12
        0x5a -> :sswitch_11
        0x80 -> :sswitch_10
        0x88 -> :sswitch_f
        0x90 -> :sswitch_e
        0xa0 -> :sswitch_d
        0xb8 -> :sswitch_c
        0xd8 -> :sswitch_b
        0xf8 -> :sswitch_a
        0x122 -> :sswitch_9
        0x12a -> :sswitch_8
        0x13a -> :sswitch_7
        0x142 -> :sswitch_6
        0x14a -> :sswitch_5
        0x150 -> :sswitch_4
        0x162 -> :sswitch_3
        0x16a -> :sswitch_2
        0x1f3a -> :sswitch_1
    .end sparse-switch
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->h(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->h(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$d;->i(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$d;->i(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$j$b;

    return-object p0
.end method
