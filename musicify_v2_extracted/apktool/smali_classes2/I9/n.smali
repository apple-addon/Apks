.class public final LI9/n;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$queryAnthem$2"
    f = "MediaApiPlaylistSessionImpl.kt"
    l = {
        0x4c4,
        0x4cb
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LI9/d;

.field public final synthetic e:LK9/a;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public constructor <init>(LI9/d;LK9/a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI9/d;",
            "LK9/a;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LI9/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI9/n;->d:LI9/d;

    .line 2
    .line 3
    iput-object p2, p0, LI9/n;->e:LK9/a;

    .line 4
    .line 5
    iput-object p3, p0, LI9/n;->f:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LI9/n;

    .line 2
    .line 3
    iget-object v1, p0, LI9/n;->e:LK9/a;

    .line 4
    .line 5
    iget-object v2, p0, LI9/n;->f:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, LI9/n;->d:LI9/d;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, LI9/n;-><init>(LI9/d;LK9/a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LI9/n;->c:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LI9/n;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LI9/n;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LI9/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LI9/n;->b:I

    .line 4
    .line 5
    iget-object v4, p0, LI9/n;->f:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, LI9/n;->e:LK9/a;

    .line 8
    .line 9
    iget-object v9, p0, LI9/n;->d:LI9/d;

    .line 10
    .line 11
    const-string v10, ""

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    const/4 v11, 0x1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    if-eq v1, v11, :cond_1

    .line 18
    .line 19
    if-ne v1, v2, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, LI9/n;->a:Ljava/lang/String;

    .line 22
    .line 23
    iget-object p0, p0, LI9/n;->c:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, LNj/G;

    .line 26
    .line 27
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_3

    .line 31
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 34
    .line 35
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p0

    .line 39
    :cond_1
    iget-object v1, p0, LI9/n;->c:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v1, LNj/G;

    .line 42
    .line 43
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    move-object p1, v1

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, LI9/n;->c:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p1, LNj/G;

    .line 54
    .line 55
    iput-object p1, p0, LI9/n;->c:Ljava/lang/Object;

    .line 56
    .line 57
    iput v11, p0, LI9/n;->b:I

    .line 58
    .line 59
    invoke-static {v9, p0}, LI9/d;->I(LI9/d;Lgi/c;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    if-ne v1, v0, :cond_3

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    :goto_0
    const/4 v1, 0x0

    .line 67
    iput v1, v9, LI9/d;->y:I

    .line 68
    .line 69
    iput v1, v9, LI9/d;->z:I

    .line 70
    .line 71
    const-wide/16 v5, 0x0

    .line 72
    .line 73
    iput-wide v5, v9, LI9/d;->A:J

    .line 74
    .line 75
    iget-object v1, v9, LI9/d;->h:LI9/y;

    .line 76
    .line 77
    const-string v5, "playlist_id_key"

    .line 78
    .line 79
    invoke-virtual {v1, v5}, LI9/y;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    iget-object v1, v9, LI9/d;->h:LI9/y;

    .line 84
    .line 85
    const-string v6, "playlist_name_key"

    .line 86
    .line 87
    invoke-virtual {v1, v6}, LI9/y;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-nez v1, :cond_4

    .line 92
    .line 93
    move-object v6, v10

    .line 94
    goto :goto_1

    .line 95
    :cond_4
    move-object v6, v1

    .line 96
    :goto_1
    iget-object v1, v9, LI9/d;->h:LI9/y;

    .line 97
    .line 98
    const-string v7, "playlist_version_hash_key"

    .line 99
    .line 100
    invoke-virtual {v1, v7}, LI9/y;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    iput-object p1, p0, LI9/n;->c:Ljava/lang/Object;

    .line 105
    .line 106
    iput-object v6, p0, LI9/n;->a:Ljava/lang/String;

    .line 107
    .line 108
    iput v2, p0, LI9/n;->b:I

    .line 109
    .line 110
    iget-object v2, p0, LI9/n;->d:LI9/d;

    .line 111
    .line 112
    move-object v8, p0

    .line 113
    invoke-static/range {v2 .. v8}, LI9/d;->J(LI9/d;LK9/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-ne p0, v0, :cond_5

    .line 118
    .line 119
    :goto_2
    return-object v0

    .line 120
    :cond_5
    move-object v0, p1

    .line 121
    move-object p1, p0

    .line 122
    move-object p0, v0

    .line 123
    move-object v0, v6

    .line 124
    :goto_3
    check-cast p1, LG9/a;

    .line 125
    .line 126
    iget-object v1, v9, LI9/d;->g:Ljava/lang/String;

    .line 127
    .line 128
    if-eqz p1, :cond_7

    .line 129
    .line 130
    iget-object v1, p1, LG9/a;->a:LG9/b;

    .line 131
    .line 132
    if-eqz v1, :cond_7

    .line 133
    .line 134
    invoke-virtual {v9, v0, p1}, LI9/d;->P(Ljava/lang/String;LG9/a;)Lci/c;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    :try_start_0
    iget-object v0, v9, LI9/d;->h:LI9/y;

    .line 139
    .line 140
    invoke-virtual {v0, p1}, LI9/y;->i(Lci/c;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 141
    .line 142
    .line 143
    goto :goto_5

    .line 144
    :catch_0
    move-exception v0

    .line 145
    move-object p1, v0

    .line 146
    invoke-interface {p0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    invoke-static {p0}, LNj/u0;->i(Lei/e;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    sget-object p0, LK6/a;->SESSION:LK6/a;

    .line 157
    .line 158
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    if-nez p1, :cond_6

    .line 163
    .line 164
    goto :goto_4

    .line 165
    :cond_6
    move-object v10, p1

    .line 166
    :goto_4
    const/16 p1, 0xc

    .line 167
    .line 168
    iget-object v0, v9, LI9/d;->f:LEe/f;

    .line 169
    .line 170
    invoke-static {v0, v10, p0, p1}, LEe/f;->b(LEe/f;Ljava/lang/String;LK6/a;I)V

    .line 171
    .line 172
    .line 173
    :goto_5
    invoke-static {v9, v3, v1}, LI9/d;->K(LI9/d;LK9/a;LG9/b;)V

    .line 174
    .line 175
    .line 176
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    return-object p0

    .line 179
    :cond_7
    if-eqz p1, :cond_8

    .line 180
    .line 181
    invoke-static {v9, p1, v0}, LI9/d;->H(LI9/d;LG9/a;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    :cond_8
    invoke-virtual {v9, v11}, LI9/d;->Y(Z)V

    .line 185
    .line 186
    .line 187
    sget-object p0, LK9/b;->QUERY:LK9/b;

    .line 188
    .line 189
    const/4 p1, 0x0

    .line 190
    const/4 v0, 0x6

    .line 191
    invoke-static {v9, p0, p1, v4, v0}, LI9/d;->X(LI9/d;LK9/b;Ljava/util/List;Ljava/lang/String;I)V

    .line 192
    .line 193
    .line 194
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 195
    .line 196
    return-object p0
.end method
