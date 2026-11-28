.class public Lr4/A;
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

    invoke-direct {p0, v0}, Lr4/A;-><init>(Lq4/e;)V

    return-void
.end method

.method public constructor <init>(Lq4/e;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lr4/A;->a:Lq4/e;

    return-void
.end method


# virtual methods
.method public a()Lq4/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lr4/A;->a:Lq4/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Ljava/lang/String;Ljava/lang/Boolean;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Ljava/lang/Boolean;Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p6}, Lr4/A;->f(Ljava/lang/String;Ljava/lang/Boolean;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public c(Ljava/lang/String;Ljava/lang/Boolean;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Lq4/a;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;",
            "Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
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
    move-object v9, p0

    .line 2
    move-object/from16 v10, p7

    .line 3
    .line 4
    if-eqz v10, :cond_0

    .line 5
    .line 6
    new-instance v0, Lr4/A$b;

    .line 7
    .line 8
    invoke-direct {v0, p0, v10}, Lr4/A$b;-><init>(Lr4/A;Lq4/a;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lr4/A$c;

    .line 12
    .line 13
    invoke-direct {v1, p0, v10}, Lr4/A$c;-><init>(Lr4/A;Lq4/a;)V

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
    invoke-virtual/range {v0 .. v8}, Lr4/A;->e(Ljava/lang/String;Ljava/lang/Boolean;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v1, v9, Lr4/A;->a:Lq4/e;

    .line 36
    .line 37
    invoke-virtual {v1, v0, v10}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method public d(Ljava/lang/String;Ljava/lang/Boolean;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v7, v0, Lr4/A;->a:Lq4/e;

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
    const-string v8, "/Items/{Id}/Refresh"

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
    iget-object v7, v0, Lr4/A;->a:Lq4/e;

    .line 46
    .line 47
    const-string v8, "Recursive"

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
    iget-object v1, v0, Lr4/A;->a:Lq4/e;

    .line 59
    .line 60
    const-string v7, "MetadataRefreshMode"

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
    iget-object v1, v0, Lr4/A;->a:Lq4/e;

    .line 72
    .line 73
    const-string v2, "ImageRefreshMode"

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
    iget-object v1, v0, Lr4/A;->a:Lq4/e;

    .line 85
    .line 86
    const-string v2, "ReplaceAllMetadata"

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
    iget-object v1, v0, Lr4/A;->a:Lq4/e;

    .line 98
    .line 99
    const-string v2, "ReplaceAllImages"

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
    const/4 v2, 0x0

    .line 119
    new-array v3, v2, [Ljava/lang/String;

    .line 120
    .line 121
    iget-object v4, v0, Lr4/A;->a:Lq4/e;

    .line 122
    .line 123
    invoke-virtual {v4, v3}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    if-eqz v3, :cond_5

    .line 128
    .line 129
    const-string v4, "Accept"

    .line 130
    .line 131
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    :cond_5
    new-array v2, v2, [Ljava/lang/String;

    .line 135
    .line 136
    iget-object v3, v0, Lr4/A;->a:Lq4/e;

    .line 137
    .line 138
    invoke-virtual {v3, v2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    const-string v3, "Content-Type"

    .line 143
    .line 144
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    if-eqz v6, :cond_6

    .line 148
    .line 149
    iget-object v2, v0, Lr4/A;->a:Lq4/e;

    .line 150
    .line 151
    invoke-virtual {v2}, Lq4/e;->u()Lb9/w;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v2}, Lb9/w;->B()Ljava/util/List;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    new-instance v3, Lr4/A$a;

    .line 160
    .line 161
    invoke-direct {v3, v0, v6}, Lr4/A$a;-><init>(Lr4/A;Lq4/l$b;)V

    .line 162
    .line 163
    .line 164
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    :cond_6
    const-string v2, "apikeyauth"

    .line 168
    .line 169
    const-string v3, "embyauth"

    .line 170
    .line 171
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v18

    .line 175
    iget-object v10, v0, Lr4/A;->a:Lq4/e;

    .line 176
    .line 177
    const-string v12, "POST"

    .line 178
    .line 179
    const/4 v15, 0x0

    .line 180
    move-object/from16 v16, v1

    .line 181
    .line 182
    move-object/from16 v19, p8

    .line 183
    .line 184
    invoke-virtual/range {v10 .. v19}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    return-object v1
.end method

.method public final e(Ljava/lang/String;Ljava/lang/Boolean;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual/range {p0 .. p8}, Lr4/A;->d(Ljava/lang/String;Ljava/lang/Boolean;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling postItemsByIdRefresh(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public f(Ljava/lang/String;Ljava/lang/Boolean;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lq4/g;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;",
            "Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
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
    invoke-virtual/range {v0 .. v8}, Lr4/A;->e(Ljava/lang/String;Ljava/lang/Boolean;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p2, p0, Lr4/A;->a:Lq4/e;

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public g(Lq4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr4/A;->a:Lq4/e;

    .line 2
    .line 3
    return-void
.end method
