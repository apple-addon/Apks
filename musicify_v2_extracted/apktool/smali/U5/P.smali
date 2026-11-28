.class public final synthetic LU5/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LU5/P;->a:I

    iput-object p3, p0, LU5/P;->b:Ljava/lang/Object;

    iput p1, p0, LU5/P;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LU5/P;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LU5/P;->c:I

    iput-object p2, p0, LU5/P;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget v2, p0, LU5/P;->c:I

    .line 4
    .line 5
    iget-object v3, p0, LU5/P;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LU5/P;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, LI/X$b;

    .line 13
    .line 14
    const-string p0, "$this$keyframes"

    .line 15
    .line 16
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast v3, Lcom/apple/android/music/common/views/Z;

    .line 20
    .line 21
    iget-object p0, v3, Lcom/apple/android/music/common/views/Z;->k:Lcom/apple/android/music/common/EmojiModel;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/common/EmojiModel;->getMScaleDurationMillis()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    iput p0, p1, LI/Y;->a:I

    .line 28
    .line 29
    iget-object p0, v3, Lcom/apple/android/music/common/views/Z;->k:Lcom/apple/android/music/common/EmojiModel;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/common/EmojiModel;->getMDelayMillis()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Ljava/lang/Number;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iput v0, p1, LI/Y;->b:I

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {p1, v1, v2}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 53
    .line 54
    .line 55
    const/high16 v1, 0x3f800000    # 1.0f

    .line 56
    .line 57
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/common/EmojiModel;->getMScaleInDurationMillis()I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    invoke-virtual {p1, p0, v2}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 66
    .line 67
    .line 68
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    const/16 v1, 0x2f8

    .line 73
    .line 74
    invoke-virtual {p1, v1, p0}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 75
    .line 76
    .line 77
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    const/16 v0, 0x3a2

    .line 82
    .line 83
    invoke-virtual {p1, v0, p0}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 84
    .line 85
    .line 86
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_0
    check-cast p1, Lk0/a;

    .line 90
    .line 91
    iget-object p0, p1, Lk0/a;->e:Lz1/W;

    .line 92
    .line 93
    check-cast v3, Ljava/lang/String;

    .line 94
    .line 95
    const-wide v4, 0xffffffffL

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    const/16 v6, 0x20

    .line 101
    .line 102
    if-eqz p0, :cond_0

    .line 103
    .line 104
    iget-wide v7, p0, Lz1/W;->a:J

    .line 105
    .line 106
    shr-long v9, v7, v6

    .line 107
    .line 108
    long-to-int p0, v9

    .line 109
    and-long/2addr v4, v7

    .line 110
    long-to-int v4, v4

    .line 111
    invoke-static {p1, p0, v4, v3}, Ll0/r0;->b(Lk0/a;IILjava/lang/CharSequence;)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_0
    iget-wide v7, p1, Lk0/a;->d:J

    .line 116
    .line 117
    sget p0, Lz1/W;->c:I

    .line 118
    .line 119
    shr-long v9, v7, v6

    .line 120
    .line 121
    long-to-int p0, v9

    .line 122
    and-long/2addr v4, v7

    .line 123
    long-to-int v4, v4

    .line 124
    invoke-static {p1, p0, v4, v3}, Ll0/r0;->b(Lk0/a;IILjava/lang/CharSequence;)V

    .line 125
    .line 126
    .line 127
    :goto_0
    iget-wide v4, p1, Lk0/a;->d:J

    .line 128
    .line 129
    sget p0, Lz1/W;->c:I

    .line 130
    .line 131
    shr-long/2addr v4, v6

    .line 132
    long-to-int p0, v4

    .line 133
    if-lez v2, :cond_1

    .line 134
    .line 135
    add-int/2addr p0, v2

    .line 136
    sub-int/2addr p0, v0

    .line 137
    goto :goto_1

    .line 138
    :cond_1
    add-int/2addr p0, v2

    .line 139
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    sub-int/2addr p0, v0

    .line 144
    :goto_1
    iget-object v0, p1, Lk0/a;->b:Ll0/E0;

    .line 145
    .line 146
    invoke-virtual {v0}, Ll0/E0;->length()I

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    invoke-static {p0, v1, v0}, Lui/j;->h(III)I

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    invoke-static {p0, p0}, LNj/u0;->d(II)J

    .line 155
    .line 156
    .line 157
    move-result-wide v0

    .line 158
    invoke-virtual {p1, v0, v1}, Lk0/a;->f(J)V

    .line 159
    .line 160
    .line 161
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 162
    .line 163
    return-object p0

    .line 164
    :pswitch_1
    check-cast v3, Ljava/lang/String;

    .line 165
    .line 166
    check-cast p1, Lo5/a;

    .line 167
    .line 168
    const-string p0, "_connection"

    .line 169
    .line 170
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    const-string p0, "UPDATE workspec SET stop_reason=? WHERE id=?"

    .line 174
    .line 175
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    int-to-long v1, v2

    .line 180
    :try_start_0
    invoke-interface {p0, v0, v1, v2}, Lo5/c;->y(IJ)V

    .line 181
    .line 182
    .line 183
    const/4 p1, 0x2

    .line 184
    invoke-interface {p0, p1, v3}, Lo5/c;->J(ILjava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-interface {p0}, Lo5/c;->H0()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 188
    .line 189
    .line 190
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 191
    .line 192
    .line 193
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    .line 195
    return-object p0

    .line 196
    :catchall_0
    move-exception p1

    .line 197
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 198
    .line 199
    .line 200
    throw p1

    .line 201
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
