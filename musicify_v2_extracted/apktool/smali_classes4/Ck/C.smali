.class public final synthetic LCk/C;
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
    iput p2, p0, LCk/C;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/C;->b:Ljava/lang/Object;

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
    iget-object v2, p0, LCk/C;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LCk/C;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lx0/v;

    .line 11
    .line 12
    iget-object p0, v2, Lx0/v;->l:Lz0/C0;

    .line 13
    .line 14
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-nez p0, :cond_1

    .line 19
    .line 20
    iget-object p0, v2, Lx0/v;->j:Lz0/z0;

    .line 21
    .line 22
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget-object v1, v2, Lx0/v;->g:Lz0/C0;

    .line 31
    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-virtual {v2, p0, v1, v0}, Lx0/v;->c(FFLjava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    :cond_1
    :goto_0
    return-object p0

    .line 49
    :pswitch_0
    check-cast v2, Lfk/b0;

    .line 50
    .line 51
    iget-object p0, v2, Lfk/b0;->b:Lfk/C;

    .line 52
    .line 53
    if-eqz p0, :cond_2

    .line 54
    .line 55
    invoke-interface {p0}, Lfk/C;->childSerializers()[Lbk/c;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-nez p0, :cond_3

    .line 60
    .line 61
    :cond_2
    sget-object p0, Lfk/c0;->a:[Lbk/c;

    .line 62
    .line 63
    :cond_3
    return-object p0

    .line 64
    :pswitch_1
    check-cast v2, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

    .line 65
    .line 66
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 71
    .line 72
    .line 73
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0

    .line 76
    :pswitch_2
    sget p0, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->b:I

    .line 77
    .line 78
    check-cast v2, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;

    .line 79
    .line 80
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->s1()Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {p0, v1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->setEditMode(Z)V

    .line 85
    .line 86
    .line 87
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0

    .line 90
    :pswitch_3
    sget-object p0, Lcom/apple/android/music/library2/J;->t:Lcom/apple/android/music/library2/J$a;

    .line 91
    .line 92
    invoke-static {}, LA/b;->g()Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    if-eqz p0, :cond_4

    .line 97
    .line 98
    sget-object p0, LQb/a;->a:LQb/a;

    .line 99
    .line 100
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    invoke-static {}, LQb/a;->j()Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    if-eqz p0, :cond_4

    .line 108
    .line 109
    check-cast v2, Lcom/apple/android/music/library2/J;

    .line 110
    .line 111
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->B0()V

    .line 112
    .line 113
    .line 114
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    .line 116
    return-object p0

    .line 117
    :pswitch_4
    const-string p0, "uriPattern"

    .line 118
    .line 119
    check-cast v2, Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    new-instance p0, LO4/E;

    .line 125
    .line 126
    invoke-direct {p0, v2, v0, v0}, LO4/E;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    return-object p0

    .line 130
    :pswitch_5
    check-cast v2, LCk/E;

    .line 131
    .line 132
    invoke-virtual {v2}, LCk/E;->invoke()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p0

    .line 138
    :pswitch_6
    sget-object p0, LK/E0;->a:Lz0/T;

    .line 139
    .line 140
    check-cast v2, LK/c;

    .line 141
    .line 142
    invoke-static {v2, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    check-cast p0, LK/B0;

    .line 147
    .line 148
    instance-of v1, p0, LK/I0;

    .line 149
    .line 150
    if-nez v1, :cond_5

    .line 151
    .line 152
    new-instance v1, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    const-string v3, "clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: "

    .line 155
    .line 156
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-static {v1}, LR/d;->a(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    :cond_5
    iget-object v1, v2, LK/c;->a0:LK/I0;

    .line 170
    .line 171
    check-cast p0, LK/I0;

    .line 172
    .line 173
    iput-object p0, v2, LK/c;->a0:LK/I0;

    .line 174
    .line 175
    if-eqz v1, :cond_8

    .line 176
    .line 177
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result p0

    .line 181
    if-nez p0, :cond_8

    .line 182
    .line 183
    iget-object p0, v2, LK/c;->c0:Lo1/j;

    .line 184
    .line 185
    if-nez p0, :cond_6

    .line 186
    .line 187
    iget-boolean v1, v2, LK/c;->j0:Z

    .line 188
    .line 189
    if-nez v1, :cond_8

    .line 190
    .line 191
    :cond_6
    if-eqz p0, :cond_7

    .line 192
    .line 193
    invoke-virtual {v2, p0}, Lo1/m;->s2(Lo1/j;)V

    .line 194
    .line 195
    .line 196
    :cond_7
    iput-object v0, v2, LK/c;->c0:Lo1/j;

    .line 197
    .line 198
    invoke-virtual {v2}, LK/c;->B2()V

    .line 199
    .line 200
    .line 201
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 202
    .line 203
    return-object p0

    .line 204
    :pswitch_7
    check-cast v2, LCk/K;

    .line 205
    .line 206
    iget-object p0, v2, LCk/K;->k:Lz0/C0;

    .line 207
    .line 208
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    if-eqz p0, :cond_9

    .line 213
    .line 214
    goto :goto_1

    .line 215
    :cond_9
    const/4 v1, 0x0

    .line 216
    :goto_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    return-object p0

    .line 221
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
