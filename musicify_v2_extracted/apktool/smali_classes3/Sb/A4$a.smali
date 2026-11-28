.class public final LSb/A4$a;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/A4;->invoke(Li1/E;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/p<",
        "Li1/c;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.ui.component.SwipeToRevealKt$anchoredHorizontalDraggable$1$1"
    f = "SwipeToReveal.kt"
    l = {
        0xc9,
        0xcc,
        0xda
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/C;

.field public b:Lkotlin/jvm/internal/B;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LO/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO/p<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:LNj/G;

.field public final synthetic g:LSb/n4;


# direct methods
.method public constructor <init>(LO/p;LNj/G;LSb/n4;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO/p<",
            "Ljava/lang/Object;",
            ">;",
            "LNj/G;",
            "LSb/n4;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LSb/A4$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LSb/A4$a;->e:LO/p;

    .line 2
    .line 3
    iput-object p2, p0, LSb/A4$a;->f:LNj/G;

    .line 4
    .line 5
    iput-object p3, p0, LSb/A4$a;->g:LSb/n4;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, LSb/A4$a;

    .line 2
    .line 3
    iget-object v1, p0, LSb/A4$a;->f:LNj/G;

    .line 4
    .line 5
    iget-object v2, p0, LSb/A4$a;->g:LSb/n4;

    .line 6
    .line 7
    iget-object p0, p0, LSb/A4$a;->e:LO/p;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, LSb/A4$a;-><init>(LO/p;LNj/G;LSb/n4;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LSb/A4$a;->d:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li1/c;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LSb/A4$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LSb/A4$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LSb/A4$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LSb/A4$a;->c:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x1

    .line 9
    iget-object v6, p0, LSb/A4$a;->e:LO/p;

    .line 10
    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v5, :cond_2

    .line 14
    .line 15
    if-eq v1, v2, :cond_1

    .line 16
    .line 17
    if-ne v1, v3, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    iget-object v1, p0, LSb/A4$a;->b:Lkotlin/jvm/internal/B;

    .line 33
    .line 34
    iget-object v2, p0, LSb/A4$a;->a:Lkotlin/jvm/internal/C;

    .line 35
    .line 36
    iget-object v5, p0, LSb/A4$a;->d:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v5, Li1/c;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    iget-object v1, p0, LSb/A4$a;->d:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Li1/c;

    .line 47
    .line 48
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move-object v5, v1

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, LSb/A4$a;->d:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p1, Li1/c;

    .line 59
    .line 60
    iput-object p1, p0, LSb/A4$a;->d:Ljava/lang/Object;

    .line 61
    .line 62
    iput v5, p0, LSb/A4$a;->c:I

    .line 63
    .line 64
    invoke-static {p1, v4, p0, v2}, LO/n1;->c(Li1/c;Li1/p;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    if-ne v1, v0, :cond_4

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    move-object v5, p1

    .line 72
    move-object p1, v1

    .line 73
    :goto_0
    check-cast p1, Li1/x;

    .line 74
    .line 75
    new-instance v1, Lkotlin/jvm/internal/C;

    .line 76
    .line 77
    invoke-direct {v1}, Lkotlin/jvm/internal/C;-><init>()V

    .line 78
    .line 79
    .line 80
    new-instance v7, Lkotlin/jvm/internal/B;

    .line 81
    .line 82
    invoke-direct {v7}, Lkotlin/jvm/internal/B;-><init>()V

    .line 83
    .line 84
    .line 85
    iget-wide v8, p1, Li1/x;->a:J

    .line 86
    .line 87
    new-instance p1, LSb/z4;

    .line 88
    .line 89
    iget-object v10, p0, LSb/A4$a;->g:LSb/n4;

    .line 90
    .line 91
    invoke-direct {p1, v7, v10, v1}, LSb/z4;-><init>(Lkotlin/jvm/internal/B;LSb/n4;Lkotlin/jvm/internal/C;)V

    .line 92
    .line 93
    .line 94
    iput-object v5, p0, LSb/A4$a;->d:Ljava/lang/Object;

    .line 95
    .line 96
    iput-object v1, p0, LSb/A4$a;->a:Lkotlin/jvm/internal/C;

    .line 97
    .line 98
    iput-object v7, p0, LSb/A4$a;->b:Lkotlin/jvm/internal/B;

    .line 99
    .line 100
    iput v2, p0, LSb/A4$a;->c:I

    .line 101
    .line 102
    invoke-static {v5, v8, v9, p1, p0}, LO/S;->b(Li1/c;JLoi/p;Lgi/a;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    if-ne p1, v0, :cond_5

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_5
    move-object v2, v1

    .line 110
    move-object v1, v7

    .line 111
    :goto_1
    check-cast p1, Li1/x;

    .line 112
    .line 113
    if-eqz p1, :cond_7

    .line 114
    .line 115
    iget-boolean v1, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 116
    .line 117
    if-eqz v1, :cond_7

    .line 118
    .line 119
    iget v1, v2, Lkotlin/jvm/internal/C;->a:F

    .line 120
    .line 121
    invoke-virtual {v6, v1}, LO/p;->b(F)V

    .line 122
    .line 123
    .line 124
    new-instance v1, LGj/l;

    .line 125
    .line 126
    const/4 v2, 0x1

    .line 127
    invoke-direct {v1, v6, v2}, LGj/l;-><init>(Ljava/lang/Object;I)V

    .line 128
    .line 129
    .line 130
    iput-object v4, p0, LSb/A4$a;->d:Ljava/lang/Object;

    .line 131
    .line 132
    iput-object v4, p0, LSb/A4$a;->a:Lkotlin/jvm/internal/C;

    .line 133
    .line 134
    iput-object v4, p0, LSb/A4$a;->b:Lkotlin/jvm/internal/B;

    .line 135
    .line 136
    iput v3, p0, LSb/A4$a;->c:I

    .line 137
    .line 138
    iget-wide v7, p1, Li1/x;->a:J

    .line 139
    .line 140
    invoke-static {v5, v7, v8, v1, p0}, LO/S;->g(Li1/c;JLoi/l;Lgi/a;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    if-ne p1, v0, :cond_6

    .line 145
    .line 146
    :goto_2
    return-object v0

    .line 147
    :cond_6
    :goto_3
    new-instance p1, LSb/A4$a$a;

    .line 148
    .line 149
    invoke-direct {p1, v6, v4}, LSb/A4$a$a;-><init>(LO/p;Lkotlin/coroutines/Continuation;)V

    .line 150
    .line 151
    .line 152
    iget-object p0, p0, LSb/A4$a;->f:LNj/G;

    .line 153
    .line 154
    invoke-static {p0, v4, v4, p1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 155
    .line 156
    .line 157
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    .line 159
    return-object p0
.end method
