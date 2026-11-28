.class public final Lcom/google/protobuf/p$d$b;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/google/protobuf/p$d$b;",
        ">;",
        "Lcom/google/protobuf/j0;"
    }
.end annotation


# instance fields
.field public a:I

.field public b:Ljava/io/Serializable;

.field public c:I

.field public d:Lcom/google/protobuf/p$e;

.field public e:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/google/protobuf/p$e;",
            "Lcom/google/protobuf/p$e$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/protobuf/p$d$b;->b:Ljava/io/Serializable;

    .line 7
    .line 8
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/p$d$b;->c()Lcom/google/protobuf/C0;

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/p$d;
    .locals 4

    .line 1
    new-instance v0, Lcom/google/protobuf/p$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    .line 4
    .line 5
    .line 6
    const-string v1, ""

    .line 7
    .line 8
    iput-object v1, v0, Lcom/google/protobuf/p$d;->b:Ljava/io/Serializable;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput v1, v0, Lcom/google/protobuf/p$d;->c:I

    .line 12
    .line 13
    const/4 v2, -0x1

    .line 14
    iput-byte v2, v0, Lcom/google/protobuf/p$d;->e:B

    .line 15
    .line 16
    iget v2, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 17
    .line 18
    if-eqz v2, :cond_4

    .line 19
    .line 20
    and-int/lit8 v3, v2, 0x1

    .line 21
    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, Lcom/google/protobuf/p$d$b;->b:Ljava/io/Serializable;

    .line 25
    .line 26
    iput-object v1, v0, Lcom/google/protobuf/p$d;->b:Ljava/io/Serializable;

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    :cond_0
    and-int/lit8 v3, v2, 0x2

    .line 30
    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    iget v3, p0, Lcom/google/protobuf/p$d$b;->c:I

    .line 34
    .line 35
    iput v3, v0, Lcom/google/protobuf/p$d;->c:I

    .line 36
    .line 37
    or-int/lit8 v1, v1, 0x2

    .line 38
    .line 39
    :cond_1
    and-int/lit8 v2, v2, 0x4

    .line 40
    .line 41
    if-eqz v2, :cond_3

    .line 42
    .line 43
    iget-object v2, p0, Lcom/google/protobuf/p$d$b;->e:Lcom/google/protobuf/C0;

    .line 44
    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    iget-object v2, p0, Lcom/google/protobuf/p$d$b;->d:Lcom/google/protobuf/p$e;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Lcom/google/protobuf/p$e;

    .line 55
    .line 56
    :goto_0
    iput-object v2, v0, Lcom/google/protobuf/p$d;->d:Lcom/google/protobuf/p$e;

    .line 57
    .line 58
    or-int/lit8 v1, v1, 0x4

    .line 59
    .line 60
    :cond_3
    iget v2, v0, Lcom/google/protobuf/p$d;->a:I

    .line 61
    .line 62
    or-int/2addr v1, v2

    .line 63
    iput v1, v0, Lcom/google/protobuf/p$d;->a:I

    .line 64
    .line 65
    :cond_4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    .line 66
    .line 67
    .line 68
    return-object v0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final b()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 6
    .line 7
    const-string v1, ""

    .line 8
    .line 9
    iput-object v1, p0, Lcom/google/protobuf/p$d$b;->b:Ljava/io/Serializable;

    .line 10
    .line 11
    iput v0, p0, Lcom/google/protobuf/p$d$b;->c:I

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/google/protobuf/p$d$b;->d:Lcom/google/protobuf/p$e;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/google/protobuf/p$d$b;->e:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/google/protobuf/p$d$b;->e:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final build()Lcom/google/protobuf/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$d$b;->a()Lcom/google/protobuf/p$d;

    move-result-object p0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$d;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$d$b;->a()Lcom/google/protobuf/p$d;

    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/p$d;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$d$b;->a()Lcom/google/protobuf/p$d;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$d$b;->a()Lcom/google/protobuf/p$d;

    move-result-object p0

    return-object p0
.end method

.method public final c()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/google/protobuf/p$e;",
            "Lcom/google/protobuf/p$e$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$d$b;->e:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    new-instance v1, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/protobuf/p$d$b;->d:Lcom/google/protobuf/p$e;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    sget-object v0, Lcom/google/protobuf/p$e;->f:Lcom/google/protobuf/p$e;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/google/protobuf/p$e;

    .line 21
    .line 22
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-direct {v1, v0, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/google/protobuf/p$d$b;->e:Lcom/google/protobuf/C0;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    iput-object v0, p0, Lcom/google/protobuf/p$d$b;->d:Lcom/google/protobuf/p$e;

    .line 37
    .line 38
    :cond_2
    iget-object p0, p0, Lcom/google/protobuf/p$d$b;->e:Lcom/google/protobuf/C0;

    .line 39
    .line 40
    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$d$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$d$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$d$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/p$d$b;->b()V

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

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

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final e(Lcom/google/protobuf/p$d;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/google/protobuf/p$d;->f:Lcom/google/protobuf/p$d;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, Lcom/google/protobuf/p$d;->a:I

    .line 7
    .line 8
    and-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p1, Lcom/google/protobuf/p$d;->b:Ljava/io/Serializable;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/google/protobuf/p$d$b;->b:Ljava/io/Serializable;

    .line 15
    .line 16
    iget v0, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    iput v0, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p1}, Lcom/google/protobuf/p$d;->b()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget v0, p1, Lcom/google/protobuf/p$d;->c:I

    .line 32
    .line 33
    iput v0, p0, Lcom/google/protobuf/p$d$b;->c:I

    .line 34
    .line 35
    iget v0, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 36
    .line 37
    or-int/lit8 v0, v0, 0x2

    .line 38
    .line 39
    iput v0, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/p$d;->hasOptions()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_5

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/google/protobuf/p$d;->a()Lcom/google/protobuf/p$e;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-object v1, p0, Lcom/google/protobuf/p$d$b;->e:Lcom/google/protobuf/C0;

    .line 55
    .line 56
    if-nez v1, :cond_4

    .line 57
    .line 58
    iget v1, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 59
    .line 60
    and-int/lit8 v2, v1, 0x4

    .line 61
    .line 62
    if-eqz v2, :cond_3

    .line 63
    .line 64
    iget-object v2, p0, Lcom/google/protobuf/p$d$b;->d:Lcom/google/protobuf/p$e;

    .line 65
    .line 66
    if-eqz v2, :cond_3

    .line 67
    .line 68
    sget-object v3, Lcom/google/protobuf/p$e;->f:Lcom/google/protobuf/p$e;

    .line 69
    .line 70
    if-eq v2, v3, :cond_3

    .line 71
    .line 72
    or-int/lit8 v1, v1, 0x4

    .line 73
    .line 74
    iput v1, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/google/protobuf/p$d$b;->c()Lcom/google/protobuf/C0;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Lcom/google/protobuf/p$e$b;

    .line 88
    .line 89
    invoke-virtual {v1, v0}, Lcom/google/protobuf/p$e$b;->m(Lcom/google/protobuf/p$e;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    iput-object v0, p0, Lcom/google/protobuf/p$d$b;->d:Lcom/google/protobuf/p$e;

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_4
    invoke-virtual {v1, v0}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 97
    .line 98
    .line 99
    :goto_0
    iget v0, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 100
    .line 101
    or-int/lit8 v0, v0, 0x4

    .line 102
    .line 103
    iput v0, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 106
    .line 107
    .line 108
    :cond_5
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 109
    .line 110
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Lcom/google/protobuf/p$d$b;

    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 117
    .line 118
    .line 119
    return-void
.end method

.method public final f(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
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
    if-nez v0, :cond_5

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
    const/16 v3, 0xa

    .line 15
    .line 16
    if-eq v1, v3, :cond_4

    .line 17
    .line 18
    const/16 v3, 0x10

    .line 19
    .line 20
    if-eq v1, v3, :cond_3

    .line 21
    .line 22
    const/16 v3, 0x1a

    .line 23
    .line 24
    if-eq v1, v3, :cond_2

    .line 25
    .line 26
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$d$b;->c()Lcom/google/protobuf/C0;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 47
    .line 48
    .line 49
    iget v1, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 50
    .line 51
    or-int/lit8 v1, v1, 0x4

    .line 52
    .line 53
    iput v1, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    iput v1, p0, Lcom/google/protobuf/p$d$b;->c:I

    .line 61
    .line 62
    iget v1, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 63
    .line 64
    or-int/lit8 v1, v1, 0x2

    .line 65
    .line 66
    iput v1, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iput-object v1, p0, Lcom/google/protobuf/p$d$b;->b:Ljava/io/Serializable;

    .line 74
    .line 75
    iget v1, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 76
    .line 77
    or-int/2addr v1, v2

    .line 78
    iput v1, p0, Lcom/google/protobuf/p$d$b;->a:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 87
    .line 88
    .line 89
    throw p1

    .line 90
    :cond_5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$d;->f:Lcom/google/protobuf/p$d;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$d;->f:Lcom/google/protobuf/p$d;

    return-object p0
.end method

.method public final getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->s:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->t:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/google/protobuf/p$d;

    .line 4
    .line 5
    const-class v1, Lcom/google/protobuf/p$d$b;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/protobuf/p$d$b;->a:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/protobuf/p$d$b;->e:Lcom/google/protobuf/C0;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/google/protobuf/p$d$b;->d:Lcom/google/protobuf/p$e;

    .line 12
    .line 13
    if-nez p0, :cond_1

    .line 14
    .line 15
    sget-object p0, Lcom/google/protobuf/p$e;->f:Lcom/google/protobuf/p$e;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/google/protobuf/p$e;

    .line 23
    .line 24
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/p$e;->isInitialized()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_2

    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    return p0

    .line 32
    :cond_2
    const/4 p0, 0x1

    .line 33
    return p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 1

    .line 5
    instance-of v0, p1, Lcom/google/protobuf/p$d;

    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Lcom/google/protobuf/p$d;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$d$b;->e(Lcom/google/protobuf/p$d;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$d$b;->f(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$d$b;->f(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 8
    instance-of v0, p1, Lcom/google/protobuf/p$d;

    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Lcom/google/protobuf/p$d;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$d$b;->e(Lcom/google/protobuf/p$d;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$d$b;->f(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$d$b;->f(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$d$b;

    return-object p0
.end method
