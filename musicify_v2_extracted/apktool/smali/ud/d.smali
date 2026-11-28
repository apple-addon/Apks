.class public final Lud/d;
.super Lud/q;
.source "MusicApp"


# instance fields
.field public final d:Lud/a;

.field public e:Lud/c;


# direct methods
.method public constructor <init>(Lod/a;Lud/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lud/q;-><init>(Lod/a;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lud/d;->d:Lud/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final e(LBd/g$a;LBd/g$a;)LL4/h;
    .locals 0

    .line 1
    iget-object p1, p1, LBd/g$a;->a:Ljava/lang/reflect/Constructor;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/reflect/Constructor;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lud/q;->b([Ljava/lang/annotation/Annotation;)Lud/m;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    iget-object p2, p2, LBd/g$a;->a:Ljava/lang/reflect/Constructor;

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/reflect/Constructor;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p0, p1, p2}, Lud/q;->a(Lud/m;[Ljava/lang/annotation/Annotation;)Lud/m;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :cond_0
    invoke-virtual {p1}, Lud/m;->b()LL4/h;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public final f([[Ljava/lang/annotation/Annotation;[[Ljava/lang/annotation/Annotation;)[LL4/h;
    .locals 5

    .line 1
    array-length v0, p1

    .line 2
    new-array v1, v0, [LL4/h;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v0, :cond_1

    .line 6
    .line 7
    sget-object v3, Lud/m$a;->b:Lud/m$a;

    .line 8
    .line 9
    aget-object v4, p1, v2

    .line 10
    .line 11
    invoke-virtual {p0, v3, v4}, Lud/q;->a(Lud/m;[Ljava/lang/annotation/Annotation;)Lud/m;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    aget-object v4, p2, v2

    .line 18
    .line 19
    invoke-virtual {p0, v3, v4}, Lud/q;->a(Lud/m;[Ljava/lang/annotation/Annotation;)Lud/m;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    :cond_0
    invoke-virtual {v3}, Lud/m;->b()LL4/h;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    aput-object v3, v1, v2

    .line 28
    .line 29
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-object v1
.end method

.method public final g(LBd/g$a;LBd/g$a;)Lud/c;
    .locals 4

    .line 1
    iget-object v0, p0, Lud/d;->d:Lud/a;

    .line 2
    .line 3
    iget-object v1, p1, LBd/g$a;->a:Ljava/lang/reflect/Constructor;

    .line 4
    .line 5
    iget-object v2, p0, Lud/q;->a:Lod/a;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    new-instance p0, Lud/c;

    .line 10
    .line 11
    new-instance p1, LL4/h;

    .line 12
    .line 13
    invoke-direct {p1}, LL4/h;-><init>()V

    .line 14
    .line 15
    .line 16
    sget-object p2, Lud/q;->b:[LL4/h;

    .line 17
    .line 18
    invoke-direct {p0, v0, v1, p1, p2}, Lud/c;-><init>(Lud/D;Ljava/lang/reflect/Constructor;LL4/h;[LL4/h;)V

    .line 19
    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    new-instance v2, Lud/c;

    .line 23
    .line 24
    invoke-virtual {p0, p1, p2}, Lud/d;->e(LBd/g$a;LBd/g$a;)LL4/h;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v1}, Ljava/lang/reflect/Constructor;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-nez p2, :cond_1

    .line 33
    .line 34
    const/4 p2, 0x0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object p2, p2, LBd/g$a;->a:Ljava/lang/reflect/Constructor;

    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/lang/reflect/Constructor;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    :goto_0
    invoke-virtual {p0, v3, p2}, Lud/d;->f([[Ljava/lang/annotation/Annotation;[[Ljava/lang/annotation/Annotation;)[LL4/h;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-direct {v2, v0, v1, p1, p0}, Lud/c;-><init>(Lud/D;Ljava/lang/reflect/Constructor;LL4/h;[LL4/h;)V

    .line 47
    .line 48
    .line 49
    return-object v2
.end method

.method public final h(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)Lud/h;
    .locals 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v0, v0

    .line 6
    iget-object v1, p0, Lud/d;->d:Lud/a;

    .line 7
    .line 8
    sget-object v2, Lud/q;->b:[LL4/h;

    .line 9
    .line 10
    iget-object v3, p0, Lud/q;->a:Lod/a;

    .line 11
    .line 12
    if-nez v3, :cond_2

    .line 13
    .line 14
    new-instance p0, Lud/h;

    .line 15
    .line 16
    new-instance p2, LL4/h;

    .line 17
    .line 18
    invoke-direct {p2}, LL4/h;-><init>()V

    .line 19
    .line 20
    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    new-array v2, v0, [LL4/h;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    :goto_0
    if-ge v3, v0, :cond_1

    .line 28
    .line 29
    new-instance v4, LL4/h;

    .line 30
    .line 31
    invoke-direct {v4}, LL4/h;-><init>()V

    .line 32
    .line 33
    .line 34
    aput-object v4, v2, v3

    .line 35
    .line 36
    add-int/lit8 v3, v3, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    :goto_1
    invoke-direct {p0, v1, p1, p2, v2}, Lud/h;-><init>(Lud/D;Ljava/lang/reflect/Method;LL4/h;[LL4/h;)V

    .line 40
    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_2
    if-nez v0, :cond_4

    .line 44
    .line 45
    new-instance v0, Lud/h;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {p0, v3}, Lud/q;->b([Ljava/lang/annotation/Annotation;)Lud/m;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    if-eqz p2, :cond_3

    .line 56
    .line 57
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p0, v3, p2}, Lud/q;->a(Lud/m;[Ljava/lang/annotation/Annotation;)Lud/m;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    :cond_3
    invoke-virtual {v3}, Lud/m;->b()LL4/h;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-direct {v0, v1, p1, p0, v2}, Lud/h;-><init>(Lud/D;Ljava/lang/reflect/Method;LL4/h;[LL4/h;)V

    .line 70
    .line 71
    .line 72
    return-object v0

    .line 73
    :cond_4
    new-instance v0, Lud/h;

    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {p0, v2}, Lud/q;->b([Ljava/lang/annotation/Annotation;)Lud/m;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    if-eqz p2, :cond_5

    .line 84
    .line 85
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {p0, v2, v3}, Lud/q;->a(Lud/m;[Ljava/lang/annotation/Annotation;)Lud/m;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    :cond_5
    invoke-virtual {v2}, Lud/m;->b()LL4/h;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    if-nez p2, :cond_6

    .line 102
    .line 103
    const/4 p2, 0x0

    .line 104
    goto :goto_2

    .line 105
    :cond_6
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    :goto_2
    invoke-virtual {p0, v3, p2}, Lud/d;->f([[Ljava/lang/annotation/Annotation;[[Ljava/lang/annotation/Annotation;)[LL4/h;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-direct {v0, v1, p1, v2, p0}, Lud/h;-><init>(Lud/D;Ljava/lang/reflect/Method;LL4/h;[LL4/h;)V

    .line 114
    .line 115
    .line 116
    return-object v0
.end method

.method public final i(LBd/g$a;LBd/g$a;)Lud/c;
    .locals 9

    .line 1
    iget v0, p1, LBd/g$a;->c:I

    .line 2
    .line 3
    iget-object v1, p1, LBd/g$a;->a:Ljava/lang/reflect/Constructor;

    .line 4
    .line 5
    if-gez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    array-length v0, v0

    .line 12
    iput v0, p1, LBd/g$a;->c:I

    .line 13
    .line 14
    :cond_0
    iget-object v2, p0, Lud/d;->d:Lud/a;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    sget-object v4, Lud/q;->b:[LL4/h;

    .line 18
    .line 19
    iget-object v5, p0, Lud/q;->a:Lod/a;

    .line 20
    .line 21
    if-nez v5, :cond_3

    .line 22
    .line 23
    new-instance p0, Lud/c;

    .line 24
    .line 25
    new-instance p1, LL4/h;

    .line 26
    .line 27
    invoke-direct {p1}, LL4/h;-><init>()V

    .line 28
    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    new-array v4, v0, [LL4/h;

    .line 34
    .line 35
    :goto_0
    if-ge v3, v0, :cond_2

    .line 36
    .line 37
    new-instance p2, LL4/h;

    .line 38
    .line 39
    invoke-direct {p2}, LL4/h;-><init>()V

    .line 40
    .line 41
    .line 42
    aput-object p2, v4, v3

    .line 43
    .line 44
    add-int/lit8 v3, v3, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    :goto_1
    invoke-direct {p0, v2, v1, p1, v4}, Lud/c;-><init>(Lud/D;Ljava/lang/reflect/Constructor;LL4/h;[LL4/h;)V

    .line 48
    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_3
    if-nez v0, :cond_4

    .line 52
    .line 53
    new-instance v0, Lud/c;

    .line 54
    .line 55
    invoke-virtual {p0, p1, p2}, Lud/d;->e(LBd/g$a;LBd/g$a;)LL4/h;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-direct {v0, v2, v1, p0, v4}, Lud/c;-><init>(Lud/D;Ljava/lang/reflect/Constructor;LL4/h;[LL4/h;)V

    .line 60
    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_4
    iget-object v4, p1, LBd/g$a;->b:[[Ljava/lang/annotation/Annotation;

    .line 64
    .line 65
    if-nez v4, :cond_5

    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/reflect/Constructor;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    iput-object v4, p1, LBd/g$a;->b:[[Ljava/lang/annotation/Annotation;

    .line 72
    .line 73
    :cond_5
    array-length v5, v4

    .line 74
    const/4 v6, 0x0

    .line 75
    if-eq v0, v5, :cond_9

    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/reflect/Constructor;->getDeclaringClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    invoke-virtual {v5}, Ljava/lang/Class;->isEnum()Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_6

    .line 86
    .line 87
    array-length v7, v4

    .line 88
    const/4 v8, 0x2

    .line 89
    add-int/2addr v7, v8

    .line 90
    if-ne v0, v7, :cond_6

    .line 91
    .line 92
    array-length v5, v4

    .line 93
    add-int/2addr v5, v8

    .line 94
    new-array v5, v5, [[Ljava/lang/annotation/Annotation;

    .line 95
    .line 96
    array-length v7, v4

    .line 97
    invoke-static {v4, v3, v5, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v5, v6}, Lud/d;->f([[Ljava/lang/annotation/Annotation;[[Ljava/lang/annotation/Annotation;)[LL4/h;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    :goto_2
    move-object v4, v5

    .line 105
    goto :goto_3

    .line 106
    :cond_6
    invoke-virtual {v5}, Ljava/lang/Class;->isMemberClass()Z

    .line 107
    .line 108
    .line 109
    move-result v5

    .line 110
    if-eqz v5, :cond_7

    .line 111
    .line 112
    array-length v5, v4

    .line 113
    const/4 v7, 0x1

    .line 114
    add-int/2addr v5, v7

    .line 115
    if-ne v0, v5, :cond_7

    .line 116
    .line 117
    array-length v5, v4

    .line 118
    add-int/2addr v5, v7

    .line 119
    new-array v5, v5, [[Ljava/lang/annotation/Annotation;

    .line 120
    .line 121
    array-length v8, v4

    .line 122
    invoke-static {v4, v3, v5, v7, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 123
    .line 124
    .line 125
    sget-object v4, Lud/q;->c:[Ljava/lang/annotation/Annotation;

    .line 126
    .line 127
    aput-object v4, v5, v3

    .line 128
    .line 129
    invoke-virtual {p0, v5, v6}, Lud/d;->f([[Ljava/lang/annotation/Annotation;[[Ljava/lang/annotation/Annotation;)[LL4/h;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    goto :goto_2

    .line 134
    :cond_7
    :goto_3
    if-eqz v6, :cond_8

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 138
    .line 139
    invoke-virtual {v1}, Ljava/lang/reflect/Constructor;->getDeclaringClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    array-length v0, v4

    .line 152
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    filled-new-array {p1, p2, v0}, [Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    const-string p2, "Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations"

    .line 161
    .line 162
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    throw p0

    .line 170
    :cond_9
    if-nez p2, :cond_a

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_a
    iget-object v0, p2, LBd/g$a;->b:[[Ljava/lang/annotation/Annotation;

    .line 174
    .line 175
    if-nez v0, :cond_b

    .line 176
    .line 177
    iget-object v0, p2, LBd/g$a;->a:Ljava/lang/reflect/Constructor;

    .line 178
    .line 179
    invoke-virtual {v0}, Ljava/lang/reflect/Constructor;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    iput-object v0, p2, LBd/g$a;->b:[[Ljava/lang/annotation/Annotation;

    .line 184
    .line 185
    :cond_b
    move-object v6, v0

    .line 186
    :goto_4
    invoke-virtual {p0, v4, v6}, Lud/d;->f([[Ljava/lang/annotation/Annotation;[[Ljava/lang/annotation/Annotation;)[LL4/h;

    .line 187
    .line 188
    .line 189
    move-result-object v6

    .line 190
    :goto_5
    new-instance v0, Lud/c;

    .line 191
    .line 192
    invoke-virtual {p0, p1, p2}, Lud/d;->e(LBd/g$a;LBd/g$a;)LL4/h;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    invoke-direct {v0, v2, v1, p0, v6}, Lud/c;-><init>(Lud/D;Ljava/lang/reflect/Constructor;LL4/h;[LL4/h;)V

    .line 197
    .line 198
    .line 199
    return-object v0
.end method
