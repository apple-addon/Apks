.class public final Lcom/google/protobuf/s$c;
.super Lcom/google/protobuf/a$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/a$a<",
        "Lcom/google/protobuf/s$c;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/q$b;

.field public b:Lcom/google/protobuf/D$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/D$b<",
            "Lcom/google/protobuf/q$g;",
            ">;"
        }
    .end annotation
.end field

.field public final c:[Lcom/google/protobuf/q$g;

.field public d:Lcom/google/protobuf/M0;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/q$b;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/a$a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    .line 5
    .line 6
    sget-object v0, Lcom/google/protobuf/D;->d:Lcom/google/protobuf/D;

    .line 7
    .line 8
    new-instance v0, Lcom/google/protobuf/D$b;

    .line 9
    .line 10
    sget v1, Lcom/google/protobuf/E0;->h:I

    .line 11
    .line 12
    new-instance v1, Lcom/google/protobuf/D0;

    .line 13
    .line 14
    const/16 v2, 0x10

    .line 15
    .line 16
    invoke-direct {v1, v2}, Lcom/google/protobuf/E0;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, v0, Lcom/google/protobuf/D$b;->a:Lcom/google/protobuf/D0;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    iput-boolean v1, v0, Lcom/google/protobuf/D$b;->c:Z

    .line 26
    .line 27
    iput-object v0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 28
    .line 29
    sget-object v0, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/google/protobuf/s$c;->d:Lcom/google/protobuf/M0;

    .line 32
    .line 33
    iget-object p1, p1, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 34
    .line 35
    iget-object p1, p1, Lcom/google/protobuf/p$a;->h:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    new-array p1, p1, [Lcom/google/protobuf/q$g;

    .line 42
    .line 43
    iput-object p1, p0, Lcom/google/protobuf/s$c;->c:[Lcom/google/protobuf/q$g;

    .line 44
    .line 45
    return-void
.end method

.method public static g(Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 3

    .line 1
    instance-of v0, p0, Lcom/google/protobuf/d0$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/google/protobuf/d0$a;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    instance-of v0, p0, Lcom/google/protobuf/N;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    check-cast p0, Lcom/google/protobuf/N;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p0, v0}, Lcom/google/protobuf/O;->a(Lcom/google/protobuf/g0;)Lcom/google/protobuf/g0;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :cond_1
    instance-of v0, p0, Lcom/google/protobuf/d0;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    check-cast p0, Lcom/google/protobuf/d0;

    .line 27
    .line 28
    invoke-interface {p0}, Lcom/google/protobuf/d0;->toBuilder()Lcom/google/protobuf/d0$a;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    const-string v2, "Cannot convert "

    .line 42
    .line 43
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p0, " to Message.Builder"

    .line 50
    .line 51
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0
.end method

.method public static i(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/google/protobuf/s$b;->a:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    instance-of v0, p1, Lcom/google/protobuf/d0$a;

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    :goto_0
    return-void

    .line 23
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 26
    .line 27
    iget v1, v1, Lcom/google/protobuf/p$g;->c:I

    .line 28
    .line 29
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->j()Lcom/google/protobuf/T0$b;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Lcom/google/protobuf/T0$b;->a()Lcom/google/protobuf/T0$c;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    filled-new-array {v1, p0, p1}, [Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    const-string p1, "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"

    .line 54
    .line 55
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v0

    .line 63
    :cond_2
    sget-object p0, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    instance-of p0, p1, Lcom/google/protobuf/q$f;

    .line 69
    .line 70
    if-eqz p0, :cond_3

    .line 71
    .line 72
    return-void

    .line 73
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 74
    .line 75
    const-string p1, "DynamicMessage should use EnumValueDescriptor to set Enum Value."

    .line 76
    .line 77
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw p0
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/s;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/s$c;->isInitialized()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/s$c;->b()Lcom/google/protobuf/s;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v0, Lcom/google/protobuf/s;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {v1, v2}, Lcom/google/protobuf/D$b;->b(Z)Lcom/google/protobuf/D;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Lcom/google/protobuf/s$c;->c:[Lcom/google/protobuf/q$g;

    .line 22
    .line 23
    array-length v3, v2

    .line 24
    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, [Lcom/google/protobuf/q$g;

    .line 29
    .line 30
    iget-object v3, p0, Lcom/google/protobuf/s$c;->d:Lcom/google/protobuf/M0;

    .line 31
    .line 32
    iget-object p0, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    .line 33
    .line 34
    invoke-direct {v0, p0, v1, v2, v3}, Lcom/google/protobuf/s;-><init>(Lcom/google/protobuf/q$b;Lcom/google/protobuf/D;[Lcom/google/protobuf/q$g;Lcom/google/protobuf/M0;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    throw p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->h(Lcom/google/protobuf/q$g;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2}, Lcom/google/protobuf/s$c;->i(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/D$b;->a(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final b()Lcom/google/protobuf/s;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/google/protobuf/p$a;->a()Lcom/google/protobuf/p$k;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-boolean v1, v1, Lcom/google/protobuf/p$k;->f:Z

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->s()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Lcom/google/protobuf/q$g;

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->t()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    iget-object v3, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 40
    .line 41
    invoke-virtual {v3, v2}, Lcom/google/protobuf/D$b;->h(Lcom/google/protobuf/q$g;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-nez v3, :cond_0

    .line 46
    .line 47
    iget-object v3, v2, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 48
    .line 49
    invoke-virtual {v3}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    sget-object v4, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 54
    .line 55
    if-ne v3, v4, :cond_1

    .line 56
    .line 57
    iget-object v3, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 58
    .line 59
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-static {v4}, Lcom/google/protobuf/s;->a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/s;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-virtual {v3, v2, v4}, Lcom/google/protobuf/D$b;->o(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    iget-object v3, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 72
    .line 73
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->p()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v3, v2, v4}, Lcom/google/protobuf/D$b;->o(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    new-instance v1, Lcom/google/protobuf/s;

    .line 82
    .line 83
    iget-object v2, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 84
    .line 85
    const/4 v3, 0x1

    .line 86
    invoke-virtual {v2, v3}, Lcom/google/protobuf/D$b;->b(Z)Lcom/google/protobuf/D;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    iget-object v3, p0, Lcom/google/protobuf/s$c;->c:[Lcom/google/protobuf/q$g;

    .line 91
    .line 92
    array-length v4, v3

    .line 93
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    check-cast v3, [Lcom/google/protobuf/q$g;

    .line 98
    .line 99
    iget-object p0, p0, Lcom/google/protobuf/s$c;->d:Lcom/google/protobuf/M0;

    .line 100
    .line 101
    invoke-direct {v1, v0, v2, v3, p0}, Lcom/google/protobuf/s;-><init>(Lcom/google/protobuf/q$b;Lcom/google/protobuf/D;[Lcom/google/protobuf/q$g;Lcom/google/protobuf/M0;)V

    .line 102
    .line 103
    .line 104
    return-object v1
.end method

.method public final bridge synthetic build()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/s$c;->a()Lcom/google/protobuf/s;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/s$c;->a()Lcom/google/protobuf/s;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/s$c;->b()Lcom/google/protobuf/s;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/s$c;->b()Lcom/google/protobuf/s;

    move-result-object p0

    return-object p0
.end method

.method public final c()Lcom/google/protobuf/s$c;
    .locals 4

    .line 1
    new-instance v0, Lcom/google/protobuf/s$c;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/google/protobuf/s$c;-><init>(Lcom/google/protobuf/q$b;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-virtual {v2, v3}, Lcom/google/protobuf/D$b;->b(Z)Lcom/google/protobuf/D;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Lcom/google/protobuf/D$b;->j(Lcom/google/protobuf/D;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/google/protobuf/s$c;->d:Lcom/google/protobuf/M0;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/google/protobuf/s$c;->f(Lcom/google/protobuf/M0;)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lcom/google/protobuf/s$c;->c:[Lcom/google/protobuf/q$g;

    .line 26
    .line 27
    array-length v1, p0

    .line 28
    iget-object v2, v0, Lcom/google/protobuf/s$c;->c:[Lcom/google/protobuf/q$g;

    .line 29
    .line 30
    invoke-static {p0, v3, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public final clear()Lcom/google/protobuf/a$a;
    .locals 3

    .line 1
    sget-object v0, Lcom/google/protobuf/D;->d:Lcom/google/protobuf/D;

    .line 2
    new-instance v0, Lcom/google/protobuf/D$b;

    .line 3
    sget v1, Lcom/google/protobuf/E0;->h:I

    .line 4
    new-instance v1, Lcom/google/protobuf/D0;

    const/16 v2, 0x10

    .line 5
    invoke-direct {v1, v2}, Lcom/google/protobuf/E0;-><init>(I)V

    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object v1, v0, Lcom/google/protobuf/D$b;->a:Lcom/google/protobuf/D0;

    const/4 v1, 0x1

    .line 8
    iput-boolean v1, v0, Lcom/google/protobuf/D$b;->c:Z

    .line 9
    iput-object v0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 10
    sget-object v0, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 11
    iput-object v0, p0, Lcom/google/protobuf/s$c;->d:Lcom/google/protobuf/M0;

    return-object p0
.end method

.method public final clear()Lcom/google/protobuf/d0$a;
    .locals 3

    .line 12
    sget-object v0, Lcom/google/protobuf/D;->d:Lcom/google/protobuf/D;

    .line 13
    new-instance v0, Lcom/google/protobuf/D$b;

    .line 14
    sget v1, Lcom/google/protobuf/E0;->h:I

    .line 15
    new-instance v1, Lcom/google/protobuf/D0;

    const/16 v2, 0x10

    .line 16
    invoke-direct {v1, v2}, Lcom/google/protobuf/E0;-><init>(I)V

    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object v1, v0, Lcom/google/protobuf/D$b;->a:Lcom/google/protobuf/D0;

    const/4 v1, 0x1

    .line 19
    iput-boolean v1, v0, Lcom/google/protobuf/D$b;->c:Z

    .line 20
    iput-object v0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 21
    sget-object v0, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 22
    iput-object v0, p0, Lcom/google/protobuf/s$c;->d:Lcom/google/protobuf/M0;

    return-object p0
.end method

.method public final clear()Lcom/google/protobuf/g0$a;
    .locals 3

    .line 23
    sget-object v0, Lcom/google/protobuf/D;->d:Lcom/google/protobuf/D;

    .line 24
    new-instance v0, Lcom/google/protobuf/D$b;

    .line 25
    sget v1, Lcom/google/protobuf/E0;->h:I

    .line 26
    new-instance v1, Lcom/google/protobuf/D0;

    const/16 v2, 0x10

    .line 27
    invoke-direct {v1, v2}, Lcom/google/protobuf/E0;-><init>(I)V

    .line 28
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    iput-object v1, v0, Lcom/google/protobuf/D$b;->a:Lcom/google/protobuf/D0;

    const/4 v1, 0x1

    .line 30
    iput-boolean v1, v0, Lcom/google/protobuf/D$b;->c:Z

    .line 31
    iput-object v0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 32
    sget-object v0, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 33
    iput-object v0, p0, Lcom/google/protobuf/s$c;->d:Lcom/google/protobuf/M0;

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->h(Lcom/google/protobuf/q$g;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/google/protobuf/s$c;->c:[Lcom/google/protobuf/q$g;

    .line 9
    .line 10
    iget v0, v0, Lcom/google/protobuf/q$k;->a:I

    .line 11
    .line 12
    aget-object v2, v1, v0

    .line 13
    .line 14
    if-ne v2, p1, :cond_0

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    aput-object v2, v1, v0

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/google/protobuf/D$b;->c(Lcom/google/protobuf/q$g;)V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 3

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$k;->e:Lcom/google/protobuf/q$b;

    .line 2
    iget-object v1, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    if-ne v0, v1, :cond_2

    .line 3
    iget-object v0, p0, Lcom/google/protobuf/s$c;->c:[Lcom/google/protobuf/q$g;

    iget p1, p1, Lcom/google/protobuf/q$k;->a:I

    aget-object p1, v0, p1

    if-eqz p1, :cond_1

    .line 4
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->h(Lcom/google/protobuf/q$g;)V

    .line 5
    iget-object v1, p1, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    if-eqz v1, :cond_0

    .line 6
    iget v1, v1, Lcom/google/protobuf/q$k;->a:I

    aget-object v2, v0, v1

    if-ne v2, p1, :cond_0

    const/4 v2, 0x0

    .line 7
    aput-object v2, v0, v1

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    invoke-virtual {v0, p1}, Lcom/google/protobuf/D$b;->c(Lcom/google/protobuf/q$g;)V

    :cond_1
    return-object p0

    .line 9
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "OneofDescriptor does not match message type."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 3

    .line 10
    iget-object v0, p1, Lcom/google/protobuf/q$k;->e:Lcom/google/protobuf/q$b;

    .line 11
    iget-object v1, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    if-ne v0, v1, :cond_2

    .line 12
    iget-object v0, p0, Lcom/google/protobuf/s$c;->c:[Lcom/google/protobuf/q$g;

    iget p1, p1, Lcom/google/protobuf/q$k;->a:I

    aget-object p1, v0, p1

    if-eqz p1, :cond_1

    .line 13
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->h(Lcom/google/protobuf/q$g;)V

    .line 14
    iget-object v1, p1, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    if-eqz v1, :cond_0

    .line 15
    iget v1, v1, Lcom/google/protobuf/q$k;->a:I

    aget-object v2, v0, v1

    if-ne v2, p1, :cond_0

    const/4 v2, 0x0

    .line 16
    aput-object v2, v0, v1

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    invoke-virtual {v0, p1}, Lcom/google/protobuf/D$b;->c(Lcom/google/protobuf/q$g;)V

    :cond_1
    return-object p0

    .line 18
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "OneofDescriptor does not match message type."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public final bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/s$c;->c()Lcom/google/protobuf/s$c;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/s$c;->c()Lcom/google/protobuf/s$c;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/s$c;->c()Lcom/google/protobuf/s$c;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/s$c;->c()Lcom/google/protobuf/s$c;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/s$c;->c()Lcom/google/protobuf/s$c;

    move-result-object p0

    return-object p0
.end method

.method public final e(Lcom/google/protobuf/d0;)Lcom/google/protobuf/s$c;
    .locals 5

    .line 1
    instance-of v0, p1, Lcom/google/protobuf/s;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    check-cast p1, Lcom/google/protobuf/s;

    .line 6
    .line 7
    iget-object v0, p1, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    .line 10
    .line 11
    if-ne v0, v1, :cond_3

    .line 12
    .line 13
    iget-object v0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 14
    .line 15
    iget-object v1, p1, Lcom/google/protobuf/s;->b:Lcom/google/protobuf/D;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/D$b;->j(Lcom/google/protobuf/D;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p1, Lcom/google/protobuf/s;->d:Lcom/google/protobuf/M0;

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lcom/google/protobuf/s$c;->f(Lcom/google/protobuf/M0;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    :goto_0
    iget-object v1, p0, Lcom/google/protobuf/s$c;->c:[Lcom/google/protobuf/q$g;

    .line 27
    .line 28
    array-length v2, v1

    .line 29
    if-ge v0, v2, :cond_2

    .line 30
    .line 31
    aget-object v2, v1, v0

    .line 32
    .line 33
    iget-object v3, p1, Lcom/google/protobuf/s;->c:[Lcom/google/protobuf/q$g;

    .line 34
    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    aget-object v2, v3, v0

    .line 38
    .line 39
    aput-object v2, v1, v0

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    aget-object v4, v3, v0

    .line 43
    .line 44
    if-eqz v4, :cond_1

    .line 45
    .line 46
    if-eq v2, v4, :cond_1

    .line 47
    .line 48
    iget-object v4, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 49
    .line 50
    invoke-virtual {v4, v2}, Lcom/google/protobuf/D$b;->c(Lcom/google/protobuf/q$g;)V

    .line 51
    .line 52
    .line 53
    aget-object v2, v3, v0

    .line 54
    .line 55
    aput-object v2, v1, v0

    .line 56
    .line 57
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    return-object p0

    .line 61
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 62
    .line 63
    const-string p1, "mergeFrom(Message) can only merge messages of the same type."

    .line 64
    .line 65
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_4
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    check-cast p0, Lcom/google/protobuf/s$c;

    .line 74
    .line 75
    return-object p0
.end method

.method public final f(Lcom/google/protobuf/M0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/s$c;->d:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    sget-object v1, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 4
    .line 5
    new-instance v1, Lcom/google/protobuf/M0$a;

    .line 6
    .line 7
    invoke-direct {v1}, Lcom/google/protobuf/M0$a;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lcom/google/protobuf/M0$a;->g(Lcom/google/protobuf/M0;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Lcom/google/protobuf/M0$a;->g(Lcom/google/protobuf/M0;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/google/protobuf/s$c;->d:Lcom/google/protobuf/M0;

    .line 21
    .line 22
    return-void
.end method

.method public final getAllFields()Ljava/util/Map;
    .locals 0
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
    iget-object p0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/D$b;->e()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    invoke-static {p0}, Lcom/google/protobuf/s;->a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/s;

    move-result-object p0

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    invoke-static {p0}, Lcom/google/protobuf/s;->a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/s;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->h(Lcom/google/protobuf/q$g;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/google/protobuf/D$b;->f(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-static {p1, p0, v0}, Lcom/google/protobuf/D$b;->m(Lcom/google/protobuf/D$c;Ljava/lang/Object;Z)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-nez p0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->i()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    iget-object p0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sget-object v0, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 33
    .line 34
    if-ne p0, v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0}, Lcom/google/protobuf/s;->a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/s;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_1
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->p()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    :cond_2
    return-object p0
.end method

.method public final getFieldBuilder(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->h(Lcom/google/protobuf/q$g;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->s()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_2

    .line 9
    .line 10
    iget-object v0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lcom/google/protobuf/D$b;->f(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    new-instance v0, Lcom/google/protobuf/s$c;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-direct {v0, v1}, Lcom/google/protobuf/s$c;-><init>(Lcom/google/protobuf/q$b;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-static {v0}, Lcom/google/protobuf/s$c;->g(Ljava/lang/Object;)Lcom/google/protobuf/d0$a;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    :goto_0
    iget-object p0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 43
    .line 44
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/D$b;->o(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 49
    .line 50
    const-string p1, "getFieldBuilder() called on a non-Message type."

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 57
    .line 58
    const-string p1, "Nested builder not supported for map fields."

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0
.end method

.method public final getOneofFieldDescriptor(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/q$g;
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$k;->e:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/protobuf/s$c;->c:[Lcom/google/protobuf/q$g;

    .line 8
    .line 9
    iget p1, p1, Lcom/google/protobuf/q$k;->a:I

    .line 10
    .line 11
    aget-object p0, p0, p1

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string p1, "OneofDescriptor does not match message type."

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public final getRepeatedFieldBuilder(Lcom/google/protobuf/q$g;I)Lcom/google/protobuf/d0$a;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->h(Lcom/google/protobuf/q$g;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->s()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 17
    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/D$b;->g(Lcom/google/protobuf/q$g;I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lcom/google/protobuf/s$c;->g(Ljava/lang/Object;)Lcom/google/protobuf/d0$a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object p0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 31
    .line 32
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/protobuf/D$b;->p(Lcom/google/protobuf/q$g;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 37
    .line 38
    const-string p1, "getRepeatedFieldBuilder() called on a non-Message type."

    .line 39
    .line 40
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 45
    .line 46
    const-string p1, "Map fields cannot be repeated"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/s$c;->d:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(Lcom/google/protobuf/q$g;)V
    .locals 0

    .line 1
    iget-object p1, p1, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    .line 4
    .line 5
    if-ne p1, p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string p1, "FieldDescriptor does not match message type."

    .line 11
    .line 12
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
.end method

.method public final hasField(Lcom/google/protobuf/q$g;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->h(Lcom/google/protobuf/q$g;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/google/protobuf/D$b;->h(Lcom/google/protobuf/q$g;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public final hasOneof(Lcom/google/protobuf/q$k;)Z
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$k;->e:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/protobuf/s$c;->c:[Lcom/google/protobuf/q$g;

    .line 8
    .line 9
    iget p1, p1, Lcom/google/protobuf/q$k;->a:I

    .line 10
    .line 11
    aget-object p0, p0, p1

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 20
    .line 21
    const-string p1, "OneofDescriptor does not match message type."

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0
.end method

.method public final isInitialized()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/s$c;->a:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->s()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/google/protobuf/q$g;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/google/protobuf/q$g;->v()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    iget-object v2, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 30
    .line 31
    invoke-virtual {v2, v1}, Lcom/google/protobuf/D$b;->h(Lcom/google/protobuf/q$g;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    const/4 p0, 0x0

    .line 38
    return p0

    .line 39
    :cond_1
    iget-object p0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/D$b;->i()Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    return p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->e(Lcom/google/protobuf/d0;)Lcom/google/protobuf/s$c;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->e(Lcom/google/protobuf/d0;)Lcom/google/protobuf/s$c;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->f(Lcom/google/protobuf/M0;)V

    return-object p0
.end method

.method public final bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->f(Lcom/google/protobuf/M0;)V

    return-object p0
.end method

.method public final newBuilderForField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->h(Lcom/google/protobuf/q$g;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object v0, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 11
    .line 12
    if-ne p0, v0, :cond_0

    .line 13
    .line 14
    new-instance p0, Lcom/google/protobuf/s$c;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-direct {p0, p1}, Lcom/google/protobuf/s$c;-><init>(Lcom/google/protobuf/q$b;)V

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 25
    .line 26
    const-string p1, "newBuilderForField is only valid for fields with message type."

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/s$c;->h(Lcom/google/protobuf/q$g;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->i()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p2

    .line 11
    check-cast v0, Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {p1, v1}, Lcom/google/protobuf/s$c;->i(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-static {p1, p2}, Lcom/google/protobuf/s$c;->i(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    iget-object v1, p0, Lcom/google/protobuf/s$c;->c:[Lcom/google/protobuf/q$g;

    .line 39
    .line 40
    iget v0, v0, Lcom/google/protobuf/q$k;->a:I

    .line 41
    .line 42
    aget-object v2, v1, v0

    .line 43
    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    if-eq v2, p1, :cond_2

    .line 47
    .line 48
    iget-object v3, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 49
    .line 50
    invoke-virtual {v3, v2}, Lcom/google/protobuf/D$b;->c(Lcom/google/protobuf/q$g;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    aput-object p1, v1, v0

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    iget-object v0, p1, Lcom/google/protobuf/q$g;->d:Lcom/google/protobuf/q$h;

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->r()Lcom/google/protobuf/q$h$a;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sget-object v1, Lcom/google/protobuf/q$h$a;->PROTO3:Lcom/google/protobuf/q$h$a;

    .line 63
    .line 64
    if-ne v0, v1, :cond_4

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->i()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_4

    .line 71
    .line 72
    iget-object v0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    sget-object v1, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 79
    .line 80
    if-eq v0, v1, :cond_4

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->p()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    iget-object p2, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 93
    .line 94
    invoke-virtual {p2, p1}, Lcom/google/protobuf/D$b;->c(Lcom/google/protobuf/q$g;)V

    .line 95
    .line 96
    .line 97
    return-object p0

    .line 98
    :cond_4
    :goto_1
    iget-object v0, p0, Lcom/google/protobuf/s$c;->b:Lcom/google/protobuf/D$b;

    .line 99
    .line 100
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/D$b;->o(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/protobuf/s$c;->d:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method
