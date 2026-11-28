.class public final synthetic LSb/k0;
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
    iput p2, p0, LSb/k0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/k0;->b:Ljava/lang/Object;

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
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LSb/k0;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LSb/k0;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    check-cast v1, Lq7/k;

    .line 15
    .line 16
    iget-object p0, v1, Lq7/k;->h:Loi/l;

    .line 17
    .line 18
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_0
    check-cast p1, Lq0/T;

    .line 25
    .line 26
    iget-object p0, p1, Lq0/T;->a:Lq0/E0;

    .line 27
    .line 28
    check-cast v1, Lq0/E0;

    .line 29
    .line 30
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :pswitch_1
    check-cast p1, Lm1/y0$a;

    .line 40
    .line 41
    const-string p0, "$this$layout"

    .line 42
    .line 43
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    check-cast v1, Lm1/y0;

    .line 47
    .line 48
    const/4 p0, 0x0

    .line 49
    invoke-virtual {p1, v1, v0, v0, p0}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_2
    check-cast p1, Ljava/lang/String;

    .line 56
    .line 57
    const-string p0, "id"

    .line 58
    .line 59
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->c:I

    .line 63
    .line 64
    check-cast v1, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;

    .line 65
    .line 66
    const-string p0, "key_profile_id"

    .line 67
    .line 68
    invoke-static {p0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-static {v1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    const/4 v5, 0x0

    .line 77
    const/4 v6, 0x0

    .line 78
    const v3, 0x7f0a0096

    .line 79
    .line 80
    .line 81
    const/16 v7, 0xc

    .line 82
    .line 83
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 84
    .line 85
    .line 86
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_3
    check-cast p1, Ljava/lang/Integer;

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    check-cast v1, [Ljava/lang/Integer;

    .line 96
    .line 97
    aget-object p0, v1, p0

    .line 98
    .line 99
    return-object p0

    .line 100
    :pswitch_4
    check-cast p1, Ljava/lang/Integer;

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    check-cast v1, Lz0/r0;

    .line 107
    .line 108
    invoke-interface {v1, p0}, Lz0/r0;->f(I)V

    .line 109
    .line 110
    .line 111
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0

    .line 114
    :pswitch_5
    check-cast p1, LO1/c;

    .line 115
    .line 116
    const-string p0, "$this$offset"

    .line 117
    .line 118
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    check-cast v1, LWb/A;

    .line 122
    .line 123
    iget-object p0, v1, LWb/A;->e:Lz0/z0;

    .line 124
    .line 125
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    invoke-static {p0}, Lqi/a;->b(F)I

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    int-to-long p0, p0

    .line 134
    const/16 v1, 0x20

    .line 135
    .line 136
    shl-long/2addr p0, v1

    .line 137
    int-to-long v0, v0

    .line 138
    const-wide v2, 0xffffffffL

    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    and-long/2addr v0, v2

    .line 144
    or-long/2addr p0, v0

    .line 145
    new-instance v0, LO1/j;

    .line 146
    .line 147
    invoke-direct {v0, p0, p1}, LO1/j;-><init>(J)V

    .line 148
    .line 149
    .line 150
    return-object v0

    .line 151
    :pswitch_6
    check-cast p1, Ljava/lang/Float;

    .line 152
    .line 153
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    check-cast v1, LSb/n4;

    .line 158
    .line 159
    iget p1, v1, LSb/n4;->b:F

    .line 160
    .line 161
    mul-float/2addr p0, p1

    .line 162
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    return-object p0

    .line 167
    :pswitch_7
    check-cast p1, LV0/M;

    .line 168
    .line 169
    const-string p0, "$this$graphicsLayer"

    .line 170
    .line 171
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    check-cast v1, LSb/S0;

    .line 175
    .line 176
    iget-object p0, v1, LSb/S0;->k:LI/c;

    .line 177
    .line 178
    invoke-virtual {p0}, LI/c;->d()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    check-cast p0, Ljava/lang/Number;

    .line 183
    .line 184
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 185
    .line 186
    .line 187
    move-result p0

    .line 188
    invoke-interface {p1, p0}, LV0/M;->F(F)V

    .line 189
    .line 190
    .line 191
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 192
    .line 193
    return-object p0

    .line 194
    nop

    .line 195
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
