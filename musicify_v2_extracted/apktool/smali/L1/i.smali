.class public final synthetic LL1/i;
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
    iput p2, p0, LL1/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LL1/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LL1/i;->c:Ljava/lang/Object;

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
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LL1/i;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v3, p0, LL1/i;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LL1/i;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast v3, Loi/p;

    .line 17
    .line 18
    check-cast v2, Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v3, p0, v2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0

    .line 26
    :pswitch_0
    check-cast v3, Ll0/P0;

    .line 27
    .line 28
    iget-object p0, v3, Ll0/P0;->V:Ll0/m1;

    .line 29
    .line 30
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 31
    .line 32
    .line 33
    iget-boolean p0, v3, LO0/i$c;->H:Z

    .line 34
    .line 35
    if-eqz p0, :cond_0

    .line 36
    .line 37
    sget-object p0, Lp1/o0;->t:Lz0/E1;

    .line 38
    .line 39
    invoke-static {v3, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Lp1/r1;

    .line 44
    .line 45
    invoke-interface {p0}, Lp1/r1;->b()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 v1, 0x2

    .line 53
    :goto_0
    check-cast v2, Lkotlin/jvm/internal/D;

    .line 54
    .line 55
    iget p0, v2, Lkotlin/jvm/internal/D;->a:I

    .line 56
    .line 57
    mul-int/2addr v1, p0

    .line 58
    mul-int/lit8 p0, p0, -0x1

    .line 59
    .line 60
    iput p0, v2, Lkotlin/jvm/internal/D;->a:I

    .line 61
    .line 62
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :pswitch_1
    check-cast v2, Loi/a;

    .line 68
    .line 69
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    check-cast v3, Lkotlin/jvm/internal/F;

    .line 74
    .line 75
    iput-object p0, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/player2/m;->OVERFLOW:Lcom/apple/android/music/player2/m;

    .line 81
    .line 82
    check-cast v2, Lcom/apple/android/music/player2/m;

    .line 83
    .line 84
    invoke-virtual {v2}, Lcom/apple/android/music/player2/m;->getId()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v3, Loi/p;

    .line 93
    .line 94
    invoke-interface {v3, p0, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0

    .line 100
    :pswitch_3
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 101
    .line 102
    check-cast v2, Lz0/t0;

    .line 103
    .line 104
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    check-cast p0, Ljava/util/List;

    .line 109
    .line 110
    check-cast p0, Ljava/lang/Iterable;

    .line 111
    .line 112
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    if-eqz v4, :cond_2

    .line 121
    .line 122
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    add-int/lit8 v5, v0, 0x1

    .line 127
    .line 128
    if-ltz v0, :cond_1

    .line 129
    .line 130
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 131
    .line 132
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 136
    .line 137
    .line 138
    move v0, v5

    .line 139
    goto :goto_1

    .line 140
    :cond_1
    invoke-static {}, Lbi/o;->z()V

    .line 141
    .line 142
    .line 143
    const/4 p0, 0x0

    .line 144
    throw p0

    .line 145
    :cond_2
    check-cast v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 146
    .line 147
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Ljava/util/List;

    .line 156
    .line 157
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->cacheNewItemPositions(Ljava/util/List;)V

    .line 158
    .line 159
    .line 160
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 161
    .line 162
    return-object p0

    .line 163
    :pswitch_4
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 164
    .line 165
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 166
    .line 167
    check-cast v2, Lcom/apple/android/music/ui/modal/O0;

    .line 168
    .line 169
    invoke-virtual {v3, v2}, LYb/f;->showModalBottomSheet(Lcom/apple/android/music/ui/modal/O0;)V

    .line 170
    .line 171
    .line 172
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    return-object p0

    .line 175
    :pswitch_5
    sget p0, Landroidx/compose/ui/tooling/PreviewActivity;->W:I

    .line 176
    .line 177
    check-cast v3, Lz0/r0;

    .line 178
    .line 179
    invoke-interface {v3}, Lz0/r0;->p()I

    .line 180
    .line 181
    .line 182
    move-result p0

    .line 183
    add-int/2addr p0, v1

    .line 184
    check-cast v2, [Ljava/lang/Object;

    .line 185
    .line 186
    array-length v0, v2

    .line 187
    rem-int/2addr p0, v0

    .line 188
    invoke-interface {v3, p0}, Lz0/r0;->f(I)V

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
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
