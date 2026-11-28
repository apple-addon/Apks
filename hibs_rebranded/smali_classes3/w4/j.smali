.class public Lw4/j;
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

    invoke-direct {p0, v0}, Lw4/j;-><init>(Lv4/b;)V

    return-void
.end method

.method public constructor <init>(Lv4/b;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lw4/j;->a:Lv4/b;

    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    const-string v0, "/Users/{UserId}/Items/{Id}/LocalTrailers"

    .line 12
    .line 13
    const-string v1, "\\{UserId\\}"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p2}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const-string v0, "\\{Id\\}"

    .line 30
    .line 31
    invoke-virtual {p1, v0, p2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v4, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v5, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v7, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v8, Ljava/util/HashMap;

    .line 51
    .line 52
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string p1, "application/json"

    .line 56
    .line 57
    const-string p2, "application/xml"

    .line 58
    .line 59
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    const-string p2, "Accept"

    .line 72
    .line 73
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    :cond_0
    const/4 p1, 0x0

    .line 77
    new-array p1, p1, [Ljava/lang/String;

    .line 78
    .line 79
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string p2, "Content-Type"

    .line 86
    .line 87
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    if-eqz p3, :cond_1

    .line 91
    .line 92
    iget-object p1, p0, Lw4/j;->a:Lv4/b;

    .line 93
    .line 94
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance p2, Lw4/j$r;

    .line 103
    .line 104
    invoke-direct {p2, p0, p3}, Lw4/j$r;-><init>(Lw4/j;Lv4/i$b;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_1
    const-string p1, "apikeyauth"

    .line 111
    .line 112
    const-string p2, "jellyfinauth"

    .line 113
    .line 114
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    iget-object v1, p0, Lw4/j;->a:Lv4/b;

    .line 119
    .line 120
    const-string v3, "GET"

    .line 121
    .line 122
    const/4 v6, 0x0

    .line 123
    move-object v10, p4

    .line 124
    invoke-virtual/range {v1 .. v10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

.method public final B(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lw4/j;->A(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance p1, Lv4/c;

    .line 11
    .line 12
    const-string p2, "Missing the required parameter \'id\' when calling getUsersByUseridItemsByIdLocaltrailers(Async)"

    .line 13
    .line 14
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    new-instance p1, Lv4/c;

    .line 19
    .line 20
    const-string p2, "Missing the required parameter \'userId\' when calling getUsersByUseridItemsByIdLocaltrailers(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public C(Ljava/lang/String;Ljava/lang/String;)Lv4/d;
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lw4/j;->B(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lw4/j$s;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lw4/j$s;-><init>(Lw4/j;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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

.method public D(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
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
    invoke-virtual {p0, p1, p2}, Lw4/j;->H(Ljava/lang/String;Ljava/lang/String;)Lv4/d;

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

.method public E(Ljava/lang/String;Ljava/lang/String;Lv4/a;)Lb9/e;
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
    new-instance v0, Lw4/j$z;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lw4/j$z;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$A;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lw4/j$A;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lw4/j;->G(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lw4/j$B;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lw4/j$B;-><init>(Lw4/j;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public F(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    const-string v0, "/Users/{UserId}/Items/{Id}/SpecialFeatures"

    .line 12
    .line 13
    const-string v1, "\\{UserId\\}"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p2}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const-string v0, "\\{Id\\}"

    .line 30
    .line 31
    invoke-virtual {p1, v0, p2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v4, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v5, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v7, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v8, Ljava/util/HashMap;

    .line 51
    .line 52
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string p1, "application/json"

    .line 56
    .line 57
    const-string p2, "application/xml"

    .line 58
    .line 59
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    const-string p2, "Accept"

    .line 72
    .line 73
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    :cond_0
    const/4 p1, 0x0

    .line 77
    new-array p1, p1, [Ljava/lang/String;

    .line 78
    .line 79
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string p2, "Content-Type"

    .line 86
    .line 87
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    if-eqz p3, :cond_1

    .line 91
    .line 92
    iget-object p1, p0, Lw4/j;->a:Lv4/b;

    .line 93
    .line 94
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance p2, Lw4/j$x;

    .line 103
    .line 104
    invoke-direct {p2, p0, p3}, Lw4/j$x;-><init>(Lw4/j;Lv4/i$b;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_1
    const-string p1, "apikeyauth"

    .line 111
    .line 112
    const-string p2, "jellyfinauth"

    .line 113
    .line 114
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    iget-object v1, p0, Lw4/j;->a:Lv4/b;

    .line 119
    .line 120
    const-string v3, "GET"

    .line 121
    .line 122
    const/4 v6, 0x0

    .line 123
    move-object v10, p4

    .line 124
    invoke-virtual/range {v1 .. v10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

.method public final G(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lw4/j;->F(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance p1, Lv4/c;

    .line 11
    .line 12
    const-string p2, "Missing the required parameter \'id\' when calling getUsersByUseridItemsByIdSpecialfeatures(Async)"

    .line 13
    .line 14
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    new-instance p1, Lv4/c;

    .line 19
    .line 20
    const-string p2, "Missing the required parameter \'userId\' when calling getUsersByUseridItemsByIdSpecialfeatures(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public H(Ljava/lang/String;Ljava/lang/String;)Lv4/d;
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lw4/j;->G(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lw4/j$y;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lw4/j$y;-><init>(Lw4/j;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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

.method public final I(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lw4/j;->s(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance p1, Lv4/c;

    .line 11
    .line 12
    const-string p2, "Missing the required parameter \'id\' when calling getUsersByUseridItemsById(Async)"

    .line 13
    .line 14
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    new-instance p1, Lv4/c;

    .line 19
    .line 20
    const-string p2, "Missing the required parameter \'userId\' when calling getUsersByUseridItemsById(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public J(Ljava/lang/String;Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0, v0}, Lw4/j;->I(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lw4/j$h;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lw4/j$h;-><init>(Lw4/j;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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

.method public K(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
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
    invoke-virtual/range {p0 .. p13}, Lw4/j;->O(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Lv4/d;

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

.method public L(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lv4/a;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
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
    move-object/from16 v15, p0

    move-object/from16 v14, p14

    if-eqz v14, :cond_0

    .line 2
    new-instance v0, Lw4/j$E;

    invoke-direct {v0, v15, v14}, Lw4/j$E;-><init>(Lw4/j;Lv4/a;)V

    .line 3
    new-instance v1, Lw4/j$F;

    invoke-direct {v1, v15, v14}, Lw4/j$F;-><init>(Lw4/j;Lv4/a;)V

    move-object/from16 v16, v0

    move-object/from16 v17, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    move-object/from16 v16, v0

    move-object/from16 v17, v16

    :goto_0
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

    move-object/from16 v14, v16

    move-object/from16 v15, v17

    .line 4
    invoke-virtual/range {v0 .. v15}, Lw4/j;->N(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    move-result-object v0

    .line 5
    new-instance v1, Lw4/j$H;

    move-object/from16 v2, p0

    invoke-direct {v1, v2}, Lw4/j$H;-><init>(Lw4/j;)V

    .line 6
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    move-result-object v1

    .line 7
    iget-object v3, v2, Lw4/j;->a:Lv4/b;

    move-object/from16 v4, p14

    invoke-virtual {v3, v0, v1, v4}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    return-object v0
.end method

.method public M(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    move-object/from16 v8, p9

    move-object/from16 v9, p10

    move-object/from16 v10, p11

    move-object/from16 v11, p12

    move-object/from16 v12, p13

    move-object/from16 v13, p14

    .line 2
    iget-object v14, v0, Lw4/j;->a:Lv4/b;

    .line 3
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v14, v15}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const-string v15, "/Users/{UserId}/Items/Latest"

    const-string v13, "\\{UserId\\}"

    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 4
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 5
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    if-eqz v1, :cond_0

    move-object/from16 v16, v15

    .line 6
    iget-object v15, v0, Lw4/j;->a:Lv4/b;

    move-object/from16 v17, v13

    const-string v13, "Limit"

    invoke-virtual {v15, v13, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_0
    move-object/from16 v17, v13

    move-object/from16 v16, v15

    :goto_0
    if-eqz v2, :cond_1

    .line 7
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

    const-string v13, "ParentId"

    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1
    if-eqz v3, :cond_2

    .line 8
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

    const-string v2, "Fields"

    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2
    if-eqz v4, :cond_3

    .line 9
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

    const-string v2, "IncludeItemTypes"

    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3
    if-eqz v5, :cond_4

    .line 10
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

    const-string v2, "MediaTypes"

    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4
    if-eqz v6, :cond_5

    .line 11
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

    const-string v2, "IsFolder"

    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_5
    if-eqz v7, :cond_6

    .line 12
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

    const-string v2, "IsPlayed"

    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_6
    if-eqz v8, :cond_7

    .line 13
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

    const-string v2, "GroupItems"

    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_7
    if-eqz v9, :cond_8

    .line 14
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

    const-string v2, "EnableImages"

    invoke-virtual {v1, v2, v9}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_8
    if-eqz v10, :cond_9

    .line 15
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

    const-string v2, "ImageTypeLimit"

    invoke-virtual {v1, v2, v10}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_9
    if-eqz v11, :cond_a

    .line 16
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

    const-string v2, "EnableImageTypes"

    invoke-virtual {v1, v2, v11}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_a
    if-eqz v12, :cond_b

    .line 17
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

    const-string v2, "EnableUserData"

    invoke-virtual {v1, v2, v12}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 18
    :cond_b
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 19
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 20
    const-string v3, "application/json"

    const-string v4, "application/xml"

    filled-new-array {v3, v4}, [Ljava/lang/String;

    move-result-object v3

    .line 21
    iget-object v4, v0, Lw4/j;->a:Lv4/b;

    invoke-virtual {v4, v3}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_c

    .line 22
    const-string v4, "Accept"

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_c
    const/4 v3, 0x0

    .line 23
    new-array v3, v3, [Ljava/lang/String;

    .line 24
    iget-object v4, v0, Lw4/j;->a:Lv4/b;

    invoke-virtual {v4, v3}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 25
    const-string v4, "Content-Type"

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v3, p14

    if-eqz v3, :cond_d

    .line 26
    iget-object v4, v0, Lw4/j;->a:Lv4/b;

    invoke-virtual {v4}, Lv4/b;->u()Lb9/w;

    move-result-object v4

    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    move-result-object v4

    new-instance v5, Lw4/j$C;

    invoke-direct {v5, v0, v3}, Lw4/j$C;-><init>(Lw4/j;Lv4/i$b;)V

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    :cond_d
    const-string v3, "apikeyauth"

    const-string v4, "jellyfinauth"

    filled-new-array {v3, v4}, [Ljava/lang/String;

    move-result-object v3

    .line 28
    iget-object v4, v0, Lw4/j;->a:Lv4/b;

    const-string v5, "GET"

    const/4 v6, 0x0

    move-object/from16 p1, v4

    move-object/from16 p2, v17

    move-object/from16 p3, v5

    move-object/from16 p4, v14

    move-object/from16 p5, v16

    move-object/from16 p6, v6

    move-object/from16 p7, v1

    move-object/from16 p8, v2

    move-object/from16 p9, v3

    move-object/from16 p10, p15

    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    move-result-object v1

    return-object v1
.end method

.method public final N(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    invoke-virtual/range {p0 .. p15}, Lw4/j;->M(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'userId\' when calling getUsersByUseridItemsLatest(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public O(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Lv4/d;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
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
    move-object/from16 v15, p0

    .line 2
    .line 3
    const/4 v14, 0x0

    .line 4
    const/16 v16, 0x0

    .line 5
    .line 6
    move-object/from16 v0, p0

    .line 7
    .line 8
    move-object/from16 v1, p1

    .line 9
    .line 10
    move-object/from16 v2, p2

    .line 11
    .line 12
    move-object/from16 v3, p3

    .line 13
    .line 14
    move-object/from16 v4, p4

    .line 15
    .line 16
    move-object/from16 v5, p5

    .line 17
    .line 18
    move-object/from16 v6, p6

    .line 19
    .line 20
    move-object/from16 v7, p7

    .line 21
    .line 22
    move-object/from16 v8, p8

    .line 23
    .line 24
    move-object/from16 v9, p9

    .line 25
    .line 26
    move-object/from16 v10, p10

    .line 27
    .line 28
    move-object/from16 v11, p11

    .line 29
    .line 30
    move-object/from16 v12, p12

    .line 31
    .line 32
    move-object/from16 v13, p13

    .line 33
    .line 34
    move-object/from16 v15, v16

    .line 35
    .line 36
    invoke-virtual/range {v0 .. v15}, Lw4/j;->N(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v1, Lw4/j$D;

    .line 41
    .line 42
    move-object/from16 v2, p0

    .line 43
    .line 44
    invoke-direct {v1, v2}, Lw4/j$D;-><init>(Lw4/j;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iget-object v3, v2, Lw4/j;->a:Lv4/b;

    .line 52
    .line 53
    invoke-virtual {v3, v0, v1}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    return-object v0
.end method

.method public P(Ljava/lang/String;)Ly4/d;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lw4/j;->T(Ljava/lang/String;)Lv4/d;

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
    check-cast p1, Ly4/d;

    .line 10
    .line 11
    return-object p1
.end method

.method public Q(Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/d;",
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
    new-instance v0, Lw4/j$K;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lw4/j$K;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$L;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lw4/j$L;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lw4/j;->S(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lw4/j$M;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lw4/j$M;-><init>(Lw4/j;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lw4/j;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v1, p1, v0, p2}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public R(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    const-string v0, "/Users/{UserId}/Items/Root"

    .line 12
    .line 13
    const-string v1, "\\{UserId\\}"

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
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    iget-object p1, p0, Lw4/j;->a:Lv4/b;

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
    new-instance v0, Lw4/j$I;

    .line 87
    .line 88
    invoke-direct {v0, p0, p2}, Lw4/j$I;-><init>(Lw4/j;Lv4/i$b;)V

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
    const-string p2, "jellyfinauth"

    .line 97
    .line 98
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v10

    .line 102
    iget-object v2, p0, Lw4/j;->a:Lv4/b;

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
    invoke-virtual {p0, p1, p2, p3}, Lw4/j;->R(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'userId\' when calling getUsersByUseridItemsRoot(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public T(Ljava/lang/String;)Lv4/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lw4/j;->S(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance v0, Lw4/j$J;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lw4/j$J;-><init>(Lw4/j;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lw4/j;->a:Lv4/b;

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

.method public U(Ljava/lang/String;Ljava/lang/String;)Ly4/r;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/j;->Y(Ljava/lang/String;Ljava/lang/String;)Lv4/d;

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

.method public V(Ljava/lang/String;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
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
    if-eqz p3, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/j$P;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lw4/j$P;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$Q;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lw4/j$Q;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lw4/j;->X(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lw4/j$S;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lw4/j$S;-><init>(Lw4/j;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public W(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    iget-object v3, v0, Lw4/j;->a:Lv4/b;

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
    const-string v4, "/Videos/{Id}/AdditionalParts"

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
    iget-object v3, v0, Lw4/j;->a:Lv4/b;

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
    iget-object v3, v0, Lw4/j;->a:Lv4/b;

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
    iget-object v3, v0, Lw4/j;->a:Lv4/b;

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
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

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
    new-instance v3, Lw4/j$N;

    .line 106
    .line 107
    invoke-direct {v3, v0, v2}, Lw4/j$N;-><init>(Lw4/j;Lv4/i$b;)V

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
    const-string v2, "jellyfinauth"

    .line 116
    .line 117
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v14

    .line 121
    iget-object v6, v0, Lw4/j;->a:Lv4/b;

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

.method public final X(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lw4/j;->W(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling getVideosByIdAdditionalparts(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public Y(Ljava/lang/String;Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0, v0}, Lw4/j;->X(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lw4/j$O;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lw4/j$O;-><init>(Lw4/j;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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

.method public Z(Ljava/lang/String;Ljava/lang/String;)Ly4/v;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/j;->i0(Ljava/lang/String;Ljava/lang/String;)Lv4/d;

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
    check-cast p1, Ly4/v;

    .line 10
    .line 11
    return-object p1
.end method

.method public a(Ljava/lang/String;Ljava/lang/String;)Ly4/v;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/j;->e(Ljava/lang/String;Ljava/lang/String;)Lv4/d;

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
    check-cast p1, Ly4/v;

    .line 10
    .line 11
    return-object p1
.end method

.method public a0(Ljava/lang/String;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/v;",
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
    new-instance v0, Lw4/j$V;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lw4/j$V;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$W;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lw4/j$W;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lw4/j;->h0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lw4/j$X;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lw4/j$X;-><init>(Lw4/j;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/v;",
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
    new-instance v0, Lw4/j$G;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lw4/j$G;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$R;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lw4/j$R;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lw4/j;->d(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lw4/j$c0;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lw4/j$c0;-><init>(Lw4/j;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public b0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    const-string v0, "/Users/{UserId}/FavoriteItems/{Id}"

    .line 12
    .line 13
    const-string v1, "\\{UserId\\}"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p2}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const-string v0, "\\{Id\\}"

    .line 30
    .line 31
    invoke-virtual {p1, v0, p2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v4, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v5, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v7, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v8, Ljava/util/HashMap;

    .line 51
    .line 52
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string p1, "application/json"

    .line 56
    .line 57
    const-string p2, "application/xml"

    .line 58
    .line 59
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    const-string p2, "Accept"

    .line 72
    .line 73
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    :cond_0
    const/4 p1, 0x0

    .line 77
    new-array p1, p1, [Ljava/lang/String;

    .line 78
    .line 79
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string p2, "Content-Type"

    .line 86
    .line 87
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    if-eqz p3, :cond_1

    .line 91
    .line 92
    iget-object p1, p0, Lw4/j;->a:Lv4/b;

    .line 93
    .line 94
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance p2, Lw4/j$T;

    .line 103
    .line 104
    invoke-direct {p2, p0, p3}, Lw4/j$T;-><init>(Lw4/j;Lv4/i$b;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_1
    const-string p1, "apikeyauth"

    .line 111
    .line 112
    const-string p2, "jellyfinauth"

    .line 113
    .line 114
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    iget-object v1, p0, Lw4/j;->a:Lv4/b;

    .line 119
    .line 120
    const-string v3, "POST"

    .line 121
    .line 122
    const/4 v6, 0x0

    .line 123
    move-object v10, p4

    .line 124
    invoke-virtual/range {v1 .. v10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    const-string v0, "/Users/{UserId}/FavoriteItems/{Id}"

    .line 12
    .line 13
    const-string v1, "\\{UserId\\}"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p2}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const-string v0, "\\{Id\\}"

    .line 30
    .line 31
    invoke-virtual {p1, v0, p2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v4, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v5, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v7, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v8, Ljava/util/HashMap;

    .line 51
    .line 52
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string p1, "application/json"

    .line 56
    .line 57
    const-string p2, "application/xml"

    .line 58
    .line 59
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    const-string p2, "Accept"

    .line 72
    .line 73
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    :cond_0
    const/4 p1, 0x0

    .line 77
    new-array p1, p1, [Ljava/lang/String;

    .line 78
    .line 79
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string p2, "Content-Type"

    .line 86
    .line 87
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    if-eqz p3, :cond_1

    .line 91
    .line 92
    iget-object p1, p0, Lw4/j;->a:Lv4/b;

    .line 93
    .line 94
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance p2, Lw4/j$k;

    .line 103
    .line 104
    invoke-direct {p2, p0, p3}, Lw4/j$k;-><init>(Lw4/j;Lv4/i$b;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_1
    const-string p1, "apikeyauth"

    .line 111
    .line 112
    const-string p2, "jellyfinauth"

    .line 113
    .line 114
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    iget-object v1, p0, Lw4/j;->a:Lv4/b;

    .line 119
    .line 120
    const-string v3, "DELETE"

    .line 121
    .line 122
    const/4 v6, 0x0

    .line 123
    move-object v10, p4

    .line 124
    invoke-virtual/range {v1 .. v10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

.method public c0(Ljava/lang/String;Ljava/lang/String;)Ly4/v;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/j;->g0(Ljava/lang/String;Ljava/lang/String;)Lv4/d;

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
    check-cast p1, Ly4/v;

    .line 10
    .line 11
    return-object p1
.end method

.method public final d(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lw4/j;->c(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance p1, Lv4/c;

    .line 11
    .line 12
    const-string p2, "Missing the required parameter \'id\' when calling deleteUsersByUseridFavoriteitemsById(Async)"

    .line 13
    .line 14
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    new-instance p1, Lv4/c;

    .line 19
    .line 20
    const-string p2, "Missing the required parameter \'userId\' when calling deleteUsersByUseridFavoriteitemsById(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public d0(Ljava/lang/String;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/v;",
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
    new-instance v0, Lw4/j$a0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lw4/j$a0;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$b0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lw4/j$b0;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lw4/j;->f0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lw4/j$d0;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lw4/j$d0;-><init>(Lw4/j;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public e(Ljava/lang/String;Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/v;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lw4/j;->d(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lw4/j$v;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lw4/j$v;-><init>(Lw4/j;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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

.method public e0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    const-string v0, "/Users/{UserId}/FavoriteItems/{Id}/Delete"

    .line 12
    .line 13
    const-string v1, "\\{UserId\\}"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p2}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const-string v0, "\\{Id\\}"

    .line 30
    .line 31
    invoke-virtual {p1, v0, p2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v4, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v5, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v7, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v8, Ljava/util/HashMap;

    .line 51
    .line 52
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string p1, "application/json"

    .line 56
    .line 57
    const-string p2, "application/xml"

    .line 58
    .line 59
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    const-string p2, "Accept"

    .line 72
    .line 73
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    :cond_0
    const/4 p1, 0x0

    .line 77
    new-array p1, p1, [Ljava/lang/String;

    .line 78
    .line 79
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string p2, "Content-Type"

    .line 86
    .line 87
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    if-eqz p3, :cond_1

    .line 91
    .line 92
    iget-object p1, p0, Lw4/j;->a:Lv4/b;

    .line 93
    .line 94
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance p2, Lw4/j$Y;

    .line 103
    .line 104
    invoke-direct {p2, p0, p3}, Lw4/j$Y;-><init>(Lw4/j;Lv4/i$b;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_1
    const-string p1, "apikeyauth"

    .line 111
    .line 112
    const-string p2, "jellyfinauth"

    .line 113
    .line 114
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    iget-object v1, p0, Lw4/j;->a:Lv4/b;

    .line 119
    .line 120
    const-string v3, "POST"

    .line 121
    .line 122
    const/4 v6, 0x0

    .line 123
    move-object v10, p4

    .line 124
    invoke-virtual/range {v1 .. v10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

.method public f(Ljava/lang/String;Ljava/lang/String;)Ly4/v;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/j;->j(Ljava/lang/String;Ljava/lang/String;)Lv4/d;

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
    check-cast p1, Ly4/v;

    .line 10
    .line 11
    return-object p1
.end method

.method public final f0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lw4/j;->e0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance p1, Lv4/c;

    .line 11
    .line 12
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByUseridFavoriteitemsByIdDelete(Async)"

    .line 13
    .line 14
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    new-instance p1, Lv4/c;

    .line 19
    .line 20
    const-string p2, "Missing the required parameter \'userId\' when calling postUsersByUseridFavoriteitemsByIdDelete(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public g(Ljava/lang/String;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/v;",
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
    new-instance v0, Lw4/j$v0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lw4/j$v0;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$w0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lw4/j$w0;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lw4/j;->i(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lw4/j$a;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lw4/j$a;-><init>(Lw4/j;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public g0(Ljava/lang/String;Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/v;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lw4/j;->f0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lw4/j$Z;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lw4/j$Z;-><init>(Lw4/j;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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

.method public h(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    const-string v0, "/Users/{UserId}/Items/{Id}/Rating"

    .line 12
    .line 13
    const-string v1, "\\{UserId\\}"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p2}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const-string v0, "\\{Id\\}"

    .line 30
    .line 31
    invoke-virtual {p1, v0, p2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v4, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v5, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v7, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v8, Ljava/util/HashMap;

    .line 51
    .line 52
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string p1, "application/json"

    .line 56
    .line 57
    const-string p2, "application/xml"

    .line 58
    .line 59
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    const-string p2, "Accept"

    .line 72
    .line 73
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    :cond_0
    const/4 p1, 0x0

    .line 77
    new-array p1, p1, [Ljava/lang/String;

    .line 78
    .line 79
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string p2, "Content-Type"

    .line 86
    .line 87
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    if-eqz p3, :cond_1

    .line 91
    .line 92
    iget-object p1, p0, Lw4/j;->a:Lv4/b;

    .line 93
    .line 94
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance p2, Lw4/j$n0;

    .line 103
    .line 104
    invoke-direct {p2, p0, p3}, Lw4/j$n0;-><init>(Lw4/j;Lv4/i$b;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_1
    const-string p1, "apikeyauth"

    .line 111
    .line 112
    const-string p2, "jellyfinauth"

    .line 113
    .line 114
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    iget-object v1, p0, Lw4/j;->a:Lv4/b;

    .line 119
    .line 120
    const-string v3, "DELETE"

    .line 121
    .line 122
    const/4 v6, 0x0

    .line 123
    move-object v10, p4

    .line 124
    invoke-virtual/range {v1 .. v10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

.method public final h0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lw4/j;->b0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance p1, Lv4/c;

    .line 11
    .line 12
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByUseridFavoriteitemsById(Async)"

    .line 13
    .line 14
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    new-instance p1, Lv4/c;

    .line 19
    .line 20
    const-string p2, "Missing the required parameter \'userId\' when calling postUsersByUseridFavoriteitemsById(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public final i(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lw4/j;->h(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance p1, Lv4/c;

    .line 11
    .line 12
    const-string p2, "Missing the required parameter \'id\' when calling deleteUsersByUseridItemsByIdRating(Async)"

    .line 13
    .line 14
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    new-instance p1, Lv4/c;

    .line 19
    .line 20
    const-string p2, "Missing the required parameter \'userId\' when calling deleteUsersByUseridItemsByIdRating(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public i0(Ljava/lang/String;Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/v;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lw4/j;->h0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lw4/j$U;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lw4/j$U;-><init>(Lw4/j;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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

.method public j(Ljava/lang/String;Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/v;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lw4/j;->i(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lw4/j$u0;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lw4/j$u0;-><init>(Lw4/j;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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

.method public j0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ly4/v;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lw4/j;->n0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lv4/d;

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
    check-cast p1, Ly4/v;

    .line 10
    .line 11
    return-object p1
.end method

.method public k()Lv4/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 2
    .line 3
    return-object v0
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
            "Ly4/v;",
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
    new-instance v0, Lw4/j$g0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p4}, Lw4/j$g0;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$h0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p4}, Lw4/j$h0;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual/range {v1 .. v6}, Lw4/j;->m0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, Lw4/j$i0;

    .line 28
    .line 29
    invoke-direct {p2, p0}, Lw4/j$i0;-><init>(Lw4/j;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget-object p3, p0, Lw4/j;->a:Lv4/b;

    .line 37
    .line 38
    invoke-virtual {p3, p1, p2, p4}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 39
    .line 40
    .line 41
    return-object p1
.end method

.method public l(Ljava/lang/String;)Ly4/d;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lw4/j;->p(Ljava/lang/String;)Lv4/d;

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
    check-cast p1, Ly4/d;

    .line 10
    .line 11
    return-object p1
.end method

.method public l0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    iget-object v3, v0, Lw4/j;->a:Lv4/b;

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
    const-string v4, "/Users/{UserId}/Items/{Id}/HideFromResume"

    .line 18
    .line 19
    const-string v5, "\\{UserId\\}"

    .line 20
    .line 21
    invoke-virtual {v4, v5, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-object v4, v0, Lw4/j;->a:Lv4/b;

    .line 26
    .line 27
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-virtual {v4, v5}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    const-string v5, "\\{Id\\}"

    .line 36
    .line 37
    invoke-virtual {v3, v5, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    new-instance v9, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v10, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    iget-object v3, v0, Lw4/j;->a:Lv4/b;

    .line 54
    .line 55
    const-string v4, "Hide"

    .line 56
    .line 57
    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-interface {v9, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 62
    .line 63
    .line 64
    :cond_0
    new-instance v12, Ljava/util/HashMap;

    .line 65
    .line 66
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 67
    .line 68
    .line 69
    new-instance v13, Ljava/util/HashMap;

    .line 70
    .line 71
    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    .line 72
    .line 73
    .line 74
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
    iget-object v3, v0, Lw4/j;->a:Lv4/b;

    .line 83
    .line 84
    invoke-virtual {v3, v1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-eqz v1, :cond_1

    .line 89
    .line 90
    const-string v3, "Accept"

    .line 91
    .line 92
    invoke-interface {v12, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    :cond_1
    const/4 v1, 0x0

    .line 96
    new-array v1, v1, [Ljava/lang/String;

    .line 97
    .line 98
    iget-object v3, v0, Lw4/j;->a:Lv4/b;

    .line 99
    .line 100
    invoke-virtual {v3, v1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    const-string v3, "Content-Type"

    .line 105
    .line 106
    invoke-interface {v12, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    if-eqz v2, :cond_2

    .line 110
    .line 111
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

    .line 112
    .line 113
    invoke-virtual {v1}, Lv4/b;->u()Lb9/w;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    new-instance v3, Lw4/j$e0;

    .line 122
    .line 123
    invoke-direct {v3, v0, v2}, Lw4/j$e0;-><init>(Lw4/j;Lv4/i$b;)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    :cond_2
    const-string v1, "apikeyauth"

    .line 130
    .line 131
    const-string v2, "jellyfinauth"

    .line 132
    .line 133
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v14

    .line 137
    iget-object v6, v0, Lw4/j;->a:Lv4/b;

    .line 138
    .line 139
    const-string v8, "POST"

    .line 140
    .line 141
    const/4 v11, 0x0

    .line 142
    move-object/from16 v15, p5

    .line 143
    .line 144
    invoke-virtual/range {v6 .. v15}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    return-object v1
.end method

.method public m(Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/d;",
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
    new-instance v0, Lw4/j$d;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lw4/j$d;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$e;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lw4/j$e;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lw4/j;->o(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lw4/j$f;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lw4/j$f;-><init>(Lw4/j;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lw4/j;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v1, p1, v0, p2}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public final m0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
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
    invoke-virtual/range {p0 .. p5}, Lw4/j;->l0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance p1, Lv4/c;

    .line 13
    .line 14
    const-string p2, "Missing the required parameter \'hide\' when calling postUsersByUseridItemsByIdHidefromresume(Async)"

    .line 15
    .line 16
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_1
    new-instance p1, Lv4/c;

    .line 21
    .line 22
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByUseridItemsByIdHidefromresume(Async)"

    .line 23
    .line 24
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_2
    new-instance p1, Lv4/c;

    .line 29
    .line 30
    const-string p2, "Missing the required parameter \'userId\' when calling postUsersByUseridItemsByIdHidefromresume(Async)"

    .line 31
    .line 32
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1
.end method

.method public n(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    const-string v0, "/LiveTv/Programs/{Id}"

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
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    iget-object p1, p0, Lw4/j;->a:Lv4/b;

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
    new-instance v0, Lw4/j$b;

    .line 87
    .line 88
    invoke-direct {v0, p0, p2}, Lw4/j$b;-><init>(Lw4/j;Lv4/i$b;)V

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
    const-string p2, "jellyfinauth"

    .line 97
    .line 98
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v10

    .line 102
    iget-object v2, p0, Lw4/j;->a:Lv4/b;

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
            "Ly4/v;",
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
    invoke-virtual/range {v0 .. v5}, Lw4/j;->m0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Lw4/j$f0;

    .line 12
    .line 13
    invoke-direct {p2, p0}, Lw4/j$f0;-><init>(Lw4/j;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-object p3, p0, Lw4/j;->a:Lv4/b;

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

.method public final o(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3}, Lw4/j;->n(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling getLivetvProgramsById(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public o0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ly4/v;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lw4/j;->x0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lv4/d;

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
    check-cast p1, Ly4/v;

    .line 10
    .line 11
    return-object p1
.end method

.method public p(Ljava/lang/String;)Lv4/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lw4/j;->o(Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance v0, Lw4/j$c;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lw4/j$c;-><init>(Lw4/j;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lw4/j;->a:Lv4/b;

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

.method public p0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/a;)Lb9/e;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Lv4/a<",
            "Ly4/v;",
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
    new-instance v0, Lw4/j$l0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p4}, Lw4/j$l0;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$m0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p4}, Lw4/j$m0;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual/range {v1 .. v6}, Lw4/j;->w0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, Lw4/j$o0;

    .line 28
    .line 29
    invoke-direct {p2, p0}, Lw4/j$o0;-><init>(Lw4/j;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget-object p3, p0, Lw4/j;->a:Lv4/b;

    .line 37
    .line 38
    invoke-virtual {p3, p1, p2, p4}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 39
    .line 40
    .line 41
    return-object p1
.end method

.method public q(Ljava/lang/String;Ljava/lang/String;)Ly4/d;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/j;->J(Ljava/lang/String;Ljava/lang/String;)Lv4/d;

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
    check-cast p1, Ly4/d;

    .line 10
    .line 11
    return-object p1
.end method

.method public q0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    iget-object v3, v0, Lw4/j;->a:Lv4/b;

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
    const-string v4, "/Users/{UserId}/Items/{Id}/Rating"

    .line 18
    .line 19
    const-string v5, "\\{UserId\\}"

    .line 20
    .line 21
    invoke-virtual {v4, v5, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-object v4, v0, Lw4/j;->a:Lv4/b;

    .line 26
    .line 27
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-virtual {v4, v5}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    const-string v5, "\\{Id\\}"

    .line 36
    .line 37
    invoke-virtual {v3, v5, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    new-instance v9, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v10, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    iget-object v3, v0, Lw4/j;->a:Lv4/b;

    .line 54
    .line 55
    const-string v4, "Likes"

    .line 56
    .line 57
    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-interface {v9, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 62
    .line 63
    .line 64
    :cond_0
    new-instance v12, Ljava/util/HashMap;

    .line 65
    .line 66
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 67
    .line 68
    .line 69
    new-instance v13, Ljava/util/HashMap;

    .line 70
    .line 71
    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    .line 72
    .line 73
    .line 74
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
    iget-object v3, v0, Lw4/j;->a:Lv4/b;

    .line 83
    .line 84
    invoke-virtual {v3, v1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-eqz v1, :cond_1

    .line 89
    .line 90
    const-string v3, "Accept"

    .line 91
    .line 92
    invoke-interface {v12, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    :cond_1
    const/4 v1, 0x0

    .line 96
    new-array v1, v1, [Ljava/lang/String;

    .line 97
    .line 98
    iget-object v3, v0, Lw4/j;->a:Lv4/b;

    .line 99
    .line 100
    invoke-virtual {v3, v1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    const-string v3, "Content-Type"

    .line 105
    .line 106
    invoke-interface {v12, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    if-eqz v2, :cond_2

    .line 110
    .line 111
    iget-object v1, v0, Lw4/j;->a:Lv4/b;

    .line 112
    .line 113
    invoke-virtual {v1}, Lv4/b;->u()Lb9/w;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    new-instance v3, Lw4/j$j0;

    .line 122
    .line 123
    invoke-direct {v3, v0, v2}, Lw4/j$j0;-><init>(Lw4/j;Lv4/i$b;)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    :cond_2
    const-string v1, "apikeyauth"

    .line 130
    .line 131
    const-string v2, "jellyfinauth"

    .line 132
    .line 133
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v14

    .line 137
    iget-object v6, v0, Lw4/j;->a:Lv4/b;

    .line 138
    .line 139
    const-string v8, "POST"

    .line 140
    .line 141
    const/4 v11, 0x0

    .line 142
    move-object/from16 v15, p5

    .line 143
    .line 144
    invoke-virtual/range {v6 .. v15}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    return-object v1
.end method

.method public r(Ljava/lang/String;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/d;",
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
    new-instance v0, Lw4/j$i;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lw4/j$i;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$j;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lw4/j$j;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lw4/j;->I(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lw4/j$l;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lw4/j$l;-><init>(Lw4/j;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public r0(Ljava/lang/String;Ljava/lang/String;)Ly4/v;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/j;->v0(Ljava/lang/String;Ljava/lang/String;)Lv4/d;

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
    check-cast p1, Ly4/v;

    .line 10
    .line 11
    return-object p1
.end method

.method public s(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    const-string v0, "/Users/{UserId}/Items/{Id}"

    .line 12
    .line 13
    const-string v1, "\\{UserId\\}"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p2}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const-string v0, "\\{Id\\}"

    .line 30
    .line 31
    invoke-virtual {p1, v0, p2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v4, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v5, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v7, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v8, Ljava/util/HashMap;

    .line 51
    .line 52
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string p1, "application/json"

    .line 56
    .line 57
    const-string p2, "application/xml"

    .line 58
    .line 59
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    const-string p2, "Accept"

    .line 72
    .line 73
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    :cond_0
    const/4 p1, 0x0

    .line 77
    new-array p1, p1, [Ljava/lang/String;

    .line 78
    .line 79
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string p2, "Content-Type"

    .line 86
    .line 87
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    if-eqz p3, :cond_1

    .line 91
    .line 92
    iget-object p1, p0, Lw4/j;->a:Lv4/b;

    .line 93
    .line 94
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance p2, Lw4/j$g;

    .line 103
    .line 104
    invoke-direct {p2, p0, p3}, Lw4/j$g;-><init>(Lw4/j;Lv4/i$b;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_1
    const-string p1, "apikeyauth"

    .line 111
    .line 112
    const-string p2, "jellyfinauth"

    .line 113
    .line 114
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    iget-object v1, p0, Lw4/j;->a:Lv4/b;

    .line 119
    .line 120
    const-string v3, "GET"

    .line 121
    .line 122
    const/4 v6, 0x0

    .line 123
    move-object v10, p4

    .line 124
    invoke-virtual/range {v1 .. v10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

.method public s0(Ljava/lang/String;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lv4/a<",
            "Ly4/v;",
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
    new-instance v0, Lw4/j$r0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lw4/j$r0;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$s0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lw4/j$s0;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lw4/j;->u0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lw4/j$t0;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lw4/j$t0;-><init>(Lw4/j;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public t(Ljava/lang/String;Ljava/lang/String;)Ly4/r;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lw4/j;->x(Ljava/lang/String;Ljava/lang/String;)Lv4/d;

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

.method public t0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    const-string v0, "/Users/{UserId}/Items/{Id}/Rating/Delete"

    .line 12
    .line 13
    const-string v1, "\\{UserId\\}"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p2}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const-string v0, "\\{Id\\}"

    .line 30
    .line 31
    invoke-virtual {p1, v0, p2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v4, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v5, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v7, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v8, Ljava/util/HashMap;

    .line 51
    .line 52
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string p1, "application/json"

    .line 56
    .line 57
    const-string p2, "application/xml"

    .line 58
    .line 59
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    const-string p2, "Accept"

    .line 72
    .line 73
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    :cond_0
    const/4 p1, 0x0

    .line 77
    new-array p1, p1, [Ljava/lang/String;

    .line 78
    .line 79
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string p2, "Content-Type"

    .line 86
    .line 87
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    if-eqz p3, :cond_1

    .line 91
    .line 92
    iget-object p1, p0, Lw4/j;->a:Lv4/b;

    .line 93
    .line 94
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance p2, Lw4/j$p0;

    .line 103
    .line 104
    invoke-direct {p2, p0, p3}, Lw4/j$p0;-><init>(Lw4/j;Lv4/i$b;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_1
    const-string p1, "apikeyauth"

    .line 111
    .line 112
    const-string p2, "jellyfinauth"

    .line 113
    .line 114
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    iget-object v1, p0, Lw4/j;->a:Lv4/b;

    .line 119
    .line 120
    const-string v3, "POST"

    .line 121
    .line 122
    const/4 v6, 0x0

    .line 123
    move-object v10, p4

    .line 124
    invoke-virtual/range {v1 .. v10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

.method public u(Ljava/lang/String;Ljava/lang/String;Lv4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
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
    if-eqz p3, :cond_0

    .line 2
    .line 3
    new-instance v0, Lw4/j$o;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lw4/j$o;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$p;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lw4/j$p;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lw4/j;->w(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lw4/j$q;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lw4/j$q;-><init>(Lw4/j;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public final u0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lw4/j;->t0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance p1, Lv4/c;

    .line 11
    .line 12
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByUseridItemsByIdRatingDelete(Async)"

    .line 13
    .line 14
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    new-instance p1, Lv4/c;

    .line 19
    .line 20
    const-string p2, "Missing the required parameter \'userId\' when calling postUsersByUseridItemsByIdRatingDelete(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public v(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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
    const-string v0, "/Users/{UserId}/Items/{Id}/Intros"

    .line 12
    .line 13
    const-string v1, "\\{UserId\\}"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p2}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const-string v0, "\\{Id\\}"

    .line 30
    .line 31
    invoke-virtual {p1, v0, p2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v4, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v5, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v7, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v8, Ljava/util/HashMap;

    .line 51
    .line 52
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string p1, "application/json"

    .line 56
    .line 57
    const-string p2, "application/xml"

    .line 58
    .line 59
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    const-string p2, "Accept"

    .line 72
    .line 73
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    :cond_0
    const/4 p1, 0x0

    .line 77
    new-array p1, p1, [Ljava/lang/String;

    .line 78
    .line 79
    iget-object p2, p0, Lw4/j;->a:Lv4/b;

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string p2, "Content-Type"

    .line 86
    .line 87
    invoke-interface {v7, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    if-eqz p3, :cond_1

    .line 91
    .line 92
    iget-object p1, p0, Lw4/j;->a:Lv4/b;

    .line 93
    .line 94
    invoke-virtual {p1}, Lv4/b;->u()Lb9/w;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance p2, Lw4/j$m;

    .line 103
    .line 104
    invoke-direct {p2, p0, p3}, Lw4/j$m;-><init>(Lw4/j;Lv4/i$b;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_1
    const-string p1, "apikeyauth"

    .line 111
    .line 112
    const-string p2, "jellyfinauth"

    .line 113
    .line 114
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    iget-object v1, p0, Lw4/j;->a:Lv4/b;

    .line 119
    .line 120
    const-string v3, "GET"

    .line 121
    .line 122
    const/4 v6, 0x0

    .line 123
    move-object v10, p4

    .line 124
    invoke-virtual/range {v1 .. v10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

.method public v0(Ljava/lang/String;Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/v;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lw4/j;->u0(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lw4/j$q0;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lw4/j$q0;-><init>(Lw4/j;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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

.method public final w(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lw4/j;->v(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance p1, Lv4/c;

    .line 11
    .line 12
    const-string p2, "Missing the required parameter \'id\' when calling getUsersByUseridItemsByIdIntros(Async)"

    .line 13
    .line 14
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    new-instance p1, Lv4/c;

    .line 19
    .line 20
    const-string p2, "Missing the required parameter \'userId\' when calling getUsersByUseridItemsByIdIntros(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public final w0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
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
    invoke-virtual/range {p0 .. p5}, Lw4/j;->q0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance p1, Lv4/c;

    .line 13
    .line 14
    const-string p2, "Missing the required parameter \'likes\' when calling postUsersByUseridItemsByIdRating(Async)"

    .line 15
    .line 16
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_1
    new-instance p1, Lv4/c;

    .line 21
    .line 22
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByUseridItemsByIdRating(Async)"

    .line 23
    .line 24
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_2
    new-instance p1, Lv4/c;

    .line 29
    .line 30
    const-string p2, "Missing the required parameter \'userId\' when calling postUsersByUseridItemsByIdRating(Async)"

    .line 31
    .line 32
    invoke-direct {p1, p2}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1
.end method

.method public x(Ljava/lang/String;Ljava/lang/String;)Lv4/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0, v0}, Lw4/j;->w(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lw4/j$n;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lw4/j$n;-><init>(Lw4/j;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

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

.method public x0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lv4/d;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ")",
            "Lv4/d<",
            "Ly4/v;",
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
    invoke-virtual/range {v0 .. v5}, Lw4/j;->w0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Lw4/j$k0;

    .line 12
    .line 13
    invoke-direct {p2, p0}, Lw4/j$k0;-><init>(Lw4/j;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-object p3, p0, Lw4/j;->a:Lv4/b;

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

.method public y(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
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
    invoke-virtual {p0, p1, p2}, Lw4/j;->C(Ljava/lang/String;Ljava/lang/String;)Lv4/d;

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

.method public y0(Lv4/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw4/j;->a:Lv4/b;

    .line 2
    .line 3
    return-void
.end method

.method public z(Ljava/lang/String;Ljava/lang/String;Lv4/a;)Lb9/e;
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
    new-instance v0, Lw4/j$t;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lw4/j$t;-><init>(Lw4/j;Lv4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lw4/j$u;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lw4/j$u;-><init>(Lw4/j;Lv4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lw4/j;->B(Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lw4/j$w;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lw4/j$w;-><init>(Lw4/j;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lw4/j;->a:Lv4/b;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lv4/b;->m(Lb9/e;Ljava/lang/reflect/Type;Lv4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method
