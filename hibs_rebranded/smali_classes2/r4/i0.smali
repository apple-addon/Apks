.class public Lr4/i0;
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

    invoke-direct {p0, v0}, Lr4/i0;-><init>(Lq4/e;)V

    return-void
.end method

.method public constructor <init>(Lq4/e;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lr4/i0;->a:Lq4/e;

    return-void
.end method


# virtual methods
.method public A(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lt4/m2;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p5}, Lr4/i0;->E(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lq4/g;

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
    check-cast p1, Lt4/m2;

    .line 10
    .line 11
    return-object p1
.end method

.method public A0(Lt4/k0;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/k0;",
            "Lq4/a<",
            "Lt4/g3;",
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
    new-instance v0, Lr4/i0$d0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lr4/i0$d0;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$e0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lr4/i0$e0;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lr4/i0;->H0(Lt4/k0;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lr4/i0$f0;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lr4/i0$f0;-><init>(Lr4/i0;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v1, p1, v0, p2}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public B(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Lt4/m2;",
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
    new-instance v0, Lr4/i0$p;

    .line 4
    .line 5
    invoke-direct {v0, p0, p6}, Lr4/i0$p;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$q;

    .line 9
    .line 10
    invoke-direct {v1, p0, p6}, Lr4/i0$q;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual/range {v1 .. v8}, Lr4/i0;->D(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-instance p2, Lr4/i0$r;

    .line 30
    .line 31
    invoke-direct {p2, p0}, Lr4/i0$r;-><init>(Lr4/i0;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    iget-object p3, p0, Lr4/i0;->a:Lq4/e;

    .line 39
    .line 40
    invoke-virtual {p3, p1, p2, p6}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 41
    .line 42
    .line 43
    return-object p1
.end method

.method public B0(Lt4/k0;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    move-result-object v2

    .line 29
    iget-object v5, p0, Lr4/i0;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v5, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    const-string v5, "Accept"

    .line 38
    .line 39
    invoke-interface {v6, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    :cond_0
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v1, "Content-Type"

    .line 53
    .line 54
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    if-eqz p2, :cond_1

    .line 58
    .line 59
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 60
    .line 61
    invoke-virtual {v0}, Lq4/e;->u()Lb9/w;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Lb9/w;->B()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v1, Lr4/i0$a0;

    .line 70
    .line 71
    invoke-direct {v1, p0, p2}, Lr4/i0$a0;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    :cond_1
    const/4 p2, 0x0

    .line 78
    new-array v8, p2, [Ljava/lang/String;

    .line 79
    .line 80
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 81
    .line 82
    const-string v2, "POST"

    .line 83
    .line 84
    const-string v1, "/Users/ForgotPassword"

    .line 85
    .line 86
    move-object v5, p1

    .line 87
    move-object v9, p3

    .line 88
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    return-object p1
.end method

.method public C(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v9, v0, Lr4/i0;->a:Lq4/e;

    .line 24
    .line 25
    const-string v10, "IsHidden"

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
    iget-object v1, v0, Lr4/i0;->a:Lq4/e;

    .line 37
    .line 38
    const-string v9, "IsDisabled"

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
    iget-object v1, v0, Lr4/i0;->a:Lq4/e;

    .line 50
    .line 51
    const-string v2, "StartIndex"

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
    iget-object v1, v0, Lr4/i0;->a:Lq4/e;

    .line 63
    .line 64
    const-string v2, "Limit"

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
    iget-object v1, v0, Lr4/i0;->a:Lq4/e;

    .line 76
    .line 77
    const-string v2, "NameStartsWithOrGreater"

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
    const-string v1, "application/json"

    .line 97
    .line 98
    const-string v2, "application/xml"

    .line 99
    .line 100
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

    .line 105
    .line 106
    invoke-virtual {v2, v1}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    if-eqz v1, :cond_5

    .line 111
    .line 112
    const-string v2, "Accept"

    .line 113
    .line 114
    invoke-interface {v9, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    :cond_5
    const/4 v1, 0x0

    .line 118
    new-array v1, v1, [Ljava/lang/String;

    .line 119
    .line 120
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

    .line 121
    .line 122
    invoke-virtual {v2, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    const-string v2, "Content-Type"

    .line 127
    .line 128
    invoke-interface {v9, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    if-eqz v6, :cond_6

    .line 132
    .line 133
    iget-object v1, v0, Lr4/i0;->a:Lq4/e;

    .line 134
    .line 135
    invoke-virtual {v1}, Lq4/e;->u()Lb9/w;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    new-instance v2, Lr4/i0$n;

    .line 144
    .line 145
    invoke-direct {v2, p0, v6}, Lr4/i0$n;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 146
    .line 147
    .line 148
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    :cond_6
    const-string v1, "apikeyauth"

    .line 152
    .line 153
    const-string v2, "embyauth"

    .line 154
    .line 155
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v11

    .line 159
    iget-object v1, v0, Lr4/i0;->a:Lq4/e;

    .line 160
    .line 161
    const-string v3, "GET"

    .line 162
    .line 163
    const-string v2, "/Users/Query"

    .line 164
    .line 165
    const/4 v6, 0x0

    .line 166
    move-object v4, v7

    .line 167
    move-object v5, v8

    .line 168
    move-object v7, v9

    .line 169
    move-object v8, v10

    .line 170
    move-object v9, v11

    .line 171
    move-object/from16 v10, p7

    .line 172
    .line 173
    invoke-virtual/range {v1 .. v10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    return-object v1
.end method

.method public C0(Lt4/l0;)Lt4/h3;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr4/i0;->G0(Lt4/l0;)Lq4/g;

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
    check-cast p1, Lt4/h3;

    .line 10
    .line 11
    return-object p1
.end method

.method public final D(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p7}, Lr4/i0;->C(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public D0(Lt4/l0;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/l0;",
            "Lq4/a<",
            "Lt4/h3;",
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
    new-instance v0, Lr4/i0$i0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lr4/i0$i0;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$j0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lr4/i0$j0;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lr4/i0;->F0(Lt4/l0;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lr4/i0$k0;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lr4/i0$k0;-><init>(Lr4/i0;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v1, p1, v0, p2}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public E(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lq4/g;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Lt4/m2;",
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
    invoke-virtual/range {v0 .. v7}, Lr4/i0;->D(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance p2, Lr4/i0$o;

    .line 14
    .line 15
    invoke-direct {p2, p0}, Lr4/i0$o;-><init>(Lr4/i0;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget-object p3, p0, Lr4/i0;->a:Lq4/e;

    .line 23
    .line 24
    invoke-virtual {p3, p1, p2}, Lq4/e;->l(Lb9/e;Ljava/lang/reflect/Type;)Lq4/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public E0(Lt4/l0;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    move-result-object v2

    .line 29
    iget-object v5, p0, Lr4/i0;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v5, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    const-string v5, "Accept"

    .line 38
    .line 39
    invoke-interface {v6, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    :cond_0
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v1, "Content-Type"

    .line 53
    .line 54
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    if-eqz p2, :cond_1

    .line 58
    .line 59
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 60
    .line 61
    invoke-virtual {v0}, Lq4/e;->u()Lb9/w;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Lb9/w;->B()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v1, Lr4/i0$g0;

    .line 70
    .line 71
    invoke-direct {v1, p0, p2}, Lr4/i0$g0;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    :cond_1
    const/4 p2, 0x0

    .line 78
    new-array v8, p2, [Ljava/lang/String;

    .line 79
    .line 80
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 81
    .line 82
    const-string v2, "POST"

    .line 83
    .line 84
    const-string v1, "/Users/ForgotPassword/Pin"

    .line 85
    .line 86
    move-object v5, p1

    .line 87
    move-object v9, p3

    .line 88
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    return-object p1
.end method

.method public F(Lt4/d;)Lb9/e;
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
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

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
    new-array v1, v0, [Ljava/lang/String;

    .line 44
    .line 45
    iget-object v2, p0, Lr4/i0;->a:Lq4/e;

    .line 46
    .line 47
    invoke-virtual {v2, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const-string v2, "Content-Type"

    .line 52
    .line 53
    invoke-interface {v6, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    new-array v8, v0, [Ljava/lang/String;

    .line 57
    .line 58
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 59
    .line 60
    const-string v2, "POST"

    .line 61
    .line 62
    const/4 v9, 0x0

    .line 63
    const-string v1, "/emby/Users/authenticatebyname"

    .line 64
    .line 65
    move-object v5, p1

    .line 66
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    return-object p1
.end method

.method public final F0(Lt4/l0;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3}, Lr4/i0;->E0(Lt4/l0;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'body\' when calling postUsersForgotpasswordPin(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public G(Lt4/d;Ljava/lang/String;)Lt4/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/i0;->K(Lt4/d;Ljava/lang/String;)Lq4/g;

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
    check-cast p1, Lt4/e;

    .line 10
    .line 11
    return-object p1
.end method

.method public G0(Lt4/l0;)Lq4/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/l0;",
            ")",
            "Lq4/g<",
            "Lt4/h3;",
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
    invoke-virtual {p0, p1, v0, v0}, Lr4/i0;->F0(Lt4/l0;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance v0, Lr4/i0$h0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lr4/i0$h0;-><init>(Lr4/i0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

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

.method public H(Lt4/d;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/d;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Lt4/e;",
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
    new-instance v0, Lr4/i0$u;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/i0$u;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$w;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/i0$w;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/i0;->J(Lt4/d;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lr4/i0$x;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lr4/i0$x;-><init>(Lr4/i0;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public final H0(Lt4/k0;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3}, Lr4/i0;->B0(Lt4/k0;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'body\' when calling postUsersForgotpassword(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public I(Lt4/d;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    if-eqz p2, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 19
    .line 20
    invoke-virtual {v0, p2}, Lq4/e;->J(Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const-string v0, "X-Emby-Authorization"

    .line 25
    .line 26
    invoke-interface {v6, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    :cond_0
    new-instance v7, Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string p2, "application/json"

    .line 35
    .line 36
    const-string v0, "application/xml"

    .line 37
    .line 38
    filled-new-array {p2, v0}, [Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget-object v2, p0, Lr4/i0;->a:Lq4/e;

    .line 43
    .line 44
    invoke-virtual {v2, v1}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    const-string v2, "Accept"

    .line 51
    .line 52
    invoke-interface {v6, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    :cond_1
    filled-new-array {p2, v0}, [Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 60
    .line 61
    invoke-virtual {v0, p2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    const-string v0, "Content-Type"

    .line 66
    .line 67
    invoke-interface {v6, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    if-eqz p3, :cond_2

    .line 71
    .line 72
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

    .line 73
    .line 74
    invoke-virtual {p2}, Lq4/e;->u()Lb9/w;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p2}, Lb9/w;->B()Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    new-instance v0, Lr4/i0$s;

    .line 83
    .line 84
    invoke-direct {v0, p0, p3}, Lr4/i0$s;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    :cond_2
    const/4 p2, 0x0

    .line 91
    new-array v8, p2, [Ljava/lang/String;

    .line 92
    .line 93
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 94
    .line 95
    const-string v2, "POST"

    .line 96
    .line 97
    const-string v1, "/Users/AuthenticateByName"

    .line 98
    .line 99
    move-object v5, p1

    .line 100
    move-object v9, p4

    .line 101
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    return-object p1
.end method

.method public I0(Lt4/k0;)Lq4/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/k0;",
            ")",
            "Lq4/g<",
            "Lt4/g3;",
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
    invoke-virtual {p0, p1, v0, v0}, Lr4/i0;->H0(Lt4/k0;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance v0, Lr4/i0$b0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lr4/i0$b0;-><init>(Lr4/i0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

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

.method public final J(Lt4/d;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/i0;->I(Lt4/d;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'xEmbyAuthorization\' when calling postUsersAuthenticatebyname(Async)"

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
    const-string p2, "Missing the required parameter \'body\' when calling postUsersAuthenticatebyname(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public J0(Lt4/x;)Lt4/b3;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr4/i0;->N0(Lt4/x;)Lq4/g;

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
    check-cast p1, Lt4/b3;

    .line 10
    .line 11
    return-object p1
.end method

.method public K(Lt4/d;Ljava/lang/String;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/d;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Lt4/e;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/i0;->J(Lt4/d;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lr4/i0$t;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lr4/i0$t;-><init>(Lr4/i0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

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

.method public K0(Lt4/x;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/x;",
            "Lq4/a<",
            "Lt4/b3;",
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
    new-instance v0, Lr4/i0$o0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lr4/i0$o0;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$p0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lr4/i0$p0;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lr4/i0;->M0(Lt4/x;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lr4/i0$q0;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lr4/i0$q0;-><init>(Lr4/i0;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v1, p1, v0, p2}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public L(Lt4/b3;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/i0;->y0(Lt4/b3;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public L0(Lt4/x;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    move-result-object v2

    .line 29
    iget-object v5, p0, Lr4/i0;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v5, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    const-string v5, "Accept"

    .line 38
    .line 39
    invoke-interface {v6, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    :cond_0
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v1, "Content-Type"

    .line 53
    .line 54
    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    if-eqz p2, :cond_1

    .line 58
    .line 59
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 60
    .line 61
    invoke-virtual {v0}, Lq4/e;->u()Lb9/w;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Lb9/w;->B()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v1, Lr4/i0$l0;

    .line 70
    .line 71
    invoke-direct {v1, p0, p2}, Lr4/i0$l0;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    :cond_1
    const-string p2, "apikeyauth"

    .line 78
    .line 79
    const-string v0, "embyauth"

    .line 80
    .line 81
    filled-new-array {p2, v0}, [Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 86
    .line 87
    const-string v2, "POST"

    .line 88
    .line 89
    const-string v1, "/Users/New"

    .line 90
    .line 91
    move-object v5, p1

    .line 92
    move-object v9, p3

    .line 93
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    return-object p1
.end method

.method public M(Lt4/b3;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/b3;",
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
    new-instance v0, Lr4/i0$z;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/i0$z;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$A;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/i0$A;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/i0;->x0(Lt4/b3;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {p2, p1, p3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public final M0(Lt4/x;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3}, Lr4/i0;->L0(Lt4/x;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'body\' when calling postUsersNew(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public N(Lt4/c;Ljava/lang/String;)Lt4/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/i0;->R(Lt4/c;Ljava/lang/String;)Lq4/g;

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
    check-cast p1, Lt4/e;

    .line 10
    .line 11
    return-object p1
.end method

.method public N0(Lt4/x;)Lq4/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/x;",
            ")",
            "Lq4/g<",
            "Lt4/b3;",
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
    invoke-virtual {p0, p1, v0, v0}, Lr4/i0;->M0(Lt4/x;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance v0, Lr4/i0$m0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lr4/i0$m0;-><init>(Lr4/i0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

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

.method public O(Lt4/c;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/c;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Lt4/e;",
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
    new-instance v0, Lr4/i0$D;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/i0$D;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$E;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/i0$E;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/i0;->Q(Lt4/c;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Lr4/i0$F;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lr4/i0$F;-><init>(Lr4/i0;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2, p3}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public O0(Lq4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr4/i0;->a:Lq4/e;

    .line 2
    .line 3
    return-void
.end method

.method public P(Lt4/c;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 15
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
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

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
    const-string v3, "/Users/{Id}/Authenticate"

    .line 15
    .line 16
    const-string v4, "\\{Id\\}"

    .line 17
    .line 18
    invoke-virtual {v3, v4, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    new-instance v8, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v9, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v11, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v12, Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v2, "application/json"

    .line 43
    .line 44
    const-string v3, "application/xml"

    .line 45
    .line 46
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    iget-object v5, v0, Lr4/i0;->a:Lq4/e;

    .line 51
    .line 52
    invoke-virtual {v5, v4}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    if-eqz v4, :cond_0

    .line 57
    .line 58
    const-string v5, "Accept"

    .line 59
    .line 60
    invoke-interface {v11, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    :cond_0
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iget-object v3, v0, Lr4/i0;->a:Lq4/e;

    .line 68
    .line 69
    invoke-virtual {v3, v2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    const-string v3, "Content-Type"

    .line 74
    .line 75
    invoke-interface {v11, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    if-eqz v1, :cond_1

    .line 79
    .line 80
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

    .line 81
    .line 82
    invoke-virtual {v2}, Lq4/e;->u()Lb9/w;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Lb9/w;->B()Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    new-instance v3, Lr4/i0$B;

    .line 91
    .line 92
    invoke-direct {v3, p0, v1}, Lr4/i0$B;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    :cond_1
    const/4 v1, 0x0

    .line 99
    new-array v13, v1, [Ljava/lang/String;

    .line 100
    .line 101
    iget-object v5, v0, Lr4/i0;->a:Lq4/e;

    .line 102
    .line 103
    const-string v7, "POST"

    .line 104
    .line 105
    move-object/from16 v10, p1

    .line 106
    .line 107
    move-object/from16 v14, p4

    .line 108
    .line 109
    invoke-virtual/range {v5 .. v14}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    return-object v1
.end method

.method public final Q(Lt4/c;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/i0;->P(Lt4/c;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByIdAuthenticate(Async)"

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
    const-string p2, "Missing the required parameter \'body\' when calling postUsersByIdAuthenticate(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public R(Lt4/c;Ljava/lang/String;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/c;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Lt4/e;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/i0;->Q(Lt4/c;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lr4/i0$C;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lr4/i0$C;-><init>(Lr4/i0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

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

.method public S(Lt4/b3;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 15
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
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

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
    const-string v3, "/Users/{Id}"

    .line 15
    .line 16
    const-string v4, "\\{Id\\}"

    .line 17
    .line 18
    invoke-virtual {v3, v4, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    new-instance v8, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v9, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v11, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v12, Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 40
    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    new-array v2, v2, [Ljava/lang/String;

    .line 44
    .line 45
    iget-object v3, v0, Lr4/i0;->a:Lq4/e;

    .line 46
    .line 47
    invoke-virtual {v3, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    if-eqz v2, :cond_0

    .line 52
    .line 53
    const-string v3, "Accept"

    .line 54
    .line 55
    invoke-interface {v11, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    :cond_0
    const-string v2, "application/json"

    .line 59
    .line 60
    const-string v3, "application/xml"

    .line 61
    .line 62
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iget-object v3, v0, Lr4/i0;->a:Lq4/e;

    .line 67
    .line 68
    invoke-virtual {v3, v2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const-string v3, "Content-Type"

    .line 73
    .line 74
    invoke-interface {v11, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    if-eqz v1, :cond_1

    .line 78
    .line 79
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

    .line 80
    .line 81
    invoke-virtual {v2}, Lq4/e;->u()Lb9/w;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Lb9/w;->B()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    new-instance v3, Lr4/i0$y;

    .line 90
    .line 91
    invoke-direct {v3, p0, v1}, Lr4/i0$y;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    :cond_1
    const-string v1, "apikeyauth"

    .line 98
    .line 99
    const-string v2, "embyauth"

    .line 100
    .line 101
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v13

    .line 105
    iget-object v5, v0, Lr4/i0;->a:Lq4/e;

    .line 106
    .line 107
    const-string v7, "POST"

    .line 108
    .line 109
    move-object/from16 v10, p1

    .line 110
    .line 111
    move-object/from16 v14, p4

    .line 112
    .line 113
    invoke-virtual/range {v5 .. v14}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    return-object v1
.end method

.method public T(Lt4/u;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/i0;->X(Lt4/u;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public U(Lt4/u;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/u;",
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
    new-instance v0, Lr4/i0$I;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/i0$I;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$J;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/i0$J;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/i0;->W(Lt4/u;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {p2, p1, p3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public V(Lt4/u;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 15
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
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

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
    const-string v3, "/Users/{Id}/Configuration"

    .line 15
    .line 16
    const-string v4, "\\{Id\\}"

    .line 17
    .line 18
    invoke-virtual {v3, v4, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    new-instance v8, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v9, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v11, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v12, Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 40
    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    new-array v2, v2, [Ljava/lang/String;

    .line 44
    .line 45
    iget-object v3, v0, Lr4/i0;->a:Lq4/e;

    .line 46
    .line 47
    invoke-virtual {v3, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    if-eqz v2, :cond_0

    .line 52
    .line 53
    const-string v3, "Accept"

    .line 54
    .line 55
    invoke-interface {v11, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    :cond_0
    const-string v2, "application/json"

    .line 59
    .line 60
    const-string v3, "application/xml"

    .line 61
    .line 62
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iget-object v3, v0, Lr4/i0;->a:Lq4/e;

    .line 67
    .line 68
    invoke-virtual {v3, v2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const-string v3, "Content-Type"

    .line 73
    .line 74
    invoke-interface {v11, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    if-eqz v1, :cond_1

    .line 78
    .line 79
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

    .line 80
    .line 81
    invoke-virtual {v2}, Lq4/e;->u()Lb9/w;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Lb9/w;->B()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    new-instance v3, Lr4/i0$H;

    .line 90
    .line 91
    invoke-direct {v3, p0, v1}, Lr4/i0$H;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    :cond_1
    const-string v1, "apikeyauth"

    .line 98
    .line 99
    const-string v2, "embyauth"

    .line 100
    .line 101
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v13

    .line 105
    iget-object v5, v0, Lr4/i0;->a:Lq4/e;

    .line 106
    .line 107
    const-string v7, "POST"

    .line 108
    .line 109
    move-object/from16 v10, p1

    .line 110
    .line 111
    move-object/from16 v14, p4

    .line 112
    .line 113
    invoke-virtual/range {v5 .. v14}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    return-object v1
.end method

.method public final W(Lt4/u;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/i0;->V(Lt4/u;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByIdConfiguration(Async)"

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
    const-string p2, "Missing the required parameter \'body\' when calling postUsersByIdConfiguration(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public X(Lt4/u;Ljava/lang/String;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/u;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/i0;->W(Lt4/u;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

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

.method public Y(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr4/i0;->c0(Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public Z(Ljava/lang/String;Lq4/a;)Lb9/e;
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
    new-instance v0, Lr4/i0$L;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lr4/i0$L;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$M;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lr4/i0$M;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lr4/i0;->b0(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public a(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr4/i0;->j(Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public a0(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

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
    const-string v0, "/Users/{Id}/Delete"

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
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 58
    .line 59
    invoke-virtual {v0, p1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object p1, p0, Lr4/i0;->a:Lq4/e;

    .line 71
    .line 72
    invoke-virtual {p1}, Lq4/e;->u()Lb9/w;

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
    new-instance v0, Lr4/i0$K;

    .line 81
    .line 82
    invoke-direct {v0, p0, p2}, Lr4/i0$K;-><init>(Lr4/i0;Lq4/l$b;)V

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
    iget-object v2, p0, Lr4/i0;->a:Lq4/e;

    .line 97
    .line 98
    const-string v4, "POST"

    .line 99
    .line 100
    const/4 v7, 0x0

    .line 101
    move-object v11, p3

    .line 102
    invoke-virtual/range {v2 .. v11}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    return-object p1
.end method

.method public b(Ljava/lang/String;Lq4/a;)Lb9/e;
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
    new-instance v0, Lr4/i0$v;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lr4/i0$v;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$G;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lr4/i0$G;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lr4/i0;->i(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public final b0(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3}, Lr4/i0;->a0(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByIdDelete(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public c(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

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
    const-string v0, "/Users/{Id}"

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
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 58
    .line 59
    invoke-virtual {v0, p1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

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
    iget-object p1, p0, Lr4/i0;->a:Lq4/e;

    .line 71
    .line 72
    invoke-virtual {p1}, Lq4/e;->u()Lb9/w;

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
    new-instance v0, Lr4/i0$k;

    .line 81
    .line 82
    invoke-direct {v0, p0, p2}, Lr4/i0$k;-><init>(Lr4/i0;Lq4/l$b;)V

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
    iget-object v2, p0, Lr4/i0;->a:Lq4/e;

    .line 97
    .line 98
    const-string v4, "DELETE"

    .line 99
    .line 100
    const/4 v7, 0x0

    .line 101
    move-object v11, p3

    .line 102
    invoke-virtual/range {v2 .. v11}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    return-object p1
.end method

.method public c0(Ljava/lang/String;)Lq4/g;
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
    invoke-virtual {p0, p1, v0, v0}, Lr4/i0;->b0(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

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

.method public d(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/i0;->h(Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public d0(Lt4/W2;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/i0;->h0(Lt4/W2;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e(Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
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
    new-instance v0, Lr4/i0$c0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/i0$c0;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$n0;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/i0$n0;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/i0;->g(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {p2, p1, p3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public e0(Lt4/W2;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/W2;",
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
    new-instance v0, Lr4/i0$O;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/i0$O;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$P;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/i0$P;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/i0;->g0(Lt4/W2;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {p2, p1, p3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public f(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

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
    const-string v0, "/Users/{Id}/TrackSelections/{TrackType}"

    .line 12
    .line 13
    const-string v1, "\\{Id\\}"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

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
    const-string v0, "\\{TrackType\\}"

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
    const/4 p1, 0x0

    .line 56
    new-array p2, p1, [Ljava/lang/String;

    .line 57
    .line 58
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 59
    .line 60
    invoke-virtual {v0, p2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    if-eqz p2, :cond_0

    .line 65
    .line 66
    const-string v0, "Accept"

    .line 67
    .line 68
    invoke-interface {v7, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    :cond_0
    new-array p2, p1, [Ljava/lang/String;

    .line 72
    .line 73
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 74
    .line 75
    invoke-virtual {v0, p2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    const-string v0, "Content-Type"

    .line 80
    .line 81
    invoke-interface {v7, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    if-eqz p3, :cond_1

    .line 85
    .line 86
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

    .line 87
    .line 88
    invoke-virtual {p2}, Lq4/e;->u()Lb9/w;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p2}, Lb9/w;->B()Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    new-instance v0, Lr4/i0$R;

    .line 97
    .line 98
    invoke-direct {v0, p0, p3}, Lr4/i0$R;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 99
    .line 100
    .line 101
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    :cond_1
    new-array v9, p1, [Ljava/lang/String;

    .line 105
    .line 106
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

    .line 107
    .line 108
    const-string v3, "DELETE"

    .line 109
    .line 110
    const/4 v6, 0x0

    .line 111
    move-object v10, p4

    .line 112
    invoke-virtual/range {v1 .. v10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1
.end method

.method public f0(Lt4/W2;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 15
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
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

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
    const-string v3, "/Users/{Id}/EasyPassword"

    .line 15
    .line 16
    const-string v4, "\\{Id\\}"

    .line 17
    .line 18
    invoke-virtual {v3, v4, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    new-instance v8, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v9, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v11, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v12, Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 40
    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    new-array v2, v2, [Ljava/lang/String;

    .line 44
    .line 45
    iget-object v3, v0, Lr4/i0;->a:Lq4/e;

    .line 46
    .line 47
    invoke-virtual {v3, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    if-eqz v2, :cond_0

    .line 52
    .line 53
    const-string v3, "Accept"

    .line 54
    .line 55
    invoke-interface {v11, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    :cond_0
    const-string v2, "application/json"

    .line 59
    .line 60
    const-string v3, "application/xml"

    .line 61
    .line 62
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iget-object v3, v0, Lr4/i0;->a:Lq4/e;

    .line 67
    .line 68
    invoke-virtual {v3, v2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const-string v3, "Content-Type"

    .line 73
    .line 74
    invoke-interface {v11, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    if-eqz v1, :cond_1

    .line 78
    .line 79
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

    .line 80
    .line 81
    invoke-virtual {v2}, Lq4/e;->u()Lb9/w;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Lb9/w;->B()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    new-instance v3, Lr4/i0$N;

    .line 90
    .line 91
    invoke-direct {v3, p0, v1}, Lr4/i0$N;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    :cond_1
    const-string v1, "apikeyauth"

    .line 98
    .line 99
    const-string v2, "embyauth"

    .line 100
    .line 101
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v13

    .line 105
    iget-object v5, v0, Lr4/i0;->a:Lq4/e;

    .line 106
    .line 107
    const-string v7, "POST"

    .line 108
    .line 109
    move-object/from16 v10, p1

    .line 110
    .line 111
    move-object/from16 v14, p4

    .line 112
    .line 113
    invoke-virtual/range {v5 .. v14}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    return-object v1
.end method

.method public final g(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/i0;->f(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'trackType\' when calling deleteUsersByIdTrackselectionsByTracktype(Async)"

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
    const-string p2, "Missing the required parameter \'id\' when calling deleteUsersByIdTrackselectionsByTracktype(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public final g0(Lt4/W2;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/i0;->f0(Lt4/W2;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByIdEasypassword(Async)"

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
    const-string p2, "Missing the required parameter \'body\' when calling postUsersByIdEasypassword(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public h(Ljava/lang/String;Ljava/lang/String;)Lq4/g;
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/i0;->g(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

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

.method public h0(Lt4/W2;Ljava/lang/String;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/W2;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/i0;->g0(Lt4/W2;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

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

.method public final i(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3}, Lr4/i0;->c(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling deleteUsersById(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public i0(Lt4/X2;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/i0;->m0(Lt4/X2;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public j(Ljava/lang/String;)Lq4/g;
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
    invoke-virtual {p0, p1, v0, v0}, Lr4/i0;->i(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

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

.method public j0(Lt4/X2;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/X2;",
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
    new-instance v0, Lr4/i0$S;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/i0$S;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$T;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/i0$T;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/i0;->l0(Lt4/X2;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {p2, p1, p3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public k()Lq4/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public k0(Lt4/X2;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 15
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
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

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
    const-string v3, "/Users/{Id}/Password"

    .line 15
    .line 16
    const-string v4, "\\{Id\\}"

    .line 17
    .line 18
    invoke-virtual {v3, v4, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    new-instance v8, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v9, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v11, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v12, Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 40
    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    new-array v2, v2, [Ljava/lang/String;

    .line 44
    .line 45
    iget-object v3, v0, Lr4/i0;->a:Lq4/e;

    .line 46
    .line 47
    invoke-virtual {v3, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    if-eqz v2, :cond_0

    .line 52
    .line 53
    const-string v3, "Accept"

    .line 54
    .line 55
    invoke-interface {v11, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    :cond_0
    const-string v2, "application/json"

    .line 59
    .line 60
    const-string v3, "application/xml"

    .line 61
    .line 62
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iget-object v3, v0, Lr4/i0;->a:Lq4/e;

    .line 67
    .line 68
    invoke-virtual {v3, v2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const-string v3, "Content-Type"

    .line 73
    .line 74
    invoke-interface {v11, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    if-eqz v1, :cond_1

    .line 78
    .line 79
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

    .line 80
    .line 81
    invoke-virtual {v2}, Lq4/e;->u()Lb9/w;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Lb9/w;->B()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    new-instance v3, Lr4/i0$Q;

    .line 90
    .line 91
    invoke-direct {v3, p0, v1}, Lr4/i0$Q;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    :cond_1
    const-string v1, "apikeyauth"

    .line 98
    .line 99
    const-string v2, "embyauth"

    .line 100
    .line 101
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v13

    .line 105
    iget-object v5, v0, Lr4/i0;->a:Lq4/e;

    .line 106
    .line 107
    const-string v7, "POST"

    .line 108
    .line 109
    move-object/from16 v10, p1

    .line 110
    .line 111
    move-object/from16 v14, p4

    .line 112
    .line 113
    invoke-virtual/range {v5 .. v14}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    return-object v1
.end method

.method public l(Ljava/lang/String;)Lt4/b3;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr4/i0;->p(Ljava/lang/String;)Lq4/g;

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
    check-cast p1, Lt4/b3;

    .line 10
    .line 11
    return-object p1
.end method

.method public final l0(Lt4/X2;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/i0;->k0(Lt4/X2;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByIdPassword(Async)"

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
    const-string p2, "Missing the required parameter \'body\' when calling postUsersByIdPassword(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public m(Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Lt4/b3;",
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
    new-instance v0, Lr4/i0$t0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lr4/i0$t0;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$a;

    .line 9
    .line 10
    invoke-direct {v1, p0, p2}, Lr4/i0$a;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, v0, v1}, Lr4/i0;->o(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lr4/i0$b;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lr4/i0$b;-><init>(Lr4/i0;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v1, p1, v0, p2}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public m0(Lt4/X2;Ljava/lang/String;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/X2;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/i0;->l0(Lt4/X2;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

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

.method public n(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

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
    const-string v0, "/Users/{Id}"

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
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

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
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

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
    iget-object p1, p0, Lr4/i0;->a:Lq4/e;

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
    new-instance v0, Lr4/i0$r0;

    .line 87
    .line 88
    invoke-direct {v0, p0, p2}, Lr4/i0$r0;-><init>(Lr4/i0;Lq4/l$b;)V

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
    iget-object v2, p0, Lr4/i0;->a:Lq4/e;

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

.method public n0(Lt4/j3;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/i0;->r0(Lt4/j3;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final o(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3}, Lr4/i0;->n(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling getUsersById(Async)"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public o0(Lt4/j3;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/j3;",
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
    new-instance v0, Lr4/i0$V;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/i0$V;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$W;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/i0$W;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/i0;->q0(Lt4/j3;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {p2, p1, p3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public p(Ljava/lang/String;)Lq4/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Lt4/b3;",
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
    invoke-virtual {p0, p1, v0, v0}, Lr4/i0;->o(Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance v0, Lr4/i0$s0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lr4/i0$s0;-><init>(Lr4/i0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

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

.method public p0(Lt4/j3;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 15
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
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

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
    const-string v3, "/Users/{Id}/Policy"

    .line 15
    .line 16
    const-string v4, "\\{Id\\}"

    .line 17
    .line 18
    invoke-virtual {v3, v4, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    new-instance v8, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v9, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v11, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v12, Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 40
    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    new-array v2, v2, [Ljava/lang/String;

    .line 44
    .line 45
    iget-object v3, v0, Lr4/i0;->a:Lq4/e;

    .line 46
    .line 47
    invoke-virtual {v3, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    if-eqz v2, :cond_0

    .line 52
    .line 53
    const-string v3, "Accept"

    .line 54
    .line 55
    invoke-interface {v11, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    :cond_0
    const-string v2, "application/json"

    .line 59
    .line 60
    const-string v3, "application/xml"

    .line 61
    .line 62
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iget-object v3, v0, Lr4/i0;->a:Lq4/e;

    .line 67
    .line 68
    invoke-virtual {v3, v2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const-string v3, "Content-Type"

    .line 73
    .line 74
    invoke-interface {v11, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    if-eqz v1, :cond_1

    .line 78
    .line 79
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

    .line 80
    .line 81
    invoke-virtual {v2}, Lq4/e;->u()Lb9/w;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Lb9/w;->B()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    new-instance v3, Lr4/i0$U;

    .line 90
    .line 91
    invoke-direct {v3, p0, v1}, Lr4/i0$U;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    :cond_1
    const-string v1, "apikeyauth"

    .line 98
    .line 99
    const-string v2, "embyauth"

    .line 100
    .line 101
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v13

    .line 105
    iget-object v5, v0, Lr4/i0;->a:Lq4/e;

    .line 106
    .line 107
    const-string v7, "POST"

    .line 108
    .line 109
    move-object/from16 v10, p1

    .line 110
    .line 111
    move-object/from16 v14, p4

    .line 112
    .line 113
    invoke-virtual/range {v5 .. v14}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    return-object v1
.end method

.method public q(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ")",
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
    invoke-virtual/range {p0 .. p5}, Lr4/i0;->u(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lq4/g;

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

.method public final q0(Lt4/j3;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/i0;->p0(Lt4/j3;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByIdPolicy(Async)"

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
    const-string p2, "Missing the required parameter \'body\' when calling postUsersByIdPolicy(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public r(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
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
    if-eqz p6, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/i0$e;

    .line 4
    .line 5
    invoke-direct {v0, p0, p6}, Lr4/i0$e;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$f;

    .line 9
    .line 10
    invoke-direct {v1, p0, p6}, Lr4/i0$f;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual/range {v1 .. v8}, Lr4/i0;->t(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-instance p2, Lr4/i0$g;

    .line 30
    .line 31
    invoke-direct {p2, p0}, Lr4/i0$g;-><init>(Lr4/i0;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    iget-object p3, p0, Lr4/i0;->a:Lq4/e;

    .line 39
    .line 40
    invoke-virtual {p3, p1, p2, p6}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 41
    .line 42
    .line 43
    return-object p1
.end method

.method public r0(Lt4/j3;Ljava/lang/String;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/j3;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/i0;->q0(Lt4/j3;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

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

.method public s(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v9, v0, Lr4/i0;->a:Lq4/e;

    .line 24
    .line 25
    const-string v10, "IsHidden"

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
    iget-object v1, v0, Lr4/i0;->a:Lq4/e;

    .line 37
    .line 38
    const-string v9, "IsDisabled"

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
    iget-object v1, v0, Lr4/i0;->a:Lq4/e;

    .line 50
    .line 51
    const-string v2, "StartIndex"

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
    iget-object v1, v0, Lr4/i0;->a:Lq4/e;

    .line 63
    .line 64
    const-string v2, "Limit"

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
    iget-object v1, v0, Lr4/i0;->a:Lq4/e;

    .line 76
    .line 77
    const-string v2, "NameStartsWithOrGreater"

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
    const-string v1, "application/json"

    .line 97
    .line 98
    const-string v2, "application/xml"

    .line 99
    .line 100
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

    .line 105
    .line 106
    invoke-virtual {v2, v1}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    if-eqz v1, :cond_5

    .line 111
    .line 112
    const-string v2, "Accept"

    .line 113
    .line 114
    invoke-interface {v9, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    :cond_5
    const/4 v1, 0x0

    .line 118
    new-array v1, v1, [Ljava/lang/String;

    .line 119
    .line 120
    iget-object v2, v0, Lr4/i0;->a:Lq4/e;

    .line 121
    .line 122
    invoke-virtual {v2, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    const-string v2, "Content-Type"

    .line 127
    .line 128
    invoke-interface {v9, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    if-eqz v6, :cond_6

    .line 132
    .line 133
    iget-object v1, v0, Lr4/i0;->a:Lq4/e;

    .line 134
    .line 135
    invoke-virtual {v1}, Lq4/e;->u()Lb9/w;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    new-instance v2, Lr4/i0$c;

    .line 144
    .line 145
    invoke-direct {v2, p0, v6}, Lr4/i0$c;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 146
    .line 147
    .line 148
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    :cond_6
    const-string v1, "apikeyauth"

    .line 152
    .line 153
    const-string v2, "embyauth"

    .line 154
    .line 155
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v11

    .line 159
    iget-object v1, v0, Lr4/i0;->a:Lq4/e;

    .line 160
    .line 161
    const-string v3, "GET"

    .line 162
    .line 163
    const-string v2, "/Users/Prefixes"

    .line 164
    .line 165
    const/4 v6, 0x0

    .line 166
    move-object v4, v7

    .line 167
    move-object v5, v8

    .line 168
    move-object v7, v9

    .line 169
    move-object v8, v10

    .line 170
    move-object v9, v11

    .line 171
    move-object/from16 v10, p7

    .line 172
    .line 173
    invoke-virtual/range {v1 .. v10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    return-object v1
.end method

.method public s0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/i0;->w0(Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final t(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p7}, Lr4/i0;->s(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public t0(Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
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
    new-instance v0, Lr4/i0$Y;

    .line 4
    .line 5
    invoke-direct {v0, p0, p3}, Lr4/i0$Y;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$Z;

    .line 9
    .line 10
    invoke-direct {v1, p0, p3}, Lr4/i0$Z;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, p1, p2, v0, v1}, Lr4/i0;->v0(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

    .line 21
    .line 22
    invoke-virtual {p2, p1, p3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public u(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lq4/g;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ")",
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
    invoke-virtual/range {v0 .. v7}, Lr4/i0;->t(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance p2, Lr4/i0$d;

    .line 14
    .line 15
    invoke-direct {p2, p0}, Lr4/i0$d;-><init>(Lr4/i0;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget-object p3, p0, Lr4/i0;->a:Lq4/e;

    .line 23
    .line 24
    invoke-virtual {p3, p1, p2}, Lq4/e;->l(Lb9/e;Ljava/lang/reflect/Type;)Lq4/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public u0(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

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
    const-string v0, "/Users/{Id}/TrackSelections/{TrackType}/Delete"

    .line 12
    .line 13
    const-string v1, "\\{Id\\}"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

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
    const-string v0, "\\{TrackType\\}"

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
    const/4 p1, 0x0

    .line 56
    new-array p2, p1, [Ljava/lang/String;

    .line 57
    .line 58
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 59
    .line 60
    invoke-virtual {v0, p2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    if-eqz p2, :cond_0

    .line 65
    .line 66
    const-string v0, "Accept"

    .line 67
    .line 68
    invoke-interface {v7, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    :cond_0
    new-array p2, p1, [Ljava/lang/String;

    .line 72
    .line 73
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 74
    .line 75
    invoke-virtual {v0, p2}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    const-string v0, "Content-Type"

    .line 80
    .line 81
    invoke-interface {v7, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    if-eqz p3, :cond_1

    .line 85
    .line 86
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

    .line 87
    .line 88
    invoke-virtual {p2}, Lq4/e;->u()Lb9/w;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p2}, Lb9/w;->B()Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    new-instance v0, Lr4/i0$X;

    .line 97
    .line 98
    invoke-direct {v0, p0, p3}, Lr4/i0$X;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 99
    .line 100
    .line 101
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    :cond_1
    new-array v9, p1, [Ljava/lang/String;

    .line 105
    .line 106
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

    .line 107
    .line 108
    const-string v3, "POST"

    .line 109
    .line 110
    const/4 v6, 0x0

    .line 111
    move-object v10, p4

    .line 112
    invoke-virtual/range {v1 .. v10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1
.end method

.method public v()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lt4/b3;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lr4/i0;->z()Lq4/g;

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

.method public final v0(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/i0;->u0(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'trackType\' when calling postUsersByIdTrackselectionsByTracktypeDelete(Async)"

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
    const-string p2, "Missing the required parameter \'id\' when calling postUsersByIdTrackselectionsByTracktypeDelete(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public w(Lq4/a;)Lb9/e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq4/a<",
            "Ljava/util/List<",
            "Lt4/b3;",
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
    new-instance v0, Lr4/i0$j;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lr4/i0$j;-><init>(Lr4/i0;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/i0$l;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lr4/i0$l;-><init>(Lr4/i0;Lq4/a;)V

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
    invoke-virtual {p0, v0, v1}, Lr4/i0;->y(Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lr4/i0$m;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lr4/i0$m;-><init>(Lr4/i0;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lr4/i0;->a:Lq4/e;

    .line 30
    .line 31
    invoke-virtual {v2, v0, v1, p1}, Lq4/e;->m(Lb9/e;Ljava/lang/reflect/Type;Lq4/a;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public w0(Ljava/lang/String;Ljava/lang/String;)Lq4/g;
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/i0;->v0(Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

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

.method public x(Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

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
    new-array v1, v0, [Ljava/lang/String;

    .line 44
    .line 45
    iget-object v2, p0, Lr4/i0;->a:Lq4/e;

    .line 46
    .line 47
    invoke-virtual {v2, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const-string v2, "Content-Type"

    .line 52
    .line 53
    invoke-interface {v6, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iget-object v1, p0, Lr4/i0;->a:Lq4/e;

    .line 59
    .line 60
    invoke-virtual {v1}, Lq4/e;->u()Lb9/w;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    new-instance v2, Lr4/i0$h;

    .line 69
    .line 70
    invoke-direct {v2, p0, p1}, Lr4/i0$h;-><init>(Lr4/i0;Lq4/l$b;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :cond_1
    new-array v8, v0, [Ljava/lang/String;

    .line 77
    .line 78
    iget-object v0, p0, Lr4/i0;->a:Lq4/e;

    .line 79
    .line 80
    const-string v2, "GET"

    .line 81
    .line 82
    const-string v1, "/Users/Public"

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    move-object v9, p2

    .line 86
    invoke-virtual/range {v0 .. v9}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    return-object p1
.end method

.method public final x0(Lt4/b3;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/i0;->S(Lt4/b3;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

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
    const-string p2, "Missing the required parameter \'id\' when calling postUsersById(Async)"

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
    const-string p2, "Missing the required parameter \'body\' when calling postUsersById(Async)"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public final y(Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lr4/i0;->x(Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public y0(Lt4/b3;Ljava/lang/String;)Lq4/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/b3;",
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
    invoke-virtual {p0, p1, p2, v0, v0}, Lr4/i0;->x0(Lt4/b3;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p2, p0, Lr4/i0;->a:Lq4/e;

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

.method public z()Lq4/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lq4/g<",
            "Ljava/util/List<",
            "Lt4/b3;",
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
    invoke-virtual {p0, v0, v0}, Lr4/i0;->y(Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lr4/i0$i;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lr4/i0$i;-><init>(Lr4/i0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lr4/i0;->a:Lq4/e;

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

.method public z0(Lt4/k0;)Lt4/g3;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr4/i0;->I0(Lt4/k0;)Lq4/g;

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
    check-cast p1, Lt4/g3;

    .line 10
    .line 11
    return-object p1
.end method
