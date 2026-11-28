.class public final LVb/t0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LVb/t0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LVb/t0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LVb/t0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, LVb/t0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LS/A;

    .line 7
    .line 8
    check-cast p2, Lz0/n;

    .line 9
    .line 10
    check-cast p3, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    const-string v0, "$this$GroupedSection"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    and-int/lit8 p1, p3, 0x11

    .line 22
    .line 23
    const/16 p3, 0x10

    .line 24
    .line 25
    if-ne p1, p3, :cond_1

    .line 26
    .line 27
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_3

    .line 38
    .line 39
    :cond_1
    :goto_0
    iget-object p1, p0, LVb/t0;->b:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, LSa/d0;

    .line 42
    .line 43
    iget-object p3, p1, LSa/d0;->g:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p3, Ljava/lang/Iterable;

    .line 46
    .line 47
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    const/4 v0, 0x0

    .line 52
    move v1, v0

    .line 53
    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_7

    .line 58
    .line 59
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    add-int/lit8 v3, v1, 0x1

    .line 64
    .line 65
    if-ltz v1, :cond_6

    .line 66
    .line 67
    check-cast v2, LSa/O;

    .line 68
    .line 69
    iget-object v4, p1, LSa/d0;->g:Ljava/lang/Object;

    .line 70
    .line 71
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    const/4 v6, 0x1

    .line 76
    if-le v5, v6, :cond_2

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_2
    move v6, v0

    .line 80
    :goto_2
    const v5, -0x66090152

    .line 81
    .line 82
    .line 83
    invoke-interface {p2, v5}, Lz0/n;->P(I)V

    .line 84
    .line 85
    .line 86
    invoke-interface {p2, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    iget-object v7, p0, LVb/t0;->c:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v7, LSb/w;

    .line 93
    .line 94
    invoke-interface {p2, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    or-int/2addr v5, v8

    .line 99
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    if-nez v5, :cond_3

    .line 104
    .line 105
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 106
    .line 107
    if-ne v8, v5, :cond_4

    .line 108
    .line 109
    :cond_3
    new-instance v8, LF7/z;

    .line 110
    .line 111
    const/4 v5, 0x2

    .line 112
    invoke-direct {v8, v2, v5, v7}, LF7/z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-interface {p2, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :cond_4
    check-cast v8, Loi/a;

    .line 119
    .line 120
    invoke-interface {p2}, Lz0/n;->J()V

    .line 121
    .line 122
    .line 123
    invoke-static {v2, v6, v8, p2, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->c(LSa/O;ZLoi/a;Lz0/n;I)V

    .line 124
    .line 125
    .line 126
    const v2, 0x7b335346

    .line 127
    .line 128
    .line 129
    invoke-interface {p2, v2}, Lz0/n;->P(I)V

    .line 130
    .line 131
    .line 132
    invoke-static {v4}, Lbi/o;->s(Ljava/util/List;)I

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-eq v1, v2, :cond_5

    .line 137
    .line 138
    invoke-static {p2, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->d(Lz0/n;I)V

    .line 139
    .line 140
    .line 141
    :cond_5
    invoke-interface {p2}, Lz0/n;->J()V

    .line 142
    .line 143
    .line 144
    move v1, v3

    .line 145
    goto :goto_1

    .line 146
    :cond_6
    invoke-static {}, Lbi/o;->z()V

    .line 147
    .line 148
    .line 149
    const/4 p0, 0x0

    .line 150
    throw p0

    .line 151
    :cond_7
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 152
    .line 153
    return-object p0

    .line 154
    :pswitch_0
    check-cast p1, LS/v;

    .line 155
    .line 156
    move-object v4, p2

    .line 157
    check-cast v4, Lz0/n;

    .line 158
    .line 159
    check-cast p3, Ljava/lang/Number;

    .line 160
    .line 161
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 162
    .line 163
    .line 164
    move-result p2

    .line 165
    const-string p3, "$this$BoxWithConstraints"

    .line 166
    .line 167
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    and-int/lit8 p3, p2, 0x6

    .line 171
    .line 172
    if-nez p3, :cond_9

    .line 173
    .line 174
    invoke-interface {v4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result p3

    .line 178
    if-eqz p3, :cond_8

    .line 179
    .line 180
    const/4 p3, 0x4

    .line 181
    goto :goto_4

    .line 182
    :cond_8
    const/4 p3, 0x2

    .line 183
    :goto_4
    or-int/2addr p2, p3

    .line 184
    :cond_9
    and-int/lit8 p2, p2, 0x13

    .line 185
    .line 186
    const/16 p3, 0x12

    .line 187
    .line 188
    if-ne p2, p3, :cond_b

    .line 189
    .line 190
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 191
    .line 192
    .line 193
    move-result p2

    .line 194
    if-nez p2, :cond_a

    .line 195
    .line 196
    goto :goto_5

    .line 197
    :cond_a
    invoke-interface {v4}, Lz0/n;->I()V

    .line 198
    .line 199
    .line 200
    goto :goto_6

    .line 201
    :cond_b
    :goto_5
    invoke-interface {p1}, LS/v;->d()F

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    iget-object p1, p0, LVb/t0;->b:Ljava/lang/Object;

    .line 206
    .line 207
    move-object v0, p1

    .line 208
    check-cast v0, Ljava/lang/String;

    .line 209
    .line 210
    const/4 v5, 0x0

    .line 211
    iget-object p0, p0, LVb/t0;->c:Ljava/lang/Object;

    .line 212
    .line 213
    move-object v1, p0

    .line 214
    check-cast v1, Ljava/lang/String;

    .line 215
    .line 216
    const/4 v3, 0x0

    .line 217
    invoke-static/range {v0 .. v5}, LSb/v2;->a(Ljava/lang/String;Ljava/lang/String;FLO0/i$a;Lz0/n;I)V

    .line 218
    .line 219
    .line 220
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 221
    .line 222
    return-object p0

    .line 223
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
