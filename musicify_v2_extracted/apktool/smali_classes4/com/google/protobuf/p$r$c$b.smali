.class public final Lcom/google/protobuf/p$r$c$b;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p$r$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/google/protobuf/p$r$c$b;",
        ">;",
        "Lcom/google/protobuf/j0;"
    }
.end annotation


# instance fields
.field public a:I

.field public b:Lcom/google/protobuf/K$g;

.field public c:Lcom/google/protobuf/K$g;

.field public d:Ljava/io/Serializable;

.field public e:Ljava/io/Serializable;

.field public f:Lcom/google/protobuf/Q;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->b:Lcom/google/protobuf/K$g;

    .line 9
    .line 10
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->c:Lcom/google/protobuf/K$g;

    .line 15
    .line 16
    const-string v0, ""

    .line 17
    .line 18
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->d:Ljava/io/Serializable;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->e:Ljava/io/Serializable;

    .line 21
    .line 22
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/p$r$c;
    .locals 4

    .line 1
    new-instance v0, Lcom/google/protobuf/p$r$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    iput v1, v0, Lcom/google/protobuf/p$r$c;->c:I

    .line 8
    .line 9
    iput v1, v0, Lcom/google/protobuf/p$r$c;->e:I

    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    iput-object v2, v0, Lcom/google/protobuf/p$r$c;->f:Ljava/io/Serializable;

    .line 14
    .line 15
    iput-object v2, v0, Lcom/google/protobuf/p$r$c;->g:Ljava/io/Serializable;

    .line 16
    .line 17
    iput-byte v1, v0, Lcom/google/protobuf/p$r$c;->j:B

    .line 18
    .line 19
    iget v1, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 20
    .line 21
    and-int/lit8 v2, v1, 0x1

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    iget-object v2, p0, Lcom/google/protobuf/p$r$c$b;->b:Lcom/google/protobuf/K$g;

    .line 27
    .line 28
    check-cast v2, Lcom/google/protobuf/d;

    .line 29
    .line 30
    iput-boolean v3, v2, Lcom/google/protobuf/d;->a:Z

    .line 31
    .line 32
    and-int/lit8 v1, v1, -0x2

    .line 33
    .line 34
    iput v1, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 35
    .line 36
    :cond_0
    iget-object v1, p0, Lcom/google/protobuf/p$r$c$b;->b:Lcom/google/protobuf/K$g;

    .line 37
    .line 38
    iput-object v1, v0, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 39
    .line 40
    iget v1, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 41
    .line 42
    and-int/lit8 v2, v1, 0x2

    .line 43
    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    iget-object v2, p0, Lcom/google/protobuf/p$r$c$b;->c:Lcom/google/protobuf/K$g;

    .line 47
    .line 48
    check-cast v2, Lcom/google/protobuf/d;

    .line 49
    .line 50
    iput-boolean v3, v2, Lcom/google/protobuf/d;->a:Z

    .line 51
    .line 52
    and-int/lit8 v1, v1, -0x3

    .line 53
    .line 54
    iput v1, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 55
    .line 56
    :cond_1
    iget-object v1, p0, Lcom/google/protobuf/p$r$c$b;->c:Lcom/google/protobuf/K$g;

    .line 57
    .line 58
    iput-object v1, v0, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 59
    .line 60
    iget v1, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 61
    .line 62
    and-int/lit8 v1, v1, 0x10

    .line 63
    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    iget-object v1, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    .line 67
    .line 68
    invoke-interface {v1}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iput-object v1, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    .line 73
    .line 74
    iget v1, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 75
    .line 76
    and-int/lit8 v1, v1, -0x11

    .line 77
    .line 78
    iput v1, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 79
    .line 80
    :cond_2
    iget-object v1, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    .line 81
    .line 82
    iput-object v1, v0, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 83
    .line 84
    iget v1, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 85
    .line 86
    if-eqz v1, :cond_5

    .line 87
    .line 88
    and-int/lit8 v2, v1, 0x4

    .line 89
    .line 90
    if-eqz v2, :cond_3

    .line 91
    .line 92
    iget-object v2, p0, Lcom/google/protobuf/p$r$c$b;->d:Ljava/io/Serializable;

    .line 93
    .line 94
    iput-object v2, v0, Lcom/google/protobuf/p$r$c;->f:Ljava/io/Serializable;

    .line 95
    .line 96
    const/4 v3, 0x1

    .line 97
    :cond_3
    and-int/lit8 v1, v1, 0x8

    .line 98
    .line 99
    if-eqz v1, :cond_4

    .line 100
    .line 101
    iget-object v1, p0, Lcom/google/protobuf/p$r$c$b;->e:Ljava/io/Serializable;

    .line 102
    .line 103
    iput-object v1, v0, Lcom/google/protobuf/p$r$c;->g:Ljava/io/Serializable;

    .line 104
    .line 105
    or-int/lit8 v3, v3, 0x2

    .line 106
    .line 107
    :cond_4
    iget v1, v0, Lcom/google/protobuf/p$r$c;->a:I

    .line 108
    .line 109
    or-int/2addr v1, v3

    .line 110
    iput v1, v0, Lcom/google/protobuf/p$r$c;->a:I

    .line 111
    .line 112
    :cond_5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    .line 113
    .line 114
    .line 115
    return-object v0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final b()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 6
    .line 7
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->b:Lcom/google/protobuf/K$g;

    .line 12
    .line 13
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->c:Lcom/google/protobuf/K$g;

    .line 18
    .line 19
    const-string v0, ""

    .line 20
    .line 21
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->d:Ljava/io/Serializable;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->e:Ljava/io/Serializable;

    .line 24
    .line 25
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    .line 28
    .line 29
    iget v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 30
    .line 31
    and-int/lit8 v0, v0, -0x11

    .line 32
    .line 33
    iput v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 34
    .line 35
    return-void
.end method

.method public final build()Lcom/google/protobuf/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->a()Lcom/google/protobuf/p$r$c;

    move-result-object p0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->a()Lcom/google/protobuf/p$r$c;

    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->a()Lcom/google/protobuf/p$r$c;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->a()Lcom/google/protobuf/p$r$c;

    move-result-object p0

    return-object p0
.end method

.method public final c()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/protobuf/p$r$c$b;->b:Lcom/google/protobuf/K$g;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/I;->mutableCopy(Lcom/google/protobuf/K$g;)Lcom/google/protobuf/K$g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->b:Lcom/google/protobuf/K$g;

    .line 14
    .line 15
    iget v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 16
    .line 17
    or-int/lit8 v0, v0, 0x1

    .line 18
    .line 19
    iput v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->b()V

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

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

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final e()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/protobuf/p$r$c$b;->c:Lcom/google/protobuf/K$g;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/I;->mutableCopy(Lcom/google/protobuf/K$g;)Lcom/google/protobuf/K$g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->c:Lcom/google/protobuf/K$g;

    .line 14
    .line 15
    iget v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 16
    .line 17
    or-int/lit8 v0, v0, 0x2

    .line 18
    .line 19
    iput v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final f(Lcom/google/protobuf/p$r$c;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/google/protobuf/p$r$c;->k:Lcom/google/protobuf/p$r$c;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p1, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, Lcom/google/protobuf/p$r$c$b;->b:Lcom/google/protobuf/K$g;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p1, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->b:Lcom/google/protobuf/K$g;

    .line 25
    .line 26
    iget v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 27
    .line 28
    and-int/lit8 v0, v0, -0x2

    .line 29
    .line 30
    iput v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->c()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/google/protobuf/p$r$c$b;->b:Lcom/google/protobuf/K$g;

    .line 37
    .line 38
    iget-object v1, p1, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 39
    .line 40
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 41
    .line 42
    .line 43
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-object v0, p1, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_4

    .line 53
    .line 54
    iget-object v0, p0, Lcom/google/protobuf/p$r$c$b;->c:Lcom/google/protobuf/K$g;

    .line 55
    .line 56
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_3

    .line 61
    .line 62
    iget-object v0, p1, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 63
    .line 64
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->c:Lcom/google/protobuf/K$g;

    .line 65
    .line 66
    iget v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 67
    .line 68
    and-int/lit8 v0, v0, -0x3

    .line 69
    .line 70
    iput v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->e()V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/google/protobuf/p$r$c$b;->c:Lcom/google/protobuf/K$g;

    .line 77
    .line 78
    iget-object v1, p1, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 79
    .line 80
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 81
    .line 82
    .line 83
    :goto_1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 84
    .line 85
    .line 86
    :cond_4
    iget v0, p1, Lcom/google/protobuf/p$r$c;->a:I

    .line 87
    .line 88
    and-int/lit8 v0, v0, 0x1

    .line 89
    .line 90
    if-eqz v0, :cond_5

    .line 91
    .line 92
    iget-object v0, p1, Lcom/google/protobuf/p$r$c;->f:Ljava/io/Serializable;

    .line 93
    .line 94
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->d:Ljava/io/Serializable;

    .line 95
    .line 96
    iget v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 97
    .line 98
    or-int/lit8 v0, v0, 0x4

    .line 99
    .line 100
    iput v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 101
    .line 102
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 103
    .line 104
    .line 105
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/p$r$c;->c()Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_6

    .line 110
    .line 111
    iget-object v0, p1, Lcom/google/protobuf/p$r$c;->g:Ljava/io/Serializable;

    .line 112
    .line 113
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->e:Ljava/io/Serializable;

    .line 114
    .line 115
    iget v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 116
    .line 117
    or-int/lit8 v0, v0, 0x8

    .line 118
    .line 119
    iput v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 120
    .line 121
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 122
    .line 123
    .line 124
    :cond_6
    iget-object v0, p1, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 125
    .line 126
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-nez v0, :cond_9

    .line 131
    .line 132
    iget-object v0, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    .line 133
    .line 134
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_7

    .line 139
    .line 140
    iget-object v0, p1, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 141
    .line 142
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    .line 143
    .line 144
    iget v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 145
    .line 146
    and-int/lit8 v0, v0, -0x11

    .line 147
    .line 148
    iput v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_7
    iget v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 152
    .line 153
    and-int/lit8 v0, v0, 0x10

    .line 154
    .line 155
    if-nez v0, :cond_8

    .line 156
    .line 157
    new-instance v0, Lcom/google/protobuf/P;

    .line 158
    .line 159
    iget-object v1, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    .line 160
    .line 161
    invoke-direct {v0, v1}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 162
    .line 163
    .line 164
    iput-object v0, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    .line 165
    .line 166
    iget v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 167
    .line 168
    or-int/lit8 v0, v0, 0x10

    .line 169
    .line 170
    iput v0, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 171
    .line 172
    :cond_8
    iget-object v0, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    .line 173
    .line 174
    iget-object v1, p1, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 175
    .line 176
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 177
    .line 178
    .line 179
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 180
    .line 181
    .line 182
    :cond_9
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 183
    .line 184
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    check-cast p1, Lcom/google/protobuf/p$r$c$b;

    .line 189
    .line 190
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 191
    .line 192
    .line 193
    return-void
.end method

.method public final g(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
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
    if-nez v0, :cond_c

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
    if-eq v1, v3, :cond_b

    .line 17
    .line 18
    const/16 v4, 0xa

    .line 19
    .line 20
    if-eq v1, v4, :cond_9

    .line 21
    .line 22
    const/16 v4, 0x10

    .line 23
    .line 24
    if-eq v1, v4, :cond_8

    .line 25
    .line 26
    const/16 v5, 0x12

    .line 27
    .line 28
    if-eq v1, v5, :cond_6

    .line 29
    .line 30
    const/16 v5, 0x1a

    .line 31
    .line 32
    if-eq v1, v5, :cond_5

    .line 33
    .line 34
    const/16 v5, 0x22

    .line 35
    .line 36
    if-eq v1, v5, :cond_4

    .line 37
    .line 38
    const/16 v3, 0x32

    .line 39
    .line 40
    if-eq v1, v3, :cond_2

    .line 41
    .line 42
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_0

    .line 47
    .line 48
    :cond_1
    move v0, v2

    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto/16 :goto_4

    .line 52
    .line 53
    :catch_0
    move-exception p1

    .line 54
    goto/16 :goto_3

    .line 55
    .line 56
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iget v2, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 61
    .line 62
    and-int/2addr v2, v4

    .line 63
    if-nez v2, :cond_3

    .line 64
    .line 65
    new-instance v2, Lcom/google/protobuf/P;

    .line 66
    .line 67
    iget-object v3, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    .line 68
    .line 69
    invoke-direct {v2, v3}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 70
    .line 71
    .line 72
    iput-object v2, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    .line 73
    .line 74
    iget v2, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 75
    .line 76
    or-int/2addr v2, v4

    .line 77
    iput v2, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 78
    .line 79
    :cond_3
    iget-object v2, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    .line 80
    .line 81
    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iput-object v1, p0, Lcom/google/protobuf/p$r$c$b;->e:Ljava/io/Serializable;

    .line 90
    .line 91
    iget v1, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 92
    .line 93
    or-int/2addr v1, v3

    .line 94
    iput v1, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    iput-object v1, p0, Lcom/google/protobuf/p$r$c$b;->d:Ljava/io/Serializable;

    .line 102
    .line 103
    iget v1, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 104
    .line 105
    or-int/lit8 v1, v1, 0x4

    .line 106
    .line 107
    iput v1, p0, Lcom/google/protobuf/p$r$c$b;->a:I

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->x()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->k(I)I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->e()V

    .line 119
    .line 120
    .line 121
    :goto_1
    invoke-virtual {p1}, Lcom/google/protobuf/i;->e()I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    if-lez v2, :cond_7

    .line 126
    .line 127
    iget-object v2, p0, Lcom/google/protobuf/p$r$c$b;->c:Lcom/google/protobuf/K$g;

    .line 128
    .line 129
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    check-cast v2, Lcom/google/protobuf/J;

    .line 134
    .line 135
    invoke-virtual {v2, v3}, Lcom/google/protobuf/J;->e(I)V

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_7
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->j(I)V

    .line 140
    .line 141
    .line 142
    goto/16 :goto_0

    .line 143
    .line 144
    :cond_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->e()V

    .line 149
    .line 150
    .line 151
    iget-object v2, p0, Lcom/google/protobuf/p$r$c$b;->c:Lcom/google/protobuf/K$g;

    .line 152
    .line 153
    check-cast v2, Lcom/google/protobuf/J;

    .line 154
    .line 155
    invoke-virtual {v2, v1}, Lcom/google/protobuf/J;->e(I)V

    .line 156
    .line 157
    .line 158
    goto/16 :goto_0

    .line 159
    .line 160
    :cond_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->x()I

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->k(I)I

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->c()V

    .line 169
    .line 170
    .line 171
    :goto_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->e()I

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    if-lez v2, :cond_a

    .line 176
    .line 177
    iget-object v2, p0, Lcom/google/protobuf/p$r$c$b;->b:Lcom/google/protobuf/K$g;

    .line 178
    .line 179
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    check-cast v2, Lcom/google/protobuf/J;

    .line 184
    .line 185
    invoke-virtual {v2, v3}, Lcom/google/protobuf/J;->e(I)V

    .line 186
    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_a
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->j(I)V

    .line 190
    .line 191
    .line 192
    goto/16 :goto_0

    .line 193
    .line 194
    :cond_b
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c$b;->c()V

    .line 199
    .line 200
    .line 201
    iget-object v2, p0, Lcom/google/protobuf/p$r$c$b;->b:Lcom/google/protobuf/K$g;

    .line 202
    .line 203
    check-cast v2, Lcom/google/protobuf/J;

    .line 204
    .line 205
    invoke-virtual {v2, v1}, Lcom/google/protobuf/J;->e(I)V
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 206
    .line 207
    .line 208
    goto/16 :goto_0

    .line 209
    .line 210
    :goto_3
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 215
    :goto_4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 216
    .line 217
    .line 218
    throw p1

    .line 219
    :cond_c
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 220
    .line 221
    .line 222
    return-void
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$r$c;->k:Lcom/google/protobuf/p$r$c;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$r$c;->k:Lcom/google/protobuf/p$r$c;

    return-object p0
.end method

.method public final getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->U:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->V:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/google/protobuf/p$r$c;

    .line 4
    .line 5
    const-class v1, Lcom/google/protobuf/p$r$c$b;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 1

    .line 5
    instance-of v0, p1, Lcom/google/protobuf/p$r$c;

    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Lcom/google/protobuf/p$r$c;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$r$c$b;->f(Lcom/google/protobuf/p$r$c;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$r$c$b;->g(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$r$c$b;->g(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 8
    instance-of v0, p1, Lcom/google/protobuf/p$r$c;

    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Lcom/google/protobuf/p$r$c;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$r$c$b;->f(Lcom/google/protobuf/p$r$c;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$r$c$b;->g(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$r$c$b;->g(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$r$c$b;

    return-object p0
.end method
