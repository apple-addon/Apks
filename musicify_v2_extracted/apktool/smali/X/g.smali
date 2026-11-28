.class public final synthetic LX/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LX/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LX/g;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 14

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LX/g;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, LX/g;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LX/g;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, Lw0/n4;

    .line 12
    .line 13
    iget-object p0, v2, Lw0/n4;->d:Lx0/v;

    .line 14
    .line 15
    iget-object p0, p0, Lx0/v;->d:Loi/l;

    .line 16
    .line 17
    sget-object v3, Lw0/o4;->PartiallyExpanded:Lw0/o4;

    .line 18
    .line 19
    invoke-interface {p0, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Ljava/lang/Boolean;

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    new-instance p0, Lw0/K2;

    .line 32
    .line 33
    invoke-direct {p0, v2, v0}, Lw0/K2;-><init>(Lw0/n4;Lkotlin/coroutines/Continuation;)V

    .line 34
    .line 35
    .line 36
    const/4 v2, 0x3

    .line 37
    check-cast v1, LNj/G;

    .line 38
    .line 39
    invoke-static {v1, v0, v0, p0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 40
    .line 41
    .line 42
    :cond_0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_0
    check-cast v1, Loi/a;

    .line 46
    .line 47
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lm1/A;

    .line 52
    .line 53
    check-cast v2, Li0/h;

    .line 54
    .line 55
    invoke-interface {v2, p0}, Li0/h;->N(Lm1/A;)J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    invoke-static {v0, v1}, LE1/M;->s(J)J

    .line 60
    .line 61
    .line 62
    move-result-wide v0

    .line 63
    new-instance p0, LO1/j;

    .line 64
    .line 65
    invoke-direct {p0, v0, v1}, LO1/j;-><init>(J)V

    .line 66
    .line 67
    .line 68
    return-object p0

    .line 69
    :pswitch_1
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 70
    .line 71
    check-cast v1, Lz0/t0;

    .line 72
    .line 73
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    check-cast p0, LQ7/e;

    .line 78
    .line 79
    if-eqz p0, :cond_1

    .line 80
    .line 81
    iget-object p0, p0, LQ7/e;->g:Loi/a;

    .line 82
    .line 83
    if-eqz p0, :cond_1

    .line 84
    .line 85
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    :cond_1
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->banner:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 89
    .line 90
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 91
    .line 92
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    check-cast p0, LQ7/e;

    .line 97
    .line 98
    if-eqz p0, :cond_2

    .line 99
    .line 100
    iget-object p0, p0, LQ7/e;->i:Ljava/lang/String;

    .line 101
    .line 102
    move-object v6, p0

    .line 103
    goto :goto_0

    .line 104
    :cond_2
    move-object v6, v0

    .line 105
    :goto_0
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    check-cast p0, LQ7/e;

    .line 110
    .line 111
    if-eqz p0, :cond_3

    .line 112
    .line 113
    iget-object v0, p0, LQ7/e;->k:Ljava/lang/String;

    .line 114
    .line 115
    :cond_3
    move-object v11, v0

    .line 116
    move-object v3, v2

    .line 117
    check-cast v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 118
    .line 119
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    const/4 v10, 0x0

    .line 123
    const/4 v12, 0x0

    .line 124
    const/4 v7, 0x0

    .line 125
    const/4 v8, 0x0

    .line 126
    const/4 v9, 0x0

    .line 127
    const/16 v13, 0x200

    .line 128
    .line 129
    invoke-static/range {v3 .. v13}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 130
    .line 131
    .line 132
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0

    .line 135
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 136
    .line 137
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 138
    .line 139
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    const v0, 0x7f0b008a

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 147
    .line 148
    .line 149
    move-result p0

    .line 150
    sget-object v0, LTa/s;->a:LTa/s;

    .line 151
    .line 152
    int-to-long v3, p0

    .line 153
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    check-cast v1, LNj/G;

    .line 157
    .line 158
    invoke-static {v1, v3, v4}, LTa/s;->g(LNj/G;J)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    const-string v1, "requireContext(...)"

    .line 170
    .line 171
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->goToEditCoverFragment(Landroid/content/Context;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->D1()V

    .line 178
    .line 179
    .line 180
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    .line 182
    return-object p0

    .line 183
    :pswitch_3
    check-cast v2, Lz0/M;

    .line 184
    .line 185
    invoke-virtual {v2}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    check-cast p0, LX/C;

    .line 190
    .line 191
    new-instance v0, LW/z0;

    .line 192
    .line 193
    check-cast v1, LX/d;

    .line 194
    .line 195
    iget-object v2, v1, LX/U;->d:LX/M;

    .line 196
    .line 197
    iget-object v2, v2, LX/M;->f:LW/a0;

    .line 198
    .line 199
    invoke-virtual {v2}, LW/a0;->getValue()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    check-cast v2, Lui/f;

    .line 204
    .line 205
    invoke-direct {v0, v2, p0}, LW/z0;-><init>(Lui/f;LW/r;)V

    .line 206
    .line 207
    .line 208
    new-instance v2, LX/F;

    .line 209
    .line 210
    invoke-direct {v2, v1, p0, v0}, LX/F;-><init>(LX/d;LX/C;LW/z0;)V

    .line 211
    .line 212
    .line 213
    return-object v2

    .line 214
    nop

    .line 215
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
