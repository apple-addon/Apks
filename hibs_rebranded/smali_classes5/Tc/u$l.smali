.class public final LTc/u$l;
.super Lmc/o;
.source "SourceFile"

# interfaces
.implements Lyc/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LTc/u;->p(LTc/F;Ljc/g;Lyc/q;)LTc/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lmc/o;",
        "Lyc/p<",
        "LTc/D<",
        "Ljava/lang/Object;",
        ">;",
        "Ljc/d<",
        "-",
        "Lac/T0;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lmc/f;
    c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1"
    f = "Deprecated.kt"
    i = {
        0x0,
        0x0,
        0x1,
        0x1,
        0x1,
        0x2,
        0x2
    }
    l = {
        0xd3,
        0xd4,
        0xd4
    }
    m = "invokeSuspend"
    n = {
        "$this$produce",
        "index",
        "$this$produce",
        "e",
        "index",
        "$this$produce",
        "index"
    }
    s = {
        "L$0",
        "I$0",
        "L$0",
        "L$2",
        "I$0",
        "L$0",
        "I$0"
    }
.end annotation


# instance fields
.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:I

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LTc/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTc/F<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Lyc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/q<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            "Ljc/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LTc/F;Lyc/q;Ljc/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTc/F<",
            "Ljava/lang/Object;",
            ">;",
            "Lyc/q<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            "-",
            "Ljc/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-",
            "LTc/u$l;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LTc/u$l;->g:LTc/F;

    .line 2
    .line 3
    iput-object p2, p0, LTc/u$l;->h:Lyc/q;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lmc/o;-><init>(ILjc/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Ljc/d;)Ljc/d;
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljc/d<",
            "*>;)",
            "Ljc/d<",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, LTc/u$l;

    .line 2
    .line 3
    iget-object v1, p0, LTc/u$l;->g:LTc/F;

    .line 4
    .line 5
    iget-object v2, p0, LTc/u$l;->h:Lyc/q;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, LTc/u$l;-><init>(LTc/F;Lyc/q;Ljc/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LTc/u$l;->f:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LTc/D;

    .line 2
    .line 3
    check-cast p2, Ljc/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LTc/u$l;->p(LTc/D;Ljc/d;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LTc/u$l;->e:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x3

    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v5, :cond_2

    .line 14
    .line 15
    if-eq v1, v4, :cond_1

    .line 16
    .line 17
    if-ne v1, v3, :cond_0

    .line 18
    .line 19
    iget v1, p0, LTc/u$l;->d:I

    .line 20
    .line 21
    iget-object v6, p0, LTc/u$l;->b:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v6, LTc/n;

    .line 24
    .line 25
    iget-object v7, p0, LTc/u$l;->f:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v7, LTc/D;

    .line 28
    .line 29
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 36
    .line 37
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p1

    .line 41
    :cond_1
    iget v1, p0, LTc/u$l;->d:I

    .line 42
    .line 43
    iget-object v6, p0, LTc/u$l;->c:Ljava/lang/Object;

    .line 44
    .line 45
    iget-object v7, p0, LTc/u$l;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v7, LTc/n;

    .line 48
    .line 49
    iget-object v8, p0, LTc/u$l;->f:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v8, LTc/D;

    .line 52
    .line 53
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    move-object v10, v7

    .line 57
    move-object v7, v6

    .line 58
    move-object v6, v10

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    iget v1, p0, LTc/u$l;->d:I

    .line 61
    .line 62
    iget-object v6, p0, LTc/u$l;->b:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v6, LTc/n;

    .line 65
    .line 66
    iget-object v7, p0, LTc/u$l;->f:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v7, LTc/D;

    .line 69
    .line 70
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, LTc/u$l;->f:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p1, LTc/D;

    .line 80
    .line 81
    iget-object v1, p0, LTc/u$l;->g:LTc/F;

    .line 82
    .line 83
    invoke-interface {v1}, LTc/F;->iterator()LTc/n;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    const/4 v6, 0x0

    .line 88
    move-object v7, p1

    .line 89
    move-object v6, v1

    .line 90
    const/4 v1, 0x0

    .line 91
    :goto_0
    iput-object v7, p0, LTc/u$l;->f:Ljava/lang/Object;

    .line 92
    .line 93
    iput-object v6, p0, LTc/u$l;->b:Ljava/lang/Object;

    .line 94
    .line 95
    iput-object v2, p0, LTc/u$l;->c:Ljava/lang/Object;

    .line 96
    .line 97
    iput v1, p0, LTc/u$l;->d:I

    .line 98
    .line 99
    iput v5, p0, LTc/u$l;->e:I

    .line 100
    .line 101
    invoke-interface {v6, p0}, LTc/n;->a(Ljc/d;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    if-ne p1, v0, :cond_4

    .line 106
    .line 107
    return-object v0

    .line 108
    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_7

    .line 115
    .line 116
    invoke-interface {v6}, LTc/n;->next()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    iget-object v8, p0, LTc/u$l;->h:Lyc/q;

    .line 121
    .line 122
    add-int/lit8 v9, v1, 0x1

    .line 123
    .line 124
    invoke-static {v1}, Lmc/b;->f(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    iput-object v7, p0, LTc/u$l;->f:Ljava/lang/Object;

    .line 129
    .line 130
    iput-object v6, p0, LTc/u$l;->b:Ljava/lang/Object;

    .line 131
    .line 132
    iput-object p1, p0, LTc/u$l;->c:Ljava/lang/Object;

    .line 133
    .line 134
    iput v9, p0, LTc/u$l;->d:I

    .line 135
    .line 136
    iput v4, p0, LTc/u$l;->e:I

    .line 137
    .line 138
    invoke-interface {v8, v1, p1, p0}, Lyc/q;->N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    if-ne v1, v0, :cond_5

    .line 143
    .line 144
    return-object v0

    .line 145
    :cond_5
    move-object v8, v7

    .line 146
    move-object v7, p1

    .line 147
    move-object p1, v1

    .line 148
    move v1, v9

    .line 149
    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    .line 150
    .line 151
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_6

    .line 156
    .line 157
    iput-object v8, p0, LTc/u$l;->f:Ljava/lang/Object;

    .line 158
    .line 159
    iput-object v6, p0, LTc/u$l;->b:Ljava/lang/Object;

    .line 160
    .line 161
    iput-object v2, p0, LTc/u$l;->c:Ljava/lang/Object;

    .line 162
    .line 163
    iput v1, p0, LTc/u$l;->d:I

    .line 164
    .line 165
    iput v3, p0, LTc/u$l;->e:I

    .line 166
    .line 167
    invoke-interface {v8, v7, p0}, LTc/G;->b(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    if-ne p1, v0, :cond_6

    .line 172
    .line 173
    return-object v0

    .line 174
    :cond_6
    move-object v7, v8

    .line 175
    goto :goto_0

    .line 176
    :cond_7
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 177
    .line 178
    return-object p1
.end method

.method public final p(LTc/D;Ljc/d;)Ljava/lang/Object;
    .locals 0
    .param p1    # LTc/D;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTc/D<",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LTc/u$l;->create(Ljava/lang/Object;Ljc/d;)Ljc/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LTc/u$l;

    .line 6
    .line 7
    sget-object p2, Lac/T0;->a:Lac/T0;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LTc/u$l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
