.class public final LZg/l$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZg/l;-><init>(Lkg/f;Lbh/f;Lei/e;LZg/I;)V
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
    c = "com.google.firebase.sessions.FirebaseSessions$1"
    f = "FirebaseSessions.kt"
    l = {
        0x2d,
        0x31
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LZg/l;

.field public final synthetic c:Lei/e;

.field public final synthetic d:LZg/I;


# direct methods
.method public constructor <init>(LZg/l;Lei/e;LZg/I;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZg/l;",
            "Lei/e;",
            "LZg/I;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LZg/l$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZg/l$a;->b:LZg/l;

    .line 2
    .line 3
    iput-object p2, p0, LZg/l$a;->c:Lei/e;

    .line 4
    .line 5
    iput-object p3, p0, LZg/l$a;->d:LZg/I;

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
    .locals 2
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
    new-instance p1, LZg/l$a;

    .line 2
    .line 3
    iget-object v0, p0, LZg/l$a;->c:Lei/e;

    .line 4
    .line 5
    iget-object v1, p0, LZg/l$a;->d:LZg/I;

    .line 6
    .line 7
    iget-object p0, p0, LZg/l$a;->b:LZg/l;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, LZg/l$a;-><init>(LZg/l;Lei/e;LZg/I;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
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
    invoke-virtual {p0, p1, p2}, LZg/l$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LZg/l$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LZg/l$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LZg/l$a;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    iget-object v4, p0, LZg/l$a;->b:LZg/l;

    .line 8
    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v2, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    sget-object p1, Lah/a;->a:Lah/a;

    .line 35
    .line 36
    iput v2, p0, LZg/l$a;->a:I

    .line 37
    .line 38
    invoke-virtual {p1, p0}, Lah/a;->b(Lgi/c;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-ne p1, v0, :cond_3

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    :goto_0
    check-cast p1, Ljava/util/Map;

    .line 46
    .line 47
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Ljava/lang/Iterable;

    .line 52
    .line 53
    instance-of v1, p1, Ljava/util/Collection;

    .line 54
    .line 55
    if-eqz v1, :cond_4

    .line 56
    .line 57
    move-object v1, p1

    .line 58
    check-cast v1, Ljava/util/Collection;

    .line 59
    .line 60
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_4

    .line 65
    .line 66
    goto/16 :goto_4

    .line 67
    .line 68
    :cond_4
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    :cond_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_b

    .line 77
    .line 78
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Lah/c;

    .line 83
    .line 84
    invoke-interface {v1}, Lah/c;->a()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_5

    .line 89
    .line 90
    iget-object p1, v4, LZg/l;->b:Lbh/f;

    .line 91
    .line 92
    iput v3, p0, LZg/l$a;->a:I

    .line 93
    .line 94
    invoke-virtual {p1, p0}, Lbh/f;->b(Lgi/c;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-ne p1, v0, :cond_6

    .line 99
    .line 100
    :goto_1
    return-object v0

    .line 101
    :cond_6
    :goto_2
    iget-object p1, v4, LZg/l;->b:Lbh/f;

    .line 102
    .line 103
    iget-object v0, p1, Lbh/f;->a:LDg/a;

    .line 104
    .line 105
    invoke-virtual {v0}, LDg/a;->b()Ljava/lang/Boolean;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    if-eqz v0, :cond_7

    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    goto :goto_3

    .line 116
    :cond_7
    iget-object p1, p1, Lbh/f;->b:Lbh/b;

    .line 117
    .line 118
    invoke-virtual {p1}, Lbh/b;->a()Ljava/lang/Boolean;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-eqz p1, :cond_8

    .line 123
    .line 124
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    goto :goto_3

    .line 129
    :cond_8
    move p1, v2

    .line 130
    :goto_3
    if-nez p1, :cond_9

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_9
    new-instance p1, LZg/F;

    .line 134
    .line 135
    iget-object v0, p0, LZg/l$a;->c:Lei/e;

    .line 136
    .line 137
    invoke-direct {p1, v0}, LZg/F;-><init>(Lei/e;)V

    .line 138
    .line 139
    .line 140
    iget-object p0, p0, LZg/l$a;->d:LZg/I;

    .line 141
    .line 142
    new-instance v1, Landroid/os/Messenger;

    .line 143
    .line 144
    new-instance v3, LZg/F$a;

    .line 145
    .line 146
    invoke-direct {v3, v0}, LZg/F$a;-><init>(Lei/e;)V

    .line 147
    .line 148
    .line 149
    invoke-direct {v1, v3}, Landroid/os/Messenger;-><init>(Landroid/os/Handler;)V

    .line 150
    .line 151
    .line 152
    iget-object v0, p1, LZg/F;->d:LZg/F$b;

    .line 153
    .line 154
    invoke-interface {p0, v1, v0}, LZg/I;->a(Landroid/os/Messenger;LZg/F$b;)V

    .line 155
    .line 156
    .line 157
    sget-object p0, LZg/K;->a:LZg/K;

    .line 158
    .line 159
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    sput-object p1, LZg/K;->c:LZg/F;

    .line 163
    .line 164
    sget-boolean p0, LZg/K;->b:Z

    .line 165
    .line 166
    if-eqz p0, :cond_a

    .line 167
    .line 168
    const/4 p0, 0x0

    .line 169
    sput-boolean p0, LZg/K;->b:Z

    .line 170
    .line 171
    invoke-virtual {p1, v2}, LZg/F;->b(I)V

    .line 172
    .line 173
    .line 174
    :cond_a
    iget-object p0, v4, LZg/l;->a:Lkg/f;

    .line 175
    .line 176
    new-instance p1, LJ3/c;

    .line 177
    .line 178
    const/4 v0, 0x4

    .line 179
    invoke-direct {p1, v0}, LJ3/c;-><init>(I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0}, Lkg/f;->a()V

    .line 183
    .line 184
    .line 185
    iget-object p0, p0, Lkg/f;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 186
    .line 187
    invoke-virtual {p0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    :cond_b
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 191
    .line 192
    return-object p0
.end method
