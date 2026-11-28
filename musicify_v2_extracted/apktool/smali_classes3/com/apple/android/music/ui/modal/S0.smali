.class public final Lcom/apple/android/music/ui/modal/S0;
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
    c = "com.apple.android.music.ui.modal.PinDialogKt$PinDialog$3$1"
    f = "PinDialog.kt"
    l = {
        0x7a,
        0x7b,
        0x7d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:LI/c;

.field public d:F

.field public e:I

.field public final synthetic f:Z

.field public final synthetic g:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:F


# direct methods
.method public constructor <init>(ZLI/c;FLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;F",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/ui/modal/S0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/ui/modal/S0;->f:Z

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/S0;->g:LI/c;

    .line 4
    .line 5
    iput p3, p0, Lcom/apple/android/music/ui/modal/S0;->h:F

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
    new-instance p1, Lcom/apple/android/music/ui/modal/S0;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/ui/modal/S0;->h:F

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/apple/android/music/ui/modal/S0;->f:Z

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/S0;->g:LI/c;

    .line 8
    .line 9
    invoke-direct {p1, v1, p0, v0, p2}, Lcom/apple/android/music/ui/modal/S0;-><init>(ZLI/c;FLkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/ui/modal/S0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/ui/modal/S0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/ui/modal/S0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v0, v4, Lcom/apple/android/music/ui/modal/S0;->e:I

    .line 6
    .line 7
    const/4 v7, 0x3

    .line 8
    const/16 v8, 0x32

    .line 9
    .line 10
    const/4 v9, 0x1

    .line 11
    const/4 v10, 0x0

    .line 12
    const/4 v11, 0x2

    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    if-eq v0, v9, :cond_2

    .line 16
    .line 17
    if-eq v0, v11, :cond_1

    .line 18
    .line 19
    if-ne v0, v7, :cond_0

    .line 20
    .line 21
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_4

    .line 25
    .line 26
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_1
    iget v0, v4, Lcom/apple/android/music/ui/modal/S0;->b:I

    .line 35
    .line 36
    iget v1, v4, Lcom/apple/android/music/ui/modal/S0;->d:F

    .line 37
    .line 38
    iget v2, v4, Lcom/apple/android/music/ui/modal/S0;->a:I

    .line 39
    .line 40
    iget-object v3, v4, Lcom/apple/android/music/ui/modal/S0;->c:LI/c;

    .line 41
    .line 42
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    move v13, v1

    .line 46
    move v12, v2

    .line 47
    goto/16 :goto_2

    .line 48
    .line 49
    :cond_2
    iget v0, v4, Lcom/apple/android/music/ui/modal/S0;->b:I

    .line 50
    .line 51
    iget v1, v4, Lcom/apple/android/music/ui/modal/S0;->d:F

    .line 52
    .line 53
    iget v2, v4, Lcom/apple/android/music/ui/modal/S0;->a:I

    .line 54
    .line 55
    iget-object v3, v4, Lcom/apple/android/music/ui/modal/S0;->c:LI/c;

    .line 56
    .line 57
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    move v14, v0

    .line 61
    move v13, v1

    .line 62
    move v12, v2

    .line 63
    move-object v0, v3

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-boolean v0, v4, Lcom/apple/android/music/ui/modal/S0;->f:Z

    .line 69
    .line 70
    if-eqz v0, :cond_7

    .line 71
    .line 72
    const/4 v0, 0x4

    .line 73
    iget-object v1, v4, Lcom/apple/android/music/ui/modal/S0;->g:LI/c;

    .line 74
    .line 75
    iget v2, v4, Lcom/apple/android/music/ui/modal/S0;->h:F

    .line 76
    .line 77
    move v12, v0

    .line 78
    move-object v0, v1

    .line 79
    move v13, v2

    .line 80
    move v14, v10

    .line 81
    :goto_0
    if-ge v14, v12, :cond_6

    .line 82
    .line 83
    new-instance v1, Ljava/lang/Float;

    .line 84
    .line 85
    invoke-direct {v1, v13}, Ljava/lang/Float;-><init>(F)V

    .line 86
    .line 87
    .line 88
    sget-object v2, LI/D;->d:LI/C;

    .line 89
    .line 90
    invoke-static {v8, v10, v2, v11}, LI/m;->f(IILI/B;I)LI/R0;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    iput-object v0, v4, Lcom/apple/android/music/ui/modal/S0;->c:LI/c;

    .line 95
    .line 96
    iput v12, v4, Lcom/apple/android/music/ui/modal/S0;->a:I

    .line 97
    .line 98
    iput v13, v4, Lcom/apple/android/music/ui/modal/S0;->d:F

    .line 99
    .line 100
    iput v14, v4, Lcom/apple/android/music/ui/modal/S0;->b:I

    .line 101
    .line 102
    iput v9, v4, Lcom/apple/android/music/ui/modal/S0;->e:I

    .line 103
    .line 104
    const/4 v3, 0x0

    .line 105
    const/16 v5, 0xc

    .line 106
    .line 107
    invoke-static/range {v0 .. v5}, LI/c;->c(LI/c;Ljava/lang/Object;LI/l;Loi/l;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    if-ne v1, v6, :cond_4

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_4
    :goto_1
    neg-float v1, v13

    .line 115
    new-instance v2, Ljava/lang/Float;

    .line 116
    .line 117
    invoke-direct {v2, v1}, Ljava/lang/Float;-><init>(F)V

    .line 118
    .line 119
    .line 120
    sget-object v1, LI/D;->d:LI/C;

    .line 121
    .line 122
    invoke-static {v8, v10, v1, v11}, LI/m;->f(IILI/B;I)LI/R0;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    iput-object v0, v4, Lcom/apple/android/music/ui/modal/S0;->c:LI/c;

    .line 127
    .line 128
    iput v12, v4, Lcom/apple/android/music/ui/modal/S0;->a:I

    .line 129
    .line 130
    iput v13, v4, Lcom/apple/android/music/ui/modal/S0;->d:F

    .line 131
    .line 132
    iput v14, v4, Lcom/apple/android/music/ui/modal/S0;->b:I

    .line 133
    .line 134
    iput v11, v4, Lcom/apple/android/music/ui/modal/S0;->e:I

    .line 135
    .line 136
    const/4 v3, 0x0

    .line 137
    const/16 v5, 0xc

    .line 138
    .line 139
    move-object v15, v2

    .line 140
    move-object v2, v1

    .line 141
    move-object v1, v15

    .line 142
    invoke-static/range {v0 .. v5}, LI/c;->c(LI/c;Ljava/lang/Object;LI/l;Loi/l;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    if-ne v1, v6, :cond_5

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_5
    move-object v3, v0

    .line 150
    move v0, v14

    .line 151
    :goto_2
    add-int/lit8 v14, v0, 0x1

    .line 152
    .line 153
    move-object v0, v3

    .line 154
    goto :goto_0

    .line 155
    :cond_6
    new-instance v1, Ljava/lang/Float;

    .line 156
    .line 157
    const/4 v0, 0x0

    .line 158
    invoke-direct {v1, v0}, Ljava/lang/Float;-><init>(F)V

    .line 159
    .line 160
    .line 161
    sget-object v0, LI/D;->d:LI/C;

    .line 162
    .line 163
    invoke-static {v8, v10, v0, v11}, LI/m;->f(IILI/B;I)LI/R0;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    const/4 v0, 0x0

    .line 168
    iput-object v0, v4, Lcom/apple/android/music/ui/modal/S0;->c:LI/c;

    .line 169
    .line 170
    iput v7, v4, Lcom/apple/android/music/ui/modal/S0;->e:I

    .line 171
    .line 172
    const/4 v3, 0x0

    .line 173
    const/16 v5, 0xc

    .line 174
    .line 175
    iget-object v0, v4, Lcom/apple/android/music/ui/modal/S0;->g:LI/c;

    .line 176
    .line 177
    invoke-static/range {v0 .. v5}, LI/c;->c(LI/c;Ljava/lang/Object;LI/l;Loi/l;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    if-ne v0, v6, :cond_7

    .line 182
    .line 183
    :goto_3
    return-object v6

    .line 184
    :cond_7
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 185
    .line 186
    return-object v0
.end method
