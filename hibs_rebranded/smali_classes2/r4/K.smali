.class public Lr4/K;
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

    invoke-direct {p0, v0}, Lr4/K;-><init>(Lq4/e;)V

    return-void
.end method

.method public constructor <init>(Lq4/e;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lr4/K;->a:Lq4/e;

    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/K;->E(Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public B(Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    if-eqz p3, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/K$q;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/K$q;-><init>(Lr4/K;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/K$r;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/K$r;-><init>(Lr4/K;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/K;->D(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Lr4/K;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {p2, p1, p3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public C(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v3, v0, Lr4/K;->a:Lq4/e;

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
    const-string v4, "/Notifications/{UserId}/Read"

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
    iget-object v3, v0, Lr4/K;->a:Lq4/e;

    .line 38
    .line 39
    const-string v4, "Ids"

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
    new-array v3, v1, [Ljava/lang/String;

    .line 60
    .line 61
    iget-object v4, v0, Lr4/K;->a:Lq4/e;

    .line 62
    .line 63
    invoke-virtual {v4, v3}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    if-eqz v3, :cond_1

    .line 68
    .line 69
    const-string v4, "Accept"

    .line 70
    .line 71
    invoke-interface {v12, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    :cond_1
    new-array v1, v1, [Ljava/lang/String;

    .line 75
    .line 76
    iget-object v3, v0, Lr4/K;->a:Lq4/e;

    .line 77
    .line 78
    invoke-virtual {v3, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const-string v3, "Content-Type"

    .line 83
    .line 84
    invoke-interface {v12, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    if-eqz v2, :cond_2

    .line 88
    .line 89
    iget-object v1, v0, Lr4/K;->a:Lq4/e;

    .line 90
    .line 91
    invoke-virtual {v1}, Lq4/e;->u()Lb9/w;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    new-instance v3, Lr4/K$p;

    .line 100
    .line 101
    invoke-direct {v3, v0, v2}, Lr4/K$p;-><init>(Lr4/K;Lq4/l$b;)V

    .line 102
    .line 103
    .line 104
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    :cond_2
    const-string v1, "apikeyauth"

    .line 108
    .line 109
    const-string v2, "embyauth"

    .line 110
    .line 111
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v14

    .line 115
    iget-object v6, v0, Lr4/K;->a:Lq4/e;

    .line 116
    .line 117
    const-string v8, "POST"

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

.method public final D(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/K;->C(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'ids\' when calling postNotificationsByUseridRead(Async)"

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
    const-string p2, "Missing the required parameter \'userId\' when calling postNotificationsByUseridRead(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public E(Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/K;->D(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p2, p0, Lr4/K;->a:Lq4/e;

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public F(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/K;->J(Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public G(Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    if-eqz p3, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/K$t;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/K$t;-><init>(Lr4/K;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/K$u;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/K$u;-><init>(Lr4/K;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/K;->I(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Lr4/K;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {p2, p1, p3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public H(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v3, v0, Lr4/K;->a:Lq4/e;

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
    const-string v4, "/Notifications/{UserId}/Unread"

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
    iget-object v3, v0, Lr4/K;->a:Lq4/e;

    .line 38
    .line 39
    const-string v4, "Ids"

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
    new-array v3, v1, [Ljava/lang/String;

    .line 60
    .line 61
    iget-object v4, v0, Lr4/K;->a:Lq4/e;

    .line 62
    .line 63
    invoke-virtual {v4, v3}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    if-eqz v3, :cond_1

    .line 68
    .line 69
    const-string v4, "Accept"

    .line 70
    .line 71
    invoke-interface {v12, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    :cond_1
    new-array v1, v1, [Ljava/lang/String;

    .line 75
    .line 76
    iget-object v3, v0, Lr4/K;->a:Lq4/e;

    .line 77
    .line 78
    invoke-virtual {v3, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const-string v3, "Content-Type"

    .line 83
    .line 84
    invoke-interface {v12, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    if-eqz v2, :cond_2

    .line 88
    .line 89
    iget-object v1, v0, Lr4/K;->a:Lq4/e;

    .line 90
    .line 91
    invoke-virtual {v1}, Lq4/e;->u()Lb9/w;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    new-instance v3, Lr4/K$s;

    .line 100
    .line 101
    invoke-direct {v3, v0, v2}, Lr4/K$s;-><init>(Lr4/K;Lq4/l$b;)V

    .line 102
    .line 103
    .line 104
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    :cond_2
    const-string v1, "apikeyauth"

    .line 108
    .line 109
    const-string v2, "embyauth"

    .line 110
    .line 111
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v14

    .line 115
    iget-object v6, v0, Lr4/K;->a:Lq4/e;

    .line 116
    .line 117
    const-string v8, "POST"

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

.method public final I(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/K;->H(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'ids\' when calling postNotificationsByUseridUnread(Async)"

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
    const-string p2, "Missing the required parameter \'userId\' when calling postNotificationsByUseridUnread(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public J(Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/K;->I(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p2, p0, Lr4/K;->a:Lq4/e;

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public K(Lq4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr4/K;->a:Lq4/e;

    .line 2
    .line 3
    return-void
.end method

.method public a()Lq4/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lr4/K;->a:Lq4/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lt4/Z;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/K;->k(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;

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
    check-cast p1, Lt4/Z;

    .line 10
    .line 11
    return-object p1
.end method

.method public c(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/a;)Lb9/e;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lq4/a<",
            "Lt4/Z;",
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
    new-instance v0, Lr4/K$w;

    .line 4
    .line 5
    invoke-direct {v0, p0, p5}, Lr4/K$w;-><init>(Lr4/K;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/K$x;

    .line 9
    .line 10
    invoke-direct {v1, p0, p5}, Lr4/K$x;-><init>(Lr4/K;Lq4/a;)V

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
    invoke-virtual/range {v1 .. v7}, Lr4/K;->j(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance p2, Lr4/K$y;

    .line 29
    .line 30
    invoke-direct {p2, p0}, Lr4/K$y;-><init>(Lr4/K;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    iget-object p3, p0, Lr4/K;->a:Lq4/e;

    .line 38
    .line 39
    invoke-virtual {p3, p1, p2, p5}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 40
    .line 41
    .line 42
    return-object p1
.end method

.method public d(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v5, v0, Lr4/K;->a:Lq4/e;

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
    const-string v6, "/Notifications/{UserId}"

    .line 22
    .line 23
    const-string v7, "\\{UserId\\}"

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
    iget-object v5, v0, Lr4/K;->a:Lq4/e;

    .line 42
    .line 43
    const-string v6, "IsRead"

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
    iget-object v1, v0, Lr4/K;->a:Lq4/e;

    .line 55
    .line 56
    const-string v5, "StartIndex"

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
    iget-object v1, v0, Lr4/K;->a:Lq4/e;

    .line 68
    .line 69
    const-string v2, "Limit"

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
    const-string v1, "application/json"

    .line 89
    .line 90
    const-string v2, "application/xml"

    .line 91
    .line 92
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iget-object v2, v0, Lr4/K;->a:Lq4/e;

    .line 97
    .line 98
    invoke-virtual {v2, v1}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    if-eqz v1, :cond_3

    .line 103
    .line 104
    const-string v2, "Accept"

    .line 105
    .line 106
    invoke-interface {v14, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    :cond_3
    const/4 v1, 0x0

    .line 110
    new-array v1, v1, [Ljava/lang/String;

    .line 111
    .line 112
    iget-object v2, v0, Lr4/K;->a:Lq4/e;

    .line 113
    .line 114
    invoke-virtual {v2, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    const-string v2, "Content-Type"

    .line 119
    .line 120
    invoke-interface {v14, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    if-eqz v4, :cond_4

    .line 124
    .line 125
    iget-object v1, v0, Lr4/K;->a:Lq4/e;

    .line 126
    .line 127
    invoke-virtual {v1}, Lq4/e;->u()Lb9/w;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    new-instance v2, Lr4/K$k;

    .line 136
    .line 137
    invoke-direct {v2, v0, v4}, Lr4/K$k;-><init>(Lr4/K;Lq4/l$b;)V

    .line 138
    .line 139
    .line 140
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    :cond_4
    const-string v1, "apikeyauth"

    .line 144
    .line 145
    const-string v2, "embyauth"

    .line 146
    .line 147
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v16

    .line 151
    iget-object v8, v0, Lr4/K;->a:Lq4/e;

    .line 152
    .line 153
    const-string v10, "GET"

    .line 154
    .line 155
    const/4 v13, 0x0

    .line 156
    move-object/from16 v17, p6

    .line 157
    .line 158
    invoke-virtual/range {v8 .. v17}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    return-object v1
.end method

.method public e(Ljava/lang/String;)Lt4/a0;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr4/K;->i(Ljava/lang/String;)Lq4/g;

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
    check-cast p1, Lt4/a0;

    .line 10
    .line 11
    return-object p1
.end method

.method public f(Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Lt4/a0;",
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
    new-instance v0, Lr4/K$B;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lr4/K$B;-><init>(Lr4/K;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/K$C;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lr4/K$C;-><init>(Lr4/K;Lq4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lr4/K;->h(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lr4/K$a;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lr4/K$a;-><init>(Lr4/K;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lr4/K;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v1, p1, v0, p2}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public g(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr4/K;->a:Lq4/e;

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
    const-string v0, "/Notifications/{UserId}/Summary"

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
    iget-object v0, p0, Lr4/K;->a:Lq4/e;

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
    iget-object v0, p0, Lr4/K;->a:Lq4/e;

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
    iget-object p1, p0, Lr4/K;->a:Lq4/e;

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
    new-instance v0, Lr4/K$z;

    .line 87
    .line 88
    invoke-direct {v0, p0, p2}, Lr4/K$z;-><init>(Lr4/K;Lq4/l$b;)V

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
    iget-object v2, p0, Lr4/K;->a:Lq4/e;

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

.method public final h(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3}, Lr4/K;->g(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'userId\' when calling getNotificationsByUseridSummary(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public i(Ljava/lang/String;)Lq4/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Lt4/a0;",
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
    invoke-virtual {p0, p1, v0, v0}, Lr4/K;->h(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance v0, Lr4/K$A;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lr4/K$A;-><init>(Lr4/K;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lr4/K;->a:Lq4/e;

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

.method public final j(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual/range {p0 .. p6}, Lr4/K;->d(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'userId\' when calling getNotificationsByUserid(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public k(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")",
            "Lq4/g<",
            "Lt4/Z;",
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
    invoke-virtual/range {v0 .. v6}, Lr4/K;->j(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance p2, Lr4/K$v;

    .line 13
    .line 14
    invoke-direct {p2, p0}, Lr4/K$v;-><init>(Lr4/K;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    iget-object p3, p0, Lr4/K;->a:Lq4/e;

    .line 22
    .line 23
    invoke-virtual {p3, p1, p2}, Lq4/e;->l(Lb9/e;Ljava/lang/reflect/Type;)Lq4/g;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public l()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lt4/p1;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lr4/K;->p()Lq4/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lq4/g;->a()Ljava/lang/Object;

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

.method public m(Lq4/a;)Lb9/e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq4/a<",
            "Ljava/util/List<",
            "Lt4/p1;",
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
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/K$d;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lr4/K$d;-><init>(Lr4/K;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/K$e;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lr4/K$e;-><init>(Lr4/K;Lq4/a;)V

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
    invoke-virtual {p0, v0, v1}, Lr4/K;->o(Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lr4/K$f;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lr4/K$f;-><init>(Lr4/K;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lr4/K;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v2, v0, v1, p1}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public n(Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v1, p0, Lr4/K;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v1, p0, Lr4/K;->a:Lq4/e;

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
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iget-object v0, p0, Lr4/K;->a:Lq4/e;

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
    new-instance v1, Lr4/K$b;

    .line 69
    .line 70
    invoke-direct {v1, p0, p1}, Lr4/K$b;-><init>(Lr4/K;Lq4/l$b;)V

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
    iget-object v0, p0, Lr4/K;->a:Lq4/e;

    .line 85
    .line 86
    const-string v2, "GET"

    .line 87
    .line 88
    const-string v1, "/Notifications/Services"

    .line 89
    .line 90
    const/4 v5, 0x0

    .line 91
    move-object v9, p2

    .line 92
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method public final o(Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/K;->n(Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p()Lq4/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lq4/g<",
            "Ljava/util/List<",
            "Lt4/p1;",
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
    invoke-virtual {p0, v0, v0}, Lr4/K;->o(Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lr4/K$c;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lr4/K$c;-><init>(Lr4/K;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lr4/K;->a:Lq4/e;

    .line 16
    .line 17
    invoke-virtual {v2, v0, v1}, Lq4/e;->l(Lb9/e;Ljava/lang/reflect/Type;)Lq4/g;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public q()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lt4/t1;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lr4/K;->u()Lq4/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lq4/g;->a()Ljava/lang/Object;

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

.method public r(Lq4/a;)Lb9/e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq4/a<",
            "Ljava/util/List<",
            "Lt4/t1;",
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
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/K$i;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lr4/K$i;-><init>(Lr4/K;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/K$j;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lr4/K$j;-><init>(Lr4/K;Lq4/a;)V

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
    invoke-virtual {p0, v0, v1}, Lr4/K;->t(Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lr4/K$l;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lr4/K$l;-><init>(Lr4/K;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lr4/K;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v2, v0, v1, p1}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public s(Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v1, p0, Lr4/K;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v1, p0, Lr4/K;->a:Lq4/e;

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
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iget-object v0, p0, Lr4/K;->a:Lq4/e;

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
    new-instance v1, Lr4/K$g;

    .line 69
    .line 70
    invoke-direct {v1, p0, p1}, Lr4/K$g;-><init>(Lr4/K;Lq4/l$b;)V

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
    iget-object v0, p0, Lr4/K;->a:Lq4/e;

    .line 85
    .line 86
    const-string v2, "GET"

    .line 87
    .line 88
    const-string v1, "/Notifications/Types"

    .line 89
    .line 90
    const/4 v5, 0x0

    .line 91
    move-object v9, p2

    .line 92
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method public final t(Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/K;->s(Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public u()Lq4/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lq4/g<",
            "Ljava/util/List<",
            "Lt4/t1;",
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
    invoke-virtual {p0, v0, v0}, Lr4/K;->t(Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lr4/K$h;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lr4/K$h;-><init>(Lr4/K;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lr4/K;->a:Lq4/e;

    .line 16
    .line 17
    invoke-virtual {v2, v0, v1}, Lq4/e;->l(Lb9/e;Ljava/lang/reflect/Type;)Lq4/g;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/NotificationsNotificationLevel;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p5}, Lr4/K;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/NotificationsNotificationLevel;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/NotificationsNotificationLevel;Lq4/a;)Lb9/e;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/auraudio/eby/io/swagger/client/model/NotificationsNotificationLevel;",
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
    if-eqz p6, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/K$n;

    .line 4
    .line 5
    invoke-direct {v0, p0, p6}, Lr4/K$n;-><init>(Lr4/K;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/K$o;

    .line 9
    .line 10
    invoke-direct {v1, p0, p6}, Lr4/K$o;-><init>(Lr4/K;Lq4/a;)V

    .line 11
    .line 12
    .line 13
    move-object v7, v0

    .line 14
    move-object v8, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    move-object v7, v0

    .line 18
    move-object v8, v7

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
    move-object v6, p5

    .line 25
    invoke-virtual/range {v1 .. v8}, Lr4/K;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/NotificationsNotificationLevel;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object p2, p0, Lr4/K;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {p2, p1, p6}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/NotificationsNotificationLevel;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p1

    .line 3
    move-object v2, p2

    .line 4
    move-object v3, p3

    .line 5
    move-object/from16 v4, p4

    .line 6
    .line 7
    move-object/from16 v5, p5

    .line 8
    .line 9
    move-object/from16 v6, p6

    .line 10
    .line 11
    new-instance v7, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v8, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-object v9, v0, Lr4/K;->a:Lq4/e;

    .line 24
    .line 25
    const-string v10, "Name"

    .line 26
    .line 27
    invoke-virtual {v9, v10, p1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v7, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 32
    .line 33
    .line 34
    :cond_0
    if-eqz v2, :cond_1

    .line 35
    .line 36
    iget-object v1, v0, Lr4/K;->a:Lq4/e;

    .line 37
    .line 38
    const-string v9, "Description"

    .line 39
    .line 40
    invoke-virtual {v1, v9, p2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v7, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 45
    .line 46
    .line 47
    :cond_1
    if-eqz v3, :cond_2

    .line 48
    .line 49
    iget-object v1, v0, Lr4/K;->a:Lq4/e;

    .line 50
    .line 51
    const-string v2, "ImageUrl"

    .line 52
    .line 53
    invoke-virtual {v1, v2, p3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-interface {v7, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 58
    .line 59
    .line 60
    :cond_2
    if-eqz v4, :cond_3

    .line 61
    .line 62
    iget-object v1, v0, Lr4/K;->a:Lq4/e;

    .line 63
    .line 64
    const-string v2, "Url"

    .line 65
    .line 66
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-interface {v7, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 71
    .line 72
    .line 73
    :cond_3
    if-eqz v5, :cond_4

    .line 74
    .line 75
    iget-object v1, v0, Lr4/K;->a:Lq4/e;

    .line 76
    .line 77
    const-string v2, "Level"

    .line 78
    .line 79
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-interface {v7, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 84
    .line 85
    .line 86
    :cond_4
    new-instance v9, Ljava/util/HashMap;

    .line 87
    .line 88
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 89
    .line 90
    .line 91
    new-instance v10, Ljava/util/HashMap;

    .line 92
    .line 93
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 94
    .line 95
    .line 96
    const/4 v1, 0x0

    .line 97
    new-array v2, v1, [Ljava/lang/String;

    .line 98
    .line 99
    iget-object v3, v0, Lr4/K;->a:Lq4/e;

    .line 100
    .line 101
    invoke-virtual {v3, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    if-eqz v2, :cond_5

    .line 106
    .line 107
    const-string v3, "Accept"

    .line 108
    .line 109
    invoke-interface {v9, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    :cond_5
    new-array v1, v1, [Ljava/lang/String;

    .line 113
    .line 114
    iget-object v2, v0, Lr4/K;->a:Lq4/e;

    .line 115
    .line 116
    invoke-virtual {v2, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    const-string v2, "Content-Type"

    .line 121
    .line 122
    invoke-interface {v9, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    if-eqz v6, :cond_6

    .line 126
    .line 127
    iget-object v1, v0, Lr4/K;->a:Lq4/e;

    .line 128
    .line 129
    invoke-virtual {v1}, Lq4/e;->u()Lb9/w;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    new-instance v2, Lr4/K$m;

    .line 138
    .line 139
    invoke-direct {v2, p0, v6}, Lr4/K$m;-><init>(Lr4/K;Lq4/l$b;)V

    .line 140
    .line 141
    .line 142
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    :cond_6
    const-string v1, "apikeyauth"

    .line 146
    .line 147
    const-string v2, "embyauth"

    .line 148
    .line 149
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v11

    .line 153
    iget-object v1, v0, Lr4/K;->a:Lq4/e;

    .line 154
    .line 155
    const-string v3, "POST"

    .line 156
    .line 157
    const-string v2, "/Notifications/Admin"

    .line 158
    .line 159
    const/4 v6, 0x0

    .line 160
    move-object v4, v7

    .line 161
    move-object v5, v8

    .line 162
    move-object v7, v9

    .line 163
    move-object v8, v10

    .line 164
    move-object v9, v11

    .line 165
    move-object/from16 v10, p7

    .line 166
    .line 167
    invoke-virtual/range {v1 .. v10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    return-object v1
.end method

.method public final y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/NotificationsNotificationLevel;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual/range {p0 .. p7}, Lr4/K;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/NotificationsNotificationLevel;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'description\' when calling postNotificationsAdmin(Async)"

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
    const-string p2, "Missing the required parameter \'name\' when calling postNotificationsAdmin(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/NotificationsNotificationLevel;)Lq4/g;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/auraudio/eby/io/swagger/client/model/NotificationsNotificationLevel;",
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
    const/4 v6, 0x0

    .line 2
    const/4 v7, 0x0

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
    invoke-virtual/range {v0 .. v7}, Lr4/K;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/eby/io/swagger/client/model/NotificationsNotificationLevel;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p2, p0, Lr4/K;->a:Lq4/e;

    .line 14
    .line 15
    invoke-virtual {p2, p1}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
