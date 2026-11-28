.class public final Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Ljava/lang/Long;",
        "Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;",
        "Ljava/lang/Long;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Long;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    xor-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 14
    .line 15
    iput-boolean v0, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->h1:Z

    .line 16
    .line 17
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;->size()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    long-to-int v2, v2

    .line 24
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    .line 26
    .line 27
    new-instance v2, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    :goto_0
    int-to-long v5, v4

    .line 35
    invoke-virtual {p2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;->size()J

    .line 36
    .line 37
    .line 38
    move-result-wide v7

    .line 39
    cmp-long v7, v5, v7

    .line 40
    .line 41
    if-gez v7, :cond_0

    .line 42
    .line 43
    invoke-virtual {p2, v5, v6}, Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;->get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v6, ", "

    .line 59
    .line 60
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    add-int/lit8 v4, v4, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    if-eqz v3, :cond_3

    .line 74
    .line 75
    iget-object p2, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 76
    .line 77
    invoke-virtual {p2}, Lcom/apple/android/music/player/i1;->B()Z

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-eqz p2, :cond_3

    .line 82
    .line 83
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    iget-object v4, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 88
    .line 89
    invoke-virtual {v4}, Lcom/apple/android/music/player/i1;->y()Lcom/apple/android/music/ttml/j;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    add-int/lit8 p2, p2, 0x1

    .line 94
    .line 95
    invoke-virtual {v4, p2}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    if-eqz p2, :cond_1

    .line 100
    .line 101
    invoke-virtual {p2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {p2}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getEnd()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    sub-int/2addr p2, v3

    .line 114
    goto :goto_1

    .line 115
    :cond_1
    const/4 p2, -0x1

    .line 116
    :goto_1
    const/16 v3, 0xc8

    .line 117
    .line 118
    invoke-static {v3, p2}, Ljava/lang/Math;->max(II)I

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    const/16 v3, 0x2ee

    .line 123
    .line 124
    invoke-static {v3, p2}, Ljava/lang/Math;->min(II)I

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    int-to-float p2, p2

    .line 129
    const/high16 v3, 0x43480000    # 200.0f

    .line 130
    .line 131
    cmpg-float v4, v3, p2

    .line 132
    .line 133
    if-gtz v4, :cond_2

    .line 134
    .line 135
    const v4, 0x443b8000    # 750.0f

    .line 136
    .line 137
    .line 138
    cmpg-float v5, p2, v4

    .line 139
    .line 140
    if-gtz v5, :cond_2

    .line 141
    .line 142
    sub-float/2addr p2, v3

    .line 143
    const v3, 0x44098000    # 550.0f

    .line 144
    .line 145
    .line 146
    div-float/2addr p2, v3

    .line 147
    const/high16 v3, 0x43f00000    # 480.0f

    .line 148
    .line 149
    invoke-static {v3, v4, p2}, Lla/f0;->D(FFF)F

    .line 150
    .line 151
    .line 152
    move-result p2

    .line 153
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 154
    .line 155
    .line 156
    move-result p2

    .line 157
    iget-object v3, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 158
    .line 159
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/f;->a()Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;->getSuggestedLineOffset()I

    .line 164
    .line 165
    .line 166
    move-result v3

    .line 167
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    if-eq p2, v3, :cond_3

    .line 172
    .line 173
    neg-int v3, p2

    .line 174
    invoke-static {v1, v3}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->d2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I)V

    .line 175
    .line 176
    .line 177
    iget-object v3, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 178
    .line 179
    int-to-long v4, p2

    .line 180
    iput-wide v4, v3, Landroidx/recyclerview/widget/RecyclerView$k;->e:J

    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 184
    .line 185
    const-string p1, "number: "

    .line 186
    .line 187
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    const-string p1, " is not within range [200.0, 750.0]"

    .line 194
    .line 195
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 203
    .line 204
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    throw p1

    .line 212
    :cond_3
    :goto_2
    sget-object p2, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 213
    .line 214
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    .line 215
    .line 216
    .line 217
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 218
    .line 219
    .line 220
    move-result p2

    .line 221
    if-eqz p2, :cond_4

    .line 222
    .line 223
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 224
    .line 225
    .line 226
    move-result-wide v2

    .line 227
    const-wide/16 v4, 0x1b58

    .line 228
    .line 229
    cmp-long p2, v2, v4

    .line 230
    .line 231
    if-ltz p2, :cond_5

    .line 232
    .line 233
    :cond_4
    iget-object p2, v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->r0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 234
    .line 235
    new-instance v1, Lcom/apple/android/music/player/fragment/I;

    .line 236
    .line 237
    invoke-direct {v1, p0, v0, p3, p1}, Lcom/apple/android/music/player/fragment/I;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;Ljava/util/ArrayList;Ljava/lang/Long;Ljava/lang/Long;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p2, v1}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 241
    .line 242
    .line 243
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 244
    .line 245
    return-object p0
.end method
