.class public final synthetic LTa/Y;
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
    iput p2, p0, LTa/Y;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LTa/Y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LTa/Y;->c:Ljava/lang/Object;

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
    .locals 4

    .line 1
    iget-object v0, p0, LTa/Y;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LTa/Y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LTa/Y;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget-object p0, Lcom/apple/android/music/replayinapp/a;->Companion:Lcom/apple/android/music/replayinapp/a$a;

    .line 11
    .line 12
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Comparison;->getType()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    invoke-static {v1, p0}, Lcom/apple/android/music/replayinapp/a$a;->c(Ljava/lang/String;Z)Lcom/apple/android/music/replayinapp/a;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    check-cast v0, Loi/l;

    .line 29
    .line 30
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 37
    .line 38
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistSession()LJ9/a;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-eqz p0, :cond_1

    .line 49
    .line 50
    sget-object v2, LJ9/a$a;->END:LJ9/a$a;

    .line 51
    .line 52
    invoke-interface {p0, v2}, LJ9/a;->t(LJ9/a$a;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    check-cast v0, Lz0/t0;

    .line 56
    .line 57
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Lkotlin/Pair;

    .line 62
    .line 63
    invoke-virtual {p0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    check-cast p0, Ljava/lang/Number;

    .line 68
    .line 69
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    const/4 v2, -0x1

    .line 74
    if-eq p0, v2, :cond_2

    .line 75
    .line 76
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Lkotlin/Pair;

    .line 81
    .line 82
    invoke-virtual {p0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    check-cast p0, Ljava/lang/Number;

    .line 87
    .line 88
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    if-eq p0, v2, :cond_2

    .line 93
    .line 94
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    check-cast v1, Lkotlin/Pair;

    .line 103
    .line 104
    invoke-virtual {v1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    check-cast v1, Ljava/lang/Number;

    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    check-cast v3, Lkotlin/Pair;

    .line 119
    .line 120
    invoke-virtual {v3}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    check-cast v3, Ljava/lang/Number;

    .line 125
    .line 126
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    invoke-virtual {p0, v1, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->moveItem(II)V

    .line 131
    .line 132
    .line 133
    :cond_2
    new-instance p0, Lkotlin/Pair;

    .line 134
    .line 135
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-direct {p0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    invoke-interface {v0, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0

    .line 152
    :pswitch_1
    check-cast v1, Loi/l;

    .line 153
    .line 154
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;

    .line 155
    .line 156
    invoke-static {v1, v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->b(Loi/l;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$e$a;)Lkotlin/Unit;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    return-object p0

    .line 161
    :pswitch_2
    check-cast v0, Lz0/t0;

    .line 162
    .line 163
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    check-cast p0, Loi/a;

    .line 168
    .line 169
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    check-cast p0, LO1/f;

    .line 174
    .line 175
    iget p0, p0, LO1/f;->a:F

    .line 176
    .line 177
    const-string v0, "density"

    .line 178
    .line 179
    check-cast v1, LO1/c;

    .line 180
    .line 181
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-interface {v1, p0}, LO1/c;->A1(F)F

    .line 185
    .line 186
    .line 187
    move-result p0

    .line 188
    const/high16 v0, 0x40a00000    # 5.0f

    .line 189
    .line 190
    div-float/2addr p0, v0

    .line 191
    float-to-int p0, p0

    .line 192
    int-to-float p0, p0

    .line 193
    mul-float/2addr p0, v0

    .line 194
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    return-object p0

    .line 199
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
