.class public LUf/F;
.super LUf/I;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "LUf/I<",
        "TK;TV;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J


# direct methods
.method private readObject(Ljava/io/ObjectInputStream;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->defaultReadObject()V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ltz v1, :cond_3

    .line 10
    .line 11
    invoke-static {}, LUf/G;->a()LUf/G$a;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v3, 0x0

    .line 16
    move v4, v3

    .line 17
    move v5, v4

    .line 18
    :goto_0
    if-ge v4, v1, :cond_2

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    if-lez v7, :cond_1

    .line 29
    .line 30
    sget-object v8, LUf/E;->b:LUf/E$b;

    .line 31
    .line 32
    new-instance v8, LUf/E$a;

    .line 33
    .line 34
    invoke-direct {v8}, LUf/E$a;-><init>()V

    .line 35
    .line 36
    .line 37
    move v9, v3

    .line 38
    :goto_1
    if-ge v9, v7, :cond_0

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v10

    .line 44
    invoke-virtual {v8, v10}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    add-int/2addr v9, v0

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-virtual {v8}, LUf/E$a;->g()LUf/l0;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    invoke-virtual {v2, v6, v8}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 54
    .line 55
    .line 56
    add-int/2addr v5, v7

    .line 57
    add-int/2addr v4, v0

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    new-instance p0, Ljava/io/InvalidObjectException;

    .line 60
    .line 61
    const/16 p1, 0x1f

    .line 62
    .line 63
    const-string v0, "Invalid value count "

    .line 64
    .line 65
    invoke-static {p1, v7, v0}, LJ3/q;->b(IILjava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-direct {p0, p1}, Ljava/io/InvalidObjectException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p0

    .line 73
    :cond_2
    :try_start_0
    invoke-virtual {v2, v0}, LUf/G$a;->a(Z)LUf/m0;

    .line 74
    .line 75
    .line 76
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_2

    .line 77
    sget-object v0, LUf/I$b;->a:LUf/r0$a;

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    :try_start_1
    iget-object v0, v0, LUf/r0$a;->a:Ljava/lang/reflect/Field;

    .line 83
    .line 84
    invoke-virtual {v0, p0, p1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_1

    .line 85
    .line 86
    .line 87
    sget-object p1, LUf/I$b;->b:LUf/r0$a;

    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    :try_start_2
    iget-object p1, p1, LUf/r0$a;->a:Ljava/lang/reflect/Field;

    .line 93
    .line 94
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {p1, p0, v0}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_2 .. :try_end_2} :catch_0

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :catch_0
    move-exception p0

    .line 103
    new-instance p1, Ljava/lang/AssertionError;

    .line 104
    .line 105
    invoke-direct {p1, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    throw p1

    .line 109
    :catch_1
    move-exception p0

    .line 110
    new-instance p1, Ljava/lang/AssertionError;

    .line 111
    .line 112
    invoke-direct {p1, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    throw p1

    .line 116
    :catch_2
    move-exception p0

    .line 117
    new-instance p1, Ljava/io/InvalidObjectException;

    .line 118
    .line 119
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-direct {p1, v0}, Ljava/io/InvalidObjectException;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    check-cast p0, Ljava/io/InvalidObjectException;

    .line 131
    .line 132
    throw p0

    .line 133
    :cond_3
    new-instance p0, Ljava/io/InvalidObjectException;

    .line 134
    .line 135
    const/16 p1, 0x1d

    .line 136
    .line 137
    const-string v0, "Invalid key count "

    .line 138
    .line 139
    invoke-static {p1, v1, v0}, LJ3/q;->b(IILjava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-direct {p0, p1}, Ljava/io/InvalidObjectException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw p0
.end method

.method private writeObject(Ljava/io/ObjectOutputStream;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectOutputStream;->defaultWriteObject()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, LUf/r0;->b(LUf/j;Ljava/io/ObjectOutputStream;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/util/Collection;
    .locals 0

    .line 1
    iget-object p0, p0, LUf/I;->e:LUf/m0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LUf/m0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LUf/E;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, LUf/E;->b:LUf/E$b;

    .line 12
    .line 13
    sget-object p0, LUf/l0;->e:LUf/l0;

    .line 14
    .line 15
    :cond_0
    return-object p0
.end method

.method public final i(Ljava/lang/Object;)LUf/C;
    .locals 0

    .line 1
    iget-object p0, p0, LUf/I;->e:LUf/m0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LUf/m0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LUf/E;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, LUf/E;->b:LUf/E$b;

    .line 12
    .line 13
    sget-object p0, LUf/l0;->e:LUf/l0;

    .line 14
    .line 15
    :cond_0
    return-object p0
.end method
