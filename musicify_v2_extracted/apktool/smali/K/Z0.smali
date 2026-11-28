.class public final synthetic LK/Z0;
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
    iput p1, p0, LK/Z0;->a:I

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
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iget p0, p0, LK/Z0;->a:I

    .line 3
    .line 4
    packed-switch p0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    const-string p0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"

    .line 8
    .line 9
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p1, Ljava/util/List;

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    check-cast p0, Ljava/lang/Boolean;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object p0, v0

    .line 25
    :goto_0
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    sget-object v1, Lz1/K;->b:LL0/u;

    .line 38
    .line 39
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    if-eqz p1, :cond_2

    .line 49
    .line 50
    iget-object v0, v1, LL0/u;->b:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Loi/l;

    .line 53
    .line 54
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    move-object v0, p1

    .line 59
    check-cast v0, Lz1/m;

    .line 60
    .line 61
    :cond_2
    :goto_1
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    new-instance p1, Lz1/B;

    .line 65
    .line 66
    iget v0, v0, Lz1/m;->a:I

    .line 67
    .line 68
    invoke-direct {p1, v0, p0}, Lz1/B;-><init>(IZ)V

    .line 69
    .line 70
    .line 71
    return-object p1

    .line 72
    :pswitch_0
    check-cast p1, LJ4/x;

    .line 73
    .line 74
    const-string p0, "it"

    .line 75
    .line 76
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1}, LJ4/B;->getCurrentPosition()J

    .line 80
    .line 81
    .line 82
    move-result-wide v0

    .line 83
    const-wide/16 v2, 0x7530

    .line 84
    .line 85
    sub-long/2addr v0, v2

    .line 86
    const-wide/16 v2, 0x0

    .line 87
    .line 88
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 89
    .line 90
    .line 91
    move-result-wide v0

    .line 92
    invoke-virtual {p1, v0, v1}, LJ4/B;->seekTo(J)V

    .line 93
    .line 94
    .line 95
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    return-object p0

    .line 98
    :pswitch_1
    check-cast p1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;

    .line 99
    .line 100
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt;->b(Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$DialogResult;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0

    .line 105
    :pswitch_2
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;

    .line 106
    .line 107
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProvider;->a(Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;)Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    return-object p0

    .line 112
    :pswitch_3
    check-cast p1, Ljava/lang/Integer;

    .line 113
    .line 114
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    invoke-static {p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->c(I)Ljava/lang/CharSequence;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0

    .line 123
    :pswitch_4
    check-cast p1, Lw1/L;

    .line 124
    .line 125
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 126
    .line 127
    const-string p0, "$this$clearAndSetSemantics"

    .line 128
    .line 129
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0

    .line 135
    :pswitch_5
    check-cast p1, Lz0/D;

    .line 136
    .line 137
    sget p0, LK/t;->a:I

    .line 138
    .line 139
    sget-object p0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 140
    .line 141
    invoke-interface {p1, p0}, Lz0/D;->n(Lz0/O0;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    move-object v2, p0

    .line 146
    check-cast v2, Landroid/content/Context;

    .line 147
    .line 148
    sget-object p0, Lp1/o0;->h:Lz0/E1;

    .line 149
    .line 150
    invoke-interface {p1, p0}, Lz0/D;->n(Lz0/O0;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    move-object v3, p0

    .line 155
    check-cast v3, LO1/c;

    .line 156
    .line 157
    sget-object p0, LK/W0;->a:Lz0/T;

    .line 158
    .line 159
    invoke-interface {p1, p0}, Lz0/D;->n(Lz0/O0;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    check-cast p0, LK/U0;

    .line 164
    .line 165
    if-nez p0, :cond_3

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_3
    new-instance v1, LK/l;

    .line 169
    .line 170
    iget-wide v4, p0, LK/U0;->a:J

    .line 171
    .line 172
    iget-object v6, p0, LK/U0;->b:LS/T0;

    .line 173
    .line 174
    invoke-direct/range {v1 .. v6}, LK/l;-><init>(Landroid/content/Context;LO1/c;JLS/T0;)V

    .line 175
    .line 176
    .line 177
    move-object v0, v1

    .line 178
    :goto_2
    return-object v0

    .line 179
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
