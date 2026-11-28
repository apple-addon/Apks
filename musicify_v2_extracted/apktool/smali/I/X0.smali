.class public final synthetic LI/X0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LI/X0;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget p0, p0, LI/X0;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string p0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/util/List;

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    sget-object v0, Lz1/H;->i:LL0/u;

    .line 19
    .line 20
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    iget-object v0, v0, LL0/u;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Loi/l;

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    :cond_0
    move-object p0, v3

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    if-eqz p0, :cond_0

    .line 36
    .line 37
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Lz1/L;

    .line 42
    .line 43
    :goto_0
    const/4 v2, 0x1

    .line 44
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_3

    .line 53
    .line 54
    :cond_2
    move-object v2, v3

    .line 55
    goto :goto_1

    .line 56
    :cond_3
    if-eqz v2, :cond_2

    .line 57
    .line 58
    invoke-interface {v0, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Lz1/L;

    .line 63
    .line 64
    :goto_1
    const/4 v4, 0x2

    .line 65
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_5

    .line 74
    .line 75
    :cond_4
    move-object v4, v3

    .line 76
    goto :goto_2

    .line 77
    :cond_5
    if-eqz v4, :cond_4

    .line 78
    .line 79
    invoke-interface {v0, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    check-cast v4, Lz1/L;

    .line 84
    .line 85
    :goto_2
    const/4 v5, 0x3

    .line 86
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_6

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_6
    if-eqz p1, :cond_7

    .line 98
    .line 99
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    move-object v3, p1

    .line 104
    check-cast v3, Lz1/L;

    .line 105
    .line 106
    :cond_7
    :goto_3
    new-instance p1, Lz1/S;

    .line 107
    .line 108
    invoke-direct {p1, p0, v2, v4, v3}, Lz1/S;-><init>(Lz1/L;Lz1/L;Lz1/L;Lz1/L;)V

    .line 109
    .line 110
    .line 111
    return-object p1

    .line 112
    :pswitch_0
    check-cast p1, LX0/c;

    .line 113
    .line 114
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-virtual {p0}, LX0/a$b;->d()J

    .line 119
    .line 120
    .line 121
    move-result-wide v1

    .line 122
    invoke-virtual {p0}, LX0/a$b;->a()LV0/x;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-interface {v0}, LV0/x;->save()V

    .line 127
    .line 128
    .line 129
    :try_start_0
    iget-object v3, p0, LX0/a$b;->a:LX0/b;

    .line 130
    .line 131
    const/4 v8, 0x1

    .line 132
    const v4, -0x800001

    .line 133
    .line 134
    .line 135
    const/4 v5, 0x0

    .line 136
    const v6, 0x7f7fffff    # Float.MAX_VALUE

    .line 137
    .line 138
    .line 139
    const v7, 0x7f7fffff    # Float.MAX_VALUE

    .line 140
    .line 141
    .line 142
    invoke-virtual/range {v3 .. v8}, LX0/b;->g(FFFFI)V

    .line 143
    .line 144
    .line 145
    invoke-interface {p1}, LX0/c;->Z1()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 146
    .line 147
    .line 148
    invoke-static {p0, v1, v2}, LH/a;->i(LX0/a$b;J)V

    .line 149
    .line 150
    .line 151
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 152
    .line 153
    return-object p0

    .line 154
    :catchall_0
    move-exception v0

    .line 155
    move-object p1, v0

    .line 156
    invoke-static {p0, v1, v2}, LH/a;->i(LX0/a$b;J)V

    .line 157
    .line 158
    .line 159
    throw p1

    .line 160
    :pswitch_1
    check-cast p1, Lgk/z;

    .line 161
    .line 162
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->d(Lgk/z;)Lkotlin/Unit;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    return-object p0

    .line 167
    :pswitch_2
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 168
    .line 169
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;->a(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Ljava/net/URL;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    return-object p0

    .line 174
    :pswitch_3
    check-cast p1, LV0/M;

    .line 175
    .line 176
    const-string p0, "$this$graphicsLayer"

    .line 177
    .line 178
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    const/4 p0, 0x1

    .line 182
    invoke-interface {p1, p0}, LV0/M;->v0(Z)V

    .line 183
    .line 184
    .line 185
    sget-object v0, La0/h;->a:La0/g;

    .line 186
    .line 187
    invoke-interface {p1, v0}, LV0/M;->B1(LV0/f0;)V

    .line 188
    .line 189
    .line 190
    invoke-interface {p1, p0}, LV0/M;->P(I)V

    .line 191
    .line 192
    .line 193
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    .line 195
    return-object p0

    .line 196
    :pswitch_4
    check-cast p1, Landroid/net/Uri;

    .line 197
    .line 198
    const-string p0, "it"

    .line 199
    .line 200
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 204
    .line 205
    return-object p0

    .line 206
    :pswitch_5
    check-cast p1, LO1/f;

    .line 207
    .line 208
    new-instance p0, LI/o;

    .line 209
    .line 210
    iget p1, p1, LO1/f;->a:F

    .line 211
    .line 212
    invoke-direct {p0, p1}, LI/o;-><init>(F)V

    .line 213
    .line 214
    .line 215
    return-object p0

    .line 216
    nop

    .line 217
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
