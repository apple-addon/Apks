.class public final synthetic LI/b1;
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
    iput p1, p0, LI/b1;->a:I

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
    .locals 10

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    const-wide v1, 0xffffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    iget p0, p0, LI/b1;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast p1, LX0/c;

    .line 14
    .line 15
    const-string p0, "$this$drawWithContent"

    .line 16
    .line 17
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1}, LX0/e;->c()J

    .line 21
    .line 22
    .line 23
    move-result-wide v3

    .line 24
    and-long/2addr v3, v1

    .line 25
    long-to-int p0, v3

    .line 26
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    neg-float p0, p0

    .line 31
    const/high16 v3, 0x40000000    # 2.0f

    .line 32
    .line 33
    mul-float v6, p0, v3

    .line 34
    .line 35
    invoke-interface {p1}, LX0/e;->c()J

    .line 36
    .line 37
    .line 38
    move-result-wide v3

    .line 39
    and-long/2addr v1, v3

    .line 40
    long-to-int p0, v1

    .line 41
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    invoke-interface {p1}, LX0/e;->c()J

    .line 46
    .line 47
    .line 48
    move-result-wide v1

    .line 49
    shr-long v0, v1, v0

    .line 50
    .line 51
    long-to-int p0, v0

    .line 52
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {p0}, LX0/a$b;->d()J

    .line 61
    .line 62
    .line 63
    move-result-wide v1

    .line 64
    invoke-virtual {p0}, LX0/a$b;->a()LV0/x;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-interface {v0}, LV0/x;->save()V

    .line 69
    .line 70
    .line 71
    :try_start_0
    iget-object v4, p0, LX0/a$b;->a:LX0/b;

    .line 72
    .line 73
    const/4 v5, 0x0

    .line 74
    const/4 v9, 0x1

    .line 75
    invoke-virtual/range {v4 .. v9}, LX0/b;->g(FFFFI)V

    .line 76
    .line 77
    .line 78
    invoke-interface {p1}, LX0/c;->Z1()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    .line 80
    .line 81
    invoke-static {p0, v1, v2}, LH/a;->i(LX0/a$b;J)V

    .line 82
    .line 83
    .line 84
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0

    .line 87
    :catchall_0
    move-exception v0

    .line 88
    move-object p1, v0

    .line 89
    invoke-static {p0, v1, v2}, LH/a;->i(LX0/a$b;J)V

    .line 90
    .line 91
    .line 92
    throw p1

    .line 93
    :pswitch_0
    check-cast p1, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;

    .line 94
    .line 95
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->c(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;)Lkotlin/Unit;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0

    .line 100
    :pswitch_1
    check-cast p1, Lw1/L;

    .line 101
    .line 102
    const-string p0, "$this$semantics"

    .line 103
    .line 104
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    sget-object p0, Lw1/I;->a:[Lvi/l;

    .line 108
    .line 109
    sget-object p0, Lw1/E;->a:Lw1/K;

    .line 110
    .line 111
    sget-object v0, Lw1/I;->a:[Lvi/l;

    .line 112
    .line 113
    const/4 v1, 0x0

    .line 114
    aget-object v0, v0, v1

    .line 115
    .line 116
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 117
    .line 118
    invoke-interface {p1, p0, v0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    return-object p0

    .line 124
    :pswitch_2
    check-cast p1, Ljava/lang/String;

    .line 125
    .line 126
    invoke-static {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;->a(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    return-object p0

    .line 131
    :pswitch_3
    check-cast p1, Ldb/d;

    .line 132
    .line 133
    const-string p0, "it"

    .line 134
    .line 135
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    iget-object p0, p1, Ldb/d;->a:Ljava/lang/String;

    .line 139
    .line 140
    return-object p0

    .line 141
    :pswitch_4
    check-cast p1, Lm1/y0$a;

    .line 142
    .line 143
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 144
    .line 145
    return-object p0

    .line 146
    :pswitch_5
    check-cast p1, Ljava/lang/Integer;

    .line 147
    .line 148
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 149
    .line 150
    .line 151
    move-result p0

    .line 152
    new-instance p1, LK/p1;

    .line 153
    .line 154
    invoke-direct {p1, p0}, LK/p1;-><init>(I)V

    .line 155
    .line 156
    .line 157
    return-object p1

    .line 158
    :pswitch_6
    check-cast p1, LU0/c;

    .line 159
    .line 160
    new-instance p0, LI/p;

    .line 161
    .line 162
    iget-wide v3, p1, LU0/c;->a:J

    .line 163
    .line 164
    shr-long/2addr v3, v0

    .line 165
    long-to-int v0, v3

    .line 166
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    iget-wide v3, p1, LU0/c;->a:J

    .line 171
    .line 172
    and-long/2addr v1, v3

    .line 173
    long-to-int p1, v1

    .line 174
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    invoke-direct {p0, v0, p1}, LI/p;-><init>(FF)V

    .line 179
    .line 180
    .line 181
    return-object p0

    .line 182
    nop

    .line 183
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
