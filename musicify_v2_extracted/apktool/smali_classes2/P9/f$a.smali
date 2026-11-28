.class public final LP9/f$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V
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
    c = "com.apple.android.music.notifications.NotificationCenter$notify$1"
    f = "NotificationCenter.kt"
    l = {
        0x2c,
        0x31,
        0x36,
        0x3b,
        0x40
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/viewmodel/f;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/viewmodel/f;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/viewmodel/f;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LP9/f$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP9/f$a;->b:Lcom/apple/android/music/viewmodel/f;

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
    .locals 0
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
    new-instance p1, LP9/f$a;

    .line 2
    .line 3
    iget-object p0, p0, LP9/f$a;->b:Lcom/apple/android/music/viewmodel/f;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, LP9/f$a;-><init>(Lcom/apple/android/music/viewmodel/f;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, LP9/f$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LP9/f$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LP9/f$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LP9/f$a;->a:I

    .line 4
    .line 5
    const/4 v2, 0x5

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x2

    .line 9
    const/4 v6, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v6, :cond_1

    .line 13
    .line 14
    if-eq v1, v5, :cond_1

    .line 15
    .line 16
    if-eq v1, v4, :cond_1

    .line 17
    .line 18
    if-eq v1, v3, :cond_1

    .line 19
    .line 20
    if-ne v1, v2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    :goto_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_2

    .line 35
    .line 36
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, LP9/f$a;->b:Lcom/apple/android/music/viewmodel/f;

    .line 40
    .line 41
    instance-of v1, p1, LP9/e;

    .line 42
    .line 43
    if-eqz v1, :cond_3

    .line 44
    .line 45
    sget-object v1, LP9/f;->a:LP9/f;

    .line 46
    .line 47
    move-object v1, p1

    .line 48
    check-cast v1, LP9/e;

    .line 49
    .line 50
    iget-object v1, v1, LP9/e;->a:Lcom/apple/android/music/viewmodel/g;

    .line 51
    .line 52
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    sget-object v1, LP9/f;->c:LQj/o0;

    .line 56
    .line 57
    iput v6, p0, LP9/f$a;->a:I

    .line 58
    .line 59
    invoke-virtual {v1, p1, p0}, LQj/o0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-ne p0, v0, :cond_8

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    instance-of v1, p1, LP9/a;

    .line 67
    .line 68
    if-eqz v1, :cond_4

    .line 69
    .line 70
    sget-object v1, LP9/f;->a:LP9/f;

    .line 71
    .line 72
    move-object v1, p1

    .line 73
    check-cast v1, LP9/a;

    .line 74
    .line 75
    iget-object v1, v1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 76
    .line 77
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    sget-object v1, LP9/f;->f:LQj/o0;

    .line 81
    .line 82
    iput v5, p0, LP9/f$a;->a:I

    .line 83
    .line 84
    invoke-virtual {v1, p1, p0}, LQj/o0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    if-ne p0, v0, :cond_8

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    instance-of v1, p1, LP9/d;

    .line 92
    .line 93
    if-eqz v1, :cond_5

    .line 94
    .line 95
    sget-object v1, LP9/f;->a:LP9/f;

    .line 96
    .line 97
    move-object v1, p1

    .line 98
    check-cast v1, LP9/d;

    .line 99
    .line 100
    sget-object v1, LP9/f;->e:LQj/o0;

    .line 101
    .line 102
    iput v4, p0, LP9/f$a;->a:I

    .line 103
    .line 104
    invoke-virtual {v1, p1, p0}, LQj/o0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    if-ne p0, v0, :cond_8

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_5
    instance-of v1, p1, LP9/b;

    .line 112
    .line 113
    if-eqz v1, :cond_6

    .line 114
    .line 115
    sget-object v1, LP9/f;->a:LP9/f;

    .line 116
    .line 117
    move-object v1, p1

    .line 118
    check-cast v1, LP9/b;

    .line 119
    .line 120
    sget-object v1, LP9/f;->g:LQj/o0;

    .line 121
    .line 122
    iput v3, p0, LP9/f$a;->a:I

    .line 123
    .line 124
    invoke-virtual {v1, p1, p0}, LQj/o0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    if-ne p0, v0, :cond_8

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_6
    instance-of v1, p1, LP9/c;

    .line 132
    .line 133
    if-eqz v1, :cond_7

    .line 134
    .line 135
    sget-object v1, LP9/f;->a:LP9/f;

    .line 136
    .line 137
    move-object v1, p1

    .line 138
    check-cast v1, LP9/c;

    .line 139
    .line 140
    sget-object v1, LP9/f;->h:LQj/o0;

    .line 141
    .line 142
    iput v2, p0, LP9/f$a;->a:I

    .line 143
    .line 144
    invoke-virtual {v1, p1, p0}, LQj/o0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    if-ne p0, v0, :cond_8

    .line 149
    .line 150
    :goto_1
    return-object v0

    .line 151
    :cond_7
    sget-object p0, LP9/f;->b:Ljava/lang/String;

    .line 152
    .line 153
    new-instance v0, Ljava/lang/StringBuilder;

    .line 154
    .line 155
    const-string v1, "Ignoring unknown event "

    .line 156
    .line 157
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 168
    .line 169
    .line 170
    move-result p0

    .line 171
    invoke-static {p0}, LNj/K;->c(I)V

    .line 172
    .line 173
    .line 174
    :cond_8
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 175
    .line 176
    return-object p0
.end method
