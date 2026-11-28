.class public final LY5/b$c$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY5/b$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Li6/g;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "LY5/b$b;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "coil.compose.AsyncImagePainter$onRemembered$1$2"
    f = "AsyncImagePainter.kt"
    l = {
        0x132
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LY5/b;


# direct methods
.method public constructor <init>(LY5/b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY5/b;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LY5/b$c$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LY5/b$c$b;->c:LY5/b;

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
    new-instance v0, LY5/b$c$b;

    .line 2
    .line 3
    iget-object p0, p0, LY5/b$c$b;->c:LY5/b;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, LY5/b$c$b;-><init>(LY5/b;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LY5/b$c$b;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li6/g;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LY5/b$c$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LY5/b$c$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LY5/b$c$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LY5/b$c$b;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, LY5/b$c$b;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, LY5/b;

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto/16 :goto_2

    .line 18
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
    iget-object p1, p0, LY5/b$c$b;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p1, Li6/g;

    .line 33
    .line 34
    iget-object v1, p0, LY5/b$c$b;->c:LY5/b;

    .line 35
    .line 36
    iget-object v3, v1, LY5/b;->V:Lz0/C0;

    .line 37
    .line 38
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, LX5/g;

    .line 43
    .line 44
    invoke-static {p1}, Li6/g;->a(Li6/g;)Li6/g$a;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    new-instance v5, LY5/c;

    .line 49
    .line 50
    invoke-direct {v5, v1}, LY5/c;-><init>(LY5/b;)V

    .line 51
    .line 52
    .line 53
    iput-object v5, v4, Li6/g$a;->d:Lk6/a;

    .line 54
    .line 55
    invoke-virtual {v4}, Li6/g$a;->c()V

    .line 56
    .line 57
    .line 58
    iget-object p1, p1, Li6/g;->D:Li6/d;

    .line 59
    .line 60
    iget-object v5, p1, Li6/d;->a:Lj6/h;

    .line 61
    .line 62
    if-nez v5, :cond_2

    .line 63
    .line 64
    new-instance v5, LY5/e;

    .line 65
    .line 66
    invoke-direct {v5, v1}, LY5/e;-><init>(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iput-object v5, v4, Li6/g$a;->s:Lj6/h;

    .line 70
    .line 71
    invoke-virtual {v4}, Li6/g$a;->c()V

    .line 72
    .line 73
    .line 74
    :cond_2
    iget-object v5, p1, Li6/d;->b:Lj6/f;

    .line 75
    .line 76
    if-nez v5, :cond_5

    .line 77
    .line 78
    iget-object v5, v1, LY5/b;->L:Lm1/k;

    .line 79
    .line 80
    sget-object v6, LY5/w;->b:Lj6/d;

    .line 81
    .line 82
    sget-object v6, Lm1/k$a;->b:Lm1/k$a$e;

    .line 83
    .line 84
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    if-eqz v6, :cond_3

    .line 89
    .line 90
    move v5, v2

    .line 91
    goto :goto_0

    .line 92
    :cond_3
    sget-object v6, Lm1/k$a;->e:Lm1/k$a$f;

    .line 93
    .line 94
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    :goto_0
    if-eqz v5, :cond_4

    .line 99
    .line 100
    sget-object v5, Lj6/f;->FIT:Lj6/f;

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_4
    sget-object v5, Lj6/f;->FILL:Lj6/f;

    .line 104
    .line 105
    :goto_1
    iput-object v5, v4, Li6/g$a;->t:Lj6/f;

    .line 106
    .line 107
    :cond_5
    sget-object v5, Lj6/c;->EXACT:Lj6/c;

    .line 108
    .line 109
    iget-object p1, p1, Li6/d;->d:Lj6/c;

    .line 110
    .line 111
    if-eq p1, v5, :cond_6

    .line 112
    .line 113
    sget-object p1, Lj6/c;->INEXACT:Lj6/c;

    .line 114
    .line 115
    iput-object p1, v4, Li6/g$a;->f:Lj6/c;

    .line 116
    .line 117
    :cond_6
    invoke-virtual {v4}, Li6/g$a;->a()Li6/g;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    iput-object v1, p0, LY5/b$c$b;->b:Ljava/lang/Object;

    .line 122
    .line 123
    iput v2, p0, LY5/b$c$b;->a:I

    .line 124
    .line 125
    invoke-interface {v3, p1, p0}, LX5/g;->b(Li6/g;Lgi/c;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-ne p1, v0, :cond_7

    .line 130
    .line 131
    return-object v0

    .line 132
    :cond_7
    move-object p0, v1

    .line 133
    :goto_2
    check-cast p1, Li6/h;

    .line 134
    .line 135
    sget-object v0, LY5/b;->W:LY5/b$a;

    .line 136
    .line 137
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    instance-of v0, p1, Li6/o;

    .line 141
    .line 142
    if-eqz v0, :cond_8

    .line 143
    .line 144
    new-instance v0, LY5/b$b$d;

    .line 145
    .line 146
    check-cast p1, Li6/o;

    .line 147
    .line 148
    iget-object v1, p1, Li6/o;->a:Landroid/graphics/drawable/Drawable;

    .line 149
    .line 150
    invoke-virtual {p0, v1}, LY5/b;->j(Landroid/graphics/drawable/Drawable;)LZ0/c;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    invoke-direct {v0, p0, p1}, LY5/b$b$d;-><init>(LZ0/c;Li6/o;)V

    .line 155
    .line 156
    .line 157
    return-object v0

    .line 158
    :cond_8
    instance-of v0, p1, Li6/e;

    .line 159
    .line 160
    if-eqz v0, :cond_a

    .line 161
    .line 162
    new-instance v0, LY5/b$b$b;

    .line 163
    .line 164
    move-object v1, p1

    .line 165
    check-cast v1, Li6/e;

    .line 166
    .line 167
    iget-object v1, v1, Li6/e;->a:Landroid/graphics/drawable/Drawable;

    .line 168
    .line 169
    if-eqz v1, :cond_9

    .line 170
    .line 171
    invoke-virtual {p0, v1}, LY5/b;->j(Landroid/graphics/drawable/Drawable;)LZ0/c;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    goto :goto_3

    .line 176
    :cond_9
    const/4 p0, 0x0

    .line 177
    :goto_3
    check-cast p1, Li6/e;

    .line 178
    .line 179
    invoke-direct {v0, p0, p1}, LY5/b$b$b;-><init>(LZ0/c;Li6/e;)V

    .line 180
    .line 181
    .line 182
    return-object v0

    .line 183
    :cond_a
    new-instance p0, Lai/n;

    .line 184
    .line 185
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 186
    .line 187
    .line 188
    throw p0
.end method
