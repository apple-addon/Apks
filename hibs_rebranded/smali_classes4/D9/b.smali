.class public LD9/b;
.super LD9/a$a;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LD9/a$a;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LD9/a$a;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public a(LD9/a;)Z
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-interface {p1}, LD9/a;->c()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LD9/a$a;->j()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LD9/a;

    .line 21
    .line 22
    invoke-interface {v1}, LD9/a;->c()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-interface {v1}, LD9/a;->b()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    new-array v2, v2, [LD9/a;

    .line 40
    .line 41
    invoke-interface {v0, v2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, [LD9/a;

    .line 46
    .line 47
    check-cast v0, [LD9/a;

    .line 48
    .line 49
    invoke-interface {p1, v0}, LD9/a;->d([LD9/a;)Z

    .line 50
    .line 51
    .line 52
    invoke-interface {p1, p0}, LD9/a;->g(LD9/a;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v1}, LD9/a$a;->e(LD9/a;)Z

    .line 56
    .line 57
    .line 58
    :cond_1
    invoke-super {p0, p1}, LD9/a$a;->a(LD9/a;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    return p1

    .line 63
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 64
    .line 65
    const-string v0, "Argument node is null!"

    .line 66
    .line 67
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p1
.end method
