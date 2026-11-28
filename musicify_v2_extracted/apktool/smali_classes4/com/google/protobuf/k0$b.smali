.class public final Lcom/google/protobuf/k0$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/k0$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/k0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/a$a;

.field public b:Z


# direct methods
.method public constructor <init>(Lcom/google/protobuf/a$a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/google/protobuf/k0$b;->b:Z

    .line 6
    .line 7
    iput-object p1, p0, Lcom/google/protobuf/k0$b;->a:Lcom/google/protobuf/a$a;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/protobuf/i;Lcom/google/protobuf/x;Lcom/google/protobuf/q$g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Lcom/google/protobuf/q$g;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/google/protobuf/k0$b;->a:Lcom/google/protobuf/a$a;

    .line 6
    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    invoke-interface {v1, p3}, Lcom/google/protobuf/j0;->hasField(Lcom/google/protobuf/q$g;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, p3}, Lcom/google/protobuf/k0$b;->g(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1, v0, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    invoke-interface {v1, p3}, Lcom/google/protobuf/d0$a;->newBuilderForField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v1, p3}, Lcom/google/protobuf/j0;->getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcom/google/protobuf/d0;

    .line 34
    .line 35
    invoke-interface {v0, v1}, Lcom/google/protobuf/d0$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-interface {v1, p3}, Lcom/google/protobuf/d0$a;->newBuilderForField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :goto_0
    invoke-virtual {p1, v0, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v0}, Lcom/google/protobuf/d0$a;->buildPartial()Lcom/google/protobuf/d0;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p0, p3, p1}, Lcom/google/protobuf/k0$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    invoke-interface {v1, p3}, Lcom/google/protobuf/d0$a;->newBuilderForField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p1, v0, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v0}, Lcom/google/protobuf/d0$a;->buildPartial()Lcom/google/protobuf/d0;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p0, p3, p1}, Lcom/google/protobuf/k0$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;
    .locals 1

    .line 1
    instance-of v0, p2, Lcom/google/protobuf/g0$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p2, Lcom/google/protobuf/g0$a;

    .line 6
    .line 7
    invoke-interface {p2}, Lcom/google/protobuf/g0$a;->buildPartial()Lcom/google/protobuf/g0;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/k0$b;->a:Lcom/google/protobuf/a$a;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, Lcom/google/protobuf/d0$a;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public final b(Lcom/google/protobuf/v;Lcom/google/protobuf/q$b;I)Lcom/google/protobuf/v$b;
    .locals 0

    .line 1
    invoke-virtual {p1, p2, p3}, Lcom/google/protobuf/v;->b(Lcom/google/protobuf/q$b;I)Lcom/google/protobuf/v$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/k0$b;->a:Lcom/google/protobuf/a$a;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, Lcom/google/protobuf/j0;->hasField(Lcom/google/protobuf/q$g;)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public final d(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/T0$d;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->w()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    sget-object p0, Lcom/google/protobuf/T0$d;->STRICT:Lcom/google/protobuf/T0$d;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->i()Z

    .line 11
    .line 12
    .line 13
    sget-object p0, Lcom/google/protobuf/T0$d;->LOOSE:Lcom/google/protobuf/T0$d;

    .line 14
    .line 15
    return-object p0
.end method

.method public final e(Lcom/google/protobuf/i;Lcom/google/protobuf/x;Lcom/google/protobuf/q$g;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Lcom/google/protobuf/q$g;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p3, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/google/protobuf/k0$b;->a:Lcom/google/protobuf/a$a;

    .line 8
    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    invoke-interface {v2, p3}, Lcom/google/protobuf/j0;->hasField(Lcom/google/protobuf/q$g;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p3}, Lcom/google/protobuf/k0$b;->g(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 24
    .line 25
    invoke-virtual {p1, p0, v0, p2}, Lcom/google/protobuf/i;->s(ILcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    invoke-interface {v2, p3}, Lcom/google/protobuf/d0$a;->newBuilderForField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v2, p3}, Lcom/google/protobuf/j0;->getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Lcom/google/protobuf/d0;

    .line 38
    .line 39
    invoke-interface {v0, v2}, Lcom/google/protobuf/d0$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-interface {v2, p3}, Lcom/google/protobuf/d0$a;->newBuilderForField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :goto_0
    iget v1, v1, Lcom/google/protobuf/p$g;->c:I

    .line 48
    .line 49
    invoke-virtual {p1, v1, v0, p2}, Lcom/google/protobuf/i;->s(ILcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v0}, Lcom/google/protobuf/d0$a;->buildPartial()Lcom/google/protobuf/d0;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p0, p3, p1}, Lcom/google/protobuf/k0$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    invoke-interface {v2, p3}, Lcom/google/protobuf/d0$a;->newBuilderForField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iget v1, v1, Lcom/google/protobuf/p$g;->c:I

    .line 65
    .line 66
    invoke-virtual {p1, v1, v0, p2}, Lcom/google/protobuf/i;->s(ILcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v0}, Lcom/google/protobuf/d0$a;->buildPartial()Lcom/google/protobuf/d0;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p0, p3, p1}, Lcom/google/protobuf/k0$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final f(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/k0$b;->a:Lcom/google/protobuf/a$a;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-interface {p0, p1}, Lcom/google/protobuf/d0$a;->newBuilderForField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;

    .line 5
    .line 6
    .line 7
    throw p1
.end method

.method public final g(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/protobuf/k0$b;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    iget-object v0, p0, Lcom/google/protobuf/k0$b;->a:Lcom/google/protobuf/a$a;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lcom/google/protobuf/d0$a;->getFieldBuilder(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;

    .line 8
    .line 9
    .line 10
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return-object p0

    .line 12
    :catch_0
    const/4 p1, 0x0

    .line 13
    iput-boolean p1, p0, Lcom/google/protobuf/k0$b;->b:Z

    .line 14
    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return-object p0
.end method

.method public final getContainerType()Lcom/google/protobuf/k0$e$a;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/k0$e$a;->MESSAGE:Lcom/google/protobuf/k0$e$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/google/protobuf/k0$b;->a:Lcom/google/protobuf/a$a;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    instance-of v0, p2, Lcom/google/protobuf/g0$a;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/google/protobuf/k0$b;->g(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eq p2, v0, :cond_0

    .line 18
    .line 19
    check-cast p2, Lcom/google/protobuf/g0$a;

    .line 20
    .line 21
    invoke-interface {p2}, Lcom/google/protobuf/g0$a;->buildPartial()Lcom/google/protobuf/g0;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-interface {v1, p1, p2}, Lcom/google/protobuf/d0$a;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;

    .line 26
    .line 27
    .line 28
    :cond_0
    return-object p0

    .line 29
    :cond_1
    invoke-interface {v1, p1, p2}, Lcom/google/protobuf/d0$a;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;

    .line 30
    .line 31
    .line 32
    return-object p0
.end method
