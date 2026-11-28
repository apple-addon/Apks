.class public Lr4/j0;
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

    invoke-direct {p0, v0}, Lr4/j0;-><init>(Lq4/e;)V

    return-void
.end method

.method public constructor <init>(Lq4/e;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lr4/j0;->a:Lq4/e;

    return-void
.end method


# virtual methods
.method public a()Lq4/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lr4/j0;->a:Lq4/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Ljava/lang/String;Ljava/lang/Boolean;)Lt4/c2;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/j0;->f(Ljava/lang/String;Ljava/lang/Boolean;)Lq4/g;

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
    check-cast p1, Lt4/c2;

    .line 10
    .line 11
    return-object p1
.end method

.method public c(Ljava/lang/String;Ljava/lang/Boolean;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Lq4/a<",
            "Lt4/c2;",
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
    if-eqz p3, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/j0$c;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/j0$c;-><init>(Lr4/j0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/j0$d;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/j0$d;-><init>(Lr4/j0;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/j0;->e(Ljava/lang/String;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lr4/j0$e;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lr4/j0$e;-><init>(Lr4/j0;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lr4/j0;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public d(Ljava/lang/String;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    move-object/from16 v2, p3

    .line 6
    .line 7
    iget-object v3, v0, Lr4/j0;->a:Lq4/e;

    .line 8
    .line 9
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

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
    const-string v4, "/Users/{UserId}/Views"

    .line 18
    .line 19
    const-string v5, "\\{UserId\\}"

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
    iget-object v3, v0, Lr4/j0;->a:Lq4/e;

    .line 38
    .line 39
    const-string v4, "IncludeExternalContent"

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
    iget-object v3, v0, Lr4/j0;->a:Lq4/e;

    .line 67
    .line 68
    invoke-virtual {v3, v1}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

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
    new-array v3, v1, [Ljava/lang/String;

    .line 81
    .line 82
    iget-object v4, v0, Lr4/j0;->a:Lq4/e;

    .line 83
    .line 84
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    const-string v4, "Content-Type"

    .line 89
    .line 90
    invoke-interface {v12, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    if-eqz v2, :cond_2

    .line 94
    .line 95
    iget-object v3, v0, Lr4/j0;->a:Lq4/e;

    .line 96
    .line 97
    invoke-virtual {v3}, Lq4/e;->u()Lb9/w;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-virtual {v3}, Lb9/w;->B()Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    new-instance v4, Lr4/j0$a;

    .line 106
    .line 107
    invoke-direct {v4, v0, v2}, Lr4/j0$a;-><init>(Lr4/j0;Lq4/l$b;)V

    .line 108
    .line 109
    .line 110
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    :cond_2
    new-array v14, v1, [Ljava/lang/String;

    .line 114
    .line 115
    iget-object v6, v0, Lr4/j0;->a:Lq4/e;

    .line 116
    .line 117
    const-string v8, "GET"

    .line 118
    .line 119
    const/4 v11, 0x0

    .line 120
    move-object/from16 v15, p4

    .line 121
    .line 122
    invoke-virtual/range {v6 .. v15}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    return-object v1
.end method

.method public final e(Ljava/lang/String;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/j0;->d(Ljava/lang/String;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'includeExternalContent\' when calling getUsersByUseridViews(Async)"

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
    const-string p2, "Missing the required parameter \'userId\' when calling getUsersByUseridViews(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public f(Ljava/lang/String;Ljava/lang/Boolean;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ")",
            "Lq4/g<",
            "Lt4/c2;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/j0;->e(Ljava/lang/String;Ljava/lang/Boolean;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lr4/j0$b;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lr4/j0$b;-><init>(Lr4/j0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lr4/j0;->a:Lq4/e;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2}, Lq4/e;->l(Lb9/e;Ljava/lang/reflect/Type;)Lq4/g;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public g(Lq4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr4/j0;->a:Lq4/e;

    .line 2
    .line 3
    return-void
.end method
