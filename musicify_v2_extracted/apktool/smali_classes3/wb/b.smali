.class public final Lwb/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lxb/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwb/b$a;
    }
.end annotation


# static fields
.field public static final e:LZj/c;

.field public static f:Z


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:[B

.field public final c:Lwb/f;

.field public final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lwb/b;->e:LZj/c;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[BLwb/f;)V
    .locals 1

    .line 1
    const-string v0, "anisetteVersion"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lwb/b;->a:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, Lwb/b;->b:[B

    .line 12
    .line 13
    iput-object p3, p0, Lwb/b;->c:Lwb/f;

    .line 14
    .line 15
    const-class p1, Lwb/b;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lwb/b;->d:Ljava/lang/String;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final a(Lxb/a;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of p1, p2, Lwb/c;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p2

    .line 6
    check-cast p1, Lwb/c;

    .line 7
    .line 8
    iget v0, p1, Lwb/c;->e:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p1, Lwb/c;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Lwb/c;

    .line 21
    .line 22
    invoke-direct {p1, p0, p2}, Lwb/c;-><init>(Lwb/b;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, p1, Lwb/c;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, p1, Lwb/c;->e:I

    .line 30
    .line 31
    const/4 v2, 0x3

    .line 32
    const/4 v3, 0x2

    .line 33
    const/4 v4, 0x1

    .line 34
    const/4 v5, 0x0

    .line 35
    if-eqz v1, :cond_4

    .line 36
    .line 37
    if-eq v1, v4, :cond_3

    .line 38
    .line 39
    if-eq v1, v3, :cond_2

    .line 40
    .line 41
    if-ne v1, v2, :cond_1

    .line 42
    .line 43
    iget-object p0, p1, Lwb/c;->b:LZj/a;

    .line 44
    .line 45
    iget-object p1, p1, Lwb/c;->a:Lwb/b;

    .line 46
    .line 47
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    goto :goto_3

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto/16 :goto_7

    .line 53
    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    iget-object p0, p1, Lwb/c;->b:LZj/a;

    .line 63
    .line 64
    iget-object p1, p1, Lwb/c;->a:Lwb/b;

    .line 65
    .line 66
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    iget-object p0, p1, Lwb/c;->b:LZj/a;

    .line 71
    .line 72
    iget-object v1, p1, Lwb/c;->a:Lwb/b;

    .line 73
    .line 74
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    move-object p2, p0

    .line 78
    move-object p0, v1

    .line 79
    goto :goto_1

    .line 80
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iput-object p0, p1, Lwb/c;->a:Lwb/b;

    .line 84
    .line 85
    sget-object p2, Lwb/b;->e:LZj/c;

    .line 86
    .line 87
    iput-object p2, p1, Lwb/c;->b:LZj/a;

    .line 88
    .line 89
    iput v4, p1, Lwb/c;->e:I

    .line 90
    .line 91
    invoke-virtual {p2, p1}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    if-ne v1, v0, :cond_5

    .line 96
    .line 97
    goto :goto_5

    .line 98
    :cond_5
    :goto_1
    :try_start_2
    iget-object v1, p0, Lwb/b;->d:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 99
    .line 100
    iget-object v1, p0, Lwb/b;->a:Ljava/lang/String;

    .line 101
    .line 102
    :try_start_3
    const-string v4, "SP"

    .line 103
    .line 104
    invoke-virtual {v1, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-eqz v4, :cond_7

    .line 109
    .line 110
    iput-object p0, p1, Lwb/c;->a:Lwb/b;

    .line 111
    .line 112
    iput-object p2, p1, Lwb/c;->b:LZj/a;

    .line 113
    .line 114
    iput v3, p1, Lwb/c;->e:I

    .line 115
    .line 116
    invoke-virtual {p0, p1}, Lwb/b;->c(Lgi/c;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 120
    if-ne p1, v0, :cond_6

    .line 121
    .line 122
    goto :goto_5

    .line 123
    :cond_6
    move-object p1, p0

    .line 124
    move-object p0, p2

    .line 125
    :goto_2
    :try_start_4
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 126
    .line 127
    :goto_3
    move-object p2, p0

    .line 128
    move-object p0, p1

    .line 129
    goto :goto_6

    .line 130
    :goto_4
    move-object p0, p2

    .line 131
    goto :goto_7

    .line 132
    :catchall_1
    move-exception p1

    .line 133
    goto :goto_4

    .line 134
    :cond_7
    :try_start_5
    const-string v3, "SM"

    .line 135
    .line 136
    invoke-virtual {v1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    if-eqz v3, :cond_9

    .line 141
    .line 142
    iput-object p0, p1, Lwb/c;->a:Lwb/b;

    .line 143
    .line 144
    iput-object p2, p1, Lwb/c;->b:LZj/a;

    .line 145
    .line 146
    iput v2, p1, Lwb/c;->e:I

    .line 147
    .line 148
    invoke-virtual {p0, p1}, Lwb/b;->d(Lgi/c;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    if-ne p1, v0, :cond_8

    .line 153
    .line 154
    :goto_5
    return-object v0

    .line 155
    :cond_8
    move-object p1, p0

    .line 156
    move-object p0, p2

    .line 157
    goto :goto_3

    .line 158
    :cond_9
    const-string p1, "RP"

    .line 159
    .line 160
    invoke-virtual {v1, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    if-eqz p1, :cond_a

    .line 165
    .line 166
    invoke-virtual {p0}, Lwb/b;->b()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 167
    .line 168
    .line 169
    :goto_6
    invoke-interface {p2, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    iget-object p0, p0, Lwb/b;->d:Ljava/lang/String;

    .line 173
    .line 174
    sget-object p0, Lxb/d$a;->ReExecute:Lxb/d$a;

    .line 175
    .line 176
    return-object p0

    .line 177
    :cond_a
    :try_start_6
    sget-object p0, Lxb/d$a;->Success:Lxb/d$a;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 178
    .line 179
    invoke-interface {p2, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    return-object p0

    .line 183
    :goto_7
    invoke-interface {p0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    throw p1
.end method

.method public final b()V
    .locals 2

    .line 1
    :try_start_0
    iget-object p0, p0, Lwb/b;->c:Lwb/f;

    .line 2
    .line 3
    sget-object v0, Lwb/f;->V1_5_Allways:Lwb/f;

    .line 4
    .line 5
    if-eq p0, v0, :cond_2

    .line 6
    .line 7
    sget-object v0, Lwb/f;->V1_5_Automatic:Lwb/f;

    .line 8
    .line 9
    if-ne p0, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Lwb/f;->V3:Lwb/f;

    .line 13
    .line 14
    if-ne p0, v0, :cond_1

    .line 15
    .line 16
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, Llb/b;->h()Llb/b$b;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    iget-object p0, p0, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 25
    .line 26
    sget-object v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    sget-wide v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->g:J

    .line 32
    .line 33
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/foothill/impl/a;->c(J)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0}, Llb/b;->h()Llb/b$b;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    iget-object p0, p0, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 58
    .line 59
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/foothill/impl/a;->c(J)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    :goto_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Llb/b;->h()Llb/b$b;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    iget-object p0, p0, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 72
    .line 73
    sget-object v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    sget-wide v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->f:J

    .line 79
    .line 80
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/foothill/impl/a;->c(J)V

    .line 81
    .line 82
    .line 83
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    :catch_0
    return-void
.end method

.method public final c(Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    instance-of v1, p1, Lwb/d;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    move-object v1, p1

    .line 7
    check-cast v1, Lwb/d;

    .line 8
    .line 9
    iget v2, v1, Lwb/d;->f:I

    .line 10
    .line 11
    const/high16 v3, -0x80000000

    .line 12
    .line 13
    and-int v4, v2, v3

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    sub-int/2addr v2, v3

    .line 18
    iput v2, v1, Lwb/d;->f:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v1, Lwb/d;

    .line 22
    .line 23
    invoke-direct {v1, p0, p1}, Lwb/d;-><init>(Lwb/b;Lgi/c;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object p1, v1, Lwb/d;->d:Ljava/lang/Object;

    .line 27
    .line 28
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 29
    .line 30
    iget v3, v1, Lwb/d;->f:I

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    if-ne v3, v0, :cond_1

    .line 36
    .line 37
    iget p0, v1, Lwb/d;->c:I

    .line 38
    .line 39
    iget v3, v1, Lwb/d;->b:I

    .line 40
    .line 41
    iget-object v5, v1, Lwb/d;->a:Lwb/b;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ltb/g; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :catch_0
    move p1, p0

    .line 49
    move-object p0, v5

    .line 50
    goto/16 :goto_7

    .line 51
    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    const/4 p1, 0x5

    .line 64
    move v3, v4

    .line 65
    :goto_1
    sget-object v5, Lwb/f;->V1:Lwb/f;

    .line 66
    .line 67
    iget-object v6, p0, Lwb/b;->c:Lwb/f;

    .line 68
    .line 69
    if-ne v6, v5, :cond_3

    .line 70
    .line 71
    invoke-static {}, LJ3/F;->b()J

    .line 72
    .line 73
    .line 74
    move-result-wide v7

    .line 75
    goto :goto_2

    .line 76
    :cond_3
    sget-object v5, Lwb/f;->V3:Lwb/f;

    .line 77
    .line 78
    if-ne v6, v5, :cond_4

    .line 79
    .line 80
    sget-object v5, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 81
    .line 82
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    sget-wide v7, Lcom/apple/android/music/foothill/javanative/ADIInterface;->g:J

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_4
    sget-object v5, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 89
    .line 90
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    sget-wide v7, Lcom/apple/android/music/foothill/javanative/ADIInterface;->f:J

    .line 94
    .line 95
    :goto_2
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    invoke-virtual {v5}, Llb/b;->h()Llb/b$b;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    iget-object v5, v5, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 104
    .line 105
    sget-object v5, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 106
    .line 107
    invoke-virtual {v5, v7, v8}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADIIsMachineProvisioned(J)I

    .line 108
    .line 109
    .line 110
    move-result v9

    .line 111
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    sget v5, Lcom/apple/android/music/foothill/javanative/ADIInterface;->j:I

    .line 115
    .line 116
    if-eq v9, v5, :cond_5

    .line 117
    .line 118
    sget-boolean v5, Lwb/b;->f:Z

    .line 119
    .line 120
    if-eqz v5, :cond_5

    .line 121
    .line 122
    goto/16 :goto_9

    .line 123
    .line 124
    :cond_5
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    invoke-virtual {v5}, Llb/b;->h()Llb/b$b;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    iget-object v5, v5, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 133
    .line 134
    iget-object v9, p0, Lwb/b;->b:[B

    .line 135
    .line 136
    invoke-virtual {v5, v7, v8, v9}, Lcom/apple/android/music/foothill/impl/a;->e(J[B)[B

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    sget-object v7, Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi;->Companion:Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi$Companion;

    .line 141
    .line 142
    iput-object p0, v1, Lwb/d;->a:Lwb/b;

    .line 143
    .line 144
    iput v3, v1, Lwb/d;->b:I

    .line 145
    .line 146
    iput p1, v1, Lwb/d;->c:I

    .line 147
    .line 148
    iput v0, v1, Lwb/d;->f:I

    .line 149
    .line 150
    invoke-static {v6, v5, v1}, LHb/p;->a(Lwb/f;[BLgi/c;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v5
    :try_end_1
    .catch Ltb/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 154
    if-ne v5, v2, :cond_6

    .line 155
    .line 156
    return-object v2

    .line 157
    :cond_6
    move-object v10, v5

    .line 158
    move-object v5, p0

    .line 159
    move p0, p1

    .line 160
    move-object p1, v10

    .line 161
    :goto_3
    :try_start_2
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus;

    .line 162
    .line 163
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus;->getKeybag()[B

    .line 164
    .line 165
    .line 166
    move-result-object v6

    .line 167
    if-eqz v6, :cond_8

    .line 168
    .line 169
    array-length v6, v6

    .line 170
    if-nez v6, :cond_7

    .line 171
    .line 172
    move v6, v0

    .line 173
    goto :goto_4

    .line 174
    :cond_7
    move v6, v4

    .line 175
    :goto_4
    xor-int/2addr v6, v0

    .line 176
    if-ne v6, v0, :cond_8

    .line 177
    .line 178
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    invoke-virtual {v6}, Llb/b;->h()Llb/b$b;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    iget-object v6, v6, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 187
    .line 188
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus;->getKeybag()[B

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    invoke-virtual {v6, v7}, Lcom/apple/android/music/foothill/impl/e;->d([B)V

    .line 193
    .line 194
    .line 195
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus;->getSettingInfo()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v6
    :try_end_2
    .catch Ltb/g; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 199
    const/4 v7, 0x0

    .line 200
    const-string v8, "getBytes(...)"

    .line 201
    .line 202
    if-eqz v6, :cond_9

    .line 203
    .line 204
    :try_start_3
    sget-object v9, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 205
    .line 206
    invoke-virtual {v6, v9}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 207
    .line 208
    .line 209
    move-result-object v6

    .line 210
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    goto :goto_5

    .line 214
    :cond_9
    move-object v6, v7

    .line 215
    :goto_5
    invoke-static {v6}, Lcom/apple/android/music/storeapi/bplist/e;->a([B)[B

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus;->getTransportKey()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    if-eqz p1, :cond_a

    .line 224
    .line 225
    sget-object v7, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 226
    .line 227
    invoke-virtual {p1, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    :cond_a
    invoke-static {v7}, Lcom/apple/android/music/storeapi/bplist/e;->a([B)[B

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    invoke-virtual {v7}, Llb/b;->h()Llb/b$b;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    iget-object v7, v7, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 247
    .line 248
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v7, v6, p1}, Lcom/apple/android/music/foothill/impl/a;->b([B[B)V

    .line 255
    .line 256
    .line 257
    iget-object p1, v5, Lwb/b;->d:Ljava/lang/String;

    .line 258
    .line 259
    sput-boolean v0, Lwb/b;->f:Z
    :try_end_3
    .catch Ltb/g; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 260
    .line 261
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 262
    .line 263
    .line 264
    move-result-object p0

    .line 265
    invoke-virtual {p0}, Llb/b;->h()Llb/b$b;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    :goto_6
    iget-object p0, p0, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 270
    .line 271
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/a;->d()V

    .line 272
    .line 273
    .line 274
    goto :goto_9

    .line 275
    :catch_1
    move-object v5, p0

    .line 276
    goto :goto_8

    .line 277
    :catch_2
    :goto_7
    :try_start_4
    iget-object v5, p0, Lwb/b;->d:Ljava/lang/String;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 278
    .line 279
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 280
    .line 281
    .line 282
    move-result-object v5

    .line 283
    invoke-virtual {v5}, Llb/b;->h()Llb/b$b;

    .line 284
    .line 285
    .line 286
    move-result-object v5

    .line 287
    iget-object v5, v5, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 288
    .line 289
    invoke-virtual {v5}, Lcom/apple/android/music/foothill/impl/a;->d()V

    .line 290
    .line 291
    .line 292
    if-eq v3, p1, :cond_b

    .line 293
    .line 294
    add-int/2addr v3, v0

    .line 295
    goto/16 :goto_1

    .line 296
    .line 297
    :catch_3
    :goto_8
    :try_start_5
    iget-object p0, v5, Lwb/b;->d:Ljava/lang/String;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 298
    .line 299
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 300
    .line 301
    .line 302
    move-result-object p0

    .line 303
    invoke-virtual {p0}, Llb/b;->h()Llb/b$b;

    .line 304
    .line 305
    .line 306
    move-result-object p0

    .line 307
    goto :goto_6

    .line 308
    :cond_b
    :goto_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 309
    .line 310
    return-object p0

    .line 311
    :catchall_0
    move-exception p0

    .line 312
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    invoke-virtual {p1}, Llb/b;->h()Llb/b$b;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    iget-object p1, p1, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 321
    .line 322
    invoke-virtual {p1}, Lcom/apple/android/music/foothill/impl/a;->d()V

    .line 323
    .line 324
    .line 325
    throw p0
.end method

.method public final d(Lgi/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lwb/e;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lwb/e;

    .line 11
    .line 12
    iget v3, v2, Lwb/e;->d:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lwb/e;->d:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lwb/e;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lwb/e;-><init>(Lwb/b;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lwb/e;->b:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lwb/e;->d:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    if-ne v4, v5, :cond_1

    .line 39
    .line 40
    iget-object v0, v2, Lwb/e;->a:Lwb/b;

    .line 41
    .line 42
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_3

    .line 46
    .line 47
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    sget-object v1, Lwb/f;->V1:Lwb/f;

    .line 59
    .line 60
    iget-object v4, v0, Lwb/b;->c:Lwb/f;

    .line 61
    .line 62
    if-ne v4, v1, :cond_3

    .line 63
    .line 64
    invoke-static {}, LJ3/F;->b()J

    .line 65
    .line 66
    .line 67
    move-result-wide v6

    .line 68
    :goto_1
    move-wide v9, v6

    .line 69
    goto :goto_2

    .line 70
    :cond_3
    sget-object v1, Lwb/f;->V3:Lwb/f;

    .line 71
    .line 72
    if-ne v4, v1, :cond_4

    .line 73
    .line 74
    sget-object v1, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    sget-wide v6, Lcom/apple/android/music/foothill/javanative/ADIInterface;->g:J

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    sget-object v1, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    sget-wide v6, Lcom/apple/android/music/foothill/javanative/ADIInterface;->f:J

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :goto_2
    const-wide/16 v6, 0x0

    .line 91
    .line 92
    cmp-long v1, v9, v6

    .line 93
    .line 94
    if-nez v1, :cond_5

    .line 95
    .line 96
    const/4 v5, 0x0

    .line 97
    goto :goto_4

    .line 98
    :cond_5
    new-instance v13, Lorg/bytedeco/javacpp/BytePointer;

    .line 99
    .line 100
    invoke-direct {v13}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 101
    .line 102
    .line 103
    new-instance v14, Lorg/bytedeco/javacpp/IntPointer;

    .line 104
    .line 105
    filled-new-array {v5}, [I

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-direct {v14, v1}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 110
    .line 111
    .line 112
    new-instance v15, Lorg/bytedeco/javacpp/BytePointer;

    .line 113
    .line 114
    invoke-direct {v15}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 115
    .line 116
    .line 117
    new-instance v1, Lorg/bytedeco/javacpp/IntPointer;

    .line 118
    .line 119
    filled-new-array {v5}, [I

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    invoke-direct {v1, v6}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 124
    .line 125
    .line 126
    sget-object v8, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 127
    .line 128
    iget-object v11, v0, Lwb/b;->b:[B

    .line 129
    .line 130
    array-length v12, v11

    .line 131
    move-object/from16 v16, v1

    .line 132
    .line 133
    invoke-virtual/range {v8 .. v16}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADISynchronize(J[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 134
    .line 135
    .line 136
    sget-object v1, Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi;->Companion:Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi$Companion;

    .line 137
    .line 138
    invoke-virtual {v14}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    int-to-long v6, v1

    .line 143
    invoke-static {v13, v6, v7}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual/range {v16 .. v16}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    int-to-long v6, v6

    .line 152
    invoke-static {v15, v6, v7}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    iput-object v0, v2, Lwb/e;->a:Lwb/b;

    .line 157
    .line 158
    iput v5, v2, Lwb/e;->d:I

    .line 159
    .line 160
    invoke-static {v4, v1, v6, v2}, LHb/s;->a(Lwb/f;[B[BLgi/c;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    if-ne v1, v3, :cond_6

    .line 165
    .line 166
    return-object v3

    .line 167
    :cond_6
    :goto_3
    check-cast v1, LHb/t;

    .line 168
    .line 169
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    iget-object v0, v0, Lwb/b;->d:Ljava/lang/String;

    .line 173
    .line 174
    :goto_4
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    return-object v0
.end method

.method public final type()Lxb/d$c;
    .locals 0

    .line 1
    sget-object p0, Lxb/d$c;->Anisette:Lxb/d$c;

    .line 2
    .line 3
    return-object p0
.end method
