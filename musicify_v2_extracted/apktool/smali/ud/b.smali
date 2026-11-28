.class public final Lud/b;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lod/a;

.field public final b:Lqd/f;

.field public final c:LAd/m;

.field public final d:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final e:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lqd/f;Ljava/lang/Class;Lqd/f;)V
    .locals 0

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p2, p0, Lud/b;->d:Ljava/lang/Class;

    .line 15
    iput-object p3, p0, Lud/b;->b:Lqd/f;

    .line 16
    sget-object p2, LAd/m;->g:LAd/m;

    .line 17
    iput-object p2, p0, Lud/b;->c:LAd/m;

    const/4 p2, 0x0

    if-nez p1, :cond_0

    .line 18
    iput-object p2, p0, Lud/b;->a:Lod/a;

    .line 19
    iput-object p2, p0, Lud/b;->e:Ljava/lang/Class;

    return-void

    .line 20
    :cond_0
    sget-object p3, Lod/n;->USE_ANNOTATIONS:Lod/n;

    invoke-virtual {p1, p3}, Lqd/f;->g(Lod/n;)Z

    move-result p3

    if-eqz p3, :cond_1

    .line 21
    invoke-virtual {p1}, Lqd/f;->c()Lod/a;

    move-result-object p3

    goto :goto_0

    :cond_1
    move-object p3, p2

    :goto_0
    iput-object p3, p0, Lud/b;->a:Lod/a;

    .line 22
    check-cast p1, Lqd/g;

    .line 23
    iget-object p1, p1, Lqd/g;->d:Lud/C;

    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    iput-object p2, p0, Lud/b;->e:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(Lqd/f;Lod/g;Lqd/f;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iget-object v0, p2, Lod/g;->b:Ljava/lang/Class;

    .line 3
    iput-object v0, p0, Lud/b;->d:Ljava/lang/Class;

    .line 4
    iput-object p3, p0, Lud/b;->b:Lqd/f;

    .line 5
    invoke-virtual {p2}, Lod/g;->k1()LAd/m;

    move-result-object p2

    iput-object p2, p0, Lud/b;->c:LAd/m;

    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    sget-object p2, Lod/n;->USE_ANNOTATIONS:Lod/n;

    invoke-virtual {p1, p2}, Lqd/f;->g(Lod/n;)Z

    move-result p2

    const/4 p3, 0x0

    if-eqz p2, :cond_0

    .line 8
    invoke-virtual {p1}, Lqd/f;->c()Lod/a;

    move-result-object p2

    goto :goto_0

    :cond_0
    move-object p2, p3

    :goto_0
    iput-object p2, p0, Lud/b;->a:Lod/a;

    .line 9
    check-cast p1, Lqd/g;

    .line 10
    iget-object p1, p1, Lqd/g;->d:Lud/C;

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iput-object p3, p0, Lud/b;->e:Ljava/lang/Class;

    return-void
.end method

.method public static d(Lqd/f;Ljava/lang/Class;)Lud/a;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqd/f<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lud/a;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lqd/g;

    .line 10
    .line 11
    iget-object p0, p0, Lqd/g;->d:Lud/C;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    :cond_0
    new-instance p0, Lud/a;

    .line 17
    .line 18
    invoke-direct {p0, p1}, Lud/a;-><init>(Ljava/lang/Class;)V

    .line 19
    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_1
    new-instance v0, Lud/b;

    .line 23
    .line 24
    invoke-direct {v0, p0, p1, p0}, Lud/b;-><init>(Lqd/f;Ljava/lang/Class;Lqd/f;)V

    .line 25
    .line 26
    .line 27
    sget-object v4, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 28
    .line 29
    new-instance v1, Lud/a;

    .line 30
    .line 31
    invoke-virtual {v0, v4}, Lud/b;->c(Ljava/util/List;)LBd/a;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    iget-object v2, p0, Lqd/f;->b:Lqd/a;

    .line 36
    .line 37
    iget-object v10, v2, Lqd/a;->c:LAd/n;

    .line 38
    .line 39
    iget-object v7, v0, Lud/b;->c:LAd/m;

    .line 40
    .line 41
    iget-object v8, v0, Lud/b;->a:Lod/a;

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    iget-object v5, v0, Lud/b;->e:Ljava/lang/Class;

    .line 45
    .line 46
    move-object v9, p0

    .line 47
    move-object v3, p1

    .line 48
    invoke-direct/range {v1 .. v10}, Lud/a;-><init>(Lod/g;Ljava/lang/Class;Ljava/util/List;Ljava/lang/Class;LBd/a;LAd/m;Lod/a;Lqd/f;LAd/n;)V

    .line 49
    .line 50
    .line 51
    return-object v1
.end method


# virtual methods
.method public final a(Lud/m;[Ljava/lang/annotation/Annotation;)Lud/m;
    .locals 4

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    array-length v0, p2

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
    invoke-virtual {p1, v2}, Lud/m;->d(Ljava/lang/annotation/Annotation;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1, v2}, Lud/m;->a(Ljava/lang/annotation/Annotation;)Lud/m;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v3, p0, Lud/b;->a:Lod/a;

    .line 20
    .line 21
    invoke-virtual {v3, v2}, Lod/a;->X(Ljava/lang/annotation/Annotation;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, p1, v2}, Lud/b;->b(Lud/m;Ljava/lang/annotation/Annotation;)Lud/m;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-object p1
.end method

.method public final b(Lud/m;Ljava/lang/annotation/Annotation;)Lud/m;
    .locals 4

    .line 1
    invoke-interface {p2}, Ljava/lang/annotation/Annotation;->annotationType()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, LBd/g;->g(Ljava/lang/Class;)[Ljava/lang/annotation/Annotation;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    array-length v0, p2

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_2

    .line 12
    .line 13
    aget-object v2, p2, v1

    .line 14
    .line 15
    instance-of v3, v2, Ljava/lang/annotation/Target;

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    instance-of v3, v2, Ljava/lang/annotation/Retention;

    .line 20
    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    invoke-virtual {p1, v2}, Lud/m;->d(Ljava/lang/annotation/Annotation;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1, v2}, Lud/m;->a(Ljava/lang/annotation/Annotation;)Lud/m;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object v3, p0, Lud/b;->a:Lod/a;

    .line 35
    .line 36
    invoke-virtual {v3, v2}, Lod/a;->X(Ljava/lang/annotation/Annotation;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0, p1, v2}, Lud/b;->b(Lud/m;Ljava/lang/annotation/Annotation;)Lud/m;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    return-object p1
.end method

.method public final c(Ljava/util/List;)LBd/a;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lod/g;",
            ">;)",
            "LBd/a;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lud/b;->a:Lod/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lud/m;->a:Lud/m$c;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    sget-object v0, Lud/m$a;->b:Lud/m$a;

    .line 9
    .line 10
    iget-object v1, p0, Lud/b;->d:Ljava/lang/Class;

    .line 11
    .line 12
    iget-object v2, p0, Lud/b;->e:Ljava/lang/Class;

    .line 13
    .line 14
    if-eqz v2, :cond_3

    .line 15
    .line 16
    if-eqz v2, :cond_3

    .line 17
    .line 18
    invoke-static {v2}, LBd/g;->g(Ljava/lang/Class;)[Ljava/lang/annotation/Annotation;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0, v0, v3}, Lud/b;->a(Lud/m;[Ljava/lang/annotation/Annotation;)Lud/m;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v3, Ljava/util/LinkedList;

    .line 27
    .line 28
    invoke-direct {v3}, Ljava/util/LinkedList;-><init>()V

    .line 29
    .line 30
    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    if-eq v2, v1, :cond_2

    .line 34
    .line 35
    :goto_0
    invoke-virtual {v2}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    if-ne v2, v1, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {v3, v2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    :goto_1
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_3

    .line 57
    .line 58
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, Ljava/lang/Class;

    .line 63
    .line 64
    invoke-static {v3}, LBd/g;->g(Ljava/lang/Class;)[Ljava/lang/annotation/Annotation;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {p0, v0, v3}, Lud/b;->a(Lud/m;[Ljava/lang/annotation/Annotation;)Lud/m;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    invoke-static {v1}, LBd/g;->g(Ljava/lang/Class;)[Ljava/lang/annotation/Annotation;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {p0, v0, v1}, Lud/b;->a(Lud/m;[Ljava/lang/annotation/Annotation;)Lud/m;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    iget-object v2, p0, Lud/b;->b:Lqd/f;

    .line 90
    .line 91
    if-eqz v1, :cond_5

    .line 92
    .line 93
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Lod/g;

    .line 98
    .line 99
    if-eqz v2, :cond_4

    .line 100
    .line 101
    iget-object v3, v1, Lod/g;->b:Ljava/lang/Class;

    .line 102
    .line 103
    check-cast v2, Lqd/g;

    .line 104
    .line 105
    iget-object v2, v2, Lqd/g;->d:Lud/C;

    .line 106
    .line 107
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    :cond_4
    iget-object v1, v1, Lod/g;->b:Ljava/lang/Class;

    .line 111
    .line 112
    invoke-static {v1}, LBd/g;->g(Ljava/lang/Class;)[Ljava/lang/annotation/Annotation;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {p0, v0, v1}, Lud/b;->a(Lud/m;[Ljava/lang/annotation/Annotation;)Lud/m;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    goto :goto_3

    .line 121
    :cond_5
    if-eqz v2, :cond_6

    .line 122
    .line 123
    check-cast v2, Lqd/g;

    .line 124
    .line 125
    iget-object p0, v2, Lqd/g;->d:Lud/C;

    .line 126
    .line 127
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    :cond_6
    invoke-virtual {v0}, Lud/m;->c()LBd/a;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0
.end method
