.class public final Lja/b;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lja/b;

.field public static final b:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lja/b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lja/b;->a:Lja/b;

    .line 7
    .line 8
    const-string v0, "key_age_signal_age_lower"

    .line 9
    .line 10
    invoke-static {v0}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lja/b;->b:LO2/e$a;

    .line 15
    .line 16
    const-string v0, "key_age_signal_age_upper"

    .line 17
    .line 18
    invoke-static {v0}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lja/b;->c:LO2/e$a;

    .line 23
    .line 24
    const-string v0, "key_age_signal_install_id"

    .line 25
    .line 26
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lja/b;->d:LO2/e$a;

    .line 31
    .line 32
    const-string v0, "key_age_signal_signal_result"

    .line 33
    .line 34
    invoke-static {v0}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lja/b;->e:LO2/e$a;

    .line 39
    .line 40
    const-string v0, "key_age_signal_status"

    .line 41
    .line 42
    invoke-static {v0}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, Lja/b;->f:LO2/e$a;

    .line 47
    .line 48
    const-string v0, "key_age_signal_significant_change_status"

    .line 49
    .line 50
    invoke-static {v0}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Lja/b;->g:LO2/e$a;

    .line 55
    .line 56
    const-string v0, "key_age_signal_age_range_source"

    .line 57
    .line 58
    invoke-static {v0}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sput-object v0, Lja/b;->h:LO2/e$a;

    .line 63
    .line 64
    const-string v0, "is_age_verification_enabled"

    .line 65
    .line 66
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public static a()Lja/E0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method


# virtual methods
.method public final b(Lgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    instance-of v0, p1, Lja/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lja/a;

    .line 7
    .line 8
    iget v1, v0, Lja/a;->e:I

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
    iput v1, v0, Lja/a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lja/a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lja/a;-><init>(Lja/b;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lja/a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lja/a;->e:I

    .line 30
    .line 31
    sget-object v3, Lja/b;->f:LO2/e$a;

    .line 32
    .line 33
    const/4 v4, 0x4

    .line 34
    const/4 v5, 0x1

    .line 35
    const/4 v6, 0x3

    .line 36
    const/4 v7, 0x2

    .line 37
    if-eqz v2, :cond_6

    .line 38
    .line 39
    if-eq v2, v5, :cond_5

    .line 40
    .line 41
    if-eq v2, v7, :cond_3

    .line 42
    .line 43
    if-eq v2, v6, :cond_2

    .line 44
    .line 45
    if-ne v2, v4, :cond_1

    .line 46
    .line 47
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_6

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
    iget p0, v0, Lja/a;->b:I

    .line 61
    .line 62
    iget-object v2, v0, Lja/a;->a:Lja/b;

    .line 63
    .line 64
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto/16 :goto_4

    .line 68
    .line 69
    :cond_3
    iget-object p0, v0, Lja/a;->a:Lja/b;

    .line 70
    .line 71
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_4
    move-object v2, p0

    .line 75
    goto :goto_2

    .line 76
    :cond_5
    iget-object p0, v0, Lja/a;->a:Lja/b;

    .line 77
    .line 78
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_6
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iput-object p0, v0, Lja/a;->a:Lja/b;

    .line 90
    .line 91
    iput v5, v0, Lja/a;->e:I

    .line 92
    .line 93
    invoke-virtual {p1, v3, v0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v1, :cond_7

    .line 98
    .line 99
    goto/16 :goto_5

    .line 100
    .line 101
    :cond_7
    :goto_1
    if-eqz p1, :cond_8

    .line 102
    .line 103
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0

    .line 106
    :cond_8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iput-object p0, v0, Lja/a;->a:Lja/b;

    .line 114
    .line 115
    iput v7, v0, Lja/a;->e:I

    .line 116
    .line 117
    sget-object v2, Lja/b;->e:LO2/e$a;

    .line 118
    .line 119
    invoke-virtual {p1, v2, v0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    if-ne p1, v1, :cond_4

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :goto_2
    check-cast p1, Ljava/lang/Integer;

    .line 127
    .line 128
    if-eqz p1, :cond_e

    .line 129
    .line 130
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    const/4 p1, 0x0

    .line 135
    if-eqz p0, :cond_9

    .line 136
    .line 137
    if-eq p0, v5, :cond_9

    .line 138
    .line 139
    if-eq p0, v7, :cond_9

    .line 140
    .line 141
    if-eq p0, v6, :cond_9

    .line 142
    .line 143
    const/4 v8, 0x5

    .line 144
    if-eq p0, v8, :cond_9

    .line 145
    .line 146
    move v5, p1

    .line 147
    :cond_9
    if-eq p0, v7, :cond_b

    .line 148
    .line 149
    if-eq p0, v6, :cond_a

    .line 150
    .line 151
    move v7, p1

    .line 152
    goto :goto_3

    .line 153
    :cond_a
    move v7, v6

    .line 154
    :cond_b
    :goto_3
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    new-instance p1, Ljava/lang/Integer;

    .line 162
    .line 163
    invoke-direct {p1, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 164
    .line 165
    .line 166
    iput-object v2, v0, Lja/a;->a:Lja/b;

    .line 167
    .line 168
    iput v7, v0, Lja/a;->b:I

    .line 169
    .line 170
    iput v6, v0, Lja/a;->e:I

    .line 171
    .line 172
    invoke-virtual {p0, v3, p1, v0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    if-ne p0, v1, :cond_c

    .line 177
    .line 178
    goto :goto_5

    .line 179
    :cond_c
    move p0, v7

    .line 180
    :goto_4
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    new-instance v2, Ljava/lang/Integer;

    .line 188
    .line 189
    invoke-direct {v2, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 190
    .line 191
    .line 192
    const/4 p0, 0x0

    .line 193
    iput-object p0, v0, Lja/a;->a:Lja/b;

    .line 194
    .line 195
    iput v4, v0, Lja/a;->e:I

    .line 196
    .line 197
    sget-object p0, Lja/b;->g:LO2/e$a;

    .line 198
    .line 199
    invoke-virtual {p1, p0, v2, v0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    if-ne p0, v1, :cond_d

    .line 204
    .line 205
    :goto_5
    return-object v1

    .line 206
    :cond_d
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 207
    .line 208
    return-object p0

    .line 209
    :cond_e
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 210
    .line 211
    return-object p0
.end method
