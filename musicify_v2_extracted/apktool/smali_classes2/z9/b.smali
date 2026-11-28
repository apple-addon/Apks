.class public final Lz9/b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz9/b$a;,
        Lz9/b$b;
    }
.end annotation


# static fields
.field public static final a:Lz9/b;

.field public static b:[Lz9/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lz9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lz9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lz9/b;->a:Lz9/b;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, Lz9/b;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static b(Ljava/lang/String;LGj/k$b;)Ljava/lang/String;
    .locals 0

    .line 1
    :try_start_0
    invoke-interface {p1, p0}, LGj/i;->v(Ljava/lang/String;)LGj/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LGj/h;->a:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :catch_0
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final a(Lgi/c;)Ljava/io/Serializable;
    .locals 5

    .line 1
    instance-of v0, p1, Lz9/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lz9/c;

    .line 7
    .line 8
    iget v1, v0, Lz9/c;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lz9/c;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lz9/c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lz9/c;-><init>(Lz9/b;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lz9/c;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lz9/c;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    const-string v3, ""

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    if-ne v1, v2, :cond_1

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lz9/b;->b:[Lz9/b$a;

    .line 54
    .line 55
    if-nez p0, :cond_8

    .line 56
    .line 57
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-eqz p0, :cond_3

    .line 62
    .line 63
    const-string v1, "url-regex-map"

    .line 64
    .line 65
    invoke-static {p0, v1, v3}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Ljava/lang/String;

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    const/4 p0, 0x0

    .line 73
    :goto_1
    if-eqz p0, :cond_8

    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_4

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_4
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iput v2, v0, Lz9/c;->c:I

    .line 87
    .line 88
    check-cast v1, Lw9/Q;

    .line 89
    .line 90
    invoke-virtual {v1, p0, v0}, Lw9/Q;->K0(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    if-ne p0, p1, :cond_5

    .line 95
    .line 96
    return-object p1

    .line 97
    :cond_5
    :goto_2
    check-cast p0, Ljava/lang/String;

    .line 98
    .line 99
    if-eqz p0, :cond_8

    .line 100
    .line 101
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-nez p1, :cond_6

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_6
    sget-object p1, Lx9/d1$a;->a:Lgk/r;

    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    new-instance v0, Lfk/i0;

    .line 114
    .line 115
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 116
    .line 117
    const-class v2, Lz9/b$a;

    .line 118
    .line 119
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    sget-object v2, Lz9/b$a;->Companion:Lz9/b$a$b;

    .line 124
    .line 125
    invoke-virtual {v2}, Lz9/b$a$b;->serializer()Lbk/c;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    invoke-direct {v0, v1, v2}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, v0, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    check-cast p0, [Lz9/b$a;

    .line 137
    .line 138
    sput-object p0, Lz9/b;->b:[Lz9/b$a;

    .line 139
    .line 140
    if-eqz p0, :cond_8

    .line 141
    .line 142
    array-length p1, p0

    .line 143
    const/4 v0, 0x0

    .line 144
    :goto_3
    if-ge v0, p1, :cond_8

    .line 145
    .line 146
    aget-object v1, p0, v0

    .line 147
    .line 148
    iget-object v2, v1, Lz9/b$a;->a:Ljava/lang/String;

    .line 149
    .line 150
    new-instance v2, LGj/n;

    .line 151
    .line 152
    iget-object v4, v1, Lz9/b$a;->b:Ljava/lang/String;

    .line 153
    .line 154
    if-nez v4, :cond_7

    .line 155
    .line 156
    move-object v4, v3

    .line 157
    :cond_7
    invoke-direct {v2, v4}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    iput-object v2, v1, Lz9/b$a;->c:LGj/n;

    .line 161
    .line 162
    add-int/lit8 v0, v0, 0x1

    .line 163
    .line 164
    goto :goto_3

    .line 165
    :cond_8
    :goto_4
    sget-object p0, Lz9/b;->b:[Lz9/b$a;

    .line 166
    .line 167
    return-object p0
.end method

.method public final c(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p2, Lz9/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lz9/d;

    .line 7
    .line 8
    iget v1, v0, Lz9/d;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lz9/d;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lz9/d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lz9/d;-><init>(Lz9/b;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lz9/d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lz9/d;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lz9/d;->a:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iput-object p1, v0, Lz9/d;->a:Ljava/lang/String;

    .line 54
    .line 55
    iput v3, v0, Lz9/d;->d:I

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Lz9/b;->a(Lgi/c;)Ljava/io/Serializable;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    if-ne p2, v1, :cond_3

    .line 62
    .line 63
    return-object v1

    .line 64
    :cond_3
    :goto_1
    check-cast p2, [Lz9/b$a;

    .line 65
    .line 66
    const/4 p0, 0x0

    .line 67
    if-eqz p2, :cond_7

    .line 68
    .line 69
    array-length v0, p2

    .line 70
    const/4 v1, 0x0

    .line 71
    :goto_2
    if-ge v1, v0, :cond_7

    .line 72
    .line 73
    aget-object v2, p2, v1

    .line 74
    .line 75
    iget-object v3, v2, Lz9/b$a;->c:LGj/n;

    .line 76
    .line 77
    if-eqz v3, :cond_4

    .line 78
    .line 79
    invoke-virtual {v3, p1}, LGj/n;->b(Ljava/lang/String;)LGj/k;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    if-eqz v3, :cond_4

    .line 84
    .line 85
    iget-object v3, v3, LGj/k;->c:LGj/k$b;

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_4
    move-object v3, p0

    .line 89
    :goto_3
    if-eqz v3, :cond_5

    .line 90
    .line 91
    new-instance v4, Lz9/b$b;

    .line 92
    .line 93
    sget-object v5, Lz9/b;->a:Lz9/b;

    .line 94
    .line 95
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    const-string v5, "id"

    .line 99
    .line 100
    invoke-static {v5, v3}, Lz9/b;->b(Ljava/lang/String;LGj/k$b;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    const-string v5, "cc"

    .line 105
    .line 106
    invoke-static {v5, v3}, Lz9/b;->b(Ljava/lang/String;LGj/k$b;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    const-string v5, "genre"

    .line 111
    .line 112
    invoke-static {v5, v3}, Lz9/b;->b(Ljava/lang/String;LGj/k$b;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    const-string v5, "trackId"

    .line 117
    .line 118
    invoke-static {v5, v3}, Lz9/b;->b(Ljava/lang/String;LGj/k$b;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    const-string v5, "chartId"

    .line 123
    .line 124
    invoke-static {v5, v3}, Lz9/b;->b(Ljava/lang/String;LGj/k$b;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    iget-object v5, v2, Lz9/b$a;->a:Ljava/lang/String;

    .line 129
    .line 130
    invoke-direct/range {v4 .. v10}, Lz9/b$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_5
    move-object v4, p0

    .line 135
    :goto_4
    if-nez v4, :cond_6

    .line 136
    .line 137
    add-int/lit8 v1, v1, 0x1

    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_6
    return-object v4

    .line 141
    :cond_7
    return-object p0
.end method
