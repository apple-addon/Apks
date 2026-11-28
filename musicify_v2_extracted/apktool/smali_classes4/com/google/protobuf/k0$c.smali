.class public final Lcom/google/protobuf/k0$c;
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
    name = "c"
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/D;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/D<",
            "Lcom/google/protobuf/q$g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/protobuf/D;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/D<",
            "Lcom/google/protobuf/q$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/k0$c;->a:Lcom/google/protobuf/D;

    .line 5
    .line 6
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
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-object p0, p0, Lcom/google/protobuf/k0$c;->a:Lcom/google/protobuf/D;

    .line 9
    .line 10
    invoke-virtual {p0, p3}, Lcom/google/protobuf/D;->l(Lcom/google/protobuf/q$g;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, p3}, Lcom/google/protobuf/D;->h(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/google/protobuf/g0;

    .line 21
    .line 22
    invoke-interface {v0}, Lcom/google/protobuf/g0;->toBuilder()Lcom/google/protobuf/g0$a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1, v0, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0}, Lcom/google/protobuf/g0$a;->buildPartial()Lcom/google/protobuf/g0;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, p3, p1}, Lcom/google/protobuf/D;->s(Lcom/google/protobuf/D$c;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    throw v1

    .line 38
    :cond_1
    throw v1
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/k0$c;->a:Lcom/google/protobuf/D;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->i()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    invoke-static {p1, p2}, Lcom/google/protobuf/D;->t(Lcom/google/protobuf/D$c;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/google/protobuf/D;->h(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    new-instance v1, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object v0, v0, Lcom/google/protobuf/D;->a:Lcom/google/protobuf/E0;

    .line 27
    .line 28
    invoke-virtual {v0, p1, v1}, Lcom/google/protobuf/E0;->i(Ljava/lang/Comparable;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    check-cast v1, Ljava/util/List;

    .line 33
    .line 34
    :goto_0
    invoke-interface {v1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 39
    .line 40
    const-string p1, "addRepeatedField() can only be called on repeated fields."

    .line 41
    .line 42
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0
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
    iget-object p0, p0, Lcom/google/protobuf/k0$c;->a:Lcom/google/protobuf/D;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Lcom/google/protobuf/D;->l(Lcom/google/protobuf/q$g;)Z

    .line 5
    .line 6
    .line 7
    throw v0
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
    sget-object p0, Lcom/google/protobuf/T0$d;->LOOSE:Lcom/google/protobuf/T0$d;

    .line 11
    .line 12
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
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    iget-object p0, p0, Lcom/google/protobuf/k0$c;->a:Lcom/google/protobuf/D;

    .line 11
    .line 12
    invoke-virtual {p0, p3}, Lcom/google/protobuf/D;->l(Lcom/google/protobuf/q$g;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p3}, Lcom/google/protobuf/D;->h(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/google/protobuf/g0;

    .line 23
    .line 24
    invoke-interface {v0}, Lcom/google/protobuf/g0;->toBuilder()Lcom/google/protobuf/g0$a;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget v1, v1, Lcom/google/protobuf/p$g;->c:I

    .line 29
    .line 30
    invoke-virtual {p1, v1, v0, p2}, Lcom/google/protobuf/i;->s(ILcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0}, Lcom/google/protobuf/g0$a;->buildPartial()Lcom/google/protobuf/g0;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0, p3, p1}, Lcom/google/protobuf/D;->s(Lcom/google/protobuf/D$c;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    throw v2

    .line 42
    :cond_1
    throw v2
.end method

.method public final f(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
.end method

.method public final getContainerType()Lcom/google/protobuf/k0$e$a;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/k0$e$a;->EXTENSION_SET:Lcom/google/protobuf/k0$e$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/k0$c;->a:Lcom/google/protobuf/D;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/D;->s(Lcom/google/protobuf/D$c;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
