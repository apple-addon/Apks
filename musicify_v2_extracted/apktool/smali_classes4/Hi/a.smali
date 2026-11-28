.class public final LHi/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LHi/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LHi/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, LHi/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Luj/Y;

    .line 7
    .line 8
    const-string v0, "it"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LHi/a;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Luj/f;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    instance-of p0, p1, Luj/f;

    .line 21
    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    move-object p0, p1

    .line 25
    check-cast p0, Luj/f;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    :goto_0
    if-eqz p0, :cond_1

    .line 30
    .line 31
    iget-object p1, p0, Luj/f;->b:Ltj/i;

    .line 32
    .line 33
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Luj/f$a;

    .line 38
    .line 39
    iget-object p1, p1, Luj/f$a;->a:Ljava/util/Collection;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    invoke-virtual {p0, v0}, Luj/f;->i(Z)Ljava/util/Collection;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Ljava/lang/Iterable;

    .line 47
    .line 48
    invoke-static {p0, p1}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    invoke-interface {p1}, Luj/Y;->b()Ljava/util/Collection;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const-string p1, "getSupertypes(...)"

    .line 58
    .line 59
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :goto_1
    check-cast p0, Ljava/lang/Iterable;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_0
    check-cast p1, Ldj/f;

    .line 66
    .line 67
    const-string v0, "it"

    .line 68
    .line 69
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object p0, p0, LHi/a;->b:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p0, LRi/v;

    .line 75
    .line 76
    invoke-virtual {p0, p1}, LRi/v;->N(Ldj/f;)Ljava/util/ArrayList;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0

    .line 81
    :pswitch_1
    check-cast p1, LUi/x;

    .line 82
    .line 83
    const-string v0, "typeParameter"

    .line 84
    .line 85
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget-object p0, p0, LHi/a;->b:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p0, LQi/j;

    .line 91
    .line 92
    iget-object v0, p0, LQi/j;->d:Ljava/util/LinkedHashMap;

    .line 93
    .line 94
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    check-cast v0, Ljava/lang/Integer;

    .line 99
    .line 100
    if-eqz v0, :cond_2

    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    new-instance v1, LRi/V;

    .line 107
    .line 108
    iget-object v2, p0, LQi/j;->a:LQi/i;

    .line 109
    .line 110
    const-string v3, "<this>"

    .line 111
    .line 112
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    new-instance v3, LQi/i;

    .line 116
    .line 117
    iget-object v4, v2, LQi/i;->a:LQi/c;

    .line 118
    .line 119
    iget-object v2, v2, LQi/i;->c:Ljava/lang/Object;

    .line 120
    .line 121
    invoke-direct {v3, v4, p0, v2}, LQi/i;-><init>(LQi/c;LQi/k;Lai/k;)V

    .line 122
    .line 123
    .line 124
    iget-object v2, p0, LQi/j;->b:LEi/l;

    .line 125
    .line 126
    invoke-interface {v2}, LFi/a;->getAnnotations()LFi/g;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    invoke-static {v3, v4}, LD1/c;->g(LQi/i;LFi/g;)LQi/i;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    iget p0, p0, LQi/j;->c:I

    .line 135
    .line 136
    add-int/2addr p0, v0

    .line 137
    invoke-direct {v1, v3, p1, p0, v2}, LRi/V;-><init>(LQi/i;LUi/x;ILEi/l;)V

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_2
    const/4 v1, 0x0

    .line 142
    :goto_2
    return-object v1

    .line 143
    :pswitch_2
    check-cast p1, Lvj/g;

    .line 144
    .line 145
    iget-object p0, p0, LHi/a;->b:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast p0, LH/h0;

    .line 148
    .line 149
    iget-object p0, p0, LH/h0;->b:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast p0, LHi/d;

    .line 152
    .line 153
    invoke-virtual {p1, p0}, Lvj/g;->f(LEi/k;)V

    .line 154
    .line 155
    .line 156
    iget-object p0, p0, LHi/d;->b:Ltj/i;

    .line 157
    .line 158
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    check-cast p0, Luj/H;

    .line 163
    .line 164
    return-object p0

    .line 165
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
