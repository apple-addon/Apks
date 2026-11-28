.class public final Lcom/google/protobuf/k0$d;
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
    name = "d"
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/D$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/D$b<",
            "Lcom/google/protobuf/q$g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/protobuf/D$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/D$b<",
            "Lcom/google/protobuf/q$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/k0$d;->a:Lcom/google/protobuf/D$b;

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
    if-nez v0, :cond_2

    .line 7
    .line 8
    iget-object p0, p0, Lcom/google/protobuf/k0$d;->a:Lcom/google/protobuf/D$b;

    .line 9
    .line 10
    invoke-virtual {p0, p3}, Lcom/google/protobuf/D$b;->h(Lcom/google/protobuf/q$g;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, p3}, Lcom/google/protobuf/D$b;->f(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    instance-of v1, v0, Lcom/google/protobuf/g0$a;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    check-cast v0, Lcom/google/protobuf/g0$a;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    check-cast v0, Lcom/google/protobuf/g0;

    .line 28
    .line 29
    invoke-interface {v0}, Lcom/google/protobuf/g0;->toBuilder()Lcom/google/protobuf/g0$a;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0, p3, v0}, Lcom/google/protobuf/D$b;->o(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-virtual {p1, v0, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    throw v1

    .line 41
    :cond_2
    throw v1
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/k0$d;->a:Lcom/google/protobuf/D$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/D$b;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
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
    iget-object p0, p0, Lcom/google/protobuf/k0$d;->a:Lcom/google/protobuf/D$b;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Lcom/google/protobuf/D$b;->h(Lcom/google/protobuf/q$g;)Z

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
    if-nez v0, :cond_2

    .line 9
    .line 10
    iget-object p0, p0, Lcom/google/protobuf/k0$d;->a:Lcom/google/protobuf/D$b;

    .line 11
    .line 12
    invoke-virtual {p0, p3}, Lcom/google/protobuf/D$b;->h(Lcom/google/protobuf/q$g;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, p3}, Lcom/google/protobuf/D$b;->f(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    instance-of v2, v0, Lcom/google/protobuf/g0$a;

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    check-cast v0, Lcom/google/protobuf/g0$a;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    check-cast v0, Lcom/google/protobuf/g0;

    .line 30
    .line 31
    invoke-interface {v0}, Lcom/google/protobuf/g0;->toBuilder()Lcom/google/protobuf/g0$a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p0, p3, v0}, Lcom/google/protobuf/D$b;->o(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 39
    .line 40
    invoke-virtual {p1, p0, v0, p2}, Lcom/google/protobuf/i;->s(ILcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    throw v2

    .line 45
    :cond_2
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
    iget-object v0, p0, Lcom/google/protobuf/k0$d;->a:Lcom/google/protobuf/D$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/D$b;->o(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
