.class public final Lzd/s;
.super Lzd/U;
.source "MusicApp"

# interfaces
.implements Lxd/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lzd/s$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzd/U<",
        "Ljava/lang/Object;",
        ">;",
        "Lxd/h;"
    }
.end annotation

.annotation runtime Lpd/a;
.end annotation


# instance fields
.field public final c:Lud/g;

.field public final d:Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lod/c;

.field public final f:Z


# direct methods
.method public constructor <init>(Lud/g;Lod/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lud/g;",
            "Lod/l<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lde/f;->V0()Lod/g;

    move-result-object v0

    invoke-direct {p0, v0}, Lzd/U;-><init>(Lod/g;)V

    .line 2
    iput-object p1, p0, Lzd/s;->c:Lud/g;

    .line 3
    iput-object p2, p0, Lzd/s;->d:Lod/l;

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lzd/s;->e:Lod/c;

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lzd/s;->f:Z

    return-void
.end method

.method public constructor <init>(Lzd/s;Lod/c;Lod/l;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzd/s;",
            "Lod/c;",
            "Lod/l<",
            "*>;Z)V"
        }
    .end annotation

    .line 6
    iget-object v0, p1, Lzd/U;->a:Ljava/lang/Class;

    if-nez v0, :cond_0

    .line 7
    const-class v0, Ljava/lang/Object;

    .line 8
    :cond_0
    invoke-direct {p0, v0}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 9
    iget-object p1, p1, Lzd/s;->c:Lud/g;

    iput-object p1, p0, Lzd/s;->c:Lud/g;

    .line 10
    iput-object p3, p0, Lzd/s;->d:Lod/l;

    .line 11
    iput-object p2, p0, Lzd/s;->e:Lod/c;

    .line 12
    iput-boolean p4, p0, Lzd/s;->f:Z

    return-void
.end method


# virtual methods
.method public final a(Lod/w;Lod/c;)Lod/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/w;",
            "Lod/c;",
            ")",
            "Lod/l<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lzd/s;->f:Z

    .line 2
    .line 3
    iget-object v1, p0, Lzd/s;->e:Lod/c;

    .line 4
    .line 5
    iget-object v2, p0, Lzd/s;->d:Lod/l;

    .line 6
    .line 7
    if-nez v2, :cond_4

    .line 8
    .line 9
    iget-object v3, p0, Lzd/s;->c:Lud/g;

    .line 10
    .line 11
    invoke-virtual {v3}, Lde/f;->V0()Lod/g;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    sget-object v4, Lod/n;->USE_STATIC_TYPING:Lod/n;

    .line 16
    .line 17
    iget-object v5, p1, Lod/w;->a:Lod/u;

    .line 18
    .line 19
    invoke-virtual {v5, v4}, Lqd/f;->g(Lod/n;)Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    iget-object v4, v3, Lod/g;->b:Ljava/lang/Class;

    .line 26
    .line 27
    invoke-virtual {v4}, Ljava/lang/Class;->getModifiers()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    invoke-static {v4}, Ljava/lang/reflect/Modifier;->isFinal(I)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_5

    .line 36
    .line 37
    :cond_0
    invoke-virtual {p1, v3, p2}, Lod/w;->k(Lod/g;Lod/c;)Lod/l;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object v3, v3, Lod/g;->b:Ljava/lang/Class;

    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/Class;->isPrimitive()Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    const/4 v5, 0x0

    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 51
    .line 52
    if-eq v3, v4, :cond_2

    .line 53
    .line 54
    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 55
    .line 56
    if-eq v3, v4, :cond_2

    .line 57
    .line 58
    sget-object v4, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 59
    .line 60
    if-eq v3, v4, :cond_2

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    const-class v4, Ljava/lang/String;

    .line 64
    .line 65
    if-eq v3, v4, :cond_2

    .line 66
    .line 67
    const-class v4, Ljava/lang/Integer;

    .line 68
    .line 69
    if-eq v3, v4, :cond_2

    .line 70
    .line 71
    const-class v4, Ljava/lang/Boolean;

    .line 72
    .line 73
    if-eq v3, v4, :cond_2

    .line 74
    .line 75
    const-class v4, Ljava/lang/Double;

    .line 76
    .line 77
    if-eq v3, v4, :cond_2

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    invoke-static {p1}, LBd/g;->m(Lod/l;)Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    :goto_0
    if-ne v1, p2, :cond_3

    .line 85
    .line 86
    if-ne v2, p1, :cond_3

    .line 87
    .line 88
    if-ne v5, v0, :cond_3

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    new-instance v0, Lzd/s;

    .line 92
    .line 93
    invoke-direct {v0, p0, p2, p1, v5}, Lzd/s;-><init>(Lzd/s;Lod/c;Lod/l;Z)V

    .line 94
    .line 95
    .line 96
    return-object v0

    .line 97
    :cond_4
    invoke-virtual {p1, v2, p2}, Lod/w;->q(Lod/l;Lod/c;)Lod/l;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-ne v1, p2, :cond_6

    .line 102
    .line 103
    if-ne v2, p1, :cond_6

    .line 104
    .line 105
    :cond_5
    :goto_1
    return-object p0

    .line 106
    :cond_6
    new-instance v1, Lzd/s;

    .line 107
    .line 108
    invoke-direct {v1, p0, p2, p1, v0}, Lzd/s;-><init>(Lzd/s;Lod/c;Lod/l;Z)V

    .line 109
    .line 110
    .line 111
    return-object v1
.end method

.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/s;->c:Lud/g;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {v0, p1}, Lud/g;->k1(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p3, p2}, Lod/w;->h(Lcom/fasterxml/jackson/core/f;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catch_0
    move-exception p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v2, p0, Lzd/s;->d:Lod/l;

    .line 16
    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object p0, p0, Lzd/s;->e:Lod/c;

    .line 24
    .line 25
    invoke-virtual {p3, v2, p0}, Lod/w;->l(Ljava/lang/Class;Lod/c;)Lod/l;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    :cond_1
    invoke-virtual {v2, v1, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :goto_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Lde/f;->getName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, "()"

    .line 46
    .line 47
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-static {p3, p0, p1, p2}, Lzd/U;->n(Lod/w;Ljava/lang/Exception;Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const/4 p0, 0x0

    .line 58
    throw p0
.end method

.method public final g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/s;->c:Lud/g;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {v0, p1}, Lud/g;->k1(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p3, p2}, Lod/w;->h(Lcom/fasterxml/jackson/core/f;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catch_0
    move-exception p0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    iget-object v2, p0, Lzd/s;->d:Lod/l;

    .line 16
    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object p0, p0, Lzd/s;->e:Lod/c;

    .line 24
    .line 25
    invoke-virtual {p3, v2, p0}, Lod/w;->m(Ljava/lang/Class;Lod/c;)Lod/l;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-boolean p0, p0, Lzd/s;->f:Z

    .line 31
    .line 32
    if-eqz p0, :cond_2

    .line 33
    .line 34
    sget-object p0, Lcom/fasterxml/jackson/core/k;->VALUE_STRING:Lcom/fasterxml/jackson/core/k;

    .line 35
    .line 36
    invoke-virtual {p4, p1, p0}, Lvd/d;->d(Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p4, p2, p0}, Lvd/d;->e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {v2, v1, p2, p3}, Lod/l;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p4, p2, p0}, Lvd/d;->f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    :goto_0
    new-instance p0, Lzd/s$a;

    .line 52
    .line 53
    invoke-direct {p0, p4, p1}, Lzd/s$a;-><init>(Lvd/d;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v1, p2, p3, p0}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :goto_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Lde/f;->getName()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p4

    .line 69
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string p4, "()"

    .line 73
    .line 74
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-static {p3, p0, p1, p2}, Lzd/U;->n(Lod/w;Ljava/lang/Exception;Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const/4 p0, 0x0

    .line 85
    throw p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "(@JsonValue serializer for method "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lzd/s;->c:Lud/g;

    .line 9
    .line 10
    invoke-virtual {p0}, Lud/g;->h1()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, "#"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lde/f;->getName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string p0, ")"

    .line 30
    .line 31
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method
