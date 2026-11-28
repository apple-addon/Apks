.class public final LF7/F;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$start$3"
    f = "CollectionLibraryStateMachine.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:LF7/x;


# direct methods
.method public constructor <init>(LF7/x;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF7/x;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LF7/F;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LF7/F;->a:LF7/x;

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
    new-instance p1, LF7/F;

    .line 2
    .line 3
    iget-object p0, p0, LF7/F;->a:LF7/x;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, LF7/F;-><init>(LF7/x;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LF7/F;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LF7/F;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LF7/F;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LF7/F;->a:LF7/x;

    .line 7
    .line 8
    iget-object p1, p1, LF7/x;->h:LQj/y0;

    .line 9
    .line 10
    invoke-virtual {p1}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, LB7/i;

    .line 15
    .line 16
    iget-object p1, p1, LB7/i;->d:LD7/d;

    .line 17
    .line 18
    iget-object v0, p0, LF7/F;->a:LF7/x;

    .line 19
    .line 20
    iget-boolean v0, v0, LF7/x;->l:Z

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, LF7/F;->a:LF7/x;

    .line 27
    .line 28
    iget-object v1, v0, LF7/x;->c:LE7/g;

    .line 29
    .line 30
    iget-object v2, v0, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 31
    .line 32
    invoke-interface {v2}, LF7/q;->currentContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget-object v3, p0, LF7/F;->a:LF7/x;

    .line 37
    .line 38
    iget-object v3, v3, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 39
    .line 40
    invoke-interface {v3}, LF7/q;->launchMode()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    invoke-static {v2, v3}, LE7/g;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)LB7/g;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, LF7/x;->h(LB7/g;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    iget-object v0, p0, LF7/F;->a:LF7/x;

    .line 55
    .line 56
    invoke-virtual {v0}, LF7/x;->e()V

    .line 57
    .line 58
    .line 59
    if-eqz p1, :cond_7

    .line 60
    .line 61
    iget-object p0, p0, LF7/F;->a:LF7/x;

    .line 62
    .line 63
    iget-object v0, p0, LF7/x;->h:LQj/y0;

    .line 64
    .line 65
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, LB7/i;

    .line 70
    .line 71
    iget-object v0, v0, LB7/i;->b:LB7/h;

    .line 72
    .line 73
    sget-object v1, LD7/d$a;->a:LD7/d$a;

    .line 74
    .line 75
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_1

    .line 80
    .line 81
    sget-object v1, LB7/h$e;->a:LB7/h$e;

    .line 82
    .line 83
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-nez v0, :cond_3

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    sget-object v1, LD7/d$d;->a:LD7/d$d;

    .line 91
    .line 92
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_2

    .line 97
    .line 98
    sget-object v1, LB7/h$e;->a:LB7/h$e;

    .line 99
    .line 100
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    goto :goto_1

    .line 105
    :cond_2
    sget-object v1, LD7/d$b;->a:LD7/d$b;

    .line 106
    .line 107
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    if-eqz v1, :cond_5

    .line 112
    .line 113
    sget-object v1, LB7/h$b;->a:LB7/h$b;

    .line 114
    .line 115
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-nez v1, :cond_4

    .line 120
    .line 121
    sget-object v1, LB7/h$a;->a:LB7/h$a;

    .line 122
    .line 123
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_3

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_3
    const/4 v0, 0x0

    .line 131
    goto :goto_1

    .line 132
    :cond_4
    :goto_0
    const/4 v0, 0x1

    .line 133
    goto :goto_1

    .line 134
    :cond_5
    sget-object v1, LD7/d$c;->a:LD7/d$c;

    .line 135
    .line 136
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_6

    .line 141
    .line 142
    sget-object v1, LB7/h$c;->a:LB7/h$c;

    .line 143
    .line 144
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    :goto_1
    if-eqz v0, :cond_7

    .line 149
    .line 150
    invoke-virtual {p0, p1}, LF7/x;->g(LD7/d;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0}, LF7/x;->e()V

    .line 154
    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_6
    new-instance p0, Lai/n;

    .line 158
    .line 159
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 160
    .line 161
    .line 162
    throw p0

    .line 163
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    .line 165
    return-object p0
.end method
