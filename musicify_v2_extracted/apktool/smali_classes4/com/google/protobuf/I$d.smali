.class public abstract Lcom/google/protobuf/I$d;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/I;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<MessageType:",
        "Lcom/google/protobuf/I$e;",
        "BuilderType:",
        "Lcom/google/protobuf/I$d<",
        "TMessageType;TBuilderType;>;>",
        "Lcom/google/protobuf/I$b<",
        "TBuilderType;>;",
        "Lcom/google/protobuf/j0;"
    }
.end annotation


# instance fields
.field public a:Lcom/google/protobuf/D$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/D$b<",
            "Lcom/google/protobuf/q$g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/q$g;",
            "Ljava/lang/Object;",
            ")TBuilderType;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->j(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->e()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/D$b;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/google/protobuf/I$d;

    .line 29
    .line 30
    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/I$d;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/I$d;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    return-object p0
.end method

.method public b()Lcom/google/protobuf/I$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TBuilderType;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 3
    .line 4
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, Lcom/google/protobuf/I$d;

    .line 9
    .line 10
    return-object p0
.end method

.method public c(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/q$g;",
            ")TBuilderType;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->j(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->e()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/google/protobuf/D$b;->c(Lcom/google/protobuf/q$g;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/google/protobuf/I$d;

    .line 29
    .line 30
    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->b()Lcom/google/protobuf/I$d;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->b()Lcom/google/protobuf/I$d;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->b()Lcom/google/protobuf/I$d;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->b()Lcom/google/protobuf/I$d;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->c(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$d;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->c(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$d;

    move-result-object p0

    return-object p0
.end method

.method public final e()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/google/protobuf/D;->d:Lcom/google/protobuf/D;

    .line 6
    .line 7
    new-instance v0, Lcom/google/protobuf/D$b;

    .line 8
    .line 9
    sget v1, Lcom/google/protobuf/E0;->h:I

    .line 10
    .line 11
    new-instance v1, Lcom/google/protobuf/D0;

    .line 12
    .line 13
    const/16 v2, 0x10

    .line 14
    .line 15
    invoke-direct {v1, v2}, Lcom/google/protobuf/E0;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v1, v0, Lcom/google/protobuf/D$b;->a:Lcom/google/protobuf/D0;

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    iput-boolean v1, v0, Lcom/google/protobuf/D$b;->c:Z

    .line 25
    .line 26
    iput-object v0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final f()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/D$b;->i()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final g(Lcom/google/protobuf/I$e;)V
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->e()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/google/protobuf/D$b;->j(Lcom/google/protobuf/D;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final getAllFields()Ljava/util/Map;
    .locals 1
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
    invoke-static {p0}, Lcom/google/protobuf/I$b;->access$900(Lcom/google/protobuf/I$b;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/D$b;->e()Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {v0, p0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->j(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/protobuf/D$b;->f(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-static {p1, p0, v0}, Lcom/google/protobuf/D$b;->m(Lcom/google/protobuf/D$c;Ljava/lang/Object;Z)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    :goto_0
    if-nez p0, :cond_2

    .line 28
    .line 29
    iget-object p0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    sget-object v0, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 36
    .line 37
    if-ne p0, v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, Lcom/google/protobuf/s;->a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/s;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_1
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->p()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    :cond_2
    return-object p0

    .line 53
    :cond_3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method

.method public final getFieldBuilder(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->j(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 19
    .line 20
    if-ne v0, v1, :cond_3

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->e()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Lcom/google/protobuf/D$b;->f(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v1, Lcom/google/protobuf/s$c;

    .line 38
    .line 39
    invoke-direct {v1, v0}, Lcom/google/protobuf/s$c;-><init>(Lcom/google/protobuf/q$b;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 43
    .line 44
    invoke-virtual {v0, p1, v1}, Lcom/google/protobuf/D$b;->o(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 48
    .line 49
    .line 50
    return-object v1

    .line 51
    :cond_0
    instance-of v1, v0, Lcom/google/protobuf/d0$a;

    .line 52
    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    check-cast v0, Lcom/google/protobuf/d0$a;

    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_1
    instance-of v1, v0, Lcom/google/protobuf/d0;

    .line 59
    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    check-cast v0, Lcom/google/protobuf/d0;

    .line 63
    .line 64
    invoke-interface {v0}, Lcom/google/protobuf/d0;->toBuilder()Lcom/google/protobuf/d0$a;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iget-object v1, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 69
    .line 70
    invoke-virtual {v1, p1, v0}, Lcom/google/protobuf/D$b;->o(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 74
    .line 75
    .line 76
    return-object v0

    .line 77
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 78
    .line 79
    const-string p1, "getRepeatedFieldBuilder() called on a non-Message type."

    .line 80
    .line 81
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p0

    .line 85
    :cond_3
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 86
    .line 87
    const-string p1, "getFieldBuilder() called on a non-Message type."

    .line 88
    .line 89
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p0

    .line 93
    :cond_4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->getFieldBuilder(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0
.end method

.method public final getRepeatedField(Lcom/google/protobuf/q$g;I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->j(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/google/protobuf/D$b;->d:Z

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/D$b;->d()V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/D$b;->g(Lcom/google/protobuf/q$g;I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const/4 p1, 0x1

    .line 28
    invoke-static {p0, p1}, Lcom/google/protobuf/D$b;->l(Ljava/lang/Object;Z)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 34
    .line 35
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 36
    .line 37
    .line 38
    throw p0

    .line 39
    :cond_2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->getRepeatedField(Lcom/google/protobuf/q$g;I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public final getRepeatedFieldBuilder(Lcom/google/protobuf/q$g;I)Lcom/google/protobuf/d0$a;
    .locals 3

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->j(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->e()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 22
    .line 23
    const-string v2, "getRepeatedFieldBuilder() called on a non-Message type."

    .line 24
    .line 25
    if-ne v0, v1, :cond_2

    .line 26
    .line 27
    iget-object v0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 28
    .line 29
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/D$b;->g(Lcom/google/protobuf/q$g;I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    instance-of v1, v0, Lcom/google/protobuf/d0$a;

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    check-cast v0, Lcom/google/protobuf/d0$a;

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_0
    instance-of v1, v0, Lcom/google/protobuf/d0;

    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    check-cast v0, Lcom/google/protobuf/d0;

    .line 45
    .line 46
    invoke-interface {v0}, Lcom/google/protobuf/d0;->toBuilder()Lcom/google/protobuf/d0$a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 51
    .line 52
    invoke-virtual {v1, p1, p2, v0}, Lcom/google/protobuf/D$b;->p(Lcom/google/protobuf/q$g;ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 56
    .line 57
    .line 58
    return-object v0

    .line 59
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 60
    .line 61
    invoke-direct {p0, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 66
    .line 67
    invoke-direct {p0, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->getRepeatedFieldBuilder(Lcom/google/protobuf/q$g;I)Lcom/google/protobuf/d0$a;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0
.end method

.method public final getRepeatedFieldCount(Lcom/google/protobuf/q$g;)I
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->j(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    return v0

    .line 18
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->i()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/google/protobuf/D$b;->f(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-nez p0, :cond_1

    .line 32
    .line 33
    return v0

    .line 34
    :cond_1
    check-cast p0, Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    return p0

    .line 41
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 42
    .line 43
    const-string p1, "getRepeatedFieldCount() can only be called on repeated fields."

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->getRepeatedFieldCount(Lcom/google/protobuf/q$g;)I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    return p0
.end method

.method public h(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/q$g;",
            "Ljava/lang/Object;",
            ")TBuilderType;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->j(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->e()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/D$b;->o(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/google/protobuf/I$d;

    .line 29
    .line 30
    return-object p0
.end method

.method public final hasField(Lcom/google/protobuf/q$g;)Z
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->j(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/protobuf/D$b;->h(Lcom/google/protobuf/q$g;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->hasField(Lcom/google/protobuf/q$g;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0
.end method

.method public i(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/q$g;",
            "I",
            "Ljava/lang/Object;",
            ")TBuilderType;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$d;->j(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->e()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2, p3}, Lcom/google/protobuf/D$b;->p(Lcom/google/protobuf/q$g;ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/google/protobuf/I$d;

    .line 29
    .line 30
    return-object p0
.end method

.method public isInitialized()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->isInitialized()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->f()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public final j(Lcom/google/protobuf/q$g;)V
    .locals 0

    .line 1
    iget-object p1, p1, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getDescriptorForType()Lcom/google/protobuf/q$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-ne p1, p0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string p1, "FieldDescriptor does not match message type."

    .line 13
    .line 14
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public final newBuilderForField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance p1, Lcom/google/protobuf/s$c;

    .line 14
    .line 15
    invoke-direct {p1, p0}, Lcom/google/protobuf/s$c;-><init>(Lcom/google/protobuf/q$b;)V

    .line 16
    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->newBuilderForField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public final parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$d;->e()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getUnknownFieldSetBuilder()Lcom/google/protobuf/M0$a;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getDescriptorForType()Lcom/google/protobuf/q$b;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    new-instance v4, Lcom/google/protobuf/k0$d;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    .line 18
    .line 19
    invoke-direct {v4, p0}, Lcom/google/protobuf/k0$d;-><init>(Lcom/google/protobuf/D$b;)V

    .line 20
    .line 21
    .line 22
    move-object v0, p1

    .line 23
    move-object v2, p2

    .line 24
    move v5, p3

    .line 25
    invoke-static/range {v0 .. v5}, Lcom/google/protobuf/k0;->d(Lcom/google/protobuf/i;Lcom/google/protobuf/M0$a;Lcom/google/protobuf/x;Lcom/google/protobuf/q$b;Lcom/google/protobuf/k0$e;I)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/I$d;->h(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/I$d;->h(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/protobuf/I$d;->i(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/protobuf/I$d;->i(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$d;

    move-result-object p0

    return-object p0
.end method
