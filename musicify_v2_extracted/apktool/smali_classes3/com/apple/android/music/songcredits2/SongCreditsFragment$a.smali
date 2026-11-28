.class public final Lcom/apple/android/music/songcredits2/SongCreditsFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/songcredits2/SongCreditsFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/songcredits2/SongCreditsFragment;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/songcredits2/SongCreditsFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment$a;->a:Lcom/apple/android/music/songcredits2/SongCreditsFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment$a;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    move-object/from16 p1, p2

    .line 5
    .line 6
    check-cast p1, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    and-int/lit8 p1, p1, 0x3

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 25
    .line 26
    .line 27
    goto/16 :goto_1

    .line 28
    .line 29
    :cond_1
    :goto_0
    sget p1, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->d:I

    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment$a;->b:Lz0/t0;

    .line 32
    .line 33
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    move-object v0, p1

    .line 38
    check-cast v0, Lcom/apple/android/music/songcredits2/viewmodel/a;

    .line 39
    .line 40
    const p1, -0x40e540d3

    .line 41
    .line 42
    .line 43
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 44
    .line 45
    .line 46
    iget-object v9, p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment$a;->a:Lcom/apple/android/music/songcredits2/SongCreditsFragment;

    .line 47
    .line 48
    invoke-interface {v6, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 57
    .line 58
    if-nez p0, :cond_2

    .line 59
    .line 60
    if-ne p1, v1, :cond_3

    .line 61
    .line 62
    :cond_2
    new-instance v7, Lcom/apple/android/music/songcredits2/a;

    .line 63
    .line 64
    const-class v10, Lcom/apple/android/music/songcredits2/SongCreditsFragment;

    .line 65
    .line 66
    const-string v11, "onLyricsClicked"

    .line 67
    .line 68
    const/4 v8, 0x0

    .line 69
    const-string v12, "onLyricsClicked()V"

    .line 70
    .line 71
    const/4 v13, 0x0

    .line 72
    invoke-direct/range {v7 .. v13}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v6, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    move-object p1, v7

    .line 79
    :cond_3
    check-cast p1, Lvi/g;

    .line 80
    .line 81
    invoke-interface {v6}, Lz0/n;->J()V

    .line 82
    .line 83
    .line 84
    check-cast p1, Loi/a;

    .line 85
    .line 86
    const p0, -0x40e538ed

    .line 87
    .line 88
    .line 89
    invoke-interface {v6, p0}, Lz0/n;->P(I)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v6, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    if-nez p0, :cond_4

    .line 101
    .line 102
    if-ne v2, v1, :cond_5

    .line 103
    .line 104
    :cond_4
    new-instance v7, Lcom/apple/android/music/songcredits2/b;

    .line 105
    .line 106
    const-class v10, Lcom/apple/android/music/songcredits2/SongCreditsFragment;

    .line 107
    .line 108
    const-string v11, "onCreditArtistClicked"

    .line 109
    .line 110
    const/4 v8, 0x2

    .line 111
    const-string v12, "onCreditArtistClicked(Lcom/apple/android/music/songcredits2/viewmodel/CreditItem$CreditArtist;I)V"

    .line 112
    .line 113
    const/4 v13, 0x0

    .line 114
    invoke-direct/range {v7 .. v13}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 115
    .line 116
    .line 117
    invoke-interface {v6, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    move-object v2, v7

    .line 121
    :cond_5
    check-cast v2, Lvi/g;

    .line 122
    .line 123
    invoke-interface {v6}, Lz0/n;->J()V

    .line 124
    .line 125
    .line 126
    check-cast v2, Loi/p;

    .line 127
    .line 128
    const p0, -0x40e52fc9

    .line 129
    .line 130
    .line 131
    invoke-interface {v6, p0}, Lz0/n;->P(I)V

    .line 132
    .line 133
    .line 134
    invoke-interface {v6, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result p0

    .line 138
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    if-nez p0, :cond_6

    .line 143
    .line 144
    if-ne v3, v1, :cond_7

    .line 145
    .line 146
    :cond_6
    new-instance v7, Lcom/apple/android/music/songcredits2/c;

    .line 147
    .line 148
    const-class v10, Lcom/apple/android/music/songcredits2/SongCreditsFragment;

    .line 149
    .line 150
    const-string v11, "onCreditArtistLongClicked"

    .line 151
    .line 152
    const/4 v8, 0x2

    .line 153
    const-string v12, "onCreditArtistLongClicked(Lcom/apple/android/music/songcredits2/viewmodel/CreditItem$CreditArtist;I)V"

    .line 154
    .line 155
    const/4 v13, 0x0

    .line 156
    invoke-direct/range {v7 .. v13}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 157
    .line 158
    .line 159
    invoke-interface {v6, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    move-object v3, v7

    .line 163
    :cond_7
    check-cast v3, Lvi/g;

    .line 164
    .line 165
    invoke-interface {v6}, Lz0/n;->J()V

    .line 166
    .line 167
    .line 168
    check-cast v3, Loi/p;

    .line 169
    .line 170
    const p0, -0x40e526ef

    .line 171
    .line 172
    .line 173
    invoke-interface {v6, p0}, Lz0/n;->P(I)V

    .line 174
    .line 175
    .line 176
    invoke-interface {v6, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result p0

    .line 180
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    if-nez p0, :cond_8

    .line 185
    .line 186
    if-ne v4, v1, :cond_9

    .line 187
    .line 188
    :cond_8
    new-instance v7, Lcom/apple/android/music/songcredits2/d;

    .line 189
    .line 190
    const-class v10, Lcom/apple/android/music/songcredits2/SongCreditsFragment;

    .line 191
    .line 192
    const-string v11, "onPlayButtonClicked"

    .line 193
    .line 194
    const/4 v8, 0x0

    .line 195
    const-string v12, "onPlayButtonClicked()V"

    .line 196
    .line 197
    const/4 v13, 0x0

    .line 198
    invoke-direct/range {v7 .. v13}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 199
    .line 200
    .line 201
    invoke-interface {v6, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    move-object v4, v7

    .line 205
    :cond_9
    check-cast v4, Lvi/g;

    .line 206
    .line 207
    invoke-interface {v6}, Lz0/n;->J()V

    .line 208
    .line 209
    .line 210
    check-cast v4, Loi/a;

    .line 211
    .line 212
    const p0, -0x40e51e47

    .line 213
    .line 214
    .line 215
    invoke-interface {v6, p0}, Lz0/n;->P(I)V

    .line 216
    .line 217
    .line 218
    invoke-interface {v6, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result p0

    .line 222
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    if-nez p0, :cond_a

    .line 227
    .line 228
    if-ne v5, v1, :cond_b

    .line 229
    .line 230
    :cond_a
    new-instance v5, LSb/w1;

    .line 231
    .line 232
    const/16 p0, 0x9

    .line 233
    .line 234
    invoke-direct {v5, v9, p0}, LSb/w1;-><init>(Ljava/lang/Object;I)V

    .line 235
    .line 236
    .line 237
    invoke-interface {v6, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    :cond_b
    check-cast v5, Loi/a;

    .line 241
    .line 242
    invoke-interface {v6}, Lz0/n;->J()V

    .line 243
    .line 244
    .line 245
    const/4 v7, 0x0

    .line 246
    move-object v1, p1

    .line 247
    invoke-static/range {v0 .. v7}, Lhb/q;->a(Lcom/apple/android/music/songcredits2/viewmodel/a;Loi/a;Loi/p;Loi/p;Loi/a;Loi/a;Lz0/n;I)V

    .line 248
    .line 249
    .line 250
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 251
    .line 252
    return-object p0
.end method
