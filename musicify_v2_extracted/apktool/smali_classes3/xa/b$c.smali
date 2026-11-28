.class public final Lxa/b$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lxa/b;->h(Landroidx/paging/e0$d;Landroidx/paging/e0$c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
    c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource$loadRange$1"
    f = "PathRoomPositionalDataSource.kt"
    l = {
        0x51
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lxa/b;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Landroidx/paging/e0$d;

.field public final synthetic f:Landroidx/paging/e0$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/e0$c<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lxa/b;Ljava/lang/String;Landroidx/paging/e0$d;Landroidx/paging/e0$c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxa/b;",
            "Ljava/lang/String;",
            "Landroidx/paging/e0$d;",
            "Landroidx/paging/e0$c<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lxa/b$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lxa/b$c;->c:Lxa/b;

    .line 2
    .line 3
    iput-object p2, p0, Lxa/b$c;->d:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lxa/b$c;->e:Landroidx/paging/e0$d;

    .line 6
    .line 7
    iput-object p4, p0, Lxa/b$c;->f:Landroidx/paging/e0$c;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lxa/b$c;

    .line 2
    .line 3
    iget-object v3, p0, Lxa/b$c;->e:Landroidx/paging/e0$d;

    .line 4
    .line 5
    iget-object v4, p0, Lxa/b$c;->f:Landroidx/paging/e0$c;

    .line 6
    .line 7
    iget-object v1, p0, Lxa/b$c;->c:Lxa/b;

    .line 8
    .line 9
    iget-object v2, p0, Lxa/b$c;->d:Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lxa/b$c;-><init>(Lxa/b;Ljava/lang/String;Landroidx/paging/e0$d;Landroidx/paging/e0$c;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lxa/b$c;->b:Ljava/lang/Object;

    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, Lxa/b$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lxa/b$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lxa/b$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v9, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lxa/b$c;->a:I

    .line 4
    .line 5
    iget-object v5, p0, Lxa/b$c;->e:Landroidx/paging/e0$d;

    .line 6
    .line 7
    iget-object v10, p0, Lxa/b$c;->c:Lxa/b;

    .line 8
    .line 9
    const/4 v11, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    if-ne v0, v11, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lxa/b$c;->b:Ljava/lang/Object;

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, LNj/G;

    .line 18
    .line 19
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto/16 :goto_5

    .line 23
    .line 24
    :catch_0
    move-exception v0

    .line 25
    move-object v13, v5

    .line 26
    goto/16 :goto_4

    .line 27
    .line 28
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v0

    .line 36
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lxa/b$c;->b:Ljava/lang/Object;

    .line 40
    .line 41
    move-object v12, v0

    .line 42
    check-cast v12, LNj/G;

    .line 43
    .line 44
    :try_start_1
    iget-object v0, p0, Lxa/b$c;->d:Ljava/lang/String;

    .line 45
    .line 46
    if-eqz v0, :cond_5

    .line 47
    .line 48
    iget-boolean v1, v10, Lxa/b;->g:Z

    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    const-string v1, "offset[contents]"

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const-string v1, "offset"
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_4

    .line 56
    .line 57
    :goto_0
    :try_start_2
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 65
    goto :goto_1

    .line 66
    :catch_1
    const/4 v0, 0x0

    .line 67
    :goto_1
    const/4 v1, -0x1

    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    :try_start_3
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result v1
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4

    .line 74
    :catch_2
    :cond_3
    :try_start_4
    iget v0, v5, Landroidx/paging/e0$d;->a:I

    .line 75
    .line 76
    if-ge v1, v0, :cond_4

    .line 77
    .line 78
    move v4, v0

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    move v4, v1

    .line 81
    :goto_2
    iget-object v0, p0, Lxa/b$c;->c:Lxa/b;

    .line 82
    .line 83
    new-instance v1, Lxa/b$c$a;

    .line 84
    .line 85
    iget-object v3, p0, Lxa/b$c;->f:Landroidx/paging/e0$c;

    .line 86
    .line 87
    iget-object v6, p0, Lxa/b$c;->d:Ljava/lang/String;

    .line 88
    .line 89
    const/4 v7, 0x0

    .line 90
    move-object v2, v0

    .line 91
    invoke-direct/range {v1 .. v7}, Lxa/b$c$a;-><init>(Lxa/b;Landroidx/paging/e0$c;ILandroidx/paging/e0$d;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 92
    .line 93
    .line 94
    move-object v13, v5

    .line 95
    :try_start_5
    iput-object v12, p0, Lxa/b$c;->b:Ljava/lang/Object;

    .line 96
    .line 97
    iput v11, p0, Lxa/b$c;->a:I

    .line 98
    .line 99
    move-object v7, v1

    .line 100
    const/16 v1, 0xa

    .line 101
    .line 102
    const-wide/16 v2, 0x3e8

    .line 103
    .line 104
    const-wide/16 v4, 0x3e80

    .line 105
    .line 106
    const/high16 v6, 0x40000000    # 2.0f

    .line 107
    .line 108
    move-object v8, p0

    .line 109
    invoke-static/range {v0 .. v8}, Lxa/b;->i(Lxa/b;IJJFLxa/b$c$a;Lgi/c;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-ne v0, v9, :cond_6

    .line 114
    .line 115
    return-object v9

    .line 116
    :goto_3
    move-object v1, v12

    .line 117
    goto :goto_4

    .line 118
    :catch_3
    move-exception v0

    .line 119
    goto :goto_3

    .line 120
    :catch_4
    move-exception v0

    .line 121
    move-object v13, v5

    .line 122
    goto :goto_3

    .line 123
    :cond_5
    move-object v13, v5

    .line 124
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    new-instance v0, Lxa/b$a;

    .line 128
    .line 129
    const-string v1, "No `next` Uri available. End of paged data reached."

    .line 130
    .line 131
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    throw v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    .line 135
    :goto_4
    iget-object v2, v10, Lxa/b;->c:Ljava/lang/String;

    .line 136
    .line 137
    const-string v3, "loadRange(): Error on last retry attempt for "

    .line 138
    .line 139
    const-string v4, "   offset: "

    .line 140
    .line 141
    invoke-static {v3, v2, v4}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    iget v3, v13, Landroidx/paging/e0$d;->a:I

    .line 146
    .line 147
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    const-string v3, "   limit: "

    .line 151
    .line 152
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    iget v3, v13, Landroidx/paging/e0$d;->b:I

    .line 156
    .line 157
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    new-instance v3, Lxa/b$b;

    .line 165
    .line 166
    invoke-direct {v3, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 167
    .line 168
    .line 169
    invoke-static {v1, v2, v3}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 170
    .line 171
    .line 172
    :cond_6
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    return-object v0
.end method
