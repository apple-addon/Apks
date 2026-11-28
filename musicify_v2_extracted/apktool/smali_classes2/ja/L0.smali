.class public final Lja/L0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lja/L0;

.field public static final b:LUj/d;

.field public static final c:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final j:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final k:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final l:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final m:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final n:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final o:Lai/t;

.field public static final p:Lai/t;

.field public static final q:Lai/t;

.field public static final r:Lai/t;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lja/L0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lja/L0;->a:Lja/L0;

    .line 7
    .line 8
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 9
    .line 10
    sget-object v0, LXj/b;->b:LXj/b;

    .line 11
    .line 12
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Lja/L0;->b:LUj/d;

    .line 25
    .line 26
    const-string v0, "key_allow_explicit_content"

    .line 27
    .line 28
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Lja/L0;->c:LO2/e$a;

    .line 33
    .line 34
    const-string v0, "key_explicit_set"

    .line 35
    .line 36
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sput-object v0, Lja/L0;->d:LO2/e$a;

    .line 41
    .line 42
    const-string v0, "PIN"

    .line 43
    .line 44
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sput-object v0, Lja/L0;->e:LO2/e$a;

    .line 49
    .line 50
    const-string v0, "key_rating_movies"

    .line 51
    .line 52
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 53
    .line 54
    .line 55
    const-string v0, "key_rating_tv_shows"

    .line 56
    .line 57
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 58
    .line 59
    .line 60
    const-string v0, "key_rating_movies_new"

    .line 61
    .line 62
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sput-object v0, Lja/L0;->f:LO2/e$a;

    .line 67
    .line 68
    const-string v0, "key_rating_tv_shows_new"

    .line 69
    .line 70
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    sput-object v0, Lja/L0;->g:LO2/e$a;

    .line 75
    .line 76
    const-string v0, "explicit_badge_indicator"

    .line 77
    .line 78
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    sput-object v0, Lja/L0;->h:LO2/e$a;

    .line 83
    .line 84
    const-string v0, "explicit_indicator_text"

    .line 85
    .line 86
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 87
    .line 88
    .line 89
    const-string v0, "explicit_general_restrictions_enabled"

    .line 90
    .line 91
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sput-object v0, Lja/L0;->i:LO2/e$a;

    .line 96
    .line 97
    const-string v0, "key_is_account_restricted"

    .line 98
    .line 99
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    sput-object v0, Lja/L0;->j:LO2/e$a;

    .line 104
    .line 105
    const-string v0, "key_music_videos_allowed"

    .line 106
    .line 107
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    sput-object v0, Lja/L0;->k:LO2/e$a;

    .line 112
    .line 113
    const-string v0, "key_allow_music_video_content_switch"

    .line 114
    .line 115
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 116
    .line 117
    .line 118
    const-string v0, "atpwatl_dialog"

    .line 119
    .line 120
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    sput-object v0, Lja/L0;->l:LO2/e$a;

    .line 125
    .line 126
    const-string v0, "explicit_default_dialog_shown"

    .line 127
    .line 128
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    sput-object v0, Lja/L0;->m:LO2/e$a;

    .line 133
    .line 134
    const-string v0, "content_explicit_default_dialog_show_count"

    .line 135
    .line 136
    invoke-static {v0}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 137
    .line 138
    .line 139
    const-string v0, "key_explicit_content_default"

    .line 140
    .line 141
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    sput-object v0, Lja/L0;->n:LO2/e$a;

    .line 146
    .line 147
    new-instance v0, LCk/v0;

    .line 148
    .line 149
    const/16 v1, 0x9

    .line 150
    .line 151
    invoke-direct {v0, v1}, LCk/v0;-><init>(I)V

    .line 152
    .line 153
    .line 154
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    sput-object v0, Lja/L0;->o:Lai/t;

    .line 159
    .line 160
    new-instance v0, LRb/m;

    .line 161
    .line 162
    const/4 v1, 0x3

    .line 163
    invoke-direct {v0, v1}, LRb/m;-><init>(I)V

    .line 164
    .line 165
    .line 166
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    sput-object v0, Lja/L0;->p:Lai/t;

    .line 171
    .line 172
    new-instance v0, LQa/a;

    .line 173
    .line 174
    const/4 v1, 0x5

    .line 175
    invoke-direct {v0, v1}, LQa/a;-><init>(I)V

    .line 176
    .line 177
    .line 178
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 179
    .line 180
    .line 181
    new-instance v0, LQa/b;

    .line 182
    .line 183
    const/4 v1, 0x7

    .line 184
    invoke-direct {v0, v1}, LQa/b;-><init>(I)V

    .line 185
    .line 186
    .line 187
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    sput-object v0, Lja/L0;->q:Lai/t;

    .line 192
    .line 193
    new-instance v0, LN5/U;

    .line 194
    .line 195
    const/4 v1, 0x6

    .line 196
    invoke-direct {v0, v1}, LN5/U;-><init>(I)V

    .line 197
    .line 198
    .line 199
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    sput-object v0, Lja/L0;->r:Lai/t;

    .line 204
    .line 205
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

.method public static final d()Z
    .locals 1

    .line 1
    sget-object v0, Lja/L0;->o:Lai/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LQj/x0;

    .line 8
    .line 9
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public static final e()Z
    .locals 3

    .line 1
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    .line 7
    sget-object v2, Lja/L0;->d:LO2/e$a;

    .line 8
    .line 9
    invoke-virtual {v0, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public static final f()Z
    .locals 3

    .line 1
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    .line 7
    sget-object v2, Lja/L0;->i:LO2/e$a;

    .line 8
    .line 9
    invoke-virtual {v0, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public static final g(Z)V
    .locals 2

    .line 1
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v1, Lja/L0;->c:LO2/e$a;

    .line 10
    .line 11
    invoke-virtual {v0, v1, p0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b(Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, Lja/J0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lja/J0;

    .line 7
    .line 8
    iget v1, v0, Lja/J0;->c:I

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
    iput v1, v0, Lja/J0;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lja/J0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lja/J0;-><init>(Lja/L0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lja/J0;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lja/J0;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    iput v2, v0, Lja/J0;->c:I

    .line 56
    .line 57
    sget-object v1, Lja/L0;->f:LO2/e$a;

    .line 58
    .line 59
    const-string v2, ""

    .line 60
    .line 61
    invoke-virtual {p0, v1, v2, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-ne p0, p1, :cond_3

    .line 66
    .line 67
    return-object p1

    .line 68
    :cond_3
    :goto_1
    check-cast p0, Ljava/lang/String;

    .line 69
    .line 70
    invoke-static {p0}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eqz p0, :cond_4

    .line 75
    .line 76
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    const/16 p0, 0x384

    .line 82
    .line 83
    :goto_2
    new-instance p1, Ljava/lang/Integer;

    .line 84
    .line 85
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 86
    .line 87
    .line 88
    return-object p1
.end method

.method public final c(Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, Lja/K0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lja/K0;

    .line 7
    .line 8
    iget v1, v0, Lja/K0;->c:I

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
    iput v1, v0, Lja/K0;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lja/K0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lja/K0;-><init>(Lja/L0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lja/K0;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lja/K0;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    iput v2, v0, Lja/K0;->c:I

    .line 56
    .line 57
    sget-object v1, Lja/L0;->g:LO2/e$a;

    .line 58
    .line 59
    const-string v2, ""

    .line 60
    .line 61
    invoke-virtual {p0, v1, v2, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-ne p0, p1, :cond_3

    .line 66
    .line 67
    return-object p1

    .line 68
    :cond_3
    :goto_1
    check-cast p0, Ljava/lang/String;

    .line 69
    .line 70
    invoke-static {p0}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eqz p0, :cond_4

    .line 75
    .line 76
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    const/16 p0, 0x384

    .line 82
    .line 83
    :goto_2
    new-instance p1, Ljava/lang/Integer;

    .line 84
    .line 85
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 86
    .line 87
    .line 88
    return-object p1
.end method
