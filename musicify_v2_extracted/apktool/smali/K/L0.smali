.class public final synthetic LK/L0;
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
    iput p2, p0, LK/L0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/L0;->b:Ljava/lang/Object;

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
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LK/L0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LK/L0;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lo0/o;

    .line 11
    .line 12
    iput-object v0, v2, Lo0/o;->g0:Lo0/o$a;

    .line 13
    .line 14
    invoke-static {v2}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Lo1/E;->Q()V

    .line 19
    .line 20
    .line 21
    invoke-static {v2}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 26
    .line 27
    .line 28
    invoke-static {v2}, Lo1/s;->a(Lo1/r;)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    check-cast v2, Lmc/v;

    .line 35
    .line 36
    invoke-virtual {v2}, Lmc/v;->d1()V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_1
    check-cast v2, Lm0/q;

    .line 43
    .line 44
    iget-object p0, v2, Lm0/q;->y:Lz0/M;

    .line 45
    .line 46
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, LU0/d;

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_2
    check-cast v2, Lz0/D1;

    .line 54
    .line 55
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Ljava/lang/Number;

    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :pswitch_3
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 71
    .line 72
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 73
    .line 74
    invoke-static {v2, v0, v1, v0}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->getProfileShareUrl()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    if-nez p0, :cond_0

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    new-instance v1, Landroid/content/Intent;

    .line 89
    .line 90
    const-string v3, "android.intent.action.SEND"

    .line 91
    .line 92
    invoke-direct {v1, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const-string v3, "text/plain"

    .line 96
    .line 97
    invoke-virtual {v1, v3}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 98
    .line 99
    .line 100
    const-string v3, "android.intent.extra.TEXT"

    .line 101
    .line 102
    invoke-virtual {v1, v3, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 103
    .line 104
    .line 105
    invoke-static {v1, v0}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {v2, p0}, Landroidx/fragment/app/o;->startActivity(Landroid/content/Intent;)V

    .line 110
    .line 111
    .line 112
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    return-object p0

    .line 115
    :pswitch_4
    sget p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->y:I

    .line 116
    .line 117
    new-instance p0, Lic/c;

    .line 118
    .line 119
    check-cast v2, Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 120
    .line 121
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-direct {p0, v0, v1}, Lic/c;-><init>(Landroidx/fragment/app/t;Landroid/os/Bundle;)V

    .line 130
    .line 131
    .line 132
    return-object p0

    .line 133
    :pswitch_5
    check-cast v2, Lb0/J1;

    .line 134
    .line 135
    iget-object p0, v2, Lb0/J1;->a:Lz0/z0;

    .line 136
    .line 137
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 138
    .line 139
    .line 140
    move-result p0

    .line 141
    const/4 v0, 0x0

    .line 142
    cmpl-float p0, p0, v0

    .line 143
    .line 144
    if-lez p0, :cond_1

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_1
    const/4 v1, 0x0

    .line 148
    :goto_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    return-object p0

    .line 153
    :pswitch_6
    check-cast v2, LZ/i;

    .line 154
    .line 155
    iget-object p0, v2, LZ/i;->q0:Loi/l;

    .line 156
    .line 157
    iget-boolean v0, v2, LZ/i;->p0:Z

    .line 158
    .line 159
    xor-int/2addr v0, v1

    .line 160
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 168
    .line 169
    return-object p0

    .line 170
    :pswitch_7
    check-cast v2, LO4/s;

    .line 171
    .line 172
    iget-object p0, v2, LO4/s;->h:LR4/c;

    .line 173
    .line 174
    iget-boolean v0, p0, LR4/c;->i:Z

    .line 175
    .line 176
    if-eqz v0, :cond_3

    .line 177
    .line 178
    iget-object v0, p0, LR4/c;->j:Landroidx/lifecycle/D;

    .line 179
    .line 180
    iget-object v0, v0, Landroidx/lifecycle/D;->d:Landroidx/lifecycle/u$b;

    .line 181
    .line 182
    sget-object v1, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 183
    .line 184
    if-eq v0, v1, :cond_2

    .line 185
    .line 186
    iget-object v0, p0, LR4/c;->m:Lai/t;

    .line 187
    .line 188
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    check-cast v0, Landroidx/lifecycle/e0$c;

    .line 193
    .line 194
    iget-object p0, p0, LR4/c;->a:LO4/s;

    .line 195
    .line 196
    const/4 v1, 0x4

    .line 197
    invoke-static {p0, v0, v1}, Landroidx/lifecycle/e0$b;->a(Landroidx/lifecycle/g0;Landroidx/lifecycle/e0$c;I)Landroidx/lifecycle/e0;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 202
    .line 203
    const-class v1, LR4/c$a;

    .line 204
    .line 205
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {p0, v0}, Landroidx/lifecycle/e0;->b(Lvi/d;)Landroidx/lifecycle/b0;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    check-cast p0, LR4/c$a;

    .line 214
    .line 215
    iget-object p0, p0, LR4/c$a;->a:Landroidx/lifecycle/SavedStateHandle;

    .line 216
    .line 217
    return-object p0

    .line 218
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 219
    .line 220
    const-string v0, "You cannot access the NavBackStackEntry\'s SavedStateHandle after the NavBackStackEntry is destroyed."

    .line 221
    .line 222
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    throw p0

    .line 226
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 227
    .line 228
    const-string v0, "You cannot access the NavBackStackEntry\'s SavedStateHandle until it is added to the NavController\'s back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state)."

    .line 229
    .line 230
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    throw p0

    .line 234
    :pswitch_8
    check-cast v2, LK/M0;

    .line 235
    .line 236
    iget-wide v0, v2, LK/M0;->e0:J

    .line 237
    .line 238
    new-instance p0, LU0/c;

    .line 239
    .line 240
    invoke-direct {p0, v0, v1}, LU0/c;-><init>(J)V

    .line 241
    .line 242
    .line 243
    return-object p0

    .line 244
    nop

    .line 245
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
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
