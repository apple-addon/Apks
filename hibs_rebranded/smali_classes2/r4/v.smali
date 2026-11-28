.class public Lr4/v;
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

    invoke-direct {p0, v0}, Lr4/v;-><init>(Lq4/e;)V

    return-void
.end method

.method public constructor <init>(Lq4/e;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lr4/v;->a:Lq4/e;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/v;->e(Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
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
    new-instance v0, Lr4/v$b;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/v$b;-><init>(Lr4/v;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/v$c;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/v$c;-><init>(Lr4/v;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/v;->d(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Lr4/v;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {p2, p1, p3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v0, p0, Lr4/v;->a:Lq4/e;

    .line 14
    .line 15
    const-string v1, "DeviceId"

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
    if-eqz p2, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lr4/v;->a:Lq4/e;

    .line 27
    .line 28
    const-string v0, "PlaySessionId"

    .line 29
    .line 30
    invoke-virtual {p1, v0, p2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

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
    const/4 p1, 0x0

    .line 48
    new-array p2, p1, [Ljava/lang/String;

    .line 49
    .line 50
    iget-object v0, p0, Lr4/v;->a:Lq4/e;

    .line 51
    .line 52
    invoke-virtual {v0, p2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    const-string v0, "Accept"

    .line 59
    .line 60
    invoke-interface {v6, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    :cond_2
    new-array p1, p1, [Ljava/lang/String;

    .line 64
    .line 65
    iget-object p2, p0, Lr4/v;->a:Lq4/e;

    .line 66
    .line 67
    invoke-virtual {p2, p1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const-string p2, "Content-Type"

    .line 72
    .line 73
    invoke-interface {v6, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    if-eqz p3, :cond_3

    .line 77
    .line 78
    iget-object p1, p0, Lr4/v;->a:Lq4/e;

    .line 79
    .line 80
    invoke-virtual {p1}, Lq4/e;->u()Lb9/w;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance p2, Lr4/v$a;

    .line 89
    .line 90
    invoke-direct {p2, p0, p3}, Lr4/v$a;-><init>(Lr4/v;Lq4/l$b;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    :cond_3
    const-string p1, "apikeyauth"

    .line 97
    .line 98
    const-string p2, "embyauth"

    .line 99
    .line 100
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    iget-object v0, p0, Lr4/v;->a:Lq4/e;

    .line 105
    .line 106
    const-string v2, "DELETE"

    .line 107
    .line 108
    const-string v1, "/Videos/ActiveEncodings"

    .line 109
    .line 110
    const/4 v5, 0x0

    .line 111
    move-object v9, p4

    .line 112
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/v;->c(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'playSessionId\' when calling deleteVideosActiveencodings(Async)"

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
    const-string p2, "Missing the required parameter \'deviceId\' when calling deleteVideosActiveencodings(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/v;->d(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p2, p0, Lr4/v;->a:Lq4/e;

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

.method public f()Lq4/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lr4/v;->a:Lq4/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public g(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/v;->k(Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public h(Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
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
    new-instance v0, Lr4/v$e;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/v$e;-><init>(Lr4/v;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/v$f;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/v$f;-><init>(Lr4/v;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/v;->j(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Lr4/v;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {p2, p1, p3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public i(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v0, p0, Lr4/v;->a:Lq4/e;

    .line 14
    .line 15
    const-string v1, "DeviceId"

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
    if-eqz p2, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lr4/v;->a:Lq4/e;

    .line 27
    .line 28
    const-string v0, "PlaySessionId"

    .line 29
    .line 30
    invoke-virtual {p1, v0, p2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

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
    const/4 p1, 0x0

    .line 48
    new-array p2, p1, [Ljava/lang/String;

    .line 49
    .line 50
    iget-object v0, p0, Lr4/v;->a:Lq4/e;

    .line 51
    .line 52
    invoke-virtual {v0, p2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    const-string v0, "Accept"

    .line 59
    .line 60
    invoke-interface {v6, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    :cond_2
    new-array p1, p1, [Ljava/lang/String;

    .line 64
    .line 65
    iget-object p2, p0, Lr4/v;->a:Lq4/e;

    .line 66
    .line 67
    invoke-virtual {p2, p1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const-string p2, "Content-Type"

    .line 72
    .line 73
    invoke-interface {v6, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    if-eqz p3, :cond_3

    .line 77
    .line 78
    iget-object p1, p0, Lr4/v;->a:Lq4/e;

    .line 79
    .line 80
    invoke-virtual {p1}, Lq4/e;->u()Lb9/w;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Lb9/w;->B()Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance p2, Lr4/v$d;

    .line 89
    .line 90
    invoke-direct {p2, p0, p3}, Lr4/v$d;-><init>(Lr4/v;Lq4/l$b;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    :cond_3
    const-string p1, "apikeyauth"

    .line 97
    .line 98
    const-string p2, "embyauth"

    .line 99
    .line 100
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    iget-object v0, p0, Lr4/v;->a:Lq4/e;

    .line 105
    .line 106
    const-string v2, "POST"

    .line 107
    .line 108
    const-string v1, "/Videos/ActiveEncodings/Delete"

    .line 109
    .line 110
    const/4 v5, 0x0

    .line 111
    move-object v9, p4

    .line 112
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1
.end method

.method public final j(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/v;->i(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'playSessionId\' when calling postVideosActiveencodingsDelete(Async)"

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
    const-string p2, "Missing the required parameter \'deviceId\' when calling postVideosActiveencodingsDelete(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;)Lq4/g;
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/v;->j(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p2, p0, Lr4/v;->a:Lq4/e;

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

.method public l(Lq4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr4/v;->a:Lq4/e;

    .line 2
    .line 3
    return-void
.end method
