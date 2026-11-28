.class public final synthetic Lb9/i;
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
    iput p2, p0, Lb9/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb9/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lb9/i;->c:Ljava/lang/Object;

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
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lb9/i;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, Lb9/i;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, Lb9/i;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    new-instance p0, Ly7/H$b;

    .line 12
    .line 13
    check-cast v2, LD7/p$c;

    .line 14
    .line 15
    iget-object v0, v2, LD7/p$c;->b:Ljava/util/List;

    .line 16
    .line 17
    invoke-direct {p0, v0}, Ly7/H$b;-><init>(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    check-cast v1, Loi/l;

    .line 21
    .line 22
    invoke-interface {v1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_0
    check-cast v1, Lm0/q;

    .line 29
    .line 30
    iget-boolean p0, v1, Lm0/q;->d:Z

    .line 31
    .line 32
    if-nez p0, :cond_0

    .line 33
    .line 34
    check-cast v2, Ll0/b1;

    .line 35
    .line 36
    iget-object p0, v2, Ll0/b1;->c0:LK/l0;

    .line 37
    .line 38
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    const/4 v0, 0x7

    .line 43
    iget-object p0, p0, LK/l0;->X:LT0/I;

    .line 44
    .line 45
    invoke-interface {p0, v0}, LT0/I;->v(I)Z

    .line 46
    .line 47
    .line 48
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_1
    check-cast v1, Lk7/g;

    .line 52
    .line 53
    const/4 p0, 0x1

    .line 54
    iput-boolean p0, v1, Lk7/g;->c:Z

    .line 55
    .line 56
    iget-object p0, v1, Lk7/g;->b:Lz0/C0;

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    check-cast v2, Loi/a;

    .line 62
    .line 63
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0

    .line 69
    :pswitch_2
    check-cast v2, Lz0/r0;

    .line 70
    .line 71
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    check-cast p0, Ljava/lang/Number;

    .line 76
    .line 77
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    check-cast v1, LO1/c;

    .line 82
    .line 83
    invoke-interface {v1, p0}, LO1/c;->q1(I)F

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    new-instance v0, LO1/f;

    .line 88
    .line 89
    invoke-direct {v0, p0}, LO1/f;-><init>(F)V

    .line 90
    .line 91
    .line 92
    return-object v0

    .line 93
    :pswitch_3
    check-cast v1, Loi/l;

    .line 94
    .line 95
    check-cast v2, Lcom/apple/android/music/common/y;

    .line 96
    .line 97
    invoke-interface {v1, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0

    .line 103
    :pswitch_4
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 104
    .line 105
    check-cast v1, Lkotlin/jvm/internal/F;

    .line 106
    .line 107
    iget-object p0, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast p0, Lq8/R1;

    .line 110
    .line 111
    const/4 v3, 0x0

    .line 112
    if-eqz p0, :cond_1

    .line 113
    .line 114
    iget-object p0, p0, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 115
    .line 116
    if-eqz p0, :cond_1

    .line 117
    .line 118
    invoke-virtual {p0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 119
    .line 120
    .line 121
    :cond_1
    iget-object p0, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast p0, Lq8/R1;

    .line 124
    .line 125
    if-eqz p0, :cond_2

    .line 126
    .line 127
    iget-object p0, p0, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 128
    .line 129
    if-eqz p0, :cond_2

    .line 130
    .line 131
    const/16 v4, 0x8

    .line 132
    .line 133
    invoke-virtual {p0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 134
    .line 135
    .line 136
    :cond_2
    iget-object p0, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 137
    .line 138
    if-eqz p0, :cond_5

    .line 139
    .line 140
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 141
    .line 142
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 143
    .line 144
    const-string v1, "playlistPageController"

    .line 145
    .line 146
    if-eqz p0, :cond_4

    .line 147
    .line 148
    invoke-virtual {p0, v3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setInSearchMode(Z)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->z1()Lm7/f;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-virtual {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->w1(Lm7/f;)V

    .line 156
    .line 157
    .line 158
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 159
    .line 160
    if-eqz p0, :cond_3

    .line 161
    .line 162
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_3
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    throw v0

    .line 170
    :cond_4
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw v0

    .line 174
    :cond_5
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 175
    .line 176
    return-object p0

    .line 177
    :pswitch_5
    sget p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;->f:I

    .line 178
    .line 179
    check-cast v2, Lz0/t0;

    .line 180
    .line 181
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    check-cast p0, Ljava/lang/String;

    .line 186
    .line 187
    check-cast v1, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;

    .line 188
    .line 189
    invoke-virtual {v1, p0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;->z1(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 193
    .line 194
    return-object p0

    .line 195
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
