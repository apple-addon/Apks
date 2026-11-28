.class public final synthetic LI/c1;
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
    iput p1, p0, LI/c1;->a:I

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
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget p0, p0, LI/c1;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const-string p0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"

    .line 9
    .line 10
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    check-cast p1, Ljava/util/List;

    .line 14
    .line 15
    new-instance p0, LK1/m;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    sget-object v3, LO1/p;->b:[LO1/r;

    .line 23
    .line 24
    sget-object v3, Lz1/H;->x:Lz1/I;

    .line 25
    .line 26
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    iget-object v3, v3, Lz1/I;->b:Loi/l;

    .line 32
    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    invoke-interface {v3, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, LO1/p;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object v2, v1

    .line 43
    :goto_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    invoke-interface {v3, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    move-object v1, p1

    .line 60
    check-cast v1, LO1/p;

    .line 61
    .line 62
    :cond_1
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-wide v0, v1, LO1/p;->a:J

    .line 66
    .line 67
    iget-wide v2, v2, LO1/p;->a:J

    .line 68
    .line 69
    invoke-direct {p0, v2, v3, v0, v1}, LK1/m;-><init>(JJ)V

    .line 70
    .line 71
    .line 72
    return-object p0

    .line 73
    :pswitch_0
    check-cast p1, Lw1/L;

    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    :pswitch_1
    check-cast p1, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;

    .line 79
    .line 80
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;->b(Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;)Lkotlin/Unit;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    return-object p0

    .line 85
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    invoke-static {p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;->b(I)Ljava/lang/CharSequence;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :pswitch_3
    check-cast p1, Lw1/L;

    .line 97
    .line 98
    const-string p0, "$this$clearAndSetSemantics"

    .line 99
    .line 100
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0

    .line 106
    :pswitch_4
    check-cast p1, LV0/M;

    .line 107
    .line 108
    const-string p0, "$this$graphicsLayer"

    .line 109
    .line 110
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {p1, v0}, LV0/M;->P(I)V

    .line 114
    .line 115
    .line 116
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0

    .line 119
    :pswitch_5
    check-cast p1, Ljava/lang/Integer;

    .line 120
    .line 121
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    neg-int p0, p0

    .line 126
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    return-object p0

    .line 131
    :pswitch_6
    check-cast p1, LO4/G;

    .line 132
    .line 133
    const-string p0, "destination"

    .line 134
    .line 135
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    iget-object p0, p1, LO4/G;->c:LO4/H;

    .line 139
    .line 140
    if-eqz p0, :cond_2

    .line 141
    .line 142
    iget-object v0, p0, LO4/H;->g:LR4/q;

    .line 143
    .line 144
    iget v0, v0, LR4/q;->c:I

    .line 145
    .line 146
    iget-object p1, p1, LO4/G;->b:LR4/o;

    .line 147
    .line 148
    iget p1, p1, LR4/o;->e:I

    .line 149
    .line 150
    if-ne v0, p1, :cond_2

    .line 151
    .line 152
    move-object v1, p0

    .line 153
    :cond_2
    return-object v1

    .line 154
    :pswitch_7
    check-cast p1, LI/p;

    .line 155
    .line 156
    iget p0, p1, LI/p;->a:F

    .line 157
    .line 158
    iget p1, p1, LI/p;->b:F

    .line 159
    .line 160
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    int-to-long v0, p0

    .line 165
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 166
    .line 167
    .line 168
    move-result p0

    .line 169
    int-to-long p0, p0

    .line 170
    const/16 v2, 0x20

    .line 171
    .line 172
    shl-long/2addr v0, v2

    .line 173
    const-wide v2, 0xffffffffL

    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    and-long/2addr p0, v2

    .line 179
    or-long/2addr p0, v0

    .line 180
    new-instance v0, LU0/c;

    .line 181
    .line 182
    invoke-direct {v0, p0, p1}, LU0/c;-><init>(J)V

    .line 183
    .line 184
    .line 185
    return-object v0

    .line 186
    nop

    .line 187
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
