.class public final synthetic LI/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LI/N;->a:I

    iput-object p3, p0, LI/N;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LI/N;->a:I

    iput-object p1, p0, LI/N;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LI/N;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    check-cast p2, Lei/e$a;

    .line 13
    .line 14
    invoke-interface {p2}, Lei/e$a;->getKey()Lei/e$b;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object p0, p0, LI/N;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, LRj/w;

    .line 21
    .line 22
    iget-object p0, p0, LRj/w;->b:Lei/e;

    .line 23
    .line 24
    invoke-interface {p0, p1}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    sget-object v1, LNj/r0$a;->a:LNj/r0$a;

    .line 29
    .line 30
    if-eq p1, v1, :cond_1

    .line 31
    .line 32
    if-eq p2, p0, :cond_0

    .line 33
    .line 34
    const/high16 v0, -0x80000000

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    move-object v1, p0

    .line 41
    check-cast v1, LNj/r0;

    .line 42
    .line 43
    check-cast p2, LNj/r0;

    .line 44
    .line 45
    :goto_0
    const/4 p0, 0x0

    .line 46
    if-nez p2, :cond_2

    .line 47
    .line 48
    move-object p2, p0

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    if-ne p2, v1, :cond_3

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    instance-of p1, p2, LUj/u;

    .line 54
    .line 55
    if-nez p1, :cond_5

    .line 56
    .line 57
    :goto_1
    if-ne p2, v1, :cond_4

    .line 58
    .line 59
    if-nez v1, :cond_0

    .line 60
    .line 61
    :goto_2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 67
    .line 68
    new-instance p1, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    const-string v0, "Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of "

    .line 71
    .line 72
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string p2, ", expected child of "

    .line 79
    .line 80
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string p2, ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use \'channelFlow\' builder instead of \'flow\'"

    .line 87
    .line 88
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw p0

    .line 103
    :cond_5
    check-cast p2, LUj/u;

    .line 104
    .line 105
    sget-object p1, LNj/x0;->b:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 106
    .line 107
    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, LNj/p;

    .line 112
    .line 113
    if-eqz p1, :cond_6

    .line 114
    .line 115
    invoke-interface {p1}, LNj/p;->getParent()LNj/r0;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    :cond_6
    move-object p2, p0

    .line 120
    goto :goto_0

    .line 121
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 122
    .line 123
    check-cast p2, Ljava/lang/Integer;

    .line 124
    .line 125
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    const/4 p2, 0x7

    .line 129
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 130
    .line 131
    .line 132
    move-result p2

    .line 133
    iget-object p0, p0, LI/N;->b:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast p0, LO0/i;

    .line 136
    .line 137
    invoke-static {p0, p1, p2}, LQ9/a;->a(LO0/i;Lz0/n;I)V

    .line 138
    .line 139
    .line 140
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0

    .line 143
    :pswitch_1
    check-cast p1, Ljava/util/Set;

    .line 144
    .line 145
    check-cast p2, LM0/g;

    .line 146
    .line 147
    :goto_3
    iget-object p2, p0, LI/N;->b:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast p2, LM0/t;

    .line 150
    .line 151
    iget-object v0, p2, LM0/t;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 152
    .line 153
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    if-nez v1, :cond_7

    .line 158
    .line 159
    move-object v2, p1

    .line 160
    check-cast v2, Ljava/util/Collection;

    .line 161
    .line 162
    goto :goto_4

    .line 163
    :cond_7
    instance-of v2, v1, Ljava/util/Set;

    .line 164
    .line 165
    if-eqz v2, :cond_8

    .line 166
    .line 167
    const/4 v2, 0x2

    .line 168
    new-array v2, v2, [Ljava/util/Set;

    .line 169
    .line 170
    const/4 v3, 0x0

    .line 171
    aput-object v1, v2, v3

    .line 172
    .line 173
    const/4 v3, 0x1

    .line 174
    aput-object p1, v2, v3

    .line 175
    .line 176
    invoke-static {v2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    check-cast v2, Ljava/util/Collection;

    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_8
    instance-of v2, v1, Ljava/util/List;

    .line 184
    .line 185
    if-eqz v2, :cond_c

    .line 186
    .line 187
    move-object v2, v1

    .line 188
    check-cast v2, Ljava/util/Collection;

    .line 189
    .line 190
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    check-cast v3, Ljava/lang/Iterable;

    .line 195
    .line 196
    invoke-static {v3, v2}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    :cond_9
    :goto_4
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    if-eqz v3, :cond_b

    .line 205
    .line 206
    invoke-virtual {p2}, LM0/t;->b()Z

    .line 207
    .line 208
    .line 209
    move-result p0

    .line 210
    if-eqz p0, :cond_a

    .line 211
    .line 212
    new-instance p0, LI/Q;

    .line 213
    .line 214
    const/4 p1, 0x1

    .line 215
    invoke-direct {p0, p2, p1}, LI/Q;-><init>(Ljava/lang/Object;I)V

    .line 216
    .line 217
    .line 218
    iget-object p1, p2, LM0/t;->a:Loi/l;

    .line 219
    .line 220
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 224
    .line 225
    return-object p0

    .line 226
    :cond_b
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    if-eq v3, v1, :cond_9

    .line 231
    .line 232
    goto :goto_3

    .line 233
    :cond_c
    const-string p0, "Unexpected notification"

    .line 234
    .line 235
    invoke-static {p0}, Lz0/v;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 236
    .line 237
    .line 238
    new-instance p0, Lai/h;

    .line 239
    .line 240
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 241
    .line 242
    .line 243
    throw p0

    .line 244
    :pswitch_2
    check-cast p1, Lz0/n;

    .line 245
    .line 246
    check-cast p2, Ljava/lang/Integer;

    .line 247
    .line 248
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    const/4 p2, 0x1

    .line 252
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 253
    .line 254
    .line 255
    move-result p2

    .line 256
    iget-object p0, p0, LI/N;->b:Ljava/lang/Object;

    .line 257
    .line 258
    check-cast p0, LI/O;

    .line 259
    .line 260
    invoke-virtual {p0, p1, p2}, LI/O;->a(Lz0/n;I)V

    .line 261
    .line 262
    .line 263
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 264
    .line 265
    return-object p0

    .line 266
    nop

    .line 267
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
