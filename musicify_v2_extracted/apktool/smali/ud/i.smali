.class public final Lud/i;
.super Lud/q;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lud/i$a;
    }
.end annotation


# instance fields
.field public final d:Lqd/f;


# direct methods
.method public constructor <init>(Lod/a;Lqd/f;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lud/q;-><init>(Lod/a;)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    :cond_0
    iput-object p2, p0, Lud/i;->d:Lqd/f;

    .line 8
    .line 9
    return-void
.end method

.method public static f(Ljava/lang/reflect/Method;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->isSynthetic()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->isBridge()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    array-length p0, p0

    .line 29
    const/4 v0, 0x2

    .line 30
    if-gt p0, v0, :cond_1

    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 35
    return p0
.end method


# virtual methods
.method public final e(Lud/D;Ljava/lang/Class;Ljava/util/LinkedHashMap;Ljava/lang/Class;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lud/q;->a:Lod/a;

    .line 3
    .line 4
    if-eqz p4, :cond_6

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    goto :goto_4

    .line 9
    :cond_0
    sget-object v2, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 10
    .line 11
    if-eqz p4, :cond_2

    .line 12
    .line 13
    if-eq p4, p2, :cond_2

    .line 14
    .line 15
    const-class v2, Ljava/lang/Object;

    .line 16
    .line 17
    if-ne p4, v2, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    .line 21
    .line 22
    const/16 v3, 0x8

    .line 23
    .line 24
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-static {p4, p2, v2}, LBd/g;->a(Ljava/lang/Class;Ljava/lang/Class;Ljava/util/ArrayList;)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    :goto_0
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 32
    .line 33
    :goto_1
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object p4

    .line 37
    :cond_3
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_6

    .line 42
    .line 43
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Ljava/lang/Class;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    array-length v3, v2

    .line 54
    move v4, v0

    .line 55
    :goto_2
    if-ge v4, v3, :cond_3

    .line 56
    .line 57
    aget-object v5, v2, v4

    .line 58
    .line 59
    invoke-static {v5}, Lud/i;->f(Ljava/lang/reflect/Method;)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-nez v6, :cond_4

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    new-instance v6, Lud/t;

    .line 67
    .line 68
    invoke-direct {v6, v5}, Lud/t;-><init>(Ljava/lang/reflect/Method;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p3, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    check-cast v7, Lud/i$a;

    .line 76
    .line 77
    invoke-virtual {v5}, Ljava/lang/reflect/Method;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    if-nez v7, :cond_5

    .line 82
    .line 83
    new-instance v7, Lud/i$a;

    .line 84
    .line 85
    const/4 v8, 0x0

    .line 86
    invoke-virtual {p0, v5}, Lud/q;->b([Ljava/lang/annotation/Annotation;)Lud/m;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-direct {v7, p1, v8, v5}, Lud/i$a;-><init>(Lud/D;Ljava/lang/reflect/Method;Lud/m;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {p3, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_5
    iget-object v6, v7, Lud/i$a;->c:Lud/m;

    .line 98
    .line 99
    invoke-virtual {p0, v6, v5}, Lud/q;->c(Lud/m;[Ljava/lang/annotation/Annotation;)Lud/m;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    iput-object v5, v7, Lud/i$a;->c:Lud/m;

    .line 104
    .line 105
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_6
    :goto_4
    if-nez p2, :cond_7

    .line 109
    .line 110
    goto :goto_8

    .line 111
    :cond_7
    invoke-static {p2}, LBd/g;->h(Ljava/lang/Class;)[Ljava/lang/reflect/Method;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    array-length p4, p2

    .line 116
    :goto_5
    if-ge v0, p4, :cond_e

    .line 117
    .line 118
    aget-object v2, p2, v0

    .line 119
    .line 120
    invoke-static {v2}, Lud/i;->f(Ljava/lang/reflect/Method;)Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-nez v3, :cond_8

    .line 125
    .line 126
    goto :goto_7

    .line 127
    :cond_8
    new-instance v3, Lud/t;

    .line 128
    .line 129
    invoke-direct {v3, v2}, Lud/t;-><init>(Ljava/lang/reflect/Method;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p3, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    check-cast v4, Lud/i$a;

    .line 137
    .line 138
    if-nez v4, :cond_a

    .line 139
    .line 140
    if-nez v1, :cond_9

    .line 141
    .line 142
    sget-object v4, Lud/m$a;->b:Lud/m$a;

    .line 143
    .line 144
    goto :goto_6

    .line 145
    :cond_9
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    invoke-virtual {p0, v4}, Lud/q;->b([Ljava/lang/annotation/Annotation;)Lud/m;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    :goto_6
    new-instance v5, Lud/i$a;

    .line 154
    .line 155
    invoke-direct {v5, p1, v2, v4}, Lud/i$a;-><init>(Lud/D;Ljava/lang/reflect/Method;Lud/m;)V

    .line 156
    .line 157
    .line 158
    invoke-interface {p3, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    goto :goto_7

    .line 162
    :cond_a
    if-eqz v1, :cond_b

    .line 163
    .line 164
    iget-object v3, v4, Lud/i$a;->c:Lud/m;

    .line 165
    .line 166
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    invoke-virtual {p0, v3, v5}, Lud/q;->c(Lud/m;[Ljava/lang/annotation/Annotation;)Lud/m;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    iput-object v3, v4, Lud/i$a;->c:Lud/m;

    .line 175
    .line 176
    :cond_b
    iget-object v3, v4, Lud/i$a;->b:Ljava/lang/reflect/Method;

    .line 177
    .line 178
    if-nez v3, :cond_c

    .line 179
    .line 180
    iput-object v2, v4, Lud/i$a;->b:Ljava/lang/reflect/Method;

    .line 181
    .line 182
    goto :goto_7

    .line 183
    :cond_c
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    invoke-static {v3}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    if-eqz v3, :cond_d

    .line 192
    .line 193
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    invoke-static {v3}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    if-nez v3, :cond_d

    .line 202
    .line 203
    iput-object v2, v4, Lud/i$a;->b:Ljava/lang/reflect/Method;

    .line 204
    .line 205
    iput-object p1, v4, Lud/i$a;->a:Lud/D;

    .line 206
    .line 207
    :cond_d
    :goto_7
    add-int/lit8 v0, v0, 0x1

    .line 208
    .line 209
    goto :goto_5

    .line 210
    :cond_e
    :goto_8
    return-void
.end method
