.class public Lr4/Q;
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

    invoke-direct {p0, v0}, Lr4/Q;-><init>(Lq4/e;)V

    return-void
.end method

.method public constructor <init>(Lq4/e;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lr4/Q;->a:Lq4/e;

    return-void
.end method


# virtual methods
.method public A(Lt4/z1;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v1, p0, Lr4/Q;->a:Lq4/e;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v1, p0, Lr4/Q;->a:Lq4/e;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 59
    .line 60
    invoke-virtual {v0}, Lq4/e;->u()Lb9/w;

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
    new-instance v1, Lr4/Q$i;

    .line 69
    .line 70
    invoke-direct {v1, p0, p2}, Lr4/Q$i;-><init>(Lr4/Q;Lq4/l$b;)V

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
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 85
    .line 86
    const-string v2, "POST"

    .line 87
    .line 88
    const-string v1, "/Sessions/Playing/Stopped"

    .line 89
    .line 90
    move-object v5, p1

    .line 91
    move-object v9, p3

    .line 92
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method public final B(Lt4/z1;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3}, Lr4/Q;->A(Lt4/z1;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'body\' when calling postSessionsPlayingStopped(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public C(Lt4/z1;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/z1;",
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
    invoke-virtual {p0, p1, v0, v0}, Lr4/Q;->B(Lt4/z1;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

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

.method public final D(Lt4/y1;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3}, Lr4/Q;->n(Lt4/y1;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'body\' when calling postSessionsPlaying(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public E(Lt4/y1;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/y1;",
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
    invoke-virtual {p0, p1, v0, v0}, Lr4/Q;->D(Lt4/y1;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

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

.method public F(Lt4/c3;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lr4/Q;->J(Lt4/c3;Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public G(Lt4/c3;Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/c3;",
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
    new-instance v0, Lr4/Q$n;

    .line 4
    .line 5
    invoke-direct {v0, p0, p4}, Lr4/Q$n;-><init>(Lr4/Q;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/Q$o;

    .line 9
    .line 10
    invoke-direct {v1, p0, p4}, Lr4/Q$o;-><init>(Lr4/Q;Lq4/a;)V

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
    invoke-virtual/range {v1 .. v6}, Lr4/Q;->I(Lt4/c3;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object p2, p0, Lr4/Q;->a:Lq4/e;

    .line 28
    .line 29
    invoke-virtual {p2, p1, p4}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 30
    .line 31
    .line 32
    return-object p1
.end method

.method public H(Lt4/c3;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p4

    .line 3
    .line 4
    iget-object v2, v0, Lr4/Q;->a:Lq4/e;

    .line 5
    .line 6
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    invoke-virtual {v2, v3}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, "/Users/{UserId}/Items/{ItemId}/UserData"

    .line 15
    .line 16
    const-string v4, "\\{UserId\\}"

    .line 17
    .line 18
    invoke-virtual {v3, v4, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, v0, Lr4/Q;->a:Lq4/e;

    .line 23
    .line 24
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const-string v4, "\\{ItemId\\}"

    .line 33
    .line 34
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    new-instance v8, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v9, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    new-instance v11, Ljava/util/HashMap;

    .line 49
    .line 50
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 51
    .line 52
    .line 53
    new-instance v12, Ljava/util/HashMap;

    .line 54
    .line 55
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 56
    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    new-array v2, v2, [Ljava/lang/String;

    .line 60
    .line 61
    iget-object v3, v0, Lr4/Q;->a:Lq4/e;

    .line 62
    .line 63
    invoke-virtual {v3, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    if-eqz v2, :cond_0

    .line 68
    .line 69
    const-string v3, "Accept"

    .line 70
    .line 71
    invoke-interface {v11, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    :cond_0
    const-string v2, "application/json"

    .line 75
    .line 76
    const-string v3, "application/xml"

    .line 77
    .line 78
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iget-object v3, v0, Lr4/Q;->a:Lq4/e;

    .line 83
    .line 84
    invoke-virtual {v3, v2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    const-string v3, "Content-Type"

    .line 89
    .line 90
    invoke-interface {v11, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    if-eqz v1, :cond_1

    .line 94
    .line 95
    iget-object v2, v0, Lr4/Q;->a:Lq4/e;

    .line 96
    .line 97
    invoke-virtual {v2}, Lq4/e;->u()Lb9/w;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-virtual {v2}, Lb9/w;->B()Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    new-instance v3, Lr4/Q$m;

    .line 106
    .line 107
    invoke-direct {v3, p0, v1}, Lr4/Q$m;-><init>(Lr4/Q;Lq4/l$b;)V

    .line 108
    .line 109
    .line 110
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    :cond_1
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
    move-result-object v13

    .line 121
    iget-object v5, v0, Lr4/Q;->a:Lq4/e;

    .line 122
    .line 123
    const-string v7, "POST"

    .line 124
    .line 125
    move-object/from16 v10, p1

    .line 126
    .line 127
    move-object/from16 v14, p5

    .line 128
    .line 129
    invoke-virtual/range {v5 .. v14}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    return-object v1
.end method

.method public final I(Lt4/c3;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual/range {p0 .. p5}, Lr4/Q;->H(Lt4/c3;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'itemId\' when calling postUsersByUseridItemsByItemidUserdata(Async)"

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
    const-string p2, "Missing the required parameter \'userId\' when calling postUsersByUseridItemsByItemidUserdata(Async)"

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
    const-string p2, "Missing the required parameter \'body\' when calling postUsersByUseridItemsByItemidUserdata(Async)"

    .line 31
    .line 32
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1
.end method

.method public J(Lt4/c3;Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/c3;",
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
    invoke-virtual/range {v0 .. v5}, Lr4/Q;->I(Lt4/c3;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Lr4/Q;->a:Lq4/e;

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

.method public K(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lt4/c3;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lr4/Q;->T(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lq4/g;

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
    check-cast p1, Lt4/c3;

    .line 10
    .line 11
    return-object p1
.end method

.method public L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Lt4/c3;",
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
    new-instance v0, Lr4/Q$r;

    .line 4
    .line 5
    invoke-direct {v0, p0, p4}, Lr4/Q$r;-><init>(Lr4/Q;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/Q$s;

    .line 9
    .line 10
    invoke-direct {v1, p0, p4}, Lr4/Q$s;-><init>(Lr4/Q;Lq4/a;)V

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
    invoke-virtual/range {v1 .. v6}, Lr4/Q;->S(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, Lr4/Q$t;

    .line 28
    .line 29
    invoke-direct {p2, p0}, Lr4/Q$t;-><init>(Lr4/Q;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget-object p3, p0, Lr4/Q;->a:Lq4/e;

    .line 37
    .line 38
    invoke-virtual {p3, p1, p2, p4}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 39
    .line 40
    .line 41
    return-object p1
.end method

.method public M(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    iget-object v3, v0, Lr4/Q;->a:Lq4/e;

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
    const-string v4, "/Users/{UserId}/PlayedItems/{Id}"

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
    iget-object v4, v0, Lr4/Q;->a:Lq4/e;

    .line 26
    .line 27
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-virtual {v4, v5}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v3, v0, Lr4/Q;->a:Lq4/e;

    .line 54
    .line 55
    const-string v4, "DatePlayed"

    .line 56
    .line 57
    invoke-virtual {v3, v4, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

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
    iget-object v3, v0, Lr4/Q;->a:Lq4/e;

    .line 83
    .line 84
    invoke-virtual {v3, v1}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v3, v0, Lr4/Q;->a:Lq4/e;

    .line 99
    .line 100
    invoke-virtual {v3, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 112
    .line 113
    invoke-virtual {v1}, Lq4/e;->u()Lb9/w;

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
    new-instance v3, Lr4/Q$p;

    .line 122
    .line 123
    invoke-direct {v3, v0, v2}, Lr4/Q$p;-><init>(Lr4/Q;Lq4/l$b;)V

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
    const-string v2, "embyauth"

    .line 132
    .line 133
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v14

    .line 137
    iget-object v6, v0, Lr4/Q;->a:Lq4/e;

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
    invoke-virtual/range {v6 .. v15}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    return-object v1
.end method

.method public N(Ljava/lang/String;Ljava/lang/String;)Lt4/c3;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/Q;->R(Ljava/lang/String;Ljava/lang/String;)Lq4/g;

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
    check-cast p1, Lt4/c3;

    .line 10
    .line 11
    return-object p1
.end method

.method public O(Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Lt4/c3;",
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
    new-instance v0, Lr4/Q$x;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/Q$x;-><init>(Lr4/Q;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/Q$y;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/Q$y;-><init>(Lr4/Q;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/Q;->Q(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lr4/Q$z;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lr4/Q$z;-><init>(Lr4/Q;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public P(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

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
    const-string v0, "/Users/{UserId}/PlayedItems/{Id}/Delete"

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
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p2}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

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
    iget-object p2, p0, Lr4/Q;->a:Lq4/e;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object p2, p0, Lr4/Q;->a:Lq4/e;

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object p1, p0, Lr4/Q;->a:Lq4/e;

    .line 93
    .line 94
    invoke-virtual {p1}, Lq4/e;->u()Lb9/w;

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
    new-instance p2, Lr4/Q$u;

    .line 103
    .line 104
    invoke-direct {p2, p0, p3}, Lr4/Q$u;-><init>(Lr4/Q;Lq4/l$b;)V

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
    const-string p2, "embyauth"

    .line 113
    .line 114
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    iget-object v1, p0, Lr4/Q;->a:Lq4/e;

    .line 119
    .line 120
    const-string v3, "POST"

    .line 121
    .line 122
    const/4 v6, 0x0

    .line 123
    move-object v10, p4

    .line 124
    invoke-virtual/range {v1 .. v10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

.method public final Q(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/Q;->P(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByUseridPlayeditemsByIdDelete(Async)"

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
    const-string p2, "Missing the required parameter \'userId\' when calling postUsersByUseridPlayeditemsByIdDelete(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public R(Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Lt4/c3;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/Q;->Q(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lr4/Q$w;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lr4/Q$w;-><init>(Lr4/Q;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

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

.method public final S(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual/range {p0 .. p5}, Lr4/Q;->M(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByUseridPlayeditemsById(Async)"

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
    const-string p2, "Missing the required parameter \'userId\' when calling postUsersByUseridPlayeditemsById(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public T(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Lt4/c3;",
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
    invoke-virtual/range {v0 .. v5}, Lr4/Q;->S(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Lr4/Q$q;

    .line 12
    .line 13
    invoke-direct {p2, p0}, Lr4/Q$q;-><init>(Lr4/Q;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-object p3, p0, Lr4/Q;->a:Lq4/e;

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

.method public U(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p9}, Lr4/Q;->i0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;",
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
    move-object v12, p0

    .line 2
    move-object/from16 v13, p10

    .line 3
    .line 4
    if-eqz v13, :cond_0

    .line 5
    .line 6
    new-instance v0, Lr4/Q$B;

    .line 7
    .line 8
    invoke-direct {v0, p0, v13}, Lr4/Q$B;-><init>(Lr4/Q;Lq4/a;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lr4/Q$C;

    .line 12
    .line 13
    invoke-direct {v1, p0, v13}, Lr4/Q$C;-><init>(Lr4/Q;Lq4/a;)V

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
    invoke-virtual/range {v0 .. v11}, Lr4/Q;->h0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, v12, Lr4/Q;->a:Lq4/e;

    .line 45
    .line 46
    invoke-virtual {v1, v0, v13}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 47
    .line 48
    .line 49
    return-object v0
.end method

.method public W(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p3

    .line 3
    .line 4
    move-object/from16 v2, p4

    .line 5
    .line 6
    move-object/from16 v3, p5

    .line 7
    .line 8
    move-object/from16 v4, p6

    .line 9
    .line 10
    move-object/from16 v5, p7

    .line 11
    .line 12
    move-object/from16 v6, p8

    .line 13
    .line 14
    move-object/from16 v7, p9

    .line 15
    .line 16
    move-object/from16 v8, p10

    .line 17
    .line 18
    iget-object v9, v0, Lr4/Q;->a:Lq4/e;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v10

    .line 24
    invoke-virtual {v9, v10}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v9

    .line 28
    const-string v10, "/Users/{UserId}/PlayingItems/{Id}"

    .line 29
    .line 30
    const-string v11, "\\{UserId\\}"

    .line 31
    .line 32
    invoke-virtual {v10, v11, v9}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v9

    .line 36
    iget-object v10, v0, Lr4/Q;->a:Lq4/e;

    .line 37
    .line 38
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v11

    .line 42
    invoke-virtual {v10, v11}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v10

    .line 46
    const-string v11, "\\{Id\\}"

    .line 47
    .line 48
    invoke-virtual {v9, v11, v10}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    new-instance v10, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    new-instance v11, Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 60
    .line 61
    .line 62
    if-eqz v1, :cond_0

    .line 63
    .line 64
    iget-object v12, v0, Lr4/Q;->a:Lq4/e;

    .line 65
    .line 66
    const-string v13, "MediaSourceId"

    .line 67
    .line 68
    invoke-virtual {v12, v13, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 73
    .line 74
    .line 75
    :cond_0
    if-eqz v2, :cond_1

    .line 76
    .line 77
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 78
    .line 79
    const-string v12, "CanSeek"

    .line 80
    .line 81
    invoke-virtual {v1, v12, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 86
    .line 87
    .line 88
    :cond_1
    if-eqz v3, :cond_2

    .line 89
    .line 90
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 91
    .line 92
    const-string v2, "AudioStreamIndex"

    .line 93
    .line 94
    invoke-virtual {v1, v2, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 99
    .line 100
    .line 101
    :cond_2
    if-eqz v4, :cond_3

    .line 102
    .line 103
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 104
    .line 105
    const-string v2, "SubtitleStreamIndex"

    .line 106
    .line 107
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 112
    .line 113
    .line 114
    :cond_3
    if-eqz v5, :cond_4

    .line 115
    .line 116
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 117
    .line 118
    const-string v2, "PlayMethod"

    .line 119
    .line 120
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 125
    .line 126
    .line 127
    :cond_4
    if-eqz v6, :cond_5

    .line 128
    .line 129
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 130
    .line 131
    const-string v2, "LiveStreamId"

    .line 132
    .line 133
    invoke-virtual {v1, v2, v6}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 138
    .line 139
    .line 140
    :cond_5
    if-eqz v7, :cond_6

    .line 141
    .line 142
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 143
    .line 144
    const-string v2, "PlaySessionId"

    .line 145
    .line 146
    invoke-virtual {v1, v2, v7}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 151
    .line 152
    .line 153
    :cond_6
    new-instance v1, Ljava/util/HashMap;

    .line 154
    .line 155
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 156
    .line 157
    .line 158
    new-instance v2, Ljava/util/HashMap;

    .line 159
    .line 160
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 161
    .line 162
    .line 163
    const/4 v3, 0x0

    .line 164
    new-array v4, v3, [Ljava/lang/String;

    .line 165
    .line 166
    iget-object v5, v0, Lr4/Q;->a:Lq4/e;

    .line 167
    .line 168
    invoke-virtual {v5, v4}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    if-eqz v4, :cond_7

    .line 173
    .line 174
    const-string v5, "Accept"

    .line 175
    .line 176
    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    :cond_7
    new-array v3, v3, [Ljava/lang/String;

    .line 180
    .line 181
    iget-object v4, v0, Lr4/Q;->a:Lq4/e;

    .line 182
    .line 183
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    const-string v4, "Content-Type"

    .line 188
    .line 189
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    if-eqz v8, :cond_8

    .line 193
    .line 194
    iget-object v3, v0, Lr4/Q;->a:Lq4/e;

    .line 195
    .line 196
    invoke-virtual {v3}, Lq4/e;->u()Lb9/w;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    invoke-virtual {v3}, Lb9/w;->B()Ljava/util/List;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    new-instance v4, Lr4/Q$A;

    .line 205
    .line 206
    invoke-direct {v4, p0, v8}, Lr4/Q$A;-><init>(Lr4/Q;Lq4/l$b;)V

    .line 207
    .line 208
    .line 209
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    :cond_8
    const-string v3, "apikeyauth"

    .line 213
    .line 214
    const-string v4, "embyauth"

    .line 215
    .line 216
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    iget-object v4, v0, Lr4/Q;->a:Lq4/e;

    .line 221
    .line 222
    const-string v5, "POST"

    .line 223
    .line 224
    const/4 v6, 0x0

    .line 225
    move-object p1, v4

    .line 226
    move-object/from16 p2, v9

    .line 227
    .line 228
    move-object/from16 p3, v5

    .line 229
    .line 230
    move-object/from16 p4, v10

    .line 231
    .line 232
    move-object/from16 p5, v11

    .line 233
    .line 234
    move-object/from16 p6, v6

    .line 235
    .line 236
    move-object/from16 p7, v1

    .line 237
    .line 238
    move-object/from16 p8, v2

    .line 239
    .line 240
    move-object/from16 p9, v3

    .line 241
    .line 242
    move-object/from16 p10, p11

    .line 243
    .line 244
    invoke-virtual/range {p1 .. p10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    return-object v1
.end method

.method public X(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p7}, Lr4/Q;->b0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public Y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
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
    move-object v10, p0

    .line 2
    move-object/from16 v11, p8

    .line 3
    .line 4
    if-eqz v11, :cond_0

    .line 5
    .line 6
    new-instance v0, Lr4/Q$E;

    .line 7
    .line 8
    invoke-direct {v0, p0, v11}, Lr4/Q$E;-><init>(Lr4/Q;Lq4/a;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lr4/Q$F;

    .line 12
    .line 13
    invoke-direct {v1, p0, v11}, Lr4/Q$F;-><init>(Lr4/Q;Lq4/a;)V

    .line 14
    .line 15
    .line 16
    move-object v8, v0

    .line 17
    move-object v9, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    move-object v8, v0

    .line 21
    move-object v9, v8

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
    move-object/from16 v4, p4

    .line 27
    .line 28
    move-object/from16 v5, p5

    .line 29
    .line 30
    move-object/from16 v6, p6

    .line 31
    .line 32
    move-object/from16 v7, p7

    .line 33
    .line 34
    invoke-virtual/range {v0 .. v9}, Lr4/Q;->a0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, v10, Lr4/Q;->a:Lq4/e;

    .line 39
    .line 40
    invoke-virtual {v1, v0, v11}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public Z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    move-object/from16 v4, p6

    .line 10
    .line 11
    move-object/from16 v5, p7

    .line 12
    .line 13
    move-object/from16 v6, p8

    .line 14
    .line 15
    iget-object v7, v0, Lr4/Q;->a:Lq4/e;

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
    const-string v8, "/Users/{UserId}/PlayingItems/{Id}/Delete"

    .line 26
    .line 27
    const-string v9, "\\{UserId\\}"

    .line 28
    .line 29
    invoke-virtual {v8, v9, v7}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    iget-object v8, v0, Lr4/Q;->a:Lq4/e;

    .line 34
    .line 35
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v9

    .line 39
    invoke-virtual {v8, v9}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    const-string v9, "\\{Id\\}"

    .line 44
    .line 45
    invoke-virtual {v7, v9, v8}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v11

    .line 49
    new-instance v13, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 52
    .line 53
    .line 54
    new-instance v14, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    if-eqz v1, :cond_0

    .line 60
    .line 61
    iget-object v7, v0, Lr4/Q;->a:Lq4/e;

    .line 62
    .line 63
    const-string v8, "MediaSourceId"

    .line 64
    .line 65
    invoke-virtual {v7, v8, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 70
    .line 71
    .line 72
    :cond_0
    if-eqz v2, :cond_1

    .line 73
    .line 74
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 75
    .line 76
    const-string v7, "NextMediaType"

    .line 77
    .line 78
    invoke-virtual {v1, v7, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 83
    .line 84
    .line 85
    :cond_1
    if-eqz v3, :cond_2

    .line 86
    .line 87
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 88
    .line 89
    const-string v2, "PositionTicks"

    .line 90
    .line 91
    invoke-virtual {v1, v2, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 96
    .line 97
    .line 98
    :cond_2
    if-eqz v4, :cond_3

    .line 99
    .line 100
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 101
    .line 102
    const-string v2, "LiveStreamId"

    .line 103
    .line 104
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 109
    .line 110
    .line 111
    :cond_3
    if-eqz v5, :cond_4

    .line 112
    .line 113
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 114
    .line 115
    const-string v2, "PlaySessionId"

    .line 116
    .line 117
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 122
    .line 123
    .line 124
    :cond_4
    new-instance v1, Ljava/util/HashMap;

    .line 125
    .line 126
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 127
    .line 128
    .line 129
    new-instance v17, Ljava/util/HashMap;

    .line 130
    .line 131
    invoke-direct/range {v17 .. v17}, Ljava/util/HashMap;-><init>()V

    .line 132
    .line 133
    .line 134
    const/4 v2, 0x0

    .line 135
    new-array v3, v2, [Ljava/lang/String;

    .line 136
    .line 137
    iget-object v4, v0, Lr4/Q;->a:Lq4/e;

    .line 138
    .line 139
    invoke-virtual {v4, v3}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    if-eqz v3, :cond_5

    .line 144
    .line 145
    const-string v4, "Accept"

    .line 146
    .line 147
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    :cond_5
    new-array v2, v2, [Ljava/lang/String;

    .line 151
    .line 152
    iget-object v3, v0, Lr4/Q;->a:Lq4/e;

    .line 153
    .line 154
    invoke-virtual {v3, v2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    const-string v3, "Content-Type"

    .line 159
    .line 160
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    if-eqz v6, :cond_6

    .line 164
    .line 165
    iget-object v2, v0, Lr4/Q;->a:Lq4/e;

    .line 166
    .line 167
    invoke-virtual {v2}, Lq4/e;->u()Lb9/w;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-virtual {v2}, Lb9/w;->B()Ljava/util/List;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    new-instance v3, Lr4/Q$D;

    .line 176
    .line 177
    invoke-direct {v3, v0, v6}, Lr4/Q$D;-><init>(Lr4/Q;Lq4/l$b;)V

    .line 178
    .line 179
    .line 180
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    :cond_6
    const-string v2, "apikeyauth"

    .line 184
    .line 185
    const-string v3, "embyauth"

    .line 186
    .line 187
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v18

    .line 191
    iget-object v10, v0, Lr4/Q;->a:Lq4/e;

    .line 192
    .line 193
    const-string v12, "POST"

    .line 194
    .line 195
    const/4 v15, 0x0

    .line 196
    move-object/from16 v16, v1

    .line 197
    .line 198
    move-object/from16 v19, p9

    .line 199
    .line 200
    invoke-virtual/range {v10 .. v19}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    return-object v1
.end method

.method public a(Ljava/lang/String;Ljava/lang/String;)Lt4/c3;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/Q;->e(Ljava/lang/String;Ljava/lang/String;)Lq4/g;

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
    check-cast p1, Lt4/c3;

    .line 10
    .line 11
    return-object p1
.end method

.method public final a0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    if-eqz p3, :cond_1

    .line 6
    .line 7
    if-eqz p4, :cond_0

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p9}, Lr4/Q;->Z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p1, Lq4/f;

    .line 15
    .line 16
    const-string p2, "Missing the required parameter \'nextMediaType\' when calling postUsersByUseridPlayingitemsByIdDelete(Async)"

    .line 17
    .line 18
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    new-instance p1, Lq4/f;

    .line 23
    .line 24
    const-string p2, "Missing the required parameter \'mediaSourceId\' when calling postUsersByUseridPlayingitemsByIdDelete(Async)"

    .line 25
    .line 26
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_2
    new-instance p1, Lq4/f;

    .line 31
    .line 32
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByUseridPlayingitemsByIdDelete(Async)"

    .line 33
    .line 34
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_3
    new-instance p1, Lq4/f;

    .line 39
    .line 40
    const-string p2, "Missing the required parameter \'userId\' when calling postUsersByUseridPlayingitemsByIdDelete(Async)"

    .line 41
    .line 42
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Lt4/c3;",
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
    new-instance v0, Lr4/Q$G;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/Q$G;-><init>(Lr4/Q;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/Q$K;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/Q$K;-><init>(Lr4/Q;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/Q;->d(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lr4/Q$L;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lr4/Q$L;-><init>(Lr4/Q;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public b0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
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
    const/4 v8, 0x0

    .line 2
    const/4 v9, 0x0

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
    move-object/from16 v6, p6

    .line 10
    .line 11
    move-object/from16 v7, p7

    .line 12
    .line 13
    invoke-virtual/range {v0 .. v9}, Lr4/Q;->a0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    move-object v1, p0

    .line 18
    iget-object v2, v1, Lr4/Q;->a:Lq4/e;

    .line 19
    .line 20
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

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
    const-string v0, "/Users/{UserId}/PlayedItems/{Id}"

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
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p2}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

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
    iget-object p2, p0, Lr4/Q;->a:Lq4/e;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object p2, p0, Lr4/Q;->a:Lq4/e;

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object p1, p0, Lr4/Q;->a:Lq4/e;

    .line 93
    .line 94
    invoke-virtual {p1}, Lq4/e;->u()Lb9/w;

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
    new-instance p2, Lr4/Q$k;

    .line 103
    .line 104
    invoke-direct {p2, p0, p3}, Lr4/Q$k;-><init>(Lr4/Q;Lq4/l$b;)V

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
    const-string p2, "embyauth"

    .line 113
    .line 114
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    iget-object v1, p0, Lr4/Q;->a:Lq4/e;

    .line 119
    .line 120
    const-string v3, "DELETE"

    .line 121
    .line 122
    const/4 v6, 0x0

    .line 123
    move-object v10, p4

    .line 124
    invoke-virtual/range {v1 .. v10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

.method public c0(Lt4/c1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/RepeatMode;Ljava/lang/Integer;Ljava/lang/Double;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p16}, Lr4/Q;->g0(Lt4/c1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/RepeatMode;Ljava/lang/Integer;Ljava/lang/Double;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final d(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/Q;->c(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling deleteUsersByUseridPlayeditemsById(Async)"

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
    const-string p2, "Missing the required parameter \'userId\' when calling deleteUsersByUseridPlayeditemsById(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public d0(Lt4/c1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/RepeatMode;Ljava/lang/Integer;Ljava/lang/Double;Lq4/a;)Lb9/e;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/c1;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/auraudio/eby/io/swagger/client/model/RepeatMode;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Double;",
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
    move-object/from16 v15, p0

    move-object/from16 v14, p17

    if-eqz v14, :cond_0

    .line 2
    new-instance v0, Lr4/Q$I;

    invoke-direct {v0, v15, v14}, Lr4/Q$I;-><init>(Lr4/Q;Lq4/a;)V

    .line 3
    new-instance v1, Lr4/Q$J;

    invoke-direct {v1, v15, v14}, Lr4/Q$J;-><init>(Lr4/Q;Lq4/a;)V

    move-object/from16 v17, v0

    move-object/from16 v18, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    move-object/from16 v17, v0

    move-object/from16 v18, v17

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

    move-object/from16 v14, p14

    move-object/from16 v15, p15

    move-object/from16 v16, p16

    .line 4
    invoke-virtual/range {v0 .. v18}, Lr4/Q;->f0(Lt4/c1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/RepeatMode;Ljava/lang/Integer;Ljava/lang/Double;Lq4/l$b;Lq4/k$b;)Lb9/e;

    move-result-object v0

    move-object/from16 v1, p0

    .line 5
    iget-object v2, v1, Lr4/Q;->a:Lq4/e;

    move-object/from16 v3, p17

    invoke-virtual {v2, v0, v3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    return-object v0
.end method

.method public e(Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Lt4/c3;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/Q;->d(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lr4/Q$v;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lr4/Q$v;-><init>(Lr4/Q;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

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

.method public e0(Lt4/c1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/RepeatMode;Ljava/lang/Integer;Ljava/lang/Double;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    move-object/from16 v2, p5

    .line 6
    .line 7
    move-object/from16 v3, p6

    .line 8
    .line 9
    move-object/from16 v4, p7

    .line 10
    .line 11
    move-object/from16 v5, p8

    .line 12
    .line 13
    move-object/from16 v6, p9

    .line 14
    .line 15
    move-object/from16 v7, p10

    .line 16
    .line 17
    move-object/from16 v8, p11

    .line 18
    .line 19
    move-object/from16 v9, p12

    .line 20
    .line 21
    move-object/from16 v10, p13

    .line 22
    .line 23
    move-object/from16 v11, p14

    .line 24
    .line 25
    move-object/from16 v12, p15

    .line 26
    .line 27
    move-object/from16 v13, p16

    .line 28
    .line 29
    move-object/from16 v14, p17

    .line 30
    .line 31
    iget-object v15, v0, Lr4/Q;->a:Lq4/e;

    .line 32
    .line 33
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v14

    .line 37
    invoke-virtual {v15, v14}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v14

    .line 41
    const-string v15, "/Users/{UserId}/PlayingItems/{Id}/Progress"

    .line 42
    .line 43
    const-string v13, "\\{UserId\\}"

    .line 44
    .line 45
    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v13

    .line 49
    iget-object v14, v0, Lr4/Q;->a:Lq4/e;

    .line 50
    .line 51
    invoke-virtual/range {p4 .. p4}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v15

    .line 55
    invoke-virtual {v14, v15}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v14

    .line 59
    const-string v15, "\\{Id\\}"

    .line 60
    .line 61
    invoke-virtual {v13, v15, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v13

    .line 65
    new-instance v14, Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 68
    .line 69
    .line 70
    new-instance v15, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 73
    .line 74
    .line 75
    if-eqz v1, :cond_0

    .line 76
    .line 77
    move-object/from16 v16, v15

    .line 78
    .line 79
    iget-object v15, v0, Lr4/Q;->a:Lq4/e;

    .line 80
    .line 81
    move-object/from16 p3, v13

    .line 82
    .line 83
    const-string v13, "MediaSourceId"

    .line 84
    .line 85
    invoke-virtual {v15, v13, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_0
    move-object/from16 p3, v13

    .line 94
    .line 95
    move-object/from16 v16, v15

    .line 96
    .line 97
    :goto_0
    if-eqz v2, :cond_1

    .line 98
    .line 99
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 100
    .line 101
    const-string v13, "PositionTicks"

    .line 102
    .line 103
    invoke-virtual {v1, v13, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 108
    .line 109
    .line 110
    :cond_1
    if-eqz v3, :cond_2

    .line 111
    .line 112
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 113
    .line 114
    const-string v2, "IsPaused"

    .line 115
    .line 116
    invoke-virtual {v1, v2, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 121
    .line 122
    .line 123
    :cond_2
    if-eqz v4, :cond_3

    .line 124
    .line 125
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 126
    .line 127
    const-string v2, "IsMuted"

    .line 128
    .line 129
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 134
    .line 135
    .line 136
    :cond_3
    if-eqz v5, :cond_4

    .line 137
    .line 138
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 139
    .line 140
    const-string v2, "AudioStreamIndex"

    .line 141
    .line 142
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 147
    .line 148
    .line 149
    :cond_4
    if-eqz v6, :cond_5

    .line 150
    .line 151
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 152
    .line 153
    const-string v2, "SubtitleStreamIndex"

    .line 154
    .line 155
    invoke-virtual {v1, v2, v6}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 160
    .line 161
    .line 162
    :cond_5
    if-eqz v7, :cond_6

    .line 163
    .line 164
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 165
    .line 166
    const-string v2, "VolumeLevel"

    .line 167
    .line 168
    invoke-virtual {v1, v2, v7}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 173
    .line 174
    .line 175
    :cond_6
    if-eqz v8, :cond_7

    .line 176
    .line 177
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 178
    .line 179
    const-string v2, "PlayMethod"

    .line 180
    .line 181
    invoke-virtual {v1, v2, v8}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 186
    .line 187
    .line 188
    :cond_7
    if-eqz v9, :cond_8

    .line 189
    .line 190
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 191
    .line 192
    const-string v2, "LiveStreamId"

    .line 193
    .line 194
    invoke-virtual {v1, v2, v9}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 199
    .line 200
    .line 201
    :cond_8
    if-eqz v10, :cond_9

    .line 202
    .line 203
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 204
    .line 205
    const-string v2, "PlaySessionId"

    .line 206
    .line 207
    invoke-virtual {v1, v2, v10}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 212
    .line 213
    .line 214
    :cond_9
    if-eqz v11, :cond_a

    .line 215
    .line 216
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 217
    .line 218
    const-string v2, "RepeatMode"

    .line 219
    .line 220
    invoke-virtual {v1, v2, v11}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 225
    .line 226
    .line 227
    :cond_a
    if-eqz v12, :cond_b

    .line 228
    .line 229
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 230
    .line 231
    const-string v2, "SubtitleOffset"

    .line 232
    .line 233
    invoke-virtual {v1, v2, v12}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 238
    .line 239
    .line 240
    :cond_b
    move-object/from16 v1, p16

    .line 241
    .line 242
    if-eqz v1, :cond_c

    .line 243
    .line 244
    iget-object v2, v0, Lr4/Q;->a:Lq4/e;

    .line 245
    .line 246
    const-string v3, "PlaybackRate"

    .line 247
    .line 248
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 253
    .line 254
    .line 255
    :cond_c
    new-instance v1, Ljava/util/HashMap;

    .line 256
    .line 257
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 258
    .line 259
    .line 260
    new-instance v2, Ljava/util/HashMap;

    .line 261
    .line 262
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 263
    .line 264
    .line 265
    const/4 v3, 0x0

    .line 266
    new-array v3, v3, [Ljava/lang/String;

    .line 267
    .line 268
    iget-object v4, v0, Lr4/Q;->a:Lq4/e;

    .line 269
    .line 270
    invoke-virtual {v4, v3}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    if-eqz v3, :cond_d

    .line 275
    .line 276
    const-string v4, "Accept"

    .line 277
    .line 278
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    :cond_d
    const-string v3, "application/json"

    .line 282
    .line 283
    const-string v4, "application/xml"

    .line 284
    .line 285
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    iget-object v4, v0, Lr4/Q;->a:Lq4/e;

    .line 290
    .line 291
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    const-string v4, "Content-Type"

    .line 296
    .line 297
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-object/from16 v3, p17

    .line 301
    .line 302
    if-eqz v3, :cond_e

    .line 303
    .line 304
    iget-object v4, v0, Lr4/Q;->a:Lq4/e;

    .line 305
    .line 306
    invoke-virtual {v4}, Lq4/e;->u()Lb9/w;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    .line 311
    .line 312
    .line 313
    move-result-object v4

    .line 314
    new-instance v5, Lr4/Q$H;

    .line 315
    .line 316
    invoke-direct {v5, v0, v3}, Lr4/Q$H;-><init>(Lr4/Q;Lq4/l$b;)V

    .line 317
    .line 318
    .line 319
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    :cond_e
    const-string v3, "apikeyauth"

    .line 323
    .line 324
    const-string v4, "embyauth"

    .line 325
    .line 326
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    iget-object v4, v0, Lr4/Q;->a:Lq4/e;

    .line 331
    .line 332
    const-string v5, "POST"

    .line 333
    .line 334
    move-object/from16 p2, v4

    .line 335
    .line 336
    move-object/from16 p4, v5

    .line 337
    .line 338
    move-object/from16 p5, v14

    .line 339
    .line 340
    move-object/from16 p6, v16

    .line 341
    .line 342
    move-object/from16 p7, p1

    .line 343
    .line 344
    move-object/from16 p8, v1

    .line 345
    .line 346
    move-object/from16 p9, v2

    .line 347
    .line 348
    move-object/from16 p10, v3

    .line 349
    .line 350
    move-object/from16 p11, p18

    .line 351
    .line 352
    invoke-virtual/range {p2 .. p11}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    return-object v1
.end method

.method public f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p7}, Lr4/Q;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final f0(Lt4/c1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/RepeatMode;Ljava/lang/Integer;Ljava/lang/Double;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    if-eqz p3, :cond_1

    .line 6
    .line 7
    if-eqz p4, :cond_0

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p18}, Lr4/Q;->e0(Lt4/c1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/RepeatMode;Ljava/lang/Integer;Ljava/lang/Double;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Lq4/f;

    .line 15
    .line 16
    const-string v1, "Missing the required parameter \'id\' when calling postUsersByUseridPlayingitemsByIdProgress(Async)"

    .line 17
    .line 18
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :cond_1
    new-instance v0, Lq4/f;

    .line 23
    .line 24
    const-string v1, "Missing the required parameter \'userId\' when calling postUsersByUseridPlayingitemsByIdProgress(Async)"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0

    .line 30
    :cond_2
    new-instance v0, Lq4/f;

    .line 31
    .line 32
    const-string v1, "Missing the required parameter \'mediaSourceId\' when calling postUsersByUseridPlayingitemsByIdProgress(Async)"

    .line 33
    .line 34
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_3
    new-instance v0, Lq4/f;

    .line 39
    .line 40
    const-string v1, "Missing the required parameter \'body\' when calling postUsersByUseridPlayingitemsByIdProgress(Async)"

    .line 41
    .line 42
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0
.end method

.method public g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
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
    move-object v10, p0

    .line 2
    move-object/from16 v11, p8

    .line 3
    .line 4
    if-eqz v11, :cond_0

    .line 5
    .line 6
    new-instance v0, Lr4/Q$N;

    .line 7
    .line 8
    invoke-direct {v0, p0, v11}, Lr4/Q$N;-><init>(Lr4/Q;Lq4/a;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lr4/Q$O;

    .line 12
    .line 13
    invoke-direct {v1, p0, v11}, Lr4/Q$O;-><init>(Lr4/Q;Lq4/a;)V

    .line 14
    .line 15
    .line 16
    move-object v8, v0

    .line 17
    move-object v9, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    move-object v8, v0

    .line 21
    move-object v9, v8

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
    move-object/from16 v4, p4

    .line 27
    .line 28
    move-object/from16 v5, p5

    .line 29
    .line 30
    move-object/from16 v6, p6

    .line 31
    .line 32
    move-object/from16 v7, p7

    .line 33
    .line 34
    invoke-virtual/range {v0 .. v9}, Lr4/Q;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, v10, Lr4/Q;->a:Lq4/e;

    .line 39
    .line 40
    invoke-virtual {v1, v0, v11}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public g0(Lt4/c1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/RepeatMode;Ljava/lang/Integer;Ljava/lang/Double;)Lq4/g;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/c1;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/auraudio/eby/io/swagger/client/model/RepeatMode;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Double;",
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
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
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
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-object/from16 v11, p11

    .line 24
    .line 25
    move-object/from16 v12, p12

    .line 26
    .line 27
    move-object/from16 v13, p13

    .line 28
    .line 29
    move-object/from16 v14, p14

    .line 30
    .line 31
    move-object/from16 v15, p15

    .line 32
    .line 33
    move-object/from16 v16, p16

    .line 34
    .line 35
    const/16 v17, 0x0

    .line 36
    .line 37
    const/16 v18, 0x0

    .line 38
    .line 39
    invoke-virtual/range {v0 .. v18}, Lr4/Q;->f0(Lt4/c1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/RepeatMode;Ljava/lang/Integer;Ljava/lang/Double;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    move-object/from16 v1, p0

    .line 44
    .line 45
    iget-object v2, v1, Lr4/Q;->a:Lq4/e;

    .line 46
    .line 47
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    return-object v0
.end method

.method public h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    move-object/from16 v4, p6

    .line 10
    .line 11
    move-object/from16 v5, p7

    .line 12
    .line 13
    move-object/from16 v6, p8

    .line 14
    .line 15
    iget-object v7, v0, Lr4/Q;->a:Lq4/e;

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
    const-string v8, "/Users/{UserId}/PlayingItems/{Id}"

    .line 26
    .line 27
    const-string v9, "\\{UserId\\}"

    .line 28
    .line 29
    invoke-virtual {v8, v9, v7}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    iget-object v8, v0, Lr4/Q;->a:Lq4/e;

    .line 34
    .line 35
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v9

    .line 39
    invoke-virtual {v8, v9}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    const-string v9, "\\{Id\\}"

    .line 44
    .line 45
    invoke-virtual {v7, v9, v8}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v11

    .line 49
    new-instance v13, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 52
    .line 53
    .line 54
    new-instance v14, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    if-eqz v1, :cond_0

    .line 60
    .line 61
    iget-object v7, v0, Lr4/Q;->a:Lq4/e;

    .line 62
    .line 63
    const-string v8, "MediaSourceId"

    .line 64
    .line 65
    invoke-virtual {v7, v8, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 70
    .line 71
    .line 72
    :cond_0
    if-eqz v2, :cond_1

    .line 73
    .line 74
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 75
    .line 76
    const-string v7, "NextMediaType"

    .line 77
    .line 78
    invoke-virtual {v1, v7, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 83
    .line 84
    .line 85
    :cond_1
    if-eqz v3, :cond_2

    .line 86
    .line 87
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 88
    .line 89
    const-string v2, "PositionTicks"

    .line 90
    .line 91
    invoke-virtual {v1, v2, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 96
    .line 97
    .line 98
    :cond_2
    if-eqz v4, :cond_3

    .line 99
    .line 100
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 101
    .line 102
    const-string v2, "LiveStreamId"

    .line 103
    .line 104
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 109
    .line 110
    .line 111
    :cond_3
    if-eqz v5, :cond_4

    .line 112
    .line 113
    iget-object v1, v0, Lr4/Q;->a:Lq4/e;

    .line 114
    .line 115
    const-string v2, "PlaySessionId"

    .line 116
    .line 117
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 122
    .line 123
    .line 124
    :cond_4
    new-instance v1, Ljava/util/HashMap;

    .line 125
    .line 126
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 127
    .line 128
    .line 129
    new-instance v17, Ljava/util/HashMap;

    .line 130
    .line 131
    invoke-direct/range {v17 .. v17}, Ljava/util/HashMap;-><init>()V

    .line 132
    .line 133
    .line 134
    const/4 v2, 0x0

    .line 135
    new-array v3, v2, [Ljava/lang/String;

    .line 136
    .line 137
    iget-object v4, v0, Lr4/Q;->a:Lq4/e;

    .line 138
    .line 139
    invoke-virtual {v4, v3}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    if-eqz v3, :cond_5

    .line 144
    .line 145
    const-string v4, "Accept"

    .line 146
    .line 147
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    :cond_5
    new-array v2, v2, [Ljava/lang/String;

    .line 151
    .line 152
    iget-object v3, v0, Lr4/Q;->a:Lq4/e;

    .line 153
    .line 154
    invoke-virtual {v3, v2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    const-string v3, "Content-Type"

    .line 159
    .line 160
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    if-eqz v6, :cond_6

    .line 164
    .line 165
    iget-object v2, v0, Lr4/Q;->a:Lq4/e;

    .line 166
    .line 167
    invoke-virtual {v2}, Lq4/e;->u()Lb9/w;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-virtual {v2}, Lb9/w;->B()Ljava/util/List;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    new-instance v3, Lr4/Q$M;

    .line 176
    .line 177
    invoke-direct {v3, v0, v6}, Lr4/Q$M;-><init>(Lr4/Q;Lq4/l$b;)V

    .line 178
    .line 179
    .line 180
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    :cond_6
    const-string v2, "apikeyauth"

    .line 184
    .line 185
    const-string v3, "embyauth"

    .line 186
    .line 187
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v18

    .line 191
    iget-object v10, v0, Lr4/Q;->a:Lq4/e;

    .line 192
    .line 193
    const-string v12, "DELETE"

    .line 194
    .line 195
    const/4 v15, 0x0

    .line 196
    move-object/from16 v16, v1

    .line 197
    .line 198
    move-object/from16 v19, p9

    .line 199
    .line 200
    invoke-virtual/range {v10 .. v19}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    return-object v1
.end method

.method public final h0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual/range {p0 .. p11}, Lr4/Q;->W(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'mediaSourceId\' when calling postUsersByUseridPlayingitemsById(Async)"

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
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByUseridPlayingitemsById(Async)"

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
    const-string p2, "Missing the required parameter \'userId\' when calling postUsersByUseridPlayingitemsById(Async)"

    .line 31
    .line 32
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1
.end method

.method public final i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    if-eqz p3, :cond_1

    .line 6
    .line 7
    if-eqz p4, :cond_0

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p9}, Lr4/Q;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p1, Lq4/f;

    .line 15
    .line 16
    const-string p2, "Missing the required parameter \'nextMediaType\' when calling deleteUsersByUseridPlayingitemsById(Async)"

    .line 17
    .line 18
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    new-instance p1, Lq4/f;

    .line 23
    .line 24
    const-string p2, "Missing the required parameter \'mediaSourceId\' when calling deleteUsersByUseridPlayingitemsById(Async)"

    .line 25
    .line 26
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_2
    new-instance p1, Lq4/f;

    .line 31
    .line 32
    const-string p2, "Missing the required parameter \'id\' when calling deleteUsersByUseridPlayingitemsById(Async)"

    .line 33
    .line 34
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_3
    new-instance p1, Lq4/f;

    .line 39
    .line 40
    const-string p2, "Missing the required parameter \'userId\' when calling deleteUsersByUseridPlayingitemsById(Async)"

    .line 41
    .line 42
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1
.end method

.method public i0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;",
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
    const/4 v10, 0x0

    .line 2
    const/4 v11, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object/from16 v4, p4

    .line 8
    .line 9
    move-object/from16 v5, p5

    .line 10
    .line 11
    move-object/from16 v6, p6

    .line 12
    .line 13
    move-object/from16 v7, p7

    .line 14
    .line 15
    move-object/from16 v8, p8

    .line 16
    .line 17
    move-object/from16 v9, p9

    .line 18
    .line 19
    invoke-virtual/range {v0 .. v11}, Lr4/Q;->h0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/PlayMethod;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    move-object v1, p0

    .line 24
    iget-object v2, v1, Lr4/Q;->a:Lq4/e;

    .line 25
    .line 26
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method

.method public j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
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
    const/4 v8, 0x0

    .line 2
    const/4 v9, 0x0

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
    move-object/from16 v6, p6

    .line 10
    .line 11
    move-object/from16 v7, p7

    .line 12
    .line 13
    invoke-virtual/range {v0 .. v9}, Lr4/Q;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    move-object v1, p0

    .line 18
    iget-object v2, v1, Lr4/Q;->a:Lq4/e;

    .line 19
    .line 20
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public j0(Lq4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr4/Q;->a:Lq4/e;

    .line 2
    .line 3
    return-void
.end method

.method public k()Lq4/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public l(Lt4/y1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr4/Q;->E(Lt4/y1;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public m(Lt4/y1;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/y1;",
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
    new-instance v0, Lr4/Q$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lr4/Q$a;-><init>(Lr4/Q;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/Q$b;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lr4/Q$b;-><init>(Lr4/Q;Lq4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lr4/Q;->D(Lt4/y1;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public n(Lt4/y1;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v1, p0, Lr4/Q;->a:Lq4/e;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v1, p0, Lr4/Q;->a:Lq4/e;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 59
    .line 60
    invoke-virtual {v0}, Lq4/e;->u()Lb9/w;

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
    new-instance v1, Lr4/Q$P;

    .line 69
    .line 70
    invoke-direct {v1, p0, p2}, Lr4/Q$P;-><init>(Lr4/Q;Lq4/l$b;)V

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
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 85
    .line 86
    const-string v2, "POST"

    .line 87
    .line 88
    const-string v1, "/Sessions/Playing"

    .line 89
    .line 90
    move-object v5, p1

    .line 91
    move-object v9, p3

    .line 92
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method public o(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr4/Q;->s(Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public p(Ljava/lang/String;Lq4/a;)Lb9/e;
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
    new-instance v0, Lr4/Q$d;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lr4/Q$d;-><init>(Lr4/Q;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/Q$e;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lr4/Q$e;-><init>(Lr4/Q;Lq4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lr4/Q;->r(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public q(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 14
    .line 15
    const-string v1, "PlaySessionId"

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
    iget-object v1, p0, Lr4/Q;->a:Lq4/e;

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
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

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
    iget-object p1, p0, Lr4/Q;->a:Lq4/e;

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
    new-instance v0, Lr4/Q$c;

    .line 76
    .line 77
    invoke-direct {v0, p0, p2}, Lr4/Q$c;-><init>(Lr4/Q;Lq4/l$b;)V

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
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 92
    .line 93
    const-string v2, "POST"

    .line 94
    .line 95
    const-string v1, "/Sessions/Playing/Ping"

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

.method public final r(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lr4/Q;->q(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public s(Ljava/lang/String;)Lq4/g;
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
    invoke-virtual {p0, p1, v0, v0}, Lr4/Q;->r(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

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

.method public t(Lt4/x1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr4/Q;->x(Lt4/x1;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public u(Lt4/x1;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/x1;",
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
    new-instance v0, Lr4/Q$g;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lr4/Q$g;-><init>(Lr4/Q;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/Q$h;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lr4/Q$h;-><init>(Lr4/Q;Lq4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lr4/Q;->w(Lt4/x1;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public v(Lt4/x1;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v1, p0, Lr4/Q;->a:Lq4/e;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v1, p0, Lr4/Q;->a:Lq4/e;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 59
    .line 60
    invoke-virtual {v0}, Lq4/e;->u()Lb9/w;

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
    new-instance v1, Lr4/Q$f;

    .line 69
    .line 70
    invoke-direct {v1, p0, p2}, Lr4/Q$f;-><init>(Lr4/Q;Lq4/l$b;)V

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
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 85
    .line 86
    const-string v2, "POST"

    .line 87
    .line 88
    const-string v1, "/Sessions/Playing/Progress"

    .line 89
    .line 90
    move-object v5, p1

    .line 91
    move-object v9, p3

    .line 92
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method public final w(Lt4/x1;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3}, Lr4/Q;->v(Lt4/x1;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'body\' when calling postSessionsPlayingProgress(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public x(Lt4/x1;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/x1;",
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
    invoke-virtual {p0, p1, v0, v0}, Lr4/Q;->w(Lt4/x1;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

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

.method public y(Lt4/z1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr4/Q;->C(Lt4/z1;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public z(Lt4/z1;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/z1;",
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
    new-instance v0, Lr4/Q$j;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lr4/Q$j;-><init>(Lr4/Q;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/Q$l;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lr4/Q$l;-><init>(Lr4/Q;Lq4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lr4/Q;->B(Lt4/z1;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lr4/Q;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method
