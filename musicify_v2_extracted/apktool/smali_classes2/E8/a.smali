.class public final synthetic LE8/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LE8/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LE8/a;->b:Ljava/lang/Object;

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
    .locals 12

    .line 1
    iget v0, p0, LE8/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v1, p1

    .line 7
    check-cast v1, LX0/e;

    .line 8
    .line 9
    const-string p1, "$this$drawBehind"

    .line 10
    .line 11
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 v9, 0x0

    .line 15
    const/16 v10, 0x11

    .line 16
    .line 17
    iget-object p0, p0, LE8/a;->b:Ljava/lang/Object;

    .line 18
    .line 19
    move-object v2, p0

    .line 20
    check-cast v2, LV0/v;

    .line 21
    .line 22
    const-wide/16 v3, 0x0

    .line 23
    .line 24
    const-wide/16 v5, 0x0

    .line 25
    .line 26
    const/4 v7, 0x0

    .line 27
    const/4 v8, 0x0

    .line 28
    const/16 v11, 0x3e

    .line 29
    .line 30
    invoke-static/range {v1 .. v11}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_0
    move-object v0, p1

    .line 37
    check-cast v0, LX0/e;

    .line 38
    .line 39
    const-string p1, "$this$Canvas"

    .line 40
    .line 41
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sget-wide v1, LV0/y;->e:J

    .line 45
    .line 46
    const p1, 0x3ecccccd    # 0.4f

    .line 47
    .line 48
    .line 49
    invoke-static {v1, v2, p1}, LV0/y;->b(JF)J

    .line 50
    .line 51
    .line 52
    move-result-wide v1

    .line 53
    iget-object p0, p0, LE8/a;->b:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p0, Lz0/q0;

    .line 56
    .line 57
    invoke-interface {p0}, Lz0/W;->a()F

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    const/high16 v6, 0x43200000    # 160.0f

    .line 62
    .line 63
    sub-float/2addr p1, v6

    .line 64
    const/4 v3, 0x2

    .line 65
    int-to-float v3, v3

    .line 66
    div-float/2addr p1, v3

    .line 67
    invoke-interface {p0}, Lz0/W;->a()F

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    div-float/2addr v4, v3

    .line 72
    invoke-interface {p0}, Lz0/W;->a()F

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    div-float/2addr p0, v3

    .line 77
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    int-to-long v3, v3

    .line 82
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    int-to-long v7, p0

    .line 87
    const/16 p0, 0x20

    .line 88
    .line 89
    shl-long/2addr v3, p0

    .line 90
    const-wide v9, 0xffffffffL

    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    and-long/2addr v7, v9

    .line 96
    or-long v9, v3, v7

    .line 97
    .line 98
    new-instance v3, LX0/j;

    .line 99
    .line 100
    const/4 v4, 0x0

    .line 101
    const/4 v5, 0x0

    .line 102
    const/4 v7, 0x0

    .line 103
    const/16 v8, 0x1e

    .line 104
    .line 105
    invoke-direct/range {v3 .. v8}, LX0/j;-><init>(IIFFI)V

    .line 106
    .line 107
    .line 108
    const/4 v7, 0x0

    .line 109
    const/16 v8, 0xf

    .line 110
    .line 111
    move-wide v4, v9

    .line 112
    const/16 v9, 0x28

    .line 113
    .line 114
    move-object v6, v3

    .line 115
    move v3, p1

    .line 116
    invoke-static/range {v0 .. v9}, LX0/e;->k1(LX0/e;JFJLX0/f;LV0/B;II)V

    .line 117
    .line 118
    .line 119
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 120
    .line 121
    return-object p0

    .line 122
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 123
    .line 124
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0

    .line 127
    :pswitch_2
    check-cast p1, Landroid/net/Uri;

    .line 128
    .line 129
    const-string v0, "uri"

    .line 130
    .line 131
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget-object p0, p0, LE8/a;->b:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast p0, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

    .line 137
    .line 138
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getPickedImageUri()Landroidx/lifecycle/MutableLiveData;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0

    .line 152
    :pswitch_3
    iget-object p0, p0, LE8/a;->b:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 155
    .line 156
    check-cast p1, Ljava/lang/Throwable;

    .line 157
    .line 158
    invoke-static {p0, p1}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->c(Lcom/apple/android/music/common/views/VocalAttenuationControl;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :pswitch_4
    iget-object p0, p0, LE8/a;->b:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast p0, Lbi/a;

    .line 166
    .line 167
    if-ne p1, p0, :cond_0

    .line 168
    .line 169
    const-string p0, "(this Collection)"

    .line 170
    .line 171
    goto :goto_0

    .line 172
    :cond_0
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    :goto_0
    return-object p0

    .line 177
    :pswitch_5
    check-cast p1, LT0/G;

    .line 178
    .line 179
    invoke-interface {p1}, LT0/G;->a()Z

    .line 180
    .line 181
    .line 182
    move-result p1

    .line 183
    if-nez p1, :cond_1

    .line 184
    .line 185
    iget-object p0, p0, LE8/a;->b:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast p0, Lb0/f1;

    .line 188
    .line 189
    iget-object p0, p0, Lb0/f1;->b:Lb0/b1;

    .line 190
    .line 191
    const/4 p1, -0x1

    .line 192
    invoke-virtual {p0, p1}, Lb0/b1;->b(I)V

    .line 193
    .line 194
    .line 195
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 196
    .line 197
    return-object p0

    .line 198
    :pswitch_6
    check-cast p1, LC8/c;

    .line 199
    .line 200
    const-string v0, "event"

    .line 201
    .line 202
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    iget-object p0, p0, LE8/a;->b:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast p0, LE8/e;

    .line 208
    .line 209
    iget-object v0, p0, LE8/e;->l:LXh/b;

    .line 210
    .line 211
    invoke-virtual {v0}, LXh/b;->p()Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_2

    .line 216
    .line 217
    iget-object p0, p0, LE8/e;->l:LXh/b;

    .line 218
    .line 219
    invoke-virtual {p0, p1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 223
    .line 224
    return-object p0

    .line 225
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
