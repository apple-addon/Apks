.class public final LI9/m;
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
    c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$initializeAnthem$2"
    f = "MediaApiPlaylistSessionImpl.kt"
    l = {
        0x4a4
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LI9/d;


# direct methods
.method public constructor <init>(LI9/d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI9/d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LI9/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI9/m;->d:LI9/d;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance v0, LI9/m;

    .line 2
    .line 3
    iget-object p0, p0, LI9/m;->d:LI9/d;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, LI9/m;-><init>(LI9/d;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LI9/m;->c:Ljava/lang/Object;

    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, LI9/m;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LI9/m;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LI9/m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LI9/m;->b:I

    .line 4
    .line 5
    iget-object v2, p0, LI9/m;->d:LI9/d;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LI9/m;->a:Ljava/lang/String;

    .line 13
    .line 14
    iget-object p0, p0, LI9/m;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, LNj/G;

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, LI9/m;->c:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, LNj/G;

    .line 36
    .line 37
    iget-object v1, v2, LI9/d;->g:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v1, v2, LI9/d;->h:LI9/y;

    .line 40
    .line 41
    const-string v4, "playlist_id_key"

    .line 42
    .line 43
    invoke-virtual {v1, v4}, LI9/y;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    iget-object v1, v2, LI9/d;->h:LI9/y;

    .line 48
    .line 49
    const-string v4, "playlist_name_key"

    .line 50
    .line 51
    invoke-virtual {v1, v4}, LI9/y;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-nez v1, :cond_2

    .line 56
    .line 57
    const-string v1, ""

    .line 58
    .line 59
    :cond_2
    move-object v7, v1

    .line 60
    iget-object v1, v2, LI9/d;->h:LI9/y;

    .line 61
    .line 62
    const-string v4, "playlist_version_hash_key"

    .line 63
    .line 64
    invoke-virtual {v1, v4}, LI9/y;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    iget-object v5, v2, LI9/d;->x:LG9/g;

    .line 69
    .line 70
    iget-object v1, v2, LI9/d;->h:LI9/y;

    .line 71
    .line 72
    iget-object v1, v1, LI9/y;->a:LK9/h;

    .line 73
    .line 74
    iget-object v1, v1, LK9/h;->b:Lo8/b;

    .line 75
    .line 76
    invoke-interface {v1}, Lo8/b;->b()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    iput-object p1, p0, LI9/m;->c:Ljava/lang/Object;

    .line 81
    .line 82
    iput-object v7, p0, LI9/m;->a:Ljava/lang/String;

    .line 83
    .line 84
    iput v3, p0, LI9/m;->b:I

    .line 85
    .line 86
    move-object v10, p0

    .line 87
    invoke-virtual/range {v5 .. v10}, LG9/g;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    if-ne p0, v0, :cond_3

    .line 92
    .line 93
    return-object v0

    .line 94
    :cond_3
    move-object v0, p1

    .line 95
    move-object p1, p0

    .line 96
    move-object p0, v0

    .line 97
    move-object v0, v7

    .line 98
    :goto_0
    check-cast p1, LG9/a;

    .line 99
    .line 100
    iget-object v1, v2, LI9/d;->g:Ljava/lang/String;

    .line 101
    .line 102
    iget-object v1, p1, LG9/a;->a:LG9/b;

    .line 103
    .line 104
    if-eqz v1, :cond_4

    .line 105
    .line 106
    invoke-virtual {v2, v0, p1}, LI9/d;->P(Ljava/lang/String;LG9/a;)Lci/c;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    :try_start_0
    iget-object v0, v2, LI9/d;->h:LI9/y;

    .line 111
    .line 112
    invoke-virtual {v0, p1}, LI9/y;->i(Lci/c;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :catch_0
    move-exception v0

    .line 117
    move-object p1, v0

    .line 118
    invoke-interface {p0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-static {p0}, LNj/u0;->i(Lei/e;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    :goto_1
    sget-object p0, LK9/a;->INIT:LK9/a;

    .line 129
    .line 130
    invoke-static {v2, p0, v1}, LI9/d;->K(LI9/d;LK9/a;LG9/b;)V

    .line 131
    .line 132
    .line 133
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 134
    .line 135
    return-object p0

    .line 136
    :cond_4
    invoke-static {v2, p1, v0}, LI9/d;->H(LI9/d;LG9/a;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    sget-object p0, LK9/b;->INITIALIZE:LK9/b;

    .line 140
    .line 141
    const/16 p1, 0xe

    .line 142
    .line 143
    const/4 v0, 0x0

    .line 144
    invoke-static {v2, p0, v0, v0, p1}, LI9/d;->X(LI9/d;LK9/b;Ljava/util/List;Ljava/lang/String;I)V

    .line 145
    .line 146
    .line 147
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    .line 149
    return-object p0
.end method
