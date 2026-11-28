.class public Lw4/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lv4/b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-static {}, Lv4/e;->a()Lv4/b;

    move-result-object v0

    invoke-direct {p0, v0}, Lw4/i;-><init>(Lv4/b;)V

    return-void
.end method

.method public constructor <init>(Lv4/b;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lw4/i;->a:Lv4/b;

    return-void
.end method

.method public static synthetic a(Lv4/i$b;Lb9/t$a;)Lb9/A;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lw4/i;->j(Lv4/i$b;Lb9/t$a;)Lb9/A;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lv4/i$b;Lb9/t$a;)Lb9/A;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lw4/i;->i(Lv4/i$b;Lb9/t$a;)Lb9/A;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lv4/i$b;Lb9/t$a;)Lb9/A;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lw4/i;->h(Lv4/i$b;Lb9/t$a;)Lb9/A;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Lv4/i$b;Lb9/t$a;)Lb9/A;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lb9/t$a;->request()Lb9/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lb9/t$a;->a(Lb9/y;)Lb9/A;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lb9/A;->y()Lb9/A$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lv4/i;

    .line 14
    .line 15
    invoke-virtual {p1}, Lb9/A;->k()Lb9/B;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v1, p1, p0}, Lv4/i;-><init>(Lb9/B;Lv4/i$b;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lb9/A$b;->l(Lb9/B;)Lb9/A$b;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Lb9/A$b;->m()Lb9/A;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static synthetic i(Lv4/i$b;Lb9/t$a;)Lb9/A;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lb9/t$a;->request()Lb9/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lb9/t$a;->a(Lb9/y;)Lb9/A;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lb9/A;->y()Lb9/A$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lv4/i;

    .line 14
    .line 15
    invoke-virtual {p1}, Lb9/A;->k()Lb9/B;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v1, p1, p0}, Lv4/i;-><init>(Lb9/B;Lv4/i$b;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lb9/A$b;->l(Lb9/B;)Lb9/A$b;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Lb9/A$b;->m()Lb9/A;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static synthetic j(Lv4/i$b;Lb9/t$a;)Lb9/A;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lb9/t$a;->request()Lb9/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lb9/t$a;->a(Lb9/y;)Lb9/A;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lb9/A;->y()Lb9/A$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lv4/i;

    .line 14
    .line 15
    invoke-virtual {p1}, Lb9/A;->k()Lb9/B;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v1, p1, p0}, Lv4/i;-><init>(Lb9/B;Lv4/i$b;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lb9/A$b;->l(Lb9/B;)Lb9/A$b;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Lb9/A$b;->m()Lb9/A;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method


# virtual methods
.method public d(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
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
    iget-object v0, p0, Lw4/i;->a:Lv4/b;

    .line 14
    .line 15
    const-string v1, "Name"

    .line 16
    .line 17
    invoke-virtual {v0, v1, p1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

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
    if-eqz p2, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lw4/i;->a:Lv4/b;

    .line 27
    .line 28
    const-string v0, "userId"

    .line 29
    .line 30
    invoke-virtual {p1, v0, p2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-interface {v3, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 35
    .line 36
    .line 37
    :cond_1
    new-instance v6, Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 40
    .line 41
    .line 42
    new-instance v7, Ljava/util/HashMap;

    .line 43
    .line 44
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string p1, "application/xml"

    .line 48
    .line 49
    const-string p2, "application/json"

    .line 50
    .line 51
    filled-new-array {p2, p1}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iget-object v0, p0, Lw4/i;->a:Lv4/b;

    .line 56
    .line 57
    invoke-virtual {v0, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-eqz p1, :cond_2

    .line 62
    .line 63
    const-string v0, "Accept"

    .line 64
    .line 65
    invoke-interface {v6, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    :cond_2
    filled-new-array {p2}, [Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-object p2, p0, Lw4/i;->a:Lv4/b;

    .line 73
    .line 74
    invoke-virtual {p2, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const-string p2, "Content-Type"

    .line 79
    .line 80
    invoke-interface {v6, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    if-eqz p3, :cond_3

    .line 84
    .line 85
    iget-object p1, p0, Lw4/i;->a:Lv4/b;

    .line 86
    .line 87
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    new-instance p2, Lw4/h;

    .line 96
    .line 97
    invoke-direct {p2, p3}, Lw4/h;-><init>(Lv4/i$b;)V

    .line 98
    .line 99
    .line 100
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    :cond_3
    const-string p1, "apikeyauth"

    .line 104
    .line 105
    const-string p2, "jellyfinauth"

    .line 106
    .line 107
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    iget-object v0, p0, Lw4/i;->a:Lv4/b;

    .line 112
    .line 113
    const-string v2, "POST"

    .line 114
    .line 115
    const-string v1, "/Playlists"

    .line 116
    .line 117
    const/4 v5, 0x0

    .line 118
    move-object v9, p4

    .line 119
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    return-object p1
.end method

.method public e()Lv4/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lw4/i;->a:Lv4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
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
    new-instance v5, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v6, "/Playlists/"

    .line 17
    .line 18
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    move-object/from16 v6, p1

    .line 22
    .line 23
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v6, "/Items"

    .line 27
    .line 28
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    new-instance v10, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v11, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    iget-object v5, v0, Lw4/i;->a:Lv4/b;

    .line 48
    .line 49
    const-string v6, "Fields"

    .line 50
    .line 51
    invoke-virtual {v5, v6, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 56
    .line 57
    .line 58
    :cond_0
    if-eqz v2, :cond_1

    .line 59
    .line 60
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    .line 61
    .line 62
    const-string v5, "UserId"

    .line 63
    .line 64
    invoke-virtual {v1, v5, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 69
    .line 70
    .line 71
    :cond_1
    if-eqz v3, :cond_2

    .line 72
    .line 73
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    .line 74
    .line 75
    const-string v2, "EnableImageTypes"

    .line 76
    .line 77
    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 82
    .line 83
    .line 84
    :cond_2
    new-instance v13, Ljava/util/HashMap;

    .line 85
    .line 86
    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    .line 87
    .line 88
    .line 89
    new-instance v14, Ljava/util/HashMap;

    .line 90
    .line 91
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 92
    .line 93
    .line 94
    const-string v1, "application/xml"

    .line 95
    .line 96
    const-string v2, "application/json"

    .line 97
    .line 98
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    .line 103
    .line 104
    invoke-virtual {v3, v1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    if-eqz v1, :cond_3

    .line 109
    .line 110
    const-string v3, "Accept"

    .line 111
    .line 112
    invoke-interface {v13, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    :cond_3
    filled-new-array {v2}, [Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    iget-object v2, v0, Lw4/i;->a:Lv4/b;

    .line 120
    .line 121
    invoke-virtual {v2, v1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    const-string v2, "Content-Type"

    .line 126
    .line 127
    invoke-interface {v13, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    if-eqz v4, :cond_4

    .line 131
    .line 132
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    .line 133
    .line 134
    invoke-virtual {v1}, Lv4/b;->u()Lb9/w;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    new-instance v2, Lw4/g;

    .line 143
    .line 144
    invoke-direct {v2, v4}, Lw4/g;-><init>(Lv4/i$b;)V

    .line 145
    .line 146
    .line 147
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    :cond_4
    const-string v1, "apikeyauth"

    .line 151
    .line 152
    const-string v2, "jellyfinauth"

    .line 153
    .line 154
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v15

    .line 158
    iget-object v7, v0, Lw4/i;->a:Lv4/b;

    .line 159
    .line 160
    const-string v9, "GET"

    .line 161
    .line 162
    const/4 v12, 0x0

    .line 163
    move-object/from16 v16, p6

    .line 164
    .line 165
    invoke-virtual/range {v7 .. v16}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    return-object v1
.end method

.method public g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v14, p14

    move-object/from16 v15, p15

    .line 2
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 3
    new-instance v16, Ljava/util/ArrayList;

    invoke-direct/range {v16 .. v16}, Ljava/util/ArrayList;-><init>()V

    if-eqz v1, :cond_0

    .line 4
    iget-object v14, v0, Lw4/i;->a:Lv4/b;

    const-string v13, "ArtistType"

    invoke-virtual {v14, v13, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_0
    if-eqz v2, :cond_1

    .line 5
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    const-string v13, "MaxOfficialRating"

    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1
    if-eqz v3, :cond_2

    .line 6
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    const-string v2, "HasThemeSong"

    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2
    if-eqz v4, :cond_3

    .line 7
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    const-string v2, "HasThemeVideo"

    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3
    if-eqz v5, :cond_4

    .line 8
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    const-string v2, "HasSubtitles"

    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4
    if-eqz v6, :cond_5

    .line 9
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    const-string v2, "HasSpecialFeature"

    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_5
    if-eqz v7, :cond_6

    .line 10
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    const-string v2, "HasTrailer"

    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_6
    if-eqz v8, :cond_7

    .line 11
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    const-string v2, "AdjacentTo"

    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_7
    if-eqz v9, :cond_8

    .line 12
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    const-string v2, "MinIndexNumber"

    invoke-virtual {v1, v2, v9}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_8
    if-eqz v10, :cond_9

    .line 13
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    const-string v2, "MinPlayers"

    invoke-virtual {v1, v2, v10}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_9
    if-eqz v11, :cond_a

    .line 14
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    const-string v2, "MaxPlayers"

    invoke-virtual {v1, v2, v11}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_a
    if-eqz v12, :cond_b

    .line 15
    iget-object v1, v0, Lw4/i;->a:Lv4/b;

    const-string v2, "ParentIndexNumber"

    invoke-virtual {v1, v2, v12}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_b
    move-object/from16 v1, p13

    if-eqz v1, :cond_c

    .line 16
    iget-object v2, v0, Lw4/i;->a:Lv4/b;

    const-string v3, "HasParentalRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_c
    move-object/from16 v1, p14

    if-eqz v1, :cond_d

    .line 17
    iget-object v2, v0, Lw4/i;->a:Lv4/b;

    const-string v3, "IsHD"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_d
    move-object/from16 v1, p15

    move-object v2, v15

    if-eqz v1, :cond_e

    .line 18
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "LocationTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_e
    move-object/from16 v1, p16

    if-eqz v1, :cond_f

    .line 19
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "ExcludeLocationTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_f
    move-object/from16 v1, p17

    if-eqz v1, :cond_10

    .line 20
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "IsMissing"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_10
    move-object/from16 v1, p18

    if-eqz v1, :cond_11

    .line 21
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "IsUnaired"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_11
    move-object/from16 v1, p19

    if-eqz v1, :cond_12

    .line 22
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "MinCommunityRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_12
    move-object/from16 v1, p20

    if-eqz v1, :cond_13

    .line 23
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "MinCriticRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_13
    move-object/from16 v1, p21

    if-eqz v1, :cond_14

    .line 24
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "AiredDuringSeason"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_14
    move-object/from16 v1, p22

    if-eqz v1, :cond_15

    .line 25
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "MinPremiereDate"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_15
    move-object/from16 v1, p23

    if-eqz v1, :cond_16

    .line 26
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "MinDateLastSaved"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_16
    move-object/from16 v1, p24

    if-eqz v1, :cond_17

    .line 27
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "MinDateLastSavedForUser"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_17
    move-object/from16 v1, p25

    if-eqz v1, :cond_18

    .line 28
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "MaxPremiereDate"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_18
    move-object/from16 v1, p26

    if-eqz v1, :cond_19

    .line 29
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "HasOverview"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_19
    move-object/from16 v1, p27

    if-eqz v1, :cond_1a

    .line 30
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "HasImdbId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1a
    move-object/from16 v1, p28

    if-eqz v1, :cond_1b

    .line 31
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "HasTmdbId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1b
    move-object/from16 v1, p29

    if-eqz v1, :cond_1c

    .line 32
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "HasTvdbId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1c
    move-object/from16 v1, p30

    if-eqz v1, :cond_1d

    .line 33
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "ExcludeItemIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1d
    move-object/from16 v1, p31

    if-eqz v1, :cond_1e

    .line 34
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "StartIndex"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1e
    move-object/from16 v1, p32

    if-eqz v1, :cond_1f

    .line 35
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Limit"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1f
    move-object/from16 v1, p33

    if-eqz v1, :cond_20

    .line 36
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Recursive"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_20
    move-object/from16 v1, p34

    if-eqz v1, :cond_21

    .line 37
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "SearchTerm"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_21
    move-object/from16 v1, p35

    if-eqz v1, :cond_22

    .line 38
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "SortOrder"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_22
    move-object/from16 v1, p36

    if-eqz v1, :cond_23

    .line 39
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "ParentId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_23
    move-object/from16 v1, p37

    if-eqz v1, :cond_24

    .line 40
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Fields"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_24
    move-object/from16 v1, p38

    if-eqz v1, :cond_25

    .line 41
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "ExcludeItemTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_25
    move-object/from16 v1, p39

    if-eqz v1, :cond_26

    .line 42
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "IncludeItemTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_26
    move-object/from16 v1, p40

    if-eqz v1, :cond_27

    .line 43
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "AnyProviderIdEquals"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_27
    move-object/from16 v1, p41

    if-eqz v1, :cond_28

    .line 44
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Filters"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_28
    move-object/from16 v1, p42

    if-eqz v1, :cond_29

    .line 45
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "IsFavorite"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_29
    move-object/from16 v1, p43

    if-eqz v1, :cond_2a

    .line 46
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "IsMovie"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2a
    move-object/from16 v1, p44

    if-eqz v1, :cond_2b

    .line 47
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "IsSeries"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2b
    move-object/from16 v1, p45

    if-eqz v1, :cond_2c

    .line 48
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "IsNews"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2c
    move-object/from16 v1, p46

    if-eqz v1, :cond_2d

    .line 49
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "IsKids"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2d
    move-object/from16 v1, p47

    if-eqz v1, :cond_2e

    .line 50
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "IsSports"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2e
    move-object/from16 v1, p48

    if-eqz v1, :cond_2f

    .line 51
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "MediaTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2f
    move-object/from16 v1, p49

    if-eqz v1, :cond_30

    .line 52
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "ImageTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_30
    move-object/from16 v1, p50

    if-eqz v1, :cond_31

    .line 53
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "SortBy"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_31
    move-object/from16 v1, p51

    if-eqz v1, :cond_32

    .line 54
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "IsPlayed"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_32
    move-object/from16 v1, p52

    if-eqz v1, :cond_33

    .line 55
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Genres"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_33
    move-object/from16 v1, p53

    if-eqz v1, :cond_34

    .line 56
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "OfficialRatings"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_34
    move-object/from16 v1, p54

    if-eqz v1, :cond_35

    .line 57
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Tags"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_35
    move-object/from16 v1, p55

    if-eqz v1, :cond_36

    .line 58
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Years"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_36
    move-object/from16 v1, p56

    if-eqz v1, :cond_37

    .line 59
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "EnableImages"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_37
    move-object/from16 v1, p57

    if-eqz v1, :cond_38

    .line 60
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "EnableUserData"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_38
    move-object/from16 v1, p58

    if-eqz v1, :cond_39

    .line 61
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "ImageTypeLimit"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_39
    move-object/from16 v1, p59

    if-eqz v1, :cond_3a

    .line 62
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "EnableImageTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3a
    move-object/from16 v1, p60

    if-eqz v1, :cond_3b

    .line 63
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Person"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3b
    move-object/from16 v1, p61

    if-eqz v1, :cond_3c

    .line 64
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "PersonIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3c
    move-object/from16 v1, p62

    if-eqz v1, :cond_3d

    .line 65
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "PersonTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3d
    move-object/from16 v1, p63

    if-eqz v1, :cond_3e

    .line 66
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Studios"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3e
    move-object/from16 v1, p64

    if-eqz v1, :cond_3f

    .line 67
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "StudioIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3f
    move-object/from16 v1, p65

    if-eqz v1, :cond_40

    .line 68
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Artists"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_40
    move-object/from16 v1, p66

    if-eqz v1, :cond_41

    .line 69
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "ArtistIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_41
    move-object/from16 v1, p67

    if-eqz v1, :cond_42

    .line 70
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Albums"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_42
    move-object/from16 v1, p68

    if-eqz v1, :cond_43

    .line 71
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Ids"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_43
    move-object/from16 v1, p69

    if-eqz v1, :cond_44

    .line 72
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "VideoTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_44
    move-object/from16 v1, p70

    if-eqz v1, :cond_45

    .line 73
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Containers"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_45
    move-object/from16 v1, p71

    if-eqz v1, :cond_46

    .line 74
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "AudioCodecs"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_46
    move-object/from16 v1, p72

    if-eqz v1, :cond_47

    .line 75
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "VideoCodecs"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_47
    move-object/from16 v1, p73

    if-eqz v1, :cond_48

    .line 76
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "SubtitleCodecs"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_48
    move-object/from16 v1, p74

    if-eqz v1, :cond_49

    .line 77
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Path"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_49
    move-object/from16 v1, p75

    if-eqz v1, :cond_4a

    .line 78
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "UserId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4a
    move-object/from16 v1, p76

    if-eqz v1, :cond_4b

    .line 79
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "MinOfficialRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4b
    move-object/from16 v1, p77

    if-eqz v1, :cond_4c

    .line 80
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "IsLocked"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4c
    move-object/from16 v1, p78

    if-eqz v1, :cond_4d

    .line 81
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "IsPlaceHolder"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4d
    move-object/from16 v1, p79

    if-eqz v1, :cond_4e

    .line 82
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "HasOfficialRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4e
    move-object/from16 v1, p80

    if-eqz v1, :cond_4f

    .line 83
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "GroupItemsIntoCollections"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4f
    move-object/from16 v1, p81

    if-eqz v1, :cond_50

    .line 84
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "Is3D"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_50
    move-object/from16 v1, p82

    if-eqz v1, :cond_51

    .line 85
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "SeriesStatus"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_51
    move-object/from16 v1, p83

    if-eqz v1, :cond_52

    .line 86
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "NameStartsWithOrGreater"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_52
    move-object/from16 v1, p84

    if-eqz v1, :cond_53

    .line 87
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "ArtistStartsWithOrGreater"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_53
    move-object/from16 v1, p85

    if-eqz v1, :cond_54

    .line 88
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "AlbumArtistStartsWithOrGreater"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_54
    move-object/from16 v1, p86

    if-eqz v1, :cond_55

    .line 89
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "NameStartsWith"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_55
    move-object/from16 v1, p87

    if-eqz v1, :cond_56

    .line 90
    iget-object v3, v0, Lw4/i;->a:Lv4/b;

    const-string v4, "NameLessThan"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 91
    :cond_56
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 92
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 93
    const-string v4, "application/xml"

    const-string v5, "application/json"

    filled-new-array {v5, v4}, [Ljava/lang/String;

    move-result-object v4

    .line 94
    iget-object v6, v0, Lw4/i;->a:Lv4/b;

    invoke-virtual {v6, v4}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_57

    .line 95
    const-string v6, "Accept"

    invoke-interface {v1, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    :cond_57
    filled-new-array {v5}, [Ljava/lang/String;

    move-result-object v4

    .line 97
    iget-object v5, v0, Lw4/i;->a:Lv4/b;

    invoke-virtual {v5, v4}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 98
    const-string v5, "Content-Type"

    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v4, p88

    if-eqz v4, :cond_58

    .line 99
    iget-object v5, v0, Lw4/i;->a:Lv4/b;

    invoke-virtual {v5}, Lv4/b;->u()Lb9/w;

    move-result-object v5

    invoke-virtual {v5}, Lb9/w;->B()Ljava/util/List;

    move-result-object v5

    new-instance v6, Lw4/f;

    invoke-direct {v6, v4}, Lw4/f;-><init>(Lv4/i$b;)V

    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    :cond_58
    const-string v4, "apikeyauth"

    const-string v5, "jellyfinauth"

    filled-new-array {v4, v5}, [Ljava/lang/String;

    move-result-object v4

    .line 101
    iget-object v5, v0, Lw4/i;->a:Lv4/b;

    const-string v6, "GET"

    const-string v7, "/Playlists"

    const/4 v8, 0x0

    move-object/from16 p1, v5

    move-object/from16 p2, v7

    move-object/from16 p3, v6

    move-object/from16 p4, v2

    move-object/from16 p5, v16

    move-object/from16 p6, v8

    move-object/from16 p7, v1

    move-object/from16 p8, v3

    move-object/from16 p9, v4

    move-object/from16 p10, p89

    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    move-result-object v1

    return-object v1
.end method

.method public k(Lv4/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw4/i;->a:Lv4/b;

    .line 2
    .line 3
    return-void
.end method
