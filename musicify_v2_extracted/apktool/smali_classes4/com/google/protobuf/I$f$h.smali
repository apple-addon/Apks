.class public Lcom/google/protobuf/I$f$h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/I$f$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/I$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/I$f$h$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final b:Lcom/google/protobuf/q$g;

.field public final c:Z

.field public final d:Z

.field public final e:Lcom/google/protobuf/I$f$h$a;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/q$g;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/q$g;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "+",
            "Lcom/google/protobuf/I;",
            ">;",
            "Ljava/lang/Class<",
            "+",
            "Lcom/google/protobuf/I$b;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/google/protobuf/q$k;->o()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    move v8, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v8, v1

    .line 19
    :goto_0
    iput-boolean v8, p0, Lcom/google/protobuf/I$f$h;->c:Z

    .line 20
    .line 21
    iget-object v0, p1, Lcom/google/protobuf/q$g;->d:Lcom/google/protobuf/q$h;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->r()Lcom/google/protobuf/q$h$a;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    sget-object v4, Lcom/google/protobuf/q$h$a;->PROTO2:Lcom/google/protobuf/q$h$a;

    .line 28
    .line 29
    if-eq v3, v4, :cond_3

    .line 30
    .line 31
    iget-boolean v3, p1, Lcom/google/protobuf/q$g;->f:Z

    .line 32
    .line 33
    if-nez v3, :cond_3

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->r()Lcom/google/protobuf/q$h$a;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-ne v0, v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->t()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    iget-object v0, p1, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    .line 48
    .line 49
    if-nez v0, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    if-nez v8, :cond_2

    .line 53
    .line 54
    iget-object v0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sget-object v3, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 61
    .line 62
    if-ne v0, v3, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    move v9, v1

    .line 66
    goto :goto_2

    .line 67
    :cond_3
    :goto_1
    move v9, v2

    .line 68
    :goto_2
    iput-boolean v9, p0, Lcom/google/protobuf/I$f$h;->d:Z

    .line 69
    .line 70
    new-instance v3, Lcom/google/protobuf/I$f$h$a;

    .line 71
    .line 72
    move-object v4, p2

    .line 73
    move-object v5, p3

    .line 74
    move-object v6, p4

    .line 75
    move-object v7, p5

    .line 76
    invoke-direct/range {v3 .. v9}, Lcom/google/protobuf/I$f$h$a;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;ZZ)V

    .line 77
    .line 78
    .line 79
    iput-object p1, p0, Lcom/google/protobuf/I$f$h;->b:Lcom/google/protobuf/q$g;

    .line 80
    .line 81
    iget-object p1, v3, Lcom/google/protobuf/I$f$h$a;->a:Ljava/lang/reflect/Method;

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Lcom/google/protobuf/I$f$h;->a:Ljava/lang/Class;

    .line 88
    .line 89
    iput-object v3, p0, Lcom/google/protobuf/I$f$h;->e:Lcom/google/protobuf/I$f$h$a;

    .line 90
    .line 91
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/protobuf/I$b;I)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "getRepeatedFieldBuilder() called on a non-Message type."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public b(Lcom/google/protobuf/I;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$f$h;->k(Lcom/google/protobuf/I;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final c(Lcom/google/protobuf/I$b;)I
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "getRepeatedFieldSize() called on a singular field."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final d(Lcom/google/protobuf/I$b;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/protobuf/I$f$h;->e:Lcom/google/protobuf/I$f$h$a;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/protobuf/I$f$h$a;->f:Ljava/lang/reflect/Method;

    .line 7
    .line 8
    invoke-static {p0, p1, v0}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final e(ILcom/google/protobuf/I;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "getRepeatedField() called on a singular field."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final f(Lcom/google/protobuf/I;)I
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "getRepeatedFieldSize() called on a singular field."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public g(Lcom/google/protobuf/I$b;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I$f$h;->e:Lcom/google/protobuf/I$f$h$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/I$f$h$a;->c:Ljava/lang/reflect/Method;

    .line 4
    .line 5
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p0, p1, p2}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public h(Lcom/google/protobuf/I$b;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "getFieldBuilder() called on a non-Message type."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final i(Lcom/google/protobuf/I$b;Ljava/lang/Object;)V
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "addRepeatedField() called on a singular field."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public j()Lcom/google/protobuf/d0$a;
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "newBuilderForField() called on a non-Message type."

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public k(Lcom/google/protobuf/I;)Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/protobuf/I$f$h;->e:Lcom/google/protobuf/I$f$h$a;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/protobuf/I$f$h$a;->a:Ljava/lang/reflect/Method;

    .line 7
    .line 8
    invoke-static {p0, p1, v0}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final l(Lcom/google/protobuf/I;)Z
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/google/protobuf/I$f$h;->d:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/protobuf/I$f$h;->e:Lcom/google/protobuf/I$f$h$a;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/google/protobuf/I$f$h;->c:Z

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    iget-object v4, p0, Lcom/google/protobuf/I$f$h;->b:Lcom/google/protobuf/q$g;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    new-array p0, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v0, v1, Lcom/google/protobuf/I$f$h$a;->g:Ljava/lang/reflect/Method;

    .line 18
    .line 19
    invoke-static {v0, p1, p0}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lcom/google/protobuf/K$c;

    .line 24
    .line 25
    invoke-interface {p0}, Lcom/google/protobuf/K$c;->getNumber()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    iget-object p1, v4, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 30
    .line 31
    iget p1, p1, Lcom/google/protobuf/p$g;->c:I

    .line 32
    .line 33
    if-ne p0, p1, :cond_0

    .line 34
    .line 35
    return v3

    .line 36
    :cond_0
    return v2

    .line 37
    :cond_1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$f$h;->k(Lcom/google/protobuf/I;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v4}, Lcom/google/protobuf/q$g;->p()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    xor-int/2addr p0, v3

    .line 50
    return p0

    .line 51
    :cond_2
    new-array p0, v2, [Ljava/lang/Object;

    .line 52
    .line 53
    iget-object v0, v1, Lcom/google/protobuf/I$f$h$a;->d:Ljava/lang/reflect/Method;

    .line 54
    .line 55
    invoke-static {v0, p1, p0}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Ljava/lang/Boolean;

    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    return p0
.end method

.method public final m(Lcom/google/protobuf/I$b;ILjava/lang/Object;)V
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "setRepeatedField() called on a singular field."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final n(Lcom/google/protobuf/I$b;I)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "getRepeatedField() called on a singular field."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public o(Lcom/google/protobuf/I$b;)Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/protobuf/I$f$h;->e:Lcom/google/protobuf/I$f$h$a;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/protobuf/I$f$h$a;->b:Ljava/lang/reflect/Method;

    .line 7
    .line 8
    invoke-static {p0, p1, v0}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final p(Lcom/google/protobuf/I$b;)Z
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/google/protobuf/I$f$h;->d:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/protobuf/I$f$h;->e:Lcom/google/protobuf/I$f$h$a;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/google/protobuf/I$f$h;->c:Z

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    iget-object v4, p0, Lcom/google/protobuf/I$f$h;->b:Lcom/google/protobuf/q$g;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    new-array p0, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v0, v1, Lcom/google/protobuf/I$f$h$a;->h:Ljava/lang/reflect/Method;

    .line 18
    .line 19
    invoke-static {v0, p1, p0}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lcom/google/protobuf/K$c;

    .line 24
    .line 25
    invoke-interface {p0}, Lcom/google/protobuf/K$c;->getNumber()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    iget-object p1, v4, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 30
    .line 31
    iget p1, p1, Lcom/google/protobuf/p$g;->c:I

    .line 32
    .line 33
    if-ne p0, p1, :cond_0

    .line 34
    .line 35
    return v3

    .line 36
    :cond_0
    return v2

    .line 37
    :cond_1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$f$h;->o(Lcom/google/protobuf/I$b;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v4}, Lcom/google/protobuf/q$g;->p()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    xor-int/2addr p0, v3

    .line 50
    return p0

    .line 51
    :cond_2
    new-array p0, v2, [Ljava/lang/Object;

    .line 52
    .line 53
    iget-object v0, v1, Lcom/google/protobuf/I$f$h$a;->e:Ljava/lang/reflect/Method;

    .line 54
    .line 55
    invoke-static {v0, p1, p0}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Ljava/lang/Boolean;

    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    return p0
.end method
