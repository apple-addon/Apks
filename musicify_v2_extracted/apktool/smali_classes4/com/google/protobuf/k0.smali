.class public final Lcom/google/protobuf/k0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/k0$d;,
        Lcom/google/protobuf/k0$c;,
        Lcom/google/protobuf/k0$b;,
        Lcom/google/protobuf/k0$e;
    }
.end annotation


# direct methods
.method public static a(Ljava/util/List;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-lez v2, :cond_0

    .line 27
    .line 28
    const-string v2, ", "

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public static b(Lcom/google/protobuf/j0;Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 6

    .line 1
    invoke-interface {p0}, Lcom/google/protobuf/j0;->getDescriptorForType()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->s()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/google/protobuf/q$g;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/google/protobuf/q$g;->v()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-interface {p0, v1}, Lcom/google/protobuf/j0;->hasField(Lcom/google/protobuf/q$g;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    invoke-static {p1}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    iget-object v1, v1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/google/protobuf/p$g;->getName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-interface {p0}, Lcom/google/protobuf/j0;->getAllFields()Ljava/util/Map;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Ljava/util/Map$Entry;

    .line 81
    .line 82
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Lcom/google/protobuf/q$g;

    .line 87
    .line 88
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iget-object v3, v2, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 93
    .line 94
    invoke-virtual {v3}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    sget-object v4, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 99
    .line 100
    if-ne v3, v4, :cond_2

    .line 101
    .line 102
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->i()Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-eqz v3, :cond_3

    .line 107
    .line 108
    check-cast v1, Ljava/util/List;

    .line 109
    .line 110
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    const/4 v3, 0x0

    .line 115
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-eqz v4, :cond_2

    .line 120
    .line 121
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    check-cast v4, Lcom/google/protobuf/j0;

    .line 126
    .line 127
    add-int/lit8 v5, v3, 0x1

    .line 128
    .line 129
    invoke-static {p1, v2, v3}, Lcom/google/protobuf/k0;->e(Ljava/lang/String;Lcom/google/protobuf/q$g;I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    invoke-static {v4, v3, p2}, Lcom/google/protobuf/k0;->b(Lcom/google/protobuf/j0;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 134
    .line 135
    .line 136
    move v3, v5

    .line 137
    goto :goto_2

    .line 138
    :cond_3
    invoke-interface {p0, v2}, Lcom/google/protobuf/j0;->hasField(Lcom/google/protobuf/q$g;)Z

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-eqz v3, :cond_2

    .line 143
    .line 144
    check-cast v1, Lcom/google/protobuf/j0;

    .line 145
    .line 146
    const/4 v3, -0x1

    .line 147
    invoke-static {p1, v2, v3}, Lcom/google/protobuf/k0;->e(Ljava/lang/String;Lcom/google/protobuf/q$g;I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-static {v1, v2, p2}, Lcom/google/protobuf/k0;->b(Lcom/google/protobuf/j0;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_4
    return-void
.end method

.method public static c(Lcom/google/protobuf/a;Ljava/util/Map;)I
    .locals 6

    .line 1
    invoke-interface {p0}, Lcom/google/protobuf/j0;->getDescriptorForType()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/google/protobuf/p$a;->a()Lcom/google/protobuf/p$k;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-boolean v0, v0, Lcom/google/protobuf/p$k;->c:Z

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 v1, 0x0

    .line 22
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/util/Map$Entry;

    .line 33
    .line 34
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Lcom/google/protobuf/q$g;

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    iget-object v4, v3, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 47
    .line 48
    invoke-virtual {v4}, Lcom/google/protobuf/p$g;->g()Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_0

    .line 53
    .line 54
    iget-object v4, v3, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 55
    .line 56
    sget-object v5, Lcom/google/protobuf/q$g$c;->MESSAGE:Lcom/google/protobuf/q$g$c;

    .line 57
    .line 58
    if-ne v4, v5, :cond_0

    .line 59
    .line 60
    invoke-virtual {v3}, Lcom/google/protobuf/q$g;->i()Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-nez v4, :cond_0

    .line 65
    .line 66
    iget-object v3, v3, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 67
    .line 68
    iget v3, v3, Lcom/google/protobuf/p$g;->c:I

    .line 69
    .line 70
    check-cast v2, Lcom/google/protobuf/d0;

    .line 71
    .line 72
    const/4 v4, 0x1

    .line 73
    invoke-static {v4}, Lcom/google/protobuf/k;->q(I)I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    const/4 v5, 0x2

    .line 78
    mul-int/2addr v4, v5

    .line 79
    invoke-static {v5, v3}, Lcom/google/protobuf/k;->r(II)I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    add-int/2addr v3, v4

    .line 84
    const/4 v4, 0x3

    .line 85
    invoke-static {v4, v2}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    add-int/2addr v2, v3

    .line 90
    :goto_1
    add-int/2addr v2, v1

    .line 91
    move v1, v2

    .line 92
    goto :goto_0

    .line 93
    :cond_0
    invoke-static {v3, v2}, Lcom/google/protobuf/D;->f(Lcom/google/protobuf/D$c;Ljava/lang/Object;)I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    invoke-interface {p0}, Lcom/google/protobuf/j0;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-eqz v0, :cond_2

    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/google/protobuf/M0;->a()I

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    :goto_2
    add-int/2addr p0, v1

    .line 109
    return p0

    .line 110
    :cond_2
    invoke-virtual {p0}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    goto :goto_2
.end method

.method public static d(Lcom/google/protobuf/i;Lcom/google/protobuf/M0$a;Lcom/google/protobuf/x;Lcom/google/protobuf/q$b;Lcom/google/protobuf/k0$e;I)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x3

    .line 2
    iget-object v1, p3, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 3
    .line 4
    invoke-virtual {v1}, Lcom/google/protobuf/p$a;->a()Lcom/google/protobuf/p$k;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    iget-boolean v1, v1, Lcom/google/protobuf/p$k;->c:Z

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    if-eqz v1, :cond_8

    .line 14
    .line 15
    const/16 v1, 0xb

    .line 16
    .line 17
    if-ne p5, v1, :cond_8

    .line 18
    .line 19
    move-object p5, v2

    .line 20
    move-object v0, p5

    .line 21
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/i;->F()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/16 v5, 0x10

    .line 29
    .line 30
    if-ne v1, v5, :cond_3

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/google/protobuf/i;->G()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    instance-of v4, p2, Lcom/google/protobuf/v;

    .line 39
    .line 40
    if-eqz v4, :cond_2

    .line 41
    .line 42
    move-object v0, p2

    .line 43
    check-cast v0, Lcom/google/protobuf/v;

    .line 44
    .line 45
    invoke-interface {p4, v0, p3, v1}, Lcom/google/protobuf/k0$e;->b(Lcom/google/protobuf/v;Lcom/google/protobuf/q$b;I)Lcom/google/protobuf/v$b;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :cond_2
    move v4, v1

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    const/16 v5, 0x1a

    .line 52
    .line 53
    if-ne v1, v5, :cond_5

    .line 54
    .line 55
    if-eqz v4, :cond_4

    .line 56
    .line 57
    if-eqz v0, :cond_4

    .line 58
    .line 59
    sget-object p5, Lcom/google/protobuf/x;->b:Lcom/google/protobuf/x;

    .line 60
    .line 61
    :cond_4
    invoke-virtual {p0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 62
    .line 63
    .line 64
    move-result-object p5

    .line 65
    goto :goto_0

    .line 66
    :cond_5
    invoke-virtual {p0, v1}, Lcom/google/protobuf/i;->I(I)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_0

    .line 71
    .line 72
    :goto_1
    const/16 p3, 0xc

    .line 73
    .line 74
    invoke-virtual {p0, p3}, Lcom/google/protobuf/i;->a(I)V

    .line 75
    .line 76
    .line 77
    if-eqz p5, :cond_1a

    .line 78
    .line 79
    if-eqz v4, :cond_1a

    .line 80
    .line 81
    if-eqz v0, :cond_7

    .line 82
    .line 83
    invoke-interface {p4}, Lcom/google/protobuf/k0$e;->c()Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-nez p0, :cond_6

    .line 88
    .line 89
    sget-object p0, Lcom/google/protobuf/x;->b:Lcom/google/protobuf/x;

    .line 90
    .line 91
    new-instance p0, Lcom/google/protobuf/N;

    .line 92
    .line 93
    invoke-direct {p0, p5, p2}, Lcom/google/protobuf/N;-><init>(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {p4, v2, p0}, Lcom/google/protobuf/k0$e;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;

    .line 97
    .line 98
    .line 99
    return v3

    .line 100
    :cond_6
    invoke-interface {p4, p5, p2}, Lcom/google/protobuf/k0$e;->f(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-interface {p4, v2, p0}, Lcom/google/protobuf/k0$e;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;

    .line 105
    .line 106
    .line 107
    return v3

    .line 108
    :cond_7
    if-eqz p1, :cond_1a

    .line 109
    .line 110
    sget p0, Lcom/google/protobuf/M0$b;->f:I

    .line 111
    .line 112
    new-instance p0, Lcom/google/protobuf/M0$b$a;

    .line 113
    .line 114
    invoke-direct {p0}, Lcom/google/protobuf/M0$b$a;-><init>()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, p5}, Lcom/google/protobuf/M0$b$a;->a(Lcom/google/protobuf/h;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Lcom/google/protobuf/M0$b$a;->c()Lcom/google/protobuf/M0$b;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-virtual {p1, v4, p0}, Lcom/google/protobuf/M0$a;->c(ILcom/google/protobuf/M0$b;)V

    .line 125
    .line 126
    .line 127
    return v3

    .line 128
    :cond_8
    and-int/lit8 v1, p5, 0x7

    .line 129
    .line 130
    ushr-int/lit8 v5, p5, 0x3

    .line 131
    .line 132
    iget-object v6, p3, Lcom/google/protobuf/q$b;->k:[I

    .line 133
    .line 134
    invoke-static {v6, v5}, Ljava/util/Arrays;->binarySearch([II)I

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    if-gez v6, :cond_9

    .line 139
    .line 140
    not-int v6, v6

    .line 141
    sub-int/2addr v6, v3

    .line 142
    :cond_9
    if-ltz v6, :cond_b

    .line 143
    .line 144
    iget-object v7, p3, Lcom/google/protobuf/q$b;->l:[I

    .line 145
    .line 146
    aget v6, v7, v6

    .line 147
    .line 148
    if-ge v5, v6, :cond_b

    .line 149
    .line 150
    instance-of v6, p2, Lcom/google/protobuf/v;

    .line 151
    .line 152
    if-eqz v6, :cond_c

    .line 153
    .line 154
    move-object v6, p2

    .line 155
    check-cast v6, Lcom/google/protobuf/v;

    .line 156
    .line 157
    invoke-interface {p4, v6, p3, v5}, Lcom/google/protobuf/k0$e;->b(Lcom/google/protobuf/v;Lcom/google/protobuf/q$b;I)Lcom/google/protobuf/v$b;

    .line 158
    .line 159
    .line 160
    move-result-object p3

    .line 161
    if-nez p3, :cond_a

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_a
    throw v2

    .line 165
    :cond_b
    invoke-interface {p4}, Lcom/google/protobuf/k0$e;->getContainerType()Lcom/google/protobuf/k0$e$a;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    sget-object v7, Lcom/google/protobuf/k0$e$a;->MESSAGE:Lcom/google/protobuf/k0$e$a;

    .line 170
    .line 171
    if-ne v6, v7, :cond_c

    .line 172
    .line 173
    invoke-virtual {p3, v5}, Lcom/google/protobuf/q$b;->q(I)Lcom/google/protobuf/q$g;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    :cond_c
    :goto_2
    const/4 p3, 0x2

    .line 178
    if-nez v2, :cond_e

    .line 179
    .line 180
    :cond_d
    move v1, v4

    .line 181
    move v4, v3

    .line 182
    goto :goto_3

    .line 183
    :cond_e
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->j()Lcom/google/protobuf/T0$b;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    sget-object v7, Lcom/google/protobuf/D;->d:Lcom/google/protobuf/D;

    .line 188
    .line 189
    invoke-virtual {v6}, Lcom/google/protobuf/T0$b;->e()I

    .line 190
    .line 191
    .line 192
    move-result v6

    .line 193
    if-ne v1, v6, :cond_f

    .line 194
    .line 195
    move v1, v4

    .line 196
    goto :goto_3

    .line 197
    :cond_f
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->u()Z

    .line 198
    .line 199
    .line 200
    move-result v6

    .line 201
    if-eqz v6, :cond_d

    .line 202
    .line 203
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->j()Lcom/google/protobuf/T0$b;

    .line 204
    .line 205
    .line 206
    if-ne v1, p3, :cond_d

    .line 207
    .line 208
    move v1, v3

    .line 209
    :goto_3
    if-eqz v4, :cond_11

    .line 210
    .line 211
    if-eqz p1, :cond_10

    .line 212
    .line 213
    invoke-virtual {p1, p5, p0}, Lcom/google/protobuf/M0$a;->e(ILcom/google/protobuf/i;)Z

    .line 214
    .line 215
    .line 216
    move-result p0

    .line 217
    return p0

    .line 218
    :cond_10
    invoke-virtual {p0, p5}, Lcom/google/protobuf/i;->I(I)Z

    .line 219
    .line 220
    .line 221
    move-result p0

    .line 222
    return p0

    .line 223
    :cond_11
    if-eqz v1, :cond_17

    .line 224
    .line 225
    invoke-virtual {p0}, Lcom/google/protobuf/i;->x()I

    .line 226
    .line 227
    .line 228
    move-result p2

    .line 229
    invoke-virtual {p0, p2}, Lcom/google/protobuf/i;->k(I)I

    .line 230
    .line 231
    .line 232
    move-result p2

    .line 233
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->j()Lcom/google/protobuf/T0$b;

    .line 234
    .line 235
    .line 236
    move-result-object p3

    .line 237
    sget-object p5, Lcom/google/protobuf/T0$b;->ENUM:Lcom/google/protobuf/T0$b;

    .line 238
    .line 239
    if-ne p3, p5, :cond_15

    .line 240
    .line 241
    :cond_12
    :goto_4
    invoke-virtual {p0}, Lcom/google/protobuf/i;->e()I

    .line 242
    .line 243
    .line 244
    move-result p3

    .line 245
    if-lez p3, :cond_16

    .line 246
    .line 247
    invoke-virtual {p0}, Lcom/google/protobuf/i;->o()I

    .line 248
    .line 249
    .line 250
    move-result p3

    .line 251
    iget-object p5, v2, Lcom/google/protobuf/q$g;->d:Lcom/google/protobuf/q$h;

    .line 252
    .line 253
    invoke-virtual {p5}, Lcom/google/protobuf/q$h;->r()Lcom/google/protobuf/q$h$a;

    .line 254
    .line 255
    .line 256
    move-result-object p5

    .line 257
    sget-object v0, Lcom/google/protobuf/q$h$a;->PROTO3:Lcom/google/protobuf/q$h$a;

    .line 258
    .line 259
    if-ne p5, v0, :cond_13

    .line 260
    .line 261
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->q()Lcom/google/protobuf/q$e;

    .line 262
    .line 263
    .line 264
    move-result-object p5

    .line 265
    invoke-virtual {p5, p3}, Lcom/google/protobuf/q$e;->p(I)Lcom/google/protobuf/q$f;

    .line 266
    .line 267
    .line 268
    move-result-object p3

    .line 269
    invoke-interface {p4, v2, p3}, Lcom/google/protobuf/k0$e;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;

    .line 270
    .line 271
    .line 272
    goto :goto_4

    .line 273
    :cond_13
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->q()Lcom/google/protobuf/q$e;

    .line 274
    .line 275
    .line 276
    move-result-object p5

    .line 277
    invoke-virtual {p5, p3}, Lcom/google/protobuf/q$e;->o(I)Lcom/google/protobuf/q$f;

    .line 278
    .line 279
    .line 280
    move-result-object p5

    .line 281
    if-nez p5, :cond_14

    .line 282
    .line 283
    if-eqz p1, :cond_12

    .line 284
    .line 285
    invoke-virtual {p1, v5, p3}, Lcom/google/protobuf/M0$a;->h(II)V

    .line 286
    .line 287
    .line 288
    goto :goto_4

    .line 289
    :cond_14
    invoke-interface {p4, v2, p5}, Lcom/google/protobuf/k0$e;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;

    .line 290
    .line 291
    .line 292
    goto :goto_4

    .line 293
    :cond_15
    :goto_5
    invoke-virtual {p0}, Lcom/google/protobuf/i;->e()I

    .line 294
    .line 295
    .line 296
    move-result p1

    .line 297
    if-lez p1, :cond_16

    .line 298
    .line 299
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->j()Lcom/google/protobuf/T0$b;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    invoke-interface {p4, v2}, Lcom/google/protobuf/k0$e;->d(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/T0$d;

    .line 304
    .line 305
    .line 306
    move-result-object p3

    .line 307
    invoke-static {p0, p1, p3}, Lcom/google/protobuf/T0;->a(Lcom/google/protobuf/i;Lcom/google/protobuf/T0$b;Lcom/google/protobuf/T0$d;)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object p1

    .line 311
    invoke-interface {p4, v2, p1}, Lcom/google/protobuf/k0$e;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;

    .line 312
    .line 313
    .line 314
    goto :goto_5

    .line 315
    :cond_16
    invoke-virtual {p0, p2}, Lcom/google/protobuf/i;->j(I)V

    .line 316
    .line 317
    .line 318
    return v3

    .line 319
    :cond_17
    sget-object p5, Lcom/google/protobuf/k0$a;->a:[I

    .line 320
    .line 321
    iget-object v1, v2, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 322
    .line 323
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    aget p5, p5, v1

    .line 328
    .line 329
    if-eq p5, v3, :cond_1e

    .line 330
    .line 331
    if-eq p5, p3, :cond_1d

    .line 332
    .line 333
    if-eq p5, v0, :cond_18

    .line 334
    .line 335
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->j()Lcom/google/protobuf/T0$b;

    .line 336
    .line 337
    .line 338
    move-result-object p1

    .line 339
    invoke-interface {p4, v2}, Lcom/google/protobuf/k0$e;->d(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/T0$d;

    .line 340
    .line 341
    .line 342
    move-result-object p2

    .line 343
    invoke-static {p0, p1, p2}, Lcom/google/protobuf/T0;->a(Lcom/google/protobuf/i;Lcom/google/protobuf/T0$b;Lcom/google/protobuf/T0$d;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object p0

    .line 347
    goto :goto_6

    .line 348
    :cond_18
    invoke-virtual {p0}, Lcom/google/protobuf/i;->o()I

    .line 349
    .line 350
    .line 351
    move-result p0

    .line 352
    iget-object p2, v2, Lcom/google/protobuf/q$g;->d:Lcom/google/protobuf/q$h;

    .line 353
    .line 354
    invoke-virtual {p2}, Lcom/google/protobuf/q$h;->r()Lcom/google/protobuf/q$h$a;

    .line 355
    .line 356
    .line 357
    move-result-object p2

    .line 358
    sget-object p3, Lcom/google/protobuf/q$h$a;->PROTO3:Lcom/google/protobuf/q$h$a;

    .line 359
    .line 360
    if-ne p2, p3, :cond_19

    .line 361
    .line 362
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->q()Lcom/google/protobuf/q$e;

    .line 363
    .line 364
    .line 365
    move-result-object p1

    .line 366
    invoke-virtual {p1, p0}, Lcom/google/protobuf/q$e;->p(I)Lcom/google/protobuf/q$f;

    .line 367
    .line 368
    .line 369
    move-result-object p0

    .line 370
    goto :goto_6

    .line 371
    :cond_19
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->q()Lcom/google/protobuf/q$e;

    .line 372
    .line 373
    .line 374
    move-result-object p2

    .line 375
    invoke-virtual {p2, p0}, Lcom/google/protobuf/q$e;->o(I)Lcom/google/protobuf/q$f;

    .line 376
    .line 377
    .line 378
    move-result-object p2

    .line 379
    if-nez p2, :cond_1b

    .line 380
    .line 381
    if-eqz p1, :cond_1a

    .line 382
    .line 383
    invoke-virtual {p1, v5, p0}, Lcom/google/protobuf/M0$a;->h(II)V

    .line 384
    .line 385
    .line 386
    :cond_1a
    return v3

    .line 387
    :cond_1b
    move-object p0, p2

    .line 388
    :goto_6
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->i()Z

    .line 389
    .line 390
    .line 391
    move-result p1

    .line 392
    if-eqz p1, :cond_1c

    .line 393
    .line 394
    invoke-interface {p4, v2, p0}, Lcom/google/protobuf/k0$e;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;

    .line 395
    .line 396
    .line 397
    return v3

    .line 398
    :cond_1c
    invoke-interface {p4, v2, p0}, Lcom/google/protobuf/k0$e;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/k0$e;

    .line 399
    .line 400
    .line 401
    return v3

    .line 402
    :cond_1d
    invoke-interface {p4, p0, p2, v2}, Lcom/google/protobuf/k0$e;->a(Lcom/google/protobuf/i;Lcom/google/protobuf/x;Lcom/google/protobuf/q$g;)V

    .line 403
    .line 404
    .line 405
    return v3

    .line 406
    :cond_1e
    invoke-interface {p4, p0, p2, v2}, Lcom/google/protobuf/k0$e;->e(Lcom/google/protobuf/i;Lcom/google/protobuf/x;Lcom/google/protobuf/q$g;)V

    .line 407
    .line 408
    .line 409
    return v3
.end method

.method public static e(Ljava/lang/String;Lcom/google/protobuf/q$g;I)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/p$g;->g()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const/16 p0, 0x28

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget-object p0, p1, Lcom/google/protobuf/q$g;->c:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const/16 p0, 0x29

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object p0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/google/protobuf/p$g;->getName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    :goto_0
    const/4 p0, -0x1

    .line 40
    if-eq p2, p0, :cond_1

    .line 41
    .line 42
    const/16 p0, 0x5b

    .line 43
    .line 44
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const/16 p0, 0x5d

    .line 51
    .line 52
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    :cond_1
    const/16 p0, 0x2e

    .line 56
    .line 57
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0
.end method

.method public static f(Lcom/google/protobuf/a;Ljava/util/Map;Lcom/google/protobuf/k;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lcom/google/protobuf/j0;->getDescriptorForType()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/google/protobuf/p$a;->a()Lcom/google/protobuf/p$k;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-boolean v0, v0, Lcom/google/protobuf/p$k;->c:Z

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/util/Map$Entry;

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Lcom/google/protobuf/q$g;

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    iget-object v3, v2, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 46
    .line 47
    invoke-virtual {v3}, Lcom/google/protobuf/p$g;->g()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_0

    .line 52
    .line 53
    iget-object v3, v2, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 54
    .line 55
    sget-object v4, Lcom/google/protobuf/q$g$c;->MESSAGE:Lcom/google/protobuf/q$g$c;

    .line 56
    .line 57
    if-ne v3, v4, :cond_0

    .line 58
    .line 59
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->i()Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-nez v3, :cond_0

    .line 64
    .line 65
    iget-object v2, v2, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 66
    .line 67
    iget v2, v2, Lcom/google/protobuf/p$g;->c:I

    .line 68
    .line 69
    check-cast v1, Lcom/google/protobuf/d0;

    .line 70
    .line 71
    invoke-virtual {p2, v2, v1}, Lcom/google/protobuf/k;->M(ILcom/google/protobuf/g0;)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    invoke-static {v2, v1, p2}, Lcom/google/protobuf/D;->w(Lcom/google/protobuf/D$c;Ljava/lang/Object;Lcom/google/protobuf/k;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    invoke-interface {p0}, Lcom/google/protobuf/j0;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    if-eqz v0, :cond_2

    .line 84
    .line 85
    invoke-virtual {p0, p2}, Lcom/google/protobuf/M0;->b(Lcom/google/protobuf/k;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_2
    invoke-virtual {p0, p2}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method
