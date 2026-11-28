.class public Lr4/l;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lq4/e;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-static {}, Lq4/h;->a()Lq4/e;

    move-result-object v0

    invoke-direct {p0, v0}, Lr4/l;-><init>(Lq4/e;)V

    return-void
.end method

.method public constructor <init>(Lq4/e;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lr4/l;->a:Lq4/e;

    return-void
.end method


# virtual methods
.method public a()Lq4/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lr4/l;->a:Lq4/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lt4/D;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lr4/l;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lq4/g;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lt4/D;

    .line 10
    .line 11
    return-object p1
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Lt4/D;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/l$c;

    .line 4
    .line 5
    invoke-direct {v0, p0, p4}, Lr4/l$c;-><init>(Lr4/l;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/l$d;

    .line 9
    .line 10
    invoke-direct {v1, p0, p4}, Lr4/l$d;-><init>(Lr4/l;Lq4/a;)V

    .line 11
    .line 12
    .line 13
    move-object v5, v0

    .line 14
    move-object v6, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    move-object v5, v0

    .line 18
    move-object v6, v5

    .line 19
    :goto_0
    move-object v1, p0

    .line 20
    move-object v2, p1

    .line 21
    move-object v3, p2

    .line 22
    move-object v4, p3

    .line 23
    invoke-virtual/range {v1 .. v6}, Lr4/l;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, Lr4/l$e;

    .line 28
    .line 29
    invoke-direct {p2, p0}, Lr4/l$e;-><init>(Lr4/l;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget-object p3, p0, Lr4/l;->a:Lq4/e;

    .line 37
    .line 38
    invoke-virtual {p3, p1, p2, p4}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 39
    .line 40
    .line 41
    return-object p1
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    iget-object v4, v0, Lr4/l;->a:Lq4/e;

    .line 10
    .line 11
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {v4, v5}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const-string v5, "/DisplayPreferences/{Id}"

    .line 20
    .line 21
    const-string v6, "\\{Id\\}"

    .line 22
    .line 23
    invoke-virtual {v5, v6, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    new-instance v10, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v11, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    iget-object v4, v0, Lr4/l;->a:Lq4/e;

    .line 40
    .line 41
    const-string v5, "UserId"

    .line 42
    .line 43
    invoke-virtual {v4, v5, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 48
    .line 49
    .line 50
    :cond_0
    if-eqz v2, :cond_1

    .line 51
    .line 52
    iget-object v1, v0, Lr4/l;->a:Lq4/e;

    .line 53
    .line 54
    const-string v4, "Client"

    .line 55
    .line 56
    invoke-virtual {v1, v4, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 61
    .line 62
    .line 63
    :cond_1
    new-instance v13, Ljava/util/HashMap;

    .line 64
    .line 65
    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    .line 66
    .line 67
    .line 68
    new-instance v14, Ljava/util/HashMap;

    .line 69
    .line 70
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v1, "application/json"

    .line 74
    .line 75
    const-string v2, "application/xml"

    .line 76
    .line 77
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    iget-object v2, v0, Lr4/l;->a:Lq4/e;

    .line 82
    .line 83
    invoke-virtual {v2, v1}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    if-eqz v1, :cond_2

    .line 88
    .line 89
    const-string v2, "Accept"

    .line 90
    .line 91
    invoke-interface {v13, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    :cond_2
    const/4 v1, 0x0

    .line 95
    new-array v1, v1, [Ljava/lang/String;

    .line 96
    .line 97
    iget-object v2, v0, Lr4/l;->a:Lq4/e;

    .line 98
    .line 99
    invoke-virtual {v2, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    const-string v2, "Content-Type"

    .line 104
    .line 105
    invoke-interface {v13, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    if-eqz v3, :cond_3

    .line 109
    .line 110
    iget-object v1, v0, Lr4/l;->a:Lq4/e;

    .line 111
    .line 112
    invoke-virtual {v1}, Lq4/e;->u()Lb9/w;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    new-instance v2, Lr4/l$a;

    .line 121
    .line 122
    invoke-direct {v2, v0, v3}, Lr4/l$a;-><init>(Lr4/l;Lq4/l$b;)V

    .line 123
    .line 124
    .line 125
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    :cond_3
    const-string v1, "apikeyauth"

    .line 129
    .line 130
    const-string v2, "embyauth"

    .line 131
    .line 132
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v15

    .line 136
    iget-object v7, v0, Lr4/l;->a:Lq4/e;

    .line 137
    .line 138
    const-string v9, "GET"

    .line 139
    .line 140
    const/4 v12, 0x0

    .line 141
    move-object/from16 v16, p5

    .line 142
    .line 143
    invoke-virtual/range {v7 .. v16}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    return-object v1
.end method

.method public final e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    invoke-virtual/range {p0 .. p5}, Lr4/l;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance p1, Lq4/f;

    .line 13
    .line 14
    const-string p2, "Missing the required parameter \'client\' when calling getDisplaypreferencesById(Async)"

    .line 15
    .line 16
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_1
    new-instance p1, Lq4/f;

    .line 21
    .line 22
    const-string p2, "Missing the required parameter \'userId\' when calling getDisplaypreferencesById(Async)"

    .line 23
    .line 24
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_2
    new-instance p1, Lq4/f;

    .line 29
    .line 30
    const-string p2, "Missing the required parameter \'id\' when calling getDisplaypreferencesById(Async)"

    .line 31
    .line 32
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1
.end method

.method public f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Lt4/D;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, Lr4/l;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Lr4/l$b;

    .line 12
    .line 13
    invoke-direct {p2, p0}, Lr4/l$b;-><init>(Lr4/l;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-object p3, p0, Lr4/l;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {p3, p1, p2}, Lq4/e;->l(Lb9/e;Ljava/lang/reflect/Type;)Lq4/g;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public g(Lt4/D;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lr4/l;->k(Lt4/D;Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public h(Lt4/D;Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/D;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/l$g;

    .line 4
    .line 5
    invoke-direct {v0, p0, p4}, Lr4/l$g;-><init>(Lr4/l;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/l$h;

    .line 9
    .line 10
    invoke-direct {v1, p0, p4}, Lr4/l$h;-><init>(Lr4/l;Lq4/a;)V

    .line 11
    .line 12
    .line 13
    move-object v5, v0

    .line 14
    move-object v6, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    move-object v5, v0

    .line 18
    move-object v6, v5

    .line 19
    :goto_0
    move-object v1, p0

    .line 20
    move-object v2, p1

    .line 21
    move-object v3, p2

    .line 22
    move-object v4, p3

    .line 23
    invoke-virtual/range {v1 .. v6}, Lr4/l;->j(Lt4/D;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object p2, p0, Lr4/l;->a:Lq4/e;

    .line 28
    .line 29
    invoke-virtual {p2, p1, p4}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 30
    .line 31
    .line 32
    return-object p1
.end method

.method public i(Lt4/D;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    iget-object v3, v0, Lr4/l;->a:Lq4/e;

    .line 8
    .line 9
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const-string v4, "/DisplayPreferences/{DisplayPreferencesId}"

    .line 18
    .line 19
    const-string v5, "\\{DisplayPreferencesId\\}"

    .line 20
    .line 21
    invoke-virtual {v4, v5, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v7

    .line 25
    new-instance v9, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v10, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    iget-object v3, v0, Lr4/l;->a:Lq4/e;

    .line 38
    .line 39
    const-string v4, "UserId"

    .line 40
    .line 41
    invoke-virtual {v3, v4, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-interface {v9, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 46
    .line 47
    .line 48
    :cond_0
    new-instance v12, Ljava/util/HashMap;

    .line 49
    .line 50
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 51
    .line 52
    .line 53
    new-instance v13, Ljava/util/HashMap;

    .line 54
    .line 55
    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    .line 56
    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    new-array v1, v1, [Ljava/lang/String;

    .line 60
    .line 61
    iget-object v3, v0, Lr4/l;->a:Lq4/e;

    .line 62
    .line 63
    invoke-virtual {v3, v1}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    if-eqz v1, :cond_1

    .line 68
    .line 69
    const-string v3, "Accept"

    .line 70
    .line 71
    invoke-interface {v12, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    :cond_1
    const-string v1, "application/json"

    .line 75
    .line 76
    const-string v3, "application/xml"

    .line 77
    .line 78
    filled-new-array {v1, v3}, [Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iget-object v3, v0, Lr4/l;->a:Lq4/e;

    .line 83
    .line 84
    invoke-virtual {v3, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    const-string v3, "Content-Type"

    .line 89
    .line 90
    invoke-interface {v12, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    if-eqz v2, :cond_2

    .line 94
    .line 95
    iget-object v1, v0, Lr4/l;->a:Lq4/e;

    .line 96
    .line 97
    invoke-virtual {v1}, Lq4/e;->u()Lb9/w;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    new-instance v3, Lr4/l$f;

    .line 106
    .line 107
    invoke-direct {v3, v0, v2}, Lr4/l$f;-><init>(Lr4/l;Lq4/l$b;)V

    .line 108
    .line 109
    .line 110
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    :cond_2
    const-string v1, "apikeyauth"

    .line 114
    .line 115
    const-string v2, "embyauth"

    .line 116
    .line 117
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v14

    .line 121
    iget-object v6, v0, Lr4/l;->a:Lq4/e;

    .line 122
    .line 123
    const-string v8, "POST"

    .line 124
    .line 125
    move-object/from16 v11, p1

    .line 126
    .line 127
    move-object/from16 v15, p5

    .line 128
    .line 129
    invoke-virtual/range {v6 .. v15}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    return-object v1
.end method

.method public final j(Lt4/D;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    invoke-virtual/range {p0 .. p5}, Lr4/l;->i(Lt4/D;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance p1, Lq4/f;

    .line 13
    .line 14
    const-string p2, "Missing the required parameter \'displayPreferencesId\' when calling postDisplaypreferencesByDisplaypreferencesid(Async)"

    .line 15
    .line 16
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_1
    new-instance p1, Lq4/f;

    .line 21
    .line 22
    const-string p2, "Missing the required parameter \'userId\' when calling postDisplaypreferencesByDisplaypreferencesid(Async)"

    .line 23
    .line 24
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_2
    new-instance p1, Lq4/f;

    .line 29
    .line 30
    const-string p2, "Missing the required parameter \'body\' when calling postDisplaypreferencesByDisplaypreferencesid(Async)"

    .line 31
    .line 32
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1
.end method

.method public k(Lt4/D;Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/D;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, Lr4/l;->j(Lt4/D;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Lr4/l;->a:Lq4/e;

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public l(Lq4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr4/l;->a:Lq4/e;

    .line 2
    .line 3
    return-void
.end method
