.class public final synthetic LK/k1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LK/k1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/k1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LK/k1;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LK/k1;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Lq0/j;

    .line 10
    .line 11
    invoke-virtual {v1}, Lq0/j;->b()Lq0/J;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    iget-object v0, v1, Lq0/j;->e:Lz0/C0;

    .line 16
    .line 17
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {p0, v0}, Lq0/J;->c(Ljava/lang/Object;)F

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-virtual {v1}, Lq0/j;->b()Lq0/J;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v2, v1, Lq0/j;->f:Lz0/M;

    .line 30
    .line 31
    invoke-virtual {v2}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-interface {v0, v2}, Lq0/J;->c(Ljava/lang/Object;)F

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    sub-float/2addr v0, p0

    .line 40
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-nez v3, :cond_2

    .line 49
    .line 50
    const v3, 0x358637bd    # 1.0E-6f

    .line 51
    .line 52
    .line 53
    cmpl-float v2, v2, v3

    .line 54
    .line 55
    if-lez v2, :cond_2

    .line 56
    .line 57
    iget-object v1, v1, Lq0/j;->g:Lz0/z0;

    .line 58
    .line 59
    invoke-virtual {v1}, Lz0/p1;->a()F

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-nez v2, :cond_1

    .line 68
    .line 69
    invoke-virtual {v1}, Lz0/p1;->a()F

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    sub-float/2addr v1, p0

    .line 74
    div-float/2addr v1, v0

    .line 75
    cmpg-float p0, v1, v3

    .line 76
    .line 77
    if-gez p0, :cond_0

    .line 78
    .line 79
    const/4 v1, 0x0

    .line 80
    goto :goto_1

    .line 81
    :cond_0
    const p0, 0x3f7fffef    # 0.999999f

    .line 82
    .line 83
    .line 84
    cmpl-float p0, v1, p0

    .line 85
    .line 86
    if-lez p0, :cond_3

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 90
    .line 91
    const-string v0, "The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?"

    .line 92
    .line 93
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p0

    .line 97
    :cond_2
    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 98
    .line 99
    :cond_3
    :goto_1
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :pswitch_0
    check-cast v1, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 105
    .line 106
    invoke-static {v1}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$getHandle$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    const-string v0, "reload(): could not resolve handle="

    .line 111
    .line 112
    const-string v1, " to a profileId"

    .line 113
    .line 114
    invoke-static {v0, p0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    return-object p0

    .line 119
    :pswitch_1
    check-cast v1, LK/p1;

    .line 120
    .line 121
    iget-object p0, v1, LK/p1;->a:Lz0/A0;

    .line 122
    .line 123
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    if-nez p0, :cond_4

    .line 128
    .line 129
    const/4 v0, 0x1

    .line 130
    :cond_4
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0

    .line 135
    :pswitch_2
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 136
    .line 137
    check-cast v1, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 138
    .line 139
    invoke-virtual {v1, v0}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->v1(Z)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->blockProfile()V

    .line 147
    .line 148
    .line 149
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0

    .line 152
    :pswitch_3
    sget p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 153
    .line 154
    check-cast v1, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 155
    .line 156
    invoke-static {v1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    iget-object v5, v1, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->d:LO4/L;

    .line 161
    .line 162
    const/4 v6, 0x0

    .line 163
    const v3, 0x7f0a09bf

    .line 164
    .line 165
    .line 166
    const/4 v4, 0x0

    .line 167
    const/16 v7, 0xa

    .line 168
    .line 169
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 170
    .line 171
    .line 172
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    return-object p0

    .line 175
    :pswitch_4
    new-instance p0, Lcom/apple/android/music/common/views/b0;

    .line 176
    .line 177
    const v0, 0x7f0a03d9

    .line 178
    .line 179
    .line 180
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 181
    .line 182
    .line 183
    check-cast v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 184
    .line 185
    invoke-virtual {v1, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 186
    .line 187
    .line 188
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 189
    .line 190
    return-object p0

    .line 191
    :pswitch_5
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 192
    .line 193
    invoke-static {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->t1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)Lic/a;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    return-object p0

    .line 198
    :pswitch_6
    check-cast v1, Lb0/T1;

    .line 199
    .line 200
    iget-object p0, v1, Lb0/T1;->b:Lz1/c;

    .line 201
    .line 202
    iget-object v0, v1, Lb0/T1;->a:Lz0/C0;

    .line 203
    .line 204
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    check-cast v0, Lz1/Q;

    .line 209
    .line 210
    if-eqz v0, :cond_5

    .line 211
    .line 212
    iget-object v0, v0, Lz1/Q;->a:Lz1/P;

    .line 213
    .line 214
    iget-object v0, v0, Lz1/P;->a:Lz1/c;

    .line 215
    .line 216
    goto :goto_2

    .line 217
    :cond_5
    const/4 v0, 0x0

    .line 218
    :goto_2
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result p0

    .line 222
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    return-object p0

    .line 227
    :pswitch_7
    check-cast v1, LK/m1;

    .line 228
    .line 229
    iget-object p0, v1, LK/m1;->L:LK/p1;

    .line 230
    .line 231
    iget-object p0, p0, LK/p1;->a:Lz0/A0;

    .line 232
    .line 233
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 234
    .line 235
    .line 236
    move-result p0

    .line 237
    int-to-float p0, p0

    .line 238
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    return-object p0

    .line 243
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
