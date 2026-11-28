.class public Lr4/T;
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

    invoke-direct {p0, v0}, Lr4/T;-><init>(Lq4/e;)V

    return-void
.end method

.method public constructor <init>(Lq4/e;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lr4/T;->a:Lq4/e;

    return-void
.end method


# virtual methods
.method public a()Lq4/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lr4/T;->a:Lq4/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr4/T;->f(Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public c(Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/T$i;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lr4/T$i;-><init>(Lr4/T;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/T$j;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lr4/T$j;-><init>(Lr4/T;Lq4/a;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    move-object v1, v0

    .line 16
    :goto_0
    invoke-virtual {p0, p1, v0, v1}, Lr4/T;->e(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lr4/T;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public d(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    new-instance v3, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v4, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lr4/T;->a:Lq4/e;

    .line 14
    .line 15
    const-string v1, "ImageUrl"

    .line 16
    .line 17
    invoke-virtual {v0, v1, p1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {v3, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    new-instance v6, Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 27
    .line 28
    .line 29
    new-instance v7, Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    new-array v0, p1, [Ljava/lang/String;

    .line 36
    .line 37
    iget-object v1, p0, Lr4/T;->a:Lq4/e;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    const-string v1, "Accept"

    .line 46
    .line 47
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    :cond_1
    new-array p1, p1, [Ljava/lang/String;

    .line 51
    .line 52
    iget-object v0, p0, Lr4/T;->a:Lq4/e;

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const-string v0, "Content-Type"

    .line 59
    .line 60
    invoke-interface {v6, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    if-eqz p2, :cond_2

    .line 64
    .line 65
    iget-object p1, p0, Lr4/T;->a:Lq4/e;

    .line 66
    .line 67
    invoke-virtual {p1}, Lq4/e;->u()Lb9/w;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    new-instance v0, Lr4/T$h;

    .line 76
    .line 77
    invoke-direct {v0, p0, p2}, Lr4/T$h;-><init>(Lr4/T;Lq4/l$b;)V

    .line 78
    .line 79
    .line 80
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    :cond_2
    const-string p1, "apikeyauth"

    .line 84
    .line 85
    const-string p2, "embyauth"

    .line 86
    .line 87
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    iget-object v0, p0, Lr4/T;->a:Lq4/e;

    .line 92
    .line 93
    const-string v2, "GET"

    .line 94
    .line 95
    const-string v1, "/Images/Remote"

    .line 96
    .line 97
    const/4 v5, 0x0

    .line 98
    move-object v9, p3

    .line 99
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    return-object p1
.end method

.method public final e(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lr4/T;->d(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lq4/f;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'imageUrl\' when calling getImagesRemote(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public f(Ljava/lang/String;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lr4/T;->e(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lr4/T;->a:Lq4/e;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public g(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Lt4/t2;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p6}, Lr4/T;->p(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Lq4/g;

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
    check-cast p1, Lt4/t2;

    .line 10
    .line 11
    return-object p1
.end method

.method public h(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lq4/a;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/eby/io/swagger/client/model/ImageType;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Lq4/a<",
            "Lt4/t2;",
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
    move-object v9, p0

    .line 2
    move-object/from16 v10, p7

    .line 3
    .line 4
    if-eqz v10, :cond_0

    .line 5
    .line 6
    new-instance v0, Lr4/T$m;

    .line 7
    .line 8
    invoke-direct {v0, p0, v10}, Lr4/T$m;-><init>(Lr4/T;Lq4/a;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lr4/T$n;

    .line 12
    .line 13
    invoke-direct {v1, p0, v10}, Lr4/T$n;-><init>(Lr4/T;Lq4/a;)V

    .line 14
    .line 15
    .line 16
    move-object v7, v0

    .line 17
    move-object v8, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    move-object v7, v0

    .line 21
    move-object v8, v7

    .line 22
    :goto_0
    move-object v0, p0

    .line 23
    move-object v1, p1

    .line 24
    move-object v2, p2

    .line 25
    move-object v3, p3

    .line 26
    move-object v4, p4

    .line 27
    move-object/from16 v5, p5

    .line 28
    .line 29
    move-object/from16 v6, p6

    .line 30
    .line 31
    invoke-virtual/range {v0 .. v8}, Lr4/T;->o(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Lr4/T$o;

    .line 36
    .line 37
    invoke-direct {v1, p0}, Lr4/T$o;-><init>(Lr4/T;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v2, v9, Lr4/T;->a:Lq4/e;

    .line 45
    .line 46
    invoke-virtual {v2, v0, v1, v10}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 47
    .line 48
    .line 49
    return-object v0
.end method

.method public i(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 20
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
    move-object/from16 v4, p5

    .line 10
    .line 11
    move-object/from16 v5, p6

    .line 12
    .line 13
    move-object/from16 v6, p7

    .line 14
    .line 15
    iget-object v7, v0, Lr4/T;->a:Lq4/e;

    .line 16
    .line 17
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v8

    .line 21
    invoke-virtual {v7, v8}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v7

    .line 25
    const-string v8, "/Items/{Id}/RemoteImages"

    .line 26
    .line 27
    const-string v9, "\\{Id\\}"

    .line 28
    .line 29
    invoke-virtual {v8, v9, v7}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v11

    .line 33
    new-instance v13, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    new-instance v14, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    iget-object v7, v0, Lr4/T;->a:Lq4/e;

    .line 46
    .line 47
    const-string v8, "Type"

    .line 48
    .line 49
    invoke-virtual {v7, v8, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 54
    .line 55
    .line 56
    :cond_0
    if-eqz v2, :cond_1

    .line 57
    .line 58
    iget-object v1, v0, Lr4/T;->a:Lq4/e;

    .line 59
    .line 60
    const-string v7, "StartIndex"

    .line 61
    .line 62
    invoke-virtual {v1, v7, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 67
    .line 68
    .line 69
    :cond_1
    if-eqz v3, :cond_2

    .line 70
    .line 71
    iget-object v1, v0, Lr4/T;->a:Lq4/e;

    .line 72
    .line 73
    const-string v2, "Limit"

    .line 74
    .line 75
    invoke-virtual {v1, v2, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 80
    .line 81
    .line 82
    :cond_2
    if-eqz v4, :cond_3

    .line 83
    .line 84
    iget-object v1, v0, Lr4/T;->a:Lq4/e;

    .line 85
    .line 86
    const-string v2, "ProviderName"

    .line 87
    .line 88
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 93
    .line 94
    .line 95
    :cond_3
    if-eqz v5, :cond_4

    .line 96
    .line 97
    iget-object v1, v0, Lr4/T;->a:Lq4/e;

    .line 98
    .line 99
    const-string v2, "IncludeAllLanguages"

    .line 100
    .line 101
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 106
    .line 107
    .line 108
    :cond_4
    new-instance v1, Ljava/util/HashMap;

    .line 109
    .line 110
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 111
    .line 112
    .line 113
    new-instance v17, Ljava/util/HashMap;

    .line 114
    .line 115
    invoke-direct/range {v17 .. v17}, Ljava/util/HashMap;-><init>()V

    .line 116
    .line 117
    .line 118
    const-string v2, "application/json"

    .line 119
    .line 120
    const-string v3, "application/xml"

    .line 121
    .line 122
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    iget-object v3, v0, Lr4/T;->a:Lq4/e;

    .line 127
    .line 128
    invoke-virtual {v3, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    if-eqz v2, :cond_5

    .line 133
    .line 134
    const-string v3, "Accept"

    .line 135
    .line 136
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    :cond_5
    const/4 v2, 0x0

    .line 140
    new-array v2, v2, [Ljava/lang/String;

    .line 141
    .line 142
    iget-object v3, v0, Lr4/T;->a:Lq4/e;

    .line 143
    .line 144
    invoke-virtual {v3, v2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    const-string v3, "Content-Type"

    .line 149
    .line 150
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    if-eqz v6, :cond_6

    .line 154
    .line 155
    iget-object v2, v0, Lr4/T;->a:Lq4/e;

    .line 156
    .line 157
    invoke-virtual {v2}, Lq4/e;->u()Lb9/w;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {v2}, Lb9/w;->B()Ljava/util/List;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    new-instance v3, Lr4/T$k;

    .line 166
    .line 167
    invoke-direct {v3, v0, v6}, Lr4/T$k;-><init>(Lr4/T;Lq4/l$b;)V

    .line 168
    .line 169
    .line 170
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    :cond_6
    const-string v2, "apikeyauth"

    .line 174
    .line 175
    const-string v3, "embyauth"

    .line 176
    .line 177
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v18

    .line 181
    iget-object v10, v0, Lr4/T;->a:Lq4/e;

    .line 182
    .line 183
    const-string v12, "GET"

    .line 184
    .line 185
    const/4 v15, 0x0

    .line 186
    move-object/from16 v16, v1

    .line 187
    .line 188
    move-object/from16 v19, p8

    .line 189
    .line 190
    invoke-virtual/range {v10 .. v19}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    return-object v1
.end method

.method public j(Ljava/lang/String;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lt4/u0;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr4/T;->n(Ljava/lang/String;)Lq4/g;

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
    check-cast p1, Ljava/util/List;

    .line 10
    .line 11
    return-object p1
.end method

.method public k(Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Ljava/util/List<",
            "Lt4/u0;",
            ">;>;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/T$b;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lr4/T$b;-><init>(Lr4/T;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/T$c;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lr4/T$c;-><init>(Lr4/T;Lq4/a;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    move-object v1, v0

    .line 16
    :goto_0
    invoke-virtual {p0, p1, v0, v1}, Lr4/T;->m(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lr4/T$d;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lr4/T$d;-><init>(Lr4/T;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lr4/T;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v1, p1, v0, p2}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public l(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr4/T;->a:Lq4/e;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "/Items/{Id}/RemoteImages/Providers"

    .line 12
    .line 13
    const-string v1, "\\{Id\\}"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    new-instance v5, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v6, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    new-instance v8, Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    new-instance v9, Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string p1, "application/json"

    .line 40
    .line 41
    const-string v0, "application/xml"

    .line 42
    .line 43
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object v0, p0, Lr4/T;->a:Lq4/e;

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_0

    .line 54
    .line 55
    const-string v0, "Accept"

    .line 56
    .line 57
    invoke-interface {v8, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    :cond_0
    const/4 p1, 0x0

    .line 61
    new-array p1, p1, [Ljava/lang/String;

    .line 62
    .line 63
    iget-object v0, p0, Lr4/T;->a:Lq4/e;

    .line 64
    .line 65
    invoke-virtual {v0, p1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const-string v0, "Content-Type"

    .line 70
    .line 71
    invoke-interface {v8, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    if-eqz p2, :cond_1

    .line 75
    .line 76
    iget-object p1, p0, Lr4/T;->a:Lq4/e;

    .line 77
    .line 78
    invoke-virtual {p1}, Lq4/e;->u()Lb9/w;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    new-instance v0, Lr4/T$p;

    .line 87
    .line 88
    invoke-direct {v0, p0, p2}, Lr4/T$p;-><init>(Lr4/T;Lq4/l$b;)V

    .line 89
    .line 90
    .line 91
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    :cond_1
    const-string p1, "apikeyauth"

    .line 95
    .line 96
    const-string p2, "embyauth"

    .line 97
    .line 98
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v10

    .line 102
    iget-object v2, p0, Lr4/T;->a:Lq4/e;

    .line 103
    .line 104
    const-string v4, "GET"

    .line 105
    .line 106
    const/4 v7, 0x0

    .line 107
    move-object v11, p3

    .line 108
    invoke-virtual/range {v2 .. v11}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    return-object p1
.end method

.method public final m(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lr4/T;->l(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lq4/f;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getItemsByIdRemoteimagesProviders(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public n(Ljava/lang/String;)Lq4/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Ljava/util/List<",
            "Lt4/u0;",
            ">;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lr4/T;->m(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance v0, Lr4/T$a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lr4/T$a;-><init>(Lr4/T;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lr4/T;->a:Lq4/e;

    .line 16
    .line 17
    invoke-virtual {v1, p1, v0}, Lq4/e;->l(Lb9/e;Ljava/lang/reflect/Type;)Lq4/g;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final o(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p8}, Lr4/T;->i(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lq4/f;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getItemsByIdRemoteimages(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public p(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Lq4/g;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/eby/io/swagger/client/model/ImageType;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ")",
            "Lq4/g<",
            "Lt4/t2;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    const/4 v7, 0x0

    .line 2
    const/4 v8, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v4, p4

    .line 8
    move-object v5, p5

    .line 9
    move-object v6, p6

    .line 10
    invoke-virtual/range {v0 .. v8}, Lr4/T;->o(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance p2, Lr4/T$l;

    .line 15
    .line 16
    invoke-direct {p2, p0}, Lr4/T$l;-><init>(Lr4/T;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    iget-object p3, p0, Lr4/T;->a:Lq4/e;

    .line 24
    .line 25
    invoke-virtual {p3, p1, p2}, Lq4/e;->l(Lb9/e;Ljava/lang/reflect/Type;)Lq4/g;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public q(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/T;->u(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public r(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/eby/io/swagger/client/model/ImageType;",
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
    if-eqz p5, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/T$f;

    .line 4
    .line 5
    invoke-direct {v0, p0, p5}, Lr4/T$f;-><init>(Lr4/T;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/T$g;

    .line 9
    .line 10
    invoke-direct {v1, p0, p5}, Lr4/T$g;-><init>(Lr4/T;Lq4/a;)V

    .line 11
    .line 12
    .line 13
    move-object v6, v0

    .line 14
    move-object v7, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    move-object v6, v0

    .line 18
    move-object v7, v6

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
    move-object v5, p4

    .line 24
    invoke-virtual/range {v1 .. v7}, Lr4/T;->t(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object p2, p0, Lr4/T;->a:Lq4/e;

    .line 29
    .line 30
    invoke-virtual {p2, p1, p5}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 31
    .line 32
    .line 33
    return-object p1
.end method

.method public s(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 18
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
    move-object/from16 v4, p5

    .line 10
    .line 11
    iget-object v5, v0, Lr4/T;->a:Lq4/e;

    .line 12
    .line 13
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    invoke-virtual {v5, v6}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    const-string v6, "/Items/{Id}/RemoteImages/Download"

    .line 22
    .line 23
    const-string v7, "\\{Id\\}"

    .line 24
    .line 25
    invoke-virtual {v6, v7, v5}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v9

    .line 29
    new-instance v11, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    new-instance v12, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    iget-object v5, v0, Lr4/T;->a:Lq4/e;

    .line 42
    .line 43
    const-string v6, "Type"

    .line 44
    .line 45
    invoke-virtual {v5, v6, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 50
    .line 51
    .line 52
    :cond_0
    if-eqz v2, :cond_1

    .line 53
    .line 54
    iget-object v1, v0, Lr4/T;->a:Lq4/e;

    .line 55
    .line 56
    const-string v5, "ProviderName"

    .line 57
    .line 58
    invoke-virtual {v1, v5, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 63
    .line 64
    .line 65
    :cond_1
    if-eqz v3, :cond_2

    .line 66
    .line 67
    iget-object v1, v0, Lr4/T;->a:Lq4/e;

    .line 68
    .line 69
    const-string v2, "ImageUrl"

    .line 70
    .line 71
    invoke-virtual {v1, v2, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 76
    .line 77
    .line 78
    :cond_2
    new-instance v14, Ljava/util/HashMap;

    .line 79
    .line 80
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 81
    .line 82
    .line 83
    new-instance v15, Ljava/util/HashMap;

    .line 84
    .line 85
    invoke-direct {v15}, Ljava/util/HashMap;-><init>()V

    .line 86
    .line 87
    .line 88
    const/4 v1, 0x0

    .line 89
    new-array v2, v1, [Ljava/lang/String;

    .line 90
    .line 91
    iget-object v3, v0, Lr4/T;->a:Lq4/e;

    .line 92
    .line 93
    invoke-virtual {v3, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    if-eqz v2, :cond_3

    .line 98
    .line 99
    const-string v3, "Accept"

    .line 100
    .line 101
    invoke-interface {v14, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    :cond_3
    new-array v1, v1, [Ljava/lang/String;

    .line 105
    .line 106
    iget-object v2, v0, Lr4/T;->a:Lq4/e;

    .line 107
    .line 108
    invoke-virtual {v2, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    const-string v2, "Content-Type"

    .line 113
    .line 114
    invoke-interface {v14, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    if-eqz v4, :cond_4

    .line 118
    .line 119
    iget-object v1, v0, Lr4/T;->a:Lq4/e;

    .line 120
    .line 121
    invoke-virtual {v1}, Lq4/e;->u()Lb9/w;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    new-instance v2, Lr4/T$e;

    .line 130
    .line 131
    invoke-direct {v2, v0, v4}, Lr4/T$e;-><init>(Lr4/T;Lq4/l$b;)V

    .line 132
    .line 133
    .line 134
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    :cond_4
    const-string v1, "apikeyauth"

    .line 138
    .line 139
    const-string v2, "embyauth"

    .line 140
    .line 141
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v16

    .line 145
    iget-object v8, v0, Lr4/T;->a:Lq4/e;

    .line 146
    .line 147
    const-string v10, "POST"

    .line 148
    .line 149
    const/4 v13, 0x0

    .line 150
    move-object/from16 v17, p6

    .line 151
    .line 152
    invoke-virtual/range {v8 .. v17}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    return-object v1
.end method

.method public final t(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p6}, Lr4/T;->s(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance p1, Lq4/f;

    .line 11
    .line 12
    const-string p2, "Missing the required parameter \'type\' when calling postItemsByIdRemoteimagesDownload(Async)"

    .line 13
    .line 14
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    new-instance p1, Lq4/f;

    .line 19
    .line 20
    const-string p2, "Missing the required parameter \'id\' when calling postItemsByIdRemoteimagesDownload(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public u(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/eby/io/swagger/client/model/ImageType;",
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
    const/4 v5, 0x0

    .line 2
    const/4 v6, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v4, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Lr4/T;->t(Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/ImageType;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p2, p0, Lr4/T;->a:Lq4/e;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public v(Lq4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr4/T;->a:Lq4/e;

    .line 2
    .line 3
    return-void
.end method
