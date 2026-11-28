.class public abstract Lzd/U;
.super Lod/l;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lod/l<",
        "TT;>;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field public static final b:Ljava/lang/Object;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lzd/U;->b:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(ILjava/lang/Class;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Lod/l;-><init>()V

    .line 7
    iput-object p2, p0, Lzd/U;->a:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lod/l;-><init>()V

    .line 2
    iput-object p1, p0, Lzd/U;->a:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(Lod/g;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lod/l;-><init>()V

    .line 4
    iget-object p1, p1, Lod/g;->b:Ljava/lang/Class;

    .line 5
    iput-object p1, p0, Lzd/U;->a:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(Lzd/U;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzd/U<",
            "*>;)V"
        }
    .end annotation

    .line 8
    invoke-direct {p0}, Lod/l;-><init>()V

    .line 9
    iget-object p1, p1, Lzd/U;->a:Ljava/lang/Class;

    iput-object p1, p0, Lzd/U;->a:Ljava/lang/Class;

    return-void
.end method

.method public static j(Lod/w;Lod/c;Lod/l;)Lod/l;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    sget-object v0, Lzd/U;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lod/w;->d:Lqd/e$a;

    .line 4
    .line 5
    iget-object v1, v1, Lqd/e$a;->b:Ljava/util/HashMap;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    sget-object v2, Lqd/e$a;->d:Ljava/lang/Object;

    .line 16
    .line 17
    if-ne v1, v2, :cond_1

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object v1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 22
    .line 23
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :cond_1
    :goto_0
    check-cast v1, Ljava/util/Map;

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    return-object p2

    .line 38
    :cond_2
    new-instance v1, Ljava/util/IdentityHashMap;

    .line 39
    .line 40
    invoke-direct {v1}, Ljava/util/IdentityHashMap;-><init>()V

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, Lod/w;->d:Lqd/e$a;

    .line 44
    .line 45
    sget-object v3, Lqd/e$a;->c:Lqd/e$a;

    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    sget-object v3, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 51
    .line 52
    iget-object v3, v2, Lqd/e$a;->b:Ljava/util/HashMap;

    .line 53
    .line 54
    if-nez v3, :cond_3

    .line 55
    .line 56
    new-instance v2, Ljava/util/HashMap;

    .line 57
    .line 58
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    new-instance v0, Lqd/e$a;

    .line 65
    .line 66
    invoke-direct {v0, v2}, Lqd/e$a;-><init>(Ljava/util/HashMap;)V

    .line 67
    .line 68
    .line 69
    move-object v2, v0

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    invoke-virtual {v3, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    :goto_1
    iput-object v2, p0, Lod/w;->d:Lqd/e$a;

    .line 75
    .line 76
    :cond_4
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 77
    .line 78
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    :try_start_0
    iget-object v0, p0, Lod/w;->a:Lod/u;

    .line 82
    .line 83
    invoke-virtual {v0}, Lqd/f;->c()Lod/a;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    if-eqz p1, :cond_5

    .line 88
    .line 89
    const/4 v2, 0x1

    .line 90
    goto :goto_2

    .line 91
    :cond_5
    const/4 v2, 0x0

    .line 92
    :goto_2
    if-eqz v2, :cond_8

    .line 93
    .line 94
    invoke-interface {p1}, Lod/c;->a()Lud/g;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    if-eqz v2, :cond_8

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Lod/a;->D(Lud/g;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-eqz v0, :cond_8

    .line 105
    .line 106
    invoke-interface {p1}, Lod/c;->a()Lud/g;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, v0}, Lod/d;->b(Ljava/lang/Object;)LBd/h;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {p0}, Lod/w;->o()LAd/n;

    .line 114
    .line 115
    .line 116
    invoke-interface {v0}, LBd/h;->a()Lod/g;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    if-nez p2, :cond_6

    .line 121
    .line 122
    invoke-virtual {v2}, Lod/g;->y1()Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-nez v3, :cond_6

    .line 127
    .line 128
    iget-object v3, p0, Lod/w;->h:Lyd/m;

    .line 129
    .line 130
    invoke-virtual {v3, v2}, Lyd/m;->b(Lod/g;)Lod/l;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    if-nez v3, :cond_7

    .line 135
    .line 136
    iget-object v3, p0, Lod/w;->c:Lge/A;

    .line 137
    .line 138
    invoke-virtual {v3, v2}, Lge/A;->b(Lod/g;)Lod/l;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    if-nez v3, :cond_7

    .line 143
    .line 144
    invoke-virtual {p0, v2}, Lod/w;->e(Lod/g;)Lod/l;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    if-nez v3, :cond_7

    .line 149
    .line 150
    iget-object v3, v2, Lod/g;->b:Ljava/lang/Class;

    .line 151
    .line 152
    invoke-virtual {p0, v3}, Lod/w;->p(Ljava/lang/Class;)Lod/l;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    goto :goto_3

    .line 157
    :cond_6
    move-object v3, p2

    .line 158
    :cond_7
    :goto_3
    new-instance v4, Lzd/M;

    .line 159
    .line 160
    invoke-direct {v4, v0, v2, v3}, Lzd/M;-><init>(LBd/h;Lod/g;Lod/l;)V

    .line 161
    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_8
    move-object v4, p2

    .line 165
    :goto_4
    if-eqz v4, :cond_9

    .line 166
    .line 167
    invoke-virtual {p0, v4, p1}, Lod/w;->r(Lod/l;Lod/c;)Lod/l;

    .line 168
    .line 169
    .line 170
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 171
    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    return-object p0

    .line 175
    :catchall_0
    move-exception p0

    .line 176
    goto :goto_5

    .line 177
    :cond_9
    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    return-object p2

    .line 181
    :goto_5
    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    throw p0
.end method

.method public static k(Lod/w;Lod/c;Ljava/lang/Class;)Lhd/i$d;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lod/w;->a:Lod/u;

    .line 4
    .line 5
    invoke-interface {p1, p0, p2}, Lod/c;->b(Lqd/f;Ljava/lang/Class;)Lhd/i$d;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, Lod/w;->a:Lod/u;

    .line 11
    .line 12
    invoke-virtual {p0, p2}, Lqd/g;->d(Ljava/lang/Class;)Lhd/i$d;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static m(Lod/w;Ljava/lang/Exception;Ljava/lang/Object;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    instance-of v0, p1, Ljava/lang/reflect/InvocationTargetException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v0, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 17
    .line 18
    instance-of v0, p1, Ljava/lang/Error;

    .line 19
    .line 20
    if-nez v0, :cond_6

    .line 21
    .line 22
    if-eqz p0, :cond_2

    .line 23
    .line 24
    sget-object v0, Lod/v;->WRAP_EXCEPTIONS:Lod/v;

    .line 25
    .line 26
    iget-object p0, p0, Lod/w;->a:Lod/u;

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lod/u;->j(Lod/v;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 p0, 0x0

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 38
    :goto_2
    instance-of v0, p1, Ljava/io/IOException;

    .line 39
    .line 40
    if-eqz v0, :cond_4

    .line 41
    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    instance-of p0, p1, Lod/i;

    .line 45
    .line 46
    if-nez p0, :cond_5

    .line 47
    .line 48
    :cond_3
    check-cast p1, Ljava/io/IOException;

    .line 49
    .line 50
    throw p1

    .line 51
    :cond_4
    if-nez p0, :cond_5

    .line 52
    .line 53
    invoke-static {p1}, LBd/g;->q(Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    :cond_5
    sget p0, Lod/i;->d:I

    .line 57
    .line 58
    new-instance p0, Lod/i$a;

    .line 59
    .line 60
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object p2, p0, Lod/i$a;->a:Ljava/lang/Object;

    .line 64
    .line 65
    iput p3, p0, Lod/i$a;->c:I

    .line 66
    .line 67
    invoke-static {p1, p0}, Lod/i;->e(Ljava/lang/Throwable;Lod/i$a;)Lod/i;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    throw p0

    .line 72
    :cond_6
    check-cast p1, Ljava/lang/Error;

    .line 73
    .line 74
    throw p1
.end method

.method public static n(Lod/w;Ljava/lang/Exception;Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    instance-of v0, p1, Ljava/lang/reflect/InvocationTargetException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v0, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 17
    .line 18
    instance-of v0, p1, Ljava/lang/Error;

    .line 19
    .line 20
    if-nez v0, :cond_6

    .line 21
    .line 22
    if-eqz p0, :cond_2

    .line 23
    .line 24
    sget-object v0, Lod/v;->WRAP_EXCEPTIONS:Lod/v;

    .line 25
    .line 26
    iget-object p0, p0, Lod/w;->a:Lod/u;

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lod/u;->j(Lod/v;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 p0, 0x0

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 38
    :goto_2
    instance-of v0, p1, Ljava/io/IOException;

    .line 39
    .line 40
    if-eqz v0, :cond_4

    .line 41
    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    instance-of p0, p1, Lod/i;

    .line 45
    .line 46
    if-nez p0, :cond_5

    .line 47
    .line 48
    :cond_3
    check-cast p1, Ljava/io/IOException;

    .line 49
    .line 50
    throw p1

    .line 51
    :cond_4
    if-nez p0, :cond_5

    .line 52
    .line 53
    invoke-static {p1}, LBd/g;->q(Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    :cond_5
    sget p0, Lod/i;->d:I

    .line 57
    .line 58
    new-instance p0, Lod/i$a;

    .line 59
    .line 60
    invoke-direct {p0, p2, p3}, Lod/i$a;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p1, p0}, Lod/i;->e(Ljava/lang/Throwable;Lod/i$a;)Lod/i;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    throw p0

    .line 68
    :cond_6
    check-cast p1, Ljava/lang/Error;

    .line 69
    .line 70
    throw p1
.end method


# virtual methods
.method public final c()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lzd/U;->a:Ljava/lang/Class;

    .line 2
    .line 3
    return-object p0
.end method

.method public final l(Ljava/lang/Object;Lod/w;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object v0, p2, Lod/w;->a:Lod/u;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v1, "Cannot resolve PropertyFilter with id \'"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p1, "\'; no FilterProvider configured"

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 v0, 0x0

    .line 26
    iget-object p0, p0, Lzd/U;->a:Ljava/lang/Class;

    .line 27
    .line 28
    if-nez p0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p2}, Lod/w;->o()LAd/n;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-object v2, LAd/n;->d:LAd/m;

    .line 36
    .line 37
    invoke-virtual {v1, v0, p0, v2}, LAd/n;->b(LAd/c;Ljava/lang/reflect/Type;LAd/m;)Lod/g;

    .line 38
    .line 39
    .line 40
    :goto_0
    invoke-virtual {p2, p1}, Lod/w;->u(Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    throw v0
.end method
