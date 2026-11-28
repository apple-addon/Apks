.class public final LRe/j4;
.super LRe/Y3;
.source "MusicApp"


# direct methods
.method public static A(ZZZ)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const-string p0, "Dynamic "

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    :cond_0
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const-string p0, "Sequence "

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    :cond_1
    if-eqz p2, :cond_2

    .line 21
    .line 22
    const-string p0, "Session-Scoped "

    .line 23
    .line 24
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static B(Ljava/util/BitSet;)Ljava/util/ArrayList;
    .locals 10

    .line 1
    invoke-virtual {p0}, Ljava/util/BitSet;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, 0x3f

    .line 6
    .line 7
    const/16 v1, 0x40

    .line 8
    .line 9
    div-int/2addr v0, v1

    .line 10
    new-instance v2, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    move v4, v3

    .line 17
    :goto_0
    if-ge v4, v0, :cond_2

    .line 18
    .line 19
    const-wide/16 v5, 0x0

    .line 20
    .line 21
    move v7, v3

    .line 22
    :goto_1
    if-ge v7, v1, :cond_1

    .line 23
    .line 24
    shl-int/lit8 v8, v4, 0x6

    .line 25
    .line 26
    add-int/2addr v8, v7

    .line 27
    invoke-virtual {p0}, Ljava/util/BitSet;->length()I

    .line 28
    .line 29
    .line 30
    move-result v9

    .line 31
    if-ge v8, v9, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0, v8}, Ljava/util/BitSet;->get(I)Z

    .line 34
    .line 35
    .line 36
    move-result v8

    .line 37
    if-eqz v8, :cond_0

    .line 38
    .line 39
    const-wide/16 v8, 0x1

    .line 40
    .line 41
    shl-long/2addr v8, v7

    .line 42
    or-long/2addr v5, v8

    .line 43
    :cond_0
    add-int/lit8 v7, v7, 0x1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    add-int/lit8 v4, v4, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    return-object v2
.end method

.method public static C(Landroid/os/Bundle;Z)Ljava/util/HashMap;
    .locals 10

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_8

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p0, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    instance-of v4, v3, [Landroid/os/Parcelable;

    .line 31
    .line 32
    if-nez v4, :cond_2

    .line 33
    .line 34
    instance-of v5, v3, Ljava/util/ArrayList;

    .line 35
    .line 36
    if-nez v5, :cond_2

    .line 37
    .line 38
    instance-of v5, v3, Landroid/os/Bundle;

    .line 39
    .line 40
    if-eqz v5, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    if-eqz v3, :cond_0

    .line 44
    .line 45
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    :goto_1
    if-eqz p1, :cond_0

    .line 50
    .line 51
    new-instance v5, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    if-eqz v4, :cond_4

    .line 58
    .line 59
    check-cast v3, [Landroid/os/Parcelable;

    .line 60
    .line 61
    array-length v4, v3

    .line 62
    move v7, v6

    .line 63
    :goto_2
    if-ge v7, v4, :cond_7

    .line 64
    .line 65
    aget-object v8, v3, v7

    .line 66
    .line 67
    instance-of v9, v8, Landroid/os/Bundle;

    .line 68
    .line 69
    if-eqz v9, :cond_3

    .line 70
    .line 71
    check-cast v8, Landroid/os/Bundle;

    .line 72
    .line 73
    invoke-static {v8, v6}, LRe/j4;->C(Landroid/os/Bundle;Z)Ljava/util/HashMap;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    instance-of v4, v3, Ljava/util/ArrayList;

    .line 84
    .line 85
    if-eqz v4, :cond_6

    .line 86
    .line 87
    check-cast v3, Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    move v7, v6

    .line 94
    :cond_5
    :goto_3
    if-ge v7, v4, :cond_7

    .line 95
    .line 96
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    add-int/lit8 v7, v7, 0x1

    .line 101
    .line 102
    instance-of v9, v8, Landroid/os/Bundle;

    .line 103
    .line 104
    if-eqz v9, :cond_5

    .line 105
    .line 106
    check-cast v8, Landroid/os/Bundle;

    .line 107
    .line 108
    invoke-static {v8, v6}, LRe/j4;->C(Landroid/os/Bundle;Z)Ljava/util/HashMap;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_6
    instance-of v4, v3, Landroid/os/Bundle;

    .line 117
    .line 118
    if-eqz v4, :cond_7

    .line 119
    .line 120
    check-cast v3, Landroid/os/Bundle;

    .line 121
    .line 122
    invoke-static {v3, v6}, LRe/j4;->C(Landroid/os/Bundle;Z)Ljava/util/HashMap;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    :cond_7
    invoke-virtual {v0, v2, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_8
    return-object v0
.end method

.method public static E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    add-int/lit8 p0, p0, 0x1

    .line 5
    .line 6
    invoke-static {p0, p3}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    const-string p0, ": "

    .line 13
    .line 14
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const/16 p0, 0xa

    .line 21
    .line 22
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static F(ILjava/lang/StringBuilder;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge v0, p0, :cond_0

    .line 3
    .line 4
    const-string v1, "  "

    .line 5
    .line 6
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void
.end method

.method public static G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri$Builder;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p3, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    if-nez p3, :cond_1

    .line 6
    .line 7
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 15
    .line 16
    .line 17
    :cond_1
    :goto_0
    return-void
.end method

.method public static H(Landroid/net/Uri$Builder;[Ljava/lang/String;Landroid/os/Bundle;Ljava/util/Set;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri$Builder;",
            "[",
            "Ljava/lang/String;",
            "Landroid/os/Bundle;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    array-length v2, p1

    .line 4
    if-ge v1, v2, :cond_1

    .line 5
    .line 6
    aget-object v2, p1, v1

    .line 7
    .line 8
    const-string v3, ","

    .line 9
    .line 10
    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    aget-object v3, v2, v0

    .line 15
    .line 16
    array-length v4, v2

    .line 17
    add-int/lit8 v4, v4, -0x1

    .line 18
    .line 19
    aget-object v2, v2, v4

    .line 20
    .line 21
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    invoke-static {p0, v2, v3, p3}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method

.method public static I(Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;Ljava/lang/Long;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/J1$a;->s()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-ge v1, v2, :cond_1

    .line 11
    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lcom/google/android/gms/internal/measurement/L1;

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v1, -0x1

    .line 33
    :goto_1
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    if-eqz p2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 43
    .line 44
    .line 45
    move-result-wide p1

    .line 46
    invoke-virtual {v0, p1, p2}, Lcom/google/android/gms/internal/measurement/L1$a;->m(J)V

    .line 47
    .line 48
    .line 49
    :cond_2
    if-ltz v1, :cond_3

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 52
    .line 53
    .line 54
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 55
    .line 56
    check-cast p0, Lcom/google/android/gms/internal/measurement/J1;

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Lcom/google/android/gms/internal/measurement/L1;

    .line 63
    .line 64
    invoke-static {p0, v1, p1}, Lcom/google/android/gms/internal/measurement/J1;->y(Lcom/google/android/gms/internal/measurement/J1;ILcom/google/android/gms/internal/measurement/L1;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_3
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/measurement/J1$a;->m(Lcom/google/android/gms/internal/measurement/L1$a;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public static N(Ljava/lang/StringBuilder;ILjava/lang/String;Lcom/google/android/gms/internal/measurement/l1;)V
    .locals 1

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {p1, p0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    const-string p2, " {\n"

    .line 11
    .line 12
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/l1;->z()Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/l1;->t()Lcom/google/android/gms/internal/measurement/l1$b;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const-string v0, "comparison_type"

    .line 30
    .line 31
    invoke-static {p1, p2, v0, p0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/l1;->B()Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-eqz p2, :cond_2

    .line 39
    .line 40
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/l1;->y()Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    const-string v0, "match_as_float"

    .line 49
    .line 50
    invoke-static {p1, p2, v0, p0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/l1;->A()Z

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    if-eqz p2, :cond_3

    .line 58
    .line 59
    const-string p2, "comparison_value"

    .line 60
    .line 61
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/l1;->v()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {p1, v0, p2, p0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 66
    .line 67
    .line 68
    :cond_3
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/l1;->D()Z

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    if-eqz p2, :cond_4

    .line 73
    .line 74
    const-string p2, "min_comparison_value"

    .line 75
    .line 76
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/l1;->x()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {p1, v0, p2, p0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 81
    .line 82
    .line 83
    :cond_4
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/l1;->C()Z

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    if-eqz p2, :cond_5

    .line 88
    .line 89
    const-string p2, "max_comparison_value"

    .line 90
    .line 91
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/l1;->w()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    invoke-static {p1, p3, p2, p0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 96
    .line 97
    .line 98
    :cond_5
    invoke-static {p1, p0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 99
    .line 100
    .line 101
    const-string p1, "}\n"

    .line 102
    .line 103
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method public static O(Ljava/lang/StringBuilder;Ljava/lang/String;Lcom/google/android/gms/internal/measurement/Q1;)V
    .locals 10

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/4 v0, 0x3

    .line 5
    invoke-static {v0, p0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p1, " {\n"

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/Q1;->w()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const/16 v1, 0xa

    .line 21
    .line 22
    const/4 v2, 0x4

    .line 23
    const-string v3, ", "

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    if-eqz p1, :cond_3

    .line 27
    .line 28
    invoke-static {v2, p0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 29
    .line 30
    .line 31
    const-string p1, "results: "

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/Q1;->J()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    move v5, v4

    .line 45
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_2

    .line 50
    .line 51
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    check-cast v6, Ljava/lang/Long;

    .line 56
    .line 57
    add-int/lit8 v7, v5, 0x1

    .line 58
    .line 59
    if-eqz v5, :cond_1

    .line 60
    .line 61
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    :cond_1
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    move v5, v7

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    :cond_3
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/Q1;->C()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_6

    .line 77
    .line 78
    invoke-static {v2, p0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 79
    .line 80
    .line 81
    const-string p1, "status: "

    .line 82
    .line 83
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/Q1;->L()Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    move v5, v4

    .line 95
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    if-eqz v6, :cond_5

    .line 100
    .line 101
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    check-cast v6, Ljava/lang/Long;

    .line 106
    .line 107
    add-int/lit8 v7, v5, 0x1

    .line 108
    .line 109
    if-eqz v5, :cond_4

    .line 110
    .line 111
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    :cond_4
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    move v5, v7

    .line 118
    goto :goto_1

    .line 119
    :cond_5
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    :cond_6
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/Q1;->t()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    const-string v1, "}\n"

    .line 127
    .line 128
    const/4 v5, 0x0

    .line 129
    if-eqz p1, :cond_b

    .line 130
    .line 131
    invoke-static {v2, p0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 132
    .line 133
    .line 134
    const-string p1, "dynamic_filter_timestamps: {"

    .line 135
    .line 136
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/Q1;->I()Lcom/google/android/gms/internal/measurement/C3;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    move v6, v4

    .line 148
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 149
    .line 150
    .line 151
    move-result v7

    .line 152
    if-eqz v7, :cond_a

    .line 153
    .line 154
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    check-cast v7, Lcom/google/android/gms/internal/measurement/I1;

    .line 159
    .line 160
    add-int/lit8 v8, v6, 0x1

    .line 161
    .line 162
    if-eqz v6, :cond_7

    .line 163
    .line 164
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    :cond_7
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/I1;->A()Z

    .line 168
    .line 169
    .line 170
    move-result v6

    .line 171
    if-eqz v6, :cond_8

    .line 172
    .line 173
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/I1;->t()I

    .line 174
    .line 175
    .line 176
    move-result v6

    .line 177
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    goto :goto_3

    .line 182
    :cond_8
    move-object v6, v5

    .line 183
    :goto_3
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    const-string v6, ":"

    .line 187
    .line 188
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/I1;->z()Z

    .line 192
    .line 193
    .line 194
    move-result v6

    .line 195
    if-eqz v6, :cond_9

    .line 196
    .line 197
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/I1;->w()J

    .line 198
    .line 199
    .line 200
    move-result-wide v6

    .line 201
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    goto :goto_4

    .line 206
    :cond_9
    move-object v6, v5

    .line 207
    :goto_4
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    move v6, v8

    .line 211
    goto :goto_2

    .line 212
    :cond_a
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    :cond_b
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/Q1;->z()I

    .line 216
    .line 217
    .line 218
    move-result p1

    .line 219
    if-eqz p1, :cond_11

    .line 220
    .line 221
    invoke-static {v2, p0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 222
    .line 223
    .line 224
    const-string p1, "sequence_filter_timestamps: {"

    .line 225
    .line 226
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/Q1;->K()Lcom/google/android/gms/internal/measurement/C3;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    move p2, v4

    .line 238
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    if-eqz v2, :cond_10

    .line 243
    .line 244
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    check-cast v2, Lcom/google/android/gms/internal/measurement/R1;

    .line 249
    .line 250
    add-int/lit8 v6, p2, 0x1

    .line 251
    .line 252
    if-eqz p2, :cond_c

    .line 253
    .line 254
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    :cond_c
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/R1;->B()Z

    .line 258
    .line 259
    .line 260
    move-result p2

    .line 261
    if-eqz p2, :cond_d

    .line 262
    .line 263
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/R1;->x()I

    .line 264
    .line 265
    .line 266
    move-result p2

    .line 267
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    goto :goto_6

    .line 272
    :cond_d
    move-object p2, v5

    .line 273
    :goto_6
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    const-string p2, ": ["

    .line 277
    .line 278
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/R1;->A()Ljava/util/List;

    .line 282
    .line 283
    .line 284
    move-result-object p2

    .line 285
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 286
    .line 287
    .line 288
    move-result-object p2

    .line 289
    move v2, v4

    .line 290
    :goto_7
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 291
    .line 292
    .line 293
    move-result v7

    .line 294
    if-eqz v7, :cond_f

    .line 295
    .line 296
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v7

    .line 300
    check-cast v7, Ljava/lang/Long;

    .line 301
    .line 302
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 303
    .line 304
    .line 305
    move-result-wide v7

    .line 306
    add-int/lit8 v9, v2, 0x1

    .line 307
    .line 308
    if-eqz v2, :cond_e

    .line 309
    .line 310
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    :cond_e
    invoke-virtual {p0, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    move v2, v9

    .line 317
    goto :goto_7

    .line 318
    :cond_f
    const-string p2, "]"

    .line 319
    .line 320
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    move p2, v6

    .line 324
    goto :goto_5

    .line 325
    :cond_10
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    :cond_11
    invoke-static {v0, p0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    return-void
.end method

.method public static Q(Lcom/google/android/gms/internal/measurement/z3;I)Z
    .locals 4

    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    shl-int/lit8 v0, v0, 0x6

    .line 6
    .line 7
    if-ge p1, v0, :cond_0

    .line 8
    .line 9
    div-int/lit8 v0, p1, 0x40

    .line 10
    .line 11
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Long;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    const-wide/16 v2, 0x1

    .line 22
    .line 23
    rem-int/lit8 p1, p1, 0x40

    .line 24
    .line 25
    shl-long p0, v2, p1

    .line 26
    .line 27
    and-long/2addr p0, v0

    .line 28
    const-wide/16 v0, 0x0

    .line 29
    .line 30
    cmp-long p0, p0, v0

    .line 31
    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    const/4 p0, 0x1

    .line 35
    return p0

    .line 36
    :cond_0
    const/4 p0, 0x0

    .line 37
    return p0
.end method

.method public static R(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Ljava/io/Serializable;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LRe/j4;->x(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/L1;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/L1;->Q()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/L1;->O()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 25
    .line 26
    .line 27
    move-result-wide p0

    .line 28
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/L1;->M()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/L1;->t()D

    .line 40
    .line 41
    .line 42
    move-result-wide p0

    .line 43
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/L1;->D()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-lez p1, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/L1;->L()Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Lcom/google/android/gms/internal/measurement/C3;

    .line 59
    .line 60
    invoke-static {p0}, LRe/j4;->U(Lcom/google/android/gms/internal/measurement/C3;)[Landroid/os/Bundle;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0

    .line 65
    :cond_3
    const/4 p0, 0x0

    .line 66
    return-object p0
.end method

.method public static S(Ljava/lang/String;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const-string v0, "([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    const/16 v0, 0x136

    .line 16
    .line 17
    if-gt p0, v0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public static U(Lcom/google/android/gms/internal/measurement/C3;)[Landroid/os/Bundle;
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_5

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/google/android/gms/internal/measurement/L1;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    new-instance v2, Landroid/os/Bundle;

    .line 25
    .line 26
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->L()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_4

    .line 42
    .line 43
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Lcom/google/android/gms/internal/measurement/L1;

    .line 48
    .line 49
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/L1;->Q()Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_2

    .line 54
    .line 55
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/L1;->O()Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_3

    .line 72
    .line 73
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 78
    .line 79
    .line 80
    move-result-wide v5

    .line 81
    invoke-virtual {v2, v4, v5, v6}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/L1;->M()Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_1

    .line 90
    .line 91
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/L1;->t()D

    .line 96
    .line 97
    .line 98
    move-result-wide v5

    .line 99
    invoke-virtual {v2, v4, v5, v6}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_4
    invoke-virtual {v2}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-nez v1, :cond_0

    .line 108
    .line 109
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    new-array p0, p0, [Landroid/os/Bundle;

    .line 118
    .line 119
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    check-cast p0, [Landroid/os/Bundle;

    .line 124
    .line 125
    return-object p0
.end method

.method public static p(Lcom/google/android/gms/internal/measurement/O1$a;Ljava/lang/String;)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 3
    .line 4
    check-cast v1, Lcom/google/android/gms/internal/measurement/O1;

    .line 5
    .line 6
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->C1()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-ge v0, v1, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 13
    .line 14
    check-cast v1, Lcom/google/android/gms/internal/measurement/O1;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/measurement/O1;->j0(I)Lcom/google/android/gms/internal/measurement/T1;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/T1;->H()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    return v0

    .line 31
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p0, -0x1

    .line 35
    return p0
.end method

.method public static r(Lcom/google/android/gms/internal/measurement/e;)LRe/G;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/e;->c:Ljava/util/HashMap;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, LRe/j4;->u(Ljava/util/Map;Z)Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "_o"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :goto_0
    move-object v5, v1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const-string v1, "app"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v1, p0, Lcom/google/android/gms/internal/measurement/e;->a:Ljava/lang/String;

    .line 32
    .line 33
    sget-object v2, LRe/D1;->b:[Ljava/lang/String;

    .line 34
    .line 35
    sget-object v3, LRe/D1;->d:[Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {v1, v2, v3}, LP0/o;->q(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    iget-object v1, p0, Lcom/google/android/gms/internal/measurement/e;->a:Ljava/lang/String;

    .line 44
    .line 45
    :cond_1
    move-object v3, v1

    .line 46
    new-instance v2, LRe/G;

    .line 47
    .line 48
    new-instance v4, LRe/F;

    .line 49
    .line 50
    invoke-direct {v4, v0}, LRe/F;-><init>(Landroid/os/Bundle;)V

    .line 51
    .line 52
    .line 53
    iget-wide v6, p0, Lcom/google/android/gms/internal/measurement/e;->b:J

    .line 54
    .line 55
    invoke-direct/range {v2 .. v7}, LRe/G;-><init>(Ljava/lang/String;LRe/F;Ljava/lang/String;J)V

    .line 56
    .line 57
    .line 58
    return-object v2
.end method

.method public static t(Ljava/util/List;)Landroid/os/Bundle;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/android/gms/internal/measurement/L1;",
            ">;)",
            "Landroid/os/Bundle;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_4

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/google/android/gms/internal/measurement/L1;

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->M()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->t()D

    .line 33
    .line 34
    .line 35
    move-result-wide v3

    .line 36
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->N()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_2

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->A()F

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->Q()Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_3

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->O()Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_0

    .line 73
    .line 74
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 75
    .line 76
    .line 77
    move-result-wide v3

    .line 78
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_4
    return-object v0
.end method

.method public static u(Ljava/util/Map;Z)Landroid/os/Bundle;
    .locals 9

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_6

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ljava/lang/String;

    .line 25
    .line 26
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-nez v3, :cond_1

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    instance-of v4, v3, Ljava/lang/Long;

    .line 38
    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    check-cast v3, Ljava/lang/Long;

    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 44
    .line 45
    .line 46
    move-result-wide v3

    .line 47
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    instance-of v4, v3, Ljava/lang/Double;

    .line 52
    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    check-cast v3, Ljava/lang/Double;

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 58
    .line 59
    .line 60
    move-result-wide v3

    .line 61
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    instance-of v4, v3, Ljava/util/ArrayList;

    .line 66
    .line 67
    if-eqz v4, :cond_5

    .line 68
    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    check-cast v3, Ljava/util/ArrayList;

    .line 72
    .line 73
    new-instance v4, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    const/4 v6, 0x0

    .line 83
    move v7, v6

    .line 84
    :goto_1
    if-ge v7, v5, :cond_4

    .line 85
    .line 86
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    add-int/lit8 v7, v7, 0x1

    .line 91
    .line 92
    check-cast v8, Ljava/util/Map;

    .line 93
    .line 94
    invoke-static {v8, v6}, LRe/j4;->u(Ljava/util/Map;Z)Landroid/os/Bundle;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_4
    new-array v3, v6, [Landroid/os/Parcelable;

    .line 103
    .line 104
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    check-cast v3, [Landroid/os/Parcelable;

    .line 109
    .line 110
    invoke-virtual {v0, v2, v3}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_5
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_6
    return-object v0
.end method

.method public static x(Lcom/google/android/gms/internal/measurement/J1;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/L1;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/J1;->J()Lcom/google/android/gms/internal/measurement/C3;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/google/android/gms/internal/measurement/L1;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_1
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method

.method public static y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/measurement/B3;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/h3;->b:Lcom/google/android/gms/internal/measurement/h3;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const-class v0, Lcom/google/android/gms/internal/measurement/h3;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    sget-object v1, Lcom/google/android/gms/internal/measurement/h3;->b:Lcom/google/android/gms/internal/measurement/h3;

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    :goto_0
    move-object v0, v1

    .line 15
    goto :goto_1

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_2

    .line 18
    :cond_1
    invoke-static {}, Lcom/google/android/gms/internal/measurement/r3;->a()Lcom/google/android/gms/internal/measurement/h3;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sput-object v1, Lcom/google/android/gms/internal/measurement/h3;->b:Lcom/google/android/gms/internal/measurement/h3;

    .line 23
    .line 24
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    goto :goto_0

    .line 26
    :goto_1
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    array-length v1, p1

    .line 32
    invoke-virtual {p0, p1, v1, v0}, Lcom/google/android/gms/internal/measurement/t3$b;->l([BILcom/google/android/gms/internal/measurement/h3;)V

    .line 33
    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    array-length v0, p1

    .line 40
    sget-object v1, Lcom/google/android/gms/internal/measurement/h3;->c:Lcom/google/android/gms/internal/measurement/h3;

    .line 41
    .line 42
    invoke-virtual {p0, p1, v0, v1}, Lcom/google/android/gms/internal/measurement/t3$b;->l([BILcom/google/android/gms/internal/measurement/h3;)V

    .line 43
    .line 44
    .line 45
    return-object p0

    .line 46
    :goto_2
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    throw p0
.end method


# virtual methods
.method public final D(Lcom/google/android/gms/internal/measurement/z3;Ljava/util/List;)Ljava/util/List;
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_2

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-gez v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v2, "Ignoring negative bit index to be cleared"

    .line 33
    .line 34
    iget-object v1, v1, LRe/m0;->j:LRe/o0;

    .line 35
    .line 36
    invoke-virtual {v1, p2, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    div-int/lit8 v1, v1, 0x40

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-lt v1, v2, :cond_1

    .line 51
    .line 52
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    iget-object v1, v1, LRe/m0;->j:LRe/o0;

    .line 65
    .line 66
    const-string v3, "Ignoring bit index greater than bitSet size"

    .line 67
    .line 68
    invoke-virtual {v1, v3, p2, v2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Ljava/lang/Long;

    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 79
    .line 80
    .line 81
    move-result-wide v2

    .line 82
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    rem-int/lit8 p2, p2, 0x40

    .line 87
    .line 88
    const-wide/16 v4, 0x1

    .line 89
    .line 90
    shl-long/2addr v4, p2

    .line 91
    not-long v4, v4

    .line 92
    and-long/2addr v2, v4

    .line 93
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {v0, v1, p2}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    add-int/lit8 p1, p1, -0x1

    .line 110
    .line 111
    :goto_1
    move v6, p1

    .line 112
    move p1, p0

    .line 113
    move p0, v6

    .line 114
    if-ltz p0, :cond_3

    .line 115
    .line 116
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    check-cast p2, Ljava/lang/Long;

    .line 121
    .line 122
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 123
    .line 124
    .line 125
    move-result-wide v1

    .line 126
    const-wide/16 v3, 0x0

    .line 127
    .line 128
    cmp-long p2, v1, v3

    .line 129
    .line 130
    if-nez p2, :cond_3

    .line 131
    .line 132
    add-int/lit8 p1, p0, -0x1

    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_3
    const/4 p0, 0x0

    .line 136
    invoke-virtual {v0, p0, p1}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0
.end method

.method public final J(Lcom/google/android/gms/internal/measurement/L1$a;Ljava/lang/Object;)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 5
    .line 6
    check-cast v0, Lcom/google/android/gms/internal/measurement/L1;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/L1;->G(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 15
    .line 16
    check-cast v0, Lcom/google/android/gms/internal/measurement/L1;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/L1;->B(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 22
    .line 23
    .line 24
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 25
    .line 26
    check-cast v0, Lcom/google/android/gms/internal/measurement/L1;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/L1;->z(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 32
    .line 33
    .line 34
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 35
    .line 36
    check-cast v0, Lcom/google/android/gms/internal/measurement/L1;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/L1;->E(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 39
    .line 40
    .line 41
    instance-of v0, p2, Ljava/lang/String;

    .line 42
    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    check-cast p2, Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/measurement/L1$a;->o(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    instance-of v0, p2, Ljava/lang/Long;

    .line 52
    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    check-cast p2, Ljava/lang/Long;

    .line 56
    .line 57
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    invoke-virtual {p1, v0, v1}, Lcom/google/android/gms/internal/measurement/L1$a;->m(J)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    instance-of v0, p2, Ljava/lang/Double;

    .line 66
    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    check-cast p2, Ljava/lang/Double;

    .line 70
    .line 71
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 72
    .line 73
    .line 74
    move-result-wide v0

    .line 75
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 76
    .line 77
    .line 78
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 79
    .line 80
    check-cast p0, Lcom/google/android/gms/internal/measurement/L1;

    .line 81
    .line 82
    invoke-static {p0, v0, v1}, Lcom/google/android/gms/internal/measurement/L1;->u(Lcom/google/android/gms/internal/measurement/L1;D)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_2
    instance-of v0, p2, [Landroid/os/Bundle;

    .line 87
    .line 88
    if-eqz v0, :cond_9

    .line 89
    .line 90
    check-cast p2, [Landroid/os/Bundle;

    .line 91
    .line 92
    new-instance p0, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 95
    .line 96
    .line 97
    array-length v0, p2

    .line 98
    const/4 v1, 0x0

    .line 99
    :goto_0
    if-ge v1, v0, :cond_8

    .line 100
    .line 101
    aget-object v2, p2, v1

    .line 102
    .line 103
    if-eqz v2, :cond_7

    .line 104
    .line 105
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v2}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    :cond_3
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    if-eqz v5, :cond_6

    .line 122
    .line 123
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    check-cast v5, Ljava/lang/String;

    .line 128
    .line 129
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    invoke-virtual {v6, v5}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    instance-of v7, v5, Ljava/lang/Long;

    .line 141
    .line 142
    if-eqz v7, :cond_4

    .line 143
    .line 144
    check-cast v5, Ljava/lang/Long;

    .line 145
    .line 146
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 147
    .line 148
    .line 149
    move-result-wide v7

    .line 150
    invoke-virtual {v6, v7, v8}, Lcom/google/android/gms/internal/measurement/L1$a;->m(J)V

    .line 151
    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_4
    instance-of v7, v5, Ljava/lang/String;

    .line 155
    .line 156
    if-eqz v7, :cond_5

    .line 157
    .line 158
    check-cast v5, Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v6, v5}, Lcom/google/android/gms/internal/measurement/L1$a;->o(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_5
    instance-of v7, v5, Ljava/lang/Double;

    .line 165
    .line 166
    if-eqz v7, :cond_3

    .line 167
    .line 168
    check-cast v5, Ljava/lang/Double;

    .line 169
    .line 170
    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    .line 171
    .line 172
    .line 173
    move-result-wide v7

    .line 174
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 175
    .line 176
    .line 177
    iget-object v5, v6, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 178
    .line 179
    check-cast v5, Lcom/google/android/gms/internal/measurement/L1;

    .line 180
    .line 181
    invoke-static {v5, v7, v8}, Lcom/google/android/gms/internal/measurement/L1;->u(Lcom/google/android/gms/internal/measurement/L1;D)V

    .line 182
    .line 183
    .line 184
    :goto_2
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 185
    .line 186
    .line 187
    iget-object v5, v3, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 188
    .line 189
    check-cast v5, Lcom/google/android/gms/internal/measurement/L1;

    .line 190
    .line 191
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 192
    .line 193
    .line 194
    move-result-object v6

    .line 195
    check-cast v6, Lcom/google/android/gms/internal/measurement/L1;

    .line 196
    .line 197
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/measurement/L1;->w(Lcom/google/android/gms/internal/measurement/L1;Lcom/google/android/gms/internal/measurement/L1;)V

    .line 198
    .line 199
    .line 200
    goto :goto_1

    .line 201
    :cond_6
    iget-object v2, v3, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 202
    .line 203
    check-cast v2, Lcom/google/android/gms/internal/measurement/L1;

    .line 204
    .line 205
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/L1;->D()I

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    if-lez v2, :cond_7

    .line 210
    .line 211
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    check-cast v2, Lcom/google/android/gms/internal/measurement/L1;

    .line 216
    .line 217
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    :cond_7
    add-int/lit8 v1, v1, 0x1

    .line 221
    .line 222
    goto :goto_0

    .line 223
    :cond_8
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 224
    .line 225
    .line 226
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 227
    .line 228
    check-cast p1, Lcom/google/android/gms/internal/measurement/L1;

    .line 229
    .line 230
    invoke-static {p1, p0}, Lcom/google/android/gms/internal/measurement/L1;->y(Lcom/google/android/gms/internal/measurement/L1;Ljava/util/ArrayList;)V

    .line 231
    .line 232
    .line 233
    return-void

    .line 234
    :cond_9
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    const-string p1, "Ignoring invalid (type) event param value"

    .line 239
    .line 240
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 241
    .line 242
    invoke-virtual {p0, p2, p1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    return-void
.end method

.method public final K(Lcom/google/android/gms/internal/measurement/T1$a;Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-static {p2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 8
    .line 9
    check-cast v0, Lcom/google/android/gms/internal/measurement/T1;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/T1;->D(Lcom/google/android/gms/internal/measurement/T1;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 18
    .line 19
    check-cast v0, Lcom/google/android/gms/internal/measurement/T1;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/T1;->z(Lcom/google/android/gms/internal/measurement/T1;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 25
    .line 26
    .line 27
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 28
    .line 29
    check-cast v0, Lcom/google/android/gms/internal/measurement/T1;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/T1;->x(Lcom/google/android/gms/internal/measurement/T1;)V

    .line 32
    .line 33
    .line 34
    instance-of v0, p2, Ljava/lang/String;

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    check-cast p2, Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 41
    .line 42
    .line 43
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 44
    .line 45
    check-cast p0, Lcom/google/android/gms/internal/measurement/T1;

    .line 46
    .line 47
    invoke-static {p0, p2}, Lcom/google/android/gms/internal/measurement/T1;->B(Lcom/google/android/gms/internal/measurement/T1;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    instance-of v0, p2, Ljava/lang/Long;

    .line 52
    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    check-cast p2, Ljava/lang/Long;

    .line 56
    .line 57
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 62
    .line 63
    .line 64
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 65
    .line 66
    check-cast p0, Lcom/google/android/gms/internal/measurement/T1;

    .line 67
    .line 68
    invoke-static {p0, v0, v1}, Lcom/google/android/gms/internal/measurement/T1;->v(Lcom/google/android/gms/internal/measurement/T1;J)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_1
    instance-of v0, p2, Ljava/lang/Double;

    .line 73
    .line 74
    if-eqz v0, :cond_2

    .line 75
    .line 76
    check-cast p2, Ljava/lang/Double;

    .line 77
    .line 78
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 79
    .line 80
    .line 81
    move-result-wide v0

    .line 82
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 83
    .line 84
    .line 85
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 86
    .line 87
    check-cast p0, Lcom/google/android/gms/internal/measurement/T1;

    .line 88
    .line 89
    invoke-static {p0, v0, v1}, Lcom/google/android/gms/internal/measurement/T1;->u(Lcom/google/android/gms/internal/measurement/T1;D)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_2
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    const-string p1, "Ignoring invalid (type) user attribute value"

    .line 98
    .line 99
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 100
    .line 101
    invoke-virtual {p0, p2, p1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public final L(Ljava/lang/StringBuilder;ILcom/google/android/gms/internal/measurement/k1;)V
    .locals 4

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {p2, p1}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "filter {\n"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/k1;->A()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/k1;->z()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "complement"

    .line 27
    .line 28
    invoke-static {p2, v0, v1, p1}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/k1;->C()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 38
    .line 39
    iget-object p0, p0, LRe/R0;->y:LRe/f0;

    .line 40
    .line 41
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/k1;->y()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0, v0}, LRe/f0;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const-string v0, "param_name"

    .line 50
    .line 51
    invoke-static {p2, p0, v0, p1}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/k1;->D()Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    const-string v0, "}\n"

    .line 59
    .line 60
    if-eqz p0, :cond_8

    .line 61
    .line 62
    add-int/lit8 p0, p2, 0x1

    .line 63
    .line 64
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/k1;->x()Lcom/google/android/gms/internal/measurement/n1;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    if-eqz v1, :cond_8

    .line 69
    .line 70
    invoke-static {p0, p1}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 71
    .line 72
    .line 73
    const-string v2, "string_filter"

    .line 74
    .line 75
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v2, " {\n"

    .line 79
    .line 80
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/n1;->B()Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-eqz v2, :cond_3

    .line 88
    .line 89
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/n1;->u()Lcom/google/android/gms/internal/measurement/n1$b;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    const-string v3, "match_type"

    .line 98
    .line 99
    invoke-static {p0, v2, v3, p1}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/n1;->A()Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-eqz v2, :cond_4

    .line 107
    .line 108
    const-string v2, "expression"

    .line 109
    .line 110
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/n1;->w()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-static {p0, v3, v2, p1}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 115
    .line 116
    .line 117
    :cond_4
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/n1;->z()Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_5

    .line 122
    .line 123
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/n1;->y()Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    const-string v3, "case_sensitive"

    .line 132
    .line 133
    invoke-static {p0, v2, v3, p1}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 134
    .line 135
    .line 136
    :cond_5
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/n1;->t()I

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-lez v2, :cond_7

    .line 141
    .line 142
    add-int/lit8 v2, p2, 0x2

    .line 143
    .line 144
    invoke-static {v2, p1}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 145
    .line 146
    .line 147
    const-string v2, "expression_list {\n"

    .line 148
    .line 149
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/n1;->x()Ljava/util/List;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-eqz v2, :cond_6

    .line 165
    .line 166
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    check-cast v2, Ljava/lang/String;

    .line 171
    .line 172
    add-int/lit8 v3, p2, 0x3

    .line 173
    .line 174
    invoke-static {v3, p1}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    const-string v2, "\n"

    .line 181
    .line 182
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    goto :goto_0

    .line 186
    :cond_6
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    :cond_7
    invoke-static {p0, p1}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    :cond_8
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/k1;->B()Z

    .line 196
    .line 197
    .line 198
    move-result p0

    .line 199
    if-eqz p0, :cond_9

    .line 200
    .line 201
    add-int/lit8 p0, p2, 0x1

    .line 202
    .line 203
    const-string v1, "number_filter"

    .line 204
    .line 205
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/k1;->w()Lcom/google/android/gms/internal/measurement/l1;

    .line 206
    .line 207
    .line 208
    move-result-object p3

    .line 209
    invoke-static {p1, p0, v1, p3}, LRe/j4;->N(Ljava/lang/StringBuilder;ILjava/lang/String;Lcom/google/android/gms/internal/measurement/l1;)V

    .line 210
    .line 211
    .line 212
    :cond_9
    invoke-static {p2, p1}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    return-void
.end method

.method public final M(Ljava/lang/StringBuilder;ILcom/google/android/gms/internal/measurement/C3;)V
    .locals 5

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    goto/16 :goto_4

    .line 4
    .line 5
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 6
    .line 7
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    :cond_1
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_7

    .line 16
    .line 17
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/google/android/gms/internal/measurement/L1;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-static {p2, p1}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "param {\n"

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->P()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const/4 v2, 0x0

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    iget-object v1, p0, LRe/u1;->a:LRe/R0;

    .line 41
    .line 42
    iget-object v1, v1, LRe/R0;->y:LRe/f0;

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v1, v3}, LRe/f0;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move-object v1, v2

    .line 54
    :goto_1
    const-string v3, "name"

    .line 55
    .line 56
    invoke-static {p2, v1, v3, p1}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->Q()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    goto :goto_2

    .line 70
    :cond_3
    move-object v1, v2

    .line 71
    :goto_2
    const-string v3, "string_value"

    .line 72
    .line 73
    invoke-static {p2, v1, v3, p1}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->O()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_4

    .line 81
    .line 82
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 83
    .line 84
    .line 85
    move-result-wide v3

    .line 86
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    goto :goto_3

    .line 91
    :cond_4
    move-object v1, v2

    .line 92
    :goto_3
    const-string v3, "int_value"

    .line 93
    .line 94
    invoke-static {p2, v1, v3, p1}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->M()Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_5

    .line 102
    .line 103
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->t()D

    .line 104
    .line 105
    .line 106
    move-result-wide v1

    .line 107
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    :cond_5
    const-string v1, "double_value"

    .line 112
    .line 113
    invoke-static {p2, v2, v1, p1}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->D()I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-lez v1, :cond_6

    .line 121
    .line 122
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/L1;->L()Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Lcom/google/android/gms/internal/measurement/C3;

    .line 127
    .line 128
    invoke-virtual {p0, p1, p2, v0}, LRe/j4;->M(Ljava/lang/StringBuilder;ILcom/google/android/gms/internal/measurement/C3;)V

    .line 129
    .line 130
    .line 131
    :cond_6
    invoke-static {p2, p1}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 132
    .line 133
    .line 134
    const-string v0, "}\n"

    .line 135
    .line 136
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    goto/16 :goto_0

    .line 140
    .line 141
    :cond_7
    :goto_4
    return-void
.end method

.method public final P(JJ)Z
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-eqz v2, :cond_1

    .line 6
    .line 7
    cmp-long v0, p3, v0

    .line 8
    .line 9
    if-lez v0, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 12
    .line 13
    iget-object p0, p0, LRe/R0;->H:Lse/a;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    sub-long/2addr v0, p1

    .line 23
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(J)J

    .line 24
    .line 25
    .line 26
    move-result-wide p0

    .line 27
    cmp-long p0, p0, p3

    .line 28
    .line 29
    if-lez p0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0

    .line 34
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 35
    return p0
.end method

.method public final T([B)[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/zip/GZIPOutputStream;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Ljava/util/zip/GZIPOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, p1}, Ljava/io/OutputStream;->write([B)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 21
    .line 22
    .line 23
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    return-object p0

    .line 25
    :catch_0
    move-exception p1

    .line 26
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string v0, "Failed to gzip content"

    .line 31
    .line 32
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 33
    .line 34
    invoke-virtual {p0, p1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1
.end method

.method public final V([B)[B
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/zip/GZIPInputStream;

    .line 7
    .line 8
    invoke-direct {p1, v0}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 14
    .line 15
    .line 16
    const/16 v2, 0x400

    .line 17
    .line 18
    new-array v2, v2, [B

    .line 19
    .line 20
    :goto_0
    invoke-virtual {p1, v2}, Ljava/io/InputStream;->read([B)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-lez v3, :cond_0

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-virtual {v1, v2, v4, v3}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception p1

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    invoke-virtual {p1}, Ljava/util/zip/GZIPInputStream;->close()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/io/ByteArrayInputStream;->close()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 40
    .line 41
    .line 42
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    return-object p0

    .line 44
    :goto_1
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    const-string v0, "Failed to ungzip content"

    .line 49
    .line 50
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 51
    .line 52
    invoke-virtual {p0, p1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1
.end method

.method public final W()Ljava/util/ArrayList;
    .locals 7

    .line 1
    iget-object v0, p0, LRe/T3;->b:LRe/c4;

    .line 2
    .line 3
    iget-object v0, v0, LRe/c4;->x:LRe/R0;

    .line 4
    .line 5
    iget-object v0, v0, LRe/R0;->a:Landroid/content/Context;

    .line 6
    .line 7
    sget-object v1, LRe/I;->a:Ljava/util/List;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "com.google.android.gms.measurement"

    .line 14
    .line 15
    invoke-static {v1}, Lcom/google/android/gms/internal/measurement/D2;->a(Ljava/lang/String;)Landroid/net/Uri;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, LRe/K;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v1, v2}, Lcom/google/android/gms/internal/measurement/q2;->a(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/Runnable;)Lcom/google/android/gms/internal/measurement/q2;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/q2;->b()Ljava/util/Map;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :goto_0
    const/4 v1, 0x0

    .line 38
    if-eqz v0, :cond_5

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 51
    .line 52
    .line 53
    sget-object v3, LRe/I;->d0:LRe/S;

    .line 54
    .line 55
    invoke-virtual {v3, v1}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Ljava/lang/Integer;

    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-eqz v4, :cond_3

    .line 78
    .line 79
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    check-cast v4, Ljava/util/Map$Entry;

    .line 84
    .line 85
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    check-cast v5, Ljava/lang/String;

    .line 90
    .line 91
    const-string v6, "measurement.id."

    .line 92
    .line 93
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-eqz v5, :cond_2

    .line 98
    .line 99
    :try_start_0
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    check-cast v4, Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_2

    .line 110
    .line 111
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-lt v4, v3, :cond_2

    .line 123
    .line 124
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    iget-object v4, v4, LRe/m0;->j:LRe/o0;

    .line 129
    .line 130
    const-string v5, "Too many experiment IDs. Number of IDs"

    .line 131
    .line 132
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    invoke-virtual {v4, v6, v5}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 141
    .line 142
    .line 143
    goto :goto_2

    .line 144
    :catch_0
    move-exception v4

    .line 145
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    const-string v6, "Experiment ID NumberFormatException"

    .line 150
    .line 151
    iget-object v5, v5, LRe/m0;->j:LRe/o0;

    .line 152
    .line 153
    invoke-virtual {v5, v4, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_3
    :goto_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    if-eqz p0, :cond_4

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_4
    return-object v2

    .line 165
    :cond_5
    :goto_3
    return-object v1
.end method

.method public final o()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final q([B)J
    .locals 1

    .line 1
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, LRe/o4;->u0()Ljava/security/MessageDigest;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string p1, "Failed to get MD5"

    .line 22
    .line 23
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-wide/16 p0, 0x0

    .line 29
    .line 30
    return-wide p0

    .line 31
    :cond_0
    invoke-virtual {v0, p1}, Ljava/security/MessageDigest;->digest([B)[B

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, LRe/o4;->q([B)J

    .line 36
    .line 37
    .line 38
    move-result-wide p0

    .line 39
    return-wide p0
.end method

.method public final s(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/O1$a;Lcom/google/android/gms/internal/measurement/J1$a;Ljava/lang/String;)LRe/O3;
    .locals 16
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1e
    .end annotation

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
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 8
    .line 9
    .line 10
    iget-object v3, v0, LRe/u1;->a:LRe/R0;

    .line 11
    .line 12
    iget-object v4, v3, LRe/R0;->g:LRe/j;

    .line 13
    .line 14
    sget-object v5, LRe/I;->U0:LRe/S;

    .line 15
    .line 16
    invoke-virtual {v4, v1, v5}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    const/4 v5, 0x0

    .line 21
    if-nez v4, :cond_0

    .line 22
    .line 23
    return-object v5

    .line 24
    :cond_0
    iget-object v4, v3, LRe/R0;->H:Lse/a;

    .line 25
    .line 26
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide v6

    .line 33
    sget-object v4, LRe/I;->s0:LRe/S;

    .line 34
    .line 35
    iget-object v3, v3, LRe/R0;->g:LRe/j;

    .line 36
    .line 37
    invoke-virtual {v3, v1, v4}, LRe/j;->p(Ljava/lang/String;LRe/S;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    const-string v8, ","

    .line 42
    .line 43
    invoke-virtual {v4, v8}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    new-instance v8, Ljava/util/HashSet;

    .line 48
    .line 49
    array-length v9, v4

    .line 50
    invoke-direct {v8, v9}, Ljava/util/HashSet;-><init>(I)V

    .line 51
    .line 52
    .line 53
    array-length v9, v4

    .line 54
    const/4 v10, 0x0

    .line 55
    move v11, v10

    .line 56
    :goto_0
    if-ge v11, v9, :cond_2

    .line 57
    .line 58
    aget-object v12, v4, v11

    .line 59
    .line 60
    invoke-static {v12}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v8, v12}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v13

    .line 67
    if-eqz v13, :cond_1

    .line 68
    .line 69
    add-int/lit8 v11, v11, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 73
    .line 74
    new-instance v1, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    const-string v2, "duplicate element: "

    .line 77
    .line 78
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw v0

    .line 92
    :cond_2
    invoke-static {v8}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    iget-object v8, v0, LRe/T3;->b:LRe/c4;

    .line 97
    .line 98
    iget-object v8, v8, LRe/c4;->k:LRe/b4;

    .line 99
    .line 100
    invoke-virtual {v8}, LRe/T3;->l()LRe/G0;

    .line 101
    .line 102
    .line 103
    move-result-object v9

    .line 104
    invoke-virtual {v9, v1}, LRe/G0;->D(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v9

    .line 108
    new-instance v11, Landroid/net/Uri$Builder;

    .line 109
    .line 110
    invoke-direct {v11}, Landroid/net/Uri$Builder;-><init>()V

    .line 111
    .line 112
    .line 113
    iget-object v8, v8, LRe/u1;->a:LRe/R0;

    .line 114
    .line 115
    iget-object v12, v8, LRe/R0;->g:LRe/j;

    .line 116
    .line 117
    sget-object v13, LRe/I;->l0:LRe/S;

    .line 118
    .line 119
    invoke-virtual {v12, v1, v13}, LRe/j;->p(Ljava/lang/String;LRe/S;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v12

    .line 123
    invoke-virtual {v11, v12}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 124
    .line 125
    .line 126
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 127
    .line 128
    .line 129
    move-result v12

    .line 130
    iget-object v8, v8, LRe/R0;->g:LRe/j;

    .line 131
    .line 132
    const-string v13, "."

    .line 133
    .line 134
    if-nez v12, :cond_3

    .line 135
    .line 136
    sget-object v12, LRe/I;->m0:LRe/S;

    .line 137
    .line 138
    invoke-virtual {v8, v1, v12}, LRe/j;->p(Ljava/lang/String;LRe/S;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v12

    .line 142
    new-instance v14, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v9

    .line 160
    invoke-virtual {v11, v9}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 161
    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_3
    sget-object v9, LRe/I;->m0:LRe/S;

    .line 165
    .line 166
    invoke-virtual {v8, v1, v9}, LRe/j;->p(Ljava/lang/String;LRe/S;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v9

    .line 170
    invoke-virtual {v11, v9}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 171
    .line 172
    .line 173
    :goto_1
    sget-object v9, LRe/I;->n0:LRe/S;

    .line 174
    .line 175
    invoke-virtual {v8, v1, v9}, LRe/j;->p(Ljava/lang/String;LRe/S;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    invoke-virtual {v11, v8}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 180
    .line 181
    .line 182
    iget-object v8, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 183
    .line 184
    check-cast v8, Lcom/google/android/gms/internal/measurement/O1;

    .line 185
    .line 186
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->T()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v8

    .line 190
    const-string v9, "gmp_app_id"

    .line 191
    .line 192
    invoke-static {v11, v9, v8, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 193
    .line 194
    .line 195
    const-string v8, "gmp_version"

    .line 196
    .line 197
    const-string v9, "118003"

    .line 198
    .line 199
    invoke-static {v11, v8, v9, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 200
    .line 201
    .line 202
    iget-object v8, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 203
    .line 204
    check-cast v8, Lcom/google/android/gms/internal/measurement/O1;

    .line 205
    .line 206
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->K()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v8

    .line 210
    sget-object v9, LRe/I;->X0:LRe/S;

    .line 211
    .line 212
    invoke-virtual {v3, v1, v9}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 213
    .line 214
    .line 215
    move-result v12

    .line 216
    if-eqz v12, :cond_4

    .line 217
    .line 218
    invoke-virtual {v0}, LRe/T3;->l()LRe/G0;

    .line 219
    .line 220
    .line 221
    move-result-object v12

    .line 222
    invoke-virtual {v12, v1}, LRe/G0;->E(Ljava/lang/String;)Z

    .line 223
    .line 224
    .line 225
    move-result v12

    .line 226
    if-eqz v12, :cond_4

    .line 227
    .line 228
    const-string v8, ""

    .line 229
    .line 230
    :cond_4
    const-string v12, "app_instance_id"

    .line 231
    .line 232
    invoke-static {v11, v12, v8, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 233
    .line 234
    .line 235
    iget-object v8, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 236
    .line 237
    check-cast v8, Lcom/google/android/gms/internal/measurement/O1;

    .line 238
    .line 239
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->X()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v8

    .line 243
    const-string v12, "rdid"

    .line 244
    .line 245
    invoke-static {v11, v12, v8, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 246
    .line 247
    .line 248
    const-string v8, "bundle_id"

    .line 249
    .line 250
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/O1$a;->f0()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v12

    .line 254
    invoke-static {v11, v8, v12, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/J1$a;->r()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v8

    .line 261
    sget-object v12, LRe/D1;->d:[Ljava/lang/String;

    .line 262
    .line 263
    sget-object v14, LRe/D1;->b:[Ljava/lang/String;

    .line 264
    .line 265
    invoke-static {v8, v12, v14}, LP0/o;->q(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v12

    .line 269
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 270
    .line 271
    .line 272
    move-result v14

    .line 273
    if-nez v14, :cond_5

    .line 274
    .line 275
    move-object v8, v12

    .line 276
    :cond_5
    const-string v12, "app_event_name"

    .line 277
    .line 278
    invoke-static {v11, v12, v8, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 279
    .line 280
    .line 281
    iget-object v8, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 282
    .line 283
    check-cast v8, Lcom/google/android/gms/internal/measurement/O1;

    .line 284
    .line 285
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->i0()I

    .line 286
    .line 287
    .line 288
    move-result v8

    .line 289
    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v8

    .line 293
    const-string v12, "app_version"

    .line 294
    .line 295
    invoke-static {v11, v12, v8, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 296
    .line 297
    .line 298
    iget-object v8, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 299
    .line 300
    check-cast v8, Lcom/google/android/gms/internal/measurement/O1;

    .line 301
    .line 302
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/O1;->V()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v8

    .line 306
    invoke-virtual {v3, v1, v9}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 307
    .line 308
    .line 309
    move-result v9

    .line 310
    if-eqz v9, :cond_6

    .line 311
    .line 312
    invoke-virtual {v0}, LRe/T3;->l()LRe/G0;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    invoke-virtual {v0, v1}, LRe/G0;->F(Ljava/lang/String;)Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    if-eqz v0, :cond_6

    .line 321
    .line 322
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 323
    .line 324
    .line 325
    move-result v0

    .line 326
    if-nez v0, :cond_6

    .line 327
    .line 328
    invoke-virtual {v8, v13}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 329
    .line 330
    .line 331
    move-result v0

    .line 332
    const/4 v9, -0x1

    .line 333
    if-eq v0, v9, :cond_6

    .line 334
    .line 335
    invoke-virtual {v8, v10, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v8

    .line 339
    :cond_6
    const-string v0, "os_version"

    .line 340
    .line 341
    invoke-static {v11, v0, v8, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/J1$a;->q()J

    .line 345
    .line 346
    .line 347
    move-result-wide v8

    .line 348
    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    const-string v8, "timestamp"

    .line 353
    .line 354
    invoke-static {v11, v8, v0, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 355
    .line 356
    .line 357
    iget-object v0, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 358
    .line 359
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 360
    .line 361
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1;->f0()Z

    .line 362
    .line 363
    .line 364
    move-result v0

    .line 365
    const-string v8, "1"

    .line 366
    .line 367
    if-eqz v0, :cond_7

    .line 368
    .line 369
    const-string v0, "lat"

    .line 370
    .line 371
    invoke-static {v11, v0, v8, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 372
    .line 373
    .line 374
    :cond_7
    iget-object v0, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 375
    .line 376
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 377
    .line 378
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1;->t()I

    .line 379
    .line 380
    .line 381
    move-result v0

    .line 382
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    const-string v9, "privacy_sandbox_version"

    .line 387
    .line 388
    invoke-static {v11, v9, v0, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 389
    .line 390
    .line 391
    const-string v0, "trigger_uri_source"

    .line 392
    .line 393
    invoke-static {v11, v0, v8, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 394
    .line 395
    .line 396
    const-string v0, "trigger_uri_timestamp"

    .line 397
    .line 398
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v9

    .line 402
    invoke-static {v11, v0, v9, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 403
    .line 404
    .line 405
    const-string v0, "request_uuid"

    .line 406
    .line 407
    move-object/from16 v9, p4

    .line 408
    .line 409
    invoke-static {v11, v0, v9, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 410
    .line 411
    .line 412
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/measurement/J1$a;->s()Ljava/util/List;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    new-instance v9, Landroid/os/Bundle;

    .line 417
    .line 418
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 419
    .line 420
    .line 421
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    :cond_8
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 426
    .line 427
    .line 428
    move-result v10

    .line 429
    if-eqz v10, :cond_c

    .line 430
    .line 431
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object v10

    .line 435
    check-cast v10, Lcom/google/android/gms/internal/measurement/L1;

    .line 436
    .line 437
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v12

    .line 441
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/L1;->M()Z

    .line 442
    .line 443
    .line 444
    move-result v13

    .line 445
    if-eqz v13, :cond_9

    .line 446
    .line 447
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/L1;->t()D

    .line 448
    .line 449
    .line 450
    move-result-wide v13

    .line 451
    invoke-static {v13, v14}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v10

    .line 455
    invoke-virtual {v9, v12, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 456
    .line 457
    .line 458
    goto :goto_2

    .line 459
    :cond_9
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/L1;->N()Z

    .line 460
    .line 461
    .line 462
    move-result v13

    .line 463
    if-eqz v13, :cond_a

    .line 464
    .line 465
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/L1;->A()F

    .line 466
    .line 467
    .line 468
    move-result v10

    .line 469
    invoke-static {v10}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v10

    .line 473
    invoke-virtual {v9, v12, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 474
    .line 475
    .line 476
    goto :goto_2

    .line 477
    :cond_a
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/L1;->Q()Z

    .line 478
    .line 479
    .line 480
    move-result v13

    .line 481
    if-eqz v13, :cond_b

    .line 482
    .line 483
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v10

    .line 487
    invoke-virtual {v9, v12, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    goto :goto_2

    .line 491
    :cond_b
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/L1;->O()Z

    .line 492
    .line 493
    .line 494
    move-result v13

    .line 495
    if-eqz v13, :cond_8

    .line 496
    .line 497
    invoke-virtual {v10}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 498
    .line 499
    .line 500
    move-result-wide v13

    .line 501
    invoke-static {v13, v14}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v10

    .line 505
    invoke-virtual {v9, v12, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    goto :goto_2

    .line 509
    :cond_c
    sget-object v0, LRe/I;->r0:LRe/S;

    .line 510
    .line 511
    invoke-virtual {v3, v1, v0}, LRe/j;->p(Ljava/lang/String;LRe/S;)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    const-string v10, "\\|"

    .line 516
    .line 517
    invoke-virtual {v0, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v0

    .line 521
    invoke-static {v11, v0, v9, v4}, LRe/j4;->H(Landroid/net/Uri$Builder;[Ljava/lang/String;Landroid/os/Bundle;Ljava/util/Set;)V

    .line 522
    .line 523
    .line 524
    iget-object v0, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 525
    .line 526
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 527
    .line 528
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1;->c0()Lcom/google/android/gms/internal/measurement/C3;

    .line 529
    .line 530
    .line 531
    move-result-object v0

    .line 532
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 533
    .line 534
    .line 535
    move-result-object v0

    .line 536
    new-instance v9, Landroid/os/Bundle;

    .line 537
    .line 538
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 539
    .line 540
    .line 541
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 542
    .line 543
    .line 544
    move-result-object v0

    .line 545
    :cond_d
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 546
    .line 547
    .line 548
    move-result v12

    .line 549
    if-eqz v12, :cond_11

    .line 550
    .line 551
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object v12

    .line 555
    check-cast v12, Lcom/google/android/gms/internal/measurement/T1;

    .line 556
    .line 557
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/T1;->H()Ljava/lang/String;

    .line 558
    .line 559
    .line 560
    move-result-object v13

    .line 561
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/T1;->J()Z

    .line 562
    .line 563
    .line 564
    move-result v14

    .line 565
    if-eqz v14, :cond_e

    .line 566
    .line 567
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/T1;->t()D

    .line 568
    .line 569
    .line 570
    move-result-wide v14

    .line 571
    invoke-static {v14, v15}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v12

    .line 575
    invoke-virtual {v9, v13, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 576
    .line 577
    .line 578
    goto :goto_3

    .line 579
    :cond_e
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/T1;->K()Z

    .line 580
    .line 581
    .line 582
    move-result v14

    .line 583
    if-eqz v14, :cond_f

    .line 584
    .line 585
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/T1;->y()F

    .line 586
    .line 587
    .line 588
    move-result v12

    .line 589
    invoke-static {v12}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    move-result-object v12

    .line 593
    invoke-virtual {v9, v13, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 594
    .line 595
    .line 596
    goto :goto_3

    .line 597
    :cond_f
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/T1;->N()Z

    .line 598
    .line 599
    .line 600
    move-result v14

    .line 601
    if-eqz v14, :cond_10

    .line 602
    .line 603
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/T1;->I()Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v12

    .line 607
    invoke-virtual {v9, v13, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    goto :goto_3

    .line 611
    :cond_10
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/T1;->L()Z

    .line 612
    .line 613
    .line 614
    move-result v14

    .line 615
    if-eqz v14, :cond_d

    .line 616
    .line 617
    invoke-virtual {v12}, Lcom/google/android/gms/internal/measurement/T1;->C()J

    .line 618
    .line 619
    .line 620
    move-result-wide v14

    .line 621
    invoke-static {v14, v15}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v12

    .line 625
    invoke-virtual {v9, v13, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 626
    .line 627
    .line 628
    goto :goto_3

    .line 629
    :cond_11
    sget-object v0, LRe/I;->q0:LRe/S;

    .line 630
    .line 631
    invoke-virtual {v3, v1, v0}, LRe/j;->p(Ljava/lang/String;LRe/S;)Ljava/lang/String;

    .line 632
    .line 633
    .line 634
    move-result-object v0

    .line 635
    invoke-virtual {v0, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    move-result-object v0

    .line 639
    invoke-static {v11, v0, v9, v4}, LRe/j4;->H(Landroid/net/Uri$Builder;[Ljava/lang/String;Landroid/os/Bundle;Ljava/util/Set;)V

    .line 640
    .line 641
    .line 642
    iget-object v0, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 643
    .line 644
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 645
    .line 646
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1;->e0()Z

    .line 647
    .line 648
    .line 649
    move-result v0

    .line 650
    if-eqz v0, :cond_12

    .line 651
    .line 652
    goto :goto_4

    .line 653
    :cond_12
    const-string v8, "0"

    .line 654
    .line 655
    :goto_4
    const-string v0, "dma"

    .line 656
    .line 657
    invoke-static {v11, v0, v8, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 658
    .line 659
    .line 660
    iget-object v0, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 661
    .line 662
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 663
    .line 664
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1;->P()Ljava/lang/String;

    .line 665
    .line 666
    .line 667
    move-result-object v0

    .line 668
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 669
    .line 670
    .line 671
    move-result v0

    .line 672
    if-nez v0, :cond_13

    .line 673
    .line 674
    iget-object v0, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 675
    .line 676
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 677
    .line 678
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1;->P()Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    move-result-object v0

    .line 682
    const-string v1, "dma_cps"

    .line 683
    .line 684
    invoke-static {v11, v1, v0, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 685
    .line 686
    .line 687
    :cond_13
    sget-object v0, LRe/I;->Z0:LRe/S;

    .line 688
    .line 689
    invoke-virtual {v3, v5, v0}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 690
    .line 691
    .line 692
    move-result v0

    .line 693
    if-eqz v0, :cond_1b

    .line 694
    .line 695
    iget-object v0, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 696
    .line 697
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 698
    .line 699
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1;->h0()Z

    .line 700
    .line 701
    .line 702
    move-result v0

    .line 703
    if-eqz v0, :cond_1b

    .line 704
    .line 705
    iget-object v0, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 706
    .line 707
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1;

    .line 708
    .line 709
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/O1;->n2()Lcom/google/android/gms/internal/measurement/E1;

    .line 710
    .line 711
    .line 712
    move-result-object v0

    .line 713
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->O()Ljava/lang/String;

    .line 714
    .line 715
    .line 716
    move-result-object v1

    .line 717
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 718
    .line 719
    .line 720
    move-result v1

    .line 721
    if-nez v1, :cond_14

    .line 722
    .line 723
    const-string v1, "dl_gclid"

    .line 724
    .line 725
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->O()Ljava/lang/String;

    .line 726
    .line 727
    .line 728
    move-result-object v2

    .line 729
    invoke-static {v11, v1, v2, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 730
    .line 731
    .line 732
    :cond_14
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->N()Ljava/lang/String;

    .line 733
    .line 734
    .line 735
    move-result-object v1

    .line 736
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 737
    .line 738
    .line 739
    move-result v1

    .line 740
    if-nez v1, :cond_15

    .line 741
    .line 742
    const-string v1, "dl_gbraid"

    .line 743
    .line 744
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->N()Ljava/lang/String;

    .line 745
    .line 746
    .line 747
    move-result-object v2

    .line 748
    invoke-static {v11, v1, v2, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 749
    .line 750
    .line 751
    :cond_15
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->K()Ljava/lang/String;

    .line 752
    .line 753
    .line 754
    move-result-object v1

    .line 755
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 756
    .line 757
    .line 758
    move-result v1

    .line 759
    if-nez v1, :cond_16

    .line 760
    .line 761
    const-string v1, "dl_gs"

    .line 762
    .line 763
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->K()Ljava/lang/String;

    .line 764
    .line 765
    .line 766
    move-result-object v2

    .line 767
    invoke-static {v11, v1, v2, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 768
    .line 769
    .line 770
    :cond_16
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->t()J

    .line 771
    .line 772
    .line 773
    move-result-wide v1

    .line 774
    const-wide/16 v8, 0x0

    .line 775
    .line 776
    cmp-long v1, v1, v8

    .line 777
    .line 778
    if-lez v1, :cond_17

    .line 779
    .line 780
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->t()J

    .line 781
    .line 782
    .line 783
    move-result-wide v1

    .line 784
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 785
    .line 786
    .line 787
    move-result-object v1

    .line 788
    const-string v2, "dl_ss_ts"

    .line 789
    .line 790
    invoke-static {v11, v2, v1, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 791
    .line 792
    .line 793
    :cond_17
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->R()Ljava/lang/String;

    .line 794
    .line 795
    .line 796
    move-result-object v1

    .line 797
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 798
    .line 799
    .line 800
    move-result v1

    .line 801
    if-nez v1, :cond_18

    .line 802
    .line 803
    const-string v1, "mr_gclid"

    .line 804
    .line 805
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->R()Ljava/lang/String;

    .line 806
    .line 807
    .line 808
    move-result-object v2

    .line 809
    invoke-static {v11, v1, v2, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 810
    .line 811
    .line 812
    :cond_18
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->Q()Ljava/lang/String;

    .line 813
    .line 814
    .line 815
    move-result-object v1

    .line 816
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 817
    .line 818
    .line 819
    move-result v1

    .line 820
    if-nez v1, :cond_19

    .line 821
    .line 822
    const-string v1, "mr_gbraid"

    .line 823
    .line 824
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->Q()Ljava/lang/String;

    .line 825
    .line 826
    .line 827
    move-result-object v2

    .line 828
    invoke-static {v11, v1, v2, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 829
    .line 830
    .line 831
    :cond_19
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->P()Ljava/lang/String;

    .line 832
    .line 833
    .line 834
    move-result-object v1

    .line 835
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 836
    .line 837
    .line 838
    move-result v1

    .line 839
    if-nez v1, :cond_1a

    .line 840
    .line 841
    const-string v1, "mr_gs"

    .line 842
    .line 843
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->P()Ljava/lang/String;

    .line 844
    .line 845
    .line 846
    move-result-object v2

    .line 847
    invoke-static {v11, v1, v2, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 848
    .line 849
    .line 850
    :cond_1a
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->x()J

    .line 851
    .line 852
    .line 853
    move-result-wide v1

    .line 854
    cmp-long v1, v1, v8

    .line 855
    .line 856
    if-lez v1, :cond_1b

    .line 857
    .line 858
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/E1;->x()J

    .line 859
    .line 860
    .line 861
    move-result-wide v0

    .line 862
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 863
    .line 864
    .line 865
    move-result-object v0

    .line 866
    const-string v1, "mr_click_ts"

    .line 867
    .line 868
    invoke-static {v11, v1, v0, v4}, LRe/j4;->G(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V

    .line 869
    .line 870
    .line 871
    :cond_1b
    new-instance v0, LRe/O3;

    .line 872
    .line 873
    invoke-virtual {v11}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 874
    .line 875
    .line 876
    move-result-object v1

    .line 877
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 878
    .line 879
    .line 880
    move-result-object v1

    .line 881
    const/4 v2, 0x1

    .line 882
    invoke-direct {v0, v2, v6, v7, v1}, LRe/O3;-><init>(IJLjava/lang/String;)V

    .line 883
    .line 884
    .line 885
    return-object v0
.end method

.method public final v([BLandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Landroid/os/Parcelable;",
            ">([B",
            "Landroid/os/Parcelable$Creator<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    :try_start_0
    array-length v2, p1

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-virtual {v1, p1, v3, v2}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v3}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p2, v1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Landroid/os/Parcelable;
    :try_end_0
    .catch Loe/b$a; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 24
    .line 25
    .line 26
    return-object p1

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    goto :goto_0

    .line 29
    :catch_0
    :try_start_1
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 34
    .line 35
    const-string p1, "Failed to load parcelable from buffer"

    .line 36
    .line 37
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 41
    .line 42
    .line 43
    return-object v0

    .line 44
    :goto_0
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 45
    .line 46
    .line 47
    throw p0
.end method

.method public final w(LRe/D;)Lcom/google/android/gms/internal/measurement/J1;
    .locals 5

    .line 1
    invoke-static {}, Lcom/google/android/gms/internal/measurement/J1;->G()Lcom/google/android/gms/internal/measurement/J1$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 9
    .line 10
    check-cast v1, Lcom/google/android/gms/internal/measurement/J1;

    .line 11
    .line 12
    iget-wide v2, p1, LRe/D;->e:J

    .line 13
    .line 14
    invoke-static {v2, v3, v1}, Lcom/google/android/gms/internal/measurement/J1;->w(JLcom/google/android/gms/internal/measurement/J1;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p1, LRe/D;->f:LRe/F;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v1, v1, LRe/F;->a:Landroid/os/Bundle;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Ljava/lang/String;

    .line 43
    .line 44
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v4, v3}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-static {v3}, Lne/m;->h(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v4, v3}, LRe/j4;->J(Lcom/google/android/gms/internal/measurement/L1$a;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v4}, Lcom/google/android/gms/internal/measurement/J1$a;->m(Lcom/google/android/gms/internal/measurement/L1$a;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    iget-object p0, p1, LRe/D;->c:Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-nez p1, :cond_1

    .line 72
    .line 73
    const-string p1, "_o"

    .line 74
    .line 75
    invoke-virtual {v1, p1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-nez v1, :cond_1

    .line 80
    .line 81
    invoke-static {}, Lcom/google/android/gms/internal/measurement/L1;->H()Lcom/google/android/gms/internal/measurement/L1$a;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/measurement/L1$a;->n(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, p0}, Lcom/google/android/gms/internal/measurement/L1$a;->o(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    check-cast p0, Lcom/google/android/gms/internal/measurement/L1;

    .line 96
    .line 97
    invoke-virtual {v0, p0}, Lcom/google/android/gms/internal/measurement/J1$a;->n(Lcom/google/android/gms/internal/measurement/L1;)V

    .line 98
    .line 99
    .line 100
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    check-cast p0, Lcom/google/android/gms/internal/measurement/J1;

    .line 105
    .line 106
    return-object p0
.end method

.method public final z(Lcom/google/android/gms/internal/measurement/N1;)Ljava/lang/String;
    .locals 13

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p0, ""

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string v0, "\nbatch {\n"

    .line 7
    .line 8
    invoke-static {v0}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/N1;->I()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    const-string v1, "upload_subdomain"

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/N1;->F()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v2, v3, v1, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/N1;->H()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    const-string v1, "sgtm_join_id"

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/N1;->E()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-static {v2, v3, v1, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/N1;->G()Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :cond_3
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_38

    .line 56
    .line 57
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Lcom/google/android/gms/internal/measurement/O1;

    .line 62
    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    const/4 v2, 0x1

    .line 66
    invoke-static {v2, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 67
    .line 68
    .line 69
    const-string v3, "bundle {\n"

    .line 70
    .line 71
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->I0()Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_4

    .line 79
    .line 80
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->n1()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    const-string v4, "protocol_version"

    .line 89
    .line 90
    invoke-static {v2, v3, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 91
    .line 92
    .line 93
    :cond_4
    sget-object v3, Lcom/google/android/gms/internal/measurement/F5;->b:Lcom/google/android/gms/internal/measurement/F5;

    .line 94
    .line 95
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/F5;->get()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    iget-object v3, p0, LRe/u1;->a:LRe/R0;

    .line 99
    .line 100
    iget-object v4, v3, LRe/R0;->g:LRe/j;

    .line 101
    .line 102
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    sget-object v6, LRe/I;->K0:LRe/S;

    .line 107
    .line 108
    invoke-virtual {v4, v5, v6}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-eqz v4, :cond_5

    .line 113
    .line 114
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->L0()Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    if-eqz v4, :cond_5

    .line 119
    .line 120
    const-string v4, "session_stitching_token"

    .line 121
    .line 122
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->Y()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 127
    .line 128
    .line 129
    :cond_5
    const-string v4, "platform"

    .line 130
    .line 131
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->W()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->D0()Z

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    if-eqz v4, :cond_6

    .line 143
    .line 144
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->a2()J

    .line 145
    .line 146
    .line 147
    move-result-wide v4

    .line 148
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    const-string v5, "gmp_version"

    .line 153
    .line 154
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 155
    .line 156
    .line 157
    :cond_6
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->Y0()Z

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    if-eqz v4, :cond_7

    .line 162
    .line 163
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->m2()J

    .line 164
    .line 165
    .line 166
    move-result-wide v4

    .line 167
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    const-string v5, "uploading_gmp_version"

    .line 172
    .line 173
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 174
    .line 175
    .line 176
    :cond_7
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->B0()Z

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    if-eqz v4, :cond_8

    .line 181
    .line 182
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->T1()J

    .line 183
    .line 184
    .line 185
    move-result-wide v4

    .line 186
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    const-string v5, "dynamite_version"

    .line 191
    .line 192
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 193
    .line 194
    .line 195
    :cond_8
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->u0()Z

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    if-eqz v4, :cond_9

    .line 200
    .line 201
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->L1()J

    .line 202
    .line 203
    .line 204
    move-result-wide v4

    .line 205
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    const-string v5, "config_version"

    .line 210
    .line 211
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 212
    .line 213
    .line 214
    :cond_9
    const-string v4, "gmp_app_id"

    .line 215
    .line 216
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->T()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 221
    .line 222
    .line 223
    const-string v4, "admob_app_id"

    .line 224
    .line 225
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->I()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 230
    .line 231
    .line 232
    const-string v4, "app_id"

    .line 233
    .line 234
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 239
    .line 240
    .line 241
    const-string v4, "app_version"

    .line 242
    .line 243
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->M()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v5

    .line 247
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->q0()Z

    .line 251
    .line 252
    .line 253
    move-result v4

    .line 254
    if-eqz v4, :cond_a

    .line 255
    .line 256
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->i0()I

    .line 257
    .line 258
    .line 259
    move-result v4

    .line 260
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    const-string v5, "app_version_major"

    .line 265
    .line 266
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 267
    .line 268
    .line 269
    :cond_a
    const-string v4, "firebase_instance_id"

    .line 270
    .line 271
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->S()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v5

    .line 275
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->z0()Z

    .line 279
    .line 280
    .line 281
    move-result v4

    .line 282
    if-eqz v4, :cond_b

    .line 283
    .line 284
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->P1()J

    .line 285
    .line 286
    .line 287
    move-result-wide v4

    .line 288
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 289
    .line 290
    .line 291
    move-result-object v4

    .line 292
    const-string v5, "dev_cert_hash"

    .line 293
    .line 294
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 295
    .line 296
    .line 297
    :cond_b
    const-string v4, "app_store"

    .line 298
    .line 299
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->L()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->X0()Z

    .line 307
    .line 308
    .line 309
    move-result v4

    .line 310
    if-eqz v4, :cond_c

    .line 311
    .line 312
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->k2()J

    .line 313
    .line 314
    .line 315
    move-result-wide v4

    .line 316
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    const-string v5, "upload_timestamp_millis"

    .line 321
    .line 322
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 323
    .line 324
    .line 325
    :cond_c
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->N0()Z

    .line 326
    .line 327
    .line 328
    move-result v4

    .line 329
    if-eqz v4, :cond_d

    .line 330
    .line 331
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->g2()J

    .line 332
    .line 333
    .line 334
    move-result-wide v4

    .line 335
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    const-string v5, "start_timestamp_millis"

    .line 340
    .line 341
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 342
    .line 343
    .line 344
    :cond_d
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->C0()Z

    .line 345
    .line 346
    .line 347
    move-result v4

    .line 348
    if-eqz v4, :cond_e

    .line 349
    .line 350
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->X1()J

    .line 351
    .line 352
    .line 353
    move-result-wide v4

    .line 354
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 355
    .line 356
    .line 357
    move-result-object v4

    .line 358
    const-string v5, "end_timestamp_millis"

    .line 359
    .line 360
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 361
    .line 362
    .line 363
    :cond_e
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->H0()Z

    .line 364
    .line 365
    .line 366
    move-result v4

    .line 367
    if-eqz v4, :cond_f

    .line 368
    .line 369
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->e2()J

    .line 370
    .line 371
    .line 372
    move-result-wide v4

    .line 373
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 374
    .line 375
    .line 376
    move-result-object v4

    .line 377
    const-string v5, "previous_bundle_start_timestamp_millis"

    .line 378
    .line 379
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 380
    .line 381
    .line 382
    :cond_f
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->G0()Z

    .line 383
    .line 384
    .line 385
    move-result v4

    .line 386
    if-eqz v4, :cond_10

    .line 387
    .line 388
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->c2()J

    .line 389
    .line 390
    .line 391
    move-result-wide v4

    .line 392
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    const-string v5, "previous_bundle_end_timestamp_millis"

    .line 397
    .line 398
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 399
    .line 400
    .line 401
    :cond_10
    const-string v4, "app_instance_id"

    .line 402
    .line 403
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->K()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v5

    .line 407
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 408
    .line 409
    .line 410
    const-string v4, "resettable_device_id"

    .line 411
    .line 412
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->X()Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v5

    .line 416
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 417
    .line 418
    .line 419
    const-string v4, "ds_id"

    .line 420
    .line 421
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->R()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v5

    .line 425
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->F0()Z

    .line 429
    .line 430
    .line 431
    move-result v4

    .line 432
    if-eqz v4, :cond_11

    .line 433
    .line 434
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->f0()Z

    .line 435
    .line 436
    .line 437
    move-result v4

    .line 438
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 439
    .line 440
    .line 441
    move-result-object v4

    .line 442
    const-string v5, "limited_ad_tracking"

    .line 443
    .line 444
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 445
    .line 446
    .line 447
    :cond_11
    const-string v4, "os_version"

    .line 448
    .line 449
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->V()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v5

    .line 453
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 454
    .line 455
    .line 456
    const-string v4, "device_model"

    .line 457
    .line 458
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->Q()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v5

    .line 462
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 463
    .line 464
    .line 465
    const-string v4, "user_default_language"

    .line 466
    .line 467
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->Z()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v5

    .line 471
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 472
    .line 473
    .line 474
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->P0()Z

    .line 475
    .line 476
    .line 477
    move-result v4

    .line 478
    if-eqz v4, :cond_12

    .line 479
    .line 480
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->x1()I

    .line 481
    .line 482
    .line 483
    move-result v4

    .line 484
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 485
    .line 486
    .line 487
    move-result-object v4

    .line 488
    const-string v5, "time_zone_offset_minutes"

    .line 489
    .line 490
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 491
    .line 492
    .line 493
    :cond_12
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->t0()Z

    .line 494
    .line 495
    .line 496
    move-result v4

    .line 497
    if-eqz v4, :cond_13

    .line 498
    .line 499
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->Q0()I

    .line 500
    .line 501
    .line 502
    move-result v4

    .line 503
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 504
    .line 505
    .line 506
    move-result-object v4

    .line 507
    const-string v5, "bundle_sequential_index"

    .line 508
    .line 509
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 510
    .line 511
    .line 512
    :cond_13
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->y0()Z

    .line 513
    .line 514
    .line 515
    move-result v4

    .line 516
    if-eqz v4, :cond_14

    .line 517
    .line 518
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->b1()I

    .line 519
    .line 520
    .line 521
    move-result v4

    .line 522
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 523
    .line 524
    .line 525
    move-result-object v4

    .line 526
    const-string v5, "delivery_index"

    .line 527
    .line 528
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 529
    .line 530
    .line 531
    :cond_14
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->K0()Z

    .line 532
    .line 533
    .line 534
    move-result v4

    .line 535
    if-eqz v4, :cond_15

    .line 536
    .line 537
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->g0()Z

    .line 538
    .line 539
    .line 540
    move-result v4

    .line 541
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 542
    .line 543
    .line 544
    move-result-object v4

    .line 545
    const-string v5, "service_upload"

    .line 546
    .line 547
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 548
    .line 549
    .line 550
    :cond_15
    const-string v4, "health_monitor"

    .line 551
    .line 552
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->U()Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object v5

    .line 556
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 557
    .line 558
    .line 559
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->J0()Z

    .line 560
    .line 561
    .line 562
    move-result v4

    .line 563
    if-eqz v4, :cond_16

    .line 564
    .line 565
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->s1()I

    .line 566
    .line 567
    .line 568
    move-result v4

    .line 569
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 570
    .line 571
    .line 572
    move-result-object v4

    .line 573
    const-string v5, "retry_counter"

    .line 574
    .line 575
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 576
    .line 577
    .line 578
    :cond_16
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->w0()Z

    .line 579
    .line 580
    .line 581
    move-result v4

    .line 582
    if-eqz v4, :cond_17

    .line 583
    .line 584
    const-string v4, "consent_signals"

    .line 585
    .line 586
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->O()Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    move-result-object v5

    .line 590
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 591
    .line 592
    .line 593
    :cond_17
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->E0()Z

    .line 594
    .line 595
    .line 596
    move-result v4

    .line 597
    if-eqz v4, :cond_18

    .line 598
    .line 599
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->e0()Z

    .line 600
    .line 601
    .line 602
    move-result v4

    .line 603
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 604
    .line 605
    .line 606
    move-result-object v4

    .line 607
    const-string v5, "is_dma_region"

    .line 608
    .line 609
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 610
    .line 611
    .line 612
    :cond_18
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->x0()Z

    .line 613
    .line 614
    .line 615
    move-result v4

    .line 616
    if-eqz v4, :cond_19

    .line 617
    .line 618
    const-string v4, "core_platform_services"

    .line 619
    .line 620
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->P()Ljava/lang/String;

    .line 621
    .line 622
    .line 623
    move-result-object v5

    .line 624
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 625
    .line 626
    .line 627
    :cond_19
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->v0()Z

    .line 628
    .line 629
    .line 630
    move-result v4

    .line 631
    if-eqz v4, :cond_1a

    .line 632
    .line 633
    const-string v4, "consent_diagnostics"

    .line 634
    .line 635
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->N()Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    move-result-object v5

    .line 639
    invoke-static {v2, v5, v4, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 640
    .line 641
    .line 642
    :cond_1a
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->O0()Z

    .line 643
    .line 644
    .line 645
    move-result v4

    .line 646
    if-eqz v4, :cond_1b

    .line 647
    .line 648
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->i2()J

    .line 649
    .line 650
    .line 651
    move-result-wide v4

    .line 652
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 653
    .line 654
    .line 655
    move-result-object v4

    .line 656
    const-string v5, "target_os_version"

    .line 657
    .line 658
    invoke-static {v2, v4, v5, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 659
    .line 660
    .line 661
    :cond_1b
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 662
    .line 663
    .line 664
    iget-object v4, v3, LRe/R0;->g:LRe/j;

    .line 665
    .line 666
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 667
    .line 668
    .line 669
    move-result-object v5

    .line 670
    sget-object v6, LRe/I;->U0:LRe/S;

    .line 671
    .line 672
    invoke-virtual {v4, v5, v6}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 673
    .line 674
    .line 675
    move-result v4

    .line 676
    const-string v5, "}\n"

    .line 677
    .line 678
    const/4 v6, 0x2

    .line 679
    if-eqz v4, :cond_1c

    .line 680
    .line 681
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->t()I

    .line 682
    .line 683
    .line 684
    move-result v4

    .line 685
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 686
    .line 687
    .line 688
    move-result-object v4

    .line 689
    const-string v7, "ad_services_version"

    .line 690
    .line 691
    invoke-static {v2, v4, v7, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 692
    .line 693
    .line 694
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->r0()Z

    .line 695
    .line 696
    .line 697
    move-result v4

    .line 698
    if-eqz v4, :cond_1c

    .line 699
    .line 700
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->o2()Lcom/google/android/gms/internal/measurement/G1;

    .line 701
    .line 702
    .line 703
    move-result-object v4

    .line 704
    if-eqz v4, :cond_1c

    .line 705
    .line 706
    invoke-static {v6, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 707
    .line 708
    .line 709
    const-string v7, "attribution_eligibility_status {\n"

    .line 710
    .line 711
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 712
    .line 713
    .line 714
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/G1;->E()Z

    .line 715
    .line 716
    .line 717
    move-result v7

    .line 718
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 719
    .line 720
    .line 721
    move-result-object v7

    .line 722
    const-string v8, "eligible"

    .line 723
    .line 724
    invoke-static {v6, v7, v8, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 725
    .line 726
    .line 727
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/G1;->H()Z

    .line 728
    .line 729
    .line 730
    move-result v7

    .line 731
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 732
    .line 733
    .line 734
    move-result-object v7

    .line 735
    const-string v8, "no_access_adservices_attribution_permission"

    .line 736
    .line 737
    invoke-static {v6, v7, v8, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 738
    .line 739
    .line 740
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/G1;->I()Z

    .line 741
    .line 742
    .line 743
    move-result v7

    .line 744
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 745
    .line 746
    .line 747
    move-result-object v7

    .line 748
    const-string v8, "pre_r"

    .line 749
    .line 750
    invoke-static {v6, v7, v8, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 751
    .line 752
    .line 753
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/G1;->J()Z

    .line 754
    .line 755
    .line 756
    move-result v7

    .line 757
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 758
    .line 759
    .line 760
    move-result-object v7

    .line 761
    const-string v8, "r_extensions_too_old"

    .line 762
    .line 763
    invoke-static {v6, v7, v8, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 764
    .line 765
    .line 766
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/G1;->C()Z

    .line 767
    .line 768
    .line 769
    move-result v7

    .line 770
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 771
    .line 772
    .line 773
    move-result-object v7

    .line 774
    const-string v8, "adservices_extension_too_old"

    .line 775
    .line 776
    invoke-static {v6, v7, v8, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 777
    .line 778
    .line 779
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/G1;->A()Z

    .line 780
    .line 781
    .line 782
    move-result v7

    .line 783
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 784
    .line 785
    .line 786
    move-result-object v7

    .line 787
    const-string v8, "ad_storage_not_allowed"

    .line 788
    .line 789
    invoke-static {v6, v7, v8, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 790
    .line 791
    .line 792
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/G1;->G()Z

    .line 793
    .line 794
    .line 795
    move-result v4

    .line 796
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 797
    .line 798
    .line 799
    move-result-object v4

    .line 800
    const-string v7, "measurement_manager_disabled"

    .line 801
    .line 802
    invoke-static {v6, v4, v7, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 803
    .line 804
    .line 805
    invoke-static {v6, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 806
    .line 807
    .line 808
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 809
    .line 810
    .line 811
    :cond_1c
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->h0()Z

    .line 812
    .line 813
    .line 814
    move-result v4

    .line 815
    if-eqz v4, :cond_25

    .line 816
    .line 817
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->n2()Lcom/google/android/gms/internal/measurement/E1;

    .line 818
    .line 819
    .line 820
    move-result-object v4

    .line 821
    invoke-static {v6, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 822
    .line 823
    .line 824
    const-string v7, "ad_campaign_info {\n"

    .line 825
    .line 826
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 827
    .line 828
    .line 829
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->U()Z

    .line 830
    .line 831
    .line 832
    move-result v7

    .line 833
    if-eqz v7, :cond_1d

    .line 834
    .line 835
    const-string v7, "deep_link_gclid"

    .line 836
    .line 837
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->O()Ljava/lang/String;

    .line 838
    .line 839
    .line 840
    move-result-object v8

    .line 841
    invoke-static {v6, v8, v7, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 842
    .line 843
    .line 844
    :cond_1d
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->T()Z

    .line 845
    .line 846
    .line 847
    move-result v7

    .line 848
    if-eqz v7, :cond_1e

    .line 849
    .line 850
    const-string v7, "deep_link_gbraid"

    .line 851
    .line 852
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->N()Ljava/lang/String;

    .line 853
    .line 854
    .line 855
    move-result-object v8

    .line 856
    invoke-static {v6, v8, v7, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 857
    .line 858
    .line 859
    :cond_1e
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->S()Z

    .line 860
    .line 861
    .line 862
    move-result v7

    .line 863
    if-eqz v7, :cond_1f

    .line 864
    .line 865
    const-string v7, "deep_link_gad_source"

    .line 866
    .line 867
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->K()Ljava/lang/String;

    .line 868
    .line 869
    .line 870
    move-result-object v8

    .line 871
    invoke-static {v6, v8, v7, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 872
    .line 873
    .line 874
    :cond_1f
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->V()Z

    .line 875
    .line 876
    .line 877
    move-result v7

    .line 878
    if-eqz v7, :cond_20

    .line 879
    .line 880
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->t()J

    .line 881
    .line 882
    .line 883
    move-result-wide v7

    .line 884
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 885
    .line 886
    .line 887
    move-result-object v7

    .line 888
    const-string v8, "deep_link_session_millis"

    .line 889
    .line 890
    invoke-static {v6, v7, v8, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 891
    .line 892
    .line 893
    :cond_20
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->Z()Z

    .line 894
    .line 895
    .line 896
    move-result v7

    .line 897
    if-eqz v7, :cond_21

    .line 898
    .line 899
    const-string v7, "market_referrer_gclid"

    .line 900
    .line 901
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->R()Ljava/lang/String;

    .line 902
    .line 903
    .line 904
    move-result-object v8

    .line 905
    invoke-static {v6, v8, v7, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 906
    .line 907
    .line 908
    :cond_21
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->Y()Z

    .line 909
    .line 910
    .line 911
    move-result v7

    .line 912
    if-eqz v7, :cond_22

    .line 913
    .line 914
    const-string v7, "market_referrer_gbraid"

    .line 915
    .line 916
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->Q()Ljava/lang/String;

    .line 917
    .line 918
    .line 919
    move-result-object v8

    .line 920
    invoke-static {v6, v8, v7, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 921
    .line 922
    .line 923
    :cond_22
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->X()Z

    .line 924
    .line 925
    .line 926
    move-result v7

    .line 927
    if-eqz v7, :cond_23

    .line 928
    .line 929
    const-string v7, "market_referrer_gad_source"

    .line 930
    .line 931
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->P()Ljava/lang/String;

    .line 932
    .line 933
    .line 934
    move-result-object v8

    .line 935
    invoke-static {v6, v8, v7, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 936
    .line 937
    .line 938
    :cond_23
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->W()Z

    .line 939
    .line 940
    .line 941
    move-result v7

    .line 942
    if-eqz v7, :cond_24

    .line 943
    .line 944
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/E1;->x()J

    .line 945
    .line 946
    .line 947
    move-result-wide v7

    .line 948
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 949
    .line 950
    .line 951
    move-result-object v4

    .line 952
    const-string v7, "market_referrer_click_millis"

    .line 953
    .line 954
    invoke-static {v6, v4, v7, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 955
    .line 956
    .line 957
    :cond_24
    invoke-static {v6, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 958
    .line 959
    .line 960
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 961
    .line 962
    .line 963
    :cond_25
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->s0()Z

    .line 964
    .line 965
    .line 966
    move-result v4

    .line 967
    if-eqz v4, :cond_26

    .line 968
    .line 969
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->H1()J

    .line 970
    .line 971
    .line 972
    move-result-wide v7

    .line 973
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 974
    .line 975
    .line 976
    move-result-object v4

    .line 977
    const-string v7, "batching_timestamp_millis"

    .line 978
    .line 979
    invoke-static {v2, v4, v7, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 980
    .line 981
    .line 982
    :cond_26
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->M0()Z

    .line 983
    .line 984
    .line 985
    move-result v4

    .line 986
    if-eqz v4, :cond_27

    .line 987
    .line 988
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->r2()Lcom/google/android/gms/internal/measurement/S1;

    .line 989
    .line 990
    .line 991
    move-result-object v4

    .line 992
    invoke-static {v6, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 993
    .line 994
    .line 995
    const-string v7, "sgtm_diagnostics {\n"

    .line 996
    .line 997
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 998
    .line 999
    .line 1000
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/S1;->z()Lcom/google/android/gms/internal/measurement/S1$d;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v7

    .line 1004
    invoke-virtual {v7}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v7

    .line 1008
    const-string v8, "upload_type"

    .line 1009
    .line 1010
    invoke-static {v6, v7, v8, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1011
    .line 1012
    .line 1013
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/S1;->x()Lcom/google/android/gms/internal/measurement/S1$b;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v7

    .line 1017
    invoke-virtual {v7}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v7

    .line 1021
    const-string v8, "client_upload_eligibility"

    .line 1022
    .line 1023
    invoke-static {v6, v7, v8, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1024
    .line 1025
    .line 1026
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/S1;->y()Lcom/google/android/gms/internal/measurement/S1$c;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v4

    .line 1030
    invoke-virtual {v4}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v4

    .line 1034
    const-string v7, "service_upload_eligibility"

    .line 1035
    .line 1036
    invoke-static {v6, v4, v7, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1037
    .line 1038
    .line 1039
    invoke-static {v6, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1043
    .line 1044
    .line 1045
    :cond_27
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->c0()Lcom/google/android/gms/internal/measurement/C3;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v4

    .line 1049
    const-string v7, "name"

    .line 1050
    .line 1051
    if-eqz v4, :cond_2c

    .line 1052
    .line 1053
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v4

    .line 1057
    :cond_28
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1058
    .line 1059
    .line 1060
    move-result v8

    .line 1061
    if-eqz v8, :cond_2c

    .line 1062
    .line 1063
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v8

    .line 1067
    check-cast v8, Lcom/google/android/gms/internal/measurement/T1;

    .line 1068
    .line 1069
    if-eqz v8, :cond_28

    .line 1070
    .line 1071
    invoke-static {v6, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 1072
    .line 1073
    .line 1074
    const-string v9, "user_property {\n"

    .line 1075
    .line 1076
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1077
    .line 1078
    .line 1079
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/T1;->M()Z

    .line 1080
    .line 1081
    .line 1082
    move-result v9

    .line 1083
    const/4 v10, 0x0

    .line 1084
    if-eqz v9, :cond_29

    .line 1085
    .line 1086
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/T1;->E()J

    .line 1087
    .line 1088
    .line 1089
    move-result-wide v11

    .line 1090
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v9

    .line 1094
    goto :goto_2

    .line 1095
    :cond_29
    move-object v9, v10

    .line 1096
    :goto_2
    const-string v11, "set_timestamp_millis"

    .line 1097
    .line 1098
    invoke-static {v6, v9, v11, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1099
    .line 1100
    .line 1101
    iget-object v9, v3, LRe/R0;->y:LRe/f0;

    .line 1102
    .line 1103
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/T1;->H()Ljava/lang/String;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v11

    .line 1107
    invoke-virtual {v9, v11}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v9

    .line 1111
    invoke-static {v6, v9, v7, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1112
    .line 1113
    .line 1114
    const-string v9, "string_value"

    .line 1115
    .line 1116
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/T1;->I()Ljava/lang/String;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v11

    .line 1120
    invoke-static {v6, v11, v9, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1121
    .line 1122
    .line 1123
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/T1;->L()Z

    .line 1124
    .line 1125
    .line 1126
    move-result v9

    .line 1127
    if-eqz v9, :cond_2a

    .line 1128
    .line 1129
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/T1;->C()J

    .line 1130
    .line 1131
    .line 1132
    move-result-wide v11

    .line 1133
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v9

    .line 1137
    goto :goto_3

    .line 1138
    :cond_2a
    move-object v9, v10

    .line 1139
    :goto_3
    const-string v11, "int_value"

    .line 1140
    .line 1141
    invoke-static {v6, v9, v11, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1142
    .line 1143
    .line 1144
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/T1;->J()Z

    .line 1145
    .line 1146
    .line 1147
    move-result v9

    .line 1148
    if-eqz v9, :cond_2b

    .line 1149
    .line 1150
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/T1;->t()D

    .line 1151
    .line 1152
    .line 1153
    move-result-wide v8

    .line 1154
    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v10

    .line 1158
    :cond_2b
    const-string v8, "double_value"

    .line 1159
    .line 1160
    invoke-static {v6, v10, v8, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1161
    .line 1162
    .line 1163
    invoke-static {v6, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 1164
    .line 1165
    .line 1166
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1167
    .line 1168
    .line 1169
    goto :goto_1

    .line 1170
    :cond_2c
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->a0()Lcom/google/android/gms/internal/measurement/C3;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v4

    .line 1174
    if-eqz v4, :cond_31

    .line 1175
    .line 1176
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1177
    .line 1178
    .line 1179
    move-result-object v4

    .line 1180
    :cond_2d
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1181
    .line 1182
    .line 1183
    move-result v8

    .line 1184
    if-eqz v8, :cond_31

    .line 1185
    .line 1186
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1187
    .line 1188
    .line 1189
    move-result-object v8

    .line 1190
    check-cast v8, Lcom/google/android/gms/internal/measurement/H1;

    .line 1191
    .line 1192
    if-eqz v8, :cond_2d

    .line 1193
    .line 1194
    invoke-static {v6, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 1195
    .line 1196
    .line 1197
    const-string v9, "audience_membership {\n"

    .line 1198
    .line 1199
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1200
    .line 1201
    .line 1202
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/H1;->D()Z

    .line 1203
    .line 1204
    .line 1205
    move-result v9

    .line 1206
    if-eqz v9, :cond_2e

    .line 1207
    .line 1208
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/H1;->t()I

    .line 1209
    .line 1210
    .line 1211
    move-result v9

    .line 1212
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v9

    .line 1216
    const-string v10, "audience_id"

    .line 1217
    .line 1218
    invoke-static {v6, v9, v10, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1219
    .line 1220
    .line 1221
    :cond_2e
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/H1;->E()Z

    .line 1222
    .line 1223
    .line 1224
    move-result v9

    .line 1225
    if-eqz v9, :cond_2f

    .line 1226
    .line 1227
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/H1;->C()Z

    .line 1228
    .line 1229
    .line 1230
    move-result v9

    .line 1231
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1232
    .line 1233
    .line 1234
    move-result-object v9

    .line 1235
    const-string v10, "new_audience"

    .line 1236
    .line 1237
    invoke-static {v6, v9, v10, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1238
    .line 1239
    .line 1240
    :cond_2f
    const-string v9, "current_data"

    .line 1241
    .line 1242
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/H1;->A()Lcom/google/android/gms/internal/measurement/Q1;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v10

    .line 1246
    invoke-static {v0, v9, v10}, LRe/j4;->O(Ljava/lang/StringBuilder;Ljava/lang/String;Lcom/google/android/gms/internal/measurement/Q1;)V

    .line 1247
    .line 1248
    .line 1249
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/H1;->F()Z

    .line 1250
    .line 1251
    .line 1252
    move-result v9

    .line 1253
    if-eqz v9, :cond_30

    .line 1254
    .line 1255
    const-string v9, "previous_data"

    .line 1256
    .line 1257
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/H1;->B()Lcom/google/android/gms/internal/measurement/Q1;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v8

    .line 1261
    invoke-static {v0, v9, v8}, LRe/j4;->O(Ljava/lang/StringBuilder;Ljava/lang/String;Lcom/google/android/gms/internal/measurement/Q1;)V

    .line 1262
    .line 1263
    .line 1264
    :cond_30
    invoke-static {v6, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 1265
    .line 1266
    .line 1267
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1268
    .line 1269
    .line 1270
    goto :goto_4

    .line 1271
    :cond_31
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/O1;->b0()Lcom/google/android/gms/internal/measurement/C3;

    .line 1272
    .line 1273
    .line 1274
    move-result-object v1

    .line 1275
    if-eqz v1, :cond_37

    .line 1276
    .line 1277
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v1

    .line 1281
    :cond_32
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1282
    .line 1283
    .line 1284
    move-result v4

    .line 1285
    if-eqz v4, :cond_37

    .line 1286
    .line 1287
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1288
    .line 1289
    .line 1290
    move-result-object v4

    .line 1291
    check-cast v4, Lcom/google/android/gms/internal/measurement/J1;

    .line 1292
    .line 1293
    if-eqz v4, :cond_32

    .line 1294
    .line 1295
    invoke-static {v6, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 1296
    .line 1297
    .line 1298
    const-string v8, "event {\n"

    .line 1299
    .line 1300
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1301
    .line 1302
    .line 1303
    iget-object v8, v3, LRe/R0;->y:LRe/f0;

    .line 1304
    .line 1305
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    .line 1306
    .line 1307
    .line 1308
    move-result-object v9

    .line 1309
    invoke-virtual {v8, v9}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 1310
    .line 1311
    .line 1312
    move-result-object v8

    .line 1313
    invoke-static {v6, v8, v7, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1314
    .line 1315
    .line 1316
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/J1;->M()Z

    .line 1317
    .line 1318
    .line 1319
    move-result v8

    .line 1320
    if-eqz v8, :cond_33

    .line 1321
    .line 1322
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/J1;->F()J

    .line 1323
    .line 1324
    .line 1325
    move-result-wide v8

    .line 1326
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1327
    .line 1328
    .line 1329
    move-result-object v8

    .line 1330
    const-string v9, "timestamp_millis"

    .line 1331
    .line 1332
    invoke-static {v6, v8, v9, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1333
    .line 1334
    .line 1335
    :cond_33
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/J1;->L()Z

    .line 1336
    .line 1337
    .line 1338
    move-result v8

    .line 1339
    if-eqz v8, :cond_34

    .line 1340
    .line 1341
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/J1;->E()J

    .line 1342
    .line 1343
    .line 1344
    move-result-wide v8

    .line 1345
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1346
    .line 1347
    .line 1348
    move-result-object v8

    .line 1349
    const-string v9, "previous_timestamp_millis"

    .line 1350
    .line 1351
    invoke-static {v6, v8, v9, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1352
    .line 1353
    .line 1354
    :cond_34
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/J1;->K()Z

    .line 1355
    .line 1356
    .line 1357
    move-result v8

    .line 1358
    if-eqz v8, :cond_35

    .line 1359
    .line 1360
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/J1;->t()I

    .line 1361
    .line 1362
    .line 1363
    move-result v8

    .line 1364
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1365
    .line 1366
    .line 1367
    move-result-object v8

    .line 1368
    const-string v9, "count"

    .line 1369
    .line 1370
    invoke-static {v6, v8, v9, v0}, LRe/j4;->E(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    .line 1371
    .line 1372
    .line 1373
    :cond_35
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/J1;->C()I

    .line 1374
    .line 1375
    .line 1376
    move-result v8

    .line 1377
    if-eqz v8, :cond_36

    .line 1378
    .line 1379
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/J1;->J()Lcom/google/android/gms/internal/measurement/C3;

    .line 1380
    .line 1381
    .line 1382
    move-result-object v4

    .line 1383
    invoke-virtual {p0, v0, v6, v4}, LRe/j4;->M(Ljava/lang/StringBuilder;ILcom/google/android/gms/internal/measurement/C3;)V

    .line 1384
    .line 1385
    .line 1386
    :cond_36
    invoke-static {v6, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 1387
    .line 1388
    .line 1389
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1390
    .line 1391
    .line 1392
    goto :goto_5

    .line 1393
    :cond_37
    invoke-static {v2, v0}, LRe/j4;->F(ILjava/lang/StringBuilder;)V

    .line 1394
    .line 1395
    .line 1396
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1397
    .line 1398
    .line 1399
    goto/16 :goto_0

    .line 1400
    .line 1401
    :cond_38
    const-string p0, "} // End-of-batch\n"

    .line 1402
    .line 1403
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1404
    .line 1405
    .line 1406
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1407
    .line 1408
    .line 1409
    move-result-object p0

    .line 1410
    return-object p0
.end method
