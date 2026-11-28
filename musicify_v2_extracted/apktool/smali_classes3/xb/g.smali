.class public final Lxb/g;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lxb/g;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lxb/g;->a:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/ArrayList;Lxb/a;Lgi/c;)Ljava/lang/Enum;
    .locals 8

    .line 1
    instance-of v0, p3, Lxb/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lxb/f;

    .line 7
    .line 8
    iget v1, v0, Lxb/f;->j:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lxb/f;->j:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lxb/f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lxb/f;-><init>(Lxb/g;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lxb/f;->g:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lxb/f;->j:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lxb/f;->f:Lxb/d;

    .line 37
    .line 38
    iget-object p1, v0, Lxb/f;->e:Ljava/util/Iterator;

    .line 39
    .line 40
    iget-object p2, v0, Lxb/f;->d:Lkotlin/jvm/internal/B;

    .line 41
    .line 42
    iget-object v2, v0, Lxb/f;->c:Lxb/a;

    .line 43
    .line 44
    iget-object v4, v0, Lxb/f;->b:Ljava/util/List;

    .line 45
    .line 46
    check-cast v4, Ljava/util/List;

    .line 47
    .line 48
    iget-object v5, v0, Lxb/f;->a:Lxb/g;

    .line 49
    .line 50
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    move-object v7, v4

    .line 54
    move-object v4, p0

    .line 55
    move-object p0, v5

    .line 56
    move-object v5, v0

    .line 57
    move-object v0, p2

    .line 58
    move-object p2, v7

    .line 59
    goto :goto_2

    .line 60
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0

    .line 68
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    new-instance p3, Lkotlin/jvm/internal/B;

    .line 72
    .line 73
    invoke-direct {p3}, Lkotlin/jvm/internal/B;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    move-object v7, p2

    .line 81
    move-object p2, p1

    .line 82
    move-object p1, v2

    .line 83
    move-object v2, v0

    .line 84
    move-object v0, v7

    .line 85
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_7

    .line 90
    .line 91
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    check-cast v4, Lxb/d;

    .line 96
    .line 97
    iput-object p0, v2, Lxb/f;->a:Lxb/g;

    .line 98
    .line 99
    move-object v5, p2

    .line 100
    check-cast v5, Ljava/util/List;

    .line 101
    .line 102
    iput-object v5, v2, Lxb/f;->b:Ljava/util/List;

    .line 103
    .line 104
    iput-object v0, v2, Lxb/f;->c:Lxb/a;

    .line 105
    .line 106
    iput-object p3, v2, Lxb/f;->d:Lkotlin/jvm/internal/B;

    .line 107
    .line 108
    iput-object p1, v2, Lxb/f;->e:Ljava/util/Iterator;

    .line 109
    .line 110
    iput-object v4, v2, Lxb/f;->f:Lxb/d;

    .line 111
    .line 112
    iput v3, v2, Lxb/f;->j:I

    .line 113
    .line 114
    invoke-interface {v4, v0, v2}, Lxb/d;->a(Lxb/a;Lgi/c;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    if-ne v5, v1, :cond_3

    .line 119
    .line 120
    return-object v1

    .line 121
    :cond_3
    move-object v7, v0

    .line 122
    move-object v0, p3

    .line 123
    move-object p3, v5

    .line 124
    move-object v5, v2

    .line 125
    move-object v2, v7

    .line 126
    :goto_2
    check-cast p3, Lxb/d$a;

    .line 127
    .line 128
    iget-object v6, p0, Lxb/g;->a:Ljava/lang/String;

    .line 129
    .line 130
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    iget-object v6, v2, Lxb/a;->e:Lcom/apple/android/music/commerce/fragments/J;

    .line 137
    .line 138
    if-eqz v6, :cond_4

    .line 139
    .line 140
    invoke-virtual {v6, v4, p3}, Lcom/apple/android/music/commerce/fragments/J;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    :cond_4
    sget-object v6, Lxb/d$a;->Failure:Lxb/d$a;

    .line 144
    .line 145
    if-ne p3, v6, :cond_5

    .line 146
    .line 147
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 148
    .line 149
    .line 150
    return-object p3

    .line 151
    :cond_5
    sget-object v6, Lxb/d$a;->ReExecute:Lxb/d$a;

    .line 152
    .line 153
    if-ne p3, v6, :cond_6

    .line 154
    .line 155
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    iput-boolean v3, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 159
    .line 160
    :cond_6
    move-object p3, v0

    .line 161
    move-object v0, v2

    .line 162
    move-object v2, v5

    .line 163
    goto :goto_1

    .line 164
    :cond_7
    iget-boolean p0, p3, Lkotlin/jvm/internal/B;->a:Z

    .line 165
    .line 166
    if-eqz p0, :cond_8

    .line 167
    .line 168
    sget-object p0, Lxb/d$a;->ReExecute:Lxb/d$a;

    .line 169
    .line 170
    return-object p0

    .line 171
    :cond_8
    sget-object p0, Lxb/d$a;->Success:Lxb/d$a;

    .line 172
    .line 173
    return-object p0
.end method
