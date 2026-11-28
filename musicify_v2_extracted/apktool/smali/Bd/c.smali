.class public LBd/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/Q;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LBd/c;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final b(JF)LK/M;
    .locals 2

    .line 1
    new-instance v0, LK/M;

    .line 2
    .line 3
    new-instance v1, LV0/i0;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LV0/i0;-><init>(J)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, p2, v1}, LK/M;-><init>(FLV0/i0;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final c(J)J
    .locals 6

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    aput v2, v0, v1

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    aput v2, v0, v3

    .line 10
    .line 11
    const/4 v4, 0x2

    .line 12
    aput v2, v0, v4

    .line 13
    .line 14
    invoke-static {p0, p1}, LF3/m;->L(J)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    sget-object p1, Ln2/a;->a:Ljava/lang/ThreadLocal;

    .line 19
    .line 20
    sget-object p1, Lm2/j;->k:Lm2/j;

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    invoke-static {p0, p1, v5, v0}, Lm2/a;->b(ILm2/j;[F[F)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Lm2/b;->b(I)F

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    aput p0, v0, v4

    .line 31
    .line 32
    const/high16 p1, 0x42480000    # 50.0f

    .line 33
    .line 34
    cmpl-float p1, p0, p1

    .line 35
    .line 36
    if-lez p1, :cond_0

    .line 37
    .line 38
    const/high16 p1, 0x40a00000    # 5.0f

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/high16 p1, -0x3ee00000    # -10.0f

    .line 42
    .line 43
    :goto_0
    add-float/2addr p0, p1

    .line 44
    const/high16 p1, 0x42c80000    # 100.0f

    .line 45
    .line 46
    invoke-static {p0, v2, p1}, Lui/j;->g(FFF)F

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    aget p1, v0, v1

    .line 51
    .line 52
    aget v0, v0, v3

    .line 53
    .line 54
    invoke-static {p1, v0, p0}, Lm2/a;->d(FFF)I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    invoke-static {p0}, LF3/m;->c(I)J

    .line 59
    .line 60
    .line 61
    move-result-wide p0

    .line 62
    return-wide p0
.end method

.method public static d(Lci/b;)Lci/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lci/b;->s()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lci/b;->c:Z

    .line 6
    .line 7
    iget v0, p0, Lci/b;->b:I

    .line 8
    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, Lci/b;->d:Lci/b;

    .line 13
    .line 14
    return-object p0
.end method

.method public static e(FFF)F
    .locals 1

    .line 1
    cmpg-float v0, p0, p1

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    return p1

    .line 6
    :cond_0
    cmpl-float p1, p0, p2

    .line 7
    .line 8
    if-lez p1, :cond_1

    .line 9
    .line 10
    return p2

    .line 11
    :cond_1
    return p0
.end method

.method public static f(III)I
    .locals 0

    .line 1
    if-ge p0, p1, :cond_0

    .line 2
    .line 3
    return p1

    .line 4
    :cond_0
    if-le p0, p2, :cond_1

    .line 5
    .line 6
    return p2

    .line 7
    :cond_1
    return p0
.end method

.method public static final g(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    :try_start_0
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    invoke-static {p1, p0}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    return-void
.end method

.method public static final h(LEi/e;LWi/C;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "klass"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeMappingConfiguration"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    const-string v0, "classDescriptor"

    .line 15
    .line 16
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p0}, LEi/k;->d()LEi/k;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "getContainingDeclaration(...)"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p0}, LEi/k;->getName()Ldj/f;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    sget-object v2, Ldj/h;->a:Ldj/f;

    .line 35
    .line 36
    iget-boolean v2, v1, Ldj/f;->b:Z

    .line 37
    .line 38
    if-nez v2, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    sget-object v1, Ldj/h;->c:Ldj/f;

    .line 42
    .line 43
    :goto_0
    invoke-virtual {v1}, Ldj/f;->g()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    instance-of v2, v0, LEi/I;

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    check-cast v0, LEi/I;

    .line 52
    .line 53
    invoke-interface {v0}, LEi/I;->c()Ldj/c;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    iget-object p1, p0, Ldj/c;->a:Ldj/d;

    .line 58
    .line 59
    invoke-virtual {p1}, Ldj/d;->c()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_1

    .line 64
    .line 65
    return-object v1

    .line 66
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 72
    .line 73
    iget-object p0, p0, Ldj/d;->a:Ljava/lang/String;

    .line 74
    .line 75
    const/16 v0, 0x2e

    .line 76
    .line 77
    const/16 v2, 0x2f

    .line 78
    .line 79
    invoke-static {p0, v0, v2}, LGj/w;->C(Ljava/lang/String;CC)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :cond_2
    instance-of v2, v0, LEi/e;

    .line 98
    .line 99
    if-eqz v2, :cond_3

    .line 100
    .line 101
    move-object v2, v0

    .line 102
    check-cast v2, LEi/e;

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_3
    const/4 v2, 0x0

    .line 106
    :goto_1
    if-eqz v2, :cond_4

    .line 107
    .line 108
    invoke-static {v2, p1}, LBd/c;->h(LEi/e;LWi/C;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    new-instance p1, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const/16 p0, 0x24

    .line 121
    .line 122
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    return-object p0

    .line 133
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 134
    .line 135
    new-instance v1, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    const-string v2, "Unexpected container: "

    .line 138
    .line 139
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string v0, " for "

    .line 146
    .line 147
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw p1
.end method

.method public static i()Lci/b;
    .locals 2

    .line 1
    new-instance v0, Lci/b;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lci/b;-><init>(I)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static j(Ljava/lang/Object;)LBd/b;
    .locals 3

    .line 1
    invoke-static {p0}, Ljava/lang/reflect/Array;->getLength(Ljava/lang/Object;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, LBd/b;

    .line 10
    .line 11
    invoke-direct {v2, v0, v1, p0}, LBd/b;-><init>(ILjava/lang/Class;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-object v2
.end method

.method public static varargs k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    .locals 10

    .line 1
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    move v1, v0

    .line 7
    :goto_0
    array-length v2, p1

    .line 8
    if-ge v1, v2, :cond_2

    .line 9
    .line 10
    aget-object v2, p1, v1

    .line 11
    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    const-string v2, "null"

    .line 15
    .line 16
    goto/16 :goto_2

    .line 17
    .line 18
    :cond_0
    :try_start_0
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    goto/16 :goto_2

    .line 23
    .line 24
    :catch_0
    move-exception v3

    .line 25
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-static {v2}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    add-int/lit8 v5, v5, 0x1

    .line 46
    .line 47
    invoke-static {v5, v2}, LA/c;->c(ILjava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    new-instance v6, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const/16 v4, 0x40

    .line 60
    .line 61
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    const-string v4, "com.google.common.base.Strings"

    .line 72
    .line 73
    invoke-static {v4}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    sget-object v5, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 78
    .line 79
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    const-string v8, "Exception during lenientFormat for "

    .line 88
    .line 89
    if-eqz v7, :cond_1

    .line 90
    .line 91
    invoke-virtual {v8, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    goto :goto_1

    .line 96
    :cond_1
    new-instance v6, Ljava/lang/String;

    .line 97
    .line 98
    invoke-direct {v6, v8}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    :goto_1
    invoke-virtual {v4, v5, v6, v3}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    const/16 v4, 0x9

    .line 113
    .line 114
    invoke-static {v4, v2}, LA/c;->c(ILjava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    add-int/2addr v5, v4

    .line 123
    new-instance v4, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 126
    .line 127
    .line 128
    const-string v5, "<"

    .line 129
    .line 130
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v2, " threw "

    .line 137
    .line 138
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string v2, ">"

    .line 145
    .line 146
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    :goto_2
    aput-object v2, p1, v1

    .line 154
    .line 155
    add-int/lit8 v1, v1, 0x1

    .line 156
    .line 157
    goto/16 :goto_0

    .line 158
    .line 159
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    array-length v3, p1

    .line 166
    mul-int/lit8 v3, v3, 0x10

    .line 167
    .line 168
    add-int/2addr v3, v2

    .line 169
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 170
    .line 171
    .line 172
    move v2, v0

    .line 173
    :goto_3
    array-length v3, p1

    .line 174
    if-ge v0, v3, :cond_4

    .line 175
    .line 176
    const-string v3, "%s"

    .line 177
    .line 178
    invoke-virtual {p0, v3, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    const/4 v4, -0x1

    .line 183
    if-ne v3, v4, :cond_3

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_3
    invoke-virtual {v1, p0, v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    add-int/lit8 v2, v0, 0x1

    .line 190
    .line 191
    aget-object v0, p1, v0

    .line 192
    .line 193
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    add-int/lit8 v0, v3, 0x2

    .line 197
    .line 198
    move v9, v2

    .line 199
    move v2, v0

    .line 200
    move v0, v9

    .line 201
    goto :goto_3

    .line 202
    :cond_4
    :goto_4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    invoke-virtual {v1, p0, v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    array-length p0, p1

    .line 210
    if-ge v0, p0, :cond_6

    .line 211
    .line 212
    const-string p0, " ["

    .line 213
    .line 214
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    add-int/lit8 p0, v0, 0x1

    .line 218
    .line 219
    aget-object v0, p1, v0

    .line 220
    .line 221
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    :goto_5
    array-length v0, p1

    .line 225
    if-ge p0, v0, :cond_5

    .line 226
    .line 227
    const-string v0, ", "

    .line 228
    .line 229
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    add-int/lit8 v0, p0, 0x1

    .line 233
    .line 234
    aget-object p0, p1, p0

    .line 235
    .line 236
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    move p0, v0

    .line 240
    goto :goto_5

    .line 241
    :cond_5
    const/16 p0, 0x5d

    .line 242
    .line 243
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    :cond_6
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    return-object p0
.end method

.method public static l(Ljava/lang/Object;)Ljava/util/List;
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "singletonList(...)"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public static final m(Luj/z;LWi/D;Loi/q;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    const-string v5, ", "

    .line 10
    .line 11
    const-string v6, "ClassicTypeSystemContext couldn\'t handle: "

    .line 12
    .line 13
    const-string v7, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 14
    .line 15
    const-string v8, "$receiver"

    .line 16
    .line 17
    sget-object v9, LWi/C;->a:LWi/C;

    .line 18
    .line 19
    const-string v10, "kotlinType"

    .line 20
    .line 21
    invoke-static {v0, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v10, "writeGenericType"

    .line 25
    .line 26
    invoke-static {v2, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, LBi/i;->i(Luj/z;)Z

    .line 30
    .line 31
    .line 32
    move-result v10

    .line 33
    const/4 v11, 0x0

    .line 34
    const-string v12, "getType(...)"

    .line 35
    .line 36
    if-eqz v10, :cond_1

    .line 37
    .line 38
    sget-object v3, LBi/t;->a:LHi/O;

    .line 39
    .line 40
    invoke-static {v0}, LBi/i;->i(Luj/z;)Z

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, LD1/c;->m(Luj/z;)LBi/m;

    .line 44
    .line 45
    .line 46
    move-result-object v13

    .line 47
    invoke-virtual {v0}, Luj/z;->getAnnotations()LFi/g;

    .line 48
    .line 49
    .line 50
    move-result-object v14

    .line 51
    invoke-static {v0}, LBi/i;->f(Luj/z;)Luj/z;

    .line 52
    .line 53
    .line 54
    move-result-object v15

    .line 55
    invoke-static {v0}, LBi/i;->d(Luj/z;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v16

    .line 59
    invoke-static {v0}, LBi/i;->g(Luj/z;)Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, Ljava/lang/Iterable;

    .line 64
    .line 65
    new-instance v5, Ljava/util/ArrayList;

    .line 66
    .line 67
    const/16 v6, 0xa

    .line 68
    .line 69
    invoke-static {v3, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 74
    .line 75
    .line 76
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_0

    .line 85
    .line 86
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    check-cast v6, Luj/d0;

    .line 91
    .line 92
    invoke-interface {v6}, Luj/d0;->getType()Luj/z;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_0
    sget-object v3, Luj/W;->b:Luj/W$a;

    .line 101
    .line 102
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    sget-object v3, Luj/W;->c:Luj/W;

    .line 106
    .line 107
    sget-object v6, LBi/t;->a:LHi/O;

    .line 108
    .line 109
    invoke-virtual {v6}, LHi/O;->i()Luj/Y;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    invoke-static {v0}, LBi/i;->h(Luj/z;)Z

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, Luj/z;->y()Ljava/util/List;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    invoke-static {v7}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    check-cast v7, Luj/d0;

    .line 125
    .line 126
    invoke-interface {v7}, Luj/d0;->getType()Luj/z;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    invoke-static {v7, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-static {v7}, LD1/c;->d(Luj/z;)Luj/f0;

    .line 134
    .line 135
    .line 136
    move-result-object v7

    .line 137
    invoke-static {v7}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    invoke-static {v3, v6, v7, v4, v11}, Luj/C;->c(Luj/W;Luj/Y;Ljava/util/List;ZLvj/g;)Luj/H;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-static {v3, v5}, Lbi/v;->v0(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 146
    .line 147
    .line 148
    move-result-object v17

    .line 149
    invoke-static {v0}, LD1/c;->m(Luj/z;)LBi/m;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    invoke-virtual {v3}, LBi/m;->p()Luj/H;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    const-string v4, "getNullableAnyType(...)"

    .line 158
    .line 159
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    const/16 v19, 0x0

    .line 163
    .line 164
    move-object/from16 v18, v3

    .line 165
    .line 166
    invoke-static/range {v13 .. v19}, LBi/i;->b(LBi/m;LFi/g;Luj/z;Ljava/util/List;Ljava/util/ArrayList;Luj/z;Z)Luj/H;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    invoke-virtual {v0}, Luj/z;->I0()Z

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    invoke-virtual {v3, v0}, Luj/H;->O0(Z)Luj/H;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-static {v0, v1, v2}, LBd/c;->m(Luj/z;LWi/D;Loi/q;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    return-object v0

    .line 183
    :cond_1
    invoke-static {v0}, Lvj/b$a;->h(Lxj/f;)Luj/H;

    .line 184
    .line 185
    .line 186
    move-result-object v10

    .line 187
    if-nez v10, :cond_3

    .line 188
    .line 189
    invoke-static {v0}, Lvj/b$a;->g(Lxj/f;)Luj/t;

    .line 190
    .line 191
    .line 192
    move-result-object v10

    .line 193
    if-eqz v10, :cond_2

    .line 194
    .line 195
    invoke-static {v10}, Lvj/b$a;->M(Lxj/d;)Luj/H;

    .line 196
    .line 197
    .line 198
    move-result-object v10

    .line 199
    if-nez v10, :cond_3

    .line 200
    .line 201
    :cond_2
    invoke-static {v0}, Lvj/b$a;->h(Lxj/f;)Luj/H;

    .line 202
    .line 203
    .line 204
    move-result-object v10

    .line 205
    invoke-static {v10}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    :cond_3
    invoke-static {v10}, Lvj/b$a;->U(Lxj/g;)Luj/Y;

    .line 209
    .line 210
    .line 211
    move-result-object v10

    .line 212
    invoke-static {v10}, Lvj/b$a;->x(Lxj/k;)Z

    .line 213
    .line 214
    .line 215
    move-result v13

    .line 216
    const-string v14, "getInternalName(...)"

    .line 217
    .line 218
    const-string v15, "["

    .line 219
    .line 220
    if-nez v13, :cond_4

    .line 221
    .line 222
    goto/16 :goto_6

    .line 223
    .line 224
    :cond_4
    invoke-static {v10, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    instance-of v13, v10, Luj/Y;

    .line 228
    .line 229
    if-eqz v13, :cond_26

    .line 230
    .line 231
    move-object v13, v10

    .line 232
    check-cast v13, Luj/Y;

    .line 233
    .line 234
    invoke-interface {v13}, Luj/Y;->d()LEi/h;

    .line 235
    .line 236
    .line 237
    move-result-object v13

    .line 238
    invoke-static {v13, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    check-cast v13, LEi/e;

    .line 242
    .line 243
    invoke-static {v13}, LBi/m;->u(LEi/e;)LBi/p;

    .line 244
    .line 245
    .line 246
    move-result-object v13

    .line 247
    if-eqz v13, :cond_8

    .line 248
    .line 249
    sget-object v5, LWi/r$a;->a:[I

    .line 250
    .line 251
    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    .line 252
    .line 253
    .line 254
    move-result v6

    .line 255
    aget v5, v5, v6

    .line 256
    .line 257
    packed-switch v5, :pswitch_data_0

    .line 258
    .line 259
    .line 260
    new-instance v0, Lai/n;

    .line 261
    .line 262
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 263
    .line 264
    .line 265
    throw v0

    .line 266
    :pswitch_0
    sget-object v5, LWi/q;->h:LWi/q$c;

    .line 267
    .line 268
    goto :goto_1

    .line 269
    :pswitch_1
    sget-object v5, LWi/q;->g:LWi/q$c;

    .line 270
    .line 271
    goto :goto_1

    .line 272
    :pswitch_2
    sget-object v5, LWi/q;->f:LWi/q$c;

    .line 273
    .line 274
    goto :goto_1

    .line 275
    :pswitch_3
    sget-object v5, LWi/q;->e:LWi/q$c;

    .line 276
    .line 277
    goto :goto_1

    .line 278
    :pswitch_4
    sget-object v5, LWi/q;->d:LWi/q$c;

    .line 279
    .line 280
    goto :goto_1

    .line 281
    :pswitch_5
    sget-object v5, LWi/q;->c:LWi/q$c;

    .line 282
    .line 283
    goto :goto_1

    .line 284
    :pswitch_6
    sget-object v5, LWi/q;->b:LWi/q$c;

    .line 285
    .line 286
    goto :goto_1

    .line 287
    :pswitch_7
    sget-object v5, LWi/q;->a:LWi/q$c;

    .line 288
    .line 289
    :goto_1
    invoke-static {v0}, Lvj/b$a;->G(Lxj/f;)Z

    .line 290
    .line 291
    .line 292
    move-result v6

    .line 293
    if-nez v6, :cond_6

    .line 294
    .line 295
    sget-object v6, LNi/B;->p:Ldj/c;

    .line 296
    .line 297
    const-string v8, "ENHANCED_NULLABILITY_ANNOTATION"

    .line 298
    .line 299
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    invoke-static {v0, v6}, Lvj/b$a;->t(Luj/z;Ldj/c;)Z

    .line 303
    .line 304
    .line 305
    move-result v6

    .line 306
    if-eqz v6, :cond_5

    .line 307
    .line 308
    goto :goto_2

    .line 309
    :cond_5
    move v6, v4

    .line 310
    goto :goto_3

    .line 311
    :cond_6
    :goto_2
    move v6, v3

    .line 312
    :goto_3
    const-string v8, "possiblyPrimitiveType"

    .line 313
    .line 314
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    if-eqz v6, :cond_7

    .line 318
    .line 319
    iget-object v6, v5, LWi/q$c;->i:Llj/c;

    .line 320
    .line 321
    if-eqz v6, :cond_7

    .line 322
    .line 323
    invoke-virtual {v6}, Llj/c;->q()Ldj/c;

    .line 324
    .line 325
    .line 326
    move-result-object v5

    .line 327
    invoke-static {v5}, Llj/b;->b(Ldj/c;)Llj/b;

    .line 328
    .line 329
    .line 330
    move-result-object v5

    .line 331
    invoke-virtual {v5}, Llj/b;->d()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v5

    .line 335
    invoke-static {v5, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    new-instance v6, LWi/q$b;

    .line 339
    .line 340
    invoke-direct {v6, v5}, LWi/q$b;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    move-object v11, v6

    .line 344
    goto/16 :goto_6

    .line 345
    .line 346
    :cond_7
    move-object v11, v5

    .line 347
    goto/16 :goto_6

    .line 348
    .line 349
    :cond_8
    invoke-static {v10, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    instance-of v13, v10, Luj/Y;

    .line 353
    .line 354
    if-eqz v13, :cond_25

    .line 355
    .line 356
    move-object v13, v10

    .line 357
    check-cast v13, Luj/Y;

    .line 358
    .line 359
    invoke-interface {v13}, Luj/Y;->d()LEi/h;

    .line 360
    .line 361
    .line 362
    move-result-object v13

    .line 363
    invoke-static {v13, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    check-cast v13, LEi/e;

    .line 367
    .line 368
    invoke-static {v13}, LBi/m;->s(LEi/h;)LBi/p;

    .line 369
    .line 370
    .line 371
    move-result-object v13

    .line 372
    if-eqz v13, :cond_9

    .line 373
    .line 374
    new-instance v5, Ljava/lang/StringBuilder;

    .line 375
    .line 376
    invoke-direct {v5, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    invoke-static {v13}, Llj/c;->e(LBi/p;)Llj/c;

    .line 380
    .line 381
    .line 382
    move-result-object v6

    .line 383
    invoke-virtual {v6}, Llj/c;->n()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v6

    .line 387
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v5

    .line 394
    invoke-static {v5}, LWi/r;->a(Ljava/lang/String;)LWi/q;

    .line 395
    .line 396
    .line 397
    move-result-object v11

    .line 398
    goto/16 :goto_6

    .line 399
    .line 400
    :cond_9
    invoke-static {v10, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    instance-of v13, v10, Luj/Y;

    .line 404
    .line 405
    if-eqz v13, :cond_24

    .line 406
    .line 407
    move-object v13, v10

    .line 408
    check-cast v13, Luj/Y;

    .line 409
    .line 410
    invoke-interface {v13}, Luj/Y;->d()LEi/h;

    .line 411
    .line 412
    .line 413
    move-result-object v13

    .line 414
    if-eqz v13, :cond_a

    .line 415
    .line 416
    invoke-static {v13}, LBi/m;->K(LEi/h;)Z

    .line 417
    .line 418
    .line 419
    move-result v13

    .line 420
    if-ne v13, v3, :cond_a

    .line 421
    .line 422
    move v13, v3

    .line 423
    goto :goto_4

    .line 424
    :cond_a
    move v13, v4

    .line 425
    :goto_4
    if-eqz v13, :cond_f

    .line 426
    .line 427
    invoke-static {v10, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    instance-of v8, v10, Luj/Y;

    .line 431
    .line 432
    if-eqz v8, :cond_e

    .line 433
    .line 434
    check-cast v10, Luj/Y;

    .line 435
    .line 436
    invoke-interface {v10}, Luj/Y;->d()LEi/h;

    .line 437
    .line 438
    .line 439
    move-result-object v5

    .line 440
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    check-cast v5, LEi/e;

    .line 444
    .line 445
    invoke-static {v5}, Lkj/d;->h(LEi/k;)Ldj/d;

    .line 446
    .line 447
    .line 448
    move-result-object v5

    .line 449
    sget-object v6, LDi/c;->a:Ljava/lang/String;

    .line 450
    .line 451
    invoke-static {v5}, LDi/c;->f(Ldj/d;)Ldj/b;

    .line 452
    .line 453
    .line 454
    move-result-object v5

    .line 455
    if-eqz v5, :cond_f

    .line 456
    .line 457
    iget-boolean v6, v1, LWi/D;->g:Z

    .line 458
    .line 459
    if-nez v6, :cond_d

    .line 460
    .line 461
    sget-object v6, LDi/c;->n:Ljava/util/List;

    .line 462
    .line 463
    check-cast v6, Ljava/lang/Iterable;

    .line 464
    .line 465
    instance-of v8, v6, Ljava/util/Collection;

    .line 466
    .line 467
    if-eqz v8, :cond_b

    .line 468
    .line 469
    move-object v8, v6

    .line 470
    check-cast v8, Ljava/util/Collection;

    .line 471
    .line 472
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 473
    .line 474
    .line 475
    move-result v8

    .line 476
    if-eqz v8, :cond_b

    .line 477
    .line 478
    goto :goto_5

    .line 479
    :cond_b
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 480
    .line 481
    .line 482
    move-result-object v6

    .line 483
    :cond_c
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 484
    .line 485
    .line 486
    move-result v8

    .line 487
    if-eqz v8, :cond_d

    .line 488
    .line 489
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v8

    .line 493
    check-cast v8, LDi/c$a;

    .line 494
    .line 495
    iget-object v8, v8, LDi/c$a;->a:Ldj/b;

    .line 496
    .line 497
    invoke-virtual {v8, v5}, Ldj/b;->equals(Ljava/lang/Object;)Z

    .line 498
    .line 499
    .line 500
    move-result v8

    .line 501
    if-eqz v8, :cond_c

    .line 502
    .line 503
    goto :goto_6

    .line 504
    :cond_d
    :goto_5
    invoke-static {v5}, Llj/b;->e(Ldj/b;)Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v5

    .line 508
    new-instance v11, LWi/q$b;

    .line 509
    .line 510
    invoke-direct {v11, v5}, LWi/q$b;-><init>(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    goto :goto_6

    .line 514
    :cond_e
    new-instance v0, Ljava/lang/StringBuilder;

    .line 515
    .line 516
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 520
    .line 521
    .line 522
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 523
    .line 524
    .line 525
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 530
    .line 531
    invoke-static {v2, v1, v0}, LJ3/c;->c(Lkotlin/jvm/internal/H;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 536
    .line 537
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v0

    .line 541
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    throw v1

    .line 545
    :cond_f
    :goto_6
    if-eqz v11, :cond_11

    .line 546
    .line 547
    iget-boolean v3, v1, LWi/D;->a:Z

    .line 548
    .line 549
    if-eqz v3, :cond_10

    .line 550
    .line 551
    instance-of v3, v11, LWi/q$c;

    .line 552
    .line 553
    if-eqz v3, :cond_10

    .line 554
    .line 555
    move-object v3, v11

    .line 556
    check-cast v3, LWi/q$c;

    .line 557
    .line 558
    iget-object v3, v3, LWi/q$c;->i:Llj/c;

    .line 559
    .line 560
    if-eqz v3, :cond_10

    .line 561
    .line 562
    invoke-virtual {v3}, Llj/c;->q()Ldj/c;

    .line 563
    .line 564
    .line 565
    move-result-object v3

    .line 566
    invoke-static {v3}, Llj/b;->b(Ldj/c;)Llj/b;

    .line 567
    .line 568
    .line 569
    move-result-object v3

    .line 570
    invoke-virtual {v3}, Llj/b;->d()Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object v3

    .line 574
    invoke-static {v3, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 575
    .line 576
    .line 577
    new-instance v11, LWi/q$b;

    .line 578
    .line 579
    invoke-direct {v11, v3}, LWi/q$b;-><init>(Ljava/lang/String;)V

    .line 580
    .line 581
    .line 582
    :cond_10
    invoke-interface {v2, v0, v11, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 583
    .line 584
    .line 585
    return-object v11

    .line 586
    :cond_11
    invoke-virtual {v0}, Luj/z;->n0()Luj/Y;

    .line 587
    .line 588
    .line 589
    move-result-object v5

    .line 590
    instance-of v6, v5, Luj/y;

    .line 591
    .line 592
    if-eqz v6, :cond_13

    .line 593
    .line 594
    check-cast v5, Luj/y;

    .line 595
    .line 596
    iget-object v0, v5, Luj/y;->a:Luj/z;

    .line 597
    .line 598
    if-eqz v0, :cond_12

    .line 599
    .line 600
    invoke-static {v0}, LD1/c;->v(Luj/z;)Luj/o0;

    .line 601
    .line 602
    .line 603
    move-result-object v0

    .line 604
    invoke-static {v0, v1, v2}, LBd/c;->m(Luj/z;LWi/D;Loi/q;)Ljava/lang/Object;

    .line 605
    .line 606
    .line 607
    move-result-object v0

    .line 608
    return-object v0

    .line 609
    :cond_12
    iget-object v1, v5, Luj/y;->b:Ljava/util/LinkedHashSet;

    .line 610
    .line 611
    const-string v0, "types"

    .line 612
    .line 613
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 614
    .line 615
    .line 616
    new-instance v0, Ljava/lang/AssertionError;

    .line 617
    .line 618
    new-instance v7, Ljava/lang/StringBuilder;

    .line 619
    .line 620
    const-string v2, "There should be no intersection type in existing descriptors, but found: "

    .line 621
    .line 622
    invoke-direct {v7, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 623
    .line 624
    .line 625
    const/4 v3, 0x0

    .line 626
    const/16 v6, 0x3f

    .line 627
    .line 628
    const/4 v2, 0x0

    .line 629
    const/4 v4, 0x0

    .line 630
    const/4 v5, 0x0

    .line 631
    invoke-static/range {v1 .. v6}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 632
    .line 633
    .line 634
    move-result-object v1

    .line 635
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 636
    .line 637
    .line 638
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v1

    .line 642
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 643
    .line 644
    .line 645
    throw v0

    .line 646
    :cond_13
    invoke-interface {v5}, Luj/Y;->d()LEi/h;

    .line 647
    .line 648
    .line 649
    move-result-object v5

    .line 650
    if-eqz v5, :cond_23

    .line 651
    .line 652
    invoke-static {v5}, Lwj/l;->f(LEi/k;)Z

    .line 653
    .line 654
    .line 655
    move-result v6

    .line 656
    if-eqz v6, :cond_14

    .line 657
    .line 658
    new-instance v0, LWi/q$b;

    .line 659
    .line 660
    const-string v1, "error/NonExistentClass"

    .line 661
    .line 662
    invoke-direct {v0, v1}, LWi/q$b;-><init>(Ljava/lang/String;)V

    .line 663
    .line 664
    .line 665
    check-cast v5, LEi/e;

    .line 666
    .line 667
    return-object v0

    .line 668
    :cond_14
    instance-of v6, v5, LEi/e;

    .line 669
    .line 670
    iget-boolean v8, v1, LWi/D;->c:Z

    .line 671
    .line 672
    if-eqz v6, :cond_1b

    .line 673
    .line 674
    invoke-static {v0}, LBi/m;->z(Luj/z;)Z

    .line 675
    .line 676
    .line 677
    move-result v10

    .line 678
    if-eqz v10, :cond_1b

    .line 679
    .line 680
    invoke-virtual {v0}, Luj/z;->y()Ljava/util/List;

    .line 681
    .line 682
    .line 683
    move-result-object v5

    .line 684
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 685
    .line 686
    .line 687
    move-result v5

    .line 688
    if-ne v5, v3, :cond_1a

    .line 689
    .line 690
    invoke-virtual {v0}, Luj/z;->y()Ljava/util/List;

    .line 691
    .line 692
    .line 693
    move-result-object v0

    .line 694
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 695
    .line 696
    .line 697
    move-result-object v0

    .line 698
    check-cast v0, Luj/d0;

    .line 699
    .line 700
    invoke-interface {v0}, Luj/d0;->getType()Luj/z;

    .line 701
    .line 702
    .line 703
    move-result-object v4

    .line 704
    invoke-static {v4, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 705
    .line 706
    .line 707
    invoke-interface {v0}, Luj/d0;->c()Luj/p0;

    .line 708
    .line 709
    .line 710
    move-result-object v5

    .line 711
    sget-object v6, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 712
    .line 713
    if-ne v5, v6, :cond_15

    .line 714
    .line 715
    new-instance v0, LWi/q$b;

    .line 716
    .line 717
    const-string v1, "java/lang/Object"

    .line 718
    .line 719
    invoke-direct {v0, v1}, LWi/q$b;-><init>(Ljava/lang/String;)V

    .line 720
    .line 721
    .line 722
    goto :goto_8

    .line 723
    :cond_15
    invoke-interface {v0}, Luj/d0;->c()Luj/p0;

    .line 724
    .line 725
    .line 726
    move-result-object v0

    .line 727
    const-string v5, "getProjectionKind(...)"

    .line 728
    .line 729
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 730
    .line 731
    .line 732
    if-eqz v8, :cond_16

    .line 733
    .line 734
    goto :goto_7

    .line 735
    :cond_16
    sget-object v5, LWi/D$a;->a:[I

    .line 736
    .line 737
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 738
    .line 739
    .line 740
    move-result v0

    .line 741
    aget v0, v5, v0

    .line 742
    .line 743
    if-eq v0, v3, :cond_18

    .line 744
    .line 745
    const/4 v3, 0x2

    .line 746
    if-eq v0, v3, :cond_17

    .line 747
    .line 748
    iget-object v0, v1, LWi/D;->f:LWi/D;

    .line 749
    .line 750
    if-nez v0, :cond_19

    .line 751
    .line 752
    goto :goto_7

    .line 753
    :cond_17
    iget-object v0, v1, LWi/D;->i:LWi/D;

    .line 754
    .line 755
    if-nez v0, :cond_19

    .line 756
    .line 757
    goto :goto_7

    .line 758
    :cond_18
    iget-object v0, v1, LWi/D;->h:LWi/D;

    .line 759
    .line 760
    if-nez v0, :cond_19

    .line 761
    .line 762
    :goto_7
    move-object v0, v1

    .line 763
    :cond_19
    invoke-static {v4, v0, v2}, LBd/c;->m(Luj/z;LWi/D;Loi/q;)Ljava/lang/Object;

    .line 764
    .line 765
    .line 766
    move-result-object v0

    .line 767
    :goto_8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 768
    .line 769
    invoke-direct {v1, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 770
    .line 771
    .line 772
    check-cast v0, LWi/q;

    .line 773
    .line 774
    invoke-static {v0}, LWi/r;->b(LWi/q;)Ljava/lang/String;

    .line 775
    .line 776
    .line 777
    move-result-object v0

    .line 778
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 779
    .line 780
    .line 781
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 782
    .line 783
    .line 784
    move-result-object v0

    .line 785
    invoke-static {v0}, LWi/r;->a(Ljava/lang/String;)LWi/q;

    .line 786
    .line 787
    .line 788
    move-result-object v0

    .line 789
    return-object v0

    .line 790
    :cond_1a
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 791
    .line 792
    const-string v1, "arrays must have one type argument"

    .line 793
    .line 794
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 795
    .line 796
    .line 797
    throw v0

    .line 798
    :cond_1b
    if-eqz v6, :cond_1f

    .line 799
    .line 800
    invoke-static {v5}, Lgj/j;->b(LEi/k;)Z

    .line 801
    .line 802
    .line 803
    move-result v3

    .line 804
    if-eqz v3, :cond_1c

    .line 805
    .line 806
    iget-boolean v3, v1, LWi/D;->b:Z

    .line 807
    .line 808
    if-nez v3, :cond_1c

    .line 809
    .line 810
    new-instance v3, Ljava/util/HashSet;

    .line 811
    .line 812
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 813
    .line 814
    .line 815
    invoke-static {v0, v3}, Lcom/apple/android/music/library3/Q0;->l(Lxj/f;Ljava/util/HashSet;)Lxj/f;

    .line 816
    .line 817
    .line 818
    move-result-object v3

    .line 819
    check-cast v3, Luj/z;

    .line 820
    .line 821
    if-eqz v3, :cond_1c

    .line 822
    .line 823
    new-instance v10, LWi/D;

    .line 824
    .line 825
    iget-object v0, v1, LWi/D;->h:LWi/D;

    .line 826
    .line 827
    const/16 v20, 0x200

    .line 828
    .line 829
    iget-boolean v11, v1, LWi/D;->a:Z

    .line 830
    .line 831
    const/4 v12, 0x1

    .line 832
    iget-boolean v13, v1, LWi/D;->c:Z

    .line 833
    .line 834
    iget-boolean v14, v1, LWi/D;->d:Z

    .line 835
    .line 836
    iget-boolean v15, v1, LWi/D;->e:Z

    .line 837
    .line 838
    iget-object v4, v1, LWi/D;->f:LWi/D;

    .line 839
    .line 840
    iget-boolean v5, v1, LWi/D;->g:Z

    .line 841
    .line 842
    iget-object v1, v1, LWi/D;->i:LWi/D;

    .line 843
    .line 844
    move-object/from16 v18, v0

    .line 845
    .line 846
    move-object/from16 v19, v1

    .line 847
    .line 848
    move-object/from16 v16, v4

    .line 849
    .line 850
    move/from16 v17, v5

    .line 851
    .line 852
    invoke-direct/range {v10 .. v20}, LWi/D;-><init>(ZZZZZLWi/D;ZLWi/D;LWi/D;I)V

    .line 853
    .line 854
    .line 855
    invoke-static {v3, v10, v2}, LBd/c;->m(Luj/z;LWi/D;Loi/q;)Ljava/lang/Object;

    .line 856
    .line 857
    .line 858
    move-result-object v0

    .line 859
    return-object v0

    .line 860
    :cond_1c
    if-eqz v8, :cond_1d

    .line 861
    .line 862
    move-object v3, v5

    .line 863
    check-cast v3, LEi/e;

    .line 864
    .line 865
    sget-object v4, LBi/m;->e:Ldj/f;

    .line 866
    .line 867
    sget-object v4, LBi/s$a;->Q:Ldj/d;

    .line 868
    .line 869
    invoke-static {v3, v4}, LBi/m;->b(LEi/e;Ldj/d;)Z

    .line 870
    .line 871
    .line 872
    move-result v3

    .line 873
    if-eqz v3, :cond_1d

    .line 874
    .line 875
    new-instance v3, LWi/q$b;

    .line 876
    .line 877
    const-string v4, "java/lang/Class"

    .line 878
    .line 879
    invoke-direct {v3, v4}, LWi/q$b;-><init>(Ljava/lang/String;)V

    .line 880
    .line 881
    .line 882
    goto :goto_9

    .line 883
    :cond_1d
    check-cast v5, LEi/e;

    .line 884
    .line 885
    invoke-interface {v5}, LEi/e;->a()LEi/e;

    .line 886
    .line 887
    .line 888
    move-result-object v3

    .line 889
    const-string v4, "getOriginal(...)"

    .line 890
    .line 891
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 892
    .line 893
    .line 894
    invoke-interface {v5}, LEi/e;->getKind()LEi/f;

    .line 895
    .line 896
    .line 897
    move-result-object v3

    .line 898
    sget-object v6, LEi/f;->ENUM_ENTRY:LEi/f;

    .line 899
    .line 900
    if-ne v3, v6, :cond_1e

    .line 901
    .line 902
    invoke-interface {v5}, LEi/k;->d()LEi/k;

    .line 903
    .line 904
    .line 905
    move-result-object v3

    .line 906
    invoke-static {v3, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 907
    .line 908
    .line 909
    move-object v5, v3

    .line 910
    check-cast v5, LEi/e;

    .line 911
    .line 912
    :cond_1e
    invoke-interface {v5}, LEi/e;->a()LEi/e;

    .line 913
    .line 914
    .line 915
    move-result-object v3

    .line 916
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 917
    .line 918
    .line 919
    invoke-static {v3, v9}, LBd/c;->h(LEi/e;LWi/C;)Ljava/lang/String;

    .line 920
    .line 921
    .line 922
    move-result-object v3

    .line 923
    const-string v4, "internalName"

    .line 924
    .line 925
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 926
    .line 927
    .line 928
    new-instance v4, LWi/q$b;

    .line 929
    .line 930
    invoke-direct {v4, v3}, LWi/q$b;-><init>(Ljava/lang/String;)V

    .line 931
    .line 932
    .line 933
    move-object v3, v4

    .line 934
    :goto_9
    invoke-interface {v2, v0, v3, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 935
    .line 936
    .line 937
    return-object v3

    .line 938
    :cond_1f
    instance-of v3, v5, LEi/g0;

    .line 939
    .line 940
    if-eqz v3, :cond_21

    .line 941
    .line 942
    check-cast v5, LEi/g0;

    .line 943
    .line 944
    invoke-static {v5}, LD1/c;->n(LEi/g0;)Luj/z;

    .line 945
    .line 946
    .line 947
    move-result-object v2

    .line 948
    invoke-virtual {v0}, Luj/z;->I0()Z

    .line 949
    .line 950
    .line 951
    move-result v0

    .line 952
    if-eqz v0, :cond_20

    .line 953
    .line 954
    invoke-static {v2}, LD1/c;->t(Luj/z;)Luj/o0;

    .line 955
    .line 956
    .line 957
    move-result-object v2

    .line 958
    :cond_20
    sget-object v0, LDj/c;->a:LDj/c;

    .line 959
    .line 960
    invoke-static {v2, v1, v0}, LBd/c;->m(Luj/z;LWi/D;Loi/q;)Ljava/lang/Object;

    .line 961
    .line 962
    .line 963
    move-result-object v0

    .line 964
    return-object v0

    .line 965
    :cond_21
    instance-of v3, v5, LEi/f0;

    .line 966
    .line 967
    if-eqz v3, :cond_22

    .line 968
    .line 969
    iget-boolean v3, v1, LWi/D;->j:Z

    .line 970
    .line 971
    if-eqz v3, :cond_22

    .line 972
    .line 973
    check-cast v5, LEi/f0;

    .line 974
    .line 975
    invoke-interface {v5}, LEi/f0;->H()Luj/H;

    .line 976
    .line 977
    .line 978
    move-result-object v0

    .line 979
    invoke-static {v0, v1, v2}, LBd/c;->m(Luj/z;LWi/D;Loi/q;)Ljava/lang/Object;

    .line 980
    .line 981
    .line 982
    move-result-object v0

    .line 983
    return-object v0

    .line 984
    :cond_22
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    .line 985
    .line 986
    new-instance v2, Ljava/lang/StringBuilder;

    .line 987
    .line 988
    const-string v3, "Unknown type "

    .line 989
    .line 990
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 991
    .line 992
    .line 993
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 994
    .line 995
    .line 996
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 997
    .line 998
    .line 999
    move-result-object v0

    .line 1000
    invoke-direct {v1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 1001
    .line 1002
    .line 1003
    throw v1

    .line 1004
    :cond_23
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    .line 1005
    .line 1006
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1007
    .line 1008
    const-string v3, "no descriptor for type constructor of "

    .line 1009
    .line 1010
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1011
    .line 1012
    .line 1013
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1014
    .line 1015
    .line 1016
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v0

    .line 1020
    invoke-direct {v1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 1021
    .line 1022
    .line 1023
    throw v1

    .line 1024
    :cond_24
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1025
    .line 1026
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1027
    .line 1028
    .line 1029
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1030
    .line 1031
    .line 1032
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1033
    .line 1034
    .line 1035
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1036
    .line 1037
    .line 1038
    move-result-object v1

    .line 1039
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 1040
    .line 1041
    invoke-static {v2, v1, v0}, LJ3/c;->c(Lkotlin/jvm/internal/H;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v0

    .line 1045
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1046
    .line 1047
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v0

    .line 1051
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1052
    .line 1053
    .line 1054
    throw v1

    .line 1055
    :cond_25
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1056
    .line 1057
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1058
    .line 1059
    .line 1060
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1064
    .line 1065
    .line 1066
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v1

    .line 1070
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 1071
    .line 1072
    invoke-static {v2, v1, v0}, LJ3/c;->c(Lkotlin/jvm/internal/H;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v0

    .line 1076
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1077
    .line 1078
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v0

    .line 1082
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1083
    .line 1084
    .line 1085
    throw v1

    .line 1086
    :cond_26
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1087
    .line 1088
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1089
    .line 1090
    .line 1091
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1092
    .line 1093
    .line 1094
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1095
    .line 1096
    .line 1097
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v1

    .line 1101
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 1102
    .line 1103
    invoke-static {v2, v1, v0}, LJ3/c;->c(Lkotlin/jvm/internal/H;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v0

    .line 1107
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1108
    .line 1109
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1110
    .line 1111
    .line 1112
    move-result-object v0

    .line 1113
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1114
    .line 1115
    .line 1116
    throw v1

    .line 1117
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static n(I)I
    .locals 4

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/32 v2, -0x3361d2af

    .line 3
    .line 4
    .line 5
    mul-long/2addr v0, v2

    .line 6
    long-to-int p0, v0

    .line 7
    const/16 v0, 0xf

    .line 8
    .line 9
    invoke-static {p0, v0}, Ljava/lang/Integer;->rotateLeft(II)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    int-to-long v0, p0

    .line 14
    const-wide/32 v2, 0x1b873593

    .line 15
    .line 16
    .line 17
    mul-long/2addr v0, v2

    .line 18
    long-to-int p0, v0

    .line 19
    return p0
.end method

.method public static o(Ljava/lang/Object;)I
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    :goto_0
    invoke-static {p0}, LBd/c;->n(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, LBd/c;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->Z()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/t5;->b:Lcom/google/android/gms/internal/measurement/t5;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t5;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/google/android/gms/internal/measurement/w5;

    .line 30
    .line 31
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/w5;->e()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method
