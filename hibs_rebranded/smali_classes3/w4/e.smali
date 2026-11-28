.class public Lw4/e;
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

    invoke-direct {p0, v0}, Lw4/e;-><init>(Lv4/b;)V

    return-void
.end method

.method public constructor <init>(Lv4/b;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lw4/e;->a:Lv4/b;

    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ly4/d;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/e;->E(Ljava/lang/String;Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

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

.method public A0(Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    new-instance v6, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v7, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v0, "application/json"

    .line 22
    .line 23
    const-string v1, "application/xml"

    .line 24
    .line 25
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    const-string v1, "Accept"

    .line 38
    .line 39
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    :cond_0
    const/4 v0, 0x0

    .line 43
    new-array v0, v0, [Ljava/lang/String;

    .line 44
    .line 45
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const-string v1, "Content-Type"

    .line 52
    .line 53
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 59
    .line 60
    invoke-virtual {v0}, Lv4/b;->u()Lb9/w;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lb9/w;->B()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    new-instance v1, Lw4/e$R0;

    .line 69
    .line 70
    invoke-direct {v1, p0, p1}, Lw4/e$R0;-><init>(Lw4/e;Lv4/i$b;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :cond_1
    const-string p1, "apikeyauth"

    .line 77
    .line 78
    const-string v0, "embyauth"

    .line 79
    .line 80
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 85
    .line 86
    const-string v2, "GET"

    .line 87
    .line 88
    const-string v1, "/Items/Intros"

    .line 89
    .line 90
    const/4 v5, 0x0

    .line 91
    move-object v9, p2

    .line 92
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method public A1(Ly4/n;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/n;",
            ")",
            "Lv4/d<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lw4/e;->z1(Ly4/n;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lv4/b;->k(Lb9/e;)Lv4/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public B(Ljava/lang/String;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ljava/util/List<",
            "Ly4/d;",
            ">;>;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$V;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lw4/e$V;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$W;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lw4/e$W;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lw4/e;->D(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lw4/e$X;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lw4/e$X;-><init>(Lw4/e;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public final B0(Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/e;->A0(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public B1()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lw4/e;->F1()Lv4/d;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public C(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 16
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
    iget-object v3, v0, Lw4/e;->a:Lv4/b;

    .line 8
    .line 9
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-virtual {v3, v4}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const-string v4, "/Items/{Id}/Ancestors"

    .line 18
    .line 19
    const-string v5, "\\{Id\\}"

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
    iget-object v3, v0, Lw4/e;->a:Lv4/b;

    .line 38
    .line 39
    const-string v4, "UserId"

    .line 40
    .line 41
    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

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
    const-string v1, "application/json"

    .line 59
    .line 60
    const-string v3, "application/xml"

    .line 61
    .line 62
    filled-new-array {v1, v3}, [Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    iget-object v3, v0, Lw4/e;->a:Lv4/b;

    .line 67
    .line 68
    invoke-virtual {v3, v1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    if-eqz v1, :cond_1

    .line 73
    .line 74
    const-string v3, "Accept"

    .line 75
    .line 76
    invoke-interface {v12, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    :cond_1
    const/4 v1, 0x0

    .line 80
    new-array v1, v1, [Ljava/lang/String;

    .line 81
    .line 82
    iget-object v3, v0, Lw4/e;->a:Lv4/b;

    .line 83
    .line 84
    invoke-virtual {v3, v1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 96
    .line 97
    invoke-virtual {v1}, Lv4/b;->u()Lb9/w;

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
    new-instance v3, Lw4/e$T;

    .line 106
    .line 107
    invoke-direct {v3, v0, v2}, Lw4/e$T;-><init>(Lw4/e;Lv4/i$b;)V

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
    iget-object v6, v0, Lw4/e;->a:Lv4/b;

    .line 122
    .line 123
    const-string v8, "GET"

    .line 124
    .line 125
    const/4 v11, 0x0

    .line 126
    move-object/from16 v15, p4

    .line 127
    .line 128
    invoke-virtual/range {v6 .. v15}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    return-object v1
.end method

.method public C0()Lv4/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lv4/d<",
            "Ljava/util/List<",
            "Ly4/q;",
            ">;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Lw4/e;->B0(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lw4/e$S0;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lw4/e$S0;-><init>(Lw4/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 16
    .line 17
    invoke-virtual {v2, v0, v1}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public C1(Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$t;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lw4/e$t;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$u;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lw4/e$u;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, v0, v1}, Lw4/e;->E1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {v1, v0, p1}, Lv4/b;->n(Lb9/e;Lv4/a;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public final D(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lw4/e;->C(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getItemsByIdAncestors(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public D0()Ly4/j;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lw4/e;->H0()Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ly4/j;

    .line 10
    .line 11
    return-object v0
.end method

.method public D1(Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    new-instance v6, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v7, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    new-array v1, v0, [Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 25
    .line 26
    invoke-virtual {v2, v1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    const-string v2, "Accept"

    .line 33
    .line 34
    invoke-interface {v6, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_0
    new-array v0, v0, [Ljava/lang/String;

    .line 38
    .line 39
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "Content-Type"

    .line 46
    .line 47
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 53
    .line 54
    invoke-virtual {v0}, Lv4/b;->u()Lb9/w;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Lb9/w;->B()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, Lw4/e$s;

    .line 63
    .line 64
    invoke-direct {v1, p0, p1}, Lw4/e$s;-><init>(Lw4/e;Lv4/i$b;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    :cond_1
    const-string p1, "apikeyauth"

    .line 71
    .line 72
    const-string v0, "embyauth"

    .line 73
    .line 74
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 79
    .line 80
    const-string v2, "POST"

    .line 81
    .line 82
    const-string v1, "/Library/Movies/Added"

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    move-object v9, p2

    .line 86
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    return-object p1
.end method

.method public E(Ljava/lang/String;Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ljava/util/List<",
            "Ly4/d;",
            ">;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0, v0}, Lw4/e;->D(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lw4/e$U;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lw4/e$U;-><init>(Lw4/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public E0(Lv4/a;)Lb9/e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv4/a<",
            "Ly4/j;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$Z0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lw4/e$Z0;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$a1;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lw4/e$a1;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, v0, v1}, Lw4/e;->G0(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lw4/e$b1;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lw4/e$b1;-><init>(Lw4/e;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v2, v0, v1, p1}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public final E1(Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/e;->D1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public F(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Ly4/r;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lw4/e;->J(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/r;

    .line 10
    .line 11
    return-object p1
.end method

.method public F0(Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    new-instance v6, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v7, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v0, "application/json"

    .line 22
    .line 23
    const-string v1, "application/xml"

    .line 24
    .line 25
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    const-string v1, "Accept"

    .line 38
    .line 39
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    :cond_0
    const/4 v0, 0x0

    .line 43
    new-array v0, v0, [Ljava/lang/String;

    .line 44
    .line 45
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const-string v1, "Content-Type"

    .line 52
    .line 53
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 59
    .line 60
    invoke-virtual {v0}, Lv4/b;->u()Lb9/w;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lb9/w;->B()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    new-instance v1, Lw4/e$X0;

    .line 69
    .line 70
    invoke-direct {v1, p0, p1}, Lw4/e$X0;-><init>(Lw4/e;Lv4/i$b;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :cond_1
    const-string p1, "apikeyauth"

    .line 77
    .line 78
    const-string v0, "embyauth"

    .line 79
    .line 80
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 85
    .line 86
    const-string v2, "GET"

    .line 87
    .line 88
    const-string v1, "/Libraries/AvailableOptions"

    .line 89
    .line 90
    const/4 v5, 0x0

    .line 91
    move-object v9, p2

    .line 92
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method public F1()Lv4/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lv4/d<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Lw4/e;->E1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lv4/b;->k(Lb9/e;)Lv4/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public G(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lv4/a;)Lb9/e;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lv4/a<",
            "Ly4/r;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$a0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p4}, Lw4/e$a0;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$c0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p4}, Lw4/e$c0;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual/range {v1 .. v6}, Lw4/e;->I(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, Lw4/e$d0;

    .line 28
    .line 29
    invoke-direct {p2, p0}, Lw4/e$d0;-><init>(Lw4/e;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget-object p3, p0, Lw4/e;->a:Lv4/b;

    .line 37
    .line 38
    invoke-virtual {p3, p1, p2, p4}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 39
    .line 40
    .line 41
    return-object p1
.end method

.method public final G0(Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/e;->F0(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public G1()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lw4/e;->K1()Lv4/d;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public H(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 10
    .line 11
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {v4, v5}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const-string v5, "/Items/{Id}/CriticReviews"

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
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 40
    .line 41
    const-string v5, "StartIndex"

    .line 42
    .line 43
    invoke-virtual {v4, v5, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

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
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 53
    .line 54
    const-string v4, "Limit"

    .line 55
    .line 56
    invoke-virtual {v1, v4, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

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
    iget-object v2, v0, Lw4/e;->a:Lv4/b;

    .line 82
    .line 83
    invoke-virtual {v2, v1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v2, v0, Lw4/e;->a:Lv4/b;

    .line 98
    .line 99
    invoke-virtual {v2, v1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 111
    .line 112
    invoke-virtual {v1}, Lv4/b;->u()Lb9/w;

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
    new-instance v2, Lw4/e$Y;

    .line 121
    .line 122
    invoke-direct {v2, v0, v3}, Lw4/e$Y;-><init>(Lw4/e;Lv4/i$b;)V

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
    iget-object v7, v0, Lw4/e;->a:Lv4/b;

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
    invoke-virtual/range {v7 .. v16}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    return-object v1
.end method

.method public H0()Lv4/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lv4/d<",
            "Ly4/j;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Lw4/e;->G0(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lw4/e$Y0;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lw4/e$Y0;-><init>(Lw4/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 16
    .line 17
    invoke-virtual {v2, v0, v1}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public H1(Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$x;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lw4/e$x;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$y;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lw4/e$y;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, v0, v1}, Lw4/e;->J1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {v1, v0, p1}, Lv4/b;->n(Lb9/e;Lv4/a;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public final I(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p5}, Lw4/e;->H(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getItemsByIdCriticreviews(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public I0(Ljava/lang/Boolean;)Ly4/r;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lw4/e;->M0(Ljava/lang/Boolean;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/r;

    .line 10
    .line 11
    return-object p1
.end method

.method public I1(Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    new-instance v6, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v7, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    new-array v1, v0, [Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 25
    .line 26
    invoke-virtual {v2, v1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    const-string v2, "Accept"

    .line 33
    .line 34
    invoke-interface {v6, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_0
    new-array v0, v0, [Ljava/lang/String;

    .line 38
    .line 39
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "Content-Type"

    .line 46
    .line 47
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 53
    .line 54
    invoke-virtual {v0}, Lv4/b;->u()Lb9/w;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Lb9/w;->B()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, Lw4/e$w;

    .line 63
    .line 64
    invoke-direct {v1, p0, p1}, Lw4/e$w;-><init>(Lw4/e;Lv4/i$b;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    :cond_1
    const-string p1, "apikeyauth"

    .line 71
    .line 72
    const-string v0, "embyauth"

    .line 73
    .line 74
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 79
    .line 80
    const-string v2, "POST"

    .line 81
    .line 82
    const-string v1, "/Library/Movies/Updated"

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    move-object v9, p2

    .line 86
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    return-object p1
.end method

.method public J(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lv4/d;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")",
            "Lv4/d<",
            "Ly4/r;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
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
    invoke-virtual/range {v0 .. v5}, Lw4/e;->I(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Lw4/e$Z;

    .line 12
    .line 13
    invoke-direct {p2, p0}, Lw4/e$Z;-><init>(Lw4/e;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-object p3, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {p3, p1, p2}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public J0(Ljava/lang/Boolean;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Boolean;",
            "Lv4/a<",
            "Ly4/r;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$f1;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lw4/e$f1;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$g1;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lw4/e$g1;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lw4/e;->L0(Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lw4/e$h1;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lw4/e$h1;-><init>(Lw4/e;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v1, p1, v0, p2}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public final J1(Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/e;->I1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public K(Ljava/lang/String;)Ly4/h;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lw4/e;->O(Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/h;

    .line 10
    .line 11
    return-object p1
.end method

.method public K0(Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 14
    .line 15
    const-string v1, "IsHidden"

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
    const-string p1, "application/json"

    .line 35
    .line 36
    const-string v0, "application/xml"

    .line 37
    .line 38
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    const-string v0, "Accept"

    .line 51
    .line 52
    invoke-interface {v6, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    :cond_1
    const/4 p1, 0x0

    .line 56
    new-array p1, p1, [Ljava/lang/String;

    .line 57
    .line 58
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 59
    .line 60
    invoke-virtual {v0, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const-string v0, "Content-Type"

    .line 65
    .line 66
    invoke-interface {v6, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    if-eqz p2, :cond_2

    .line 70
    .line 71
    iget-object p1, p0, Lw4/e;->a:Lv4/b;

    .line 72
    .line 73
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    new-instance v0, Lw4/e$c1;

    .line 82
    .line 83
    invoke-direct {v0, p0, p2}, Lw4/e$c1;-><init>(Lw4/e;Lv4/i$b;)V

    .line 84
    .line 85
    .line 86
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    :cond_2
    const-string p1, "apikeyauth"

    .line 90
    .line 91
    const-string p2, "embyauth"

    .line 92
    .line 93
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 98
    .line 99
    const-string v2, "GET"

    .line 100
    .line 101
    const-string v1, "/Library/MediaFolders"

    .line 102
    .line 103
    const/4 v5, 0x0

    .line 104
    move-object v9, p3

    .line 105
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    return-object p1
.end method

.method public K1()Lv4/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lv4/d<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Lw4/e;->J1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lv4/b;->k(Lb9/e;)Lv4/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public L(Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/h;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$g0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lw4/e$g0;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$h0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lw4/e$h0;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lw4/e;->N(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lw4/e$i0;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lw4/e$i0;-><init>(Lw4/e;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v1, p1, v0, p2}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public final L0(Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lw4/e;->K0(Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public L1()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lw4/e;->P1()Lv4/d;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public M(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "/Items/{Id}/DeleteInfo"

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
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 64
    .line 65
    invoke-virtual {v0, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object p1, p0, Lw4/e;->a:Lv4/b;

    .line 77
    .line 78
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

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
    new-instance v0, Lw4/e$e0;

    .line 87
    .line 88
    invoke-direct {v0, p0, p2}, Lw4/e$e0;-><init>(Lw4/e;Lv4/i$b;)V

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
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 103
    .line 104
    const-string v4, "GET"

    .line 105
    .line 106
    const/4 v7, 0x0

    .line 107
    move-object v11, p3

    .line 108
    invoke-virtual/range {v2 .. v11}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    return-object p1
.end method

.method public M0(Ljava/lang/Boolean;)Lv4/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Boolean;",
            ")",
            "Lv4/d<",
            "Ly4/r;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lw4/e;->L0(Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance v0, Lw4/e$d1;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lw4/e$d1;-><init>(Lw4/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 16
    .line 17
    invoke-virtual {v1, p1, v0}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public M1(Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$A;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lw4/e$A;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$B;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lw4/e$B;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, v0, v1}, Lw4/e;->O1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {v1, v0, p1}, Lv4/b;->n(Lb9/e;Lv4/a;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public final N(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lw4/e;->M(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getItemsByIdDeleteinfo(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public N0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lw4/e;->R0()Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/List;

    .line 10
    .line 11
    return-object v0
.end method

.method public N1(Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    new-instance v6, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v7, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    new-array v1, v0, [Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 25
    .line 26
    invoke-virtual {v2, v1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    const-string v2, "Accept"

    .line 33
    .line 34
    invoke-interface {v6, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_0
    new-array v0, v0, [Ljava/lang/String;

    .line 38
    .line 39
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "Content-Type"

    .line 46
    .line 47
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 53
    .line 54
    invoke-virtual {v0}, Lv4/b;->u()Lb9/w;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Lb9/w;->B()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, Lw4/e$z;

    .line 63
    .line 64
    invoke-direct {v1, p0, p1}, Lw4/e$z;-><init>(Lw4/e;Lv4/i$b;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    :cond_1
    const-string p1, "apikeyauth"

    .line 71
    .line 72
    const-string v0, "embyauth"

    .line 73
    .line 74
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 79
    .line 80
    const-string v2, "POST"

    .line 81
    .line 82
    const-string v1, "/Library/Refresh"

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    move-object v9, p2

    .line 86
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    return-object p1
.end method

.method public O(Ljava/lang/String;)Lv4/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/h;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lw4/e;->N(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance v0, Lw4/e$f0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lw4/e$f0;-><init>(Lw4/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 16
    .line 17
    invoke-virtual {v1, p1, v0}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public O0(Lv4/a;)Lb9/e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv4/a<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$k1;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lw4/e$k1;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$l1;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lw4/e$l1;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, v0, v1}, Lw4/e;->Q0(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lw4/e$m1;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lw4/e$m1;-><init>(Lw4/e;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v2, v0, v1, p1}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public final O1(Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/e;->N1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public P(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lw4/e;->T(Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public P0(Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    new-instance v6, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v7, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v0, "application/json"

    .line 22
    .line 23
    const-string v1, "application/xml"

    .line 24
    .line 25
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    const-string v1, "Accept"

    .line 38
    .line 39
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    :cond_0
    const/4 v0, 0x0

    .line 43
    new-array v0, v0, [Ljava/lang/String;

    .line 44
    .line 45
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const-string v1, "Content-Type"

    .line 52
    .line 53
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 59
    .line 60
    invoke-virtual {v0}, Lv4/b;->u()Lb9/w;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lb9/w;->B()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    new-instance v1, Lw4/e$i1;

    .line 69
    .line 70
    invoke-direct {v1, p0, p1}, Lw4/e$i1;-><init>(Lw4/e;Lv4/i$b;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :cond_1
    const-string p1, "apikeyauth"

    .line 77
    .line 78
    const-string v0, "embyauth"

    .line 79
    .line 80
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 85
    .line 86
    const-string v2, "GET"

    .line 87
    .line 88
    const-string v1, "/Library/PhysicalPaths"

    .line 89
    .line 90
    const/4 v5, 0x0

    .line 91
    move-object v9, p2

    .line 92
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method public P1()Lv4/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lv4/d<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Lw4/e;->O1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lv4/b;->k(Lb9/e;)Lv4/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public Q(Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$k0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lw4/e$k0;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$l0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lw4/e$l0;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lw4/e;->S(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lv4/b;->n(Lb9/e;Lv4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public final Q0(Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/e;->P0(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Q1()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lw4/e;->U1()Lv4/d;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public R(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "/Items/{Id}/Download"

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
    const/4 p1, 0x0

    .line 40
    new-array v0, p1, [Ljava/lang/String;

    .line 41
    .line 42
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    const-string v1, "Accept"

    .line 51
    .line 52
    invoke-interface {v8, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    :cond_0
    new-array p1, p1, [Ljava/lang/String;

    .line 56
    .line 57
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 58
    .line 59
    invoke-virtual {v0, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string v0, "Content-Type"

    .line 64
    .line 65
    invoke-interface {v8, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    if-eqz p2, :cond_1

    .line 69
    .line 70
    iget-object p1, p0, Lw4/e;->a:Lv4/b;

    .line 71
    .line 72
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    new-instance v0, Lw4/e$j0;

    .line 81
    .line 82
    invoke-direct {v0, p0, p2}, Lw4/e$j0;-><init>(Lw4/e;Lv4/i$b;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    :cond_1
    const-string p1, "apikeyauth"

    .line 89
    .line 90
    const-string p2, "embyauth"

    .line 91
    .line 92
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 97
    .line 98
    const-string v4, "GET"

    .line 99
    .line 100
    const/4 v7, 0x0

    .line 101
    move-object v11, p3

    .line 102
    invoke-virtual/range {v2 .. v11}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    return-object p1
.end method

.method public R0()Lv4/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lv4/d<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Lw4/e;->Q0(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lw4/e$j1;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lw4/e$j1;-><init>(Lw4/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 16
    .line 17
    invoke-virtual {v2, v0, v1}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public R1(Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$D;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lw4/e$D;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$E;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lw4/e$E;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, v0, v1}, Lw4/e;->T1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {v1, v0, p1}, Lv4/b;->n(Lb9/e;Lv4/a;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public final S(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lw4/e;->R(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getItemsByIdDownload(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public S0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ly4/l;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lw4/e;->W0()Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/List;

    .line 10
    .line 11
    return-object v0
.end method

.method public S1(Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    new-instance v6, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v7, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    new-array v1, v0, [Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 25
    .line 26
    invoke-virtual {v2, v1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    const-string v2, "Accept"

    .line 33
    .line 34
    invoke-interface {v6, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_0
    new-array v0, v0, [Ljava/lang/String;

    .line 38
    .line 39
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "Content-Type"

    .line 46
    .line 47
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 53
    .line 54
    invoke-virtual {v0}, Lv4/b;->u()Lb9/w;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Lb9/w;->B()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, Lw4/e$C;

    .line 63
    .line 64
    invoke-direct {v1, p0, p1}, Lw4/e$C;-><init>(Lw4/e;Lv4/i$b;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    :cond_1
    const-string p1, "apikeyauth"

    .line 71
    .line 72
    const-string v0, "embyauth"

    .line 73
    .line 74
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 79
    .line 80
    const-string v2, "POST"

    .line 81
    .line 82
    const-string v1, "/Library/Series/Added"

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    move-object v9, p2

    .line 86
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    return-object p1
.end method

.method public T(Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lw4/e;->S(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lv4/b;->k(Lb9/e;)Lv4/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public T0(Lv4/a;)Lb9/e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv4/a<",
            "Ljava/util/List<",
            "Ly4/l;",
            ">;>;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$q1;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lw4/e$q1;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$r1;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lw4/e$r1;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, v0, v1}, Lw4/e;->V0(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lw4/e$s1;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lw4/e$s1;-><init>(Lw4/e;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v2, v0, v1, p1}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public final T1(Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/e;->S1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public U(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lw4/e;->Y(Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public U0(Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    new-instance v6, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v7, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v0, "application/json"

    .line 22
    .line 23
    const-string v1, "application/xml"

    .line 24
    .line 25
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    const-string v1, "Accept"

    .line 38
    .line 39
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    :cond_0
    const/4 v0, 0x0

    .line 43
    new-array v0, v0, [Ljava/lang/String;

    .line 44
    .line 45
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const-string v1, "Content-Type"

    .line 52
    .line 53
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 59
    .line 60
    invoke-virtual {v0}, Lv4/b;->u()Lb9/w;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lb9/w;->B()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    new-instance v1, Lw4/e$n1;

    .line 69
    .line 70
    invoke-direct {v1, p0, p1}, Lw4/e$n1;-><init>(Lw4/e;Lv4/i$b;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :cond_1
    const-string p1, "apikeyauth"

    .line 77
    .line 78
    const-string v0, "embyauth"

    .line 79
    .line 80
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 85
    .line 86
    const-string v2, "GET"

    .line 87
    .line 88
    const-string v1, "/Library/SelectableMediaFolders"

    .line 89
    .line 90
    const/4 v5, 0x0

    .line 91
    move-object v9, p2

    .line 92
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method public U1()Lv4/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lv4/d<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Lw4/e;->T1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lv4/b;->k(Lb9/e;)Lv4/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public V(Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$o0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lw4/e$o0;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$p0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lw4/e$p0;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lw4/e;->X(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lv4/b;->n(Lb9/e;Lv4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public final V0(Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/e;->U0(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public V1()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lw4/e;->Z1()Lv4/d;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public W(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "/Items/{Id}/File"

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
    const/4 p1, 0x0

    .line 40
    new-array v0, p1, [Ljava/lang/String;

    .line 41
    .line 42
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    const-string v1, "Accept"

    .line 51
    .line 52
    invoke-interface {v8, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    :cond_0
    new-array p1, p1, [Ljava/lang/String;

    .line 56
    .line 57
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 58
    .line 59
    invoke-virtual {v0, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string v0, "Content-Type"

    .line 64
    .line 65
    invoke-interface {v8, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    if-eqz p2, :cond_1

    .line 69
    .line 70
    iget-object p1, p0, Lw4/e;->a:Lv4/b;

    .line 71
    .line 72
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    new-instance v0, Lw4/e$n0;

    .line 81
    .line 82
    invoke-direct {v0, p0, p2}, Lw4/e$n0;-><init>(Lw4/e;Lv4/i$b;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    :cond_1
    const-string p1, "apikeyauth"

    .line 89
    .line 90
    const-string p2, "embyauth"

    .line 91
    .line 92
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 97
    .line 98
    const-string v4, "GET"

    .line 99
    .line 100
    const/4 v7, 0x0

    .line 101
    move-object v11, p3

    .line 102
    invoke-virtual/range {v2 .. v11}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    return-object p1
.end method

.method public W0()Lv4/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lv4/d<",
            "Ljava/util/List<",
            "Ly4/l;",
            ">;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Lw4/e;->V0(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lw4/e$o1;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lw4/e$o1;-><init>(Lw4/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 16
    .line 17
    invoke-virtual {v2, v0, v1}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public W1(Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$H;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lw4/e$H;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$I;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lw4/e$I;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, v0, v1}, Lw4/e;->Y1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {v1, v0, p1}, Lv4/b;->n(Lb9/e;Lv4/a;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public final X(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lw4/e;->W(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getItemsByIdFile(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public X0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ly4/r;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p9}, Lw4/e;->b1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/r;

    .line 10
    .line 11
    return-object p1
.end method

.method public X1(Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    new-instance v6, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v7, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    new-array v1, v0, [Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 25
    .line 26
    invoke-virtual {v2, v1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    const-string v2, "Accept"

    .line 33
    .line 34
    invoke-interface {v6, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_0
    new-array v0, v0, [Ljava/lang/String;

    .line 38
    .line 39
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "Content-Type"

    .line 46
    .line 47
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 53
    .line 54
    invoke-virtual {v0}, Lv4/b;->u()Lb9/w;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Lb9/w;->B()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, Lw4/e$F;

    .line 63
    .line 64
    invoke-direct {v1, p0, p1}, Lw4/e$F;-><init>(Lw4/e;Lv4/i$b;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    :cond_1
    const-string p1, "apikeyauth"

    .line 71
    .line 72
    const-string v0, "embyauth"

    .line 73
    .line 74
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 79
    .line 80
    const-string v2, "POST"

    .line 81
    .line 82
    const-string v1, "/Library/Series/Updated"

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    move-object v9, p2

    .line 86
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    return-object p1
.end method

.method public Y(Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lw4/e;->X(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lv4/b;->k(Lb9/e;)Lv4/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public Y0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/r;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    move-object/from16 v13, p10

    .line 3
    .line 4
    if-eqz v13, :cond_0

    .line 5
    .line 6
    new-instance v0, Lw4/e$v1;

    .line 7
    .line 8
    invoke-direct {v0, p0, v13}, Lw4/e$v1;-><init>(Lw4/e;Lv4/a;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lw4/e$w1;

    .line 12
    .line 13
    invoke-direct {v1, p0, v13}, Lw4/e$w1;-><init>(Lw4/e;Lv4/a;)V

    .line 14
    .line 15
    .line 16
    move-object v10, v0

    .line 17
    move-object v11, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    move-object v10, v0

    .line 21
    move-object v11, v10

    .line 22
    :goto_0
    move-object v0, p0

    .line 23
    move-object v1, p1

    .line 24
    move-object/from16 v2, p2

    .line 25
    .line 26
    move-object/from16 v3, p3

    .line 27
    .line 28
    move-object/from16 v4, p4

    .line 29
    .line 30
    move-object/from16 v5, p5

    .line 31
    .line 32
    move-object/from16 v6, p6

    .line 33
    .line 34
    move-object/from16 v7, p7

    .line 35
    .line 36
    move-object/from16 v8, p8

    .line 37
    .line 38
    move-object/from16 v9, p9

    .line 39
    .line 40
    invoke-virtual/range {v0 .. v11}, Lw4/e;->a1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Lw4/e$x1;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lw4/e$x1;-><init>(Lw4/e;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 54
    .line 55
    invoke-virtual {v2, v0, v1, v13}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method public final Y1(Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/e;->X1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ly4/r;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p9}, Lw4/e;->d0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/r;

    .line 10
    .line 11
    return-object p1
.end method

.method public Z0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p2

    .line 3
    .line 4
    move-object/from16 v2, p3

    .line 5
    .line 6
    move-object/from16 v3, p4

    .line 7
    .line 8
    move-object/from16 v4, p5

    .line 9
    .line 10
    move-object/from16 v5, p6

    .line 11
    .line 12
    move-object/from16 v6, p7

    .line 13
    .line 14
    move-object/from16 v7, p8

    .line 15
    .line 16
    move-object/from16 v8, p9

    .line 17
    .line 18
    move-object/from16 v9, p10

    .line 19
    .line 20
    iget-object v10, v0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v11

    .line 26
    invoke-virtual {v10, v11}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    const-string v11, "/Movies/{Id}/Similar"

    .line 31
    .line 32
    const-string v12, "\\{Id\\}"

    .line 33
    .line 34
    invoke-virtual {v11, v12, v10}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v10

    .line 38
    new-instance v11, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v12, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    iget-object v13, v0, Lw4/e;->a:Lv4/b;

    .line 51
    .line 52
    const-string v14, "IncludeItemTypes"

    .line 53
    .line 54
    invoke-virtual {v13, v14, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 59
    .line 60
    .line 61
    :cond_0
    if-eqz v2, :cond_1

    .line 62
    .line 63
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 64
    .line 65
    const-string v13, "EnableImages"

    .line 66
    .line 67
    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 72
    .line 73
    .line 74
    :cond_1
    if-eqz v3, :cond_2

    .line 75
    .line 76
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 77
    .line 78
    const-string v2, "EnableUserData"

    .line 79
    .line 80
    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 85
    .line 86
    .line 87
    :cond_2
    if-eqz v4, :cond_3

    .line 88
    .line 89
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 90
    .line 91
    const-string v2, "ImageTypeLimit"

    .line 92
    .line 93
    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 98
    .line 99
    .line 100
    :cond_3
    if-eqz v5, :cond_4

    .line 101
    .line 102
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 103
    .line 104
    const-string v2, "EnableImageTypes"

    .line 105
    .line 106
    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 111
    .line 112
    .line 113
    :cond_4
    if-eqz v6, :cond_5

    .line 114
    .line 115
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 116
    .line 117
    const-string v2, "UserId"

    .line 118
    .line 119
    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 124
    .line 125
    .line 126
    :cond_5
    if-eqz v7, :cond_6

    .line 127
    .line 128
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 129
    .line 130
    const-string v2, "Limit"

    .line 131
    .line 132
    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 137
    .line 138
    .line 139
    :cond_6
    if-eqz v8, :cond_7

    .line 140
    .line 141
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 142
    .line 143
    const-string v2, "Fields"

    .line 144
    .line 145
    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 150
    .line 151
    .line 152
    :cond_7
    new-instance v1, Ljava/util/HashMap;

    .line 153
    .line 154
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 155
    .line 156
    .line 157
    new-instance v2, Ljava/util/HashMap;

    .line 158
    .line 159
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v3, "application/json"

    .line 163
    .line 164
    const-string v4, "application/xml"

    .line 165
    .line 166
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 171
    .line 172
    invoke-virtual {v4, v3}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    if-eqz v3, :cond_8

    .line 177
    .line 178
    const-string v4, "Accept"

    .line 179
    .line 180
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    :cond_8
    const/4 v3, 0x0

    .line 184
    new-array v3, v3, [Ljava/lang/String;

    .line 185
    .line 186
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 187
    .line 188
    invoke-virtual {v4, v3}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    const-string v4, "Content-Type"

    .line 193
    .line 194
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    if-eqz v9, :cond_9

    .line 198
    .line 199
    iget-object v3, v0, Lw4/e;->a:Lv4/b;

    .line 200
    .line 201
    invoke-virtual {v3}, Lv4/b;->u()Lb9/w;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    invoke-virtual {v3}, Lb9/w;->B()Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    new-instance v4, Lw4/e$t1;

    .line 210
    .line 211
    invoke-direct {v4, p0, v9}, Lw4/e$t1;-><init>(Lw4/e;Lv4/i$b;)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    :cond_9
    const-string v3, "apikeyauth"

    .line 218
    .line 219
    const-string v4, "embyauth"

    .line 220
    .line 221
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 226
    .line 227
    const-string v5, "GET"

    .line 228
    .line 229
    const/4 v6, 0x0

    .line 230
    move-object/from16 p1, v4

    .line 231
    .line 232
    move-object/from16 p2, v10

    .line 233
    .line 234
    move-object/from16 p3, v5

    .line 235
    .line 236
    move-object/from16 p4, v11

    .line 237
    .line 238
    move-object/from16 p5, v12

    .line 239
    .line 240
    move-object/from16 p6, v6

    .line 241
    .line 242
    move-object/from16 p7, v1

    .line 243
    .line 244
    move-object/from16 p8, v2

    .line 245
    .line 246
    move-object/from16 p9, v3

    .line 247
    .line 248
    move-object/from16 p10, p11

    .line 249
    .line 250
    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    return-object v1
.end method

.method public Z1()Lv4/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lv4/d<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, v0}, Lw4/e;->Y1(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lv4/b;->k(Lb9/e;)Lv4/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public a(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lw4/e;->j(Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public a0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/r;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    move-object/from16 v13, p10

    .line 3
    .line 4
    if-eqz v13, :cond_0

    .line 5
    .line 6
    new-instance v0, Lw4/e$s0;

    .line 7
    .line 8
    invoke-direct {v0, p0, v13}, Lw4/e$s0;-><init>(Lw4/e;Lv4/a;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lw4/e$t0;

    .line 12
    .line 13
    invoke-direct {v1, p0, v13}, Lw4/e$t0;-><init>(Lw4/e;Lv4/a;)V

    .line 14
    .line 15
    .line 16
    move-object v10, v0

    .line 17
    move-object v11, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    move-object v10, v0

    .line 21
    move-object v11, v10

    .line 22
    :goto_0
    move-object v0, p0

    .line 23
    move-object v1, p1

    .line 24
    move-object/from16 v2, p2

    .line 25
    .line 26
    move-object/from16 v3, p3

    .line 27
    .line 28
    move-object/from16 v4, p4

    .line 29
    .line 30
    move-object/from16 v5, p5

    .line 31
    .line 32
    move-object/from16 v6, p6

    .line 33
    .line 34
    move-object/from16 v7, p7

    .line 35
    .line 36
    move-object/from16 v8, p8

    .line 37
    .line 38
    move-object/from16 v9, p9

    .line 39
    .line 40
    invoke-virtual/range {v0 .. v11}, Lw4/e;->c0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Lw4/e$u0;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lw4/e$u0;-><init>(Lw4/e;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 54
    .line 55
    invoke-virtual {v2, v0, v1, v13}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method public final a1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p11}, Lw4/e;->Z0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getMoviesByIdSimilar(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public a2(Lv4/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw4/e;->a:Lv4/b;

    .line 2
    .line 3
    return-void
.end method

.method public b(Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$b0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lw4/e$b0;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$m0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lw4/e$m0;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lw4/e;->i(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lv4/b;->n(Lb9/e;Lv4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public b0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p2

    .line 3
    .line 4
    move-object/from16 v2, p3

    .line 5
    .line 6
    move-object/from16 v3, p4

    .line 7
    .line 8
    move-object/from16 v4, p5

    .line 9
    .line 10
    move-object/from16 v5, p6

    .line 11
    .line 12
    move-object/from16 v6, p7

    .line 13
    .line 14
    move-object/from16 v7, p8

    .line 15
    .line 16
    move-object/from16 v8, p9

    .line 17
    .line 18
    move-object/from16 v9, p10

    .line 19
    .line 20
    iget-object v10, v0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v11

    .line 26
    invoke-virtual {v10, v11}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    const-string v11, "/Items/{Id}/Similar"

    .line 31
    .line 32
    const-string v12, "\\{Id\\}"

    .line 33
    .line 34
    invoke-virtual {v11, v12, v10}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v10

    .line 38
    new-instance v11, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v12, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    iget-object v13, v0, Lw4/e;->a:Lv4/b;

    .line 51
    .line 52
    const-string v14, "IncludeItemTypes"

    .line 53
    .line 54
    invoke-virtual {v13, v14, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 59
    .line 60
    .line 61
    :cond_0
    if-eqz v2, :cond_1

    .line 62
    .line 63
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 64
    .line 65
    const-string v13, "EnableImages"

    .line 66
    .line 67
    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 72
    .line 73
    .line 74
    :cond_1
    if-eqz v3, :cond_2

    .line 75
    .line 76
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 77
    .line 78
    const-string v2, "EnableUserData"

    .line 79
    .line 80
    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 85
    .line 86
    .line 87
    :cond_2
    if-eqz v4, :cond_3

    .line 88
    .line 89
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 90
    .line 91
    const-string v2, "ImageTypeLimit"

    .line 92
    .line 93
    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 98
    .line 99
    .line 100
    :cond_3
    if-eqz v5, :cond_4

    .line 101
    .line 102
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 103
    .line 104
    const-string v2, "EnableImageTypes"

    .line 105
    .line 106
    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 111
    .line 112
    .line 113
    :cond_4
    if-eqz v6, :cond_5

    .line 114
    .line 115
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 116
    .line 117
    const-string v2, "UserId"

    .line 118
    .line 119
    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 124
    .line 125
    .line 126
    :cond_5
    if-eqz v7, :cond_6

    .line 127
    .line 128
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 129
    .line 130
    const-string v2, "Limit"

    .line 131
    .line 132
    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 137
    .line 138
    .line 139
    :cond_6
    if-eqz v8, :cond_7

    .line 140
    .line 141
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 142
    .line 143
    const-string v2, "Fields"

    .line 144
    .line 145
    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 150
    .line 151
    .line 152
    :cond_7
    new-instance v1, Ljava/util/HashMap;

    .line 153
    .line 154
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 155
    .line 156
    .line 157
    new-instance v2, Ljava/util/HashMap;

    .line 158
    .line 159
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v3, "application/json"

    .line 163
    .line 164
    const-string v4, "application/xml"

    .line 165
    .line 166
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 171
    .line 172
    invoke-virtual {v4, v3}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    if-eqz v3, :cond_8

    .line 177
    .line 178
    const-string v4, "Accept"

    .line 179
    .line 180
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    :cond_8
    const/4 v3, 0x0

    .line 184
    new-array v3, v3, [Ljava/lang/String;

    .line 185
    .line 186
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 187
    .line 188
    invoke-virtual {v4, v3}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    const-string v4, "Content-Type"

    .line 193
    .line 194
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    if-eqz v9, :cond_9

    .line 198
    .line 199
    iget-object v3, v0, Lw4/e;->a:Lv4/b;

    .line 200
    .line 201
    invoke-virtual {v3}, Lv4/b;->u()Lb9/w;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    invoke-virtual {v3}, Lb9/w;->B()Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    new-instance v4, Lw4/e$q0;

    .line 210
    .line 211
    invoke-direct {v4, p0, v9}, Lw4/e$q0;-><init>(Lw4/e;Lv4/i$b;)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    :cond_9
    const-string v3, "apikeyauth"

    .line 218
    .line 219
    const-string v4, "embyauth"

    .line 220
    .line 221
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 226
    .line 227
    const-string v5, "GET"

    .line 228
    .line 229
    const/4 v6, 0x0

    .line 230
    move-object/from16 p1, v4

    .line 231
    .line 232
    move-object/from16 p2, v10

    .line 233
    .line 234
    move-object/from16 p3, v5

    .line 235
    .line 236
    move-object/from16 p4, v11

    .line 237
    .line 238
    move-object/from16 p5, v12

    .line 239
    .line 240
    move-object/from16 p6, v6

    .line 241
    .line 242
    move-object/from16 p7, v1

    .line 243
    .line 244
    move-object/from16 p8, v2

    .line 245
    .line 246
    move-object/from16 p9, v3

    .line 247
    .line 248
    move-object/from16 p10, p11

    .line 249
    .line 250
    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    return-object v1
.end method

.method public b1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/r;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    const/4 v10, 0x0

    .line 3
    const/4 v11, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    invoke-virtual/range {v0 .. v11}, Lw4/e;->a1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lw4/e$u1;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lw4/e$u1;-><init>(Lw4/e;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 35
    .line 36
    invoke-virtual {v2, v0, v1}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public c(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lw4/e;->g(Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final c0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p11}, Lw4/e;->b0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getItemsByIdSimilar(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public c1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ly4/r;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p9}, Lw4/e;->g1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/r;

    .line 10
    .line 11
    return-object p1
.end method

.method public d(Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$I0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lw4/e$I0;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$T0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lw4/e$T0;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lw4/e;->f(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lv4/b;->n(Lb9/e;Lv4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public d0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/r;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    const/4 v10, 0x0

    .line 3
    const/4 v11, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    invoke-virtual/range {v0 .. v11}, Lw4/e;->c0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lw4/e$r0;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lw4/e$r0;-><init>(Lw4/e;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 35
    .line 36
    invoke-virtual {v2, v0, v1}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public d1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/r;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    move-object/from16 v13, p10

    .line 3
    .line 4
    if-eqz v13, :cond_0

    .line 5
    .line 6
    new-instance v0, Lw4/e$a;

    .line 7
    .line 8
    invoke-direct {v0, p0, v13}, Lw4/e$a;-><init>(Lw4/e;Lv4/a;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lw4/e$b;

    .line 12
    .line 13
    invoke-direct {v1, p0, v13}, Lw4/e$b;-><init>(Lw4/e;Lv4/a;)V

    .line 14
    .line 15
    .line 16
    move-object v10, v0

    .line 17
    move-object v11, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    move-object v10, v0

    .line 21
    move-object v11, v10

    .line 22
    :goto_0
    move-object v0, p0

    .line 23
    move-object v1, p1

    .line 24
    move-object/from16 v2, p2

    .line 25
    .line 26
    move-object/from16 v3, p3

    .line 27
    .line 28
    move-object/from16 v4, p4

    .line 29
    .line 30
    move-object/from16 v5, p5

    .line 31
    .line 32
    move-object/from16 v6, p6

    .line 33
    .line 34
    move-object/from16 v7, p7

    .line 35
    .line 36
    move-object/from16 v8, p8

    .line 37
    .line 38
    move-object/from16 v9, p9

    .line 39
    .line 40
    invoke-virtual/range {v0 .. v11}, Lw4/e;->f1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Lw4/e$c;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lw4/e$c;-><init>(Lw4/e;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 54
    .line 55
    invoke-virtual {v2, v0, v1, v13}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method public e(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "/Items/{Id}"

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
    const/4 p1, 0x0

    .line 40
    new-array v0, p1, [Ljava/lang/String;

    .line 41
    .line 42
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    const-string v1, "Accept"

    .line 51
    .line 52
    invoke-interface {v8, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    :cond_0
    new-array p1, p1, [Ljava/lang/String;

    .line 56
    .line 57
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 58
    .line 59
    invoke-virtual {v0, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string v0, "Content-Type"

    .line 64
    .line 65
    invoke-interface {v8, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    if-eqz p2, :cond_1

    .line 69
    .line 70
    iget-object p1, p0, Lw4/e;->a:Lv4/b;

    .line 71
    .line 72
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    new-instance v0, Lw4/e$x0;

    .line 81
    .line 82
    invoke-direct {v0, p0, p2}, Lw4/e$x0;-><init>(Lw4/e;Lv4/i$b;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    :cond_1
    const-string p1, "apikeyauth"

    .line 89
    .line 90
    const-string p2, "embyauth"

    .line 91
    .line 92
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 97
    .line 98
    const-string v4, "DELETE"

    .line 99
    .line 100
    const/4 v7, 0x0

    .line 101
    move-object v11, p3

    .line 102
    invoke-virtual/range {v2 .. v11}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    return-object p1
.end method

.method public e0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ly4/a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lw4/e;->i0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/a;

    .line 10
    .line 11
    return-object p1
.end method

.method public e1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p2

    .line 3
    .line 4
    move-object/from16 v2, p3

    .line 5
    .line 6
    move-object/from16 v3, p4

    .line 7
    .line 8
    move-object/from16 v4, p5

    .line 9
    .line 10
    move-object/from16 v5, p6

    .line 11
    .line 12
    move-object/from16 v6, p7

    .line 13
    .line 14
    move-object/from16 v7, p8

    .line 15
    .line 16
    move-object/from16 v8, p9

    .line 17
    .line 18
    move-object/from16 v9, p10

    .line 19
    .line 20
    iget-object v10, v0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v11

    .line 26
    invoke-virtual {v10, v11}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    const-string v11, "/Shows/{Id}/Similar"

    .line 31
    .line 32
    const-string v12, "\\{Id\\}"

    .line 33
    .line 34
    invoke-virtual {v11, v12, v10}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v10

    .line 38
    new-instance v11, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v12, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    iget-object v13, v0, Lw4/e;->a:Lv4/b;

    .line 51
    .line 52
    const-string v14, "IncludeItemTypes"

    .line 53
    .line 54
    invoke-virtual {v13, v14, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 59
    .line 60
    .line 61
    :cond_0
    if-eqz v2, :cond_1

    .line 62
    .line 63
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 64
    .line 65
    const-string v13, "EnableImages"

    .line 66
    .line 67
    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 72
    .line 73
    .line 74
    :cond_1
    if-eqz v3, :cond_2

    .line 75
    .line 76
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 77
    .line 78
    const-string v2, "EnableUserData"

    .line 79
    .line 80
    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 85
    .line 86
    .line 87
    :cond_2
    if-eqz v4, :cond_3

    .line 88
    .line 89
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 90
    .line 91
    const-string v2, "ImageTypeLimit"

    .line 92
    .line 93
    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 98
    .line 99
    .line 100
    :cond_3
    if-eqz v5, :cond_4

    .line 101
    .line 102
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 103
    .line 104
    const-string v2, "EnableImageTypes"

    .line 105
    .line 106
    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 111
    .line 112
    .line 113
    :cond_4
    if-eqz v6, :cond_5

    .line 114
    .line 115
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 116
    .line 117
    const-string v2, "UserId"

    .line 118
    .line 119
    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 124
    .line 125
    .line 126
    :cond_5
    if-eqz v7, :cond_6

    .line 127
    .line 128
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 129
    .line 130
    const-string v2, "Limit"

    .line 131
    .line 132
    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 137
    .line 138
    .line 139
    :cond_6
    if-eqz v8, :cond_7

    .line 140
    .line 141
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 142
    .line 143
    const-string v2, "Fields"

    .line 144
    .line 145
    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 150
    .line 151
    .line 152
    :cond_7
    new-instance v1, Ljava/util/HashMap;

    .line 153
    .line 154
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 155
    .line 156
    .line 157
    new-instance v2, Ljava/util/HashMap;

    .line 158
    .line 159
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v3, "application/json"

    .line 163
    .line 164
    const-string v4, "application/xml"

    .line 165
    .line 166
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 171
    .line 172
    invoke-virtual {v4, v3}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    if-eqz v3, :cond_8

    .line 177
    .line 178
    const-string v4, "Accept"

    .line 179
    .line 180
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    :cond_8
    const/4 v3, 0x0

    .line 184
    new-array v3, v3, [Ljava/lang/String;

    .line 185
    .line 186
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 187
    .line 188
    invoke-virtual {v4, v3}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    const-string v4, "Content-Type"

    .line 193
    .line 194
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    if-eqz v9, :cond_9

    .line 198
    .line 199
    iget-object v3, v0, Lw4/e;->a:Lv4/b;

    .line 200
    .line 201
    invoke-virtual {v3}, Lv4/b;->u()Lb9/w;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    invoke-virtual {v3}, Lb9/w;->B()Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    new-instance v4, Lw4/e$y1;

    .line 210
    .line 211
    invoke-direct {v4, p0, v9}, Lw4/e$y1;-><init>(Lw4/e;Lv4/i$b;)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    :cond_9
    const-string v3, "apikeyauth"

    .line 218
    .line 219
    const-string v4, "embyauth"

    .line 220
    .line 221
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 226
    .line 227
    const-string v5, "GET"

    .line 228
    .line 229
    const/4 v6, 0x0

    .line 230
    move-object/from16 p1, v4

    .line 231
    .line 232
    move-object/from16 p2, v10

    .line 233
    .line 234
    move-object/from16 p3, v5

    .line 235
    .line 236
    move-object/from16 p4, v11

    .line 237
    .line 238
    move-object/from16 p5, v12

    .line 239
    .line 240
    move-object/from16 p6, v6

    .line 241
    .line 242
    move-object/from16 p7, v1

    .line 243
    .line 244
    move-object/from16 p8, v2

    .line 245
    .line 246
    move-object/from16 p9, v3

    .line 247
    .line 248
    move-object/from16 p10, p11

    .line 249
    .line 250
    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    return-object v1
.end method

.method public final f(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lw4/e;->e(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling deleteItemsById(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public f0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/a;)Lb9/e;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Lv4/a<",
            "Ly4/a;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$y0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p4}, Lw4/e$y0;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$z0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p4}, Lw4/e$z0;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual/range {v1 .. v6}, Lw4/e;->h0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, Lw4/e$A0;

    .line 28
    .line 29
    invoke-direct {p2, p0}, Lw4/e$A0;-><init>(Lw4/e;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget-object p3, p0, Lw4/e;->a:Lv4/b;

    .line 37
    .line 38
    invoke-virtual {p3, p1, p2, p4}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 39
    .line 40
    .line 41
    return-object p1
.end method

.method public final f1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p11}, Lw4/e;->e1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getShowsByIdSimilar(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public g(Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lw4/e;->f(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lv4/b;->k(Lb9/e;)Lv4/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 10
    .line 11
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {v4, v5}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const-string v5, "/Items/{Id}/ThemeMedia"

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
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 40
    .line 41
    const-string v5, "UserId"

    .line 42
    .line 43
    invoke-virtual {v4, v5, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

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
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 53
    .line 54
    const-string v4, "InheritFromParent"

    .line 55
    .line 56
    invoke-virtual {v1, v4, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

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
    iget-object v2, v0, Lw4/e;->a:Lv4/b;

    .line 82
    .line 83
    invoke-virtual {v2, v1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v2, v0, Lw4/e;->a:Lv4/b;

    .line 98
    .line 99
    invoke-virtual {v2, v1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 111
    .line 112
    invoke-virtual {v1}, Lv4/b;->u()Lb9/w;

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
    new-instance v2, Lw4/e$v0;

    .line 121
    .line 122
    invoke-direct {v2, v0, v3}, Lw4/e$v0;-><init>(Lw4/e;Lv4/i$b;)V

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
    iget-object v7, v0, Lw4/e;->a:Lv4/b;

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
    invoke-virtual/range {v7 .. v16}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    return-object v1
.end method

.method public g1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/r;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    const/4 v10, 0x0

    .line 3
    const/4 v11, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    invoke-virtual/range {v0 .. v11}, Lw4/e;->f1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lw4/e$z1;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lw4/e$z1;-><init>(Lw4/e;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 35
    .line 36
    invoke-virtual {v2, v0, v1}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public h(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 14
    .line 15
    const-string v1, "Ids"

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
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object p1, p0, Lw4/e;->a:Lv4/b;

    .line 66
    .line 67
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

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
    new-instance v0, Lw4/e$Q;

    .line 76
    .line 77
    invoke-direct {v0, p0, p2}, Lw4/e$Q;-><init>(Lw4/e;Lv4/i$b;)V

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
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 92
    .line 93
    const-string v2, "DELETE"

    .line 94
    .line 95
    const-string v1, "/Items"

    .line 96
    .line 97
    const/4 v5, 0x0

    .line 98
    move-object v9, p3

    .line 99
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    return-object p1
.end method

.method public final h0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p5}, Lw4/e;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getItemsByIdThememedia(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public h1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ly4/r;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p9}, Lw4/e;->l1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/r;

    .line 10
    .line 11
    return-object p1
.end method

.method public final i(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lw4/e;->h(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'ids\' when calling deleteItems(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public i0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lv4/d;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ")",
            "Lv4/d<",
            "Ly4/a;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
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
    invoke-virtual/range {v0 .. v5}, Lw4/e;->h0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Lw4/e$w0;

    .line 12
    .line 13
    invoke-direct {p2, p0}, Lw4/e$w0;-><init>(Lw4/e;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-object p3, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {p3, p1, p2}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public i1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/r;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    move-object/from16 v13, p10

    .line 3
    .line 4
    if-eqz v13, :cond_0

    .line 5
    .line 6
    new-instance v0, Lw4/e$f;

    .line 7
    .line 8
    invoke-direct {v0, p0, v13}, Lw4/e$f;-><init>(Lw4/e;Lv4/a;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lw4/e$g;

    .line 12
    .line 13
    invoke-direct {v1, p0, v13}, Lw4/e$g;-><init>(Lw4/e;Lv4/a;)V

    .line 14
    .line 15
    .line 16
    move-object v10, v0

    .line 17
    move-object v11, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    move-object v10, v0

    .line 21
    move-object v11, v10

    .line 22
    :goto_0
    move-object v0, p0

    .line 23
    move-object v1, p1

    .line 24
    move-object/from16 v2, p2

    .line 25
    .line 26
    move-object/from16 v3, p3

    .line 27
    .line 28
    move-object/from16 v4, p4

    .line 29
    .line 30
    move-object/from16 v5, p5

    .line 31
    .line 32
    move-object/from16 v6, p6

    .line 33
    .line 34
    move-object/from16 v7, p7

    .line 35
    .line 36
    move-object/from16 v8, p8

    .line 37
    .line 38
    move-object/from16 v9, p9

    .line 39
    .line 40
    invoke-virtual/range {v0 .. v11}, Lw4/e;->k1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Lw4/e$h;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lw4/e$h;-><init>(Lw4/e;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 54
    .line 55
    invoke-virtual {v2, v0, v1, v13}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method public j(Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lw4/e;->i(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lv4/b;->k(Lb9/e;)Lv4/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public j0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ly4/t;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lw4/e;->n0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/t;

    .line 10
    .line 11
    return-object p1
.end method

.method public j1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p2

    .line 3
    .line 4
    move-object/from16 v2, p3

    .line 5
    .line 6
    move-object/from16 v3, p4

    .line 7
    .line 8
    move-object/from16 v4, p5

    .line 9
    .line 10
    move-object/from16 v5, p6

    .line 11
    .line 12
    move-object/from16 v6, p7

    .line 13
    .line 14
    move-object/from16 v7, p8

    .line 15
    .line 16
    move-object/from16 v8, p9

    .line 17
    .line 18
    move-object/from16 v9, p10

    .line 19
    .line 20
    iget-object v10, v0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v11

    .line 26
    invoke-virtual {v10, v11}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    const-string v11, "/Trailers/{Id}/Similar"

    .line 31
    .line 32
    const-string v12, "\\{Id\\}"

    .line 33
    .line 34
    invoke-virtual {v11, v12, v10}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v10

    .line 38
    new-instance v11, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v12, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    iget-object v13, v0, Lw4/e;->a:Lv4/b;

    .line 51
    .line 52
    const-string v14, "IncludeItemTypes"

    .line 53
    .line 54
    invoke-virtual {v13, v14, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 59
    .line 60
    .line 61
    :cond_0
    if-eqz v2, :cond_1

    .line 62
    .line 63
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 64
    .line 65
    const-string v13, "EnableImages"

    .line 66
    .line 67
    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 72
    .line 73
    .line 74
    :cond_1
    if-eqz v3, :cond_2

    .line 75
    .line 76
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 77
    .line 78
    const-string v2, "EnableUserData"

    .line 79
    .line 80
    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 85
    .line 86
    .line 87
    :cond_2
    if-eqz v4, :cond_3

    .line 88
    .line 89
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 90
    .line 91
    const-string v2, "ImageTypeLimit"

    .line 92
    .line 93
    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 98
    .line 99
    .line 100
    :cond_3
    if-eqz v5, :cond_4

    .line 101
    .line 102
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 103
    .line 104
    const-string v2, "EnableImageTypes"

    .line 105
    .line 106
    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 111
    .line 112
    .line 113
    :cond_4
    if-eqz v6, :cond_5

    .line 114
    .line 115
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 116
    .line 117
    const-string v2, "UserId"

    .line 118
    .line 119
    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 124
    .line 125
    .line 126
    :cond_5
    if-eqz v7, :cond_6

    .line 127
    .line 128
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 129
    .line 130
    const-string v2, "Limit"

    .line 131
    .line 132
    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 137
    .line 138
    .line 139
    :cond_6
    if-eqz v8, :cond_7

    .line 140
    .line 141
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 142
    .line 143
    const-string v2, "Fields"

    .line 144
    .line 145
    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 150
    .line 151
    .line 152
    :cond_7
    new-instance v1, Ljava/util/HashMap;

    .line 153
    .line 154
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 155
    .line 156
    .line 157
    new-instance v2, Ljava/util/HashMap;

    .line 158
    .line 159
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v3, "application/json"

    .line 163
    .line 164
    const-string v4, "application/xml"

    .line 165
    .line 166
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 171
    .line 172
    invoke-virtual {v4, v3}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    if-eqz v3, :cond_8

    .line 177
    .line 178
    const-string v4, "Accept"

    .line 179
    .line 180
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    :cond_8
    const/4 v3, 0x0

    .line 184
    new-array v3, v3, [Ljava/lang/String;

    .line 185
    .line 186
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 187
    .line 188
    invoke-virtual {v4, v3}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    const-string v4, "Content-Type"

    .line 193
    .line 194
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    if-eqz v9, :cond_9

    .line 198
    .line 199
    iget-object v3, v0, Lw4/e;->a:Lv4/b;

    .line 200
    .line 201
    invoke-virtual {v3}, Lv4/b;->u()Lb9/w;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    invoke-virtual {v3}, Lb9/w;->B()Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    new-instance v4, Lw4/e$d;

    .line 210
    .line 211
    invoke-direct {v4, p0, v9}, Lw4/e$d;-><init>(Lw4/e;Lv4/i$b;)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    :cond_9
    const-string v3, "apikeyauth"

    .line 218
    .line 219
    const-string v4, "embyauth"

    .line 220
    .line 221
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 226
    .line 227
    const-string v5, "GET"

    .line 228
    .line 229
    const/4 v6, 0x0

    .line 230
    move-object/from16 p1, v4

    .line 231
    .line 232
    move-object/from16 p2, v10

    .line 233
    .line 234
    move-object/from16 p3, v5

    .line 235
    .line 236
    move-object/from16 p4, v11

    .line 237
    .line 238
    move-object/from16 p5, v12

    .line 239
    .line 240
    move-object/from16 p6, v6

    .line 241
    .line 242
    move-object/from16 p7, v1

    .line 243
    .line 244
    move-object/from16 p8, v2

    .line 245
    .line 246
    move-object/from16 p9, v3

    .line 247
    .line 248
    move-object/from16 p10, p11

    .line 249
    .line 250
    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    return-object v1
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ly4/r;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p9}, Lw4/e;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/r;

    .line 10
    .line 11
    return-object p1
.end method

.method public k0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/a;)Lb9/e;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Lv4/a<",
            "Ly4/t;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$D0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p4}, Lw4/e$D0;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$E0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p4}, Lw4/e$E0;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual/range {v1 .. v6}, Lw4/e;->m0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, Lw4/e$F0;

    .line 28
    .line 29
    invoke-direct {p2, p0}, Lw4/e$F0;-><init>(Lw4/e;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget-object p3, p0, Lw4/e;->a:Lv4/b;

    .line 37
    .line 38
    invoke-virtual {p3, p1, p2, p4}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 39
    .line 40
    .line 41
    return-object p1
.end method

.method public final k1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p11}, Lw4/e;->j1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getTrailersByIdSimilar(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/r;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    move-object/from16 v13, p10

    .line 3
    .line 4
    if-eqz v13, :cond_0

    .line 5
    .line 6
    new-instance v0, Lw4/e$A1;

    .line 7
    .line 8
    invoke-direct {v0, p0, v13}, Lw4/e$A1;-><init>(Lw4/e;Lv4/a;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lw4/e$k;

    .line 12
    .line 13
    invoke-direct {v1, p0, v13}, Lw4/e$k;-><init>(Lw4/e;Lv4/a;)V

    .line 14
    .line 15
    .line 16
    move-object v10, v0

    .line 17
    move-object v11, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    move-object v10, v0

    .line 21
    move-object v11, v10

    .line 22
    :goto_0
    move-object v0, p0

    .line 23
    move-object v1, p1

    .line 24
    move-object/from16 v2, p2

    .line 25
    .line 26
    move-object/from16 v3, p3

    .line 27
    .line 28
    move-object/from16 v4, p4

    .line 29
    .line 30
    move-object/from16 v5, p5

    .line 31
    .line 32
    move-object/from16 v6, p6

    .line 33
    .line 34
    move-object/from16 v7, p7

    .line 35
    .line 36
    move-object/from16 v8, p8

    .line 37
    .line 38
    move-object/from16 v9, p9

    .line 39
    .line 40
    invoke-virtual/range {v0 .. v11}, Lw4/e;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Lw4/e$v;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lw4/e$v;-><init>(Lw4/e;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 54
    .line 55
    invoke-virtual {v2, v0, v1, v13}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method public l0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 10
    .line 11
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {v4, v5}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const-string v5, "/Items/{Id}/ThemeSongs"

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
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 40
    .line 41
    const-string v5, "UserId"

    .line 42
    .line 43
    invoke-virtual {v4, v5, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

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
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 53
    .line 54
    const-string v4, "InheritFromParent"

    .line 55
    .line 56
    invoke-virtual {v1, v4, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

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
    iget-object v2, v0, Lw4/e;->a:Lv4/b;

    .line 82
    .line 83
    invoke-virtual {v2, v1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v2, v0, Lw4/e;->a:Lv4/b;

    .line 98
    .line 99
    invoke-virtual {v2, v1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 111
    .line 112
    invoke-virtual {v1}, Lv4/b;->u()Lb9/w;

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
    new-instance v2, Lw4/e$B0;

    .line 121
    .line 122
    invoke-direct {v2, v0, v3}, Lw4/e$B0;-><init>(Lw4/e;Lv4/i$b;)V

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
    iget-object v7, v0, Lw4/e;->a:Lv4/b;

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
    invoke-virtual/range {v7 .. v16}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    return-object v1
.end method

.method public l1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/r;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    const/4 v10, 0x0

    .line 3
    const/4 v11, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    invoke-virtual/range {v0 .. v11}, Lw4/e;->k1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lw4/e$e;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lw4/e$e;-><init>(Lw4/e;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 35
    .line 36
    invoke-virtual {v2, v0, v1}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p2

    .line 3
    .line 4
    move-object/from16 v2, p3

    .line 5
    .line 6
    move-object/from16 v3, p4

    .line 7
    .line 8
    move-object/from16 v4, p5

    .line 9
    .line 10
    move-object/from16 v5, p6

    .line 11
    .line 12
    move-object/from16 v6, p7

    .line 13
    .line 14
    move-object/from16 v7, p8

    .line 15
    .line 16
    move-object/from16 v8, p9

    .line 17
    .line 18
    move-object/from16 v9, p10

    .line 19
    .line 20
    iget-object v10, v0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v11

    .line 26
    invoke-virtual {v10, v11}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    const-string v11, "/Albums/{Id}/Similar"

    .line 31
    .line 32
    const-string v12, "\\{Id\\}"

    .line 33
    .line 34
    invoke-virtual {v11, v12, v10}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v10

    .line 38
    new-instance v11, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v12, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    iget-object v13, v0, Lw4/e;->a:Lv4/b;

    .line 51
    .line 52
    const-string v14, "IncludeItemTypes"

    .line 53
    .line 54
    invoke-virtual {v13, v14, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 59
    .line 60
    .line 61
    :cond_0
    if-eqz v2, :cond_1

    .line 62
    .line 63
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 64
    .line 65
    const-string v13, "EnableImages"

    .line 66
    .line 67
    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 72
    .line 73
    .line 74
    :cond_1
    if-eqz v3, :cond_2

    .line 75
    .line 76
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 77
    .line 78
    const-string v2, "EnableUserData"

    .line 79
    .line 80
    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 85
    .line 86
    .line 87
    :cond_2
    if-eqz v4, :cond_3

    .line 88
    .line 89
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 90
    .line 91
    const-string v2, "ImageTypeLimit"

    .line 92
    .line 93
    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 98
    .line 99
    .line 100
    :cond_3
    if-eqz v5, :cond_4

    .line 101
    .line 102
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 103
    .line 104
    const-string v2, "EnableImageTypes"

    .line 105
    .line 106
    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 111
    .line 112
    .line 113
    :cond_4
    if-eqz v6, :cond_5

    .line 114
    .line 115
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 116
    .line 117
    const-string v2, "UserId"

    .line 118
    .line 119
    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 124
    .line 125
    .line 126
    :cond_5
    if-eqz v7, :cond_6

    .line 127
    .line 128
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 129
    .line 130
    const-string v2, "Limit"

    .line 131
    .line 132
    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 137
    .line 138
    .line 139
    :cond_6
    if-eqz v8, :cond_7

    .line 140
    .line 141
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 142
    .line 143
    const-string v2, "Fields"

    .line 144
    .line 145
    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 150
    .line 151
    .line 152
    :cond_7
    new-instance v1, Ljava/util/HashMap;

    .line 153
    .line 154
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 155
    .line 156
    .line 157
    new-instance v2, Ljava/util/HashMap;

    .line 158
    .line 159
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v3, "application/json"

    .line 163
    .line 164
    const-string v4, "application/xml"

    .line 165
    .line 166
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 171
    .line 172
    invoke-virtual {v4, v3}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    if-eqz v3, :cond_8

    .line 177
    .line 178
    const-string v4, "Accept"

    .line 179
    .line 180
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    :cond_8
    const/4 v3, 0x0

    .line 184
    new-array v3, v3, [Ljava/lang/String;

    .line 185
    .line 186
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 187
    .line 188
    invoke-virtual {v4, v3}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    const-string v4, "Content-Type"

    .line 193
    .line 194
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    if-eqz v9, :cond_9

    .line 198
    .line 199
    iget-object v3, v0, Lw4/e;->a:Lv4/b;

    .line 200
    .line 201
    invoke-virtual {v3}, Lv4/b;->u()Lb9/w;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    invoke-virtual {v3}, Lb9/w;->B()Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    new-instance v4, Lw4/e$e1;

    .line 210
    .line 211
    invoke-direct {v4, p0, v9}, Lw4/e$e1;-><init>(Lw4/e;Lv4/i$b;)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    :cond_9
    const-string v3, "apikeyauth"

    .line 218
    .line 219
    const-string v4, "embyauth"

    .line 220
    .line 221
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 226
    .line 227
    const-string v5, "GET"

    .line 228
    .line 229
    const/4 v6, 0x0

    .line 230
    move-object/from16 p1, v4

    .line 231
    .line 232
    move-object/from16 p2, v10

    .line 233
    .line 234
    move-object/from16 p3, v5

    .line 235
    .line 236
    move-object/from16 p4, v11

    .line 237
    .line 238
    move-object/from16 p5, v12

    .line 239
    .line 240
    move-object/from16 p6, v6

    .line 241
    .line 242
    move-object/from16 p7, v1

    .line 243
    .line 244
    move-object/from16 p8, v2

    .line 245
    .line 246
    move-object/from16 p9, v3

    .line 247
    .line 248
    move-object/from16 p10, p11

    .line 249
    .line 250
    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    return-object v1
.end method

.method public final m0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p5}, Lw4/e;->l0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getItemsByIdThemesongs(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public m1(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lw4/e;->q1(Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p11}, Lw4/e;->m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getAlbumsByIdSimilar(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public n0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lv4/d;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ")",
            "Lv4/d<",
            "Ly4/t;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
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
    invoke-virtual/range {v0 .. v5}, Lw4/e;->m0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Lw4/e$C0;

    .line 12
    .line 13
    invoke-direct {p2, p0}, Lw4/e$C0;-><init>(Lw4/e;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-object p3, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {p3, p1, p2}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public n1(Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$j;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lw4/e$j;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$l;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lw4/e$l;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lw4/e;->p1(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lv4/b;->n(Lb9/e;Lv4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/r;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    const/4 v10, 0x0

    .line 3
    const/4 v11, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    invoke-virtual/range {v0 .. v11}, Lw4/e;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lw4/e$p1;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lw4/e$p1;-><init>(Lw4/e;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 35
    .line 36
    invoke-virtual {v2, v0, v1}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public o0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ly4/t;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lw4/e;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/t;

    .line 10
    .line 11
    return-object p1
.end method

.method public o1(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "/Items/{Id}/Delete"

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
    const/4 p1, 0x0

    .line 40
    new-array v0, p1, [Ljava/lang/String;

    .line 41
    .line 42
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    const-string v1, "Accept"

    .line 51
    .line 52
    invoke-interface {v8, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    :cond_0
    new-array p1, p1, [Ljava/lang/String;

    .line 56
    .line 57
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 58
    .line 59
    invoke-virtual {v0, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string v0, "Content-Type"

    .line 64
    .line 65
    invoke-interface {v8, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    if-eqz p2, :cond_1

    .line 69
    .line 70
    iget-object p1, p0, Lw4/e;->a:Lv4/b;

    .line 71
    .line 72
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    new-instance v0, Lw4/e$i;

    .line 81
    .line 82
    invoke-direct {v0, p0, p2}, Lw4/e$i;-><init>(Lw4/e;Lv4/i$b;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    :cond_1
    const-string p1, "apikeyauth"

    .line 89
    .line 90
    const-string p2, "embyauth"

    .line 91
    .line 92
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 97
    .line 98
    const-string v4, "POST"

    .line 99
    .line 100
    const/4 v7, 0x0

    .line 101
    move-object v11, p3

    .line 102
    invoke-virtual/range {v2 .. v11}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    return-object p1
.end method

.method public p()Lv4/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public p0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/a;)Lb9/e;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Lv4/a<",
            "Ly4/t;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$J0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p4}, Lw4/e$J0;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$K0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p4}, Lw4/e$K0;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual/range {v1 .. v6}, Lw4/e;->r0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, Lw4/e$L0;

    .line 28
    .line 29
    invoke-direct {p2, p0}, Lw4/e$L0;-><init>(Lw4/e;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget-object p3, p0, Lw4/e;->a:Lv4/b;

    .line 37
    .line 38
    invoke-virtual {p3, p1, p2, p4}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 39
    .line 40
    .line 41
    return-object p1
.end method

.method public final p1(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lw4/e;->o1(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling postItemsByIdDelete(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ly4/r;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p9}, Lw4/e;->u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/r;

    .line 10
    .line 11
    return-object p1
.end method

.method public q0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 10
    .line 11
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {v4, v5}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const-string v5, "/Items/{Id}/ThemeVideos"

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
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 40
    .line 41
    const-string v5, "UserId"

    .line 42
    .line 43
    invoke-virtual {v4, v5, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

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
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 53
    .line 54
    const-string v4, "InheritFromParent"

    .line 55
    .line 56
    invoke-virtual {v1, v4, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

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
    iget-object v2, v0, Lw4/e;->a:Lv4/b;

    .line 82
    .line 83
    invoke-virtual {v2, v1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v2, v0, Lw4/e;->a:Lv4/b;

    .line 98
    .line 99
    invoke-virtual {v2, v1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 111
    .line 112
    invoke-virtual {v1}, Lv4/b;->u()Lb9/w;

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
    new-instance v2, Lw4/e$G0;

    .line 121
    .line 122
    invoke-direct {v2, v0, v3}, Lw4/e$G0;-><init>(Lw4/e;Lv4/i$b;)V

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
    iget-object v7, v0, Lw4/e;->a:Lv4/b;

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
    invoke-virtual/range {v7 .. v16}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    return-object v1
.end method

.method public q1(Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lw4/e;->p1(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lv4/b;->k(Lb9/e;)Lv4/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/r;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    move-object/from16 v13, p10

    .line 3
    .line 4
    if-eqz v13, :cond_0

    .line 5
    .line 6
    new-instance v0, Lw4/e$K;

    .line 7
    .line 8
    invoke-direct {v0, p0, v13}, Lw4/e$K;-><init>(Lw4/e;Lv4/a;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lw4/e$L;

    .line 12
    .line 13
    invoke-direct {v1, p0, v13}, Lw4/e$L;-><init>(Lw4/e;Lv4/a;)V

    .line 14
    .line 15
    .line 16
    move-object v10, v0

    .line 17
    move-object v11, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    move-object v10, v0

    .line 21
    move-object v11, v10

    .line 22
    :goto_0
    move-object v0, p0

    .line 23
    move-object v1, p1

    .line 24
    move-object/from16 v2, p2

    .line 25
    .line 26
    move-object/from16 v3, p3

    .line 27
    .line 28
    move-object/from16 v4, p4

    .line 29
    .line 30
    move-object/from16 v5, p5

    .line 31
    .line 32
    move-object/from16 v6, p6

    .line 33
    .line 34
    move-object/from16 v7, p7

    .line 35
    .line 36
    move-object/from16 v8, p8

    .line 37
    .line 38
    move-object/from16 v9, p9

    .line 39
    .line 40
    invoke-virtual/range {v0 .. v11}, Lw4/e;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Lw4/e$M;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lw4/e$M;-><init>(Lw4/e;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 54
    .line 55
    invoke-virtual {v2, v0, v1, v13}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method public final r0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p5}, Lw4/e;->q0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getItemsByIdThemevideos(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public r1(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lw4/e;->v1(Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p2

    .line 3
    .line 4
    move-object/from16 v2, p3

    .line 5
    .line 6
    move-object/from16 v3, p4

    .line 7
    .line 8
    move-object/from16 v4, p5

    .line 9
    .line 10
    move-object/from16 v5, p6

    .line 11
    .line 12
    move-object/from16 v6, p7

    .line 13
    .line 14
    move-object/from16 v7, p8

    .line 15
    .line 16
    move-object/from16 v8, p9

    .line 17
    .line 18
    move-object/from16 v9, p10

    .line 19
    .line 20
    iget-object v10, v0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    move-object/from16 v11, p1

    .line 23
    .line 24
    invoke-virtual {v10, v11}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v10

    .line 28
    const-string v11, "/Artists/{Id}/Similar"

    .line 29
    .line 30
    const-string v12, "\\{Id\\}"

    .line 31
    .line 32
    invoke-virtual {v11, v12, v10}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v10

    .line 36
    new-instance v11, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v12, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    iget-object v13, v0, Lw4/e;->a:Lv4/b;

    .line 49
    .line 50
    const-string v14, "IncludeItemTypes"

    .line 51
    .line 52
    invoke-virtual {v13, v14, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 57
    .line 58
    .line 59
    :cond_0
    if-eqz v2, :cond_1

    .line 60
    .line 61
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 62
    .line 63
    const-string v13, "EnableImages"

    .line 64
    .line 65
    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 70
    .line 71
    .line 72
    :cond_1
    if-eqz v3, :cond_2

    .line 73
    .line 74
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 75
    .line 76
    const-string v2, "EnableUserData"

    .line 77
    .line 78
    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 83
    .line 84
    .line 85
    :cond_2
    if-eqz v4, :cond_3

    .line 86
    .line 87
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 88
    .line 89
    const-string v2, "ImageTypeLimit"

    .line 90
    .line 91
    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 96
    .line 97
    .line 98
    :cond_3
    if-eqz v5, :cond_4

    .line 99
    .line 100
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 101
    .line 102
    const-string v2, "EnableImageTypes"

    .line 103
    .line 104
    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 109
    .line 110
    .line 111
    :cond_4
    if-eqz v6, :cond_5

    .line 112
    .line 113
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 114
    .line 115
    const-string v2, "UserId"

    .line 116
    .line 117
    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 122
    .line 123
    .line 124
    :cond_5
    if-eqz v7, :cond_6

    .line 125
    .line 126
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 127
    .line 128
    const-string v2, "Limit"

    .line 129
    .line 130
    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 135
    .line 136
    .line 137
    :cond_6
    if-eqz v8, :cond_7

    .line 138
    .line 139
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 140
    .line 141
    const-string v2, "Fields"

    .line 142
    .line 143
    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 148
    .line 149
    .line 150
    :cond_7
    new-instance v1, Ljava/util/HashMap;

    .line 151
    .line 152
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 153
    .line 154
    .line 155
    new-instance v2, Ljava/util/HashMap;

    .line 156
    .line 157
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 158
    .line 159
    .line 160
    const-string v3, "application/json"

    .line 161
    .line 162
    const-string v4, "application/xml"

    .line 163
    .line 164
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 169
    .line 170
    invoke-virtual {v4, v3}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    if-eqz v3, :cond_8

    .line 175
    .line 176
    const-string v4, "Accept"

    .line 177
    .line 178
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    :cond_8
    const/4 v3, 0x0

    .line 182
    new-array v3, v3, [Ljava/lang/String;

    .line 183
    .line 184
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 185
    .line 186
    invoke-virtual {v4, v3}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    const-string v4, "Content-Type"

    .line 191
    .line 192
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    if-eqz v9, :cond_9

    .line 196
    .line 197
    iget-object v3, v0, Lw4/e;->a:Lv4/b;

    .line 198
    .line 199
    invoke-virtual {v3}, Lv4/b;->u()Lb9/w;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    invoke-virtual {v3}, Lb9/w;->B()Ljava/util/List;

    .line 204
    .line 205
    .line 206
    move-result-object v3

    .line 207
    new-instance v4, Lw4/e$G;

    .line 208
    .line 209
    invoke-direct {v4, p0, v9}, Lw4/e$G;-><init>(Lw4/e;Lv4/i$b;)V

    .line 210
    .line 211
    .line 212
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    :cond_9
    const-string v3, "apikeyauth"

    .line 216
    .line 217
    const-string v4, "jellyfinauth"

    .line 218
    .line 219
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 224
    .line 225
    const-string v5, "GET"

    .line 226
    .line 227
    const/4 v6, 0x0

    .line 228
    move-object/from16 p1, v4

    .line 229
    .line 230
    move-object/from16 p2, v10

    .line 231
    .line 232
    move-object/from16 p3, v5

    .line 233
    .line 234
    move-object/from16 p4, v11

    .line 235
    .line 236
    move-object/from16 p5, v12

    .line 237
    .line 238
    move-object/from16 p6, v6

    .line 239
    .line 240
    move-object/from16 p7, v1

    .line 241
    .line 242
    move-object/from16 p8, v2

    .line 243
    .line 244
    move-object/from16 p9, v3

    .line 245
    .line 246
    move-object/from16 p10, p11

    .line 247
    .line 248
    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    return-object v1
.end method

.method public s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lv4/d;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ")",
            "Lv4/d<",
            "Ly4/t;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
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
    invoke-virtual/range {v0 .. v5}, Lw4/e;->r0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Lw4/e$H0;

    .line 12
    .line 13
    invoke-direct {p2, p0}, Lw4/e$H0;-><init>(Lw4/e;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-object p3, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {p3, p1, p2}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public s1(Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$n;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lw4/e$n;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$o;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lw4/e$o;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lw4/e;->u1(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lv4/b;->n(Lb9/e;Lv4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public final t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p11}, Lw4/e;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getArtistsByIdSimilar(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public t0(Ljava/lang/String;Ljava/lang/Boolean;)Ly4/f;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/e;->x0(Ljava/lang/String;Ljava/lang/Boolean;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/f;

    .line 10
    .line 11
    return-object p1
.end method

.method public t1(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 14
    .line 15
    const-string v1, "Ids"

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
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object p1, p0, Lw4/e;->a:Lv4/b;

    .line 66
    .line 67
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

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
    new-instance v0, Lw4/e$m;

    .line 76
    .line 77
    invoke-direct {v0, p0, p2}, Lw4/e$m;-><init>(Lw4/e;Lv4/i$b;)V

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
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 92
    .line 93
    const-string v2, "POST"

    .line 94
    .line 95
    const-string v1, "/Items/Delete"

    .line 96
    .line 97
    const/4 v5, 0x0

    .line 98
    move-object v9, p3

    .line 99
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    return-object p1
.end method

.method public u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/r;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    const/4 v10, 0x0

    .line 3
    const/4 v11, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    invoke-virtual/range {v0 .. v11}, Lw4/e;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lw4/e$J;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lw4/e$J;-><init>(Lw4/e;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 35
    .line 36
    invoke-virtual {v2, v0, v1}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public u0(Ljava/lang/String;Ljava/lang/Boolean;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Lv4/a<",
            "Ly4/f;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$O0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lw4/e$O0;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$P0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lw4/e$P0;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lw4/e;->w0(Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lw4/e$Q0;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lw4/e$Q0;-><init>(Lw4/e;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public final u1(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lw4/e;->t1(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'ids\' when calling postItemsDelete(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ly4/r;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p9}, Lw4/e;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly4/r;

    .line 10
    .line 11
    return-object p1
.end method

.method public v0(Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 14
    .line 15
    const-string v1, "UserId"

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
    iget-object p1, p0, Lw4/e;->a:Lv4/b;

    .line 27
    .line 28
    const-string v0, "IsFavorite"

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
    const-string p1, "application/json"

    .line 48
    .line 49
    const-string p2, "application/xml"

    .line 50
    .line 51
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iget-object p2, p0, Lw4/e;->a:Lv4/b;

    .line 56
    .line 57
    invoke-virtual {p2, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-eqz p1, :cond_2

    .line 62
    .line 63
    const-string p2, "Accept"

    .line 64
    .line 65
    invoke-interface {v6, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    :cond_2
    const/4 p1, 0x0

    .line 69
    new-array p1, p1, [Ljava/lang/String;

    .line 70
    .line 71
    iget-object p2, p0, Lw4/e;->a:Lv4/b;

    .line 72
    .line 73
    invoke-virtual {p2, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    const-string p2, "Content-Type"

    .line 78
    .line 79
    invoke-interface {v6, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    if-eqz p3, :cond_3

    .line 83
    .line 84
    iget-object p1, p0, Lw4/e;->a:Lv4/b;

    .line 85
    .line 86
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    new-instance p2, Lw4/e$M0;

    .line 95
    .line 96
    invoke-direct {p2, p0, p3}, Lw4/e$M0;-><init>(Lw4/e;Lv4/i$b;)V

    .line 97
    .line 98
    .line 99
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    :cond_3
    const-string p1, "apikeyauth"

    .line 103
    .line 104
    const-string p2, "embyauth"

    .line 105
    .line 106
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 111
    .line 112
    const-string v2, "GET"

    .line 113
    .line 114
    const-string v1, "/Items/Counts"

    .line 115
    .line 116
    const/4 v5, 0x0

    .line 117
    move-object v9, p4

    .line 118
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    return-object p1
.end method

.method public v1(Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lw4/e;->u1(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lv4/b;->k(Lb9/e;)Lv4/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/r;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    move-object/from16 v13, p10

    .line 3
    .line 4
    if-eqz v13, :cond_0

    .line 5
    .line 6
    new-instance v0, Lw4/e$P;

    .line 7
    .line 8
    invoke-direct {v0, p0, v13}, Lw4/e$P;-><init>(Lw4/e;Lv4/a;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lw4/e$R;

    .line 12
    .line 13
    invoke-direct {v1, p0, v13}, Lw4/e$R;-><init>(Lw4/e;Lv4/a;)V

    .line 14
    .line 15
    .line 16
    move-object v10, v0

    .line 17
    move-object v11, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    move-object v10, v0

    .line 21
    move-object v11, v10

    .line 22
    :goto_0
    move-object v0, p0

    .line 23
    move-object v1, p1

    .line 24
    move-object/from16 v2, p2

    .line 25
    .line 26
    move-object/from16 v3, p3

    .line 27
    .line 28
    move-object/from16 v4, p4

    .line 29
    .line 30
    move-object/from16 v5, p5

    .line 31
    .line 32
    move-object/from16 v6, p6

    .line 33
    .line 34
    move-object/from16 v7, p7

    .line 35
    .line 36
    move-object/from16 v8, p8

    .line 37
    .line 38
    move-object/from16 v9, p9

    .line 39
    .line 40
    invoke-virtual/range {v0 .. v11}, Lw4/e;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Lw4/e$S;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lw4/e$S;-><init>(Lw4/e;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 54
    .line 55
    invoke-virtual {v2, v0, v1, v13}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method public final w0(Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lw4/e;->v0(Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public w1(Ly4/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lw4/e;->A1(Ly4/n;)Lv4/d;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p2

    .line 3
    .line 4
    move-object/from16 v2, p3

    .line 5
    .line 6
    move-object/from16 v3, p4

    .line 7
    .line 8
    move-object/from16 v4, p5

    .line 9
    .line 10
    move-object/from16 v5, p6

    .line 11
    .line 12
    move-object/from16 v6, p7

    .line 13
    .line 14
    move-object/from16 v7, p8

    .line 15
    .line 16
    move-object/from16 v8, p9

    .line 17
    .line 18
    move-object/from16 v9, p10

    .line 19
    .line 20
    iget-object v10, v0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v11

    .line 26
    invoke-virtual {v10, v11}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    const-string v11, "/Games/{Id}/Similar"

    .line 31
    .line 32
    const-string v12, "\\{Id\\}"

    .line 33
    .line 34
    invoke-virtual {v11, v12, v10}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v10

    .line 38
    new-instance v11, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v12, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    iget-object v13, v0, Lw4/e;->a:Lv4/b;

    .line 51
    .line 52
    const-string v14, "IncludeItemTypes"

    .line 53
    .line 54
    invoke-virtual {v13, v14, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 59
    .line 60
    .line 61
    :cond_0
    if-eqz v2, :cond_1

    .line 62
    .line 63
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 64
    .line 65
    const-string v13, "EnableImages"

    .line 66
    .line 67
    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 72
    .line 73
    .line 74
    :cond_1
    if-eqz v3, :cond_2

    .line 75
    .line 76
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 77
    .line 78
    const-string v2, "EnableUserData"

    .line 79
    .line 80
    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 85
    .line 86
    .line 87
    :cond_2
    if-eqz v4, :cond_3

    .line 88
    .line 89
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 90
    .line 91
    const-string v2, "ImageTypeLimit"

    .line 92
    .line 93
    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 98
    .line 99
    .line 100
    :cond_3
    if-eqz v5, :cond_4

    .line 101
    .line 102
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 103
    .line 104
    const-string v2, "EnableImageTypes"

    .line 105
    .line 106
    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 111
    .line 112
    .line 113
    :cond_4
    if-eqz v6, :cond_5

    .line 114
    .line 115
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 116
    .line 117
    const-string v2, "UserId"

    .line 118
    .line 119
    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 124
    .line 125
    .line 126
    :cond_5
    if-eqz v7, :cond_6

    .line 127
    .line 128
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 129
    .line 130
    const-string v2, "Limit"

    .line 131
    .line 132
    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 137
    .line 138
    .line 139
    :cond_6
    if-eqz v8, :cond_7

    .line 140
    .line 141
    iget-object v1, v0, Lw4/e;->a:Lv4/b;

    .line 142
    .line 143
    const-string v2, "Fields"

    .line 144
    .line 145
    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-interface {v11, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 150
    .line 151
    .line 152
    :cond_7
    new-instance v1, Ljava/util/HashMap;

    .line 153
    .line 154
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 155
    .line 156
    .line 157
    new-instance v2, Ljava/util/HashMap;

    .line 158
    .line 159
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v3, "application/json"

    .line 163
    .line 164
    const-string v4, "application/xml"

    .line 165
    .line 166
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 171
    .line 172
    invoke-virtual {v4, v3}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    if-eqz v3, :cond_8

    .line 177
    .line 178
    const-string v4, "Accept"

    .line 179
    .line 180
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    :cond_8
    const/4 v3, 0x0

    .line 184
    new-array v3, v3, [Ljava/lang/String;

    .line 185
    .line 186
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 187
    .line 188
    invoke-virtual {v4, v3}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    const-string v4, "Content-Type"

    .line 193
    .line 194
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    if-eqz v9, :cond_9

    .line 198
    .line 199
    iget-object v3, v0, Lw4/e;->a:Lv4/b;

    .line 200
    .line 201
    invoke-virtual {v3}, Lv4/b;->u()Lb9/w;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    invoke-virtual {v3}, Lb9/w;->B()Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    new-instance v4, Lw4/e$N;

    .line 210
    .line 211
    invoke-direct {v4, p0, v9}, Lw4/e$N;-><init>(Lw4/e;Lv4/i$b;)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    :cond_9
    const-string v3, "apikeyauth"

    .line 218
    .line 219
    const-string v4, "embyauth"

    .line 220
    .line 221
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    iget-object v4, v0, Lw4/e;->a:Lv4/b;

    .line 226
    .line 227
    const-string v5, "GET"

    .line 228
    .line 229
    const/4 v6, 0x0

    .line 230
    move-object/from16 p1, v4

    .line 231
    .line 232
    move-object/from16 p2, v10

    .line 233
    .line 234
    move-object/from16 p3, v5

    .line 235
    .line 236
    move-object/from16 p4, v11

    .line 237
    .line 238
    move-object/from16 p5, v12

    .line 239
    .line 240
    move-object/from16 p6, v6

    .line 241
    .line 242
    move-object/from16 p7, v1

    .line 243
    .line 244
    move-object/from16 p8, v2

    .line 245
    .line 246
    move-object/from16 p9, v3

    .line 247
    .line 248
    move-object/from16 p10, p11

    .line 249
    .line 250
    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    return-object v1
.end method

.method public x0(Ljava/lang/String;Ljava/lang/Boolean;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ")",
            "Lv4/d<",
            "Ly4/f;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0, v0}, Lw4/e;->w0(Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lw4/e$N0;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lw4/e$N0;-><init>(Lw4/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public x1(Ly4/n;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/n;",
            "Lv4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$q;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lw4/e$q;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$r;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lw4/e$r;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lw4/e;->z1(Ly4/n;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lv4/b;->n(Lb9/e;Lv4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public final y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p11}, Lw4/e;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'id\' when calling getGamesByIdSimilar(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public y0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ly4/q;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lw4/e;->C0()Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/List;

    .line 10
    .line 11
    return-object v0
.end method

.method public y1(Ly4/n;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    new-instance v6, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v7, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    new-array v0, v0, [Ljava/lang/String;

    .line 23
    .line 24
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const-string v1, "Accept"

    .line 33
    .line 34
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_0
    const-string v0, "application/json"

    .line 38
    .line 39
    const-string v1, "application/xml"

    .line 40
    .line 41
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget-object v1, p0, Lw4/e;->a:Lv4/b;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const-string v1, "Content-Type"

    .line 52
    .line 53
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    if-eqz p2, :cond_1

    .line 57
    .line 58
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 59
    .line 60
    invoke-virtual {v0}, Lv4/b;->u()Lb9/w;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lb9/w;->B()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    new-instance v1, Lw4/e$p;

    .line 69
    .line 70
    invoke-direct {v1, p0, p2}, Lw4/e$p;-><init>(Lw4/e;Lv4/i$b;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :cond_1
    const-string p2, "apikeyauth"

    .line 77
    .line 78
    const-string v0, "embyauth"

    .line 79
    .line 80
    filled-new-array {p2, v0}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    iget-object v0, p0, Lw4/e;->a:Lv4/b;

    .line 85
    .line 86
    const-string v2, "POST"

    .line 87
    .line 88
    const-string v1, "/Library/Media/Updated"

    .line 89
    .line 90
    move-object v5, p1

    .line 91
    move-object v9, p3

    .line 92
    invoke-virtual/range {v0 .. v9}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method public z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lv4/d;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/r;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object v12, p0

    .line 2
    const/4 v10, 0x0

    .line 3
    const/4 v11, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    invoke-virtual/range {v0 .. v11}, Lw4/e;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lw4/e$O;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lw4/e$O;-><init>(Lw4/e;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v2, v12, Lw4/e;->a:Lv4/b;

    .line 35
    .line 36
    invoke-virtual {v2, v0, v1}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public z0(Lv4/a;)Lb9/e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv4/a<",
            "Ljava/util/List<",
            "Ly4/q;",
            ">;>;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/e$U0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lw4/e$U0;-><init>(Lw4/e;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/e$V0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lw4/e$V0;-><init>(Lw4/e;Lv4/a;)V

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
    invoke-virtual {p0, v0, v1}, Lw4/e;->B0(Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lw4/e$W0;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lw4/e$W0;-><init>(Lw4/e;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lw4/e;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v2, v0, v1, p1}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public final z1(Ly4/n;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lw4/e;->y1(Ly4/n;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lv4/c;

    .line 9
    .line 10
    const-string p2, "Missing the required parameter \'body\' when calling postLibraryMediaUpdated(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method
