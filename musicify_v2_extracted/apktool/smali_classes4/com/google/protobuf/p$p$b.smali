.class public final Lcom/google/protobuf/p$p$b;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p$p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/google/protobuf/p$p$b;",
        ">;",
        "Lcom/google/protobuf/j0;"
    }
.end annotation


# instance fields
.field public a:I

.field public b:Ljava/io/Serializable;

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$l;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/google/protobuf/p$l;",
            "Lcom/google/protobuf/p$l$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public e:Lcom/google/protobuf/p$q;

.field public f:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/google/protobuf/p$q;",
            "Lcom/google/protobuf/p$q$b;",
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
    iput-object v0, p0, Lcom/google/protobuf/p$p$b;->b:Ljava/io/Serializable;

    .line 7
    .line 8
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 11
    .line 12
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/p$p$b;->c()Lcom/google/protobuf/z0;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/p$p$b;->e()Lcom/google/protobuf/C0;

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/p$p;
    .locals 3

    .line 1
    new-instance v0, Lcom/google/protobuf/p$p;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    .line 4
    .line 5
    .line 6
    const-string v1, ""

    .line 7
    .line 8
    iput-object v1, v0, Lcom/google/protobuf/p$p;->b:Ljava/io/Serializable;

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    iput-byte v1, v0, Lcom/google/protobuf/p$p;->e:B

    .line 12
    .line 13
    iget-object v1, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    iget v1, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 18
    .line 19
    and-int/lit8 v1, v1, 0x2

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-object v1, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 24
    .line 25
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iput-object v1, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 30
    .line 31
    iget v1, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 32
    .line 33
    and-int/lit8 v1, v1, -0x3

    .line 34
    .line 35
    iput v1, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 36
    .line 37
    :cond_0
    iget-object v1, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 38
    .line 39
    iput-object v1, v0, Lcom/google/protobuf/p$p;->c:Ljava/util/List;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {v1}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iput-object v1, v0, Lcom/google/protobuf/p$p;->c:Ljava/util/List;

    .line 47
    .line 48
    :goto_0
    iget v1, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    and-int/lit8 v2, v1, 0x1

    .line 53
    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    iget-object v2, p0, Lcom/google/protobuf/p$p$b;->b:Ljava/io/Serializable;

    .line 57
    .line 58
    iput-object v2, v0, Lcom/google/protobuf/p$p;->b:Ljava/io/Serializable;

    .line 59
    .line 60
    const/4 v2, 0x1

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    const/4 v2, 0x0

    .line 63
    :goto_1
    and-int/lit8 v1, v1, 0x4

    .line 64
    .line 65
    if-eqz v1, :cond_4

    .line 66
    .line 67
    iget-object v1, p0, Lcom/google/protobuf/p$p$b;->f:Lcom/google/protobuf/C0;

    .line 68
    .line 69
    if-nez v1, :cond_3

    .line 70
    .line 71
    iget-object v1, p0, Lcom/google/protobuf/p$p$b;->e:Lcom/google/protobuf/p$q;

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Lcom/google/protobuf/p$q;

    .line 79
    .line 80
    :goto_2
    iput-object v1, v0, Lcom/google/protobuf/p$p;->d:Lcom/google/protobuf/p$q;

    .line 81
    .line 82
    or-int/lit8 v2, v2, 0x2

    .line 83
    .line 84
    :cond_4
    iget v1, v0, Lcom/google/protobuf/p$p;->a:I

    .line 85
    .line 86
    or-int/2addr v1, v2

    .line 87
    iput v1, v0, Lcom/google/protobuf/p$p;->a:I

    .line 88
    .line 89
    :cond_5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    .line 90
    .line 91
    .line 92
    return-object v0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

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
    iput v0, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/protobuf/p$p$b;->b:Ljava/io/Serializable;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iput-object v1, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget v0, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 27
    .line 28
    and-int/lit8 v0, v0, -0x3

    .line 29
    .line 30
    iput v0, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 31
    .line 32
    iput-object v1, p0, Lcom/google/protobuf/p$p$b;->e:Lcom/google/protobuf/p$q;

    .line 33
    .line 34
    iget-object v0, p0, Lcom/google/protobuf/p$p$b;->f:Lcom/google/protobuf/C0;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iput-object v1, v0, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 39
    .line 40
    iput-object v1, p0, Lcom/google/protobuf/p$p$b;->f:Lcom/google/protobuf/C0;

    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public final build()Lcom/google/protobuf/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$p$b;->a()Lcom/google/protobuf/p$p;

    move-result-object p0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$p;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$p$b;->a()Lcom/google/protobuf/p$p;

    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/p$p;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$p$b;->a()Lcom/google/protobuf/p$p;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$p$b;->a()Lcom/google/protobuf/p$p;

    move-result-object p0

    return-object p0
.end method

.method public final c()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/google/protobuf/p$l;",
            "Lcom/google/protobuf/p$l$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 10
    .line 11
    and-int/lit8 v2, v2, 0x2

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$p$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$p$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$p$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/p$p$b;->b()V

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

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

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final e()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/google/protobuf/p$q;",
            "Lcom/google/protobuf/p$q$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$p$b;->f:Lcom/google/protobuf/C0;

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
    iget-object v0, p0, Lcom/google/protobuf/p$p$b;->e:Lcom/google/protobuf/p$q;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    sget-object v0, Lcom/google/protobuf/p$q;->f:Lcom/google/protobuf/p$q;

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
    check-cast v0, Lcom/google/protobuf/p$q;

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
    iput-object v1, p0, Lcom/google/protobuf/p$p$b;->f:Lcom/google/protobuf/C0;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    iput-object v0, p0, Lcom/google/protobuf/p$p$b;->e:Lcom/google/protobuf/p$q;

    .line 37
    .line 38
    :cond_2
    iget-object p0, p0, Lcom/google/protobuf/p$p$b;->f:Lcom/google/protobuf/C0;

    .line 39
    .line 40
    return-object p0
.end method

.method public final f(Lcom/google/protobuf/p$p;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/google/protobuf/p$p;->f:Lcom/google/protobuf/p$p;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, Lcom/google/protobuf/p$p;->a:I

    .line 7
    .line 8
    and-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p1, Lcom/google/protobuf/p$p;->b:Ljava/io/Serializable;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/google/protobuf/p$p$b;->b:Ljava/io/Serializable;

    .line 15
    .line 16
    iget v0, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    iput v0, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

    .line 26
    .line 27
    if-nez v0, :cond_4

    .line 28
    .line 29
    iget-object v0, p1, Lcom/google/protobuf/p$p;->c:Ljava/util/List;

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
    iget-object v0, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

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
    iget-object v0, p1, Lcom/google/protobuf/p$p;->c:Ljava/util/List;

    .line 46
    .line 47
    iput-object v0, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 48
    .line 49
    iget v0, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 50
    .line 51
    and-int/lit8 v0, v0, -0x3

    .line 52
    .line 53
    iput v0, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    iget v0, p0, Lcom/google/protobuf/p$p$b;->a:I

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
    iget-object v1, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 67
    .line 68
    .line 69
    iput-object v0, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 70
    .line 71
    iget v0, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 72
    .line 73
    or-int/lit8 v0, v0, 0x2

    .line 74
    .line 75
    iput v0, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 76
    .line 77
    :cond_3
    iget-object v0, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 78
    .line 79
    iget-object v1, p1, Lcom/google/protobuf/p$p;->c:Ljava/util/List;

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
    iget-object v0, p1, Lcom/google/protobuf/p$p;->c:Ljava/util/List;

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
    iget-object v0, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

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
    iget-object v0, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

    .line 107
    .line 108
    const/4 v1, 0x0

    .line 109
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 110
    .line 111
    iput-object v1, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

    .line 112
    .line 113
    iget-object v0, p1, Lcom/google/protobuf/p$p;->c:Ljava/util/List;

    .line 114
    .line 115
    iput-object v0, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 116
    .line 117
    iget v0, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 118
    .line 119
    and-int/lit8 v0, v0, -0x3

    .line 120
    .line 121
    iput v0, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 122
    .line 123
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 124
    .line 125
    if-eqz v0, :cond_5

    .line 126
    .line 127
    invoke-virtual {p0}, Lcom/google/protobuf/p$p$b;->c()Lcom/google/protobuf/z0;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    :cond_5
    iput-object v1, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_6
    iget-object v0, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

    .line 135
    .line 136
    iget-object v1, p1, Lcom/google/protobuf/p$p;->c:Ljava/util/List;

    .line 137
    .line 138
    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 139
    .line 140
    .line 141
    :cond_7
    :goto_1
    invoke-virtual {p1}, Lcom/google/protobuf/p$p;->hasOptions()Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_a

    .line 146
    .line 147
    invoke-virtual {p1}, Lcom/google/protobuf/p$p;->a()Lcom/google/protobuf/p$q;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    iget-object v1, p0, Lcom/google/protobuf/p$p$b;->f:Lcom/google/protobuf/C0;

    .line 152
    .line 153
    if-nez v1, :cond_9

    .line 154
    .line 155
    iget v1, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 156
    .line 157
    and-int/lit8 v2, v1, 0x4

    .line 158
    .line 159
    if-eqz v2, :cond_8

    .line 160
    .line 161
    iget-object v2, p0, Lcom/google/protobuf/p$p$b;->e:Lcom/google/protobuf/p$q;

    .line 162
    .line 163
    if-eqz v2, :cond_8

    .line 164
    .line 165
    sget-object v3, Lcom/google/protobuf/p$q;->f:Lcom/google/protobuf/p$q;

    .line 166
    .line 167
    if-eq v2, v3, :cond_8

    .line 168
    .line 169
    or-int/lit8 v1, v1, 0x4

    .line 170
    .line 171
    iput v1, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 172
    .line 173
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p0}, Lcom/google/protobuf/p$p$b;->e()Lcom/google/protobuf/C0;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    check-cast v1, Lcom/google/protobuf/p$q$b;

    .line 185
    .line 186
    invoke-virtual {v1, v0}, Lcom/google/protobuf/p$q$b;->m(Lcom/google/protobuf/p$q;)V

    .line 187
    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_8
    iput-object v0, p0, Lcom/google/protobuf/p$p$b;->e:Lcom/google/protobuf/p$q;

    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_9
    invoke-virtual {v1, v0}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 194
    .line 195
    .line 196
    :goto_2
    iget v0, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 197
    .line 198
    or-int/lit8 v0, v0, 0x4

    .line 199
    .line 200
    iput v0, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 201
    .line 202
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 203
    .line 204
    .line 205
    :cond_a
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 206
    .line 207
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    check-cast p1, Lcom/google/protobuf/p$p$b;

    .line 212
    .line 213
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 214
    .line 215
    .line 216
    return-void
.end method

.method public final g(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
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
    if-nez v0, :cond_7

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
    if-eq v1, v3, :cond_6

    .line 17
    .line 18
    const/16 v3, 0x12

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$p$b;->e()Lcom/google/protobuf/C0;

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
    iget v1, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 50
    .line 51
    or-int/lit8 v1, v1, 0x4

    .line 52
    .line 53
    iput v1, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    sget-object v1, Lcom/google/protobuf/p$l;->k:Lcom/google/protobuf/p$l$a;

    .line 57
    .line 58
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lcom/google/protobuf/p$l;

    .line 63
    .line 64
    iget-object v2, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

    .line 65
    .line 66
    if-nez v2, :cond_5

    .line 67
    .line 68
    iget v2, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 69
    .line 70
    and-int/lit8 v2, v2, 0x2

    .line 71
    .line 72
    if-nez v2, :cond_4

    .line 73
    .line 74
    new-instance v2, Ljava/util/ArrayList;

    .line 75
    .line 76
    iget-object v3, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 77
    .line 78
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 79
    .line 80
    .line 81
    iput-object v2, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 82
    .line 83
    iget v2, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 84
    .line 85
    or-int/lit8 v2, v2, 0x2

    .line 86
    .line 87
    iput v2, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 88
    .line 89
    :cond_4
    iget-object v2, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 90
    .line 91
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_5
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    iput-object v1, p0, Lcom/google/protobuf/p$p$b;->b:Ljava/io/Serializable;

    .line 104
    .line 105
    iget v1, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 106
    .line 107
    or-int/2addr v1, v2

    .line 108
    iput v1, p0, Lcom/google/protobuf/p$p$b;->a:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 116
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 117
    .line 118
    .line 119
    throw p1

    .line 120
    :cond_7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$p;->f:Lcom/google/protobuf/p$p;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$p;->f:Lcom/google/protobuf/p$p;

    return-object p0
.end method

.method public final getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->u:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->v:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/google/protobuf/p$p;

    .line 4
    .line 5
    const-class v1, Lcom/google/protobuf/p$p$b;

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
    iget-object v2, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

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
    iget-object v2, p0, Lcom/google/protobuf/p$p$b;->d:Lcom/google/protobuf/z0;

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, Lcom/google/protobuf/p$p$b;->c:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lcom/google/protobuf/p$l;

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
    check-cast v2, Lcom/google/protobuf/p$l;

    .line 40
    .line 41
    :goto_2
    invoke-virtual {v2}, Lcom/google/protobuf/p$l;->isInitialized()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    iget v1, p0, Lcom/google/protobuf/p$p$b;->a:I

    .line 52
    .line 53
    and-int/lit8 v1, v1, 0x4

    .line 54
    .line 55
    if-eqz v1, :cond_6

    .line 56
    .line 57
    iget-object v1, p0, Lcom/google/protobuf/p$p$b;->f:Lcom/google/protobuf/C0;

    .line 58
    .line 59
    if-nez v1, :cond_4

    .line 60
    .line 61
    iget-object p0, p0, Lcom/google/protobuf/p$p$b;->e:Lcom/google/protobuf/p$q;

    .line 62
    .line 63
    if-nez p0, :cond_5

    .line 64
    .line 65
    sget-object p0, Lcom/google/protobuf/p$q;->f:Lcom/google/protobuf/p$q;

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Lcom/google/protobuf/p$q;

    .line 73
    .line 74
    :cond_5
    :goto_3
    invoke-virtual {p0}, Lcom/google/protobuf/p$q;->isInitialized()Z

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    if-nez p0, :cond_6

    .line 79
    .line 80
    :goto_4
    return v0

    .line 81
    :cond_6
    const/4 p0, 0x1

    .line 82
    return p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 1

    .line 5
    instance-of v0, p1, Lcom/google/protobuf/p$p;

    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Lcom/google/protobuf/p$p;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$p$b;->f(Lcom/google/protobuf/p$p;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$p$b;->g(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$p$b;->g(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 8
    instance-of v0, p1, Lcom/google/protobuf/p$p;

    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Lcom/google/protobuf/p$p;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$p$b;->f(Lcom/google/protobuf/p$p;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$p$b;->g(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$p$b;->g(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$p$b;

    return-object p0
.end method
