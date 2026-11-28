.class public final LVi/u;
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
    iput p2, p0, LVi/u;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LVi/u;->b:Ljava/lang/Object;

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
    .locals 4

    .line 1
    iget v0, p0, LVi/u;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ldj/f;

    .line 7
    .line 8
    const-string v0, "it"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LVi/u;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Lsj/q$b;

    .line 16
    .line 17
    iget-object v0, p0, Lsj/q$b;->b:Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    sget-object v1, LYi/m;->X:LYi/m$a;

    .line 20
    .line 21
    const-string v2, "PARSER"

    .line 22
    .line 23
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, [B

    .line 31
    .line 32
    iget-object p0, p0, Lsj/q$b;->i:Lsj/q;

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    new-instance v2, Ljava/io/ByteArrayInputStream;

    .line 37
    .line 38
    invoke-direct {v2, v0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lsj/q$b$a;

    .line 42
    .line 43
    invoke-direct {v0, v1, v2, p0}, Lsj/q$b$a;-><init>(Lej/b;Ljava/io/ByteArrayInputStream;Lsj/q;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v0}, LFj/p;->w(Loi/a;)LFj/i;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {v0}, LFj/t;->M(LFj/i;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Ljava/util/Collection;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 58
    .line 59
    :goto_0
    move-object v1, v0

    .line 60
    check-cast v1, Ljava/lang/Iterable;

    .line 61
    .line 62
    new-instance v2, Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_1

    .line 80
    .line 81
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, LYi/m;

    .line 86
    .line 87
    iget-object v3, p0, Lsj/q;->b:Lqj/n;

    .line 88
    .line 89
    iget-object v3, v3, Lqj/n;->i:Lqj/E;

    .line 90
    .line 91
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3, v1}, Lqj/E;->f(LYi/m;)Lsj/u;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_1
    invoke-virtual {p0, p1, v2}, Lsj/q;->k(Ldj/f;Ljava/util/ArrayList;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v2}, LB3/h;->h(Ljava/util/ArrayList;)Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    check-cast p0, Ljava/util/Collection;

    .line 110
    .line 111
    return-object p0

    .line 112
    :pswitch_0
    check-cast p1, Luj/d0;

    .line 113
    .line 114
    const-string v0, "it"

    .line 115
    .line 116
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {p1}, Luj/d0;->b()Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_2

    .line 124
    .line 125
    const-string p0, "*"

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_2
    invoke-interface {p1}, Luj/d0;->getType()Luj/z;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    const-string v1, "getType(...)"

    .line 133
    .line 134
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    iget-object p0, p0, LVi/u;->b:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast p0, Lfj/q;

    .line 140
    .line 141
    invoke-virtual {p0, v0}, Lfj/q;->Y(Luj/z;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-interface {p1}, Luj/d0;->c()Luj/p0;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    sget-object v1, Luj/p0;->INVARIANT:Luj/p0;

    .line 150
    .line 151
    if-ne v0, v1, :cond_3

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 157
    .line 158
    .line 159
    invoke-interface {p1}, Luj/d0;->c()Luj/p0;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const/16 p1, 0x20

    .line 167
    .line 168
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    :goto_2
    return-object p0

    .line 179
    :pswitch_1
    check-cast p1, LVi/Z$a$a;

    .line 180
    .line 181
    const-string v0, "$this$function"

    .line 182
    .line 183
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    sget-object v0, LVi/Q;->b:LVi/h;

    .line 187
    .line 188
    filled-new-array {v0}, [LVi/h;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    iget-object p0, p0, LVi/u;->b:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast p0, Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {p1, p0, v0}, LVi/Z$a$a;->b(Ljava/lang/String;[LVi/h;)V

    .line 197
    .line 198
    .line 199
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 200
    .line 201
    return-object p0

    .line 202
    nop

    .line 203
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
