.class public final Lp0/w;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Landroid/view/textclassifier/TextClassifier;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lz1/W;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2"
    f = "PlatformSelectionBehaviors.android.kt"
    l = {
        0x171,
        0x9f
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:LZj/c;

.field public b:Lp0/x;

.field public c:Ljava/lang/CharSequence;

.field public d:J

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/CharSequence;

.field public final synthetic h:J

.field public final synthetic j:Lp0/x;


# direct methods
.method public constructor <init>(JLjava/lang/CharSequence;Lkotlin/coroutines/Continuation;Lp0/x;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lp0/w;->g:Ljava/lang/CharSequence;

    .line 2
    .line 3
    iput-wide p1, p0, Lp0/w;->h:J

    .line 4
    .line 5
    iput-object p5, p0, Lp0/w;->j:Lp0/x;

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
    new-instance v0, Lp0/w;

    .line 2
    .line 3
    iget-wide v1, p0, Lp0/w;->h:J

    .line 4
    .line 5
    iget-object v5, p0, Lp0/w;->j:Lp0/x;

    .line 6
    .line 7
    iget-object v3, p0, Lp0/w;->g:Ljava/lang/CharSequence;

    .line 8
    .line 9
    move-object v4, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Lp0/w;-><init>(JLjava/lang/CharSequence;Lkotlin/coroutines/Continuation;Lp0/x;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, v0, Lp0/w;->f:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/view/textclassifier/TextClassifier;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp0/w;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lp0/w;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lp0/w;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lp0/w;->e:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget-wide v0, p0, Lp0/w;->d:J

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto/16 :goto_2

    .line 19
    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    iget-wide v0, p0, Lp0/w;->d:J

    .line 29
    .line 30
    iget-object v2, p0, Lp0/w;->c:Ljava/lang/CharSequence;

    .line 31
    .line 32
    iget-object v3, p0, Lp0/w;->b:Lp0/x;

    .line 33
    .line 34
    iget-object v4, p0, Lp0/w;->a:LZj/c;

    .line 35
    .line 36
    iget-object p0, p0, Lp0/w;->f:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Landroid/view/textclassifier/TextSelection;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lp0/w;->f:Ljava/lang/Object;

    .line 48
    .line 49
    move-object v8, p1

    .line 50
    check-cast v8, Landroid/view/textclassifier/TextClassifier;

    .line 51
    .line 52
    new-instance p1, Landroid/view/textclassifier/TextSelection$Request$Builder;

    .line 53
    .line 54
    iget-wide v4, p0, Lp0/w;->h:J

    .line 55
    .line 56
    invoke-static {v4, v5}, Lz1/W;->g(J)I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-static {v4, v5}, Lz1/W;->f(J)I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    iget-object v5, p0, Lp0/w;->g:Ljava/lang/CharSequence;

    .line 65
    .line 66
    invoke-direct {p1, v5, v1, v4}, Landroid/view/textclassifier/TextSelection$Request$Builder;-><init>(Ljava/lang/CharSequence;II)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lp0/w;->j:Lp0/x;

    .line 70
    .line 71
    invoke-virtual {v1}, Lp0/x;->e()Landroid/os/LocaleList;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-virtual {p1, v4}, Landroid/view/textclassifier/TextSelection$Request$Builder;->setDefaultLocales(Landroid/os/LocaleList;)Landroid/view/textclassifier/TextSelection$Request$Builder;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 80
    .line 81
    const/16 v6, 0x1f

    .line 82
    .line 83
    if-lt v4, v6, :cond_3

    .line 84
    .line 85
    invoke-static {p1}, LJ3/c0;->b(Landroid/view/textclassifier/TextSelection$Request$Builder;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    invoke-virtual {p1}, Landroid/view/textclassifier/TextSelection$Request$Builder;->build()Landroid/view/textclassifier/TextSelection$Request;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-interface {v8, p1}, Landroid/view/textclassifier/TextClassifier;->suggestSelection(Landroid/view/textclassifier/TextSelection$Request;)Landroid/view/textclassifier/TextSelection;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, Landroid/view/textclassifier/TextSelection;->getSelectionStartIndex()I

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    invoke-virtual {p1}, Landroid/view/textclassifier/TextSelection;->getSelectionEndIndex()I

    .line 101
    .line 102
    .line 103
    move-result v9

    .line 104
    invoke-static {v7, v9}, LNj/u0;->d(II)J

    .line 105
    .line 106
    .line 107
    move-result-wide v9

    .line 108
    if-lt v4, v6, :cond_5

    .line 109
    .line 110
    invoke-static {p1}, LJ3/d0;->a(Landroid/view/textclassifier/TextSelection;)Landroid/view/textclassifier/TextClassification;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    if-eqz v4, :cond_5

    .line 115
    .line 116
    iput-object p1, p0, Lp0/w;->f:Ljava/lang/Object;

    .line 117
    .line 118
    iget-object v4, v1, Lp0/x;->e:LZj/c;

    .line 119
    .line 120
    iput-object v4, p0, Lp0/w;->a:LZj/c;

    .line 121
    .line 122
    iput-object v1, p0, Lp0/w;->b:Lp0/x;

    .line 123
    .line 124
    iput-object v5, p0, Lp0/w;->c:Ljava/lang/CharSequence;

    .line 125
    .line 126
    iput-wide v9, p0, Lp0/w;->d:J

    .line 127
    .line 128
    iput v3, p0, Lp0/w;->e:I

    .line 129
    .line 130
    invoke-virtual {v4, p0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    if-ne p0, v0, :cond_4

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_4
    move-object p0, p1

    .line 138
    move-object v3, v1

    .line 139
    move-object v2, v5

    .line 140
    move-wide v0, v9

    .line 141
    :goto_0
    const/4 p1, 0x0

    .line 142
    :try_start_0
    new-instance v5, Lp0/e0;

    .line 143
    .line 144
    invoke-static {p0}, LJ3/d0;->a(Landroid/view/textclassifier/TextSelection;)Landroid/view/textclassifier/TextClassification;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    invoke-direct {v5, v2, v0, v1, p0}, Lp0/e0;-><init>(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassification;)V

    .line 152
    .line 153
    .line 154
    iget-object p0, v3, Lp0/x;->g:Lz0/C0;

    .line 155
    .line 156
    invoke-virtual {p0, v5}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 160
    .line 161
    invoke-interface {v4, p1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :catchall_0
    move-exception v0

    .line 166
    move-object p0, v0

    .line 167
    invoke-interface {v4, p1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    throw p0

    .line 171
    :cond_5
    iput-wide v9, p0, Lp0/w;->d:J

    .line 172
    .line 173
    iput v2, p0, Lp0/w;->e:I

    .line 174
    .line 175
    iget-object v4, p0, Lp0/w;->j:Lp0/x;

    .line 176
    .line 177
    iget-object v5, p0, Lp0/w;->g:Ljava/lang/CharSequence;

    .line 178
    .line 179
    move-wide v6, v9

    .line 180
    move-object v9, p0

    .line 181
    invoke-static/range {v4 .. v9}, Lp0/x;->d(Lp0/x;Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;Lgi/c;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    if-ne p0, v0, :cond_6

    .line 186
    .line 187
    :goto_1
    return-object v0

    .line 188
    :cond_6
    move-wide v0, v6

    .line 189
    :goto_2
    new-instance p0, Lz1/W;

    .line 190
    .line 191
    invoke-direct {p0, v0, v1}, Lz1/W;-><init>(J)V

    .line 192
    .line 193
    .line 194
    return-object p0
.end method
