.class public final LWi/m;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final b:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "LXi/a$a;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "LXi/a$a;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Lcj/e;

.field public static final e:Lcj/e;


# instance fields
.field public a:Lqj/l;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, LXi/a$a;->CLASS:LXi/a$a;

    .line 2
    .line 3
    invoke-static {v0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LWi/m;->b:Ljava/util/Set;

    .line 8
    .line 9
    sget-object v0, LXi/a$a;->FILE_FACADE:LXi/a$a;

    .line 10
    .line 11
    sget-object v1, LXi/a$a;->MULTIFILE_CLASS_PART:LXi/a$a;

    .line 12
    .line 13
    filled-new-array {v0, v1}, [LXi/a$a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LWi/m;->c:Ljava/util/Set;

    .line 22
    .line 23
    new-instance v0, Lcj/e;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    const/4 v2, 0x2

    .line 27
    filled-new-array {v1, v1, v2}, [I

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-direct {v0, v2, v3}, Lcj/e;-><init>([IZ)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Lcj/e;

    .line 36
    .line 37
    const/16 v2, 0xb

    .line 38
    .line 39
    filled-new-array {v1, v1, v2}, [I

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-direct {v0, v2, v3}, Lcj/e;-><init>([IZ)V

    .line 44
    .line 45
    .line 46
    sput-object v0, LWi/m;->d:Lcj/e;

    .line 47
    .line 48
    new-instance v0, Lcj/e;

    .line 49
    .line 50
    const/16 v2, 0xd

    .line 51
    .line 52
    filled-new-array {v1, v1, v2}, [I

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-direct {v0, v1, v3}, Lcj/e;-><init>([IZ)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LWi/m;->e:Lcj/e;

    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final a(LEi/I;LWi/u;)Lsj/t;
    .locals 11

    .line 1
    const-string v1, "Could not read data from "

    .line 2
    .line 3
    const-string v0, "descriptor"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "kotlinClass"

    .line 9
    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p2}, LWi/u;->b()LXi/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v2, v0, LXi/a;->c:[Ljava/lang/String;

    .line 18
    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    iget-object v2, v0, LXi/a;->d:[Ljava/lang/String;

    .line 22
    .line 23
    :cond_0
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    iget-object v0, v0, LXi/a;->a:LXi/a$a;

    .line 27
    .line 28
    sget-object v4, LWi/m;->c:Ljava/util/Set;

    .line 29
    .line 30
    invoke-interface {v4, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-object v2, v3

    .line 38
    :goto_0
    if-nez v2, :cond_2

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_2
    invoke-interface {p2}, LWi/u;->b()LXi/a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget-object v0, v0, LXi/a;->e:[Ljava/lang/String;

    .line 46
    .line 47
    if-nez v0, :cond_3

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_3
    :try_start_0
    invoke-static {v2, v0}, Lcj/h;->h([Ljava/lang/String;[Ljava/lang/String;)Lkotlin/Pair;

    .line 51
    .line 52
    .line 53
    move-result-object v0
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    goto :goto_2

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    goto :goto_1

    .line 57
    :catch_0
    move-exception v0

    .line 58
    :try_start_1
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    new-instance v4, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p2}, LWi/u;->getLocation()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-direct {v2, v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    :goto_1
    invoke-virtual {p0}, LWi/m;->c()Lqj/l;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    iget-object v1, v1, Lqj/l;->c:Lqj/m;

    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    invoke-interface {p2}, LWi/u;->b()LXi/a;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    iget-object v1, v1, LXi/a;->b:Lcj/e;

    .line 94
    .line 95
    invoke-virtual {p0}, LWi/m;->c()Lqj/l;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    iget-object v2, v2, Lqj/l;->c:Lqj/m;

    .line 100
    .line 101
    invoke-static {v2}, LBf/d;->d(Lqj/m;)Lcj/e;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {v1, v2}, Lcj/e;->b(Lcj/e;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-nez v1, :cond_5

    .line 110
    .line 111
    move-object v0, v3

    .line 112
    :goto_2
    if-nez v0, :cond_4

    .line 113
    .line 114
    :goto_3
    return-object v3

    .line 115
    :cond_4
    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    move-object v5, v1

    .line 120
    check-cast v5, Lcj/f;

    .line 121
    .line 122
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    move-object v4, v0

    .line 127
    check-cast v4, LYi/k;

    .line 128
    .line 129
    new-instance v7, LWi/p;

    .line 130
    .line 131
    invoke-virtual {p0, p2}, LWi/m;->d(LWi/u;)Lqj/t;

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0, p2}, LWi/m;->e(LWi/u;)Z

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, p2}, LWi/m;->b(LWi/u;)Lsj/n;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-direct {v7, p2, v4, v5, v0}, LWi/p;-><init>(LWi/u;LYi/k;Lcj/f;Lsj/n;)V

    .line 142
    .line 143
    .line 144
    new-instance v2, Lsj/t;

    .line 145
    .line 146
    invoke-interface {p2}, LWi/u;->b()LXi/a;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    iget-object v6, p2, LXi/a;->b:Lcj/e;

    .line 151
    .line 152
    invoke-virtual {p0}, LWi/m;->c()Lqj/l;

    .line 153
    .line 154
    .line 155
    move-result-object v8

    .line 156
    new-instance p0, Ljava/lang/StringBuilder;

    .line 157
    .line 158
    const-string p2, "scope for "

    .line 159
    .line 160
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string p2, " in "

    .line 167
    .line 168
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v9

    .line 178
    sget-object v10, LWi/l;->a:LWi/l;

    .line 179
    .line 180
    move-object v3, p1

    .line 181
    invoke-direct/range {v2 .. v10}, Lsj/t;-><init>(LEi/I;LYi/k;Laj/c;Laj/a;LWi/p;Lqj/l;Ljava/lang/String;Loi/a;)V

    .line 182
    .line 183
    .line 184
    return-object v2

    .line 185
    :cond_5
    throw v0
.end method

.method public final b(LWi/u;)Lsj/n;
    .locals 0

    .line 1
    invoke-virtual {p0}, LWi/m;->c()Lqj/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lqj/l;->c:Lqj/m;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, LWi/u;->b()LXi/a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iget p0, p0, LXi/a;->g:I

    .line 15
    .line 16
    and-int/lit8 p1, p0, 0x10

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    and-int/lit8 p0, p0, 0x20

    .line 21
    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object p0, Lsj/n;->UNSTABLE:Lsj/n;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    :goto_0
    sget-object p0, Lsj/n;->STABLE:Lsj/n;

    .line 29
    .line 30
    return-object p0
.end method

.method public final c()Lqj/l;
    .locals 0

    .line 1
    iget-object p0, p0, LWi/m;->a:Lqj/l;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "components"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final d(LWi/u;)Lqj/t;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWi/u;",
            ")",
            "Lqj/t<",
            "Lcj/e;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LWi/m;->c()Lqj/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lqj/l;->c:Lqj/m;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, LWi/u;->b()LXi/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v0, v0, LXi/a;->b:Lcj/e;

    .line 15
    .line 16
    invoke-virtual {p0}, LWi/m;->c()Lqj/l;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object v1, v1, Lqj/l;->c:Lqj/m;

    .line 21
    .line 22
    invoke-static {v1}, LBf/d;->d(Lqj/m;)Lcj/e;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lcj/e;->b(Lcj/e;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const/4 p0, 0x0

    .line 33
    return-object p0

    .line 34
    :cond_0
    new-instance v0, Lqj/t;

    .line 35
    .line 36
    invoke-interface {p1}, LWi/u;->b()LXi/a;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iget-object v1, v1, LXi/a;->b:Lcj/e;

    .line 41
    .line 42
    sget-object v2, Lcj/e;->g:Lcj/e;

    .line 43
    .line 44
    invoke-virtual {p0}, LWi/m;->c()Lqj/l;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    iget-object v3, v3, Lqj/l;->c:Lqj/m;

    .line 49
    .line 50
    invoke-static {v3}, LBf/d;->d(Lqj/m;)Lcj/e;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {p0}, LWi/m;->c()Lqj/l;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    iget-object p0, p0, Lqj/l;->c:Lqj/m;

    .line 59
    .line 60
    invoke-static {p0}, LBf/d;->d(Lqj/m;)Lcj/e;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-interface {p1}, LWi/u;->b()LXi/a;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    iget-object v4, v4, LXi/a;->b:Lcj/e;

    .line 69
    .line 70
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    iget-boolean v4, v4, Lcj/e;->f:Z

    .line 74
    .line 75
    if-eqz v4, :cond_1

    .line 76
    .line 77
    move-object v4, v2

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    sget-object v4, Lcj/e;->h:Lcj/e;

    .line 80
    .line 81
    :goto_0
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    iget v5, p0, Laj/a;->b:I

    .line 85
    .line 86
    iget v6, v4, Laj/a;->b:I

    .line 87
    .line 88
    if-le v6, v5, :cond_2

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    if-ge v6, v5, :cond_3

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    iget v5, v4, Laj/a;->c:I

    .line 95
    .line 96
    iget v6, p0, Laj/a;->c:I

    .line 97
    .line 98
    if-le v5, v6, :cond_4

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    :goto_1
    move-object v4, p0

    .line 102
    :goto_2
    invoke-interface {p1}, LWi/u;->getLocation()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-interface {p1}, LWi/u;->e()Ldj/b;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    invoke-direct/range {v0 .. v6}, Lqj/t;-><init>(Lcj/e;Lcj/e;Lcj/e;Lcj/e;Ljava/lang/String;Ldj/b;)V

    .line 111
    .line 112
    .line 113
    return-object v0
.end method

.method public final e(LWi/u;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LWi/m;->c()Lqj/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lqj/l;->c:Lqj/m;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LWi/m;->c()Lqj/l;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iget-object p0, p0, Lqj/l;->c:Lqj/m;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-interface {p1}, LWi/u;->b()LXi/a;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iget p0, p0, LXi/a;->g:I

    .line 24
    .line 25
    and-int/lit8 p0, p0, 0x2

    .line 26
    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, LWi/u;->b()LXi/a;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    iget-object p0, p0, LXi/a;->b:Lcj/e;

    .line 34
    .line 35
    sget-object p1, LWi/m;->d:Lcj/e;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Laj/a;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_0

    .line 42
    .line 43
    const/4 p0, 0x1

    .line 44
    return p0

    .line 45
    :cond_0
    const/4 p0, 0x0

    .line 46
    return p0
.end method

.method public final f(LWi/u;)Lqj/h;
    .locals 5

    .line 1
    const-string v0, "Could not read data from "

    .line 2
    .line 3
    invoke-interface {p1}, LWi/u;->b()LXi/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, v1, LXi/a;->c:[Ljava/lang/String;

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    iget-object v2, v1, LXi/a;->d:[Ljava/lang/String;

    .line 12
    .line 13
    :cond_0
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    iget-object v1, v1, LXi/a;->a:LXi/a$a;

    .line 17
    .line 18
    sget-object v4, LWi/m;->b:Ljava/util/Set;

    .line 19
    .line 20
    invoke-interface {v4, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move-object v2, v3

    .line 28
    :goto_0
    if-nez v2, :cond_2

    .line 29
    .line 30
    goto :goto_3

    .line 31
    :cond_2
    invoke-interface {p1}, LWi/u;->b()LXi/a;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget-object v1, v1, LXi/a;->e:[Ljava/lang/String;

    .line 36
    .line 37
    if-nez v1, :cond_3

    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_3
    :try_start_0
    invoke-static {v2, v1}, Lcj/h;->f([Ljava/lang/String;[Ljava/lang/String;)Lkotlin/Pair;

    .line 41
    .line 42
    .line 43
    move-result-object v0
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    goto :goto_2

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    goto :goto_1

    .line 47
    :catch_0
    move-exception v1

    .line 48
    :try_start_1
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    new-instance v4, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {p1}, LWi/u;->getLocation()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-direct {v2, v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    :goto_1
    invoke-virtual {p0}, LWi/m;->c()Lqj/l;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iget-object v1, v1, Lqj/l;->c:Lqj/m;

    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    invoke-interface {p1}, LWi/u;->b()LXi/a;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    iget-object v1, v1, LXi/a;->b:Lcj/e;

    .line 84
    .line 85
    invoke-virtual {p0}, LWi/m;->c()Lqj/l;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    iget-object v2, v2, Lqj/l;->c:Lqj/m;

    .line 90
    .line 91
    invoke-static {v2}, LBf/d;->d(Lqj/m;)Lcj/e;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v1, v2}, Lcj/e;->b(Lcj/e;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-nez v1, :cond_5

    .line 100
    .line 101
    move-object v0, v3

    .line 102
    :goto_2
    if-nez v0, :cond_4

    .line 103
    .line 104
    :goto_3
    return-object v3

    .line 105
    :cond_4
    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v1, Lcj/f;

    .line 110
    .line 111
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    check-cast v0, LYi/b;

    .line 116
    .line 117
    new-instance v2, LWi/w;

    .line 118
    .line 119
    invoke-virtual {p0, p1}, LWi/m;->d(LWi/u;)Lqj/t;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, p1}, LWi/m;->e(LWi/u;)Z

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, p1}, LWi/m;->b(LWi/u;)Lsj/n;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-direct {v2, p1, p0}, LWi/w;-><init>(LWi/u;Lsj/n;)V

    .line 130
    .line 131
    .line 132
    new-instance p0, Lqj/h;

    .line 133
    .line 134
    invoke-interface {p1}, LWi/u;->b()LXi/a;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    iget-object p1, p1, LXi/a;->b:Lcj/e;

    .line 139
    .line 140
    invoke-direct {p0, v1, v0, p1, v2}, Lqj/h;-><init>(Laj/c;LYi/b;Laj/a;LEi/b0;)V

    .line 141
    .line 142
    .line 143
    return-object p0

    .line 144
    :cond_5
    throw v0
.end method
