.class public final Lcom/google/protobuf/p$h$b;
.super Lcom/google/protobuf/I$d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p$h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$d<",
        "Lcom/google/protobuf/p$h;",
        "Lcom/google/protobuf/p$h$b;",
        ">;"
    }
.end annotation


# instance fields
.field public b:I

.field public c:I

.field public d:Z

.field public e:I

.field public f:Z

.field public g:Z

.field public h:Z

.field public j:Z

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$s;",
            ">;"
        }
    .end annotation
.end field

.field public l:Lcom/google/protobuf/z0;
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
    iput v0, p0, Lcom/google/protobuf/p$h$b;->c:I

    .line 6
    .line 7
    iput v0, p0, Lcom/google/protobuf/p$h$b;->e:I

    .line 8
    .line 9
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 12
    .line 13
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
    check-cast p0, Lcom/google/protobuf/p$h$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final bridge synthetic b()Lcom/google/protobuf/I$d;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$h$b;->l()V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final build()Lcom/google/protobuf/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$h$b;->k()Lcom/google/protobuf/p$h;

    move-result-object p0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$h$b;->k()Lcom/google/protobuf/p$h;

    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$h$b;->k()Lcom/google/protobuf/p$h;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$h$b;->k()Lcom/google/protobuf/p$h;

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
    check-cast p0, Lcom/google/protobuf/p$h$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$h$b;->l()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$h$b;->l()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$h$b;->l()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/p$h$b;->l()V

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$d;->c(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$d;->c(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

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

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$h;->x:Lcom/google/protobuf/p$h;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$h;->x:Lcom/google/protobuf/p$h;

    return-object p0
.end method

.method public final getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->C:Lcom/google/protobuf/q$b;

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
    check-cast p0, Lcom/google/protobuf/p$h$b;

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
    check-cast p0, Lcom/google/protobuf/p$h$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->D:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/google/protobuf/p$h;

    .line 4
    .line 5
    const-class v1, Lcom/google/protobuf/p$h$b;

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
    iget-object v2, p0, Lcom/google/protobuf/p$h$b;->l:Lcom/google/protobuf/z0;

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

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
    iget-object v2, p0, Lcom/google/protobuf/p$h$b;->l:Lcom/google/protobuf/z0;

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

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

.method public final k()Lcom/google/protobuf/p$h;
    .locals 4

    .line 1
    new-instance v0, Lcom/google/protobuf/p$h;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/protobuf/I$e;-><init>(Lcom/google/protobuf/I$d;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput v1, v0, Lcom/google/protobuf/p$h;->c:I

    .line 8
    .line 9
    iput-boolean v1, v0, Lcom/google/protobuf/p$h;->d:Z

    .line 10
    .line 11
    iput v1, v0, Lcom/google/protobuf/p$h;->e:I

    .line 12
    .line 13
    iput-boolean v1, v0, Lcom/google/protobuf/p$h;->f:Z

    .line 14
    .line 15
    iput-boolean v1, v0, Lcom/google/protobuf/p$h;->g:Z

    .line 16
    .line 17
    iput-boolean v1, v0, Lcom/google/protobuf/p$h;->h:Z

    .line 18
    .line 19
    iput-boolean v1, v0, Lcom/google/protobuf/p$h;->j:Z

    .line 20
    .line 21
    const/4 v2, -0x1

    .line 22
    iput-byte v2, v0, Lcom/google/protobuf/p$h;->l:B

    .line 23
    .line 24
    iget-object v2, p0, Lcom/google/protobuf/p$h$b;->l:Lcom/google/protobuf/z0;

    .line 25
    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    iget v2, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 29
    .line 30
    and-int/lit16 v2, v2, 0x80

    .line 31
    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    iget-object v2, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 35
    .line 36
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    iput-object v2, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 41
    .line 42
    iget v2, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 43
    .line 44
    and-int/lit16 v2, v2, -0x81

    .line 45
    .line 46
    iput v2, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 47
    .line 48
    :cond_0
    iget-object v2, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 49
    .line 50
    iput-object v2, v0, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {v2}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    iput-object v2, v0, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 58
    .line 59
    :goto_0
    iget v2, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 60
    .line 61
    if-eqz v2, :cond_9

    .line 62
    .line 63
    and-int/lit8 v3, v2, 0x1

    .line 64
    .line 65
    if-eqz v3, :cond_2

    .line 66
    .line 67
    iget v1, p0, Lcom/google/protobuf/p$h$b;->c:I

    .line 68
    .line 69
    iput v1, v0, Lcom/google/protobuf/p$h;->c:I

    .line 70
    .line 71
    const/4 v1, 0x1

    .line 72
    :cond_2
    and-int/lit8 v3, v2, 0x2

    .line 73
    .line 74
    if-eqz v3, :cond_3

    .line 75
    .line 76
    iget-boolean v3, p0, Lcom/google/protobuf/p$h$b;->d:Z

    .line 77
    .line 78
    iput-boolean v3, v0, Lcom/google/protobuf/p$h;->d:Z

    .line 79
    .line 80
    or-int/lit8 v1, v1, 0x2

    .line 81
    .line 82
    :cond_3
    and-int/lit8 v3, v2, 0x4

    .line 83
    .line 84
    if-eqz v3, :cond_4

    .line 85
    .line 86
    iget v3, p0, Lcom/google/protobuf/p$h$b;->e:I

    .line 87
    .line 88
    iput v3, v0, Lcom/google/protobuf/p$h;->e:I

    .line 89
    .line 90
    or-int/lit8 v1, v1, 0x4

    .line 91
    .line 92
    :cond_4
    and-int/lit8 v3, v2, 0x8

    .line 93
    .line 94
    if-eqz v3, :cond_5

    .line 95
    .line 96
    iget-boolean v3, p0, Lcom/google/protobuf/p$h$b;->f:Z

    .line 97
    .line 98
    iput-boolean v3, v0, Lcom/google/protobuf/p$h;->f:Z

    .line 99
    .line 100
    or-int/lit8 v1, v1, 0x8

    .line 101
    .line 102
    :cond_5
    and-int/lit8 v3, v2, 0x10

    .line 103
    .line 104
    if-eqz v3, :cond_6

    .line 105
    .line 106
    iget-boolean v3, p0, Lcom/google/protobuf/p$h$b;->g:Z

    .line 107
    .line 108
    iput-boolean v3, v0, Lcom/google/protobuf/p$h;->g:Z

    .line 109
    .line 110
    or-int/lit8 v1, v1, 0x10

    .line 111
    .line 112
    :cond_6
    and-int/lit8 v3, v2, 0x20

    .line 113
    .line 114
    if-eqz v3, :cond_7

    .line 115
    .line 116
    iget-boolean v3, p0, Lcom/google/protobuf/p$h$b;->h:Z

    .line 117
    .line 118
    iput-boolean v3, v0, Lcom/google/protobuf/p$h;->h:Z

    .line 119
    .line 120
    or-int/lit8 v1, v1, 0x20

    .line 121
    .line 122
    :cond_7
    and-int/lit8 v2, v2, 0x40

    .line 123
    .line 124
    if-eqz v2, :cond_8

    .line 125
    .line 126
    iget-boolean v2, p0, Lcom/google/protobuf/p$h$b;->j:Z

    .line 127
    .line 128
    iput-boolean v2, v0, Lcom/google/protobuf/p$h;->j:Z

    .line 129
    .line 130
    or-int/lit8 v1, v1, 0x40

    .line 131
    .line 132
    :cond_8
    iget v2, v0, Lcom/google/protobuf/p$h;->b:I

    .line 133
    .line 134
    or-int/2addr v1, v2

    .line 135
    iput v1, v0, Lcom/google/protobuf/p$h;->b:I

    .line 136
    .line 137
    :cond_9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    .line 138
    .line 139
    .line 140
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
    iput v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 6
    .line 7
    iput v0, p0, Lcom/google/protobuf/p$h$b;->c:I

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/google/protobuf/p$h$b;->d:Z

    .line 10
    .line 11
    iput v0, p0, Lcom/google/protobuf/p$h$b;->e:I

    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/google/protobuf/p$h$b;->f:Z

    .line 14
    .line 15
    iput-boolean v0, p0, Lcom/google/protobuf/p$h$b;->g:Z

    .line 16
    .line 17
    iput-boolean v0, p0, Lcom/google/protobuf/p$h$b;->h:Z

    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/google/protobuf/p$h$b;->j:Z

    .line 20
    .line 21
    iget-object v0, p0, Lcom/google/protobuf/p$h$b;->l:Lcom/google/protobuf/z0;

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x0

    .line 31
    iput-object v1, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 37
    .line 38
    and-int/lit16 v0, v0, -0x81

    .line 39
    .line 40
    iput v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 41
    .line 42
    return-void
.end method

.method public final m(Lcom/google/protobuf/p$h;)V
    .locals 6

    .line 1
    sget-object v0, Lcom/google/protobuf/p$h;->x:Lcom/google/protobuf/p$h;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, Lcom/google/protobuf/p$h;->b:I

    .line 7
    .line 8
    and-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget v0, p1, Lcom/google/protobuf/p$h;->c:I

    .line 13
    .line 14
    invoke-static {v0}, Lcom/google/protobuf/p$h$c;->a(I)Lcom/google/protobuf/p$h$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    sget-object v0, Lcom/google/protobuf/p$h$c;->STRING:Lcom/google/protobuf/p$h$c;

    .line 21
    .line 22
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    iget v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 26
    .line 27
    or-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    iput v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/google/protobuf/p$h$c;->getNumber()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iput v0, p0, Lcom/google/protobuf/p$h$b;->c:I

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 38
    .line 39
    .line 40
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/p$h;->e()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    iget-boolean v0, p1, Lcom/google/protobuf/p$h;->d:Z

    .line 47
    .line 48
    iput-boolean v0, p0, Lcom/google/protobuf/p$h$b;->d:Z

    .line 49
    .line 50
    iget v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 51
    .line 52
    or-int/lit8 v0, v0, 0x2

    .line 53
    .line 54
    iput v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 57
    .line 58
    .line 59
    :cond_3
    invoke-virtual {p1}, Lcom/google/protobuf/p$h;->c()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_5

    .line 64
    .line 65
    iget v0, p1, Lcom/google/protobuf/p$h;->e:I

    .line 66
    .line 67
    invoke-static {v0}, Lcom/google/protobuf/p$h$d;->a(I)Lcom/google/protobuf/p$h$d;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-nez v0, :cond_4

    .line 72
    .line 73
    sget-object v0, Lcom/google/protobuf/p$h$d;->JS_NORMAL:Lcom/google/protobuf/p$h$d;

    .line 74
    .line 75
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    iget v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 79
    .line 80
    or-int/lit8 v1, v1, 0x4

    .line 81
    .line 82
    iput v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/google/protobuf/p$h$d;->getNumber()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    iput v0, p0, Lcom/google/protobuf/p$h$b;->e:I

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 91
    .line 92
    .line 93
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/p$h;->d()Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_6

    .line 98
    .line 99
    iget-boolean v0, p1, Lcom/google/protobuf/p$h;->f:Z

    .line 100
    .line 101
    iput-boolean v0, p0, Lcom/google/protobuf/p$h$b;->f:Z

    .line 102
    .line 103
    iget v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 104
    .line 105
    or-int/lit8 v0, v0, 0x8

    .line 106
    .line 107
    iput v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 110
    .line 111
    .line 112
    :cond_6
    invoke-virtual {p1}, Lcom/google/protobuf/p$h;->f()Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_7

    .line 117
    .line 118
    iget-boolean v0, p1, Lcom/google/protobuf/p$h;->g:Z

    .line 119
    .line 120
    iput-boolean v0, p0, Lcom/google/protobuf/p$h$b;->g:Z

    .line 121
    .line 122
    iget v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 123
    .line 124
    or-int/lit8 v0, v0, 0x10

    .line 125
    .line 126
    iput v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 129
    .line 130
    .line 131
    :cond_7
    invoke-virtual {p1}, Lcom/google/protobuf/p$h;->b()Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_8

    .line 136
    .line 137
    iget-boolean v0, p1, Lcom/google/protobuf/p$h;->h:Z

    .line 138
    .line 139
    iput-boolean v0, p0, Lcom/google/protobuf/p$h$b;->h:Z

    .line 140
    .line 141
    iget v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 142
    .line 143
    or-int/lit8 v0, v0, 0x20

    .line 144
    .line 145
    iput v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 148
    .line 149
    .line 150
    :cond_8
    invoke-virtual {p1}, Lcom/google/protobuf/p$h;->g()Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_9

    .line 155
    .line 156
    iget-boolean v0, p1, Lcom/google/protobuf/p$h;->j:Z

    .line 157
    .line 158
    iput-boolean v0, p0, Lcom/google/protobuf/p$h$b;->j:Z

    .line 159
    .line 160
    iget v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 161
    .line 162
    or-int/lit8 v0, v0, 0x40

    .line 163
    .line 164
    iput v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 165
    .line 166
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 167
    .line 168
    .line 169
    :cond_9
    iget-object v0, p0, Lcom/google/protobuf/p$h$b;->l:Lcom/google/protobuf/z0;

    .line 170
    .line 171
    if-nez v0, :cond_c

    .line 172
    .line 173
    iget-object v0, p1, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 174
    .line 175
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-nez v0, :cond_f

    .line 180
    .line 181
    iget-object v0, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 182
    .line 183
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-eqz v0, :cond_a

    .line 188
    .line 189
    iget-object v0, p1, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 190
    .line 191
    iput-object v0, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 192
    .line 193
    iget v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 194
    .line 195
    and-int/lit16 v0, v0, -0x81

    .line 196
    .line 197
    iput v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 198
    .line 199
    goto :goto_0

    .line 200
    :cond_a
    iget v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 201
    .line 202
    and-int/lit16 v0, v0, 0x80

    .line 203
    .line 204
    if-nez v0, :cond_b

    .line 205
    .line 206
    new-instance v0, Ljava/util/ArrayList;

    .line 207
    .line 208
    iget-object v1, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 209
    .line 210
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 211
    .line 212
    .line 213
    iput-object v0, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 214
    .line 215
    iget v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 216
    .line 217
    or-int/lit16 v0, v0, 0x80

    .line 218
    .line 219
    iput v0, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 220
    .line 221
    :cond_b
    iget-object v0, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 222
    .line 223
    iget-object v1, p1, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 224
    .line 225
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 226
    .line 227
    .line 228
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 229
    .line 230
    .line 231
    goto :goto_1

    .line 232
    :cond_c
    iget-object v0, p1, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 233
    .line 234
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-nez v0, :cond_f

    .line 239
    .line 240
    iget-object v0, p0, Lcom/google/protobuf/p$h$b;->l:Lcom/google/protobuf/z0;

    .line 241
    .line 242
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 243
    .line 244
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    if-eqz v0, :cond_e

    .line 249
    .line 250
    iget-object v0, p0, Lcom/google/protobuf/p$h$b;->l:Lcom/google/protobuf/z0;

    .line 251
    .line 252
    const/4 v1, 0x0

    .line 253
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 254
    .line 255
    iput-object v1, p0, Lcom/google/protobuf/p$h$b;->l:Lcom/google/protobuf/z0;

    .line 256
    .line 257
    iget-object v0, p1, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 258
    .line 259
    iput-object v0, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 260
    .line 261
    iget v2, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 262
    .line 263
    and-int/lit16 v2, v2, -0x81

    .line 264
    .line 265
    iput v2, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 266
    .line 267
    sget-boolean v2, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 268
    .line 269
    if-eqz v2, :cond_d

    .line 270
    .line 271
    new-instance v2, Lcom/google/protobuf/z0;

    .line 272
    .line 273
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 278
    .line 279
    .line 280
    move-result v4

    .line 281
    const/4 v5, 0x0

    .line 282
    invoke-direct {v2, v0, v5, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 283
    .line 284
    .line 285
    iput-object v2, p0, Lcom/google/protobuf/p$h$b;->l:Lcom/google/protobuf/z0;

    .line 286
    .line 287
    iput-object v1, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 288
    .line 289
    move-object v1, v2

    .line 290
    :cond_d
    iput-object v1, p0, Lcom/google/protobuf/p$h$b;->l:Lcom/google/protobuf/z0;

    .line 291
    .line 292
    goto :goto_1

    .line 293
    :cond_e
    iget-object v0, p0, Lcom/google/protobuf/p$h$b;->l:Lcom/google/protobuf/z0;

    .line 294
    .line 295
    iget-object v1, p1, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 296
    .line 297
    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 298
    .line 299
    .line 300
    :cond_f
    :goto_1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->g(Lcom/google/protobuf/I$e;)V

    .line 301
    .line 302
    .line 303
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 304
    .line 305
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    .line 306
    .line 307
    .line 308
    move-result-object p1

    .line 309
    check-cast p1, Lcom/google/protobuf/p$h$b;

    .line 310
    .line 311
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 312
    .line 313
    .line 314
    return-void
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 1

    .line 5
    instance-of v0, p1, Lcom/google/protobuf/p$h;

    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Lcom/google/protobuf/p$h;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$h$b;->m(Lcom/google/protobuf/p$h;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$h$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$h$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 8
    instance-of v0, p1, Lcom/google/protobuf/p$h;

    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Lcom/google/protobuf/p$h;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$h$b;->m(Lcom/google/protobuf/p$h;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$h$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$h$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
    .locals 6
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
    if-nez v0, :cond_e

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
    const/16 v3, 0x8

    .line 15
    .line 16
    if-eq v1, v3, :cond_c

    .line 17
    .line 18
    const/16 v4, 0x10

    .line 19
    .line 20
    if-eq v1, v4, :cond_b

    .line 21
    .line 22
    const/16 v5, 0x18

    .line 23
    .line 24
    if-eq v1, v5, :cond_a

    .line 25
    .line 26
    const/16 v5, 0x28

    .line 27
    .line 28
    if-eq v1, v5, :cond_9

    .line 29
    .line 30
    const/16 v3, 0x30

    .line 31
    .line 32
    if-eq v1, v3, :cond_7

    .line 33
    .line 34
    const/16 v3, 0x50

    .line 35
    .line 36
    if-eq v1, v3, :cond_6

    .line 37
    .line 38
    const/16 v3, 0x78

    .line 39
    .line 40
    if-eq v1, v3, :cond_5

    .line 41
    .line 42
    const/16 v3, 0x1f3a

    .line 43
    .line 44
    if-eq v1, v3, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/protobuf/I$d;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_0

    .line 51
    .line 52
    :cond_1
    move v0, v2

    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    goto/16 :goto_2

    .line 56
    .line 57
    :catch_0
    move-exception p1

    .line 58
    goto/16 :goto_1

    .line 59
    .line 60
    :cond_2
    sget-object v1, Lcom/google/protobuf/p$s;->l:Lcom/google/protobuf/p$s$a;

    .line 61
    .line 62
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Lcom/google/protobuf/p$s;

    .line 67
    .line 68
    iget-object v2, p0, Lcom/google/protobuf/p$h$b;->l:Lcom/google/protobuf/z0;

    .line 69
    .line 70
    if-nez v2, :cond_4

    .line 71
    .line 72
    iget v2, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 73
    .line 74
    and-int/lit16 v2, v2, 0x80

    .line 75
    .line 76
    if-nez v2, :cond_3

    .line 77
    .line 78
    new-instance v2, Ljava/util/ArrayList;

    .line 79
    .line 80
    iget-object v3, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 81
    .line 82
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 83
    .line 84
    .line 85
    iput-object v2, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 86
    .line 87
    iget v2, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 88
    .line 89
    or-int/lit16 v2, v2, 0x80

    .line 90
    .line 91
    iput v2, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 92
    .line 93
    :cond_3
    iget-object v2, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    .line 94
    .line 95
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    iput-boolean v1, p0, Lcom/google/protobuf/p$h$b;->g:Z

    .line 108
    .line 109
    iget v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 110
    .line 111
    or-int/2addr v1, v4

    .line 112
    iput v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    iput-boolean v1, p0, Lcom/google/protobuf/p$h$b;->j:Z

    .line 120
    .line 121
    iget v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 122
    .line 123
    or-int/lit8 v1, v1, 0x40

    .line 124
    .line 125
    iput v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    invoke-static {v1}, Lcom/google/protobuf/p$h$d;->a(I)Lcom/google/protobuf/p$h$d;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    if-nez v2, :cond_8

    .line 137
    .line 138
    const/4 v2, 0x6

    .line 139
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    .line 140
    .line 141
    .line 142
    goto/16 :goto_0

    .line 143
    .line 144
    :cond_8
    iput v1, p0, Lcom/google/protobuf/p$h$b;->e:I

    .line 145
    .line 146
    iget v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 147
    .line 148
    or-int/lit8 v1, v1, 0x4

    .line 149
    .line 150
    iput v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 151
    .line 152
    goto/16 :goto_0

    .line 153
    .line 154
    :cond_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    iput-boolean v1, p0, Lcom/google/protobuf/p$h$b;->f:Z

    .line 159
    .line 160
    iget v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 161
    .line 162
    or-int/2addr v1, v3

    .line 163
    iput v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 164
    .line 165
    goto/16 :goto_0

    .line 166
    .line 167
    :cond_a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    iput-boolean v1, p0, Lcom/google/protobuf/p$h$b;->h:Z

    .line 172
    .line 173
    iget v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 174
    .line 175
    or-int/lit8 v1, v1, 0x20

    .line 176
    .line 177
    iput v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 178
    .line 179
    goto/16 :goto_0

    .line 180
    .line 181
    :cond_b
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    iput-boolean v1, p0, Lcom/google/protobuf/p$h$b;->d:Z

    .line 186
    .line 187
    iget v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 188
    .line 189
    or-int/lit8 v1, v1, 0x2

    .line 190
    .line 191
    iput v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 192
    .line 193
    goto/16 :goto_0

    .line 194
    .line 195
    :cond_c
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    invoke-static {v1}, Lcom/google/protobuf/p$h$c;->a(I)Lcom/google/protobuf/p$h$c;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    if-nez v3, :cond_d

    .line 204
    .line 205
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    .line 206
    .line 207
    .line 208
    goto/16 :goto_0

    .line 209
    .line 210
    :cond_d
    iput v1, p0, Lcom/google/protobuf/p$h$b;->c:I

    .line 211
    .line 212
    iget v1, p0, Lcom/google/protobuf/p$h$b;->b:I

    .line 213
    .line 214
    or-int/2addr v1, v2

    .line 215
    iput v1, p0, Lcom/google/protobuf/p$h$b;->b:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 216
    .line 217
    goto/16 :goto_0

    .line 218
    .line 219
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 224
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 225
    .line 226
    .line 227
    throw p1

    .line 228
    :cond_e
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 229
    .line 230
    .line 231
    return-void
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->h(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$d;->h(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$d;->i(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$d;->i(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$h$b;

    return-object p0
.end method
