.class public LJ3/a;
.super LG3/k;
.source "SourceFile"

# interfaces
.implements LJ3/i;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LG3/k<",
        "Ljava/lang/Object;",
        ">;",
        "LJ3/i;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:LG3/j;

.field public final b:LK3/s;

.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LJ3/v;",
            ">;"
        }
    .end annotation
.end field

.field public transient d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LJ3/v;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Z

.field public final f:Z

.field public final g:Z

.field public final h:Z


# direct methods
.method public constructor <init>(LG3/c;)V
    .locals 3

    .line 13
    invoke-direct {p0}, LG3/k;-><init>()V

    .line 14
    invoke-virtual {p1}, LG3/c;->E()LG3/j;

    move-result-object p1

    iput-object p1, p0, LJ3/a;->a:LG3/j;

    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, LJ3/a;->b:LK3/s;

    .line 16
    iput-object v0, p0, LJ3/a;->c:Ljava/util/Map;

    .line 17
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    move-result-object p1

    .line 18
    const-class v0, Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    iput-boolean v0, p0, LJ3/a;->e:Z

    .line 19
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq p1, v0, :cond_1

    const-class v0, Ljava/lang/Boolean;

    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    iput-boolean v0, p0, LJ3/a;->f:Z

    .line 20
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    if-eq p1, v0, :cond_3

    const-class v0, Ljava/lang/Integer;

    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    goto :goto_3

    :cond_3
    :goto_2
    const/4 v0, 0x1

    :goto_3
    iput-boolean v0, p0, LJ3/a;->g:Z

    .line 21
    sget-object v0, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    if-eq p1, v0, :cond_4

    const-class v0, Ljava/lang/Double;

    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p1

    if-eqz p1, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    iput-boolean v1, p0, LJ3/a;->h:Z

    return-void
.end method

.method public constructor <init>(LJ3/a;LK3/s;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/a;",
            "LK3/s;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LJ3/v;",
            ">;)V"
        }
    .end annotation

    .line 22
    invoke-direct {p0}, LG3/k;-><init>()V

    .line 23
    iget-object v0, p1, LJ3/a;->a:LG3/j;

    iput-object v0, p0, LJ3/a;->a:LG3/j;

    .line 24
    iget-object v0, p1, LJ3/a;->c:Ljava/util/Map;

    iput-object v0, p0, LJ3/a;->c:Ljava/util/Map;

    .line 25
    iget-boolean v0, p1, LJ3/a;->e:Z

    iput-boolean v0, p0, LJ3/a;->e:Z

    .line 26
    iget-boolean v0, p1, LJ3/a;->f:Z

    iput-boolean v0, p0, LJ3/a;->f:Z

    .line 27
    iget-boolean v0, p1, LJ3/a;->g:Z

    iput-boolean v0, p0, LJ3/a;->g:Z

    .line 28
    iget-boolean p1, p1, LJ3/a;->h:Z

    iput-boolean p1, p0, LJ3/a;->h:Z

    .line 29
    iput-object p2, p0, LJ3/a;->b:LK3/s;

    .line 30
    iput-object p3, p0, LJ3/a;->d:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(LJ3/e;LG3/c;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/e;",
            "LG3/c;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LJ3/v;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, LJ3/a;-><init>(LJ3/e;LG3/c;Ljava/util/Map;Ljava/util/Map;)V

    return-void
.end method

.method public constructor <init>(LJ3/e;LG3/c;Ljava/util/Map;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/e;",
            "LG3/c;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LJ3/v;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LJ3/v;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, LG3/k;-><init>()V

    .line 4
    invoke-virtual {p2}, LG3/c;->E()LG3/j;

    move-result-object p2

    iput-object p2, p0, LJ3/a;->a:LG3/j;

    .line 5
    invoke-virtual {p1}, LJ3/e;->t()LK3/s;

    move-result-object p1

    iput-object p1, p0, LJ3/a;->b:LK3/s;

    .line 6
    iput-object p3, p0, LJ3/a;->c:Ljava/util/Map;

    .line 7
    iput-object p4, p0, LJ3/a;->d:Ljava/util/Map;

    .line 8
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    move-result-object p1

    .line 9
    const-class p2, Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    iput-boolean p2, p0, LJ3/a;->e:Z

    .line 10
    sget-object p2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const/4 p3, 0x0

    const/4 p4, 0x1

    if-eq p1, p2, :cond_1

    const-class p2, Ljava/lang/Boolean;

    invoke-virtual {p1, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p2, 0x1

    :goto_1
    iput-boolean p2, p0, LJ3/a;->f:Z

    .line 11
    sget-object p2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    if-eq p1, p2, :cond_3

    const-class p2, Ljava/lang/Integer;

    invoke-virtual {p1, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    if-eqz p2, :cond_2

    goto :goto_2

    :cond_2
    const/4 p2, 0x0

    goto :goto_3

    :cond_3
    :goto_2
    const/4 p2, 0x1

    :goto_3
    iput-boolean p2, p0, LJ3/a;->g:Z

    .line 12
    sget-object p2, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    if-eq p1, p2, :cond_4

    const-class p2, Ljava/lang/Double;

    invoke-virtual {p1, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p1

    if-eqz p1, :cond_5

    :cond_4
    const/4 p3, 0x1

    :cond_5
    iput-boolean p3, p0, LJ3/a;->h:Z

    return-void
.end method

.method public static f(LG3/c;)LJ3/a;
    .locals 1

    .line 1
    new-instance v0, LJ3/a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LJ3/a;-><init>(LG3/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public a(LG3/g;LG3/d;)LG3/k;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            "LG3/d;",
            ")",
            "LG3/k<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1}, LG3/g;->o()LG3/b;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz p2, :cond_3

    .line 8
    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    invoke-interface {p2}, LG3/d;->e()LO3/h;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    if-eqz p2, :cond_3

    .line 16
    .line 17
    invoke-virtual {v1, p2}, LG3/b;->I(LO3/a;)LO3/z;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-eqz v3, :cond_3

    .line 22
    .line 23
    invoke-virtual {p1, p2, v3}, LG3/e;->y(LO3/a;LO3/z;)Lv3/N;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v1, p2, v3}, LG3/b;->K(LO3/a;LO3/z;)LO3/z;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, LO3/z;->c()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const-class v5, Lv3/M$d;

    .line 36
    .line 37
    if-ne v3, v5, :cond_2

    .line 38
    .line 39
    invoke-virtual {v1}, LO3/z;->d()LG3/y;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    iget-object v3, p0, LJ3/a;->d:Ljava/util/Map;

    .line 44
    .line 45
    if-nez v3, :cond_0

    .line 46
    .line 47
    move-object v3, v2

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-virtual {p2}, LG3/y;->d()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-interface {v3, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, LJ3/v;

    .line 58
    .line 59
    :goto_0
    if-nez v3, :cond_1

    .line 60
    .line 61
    iget-object v5, p0, LJ3/a;->a:LG3/j;

    .line 62
    .line 63
    invoke-virtual {p0}, LJ3/a;->handledType()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    const/4 v7, 0x2

    .line 72
    new-array v7, v7, [Ljava/lang/Object;

    .line 73
    .line 74
    aput-object v6, v7, v0

    .line 75
    .line 76
    const/4 v0, 0x1

    .line 77
    aput-object p2, v7, v0

    .line 78
    .line 79
    const-string p2, "Invalid Object Id definition for %s: cannot find property with name \'%s\'"

    .line 80
    .line 81
    invoke-static {p2, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    invoke-virtual {p1, v5, p2}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    :cond_1
    invoke-virtual {v3}, LJ3/v;->getType()LG3/j;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    new-instance v0, LK3/w;

    .line 93
    .line 94
    invoke-virtual {v1}, LO3/z;->f()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-direct {v0, v5}, LK3/w;-><init>(Ljava/lang/Class;)V

    .line 99
    .line 100
    .line 101
    move-object v5, p2

    .line 102
    move-object v7, v0

    .line 103
    move-object v9, v3

    .line 104
    :goto_1
    move-object v10, v4

    .line 105
    goto :goto_2

    .line 106
    :cond_2
    invoke-virtual {p1, p2, v1}, LG3/e;->y(LO3/a;LO3/z;)Lv3/N;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-virtual {p1, v3}, LG3/g;->H(Ljava/lang/Class;)LG3/j;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-virtual {p1}, LG3/g;->u()LZ3/n;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    const-class v6, Lv3/L;

    .line 119
    .line 120
    invoke-virtual {v5, v3, v6}, LZ3/n;->f0(LG3/j;Ljava/lang/Class;)[LG3/j;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    aget-object v0, v3, v0

    .line 125
    .line 126
    invoke-virtual {p1, p2, v1}, LG3/e;->x(LO3/a;LO3/z;)Lv3/L;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    move-object v7, p2

    .line 131
    move-object v5, v0

    .line 132
    move-object v9, v2

    .line 133
    goto :goto_1

    .line 134
    :goto_2
    invoke-virtual {p1, v5}, LG3/g;->R(LG3/j;)LG3/k;

    .line 135
    .line 136
    .line 137
    move-result-object v8

    .line 138
    invoke-virtual {v1}, LO3/z;->d()LG3/y;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    invoke-static/range {v5 .. v10}, LK3/s;->a(LG3/j;LG3/y;Lv3/L;LG3/k;LJ3/v;Lv3/N;)LK3/s;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    new-instance p2, LJ3/a;

    .line 147
    .line 148
    invoke-direct {p2, p0, p1, v2}, LJ3/a;-><init>(LJ3/a;LK3/s;Ljava/util/Map;)V

    .line 149
    .line 150
    .line 151
    return-object p2

    .line 152
    :cond_3
    iget-object p1, p0, LJ3/a;->d:Ljava/util/Map;

    .line 153
    .line 154
    if-nez p1, :cond_4

    .line 155
    .line 156
    return-object p0

    .line 157
    :cond_4
    new-instance p1, LJ3/a;

    .line 158
    .line 159
    iget-object p2, p0, LJ3/a;->b:LK3/s;

    .line 160
    .line 161
    invoke-direct {p1, p0, p2, v2}, LJ3/a;-><init>(LJ3/a;LK3/s;Ljava/util/Map;)V

    .line 162
    .line 163
    .line 164
    return-object p1
.end method

.method public d(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/a;->b:LK3/s;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LK3/s;->f(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LJ3/a;->b:LK3/s;

    .line 8
    .line 9
    iget-object v2, v1, LK3/s;->c:Lv3/L;

    .line 10
    .line 11
    iget-object v1, v1, LK3/s;->d:Lv3/N;

    .line 12
    .line 13
    invoke-virtual {p2, v0, v2, v1}, LG3/g;->Q(Ljava/lang/Object;Lv3/L;Lv3/N;)LK3/z;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2}, LK3/z;->g()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    return-object v1

    .line 24
    :cond_0
    new-instance v1, LJ3/w;

    .line 25
    .line 26
    new-instance v2, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v3, "Could not resolve Object Id ["

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v0, "] -- unresolved forward-reference?"

    .line 40
    .line 41
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->P0()Lcom/fasterxml/jackson/core/j;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-direct {v1, p1, v0, v2, p2}, LJ3/w;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Lcom/fasterxml/jackson/core/j;LK3/z;)V

    .line 53
    .line 54
    .line 55
    throw v1
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v2, LJ3/y$a;

    .line 2
    .line 3
    iget-object v0, p0, LJ3/a;->a:LG3/j;

    .line 4
    .line 5
    invoke-direct {v2, v0}, LJ3/y$a;-><init>(LG3/j;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LJ3/a;->a:LG3/j;

    .line 9
    .line 10
    invoke-virtual {v0}, LG3/j;->g()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v0, 0x0

    .line 15
    new-array v5, v0, [Ljava/lang/Object;

    .line 16
    .line 17
    const-string v4, "abstract types either need to be mapped to concrete types, have custom deserializer, or contain additional type information"

    .line 18
    .line 19
    move-object v0, p2

    .line 20
    move-object v3, p1

    .line 21
    invoke-virtual/range {v0 .. v5}, LG3/g;->e0(Ljava/lang/Class;LJ3/y;Lcom/fasterxml/jackson/core/l;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/a;->b:LK3/s;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->J()Lcom/fasterxml/jackson/core/p;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->g()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2}, LJ3/a;->d(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 23
    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_1
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 31
    .line 32
    if-ne v0, v1, :cond_2

    .line 33
    .line 34
    iget-object v0, p0, LJ3/a;->b:LK3/s;

    .line 35
    .line 36
    invoke-virtual {v0}, LK3/s;->e()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    iget-object v0, p0, LJ3/a;->b:LK3/s;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1, p1}, LK3/s;->d(Ljava/lang/String;Lcom/fasterxml/jackson/core/l;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0, p1, p2}, LJ3/a;->d(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    return-object p1

    .line 59
    :cond_2
    invoke-virtual {p0, p1, p2}, LJ3/a;->e(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    return-object v0

    .line 66
    :cond_3
    invoke-virtual {p3, p1, p2}, LS3/e;->e(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    return-object p1
.end method

.method public e(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->X()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    packed-switch p2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :pswitch_0
    iget-boolean p1, p0, LJ3/a;->f:Z

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 14
    .line 15
    return-object p1

    .line 16
    :pswitch_1
    iget-boolean p1, p0, LJ3/a;->f:Z

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    return-object p1

    .line 23
    :pswitch_2
    iget-boolean p2, p0, LJ3/a;->h:Z

    .line 24
    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->y1()D

    .line 28
    .line 29
    .line 30
    move-result-wide p1

    .line 31
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :pswitch_3
    iget-boolean p2, p0, LJ3/a;->g:Z

    .line 37
    .line 38
    if-eqz p2, :cond_0

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->P1()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1

    .line 49
    :pswitch_4
    iget-boolean p2, p0, LJ3/a;->e:Z

    .line 50
    .line 51
    if-eqz p2, :cond_0

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->F2()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    :cond_0
    :goto_0
    const/4 p1, 0x0

    .line 59
    return-object p1

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public findBackReference(Ljava/lang/String;)LJ3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/a;->c:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, LJ3/v;

    .line 12
    .line 13
    :goto_0
    return-object p1
.end method

.method public getObjectIdReader()LK3/s;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/a;->b:LK3/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public handledType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/a;->a:LG3/j;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/j;->g()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public isCachable()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public supportsUpdate(LG3/f;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method
