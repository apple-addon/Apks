.class public final LUb/l;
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
    c = "com.apple.android.music.ui.component.effects.AnimatedTextEffectsKt$AnimatedTextReveal$1$1"
    f = "AnimatedTextEffects.kt"
    l = {
        0xef
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic H:F

.field public a:I

.field public b:I

.field public c:I

.field public d:F

.field public e:Ljava/util/List;

.field public f:Loi/a;

.field public g:Lz0/r0;

.field public h:Ljava/util/Iterator;

.field public j:I

.field public final synthetic k:Z

.field public final synthetic l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz1/c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic x:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic y:Lz0/r0;


# direct methods
.method public constructor <init>(ZLjava/util/List;Loi/a;Lz0/r0;FLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/List<",
            "Lz1/c;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/r0;",
            "F",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LUb/l;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, LUb/l;->k:Z

    .line 2
    .line 3
    iput-object p2, p0, LUb/l;->l:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, LUb/l;->x:Loi/a;

    .line 6
    .line 7
    iput-object p4, p0, LUb/l;->y:Lz0/r0;

    .line 8
    .line 9
    iput p5, p0, LUb/l;->H:F

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, LUb/l;

    .line 2
    .line 3
    iget-object v4, p0, LUb/l;->y:Lz0/r0;

    .line 4
    .line 5
    iget v5, p0, LUb/l;->H:F

    .line 6
    .line 7
    iget-boolean v1, p0, LUb/l;->k:Z

    .line 8
    .line 9
    iget-object v2, p0, LUb/l;->l:Ljava/util/List;

    .line 10
    .line 11
    iget-object v3, p0, LUb/l;->x:Loi/a;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, LUb/l;-><init>(ZLjava/util/List;Loi/a;Lz0/r0;FLkotlin/coroutines/Continuation;)V

    .line 15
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
    invoke-virtual {p0, p1, p2}, LUb/l;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LUb/l;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LUb/l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LUb/l;->j:I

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
    iget v1, p0, LUb/l;->c:I

    .line 11
    .line 12
    iget v3, p0, LUb/l;->b:I

    .line 13
    .line 14
    iget v4, p0, LUb/l;->d:F

    .line 15
    .line 16
    iget v5, p0, LUb/l;->a:I

    .line 17
    .line 18
    iget-object v6, p0, LUb/l;->h:Ljava/util/Iterator;

    .line 19
    .line 20
    iget-object v7, p0, LUb/l;->g:Lz0/r0;

    .line 21
    .line 22
    iget-object v8, p0, LUb/l;->f:Loi/a;

    .line 23
    .line 24
    iget-object v9, p0, LUb/l;->e:Ljava/util/List;

    .line 25
    .line 26
    check-cast v9, Ljava/util/List;

    .line 27
    .line 28
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 35
    .line 36
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p0

    .line 40
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-boolean p1, p0, LUb/l;->k:Z

    .line 44
    .line 45
    iget-object v1, p0, LUb/l;->x:Loi/a;

    .line 46
    .line 47
    iget-object v3, p0, LUb/l;->l:Ljava/util/List;

    .line 48
    .line 49
    iget-object v4, p0, LUb/l;->y:Lz0/r0;

    .line 50
    .line 51
    if-eqz p1, :cond_5

    .line 52
    .line 53
    invoke-interface {v4}, Lz0/r0;->p()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    move-object v5, v3

    .line 58
    check-cast v5, Ljava/lang/Iterable;

    .line 59
    .line 60
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    iget v6, p0, LUb/l;->H:F

    .line 65
    .line 66
    const/4 v7, 0x0

    .line 67
    move-object v8, v1

    .line 68
    move-object v9, v3

    .line 69
    move v1, v7

    .line 70
    move-object v7, v4

    .line 71
    move v4, v6

    .line 72
    move-object v6, v5

    .line 73
    move v5, p1

    .line 74
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_6

    .line 79
    .line 80
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    add-int/lit8 v3, v1, 0x1

    .line 85
    .line 86
    if-ltz v1, :cond_4

    .line 87
    .line 88
    check-cast p1, Lz1/c;

    .line 89
    .line 90
    if-lt v1, v5, :cond_3

    .line 91
    .line 92
    const-wide/16 v10, 0xfa

    .line 93
    .line 94
    long-to-float p1, v10

    .line 95
    mul-float/2addr p1, v4

    .line 96
    float-to-long v10, p1

    .line 97
    move-object p1, v9

    .line 98
    check-cast p1, Ljava/util/List;

    .line 99
    .line 100
    iput-object p1, p0, LUb/l;->e:Ljava/util/List;

    .line 101
    .line 102
    iput-object v8, p0, LUb/l;->f:Loi/a;

    .line 103
    .line 104
    iput-object v7, p0, LUb/l;->g:Lz0/r0;

    .line 105
    .line 106
    iput-object v6, p0, LUb/l;->h:Ljava/util/Iterator;

    .line 107
    .line 108
    iput v5, p0, LUb/l;->a:I

    .line 109
    .line 110
    iput v4, p0, LUb/l;->d:F

    .line 111
    .line 112
    iput v3, p0, LUb/l;->b:I

    .line 113
    .line 114
    iput v1, p0, LUb/l;->c:I

    .line 115
    .line 116
    iput v2, p0, LUb/l;->j:I

    .line 117
    .line 118
    invoke-static {v10, v11, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-ne p1, v0, :cond_2

    .line 123
    .line 124
    return-object v0

    .line 125
    :cond_2
    :goto_1
    add-int/lit8 p1, v1, 0x1

    .line 126
    .line 127
    invoke-interface {v7, p1}, Lz0/r0;->f(I)V

    .line 128
    .line 129
    .line 130
    invoke-static {v9}, Lbi/o;->s(Ljava/util/List;)I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    if-ne v1, p1, :cond_3

    .line 135
    .line 136
    if-eqz v8, :cond_3

    .line 137
    .line 138
    invoke-interface {v8}, Loi/a;->invoke()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    :cond_3
    move v1, v3

    .line 142
    goto :goto_0

    .line 143
    :cond_4
    invoke-static {}, Lbi/o;->z()V

    .line 144
    .line 145
    .line 146
    const/4 p0, 0x0

    .line 147
    throw p0

    .line 148
    :cond_5
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 149
    .line 150
    .line 151
    move-result p0

    .line 152
    invoke-interface {v4, p0}, Lz0/r0;->f(I)V

    .line 153
    .line 154
    .line 155
    if-eqz v1, :cond_6

    .line 156
    .line 157
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 161
    .line 162
    return-object p0
.end method
