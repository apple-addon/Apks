.class public final synthetic LQ5/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;LNj/J0;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LQ5/c;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ5/c;->c:Ljava/lang/Object;

    iput-object p2, p0, LQ5/c;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p2, p0, LQ5/c;->a:I

    iput-object p1, p0, LQ5/c;->b:Ljava/lang/Object;

    iput-object p3, p0, LQ5/c;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LQ5/c;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, LQ5/c;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LQ5/c;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/lang/String;

    .line 12
    .line 13
    const-string p0, "newValue"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance p0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    :goto_0
    if-ge v0, v3, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    invoke-static {v4}, Ljava/lang/Character;->isDigit(C)Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    .line 40
    .line 41
    .line 42
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const/4 p1, 0x4

    .line 50
    invoke-static {p1, p0}, LGj/B;->q0(ILjava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    sget v0, Lcom/apple/android/music/ui/modal/X0;->a:F

    .line 55
    .line 56
    check-cast v2, Lz0/t0;

    .line 57
    .line 58
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_2

    .line 69
    .line 70
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-ne v0, p1, :cond_2

    .line 78
    .line 79
    check-cast v1, Loi/l;

    .line 80
    .line 81
    invoke-interface {v1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0

    .line 87
    :pswitch_0
    check-cast p1, LO1/l;

    .line 88
    .line 89
    check-cast v1, Lz0/r0;

    .line 90
    .line 91
    invoke-interface {v1}, Lz0/r0;->p()I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    const-wide v3, 0xffffffffL

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    if-eqz p0, :cond_3

    .line 101
    .line 102
    iget-wide v5, p1, LO1/l;->a:J

    .line 103
    .line 104
    and-long/2addr v5, v3

    .line 105
    long-to-int p0, v5

    .line 106
    invoke-interface {v1}, Lz0/r0;->p()I

    .line 107
    .line 108
    .line 109
    move-result v5

    .line 110
    if-ge p0, v5, :cond_4

    .line 111
    .line 112
    :cond_3
    iget-wide v5, p1, LO1/l;->a:J

    .line 113
    .line 114
    and-long/2addr v5, v3

    .line 115
    long-to-int p0, v5

    .line 116
    invoke-interface {v1, p0}, Lz0/r0;->f(I)V

    .line 117
    .line 118
    .line 119
    :cond_4
    iget-wide p0, p1, LO1/l;->a:J

    .line 120
    .line 121
    and-long/2addr p0, v3

    .line 122
    long-to-int p0, p0

    .line 123
    invoke-interface {v1}, Lz0/r0;->p()I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    sub-int/2addr p0, p1

    .line 128
    if-gez p0, :cond_5

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_5
    move v0, p0

    .line 132
    :goto_1
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    check-cast v2, Loi/l;

    .line 137
    .line 138
    invoke-interface {v2, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 142
    .line 143
    return-object p0

    .line 144
    :pswitch_1
    check-cast p1, Lo5/a;

    .line 145
    .line 146
    check-cast v1, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;

    .line 147
    .line 148
    check-cast v2, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

    .line 149
    .line 150
    invoke-static {v1, v2, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->d(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lo5/a;)Lkotlin/Unit;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    return-object p0

    .line 155
    :pswitch_2
    check-cast p1, Ljava/lang/Throwable;

    .line 156
    .line 157
    sget p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->e:I

    .line 158
    .line 159
    new-instance p0, Landroid/os/Handler;

    .line 160
    .line 161
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-direct {p0, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 166
    .line 167
    .line 168
    new-instance v0, Lcom/apple/android/music/common/fragment/A;

    .line 169
    .line 170
    check-cast v1, LNj/J0;

    .line 171
    .line 172
    check-cast v2, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

    .line 173
    .line 174
    invoke-direct {v0, v2, v1}, Lcom/apple/android/music/common/fragment/A;-><init>(Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;LNj/J0;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 178
    .line 179
    .line 180
    if-nez p1, :cond_6

    .line 181
    .line 182
    new-instance p1, Lcom/apple/android/music/common/fragment/B;

    .line 183
    .line 184
    invoke-direct {p1, v2}, Lcom/apple/android/music/common/fragment/B;-><init>(Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 188
    .line 189
    .line 190
    goto :goto_2

    .line 191
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 195
    .line 196
    return-object p0

    .line 197
    :pswitch_3
    check-cast p1, LQ5/b;

    .line 198
    .line 199
    check-cast v1, LNj/J0;

    .line 200
    .line 201
    const/4 p0, 0x0

    .line 202
    invoke-virtual {v1, p0}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 203
    .line 204
    .line 205
    check-cast v2, LPj/t;

    .line 206
    .line 207
    invoke-interface {v2, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 211
    .line 212
    return-object p0

    .line 213
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
