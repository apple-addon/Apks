.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u001aE\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007H\u0001\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "state",
        "Lz0/t0;",
        "",
        "didAppearState",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "metricsOverlay",
        "Lkotlin/Function1;",
        "Lgk/z;",
        "",
        "builderAction",
        "PageEventMetricsHandler",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;Lz0/n;II)V",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final PageEventMetricsHandler(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;Lz0/n;II)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Loi/l<",
            "-",
            "Lgk/z;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "didAppearState"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "builderAction"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const v0, -0x72132cf8

    .line 17
    .line 18
    .line 19
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    and-int/lit8 v0, p6, 0x1

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    or-int/lit8 v0, p5, 0x6

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    and-int/lit8 v0, p5, 0x6

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v7, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    const/4 v0, 0x4

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v0, 0x2

    .line 43
    :goto_0
    or-int/2addr v0, p5

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    move v0, p5

    .line 46
    :goto_1
    and-int/lit8 v1, p6, 0x2

    .line 47
    .line 48
    const/16 v2, 0x20

    .line 49
    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    or-int/lit8 v0, v0, 0x30

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_3
    and-int/lit8 v1, p5, 0x30

    .line 56
    .line 57
    if-nez v1, :cond_5

    .line 58
    .line 59
    invoke-virtual {v7, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_4

    .line 64
    .line 65
    move v1, v2

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    const/16 v1, 0x10

    .line 68
    .line 69
    :goto_2
    or-int/2addr v0, v1

    .line 70
    :cond_5
    :goto_3
    and-int/lit8 v1, p6, 0x4

    .line 71
    .line 72
    if-eqz v1, :cond_6

    .line 73
    .line 74
    or-int/lit16 v0, v0, 0x180

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_6
    and-int/lit16 v3, p5, 0x180

    .line 78
    .line 79
    if-nez v3, :cond_8

    .line 80
    .line 81
    invoke-virtual {v7, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_7

    .line 86
    .line 87
    const/16 v3, 0x100

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_7
    const/16 v3, 0x80

    .line 91
    .line 92
    :goto_4
    or-int/2addr v0, v3

    .line 93
    :cond_8
    :goto_5
    and-int/lit8 v3, p6, 0x8

    .line 94
    .line 95
    const/16 v5, 0x800

    .line 96
    .line 97
    if-eqz v3, :cond_9

    .line 98
    .line 99
    or-int/lit16 v0, v0, 0xc00

    .line 100
    .line 101
    goto :goto_7

    .line 102
    :cond_9
    and-int/lit16 v3, p5, 0xc00

    .line 103
    .line 104
    if-nez v3, :cond_b

    .line 105
    .line 106
    invoke-virtual {v7, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-eqz v3, :cond_a

    .line 111
    .line 112
    move v3, v5

    .line 113
    goto :goto_6

    .line 114
    :cond_a
    const/16 v3, 0x400

    .line 115
    .line 116
    :goto_6
    or-int/2addr v0, v3

    .line 117
    :cond_b
    :goto_7
    and-int/lit16 v3, v0, 0x493

    .line 118
    .line 119
    const/16 v8, 0x492

    .line 120
    .line 121
    if-ne v3, v8, :cond_d

    .line 122
    .line 123
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 124
    .line 125
    .line 126
    move-result v3

    .line 127
    if-nez v3, :cond_c

    .line 128
    .line 129
    goto :goto_8

    .line 130
    :cond_c
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 131
    .line 132
    .line 133
    move-object v3, p2

    .line 134
    goto :goto_b

    .line 135
    :cond_d
    :goto_8
    if-eqz v1, :cond_e

    .line 136
    .line 137
    const/4 p2, 0x0

    .line 138
    :cond_e
    move-object v3, p2

    .line 139
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    const v1, -0x48fade91

    .line 142
    .line 143
    .line 144
    invoke-virtual {v7, v1}, Lz0/q;->P(I)V

    .line 145
    .line 146
    .line 147
    and-int/lit8 v1, v0, 0x70

    .line 148
    .line 149
    const/4 v8, 0x0

    .line 150
    const/4 v9, 0x1

    .line 151
    if-ne v1, v2, :cond_f

    .line 152
    .line 153
    move v1, v9

    .line 154
    goto :goto_9

    .line 155
    :cond_f
    move v1, v8

    .line 156
    :goto_9
    invoke-virtual {v7, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    or-int/2addr v1, v2

    .line 161
    invoke-virtual {v7, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    or-int/2addr v1, v2

    .line 166
    and-int/lit16 v0, v0, 0x1c00

    .line 167
    .line 168
    if-ne v0, v5, :cond_10

    .line 169
    .line 170
    goto :goto_a

    .line 171
    :cond_10
    move v9, v8

    .line 172
    :goto_a
    or-int v0, v1, v9

    .line 173
    .line 174
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    if-nez v0, :cond_11

    .line 179
    .line 180
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 181
    .line 182
    if-ne v1, v0, :cond_12

    .line 183
    .line 184
    :cond_11
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;

    .line 185
    .line 186
    const/4 v5, 0x0

    .line 187
    move-object v2, p0

    .line 188
    move-object v1, p1

    .line 189
    move-object v4, p3

    .line 190
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;-><init>(Lz0/t0;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v7, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    move-object v1, v0

    .line 197
    :cond_12
    check-cast v1, Loi/p;

    .line 198
    .line 199
    invoke-virtual {v7, v8}, Lz0/q;->Y(Z)V

    .line 200
    .line 201
    .line 202
    invoke-static {p2, v1, v7}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 203
    .line 204
    .line 205
    :goto_b
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    if-eqz p2, :cond_13

    .line 210
    .line 211
    new-instance v0, LSb/T2;

    .line 212
    .line 213
    move-object v1, p0

    .line 214
    move-object v2, p1

    .line 215
    move-object v4, p3

    .line 216
    move v5, p5

    .line 217
    move/from16 v6, p6

    .line 218
    .line 219
    invoke-direct/range {v0 .. v6}, LSb/T2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;II)V

    .line 220
    .line 221
    .line 222
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 223
    .line 224
    :cond_13
    return-void
.end method

.method private static final PageEventMetricsHandler$lambda$1(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;IILz0/n;I)Lkotlin/Unit;
    .locals 7

    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 2
    .line 3
    invoke-static {p4}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt;->PageEventMetricsHandler(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;Lz0/n;II)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt;->PageEventMetricsHandler$lambda$1(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
