.class public final Lcom/google/protobuf/I$f$f;
.super Lcom/google/protobuf/I$f$e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/I$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation


# instance fields
.field public final c:Ljava/lang/reflect/Method;

.field public final d:Ljava/lang/reflect/Method;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/google/protobuf/I$f$e;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/google/protobuf/I$f$e;->a:Ljava/lang/Class;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    new-array v0, v0, [Ljava/lang/Class;

    .line 8
    .line 9
    const-string v1, "newBuilder"

    .line 10
    .line 11
    invoke-static {p2, v1, v0}, Lcom/google/protobuf/I;->access$1000(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iput-object p2, p0, Lcom/google/protobuf/I$f$f;->c:Ljava/lang/reflect/Method;

    .line 16
    .line 17
    const-string p2, "get"

    .line 18
    .line 19
    const-string v0, "Builder"

    .line 20
    .line 21
    invoke-static {p2, p1, v0}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    sget-object p2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 26
    .line 27
    filled-new-array {p2}, [Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-static {p3, p1, p2}, Lcom/google/protobuf/I;->access$1000(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lcom/google/protobuf/I$f$f;->d:Ljava/lang/reflect/Method;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/protobuf/I$b;I)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iget-object p0, p0, Lcom/google/protobuf/I$f$f;->d:Ljava/lang/reflect/Method;

    .line 10
    .line 11
    invoke-static {p0, p1, p2}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/google/protobuf/d0$a;

    .line 16
    .line 17
    return-object p0
.end method

.method public final i(Lcom/google/protobuf/I$b;Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/I$f$e;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    new-array v0, v0, [Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/google/protobuf/I$f$f;->c:Ljava/lang/reflect/Method;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-static {v1, v2, v0}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/google/protobuf/d0$a;

    .line 21
    .line 22
    check-cast p2, Lcom/google/protobuf/d0;

    .line 23
    .line 24
    invoke-interface {v0, p2}, Lcom/google/protobuf/d0$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-interface {p2}, Lcom/google/protobuf/d0$a;->build()Lcom/google/protobuf/d0;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    :goto_0
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$f$e;->i(Lcom/google/protobuf/I$b;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final j()Lcom/google/protobuf/d0$a;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/protobuf/I$f$f;->c:Ljava/lang/reflect/Method;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {p0, v1, v0}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/google/protobuf/d0$a;

    .line 12
    .line 13
    return-object p0
.end method

.method public final m(Lcom/google/protobuf/I$b;ILjava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/I$f$e;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {v0, p3}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    new-array v0, v0, [Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/google/protobuf/I$f$f;->c:Ljava/lang/reflect/Method;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-static {v1, v2, v0}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/google/protobuf/d0$a;

    .line 21
    .line 22
    check-cast p3, Lcom/google/protobuf/d0;

    .line 23
    .line 24
    invoke-interface {v0, p3}, Lcom/google/protobuf/d0$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-interface {p3}, Lcom/google/protobuf/d0$a;->build()Lcom/google/protobuf/d0;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    :goto_0
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$f$e;->m(Lcom/google/protobuf/I$b;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
