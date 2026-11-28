.class public final LUa/X$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUa/X;->c(Loi/a;Loi/a;ZLz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LUa/X$b$a;
    }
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
    c = "com.apple.android.music.shaders.ui.background.PlaylistEditBackgroundKt$PlaylistEditBackground$1$1"
    f = "PlaylistEditBackground.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Z

.field public final synthetic d:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz0/t0;ZLI/c;LI/c;LI/c;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUa/X$b;->b:Lz0/t0;

    .line 2
    .line 3
    iput-boolean p2, p0, LUa/X$b;->c:Z

    .line 4
    .line 5
    iput-object p3, p0, LUa/X$b;->d:LI/c;

    .line 6
    .line 7
    iput-object p4, p0, LUa/X$b;->e:LI/c;

    .line 8
    .line 9
    iput-object p5, p0, LUa/X$b;->f:LI/c;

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
    new-instance v0, LUa/X$b;

    .line 2
    .line 3
    iget-object v1, p0, LUa/X$b;->b:Lz0/t0;

    .line 4
    .line 5
    iget-boolean v2, p0, LUa/X$b;->c:Z

    .line 6
    .line 7
    iget-object v3, p0, LUa/X$b;->d:LI/c;

    .line 8
    .line 9
    iget-object v4, p0, LUa/X$b;->e:LI/c;

    .line 10
    .line 11
    iget-object v5, p0, LUa/X$b;->f:LI/c;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, LUa/X$b;-><init>(Lz0/t0;ZLI/c;LI/c;LI/c;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, LUa/X$b;->a:Ljava/lang/Object;

    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, LUa/X$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LUa/X$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LUa/X$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LUa/X$b;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LNj/G;

    .line 9
    .line 10
    iget-object v0, p0, LUa/X$b;->b:Lz0/t0;

    .line 11
    .line 12
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, LTa/a;

    .line 17
    .line 18
    iget-object v1, v1, LTa/a;->b:LTa/c;

    .line 19
    .line 20
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    iget-boolean v1, p0, LUa/X$b;->c:Z

    .line 24
    .line 25
    if-eqz v1, :cond_3

    .line 26
    .line 27
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, LTa/a;

    .line 32
    .line 33
    iget-object v0, v0, LTa/a;->b:LTa/c;

    .line 34
    .line 35
    sget-object v1, LUa/X$b$a;->a:[I

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    aget v0, v1, v0

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    const-string v2, "translationYAnimatable"

    .line 45
    .line 46
    const-string v3, "rotationAnimatable"

    .line 47
    .line 48
    const-string v4, "scaleAnimatable"

    .line 49
    .line 50
    const-string v5, "<this>"

    .line 51
    .line 52
    iget-object v6, p0, LUa/X$b;->f:LI/c;

    .line 53
    .line 54
    iget-object v7, p0, LUa/X$b;->e:LI/c;

    .line 55
    .line 56
    iget-object p0, p0, LUa/X$b;->d:LI/c;

    .line 57
    .line 58
    const/4 v8, 0x2

    .line 59
    if-eq v0, v1, :cond_1

    .line 60
    .line 61
    if-ne v0, v8, :cond_0

    .line 62
    .line 63
    sget-object v0, LUa/X;->a:Lz0/T;

    .line 64
    .line 65
    invoke-static {p1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, LI/c;->d()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Ljava/lang/Number;

    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    invoke-static {p0, v0, p1}, LL0/a;->p(LI/c;FLNj/G;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v6}, LI/c;->d()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    check-cast p0, Ljava/lang/Number;

    .line 95
    .line 96
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    invoke-static {v6, p0, p1}, LL0/a;->p(LI/c;FLNj/G;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v7}, LI/c;->d()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    check-cast p0, Ljava/lang/Number;

    .line 108
    .line 109
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 110
    .line 111
    .line 112
    move-result p0

    .line 113
    invoke-static {v7, p0, p1}, LL0/a;->p(LI/c;FLNj/G;)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_0
    new-instance p0, Lai/n;

    .line 118
    .line 119
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 120
    .line 121
    .line 122
    throw p0

    .line 123
    :cond_1
    sget-object v0, LUa/X;->a:Lz0/T;

    .line 124
    .line 125
    invoke-static {p1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    sget-object v0, LI/D;->d:LI/C;

    .line 138
    .line 139
    const v1, 0x124f8

    .line 140
    .line 141
    .line 142
    const/4 v2, 0x0

    .line 143
    invoke-static {v1, v2, v0, v8}, LI/m;->f(IILI/B;I)LI/R0;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    sget-object v4, LI/h0;->Reverse:LI/h0;

    .line 148
    .line 149
    const/4 v5, 0x4

    .line 150
    invoke-static {v3, v4, v5}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    const v9, 0x3f99999a    # 1.2f

    .line 155
    .line 156
    .line 157
    invoke-static {p0, v9, v3, p1}, LL0/a;->o(LI/c;FLI/l;LNj/G;)LNj/J0;

    .line 158
    .line 159
    .line 160
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 161
    .line 162
    if-nez p0, :cond_2

    .line 163
    .line 164
    const/high16 p0, 0x3f800000    # 1.0f

    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_2
    const/high16 p0, -0x40800000    # -1.0f

    .line 168
    .line 169
    :goto_0
    int-to-float v1, v1

    .line 170
    const v3, 0x3fcccccd    # 1.6f

    .line 171
    .line 172
    .line 173
    div-float/2addr v1, v3

    .line 174
    float-to-int v1, v1

    .line 175
    sget-object v3, LI/D;->c:LI/w;

    .line 176
    .line 177
    invoke-static {v1, v2, v3, v8}, LI/m;->f(IILI/B;I)LI/R0;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-static {v3, v4, v5}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-static {v6, p0, v3, p1}, LL0/a;->o(LI/c;FLI/l;LNj/G;)LNj/J0;

    .line 186
    .line 187
    .line 188
    invoke-static {v1, v2, v0, v8}, LI/m;->f(IILI/B;I)LI/R0;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-static {p0, v4, v5}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    const/high16 v0, 0x43b40000    # 360.0f

    .line 197
    .line 198
    invoke-static {v7, v0, p0, p1}, LL0/a;->o(LI/c;FLI/l;LNj/G;)LNj/J0;

    .line 199
    .line 200
    .line 201
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 202
    .line 203
    return-object p0
.end method
