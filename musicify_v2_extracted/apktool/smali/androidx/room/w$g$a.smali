.class public final Landroidx/room/w$g$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/room/w$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Landroidx/room/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.room.RoomDatabase$performClear$1$1"
    f = "RoomDatabase.android.kt"
    l = {
        0x1f7,
        0x1f8,
        0x1fa,
        0x200,
        0x201,
        0x202
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Landroidx/room/w;

.field public final synthetic d:Z

.field public final synthetic e:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/room/w;Z[Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/room/w;",
            "Z[",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/room/w$g$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/room/w$g$a;->c:Landroidx/room/w;

    .line 2
    .line 3
    iput-boolean p2, p0, Landroidx/room/w$g$a;->d:Z

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/room/w$g$a;->e:[Ljava/lang/String;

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
    new-instance v0, Landroidx/room/w$g$a;

    .line 2
    .line 3
    iget-boolean v1, p0, Landroidx/room/w$g$a;->d:Z

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/room/w$g$a;->e:[Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/room/w$g$a;->c:Landroidx/room/w;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Landroidx/room/w$g$a;-><init>(Landroidx/room/w;Z[Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Landroidx/room/w$g$a;->b:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/room/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/room/w$g$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/room/w$g$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/room/w$g$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Landroidx/room/w$g$a;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/room/w$g$a;->c:Landroidx/room/w;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    packed-switch v1, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 14
    .line 15
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0

    .line 19
    :pswitch_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_6

    .line 23
    .line 24
    :pswitch_1
    iget-object v1, p0, Landroidx/room/w$g$a;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v1, Landroidx/room/G;

    .line 27
    .line 28
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_4

    .line 32
    .line 33
    :pswitch_2
    iget-object v1, p0, Landroidx/room/w$g$a;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v1, Landroidx/room/G;

    .line 36
    .line 37
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :pswitch_3
    iget-object v1, p0, Landroidx/room/w$g$a;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Landroidx/room/G;

    .line 45
    .line 46
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :pswitch_4
    iget-object v1, p0, Landroidx/room/w$g$a;->b:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, Landroidx/room/G;

    .line 53
    .line 54
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :pswitch_5
    iget-object v1, p0, Landroidx/room/w$g$a;->b:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v1, Landroidx/room/G;

    .line 61
    .line 62
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :pswitch_6
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Landroidx/room/w$g$a;->b:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p1, Landroidx/room/G;

    .line 72
    .line 73
    iput-object p1, p0, Landroidx/room/w$g$a;->b:Ljava/lang/Object;

    .line 74
    .line 75
    const/4 v1, 0x1

    .line 76
    iput v1, p0, Landroidx/room/w$g$a;->a:I

    .line 77
    .line 78
    invoke-interface {p1, p0}, Landroidx/room/G;->b(Lgi/i;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    if-ne v1, v0, :cond_0

    .line 83
    .line 84
    goto :goto_5

    .line 85
    :cond_0
    move-object v7, v1

    .line 86
    move-object v1, p1

    .line 87
    move-object p1, v7

    .line 88
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-nez p1, :cond_1

    .line 95
    .line 96
    invoke-virtual {v2}, Landroidx/room/w;->getInvalidationTracker()Landroidx/room/j;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    iput-object v1, p0, Landroidx/room/w$g$a;->b:Ljava/lang/Object;

    .line 101
    .line 102
    const/4 v4, 0x2

    .line 103
    iput v4, p0, Landroidx/room/w$g$a;->a:I

    .line 104
    .line 105
    invoke-virtual {p1, p0}, Landroidx/room/j;->c(Lgi/i;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    if-ne p1, v0, :cond_1

    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_1
    :goto_1
    sget-object p1, Landroidx/room/G$a;->IMMEDIATE:Landroidx/room/G$a;

    .line 113
    .line 114
    new-instance v4, Landroidx/room/w$g$a$a;

    .line 115
    .line 116
    iget-object v5, p0, Landroidx/room/w$g$a;->e:[Ljava/lang/String;

    .line 117
    .line 118
    iget-boolean v6, p0, Landroidx/room/w$g$a;->d:Z

    .line 119
    .line 120
    invoke-direct {v4, v6, v5, v3}, Landroidx/room/w$g$a$a;-><init>(Z[Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 121
    .line 122
    .line 123
    iput-object v1, p0, Landroidx/room/w$g$a;->b:Ljava/lang/Object;

    .line 124
    .line 125
    const/4 v5, 0x3

    .line 126
    iput v5, p0, Landroidx/room/w$g$a;->a:I

    .line 127
    .line 128
    invoke-interface {v1, p1, v4, p0}, Landroidx/room/G;->a(Landroidx/room/G$a;Loi/p;Lgi/i;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    if-ne p1, v0, :cond_2

    .line 133
    .line 134
    goto :goto_5

    .line 135
    :cond_2
    :goto_2
    iput-object v1, p0, Landroidx/room/w$g$a;->b:Ljava/lang/Object;

    .line 136
    .line 137
    const/4 p1, 0x4

    .line 138
    iput p1, p0, Landroidx/room/w$g$a;->a:I

    .line 139
    .line 140
    invoke-interface {v1, p0}, Landroidx/room/G;->b(Lgi/i;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    if-ne p1, v0, :cond_3

    .line 145
    .line 146
    goto :goto_5

    .line 147
    :cond_3
    :goto_3
    check-cast p1, Ljava/lang/Boolean;

    .line 148
    .line 149
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    if-nez p1, :cond_6

    .line 154
    .line 155
    iput-object v1, p0, Landroidx/room/w$g$a;->b:Ljava/lang/Object;

    .line 156
    .line 157
    const/4 p1, 0x5

    .line 158
    iput p1, p0, Landroidx/room/w$g$a;->a:I

    .line 159
    .line 160
    const-string p1, "PRAGMA wal_checkpoint(FULL)"

    .line 161
    .line 162
    invoke-static {v1, p1, p0}, Landroidx/room/H;->a(Landroidx/room/s;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    if-ne p1, v0, :cond_4

    .line 167
    .line 168
    goto :goto_5

    .line 169
    :cond_4
    :goto_4
    iput-object v3, p0, Landroidx/room/w$g$a;->b:Ljava/lang/Object;

    .line 170
    .line 171
    const/4 p1, 0x6

    .line 172
    iput p1, p0, Landroidx/room/w$g$a;->a:I

    .line 173
    .line 174
    const-string p1, "VACUUM"

    .line 175
    .line 176
    invoke-static {v1, p1, p0}, Landroidx/room/H;->a(Landroidx/room/s;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    if-ne p0, v0, :cond_5

    .line 181
    .line 182
    :goto_5
    return-object v0

    .line 183
    :cond_5
    :goto_6
    invoke-virtual {v2}, Landroidx/room/w;->getInvalidationTracker()Landroidx/room/j;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    iget-object p1, p0, Landroidx/room/j;->g:LSa/s;

    .line 188
    .line 189
    iget-object v0, p0, Landroidx/room/j;->c:Landroidx/room/I;

    .line 190
    .line 191
    iget-object p0, p0, Landroidx/room/j;->f:LSa/r;

    .line 192
    .line 193
    invoke-virtual {v0, p0, p1}, Landroidx/room/I;->e(LSa/r;LSa/s;)V

    .line 194
    .line 195
    .line 196
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 197
    .line 198
    return-object p0

    .line 199
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
