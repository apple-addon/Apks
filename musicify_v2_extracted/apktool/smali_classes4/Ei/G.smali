.class public final LEi/G;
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
    iput p2, p0, LEi/G;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LEi/G;->b:Ljava/lang/Object;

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
    .locals 8

    .line 1
    iget v0, p0, LEi/G;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 7
    .line 8
    const-string v0, "receivedMsg"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LEi/G;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, LNj/l;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_0
    check-cast p1, Ljava/lang/Number;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iget-object p0, p0, LEi/G;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p0, Lqj/N;

    .line 32
    .line 33
    iget-object p0, p0, Lqj/N;->a:Lqj/n;

    .line 34
    .line 35
    iget-object v0, p0, Lqj/n;->b:Laj/c;

    .line 36
    .line 37
    invoke-static {v0, p1}, Lqj/F;->a(Laj/c;I)Ldj/b;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-boolean v0, p1, Ldj/b;->c:Z

    .line 42
    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget-object p0, p0, Lqj/n;->a:Lqj/l;

    .line 47
    .line 48
    iget-object p0, p0, Lqj/l;->b:LEi/D;

    .line 49
    .line 50
    const-string v0, "<this>"

    .line 51
    .line 52
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, p1}, LEi/u;->b(LEi/D;Ldj/b;)LEi/h;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    instance-of p1, p0, LEi/f0;

    .line 60
    .line 61
    if-eqz p1, :cond_1

    .line 62
    .line 63
    check-cast p0, LEi/f0;

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 67
    :goto_1
    return-object p0

    .line 68
    :pswitch_1
    check-cast p1, LVi/Z$a$a;

    .line 69
    .line 70
    const-string v0, "$this$function"

    .line 71
    .line 72
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    sget-object v0, LVi/Q;->b:LVi/h;

    .line 76
    .line 77
    filled-new-array {v0, v0}, [LVi/h;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-object p0, p0, LEi/G;->b:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast p0, Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {p1, p0, v0}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 86
    .line 87
    .line 88
    sget-object p0, Llj/c;->BOOLEAN:Llj/c;

    .line 89
    .line 90
    invoke-virtual {p1, p0}, LVi/Z$a$a;->c(Llj/c;)V

    .line 91
    .line 92
    .line 93
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0

    .line 96
    :pswitch_2
    check-cast p1, Luj/o0;

    .line 97
    .line 98
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-static {p1}, Lg1/c;->l(Luj/z;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_2

    .line 106
    .line 107
    invoke-virtual {p1}, Luj/z;->n0()Luj/Y;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-interface {p1}, Luj/Y;->d()LEi/h;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    instance-of v0, p1, LEi/g0;

    .line 116
    .line 117
    if-eqz v0, :cond_2

    .line 118
    .line 119
    check-cast p1, LEi/g0;

    .line 120
    .line 121
    invoke-interface {p1}, LEi/k;->d()LEi/k;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    iget-object p0, p0, LEi/G;->b:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast p0, LHi/j;

    .line 128
    .line 129
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    if-nez p0, :cond_2

    .line 134
    .line 135
    const/4 p0, 0x1

    .line 136
    goto :goto_2

    .line 137
    :cond_2
    const/4 p0, 0x0

    .line 138
    :goto_2
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    return-object p0

    .line 143
    :pswitch_3
    check-cast p1, LEi/H$a;

    .line 144
    .line 145
    const-string v0, "<destruct>"

    .line 146
    .line 147
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    iget-object v0, p1, LEi/H$a;->a:Ldj/b;

    .line 151
    .line 152
    iget-boolean v1, v0, Ldj/b;->c:Z

    .line 153
    .line 154
    if-nez v1, :cond_5

    .line 155
    .line 156
    invoke-virtual {v0}, Ldj/b;->e()Ldj/b;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    iget-object p1, p1, LEi/H$a;->b:Ljava/util/List;

    .line 161
    .line 162
    iget-object p0, p0, LEi/G;->b:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast p0, LEi/H;

    .line 165
    .line 166
    if-eqz v1, :cond_3

    .line 167
    .line 168
    move-object v2, p1

    .line 169
    check-cast v2, Ljava/lang/Iterable;

    .line 170
    .line 171
    const/4 v3, 0x1

    .line 172
    invoke-static {v2, v3}, Lbi/v;->V(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    invoke-virtual {p0, v1, v2}, LEi/H;->a(Ldj/b;Ljava/util/List;)LEi/e;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    :goto_3
    move-object v4, v1

    .line 181
    goto :goto_4

    .line 182
    :cond_3
    iget-object v1, p0, LEi/H;->c:Ltj/g;

    .line 183
    .line 184
    check-cast v1, Ltj/c$k;

    .line 185
    .line 186
    iget-object v2, v0, Ldj/b;->a:Ldj/c;

    .line 187
    .line 188
    invoke-virtual {v1, v2}, Ltj/c$k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    check-cast v1, LEi/g;

    .line 193
    .line 194
    goto :goto_3

    .line 195
    :goto_4
    invoke-virtual {v0}, Ldj/b;->g()Z

    .line 196
    .line 197
    .line 198
    move-result v6

    .line 199
    new-instance v2, LEi/H$b;

    .line 200
    .line 201
    iget-object v3, p0, LEi/H;->a:Ltj/c;

    .line 202
    .line 203
    invoke-virtual {v0}, Ldj/b;->f()Ldj/f;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    invoke-static {p1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    check-cast p0, Ljava/lang/Integer;

    .line 212
    .line 213
    if-eqz p0, :cond_4

    .line 214
    .line 215
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 216
    .line 217
    .line 218
    move-result p0

    .line 219
    :goto_5
    move v7, p0

    .line 220
    goto :goto_6

    .line 221
    :cond_4
    const/4 p0, 0x0

    .line 222
    goto :goto_5

    .line 223
    :goto_6
    invoke-direct/range {v2 .. v7}, LEi/H$b;-><init>(Ltj/c;LEi/g;Ldj/f;ZI)V

    .line 224
    .line 225
    .line 226
    return-object v2

    .line 227
    :cond_5
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 228
    .line 229
    new-instance p1, Ljava/lang/StringBuilder;

    .line 230
    .line 231
    const-string v1, "Unresolved local class: "

    .line 232
    .line 233
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    throw p0

    .line 247
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
