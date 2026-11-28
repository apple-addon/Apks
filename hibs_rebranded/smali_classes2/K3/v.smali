.class public final LK3/v;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK3/v$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:LJ3/y;

.field public final c:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "LJ3/v;",
            ">;"
        }
    .end annotation
.end field

.field public final d:[LJ3/v;


# direct methods
.method public constructor <init>(LG3/g;LJ3/y;[LJ3/v;ZZ)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LK3/v;->b:LJ3/y;

    .line 5
    .line 6
    if-eqz p4, :cond_0

    .line 7
    .line 8
    new-instance p2, LK3/v$a;

    .line 9
    .line 10
    invoke-direct {p2}, LK3/v$a;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p2, p0, LK3/v;->c:Ljava/util/HashMap;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p2, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, LK3/v;->c:Ljava/util/HashMap;

    .line 22
    .line 23
    :goto_0
    array-length p2, p3

    .line 24
    iput p2, p0, LK3/v;->a:I

    .line 25
    .line 26
    new-array p4, p2, [LJ3/v;

    .line 27
    .line 28
    iput-object p4, p0, LK3/v;->d:[LJ3/v;

    .line 29
    .line 30
    const/4 p4, 0x0

    .line 31
    if-eqz p5, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, LG3/g;->U()LG3/f;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    array-length p5, p3

    .line 38
    const/4 v0, 0x0

    .line 39
    :goto_1
    if-ge v0, p5, :cond_2

    .line 40
    .line 41
    aget-object v1, p3, v0

    .line 42
    .line 43
    invoke-virtual {v1}, LJ3/v;->G()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_1

    .line 48
    .line 49
    invoke-virtual {v1, p1}, LO3/v;->a(LI3/i;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-nez v3, :cond_1

    .line 58
    .line 59
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_1

    .line 68
    .line 69
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, LG3/y;

    .line 74
    .line 75
    iget-object v4, p0, LK3/v;->c:Ljava/util/HashMap;

    .line 76
    .line 77
    invoke-virtual {v3}, LG3/y;->d()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v4, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    :goto_3
    if-ge p4, p2, :cond_4

    .line 89
    .line 90
    aget-object p1, p3, p4

    .line 91
    .line 92
    iget-object p5, p0, LK3/v;->d:[LJ3/v;

    .line 93
    .line 94
    aput-object p1, p5, p4

    .line 95
    .line 96
    invoke-virtual {p1}, LJ3/v;->G()Z

    .line 97
    .line 98
    .line 99
    move-result p5

    .line 100
    if-nez p5, :cond_3

    .line 101
    .line 102
    iget-object p5, p0, LK3/v;->c:Ljava/util/HashMap;

    .line 103
    .line 104
    invoke-virtual {p1}, LJ3/v;->getName()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {p5, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    :cond_3
    add-int/lit8 p4, p4, 0x1

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_4
    return-void
.end method

.method public static b(LG3/g;LJ3/y;[LJ3/v;)LK3/v;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, LG3/q;->u:LG3/q;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LG3/g;->w(LG3/q;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {p0, p1, p2, v0}, LK3/v;->d(LG3/g;LJ3/y;[LJ3/v;Z)LK3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static c(LG3/g;LJ3/y;[LJ3/v;LK3/c;)LK3/v;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    array-length v0, p2

    .line 2
    new-array v4, v0, [LJ3/v;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_1

    .line 6
    .line 7
    aget-object v2, p2, v1

    .line 8
    .line 9
    invoke-virtual {v2}, LJ3/v;->D()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, LJ3/v;->getType()LG3/j;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {p0, v3, v2}, LG3/g;->M(LG3/j;LG3/d;)LG3/k;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v2, v3}, LJ3/v;->S(LG3/k;)LJ3/v;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    :cond_0
    aput-object v2, v4, v1

    .line 28
    .line 29
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    new-instance p2, LK3/v;

    .line 33
    .line 34
    invoke-virtual {p3}, LK3/c;->u()Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    const/4 v6, 0x1

    .line 39
    move-object v1, p2

    .line 40
    move-object v2, p0

    .line 41
    move-object v3, p1

    .line 42
    invoke-direct/range {v1 .. v6}, LK3/v;-><init>(LG3/g;LJ3/y;[LJ3/v;ZZ)V

    .line 43
    .line 44
    .line 45
    return-object p2
.end method

.method public static d(LG3/g;LJ3/y;[LJ3/v;Z)LK3/v;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    array-length v0, p2

    .line 2
    new-array v4, v0, [LJ3/v;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_1

    .line 6
    .line 7
    aget-object v2, p2, v1

    .line 8
    .line 9
    invoke-virtual {v2}, LJ3/v;->D()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, LJ3/v;->getType()LG3/j;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {p0, v3, v2}, LG3/g;->M(LG3/j;LG3/d;)LG3/k;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v2, v3}, LJ3/v;->S(LG3/k;)LJ3/v;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    :cond_0
    aput-object v2, v4, v1

    .line 28
    .line 29
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    new-instance p2, LK3/v;

    .line 33
    .line 34
    const/4 v6, 0x0

    .line 35
    move-object v1, p2

    .line 36
    move-object v2, p0

    .line 37
    move-object v3, p1

    .line 38
    move v5, p3

    .line 39
    invoke-direct/range {v1 .. v6}, LK3/v;-><init>(LG3/g;LJ3/y;[LJ3/v;ZZ)V

    .line 40
    .line 41
    .line 42
    return-object p2
.end method


# virtual methods
.method public a(LG3/g;LK3/y;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/v;->b:LJ3/y;

    .line 2
    .line 3
    iget-object v1, p0, LK3/v;->d:[LJ3/v;

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1, p2}, LJ3/y;->p(LG3/g;[LJ3/v;LK3/y;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2, p1, v0}, LK3/y;->i(LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p2}, LK3/y;->f()LK3/x;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :goto_0
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1, v0}, LK3/x;->a(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p1, LK3/x;->a:LK3/x;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-object v0
.end method

.method public e(I)LJ3/v;
    .locals 3

    .line 1
    iget-object v0, p0, LK3/v;->c:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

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
    check-cast v1, LJ3/v;

    .line 22
    .line 23
    invoke-virtual {v1}, LJ3/v;->A()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-ne v2, p1, :cond_0

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    return-object p1
.end method

.method public f(Ljava/lang/String;)LJ3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LK3/v;->c:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LJ3/v;

    .line 8
    .line 9
    return-object p1
.end method

.method public g()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LJ3/v;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/v;->c:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h(Lcom/fasterxml/jackson/core/l;LG3/g;LK3/s;)LK3/y;
    .locals 2

    .line 1
    new-instance v0, LK3/y;

    .line 2
    .line 3
    iget v1, p0, LK3/v;->a:I

    .line 4
    .line 5
    invoke-direct {v0, p1, p2, v1, p3}, LK3/y;-><init>(Lcom/fasterxml/jackson/core/l;LG3/g;ILK3/s;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
