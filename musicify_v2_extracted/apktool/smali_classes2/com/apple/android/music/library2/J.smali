.class public interface abstract Lcom/apple/android/music/library2/J;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library2/J$a;,
        Lcom/apple/android/music/library2/J$b;
    }
.end annotation


# static fields
.field public static final t:Lcom/apple/android/music/library2/J$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/library2/J$a;->a:Lcom/apple/android/music/library2/J$a;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/android/music/library2/J;->t:Lcom/apple/android/music/library2/J$a;

    .line 4
    .line 5
    return-void
.end method

.method public static t0(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 2
    .line 3
    const/4 v0, 0x5

    .line 4
    if-eq p0, v0, :cond_0

    .line 5
    .line 6
    const/16 v0, 0xa

    .line 7
    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    const/16 v0, 0xb

    .line 11
    .line 12
    if-eq p0, v0, :cond_0

    .line 13
    .line 14
    const/16 v0, 0x13

    .line 15
    .line 16
    if-eq p0, v0, :cond_0

    .line 17
    .line 18
    const/16 v0, 0x14

    .line 19
    .line 20
    if-eq p0, v0, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x1

    .line 25
    return p0
.end method


# virtual methods
.method public B(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->C(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Lcom/apple/android/music/library2/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->M0(Lcom/apple/android/music/library2/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public B0()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->b0()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    move-object v3, v0

    .line 13
    check-cast v3, Lcom/apple/android/medialibrary/library/a;

    .line 14
    .line 15
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    new-instance v4, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v5, "recoverLibraryFromStateError/ "

    .line 22
    .line 23
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-static {v2, v3, v1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->b0()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const-string v3, "recoverLibraryFromStateError/ MediaLibrary instance is still NULL"

    .line 42
    .line 43
    invoke-static {v2, v3, v1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 44
    .line 45
    .line 46
    :goto_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->canLoadContent()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-nez v2, :cond_2

    .line 51
    .line 52
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->Q0()V

    .line 53
    .line 54
    .line 55
    invoke-static {}, LF9/o;->t()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_1

    .line 60
    .line 61
    invoke-interface {p0, v1}, Lcom/apple/android/music/library2/J;->K(Z)V

    .line 62
    .line 63
    .line 64
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->r()V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_2
    if-nez v0, :cond_3

    .line 69
    .line 70
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->i0()V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_3
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 77
    .line 78
    .line 79
    move-result-wide v1

    .line 80
    const-wide/16 v3, 0x0

    .line 81
    .line 82
    cmp-long v1, v1, v3

    .line 83
    .line 84
    if-lez v1, :cond_4

    .line 85
    .line 86
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->i0()V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_4
    iget-object v1, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 91
    .line 92
    iget-object v2, v0, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;

    .line 93
    .line 94
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 95
    .line 96
    if-ne v1, v3, :cond_8

    .line 97
    .line 98
    if-eqz v2, :cond_8

    .line 99
    .line 100
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_5

    .line 105
    .line 106
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->q0()V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_5
    sget-object v0, Lcom/apple/android/medialibrary/results/h$a;->ResourcesFailed:Lcom/apple/android/medialibrary/results/h$a;

    .line 111
    .line 112
    iget-object v1, v2, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 113
    .line 114
    if-ne v1, v0, :cond_6

    .line 115
    .line 116
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->q0()V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_6
    sget-object v0, Lcom/apple/android/medialibrary/results/h$a;->InitialLoadItemsFailed:Lcom/apple/android/medialibrary/results/h$a;

    .line 121
    .line 122
    if-ne v1, v0, :cond_7

    .line 123
    .line 124
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->G0()V

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :cond_7
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->i0()V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_8
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->i0()V

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method public C(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Lcom/apple/android/music/library2/a;
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    invoke-static {p1}, Lcom/apple/android/music/library2/J;->t0(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Z

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 21
    .line 22
    if-ne v0, v2, :cond_1

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->RESET_SYNC_IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 27
    .line 28
    const/high16 v3, -0x40800000    # -1.0f

    .line 29
    .line 30
    const-string v4, "getString(...)"

    .line 31
    .line 32
    if-ne v0, v2, :cond_3

    .line 33
    .line 34
    invoke-static {p1}, Lcom/apple/android/music/library2/J;->t0(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const v0, 0x7f1405f7

    .line 45
    .line 46
    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    :cond_2
    new-instance p1, Lcom/apple/android/music/library2/a;

    .line 53
    .line 54
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-direct {p1, p0, v0, v1}, Lcom/apple/android/music/library2/a;-><init>(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-object p1

    .line 73
    :cond_3
    iget v0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 74
    .line 75
    const/4 v2, -0x1

    .line 76
    if-ne v0, v2, :cond_4

    .line 77
    .line 78
    new-instance p1, Lcom/apple/android/music/library2/a;

    .line 79
    .line 80
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    const v0, 0x7f1405d3

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-direct {p1, p0, v1, v1}, Lcom/apple/android/music/library2/a;-><init>(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    return-object p1

    .line 98
    :cond_4
    const/4 v2, 0x4

    .line 99
    if-eq v0, v2, :cond_b

    .line 100
    .line 101
    const/16 v2, 0x32

    .line 102
    .line 103
    if-eq v0, v2, :cond_a

    .line 104
    .line 105
    const/16 v2, 0xb

    .line 106
    .line 107
    const v5, 0x7f1405d2

    .line 108
    .line 109
    .line 110
    if-eq v0, v2, :cond_9

    .line 111
    .line 112
    const/16 v2, 0xc

    .line 113
    .line 114
    if-eq v0, v2, :cond_9

    .line 115
    .line 116
    const/16 v2, 0x15

    .line 117
    .line 118
    if-eq v0, v2, :cond_5

    .line 119
    .line 120
    const/16 v2, 0x16

    .line 121
    .line 122
    if-eq v0, v2, :cond_5

    .line 123
    .line 124
    const/16 p1, 0x1e

    .line 125
    .line 126
    if-eq v0, p1, :cond_8

    .line 127
    .line 128
    const/16 p1, 0x1f

    .line 129
    .line 130
    if-eq v0, p1, :cond_8

    .line 131
    .line 132
    packed-switch v0, :pswitch_data_0

    .line 133
    .line 134
    .line 135
    new-instance p1, Lcom/apple/android/music/library2/a;

    .line 136
    .line 137
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-direct {p1, p0, v0, v1}, Lcom/apple/android/music/library2/a;-><init>(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    return-object p1

    .line 156
    :pswitch_0
    new-instance p1, Lcom/apple/android/music/library2/a;

    .line 157
    .line 158
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    const v0, 0x7f1405d1

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-direct {p1, p0, v0, v1}, Lcom/apple/android/music/library2/a;-><init>(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    return-object p1

    .line 180
    :cond_5
    instance-of v0, p1, Ly6/c;

    .line 181
    .line 182
    if-eqz v0, :cond_6

    .line 183
    .line 184
    check-cast p1, Ly6/c;

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_6
    move-object p1, v1

    .line 188
    :goto_1
    if-eqz p1, :cond_8

    .line 189
    .line 190
    iget-wide v2, p1, Ly6/c;->d:J

    .line 191
    .line 192
    long-to-float v0, v2

    .line 193
    iget-wide v2, p1, Ly6/c;->e:J

    .line 194
    .line 195
    long-to-float p1, v2

    .line 196
    const/4 v2, 0x0

    .line 197
    cmpl-float v3, p1, v2

    .line 198
    .line 199
    if-lez v3, :cond_7

    .line 200
    .line 201
    const/16 v2, 0x64

    .line 202
    .line 203
    int-to-float v2, v2

    .line 204
    mul-float/2addr v0, v2

    .line 205
    div-float v2, v0, p1

    .line 206
    .line 207
    :cond_7
    new-instance p1, Lcom/apple/android/music/library2/a;

    .line 208
    .line 209
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-direct {p1, p0, v0, v1}, Lcom/apple/android/music/library2/a;-><init>(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    return-object p1

    .line 228
    :cond_8
    :goto_2
    return-object v1

    .line 229
    :cond_9
    :pswitch_1
    new-instance p1, Lcom/apple/android/music/library2/a;

    .line 230
    .line 231
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-direct {p1, p0, v0, v1}, Lcom/apple/android/music/library2/a;-><init>(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    return-object p1

    .line 250
    :cond_a
    new-instance p1, Lcom/apple/android/music/library2/a;

    .line 251
    .line 252
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    const v2, 0x7f1405d4

    .line 257
    .line 258
    .line 259
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 267
    .line 268
    .line 269
    move-result-object p0

    .line 270
    const v2, 0x7f1405da

    .line 271
    .line 272
    .line 273
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object p0

    .line 277
    invoke-direct {p1, v0, v1, p0}, Lcom/apple/android/music/library2/a;-><init>(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    return-object p1

    .line 281
    :cond_b
    new-instance p1, Lcom/apple/android/music/library2/a;

    .line 282
    .line 283
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 284
    .line 285
    .line 286
    move-result-object p0

    .line 287
    const v0, 0x7f1405f8

    .line 288
    .line 289
    .line 290
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object p0

    .line 294
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-direct {p1, p0, v0, v1}, Lcom/apple/android/music/library2/a;-><init>(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    return-object p1

    .line 305
    :pswitch_data_0
    .packed-switch 0x3c
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public abstract F()V
.end method

.method public G0()V
    .locals 3

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->x0()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->removeErrorPage()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->showLoader(Z)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->p0()LNj/r0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "recreating MediaLibrary instance in LibraryViewModel.refreshMediaLibraryInstance()"

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->Q(LNj/r0;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->m()LNj/r0;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-static {v2, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->P0(LNj/r0;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->H0()LNj/r0;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    invoke-static {v2, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->W(LNj/r0;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-static {v1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    new-instance v2, Lcom/apple/android/music/library2/Q;

    .line 59
    .line 60
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/library2/Q;-><init>(Lcom/apple/android/music/library2/J;Lkotlin/coroutines/Continuation;)V

    .line 61
    .line 62
    .line 63
    const/4 p0, 0x3

    .line 64
    invoke-static {v1, v0, v0, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public H(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 1

    .line 1
    iget v0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 2
    .line 3
    iget-object v0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->b:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 4
    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->C(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Lcom/apple/android/music/library2/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->d0(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-void

    .line 22
    :cond_1
    :goto_0
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->M0(Lcom/apple/android/music/library2/a;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public abstract H0()LNj/r0;
.end method

.method public abstract I()Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;
.end method

.method public I0(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Z
    .locals 0

    .line 1
    const-string p0, "state"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/library2/J$b;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p0, p0, p1

    .line 13
    .line 14
    packed-switch p0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :pswitch_0
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public K(Z)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 2
    .line 3
    invoke-interface {p0, v0, p1}, Lcom/apple/android/music/library2/J;->X0(Lcom/apple/android/medialibrary/results/SVMediaError$a;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public K0(ILjava/lang/String;Z)V
    .locals 2

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->e0()Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->e0()Lcom/apple/android/music/common/views/Loader;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0, p3}, Lcom/apple/android/music/common/views/Loader;->setIsIndeterminate(Z)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->e0()Lcom/apple/android/music/common/views/Loader;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    if-eqz p3, :cond_2

    .line 25
    .line 26
    invoke-virtual {p3, p2}, Lcom/apple/android/music/common/views/Loader;->setLoaderText(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->e0()Lcom/apple/android/music/common/views/Loader;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-eqz p0, :cond_3

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/Loader;->setProgress(I)V

    .line 36
    .line 37
    .line 38
    :cond_3
    return-void
.end method

.method public M0(Lcom/apple/android/music/library2/a;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->V()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->F()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyProgressBannerChanged(Lcom/apple/android/music/library2/a;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public N(Landroidx/lifecycle/x;LR4/n;)LNj/J0;
    .locals 4

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getMediaLibraryInitializedFlow()LQj/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/apple/android/music/library2/K;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, p2, v2}, Lcom/apple/android/music/library2/K;-><init>(Lcom/apple/android/music/library2/J;LR4/n;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    new-instance v3, LQj/b0;

    .line 16
    .line 17
    invoke-direct {v3, v0, v1}, LQj/b0;-><init>(LQj/g;Loi/p;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lcom/apple/android/music/library2/L;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2, v2}, Lcom/apple/android/music/library2/L;-><init>(Lcom/apple/android/music/library2/J;LR4/n;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    new-instance p0, LQj/v;

    .line 26
    .line 27
    invoke-direct {p0, v3, v0}, LQj/v;-><init>(LQj/g;Loi/q;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p0, p1}, Lcom/apple/android/music/library3/Q0;->B(LQj/g;LNj/G;)LNj/J0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public N0()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide/16 v0, -0x1

    .line 15
    .line 16
    :goto_0
    const-wide/16 v2, 0x0

    .line 17
    .line 18
    cmp-long p0, v0, v2

    .line 19
    .line 20
    if-gtz p0, :cond_1

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_1
    const/4 p0, 0x0

    .line 25
    return p0
.end method

.method public O0()Z
    .locals 2

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getPlaylistSession()LJ9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {p0, v1}, Lcom/apple/android/music/library2/J;->W0(Z)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    return v1
.end method

.method public abstract P0(LNj/r0;)V
.end method

.method public abstract Q(LNj/r0;)V
.end method

.method public abstract Q0()V
.end method

.method public abstract R0(LNj/J0;)V
.end method

.method public abstract S(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
.end method

.method public S0(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/library2/J$b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq p1, v1, :cond_0

    .line 14
    .line 15
    const v1, 0x7f1405f8

    .line 16
    .line 17
    .line 18
    packed-switch p1, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_0
    const/4 p1, 0x0

    .line 34
    invoke-interface {p0, p1, p1, p1, v0}, Lcom/apple/android/music/library2/J;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_0
    :pswitch_2
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    const p1, 0x7f1405f7

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-object p0

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method

.method public T(ZZ)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const p1, 0x7f1407f4

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    if-eqz p2, :cond_1

    .line 19
    .line 20
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const p1, 0x7f140487

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_1
    sget-object p1, LQb/a;->a:LQb/a;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    invoke-static {}, LQb/a;->h()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    const p1, 0x7f14092e

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_2
    const-string p0, ""

    .line 62
    .line 63
    return-object p0
.end method

.method public T0()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 21
    .line 22
    iget-object v2, v2, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v2, 0x0

    .line 26
    :goto_0
    const v3, 0x7f1405de

    .line 27
    .line 28
    .line 29
    if-eqz v1, :cond_5

    .line 30
    .line 31
    if-eqz v2, :cond_5

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    if-nez v1, :cond_2

    .line 45
    .line 46
    const/4 v1, -0x1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    sget-object v2, Lcom/apple/android/music/library2/J$b;->c:[I

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    aget v1, v2, v1

    .line 55
    .line 56
    :goto_1
    const/4 v2, 0x1

    .line 57
    if-ne v1, v2, :cond_3

    .line 58
    .line 59
    const p0, 0x7f1405e2

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    return-object p0

    .line 70
    :cond_3
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->N0()Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-eqz p0, :cond_4

    .line 75
    .line 76
    const v3, 0x7f1405dc

    .line 77
    .line 78
    .line 79
    :cond_4
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    return-object p0

    .line 87
    :cond_5
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    return-object p0
.end method

.method public U()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    const/16 v1, 0x32

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->B(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public abstract V()Z
.end method

.method public V0()Lcom/apple/android/music/library2/S;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/library2/S;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/library2/S;-><init>(Lcom/apple/android/music/library2/J;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public abstract W(LNj/r0;)V
.end method

.method public W0(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getPlaylistSession()LJ9/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/16 p1, 0x3d

    .line 16
    .line 17
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->notifyActivityOfEvent(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/16 p1, 0x3e

    .line 22
    .line 23
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->notifyActivityOfEvent(I)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public X(Landroidx/lifecycle/x;LCk/v;)LNj/J0;
    .locals 3

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getMediaLibraryUpdateFlow()LQj/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/apple/android/music/library2/M;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, p2, v2}, Lcom/apple/android/music/library2/M;-><init>(Lcom/apple/android/music/library2/J;LCk/v;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    new-instance p2, LQj/b0;

    .line 16
    .line 17
    invoke-direct {p2, v0, v1}, LQj/b0;-><init>(LQj/g;Loi/p;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lcom/apple/android/music/library2/N;

    .line 21
    .line 22
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/library2/N;-><init>(Lcom/apple/android/music/library2/J;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    new-instance p0, LQj/v;

    .line 26
    .line 27
    invoke-direct {p0, p2, v0}, LQj/v;-><init>(LQj/g;Loi/q;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p0, p1}, Lcom/apple/android/music/library3/Q0;->B(LQj/g;LNj/G;)LNj/J0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public X0(Lcom/apple/android/medialibrary/results/SVMediaError$a;Z)V
    .locals 0

    .line 1
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/library2/J;->Z(Lcom/apple/android/medialibrary/results/SVMediaError$a;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public Z(Lcom/apple/android/medialibrary/results/SVMediaError$a;Z)V
    .locals 10

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->setDisplayOfflineBanner(Z)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :cond_0
    sget-object v2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->DeviceOutOfMemory:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x1

    .line 24
    const-string v5, " "

    .line 25
    .line 26
    if-eq p1, v2, :cond_a

    .line 27
    .line 28
    sget-object v2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->ImportFileError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 29
    .line 30
    if-ne p1, v2, :cond_1

    .line 31
    .line 32
    goto/16 :goto_4

    .line 33
    .line 34
    :cond_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const v6, 0x7f1405fb

    .line 39
    .line 40
    .line 41
    const v7, 0x7f1405fa

    .line 42
    .line 43
    .line 44
    const v8, 0x7f1405dc

    .line 45
    .line 46
    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    sget-object v2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->CloudServiceSessionNotInitialized:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 50
    .line 51
    if-eq p1, v2, :cond_2

    .line 52
    .line 53
    sget-object v2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->Unknown:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 54
    .line 55
    if-ne p1, v2, :cond_4

    .line 56
    .line 57
    :cond_2
    if-nez p2, :cond_4

    .line 58
    .line 59
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->N0()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_3

    .line 64
    .line 65
    move v7, v8

    .line 66
    :cond_3
    invoke-virtual {v1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    :goto_0
    move v0, v4

    .line 75
    goto/16 :goto_5

    .line 76
    .line 77
    :cond_4
    if-eqz p2, :cond_6

    .line 78
    .line 79
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->canLoadContent()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_5

    .line 84
    .line 85
    const p1, 0x7f140496

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const p2, 0x7f140495

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    goto :goto_1

    .line 100
    :cond_5
    const p1, 0x7f1405e8

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    const p2, 0x7f1405dd

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    :goto_1
    move-object v9, v3

    .line 115
    move-object v3, p1

    .line 116
    move-object p1, p2

    .line 117
    move-object p2, v9

    .line 118
    goto/16 :goto_5

    .line 119
    .line 120
    :cond_6
    sget-object p2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->CloudServiceSagaAddComputerError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 121
    .line 122
    if-ne p1, p2, :cond_8

    .line 123
    .line 124
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    if-eqz p1, :cond_7

    .line 129
    .line 130
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 131
    .line 132
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_7
    move-object p1, v3

    .line 136
    :goto_2
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    const p1, 0x7f140443

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    const p2, 0x7f140442

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    goto :goto_1

    .line 154
    :cond_8
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->N0()Z

    .line 155
    .line 156
    .line 157
    move-result p2

    .line 158
    const v0, 0x7f140af9

    .line 159
    .line 160
    .line 161
    if-eqz p2, :cond_9

    .line 162
    .line 163
    invoke-virtual {v1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError$a;->a()I

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {v1, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-static {p2, v5, p1}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    goto :goto_3

    .line 188
    :cond_9
    invoke-virtual {v1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError$a;->a()I

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-virtual {v1, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-static {p2, v5, p1}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    :goto_3
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p2

    .line 216
    goto/16 :goto_0

    .line 217
    .line 218
    :cond_a
    :goto_4
    const p1, 0x7f1405fd

    .line 219
    .line 220
    .line 221
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    const p2, 0x7f140484

    .line 226
    .line 227
    .line 228
    invoke-virtual {v1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    invoke-static {p1, v5, p2}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    const p2, 0x7f1405f9

    .line 237
    .line 238
    .line 239
    invoke-virtual {v1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object p2

    .line 243
    goto/16 :goto_0

    .line 244
    .line 245
    :goto_5
    invoke-interface {p0, v3, p1, p2, v0}, Lcom/apple/android/music/library2/J;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 246
    .line 247
    .line 248
    return-void
.end method

.method public Z0()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 14
    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->K(Z)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->m()LNj/r0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v1, LR4/n;

    .line 37
    .line 38
    const/4 v2, 0x6

    .line 39
    invoke-direct {v1, p0, v2}, LR4/n;-><init>(Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/library2/J;->N(Landroidx/lifecycle/x;LR4/n;)LNj/J0;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->P0(LNj/r0;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->m()LNj/r0;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-eqz p0, :cond_3

    .line 55
    .line 56
    invoke-interface {p0}, LNj/r0;->z()Z

    .line 57
    .line 58
    .line 59
    :cond_3
    return-void
.end method

.method public a1(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V
    .locals 1

    .line 1
    const-string v0, "errorCode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-interface {p0, p1, v0}, Lcom/apple/android/music/library2/J;->X0(Lcom/apple/android/medialibrary/results/SVMediaError$a;Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public abstract b0()Ljava/lang/String;
.end method

.method public b1(Loi/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->p0()LNj/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {p0, v0, p1}, Lcom/apple/android/music/library2/J;->q(Landroidx/lifecycle/x;Loi/a;)LNj/J0;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->Q(LNj/r0;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public c()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->I()Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_6

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v2, "Error: "

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget v0, v0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x1

    .line 24
    const-string v3, "LF_LoadingErr"

    .line 25
    .line 26
    invoke-static {v3, v1, v2}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 36
    .line 37
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    :cond_0
    const/4 v2, 0x2

    .line 42
    if-eq v0, v2, :cond_4

    .line 43
    .line 44
    const/4 v2, 0x3

    .line 45
    if-eq v0, v2, :cond_3

    .line 46
    .line 47
    const/16 v2, 0x32

    .line 48
    .line 49
    if-eq v0, v2, :cond_2

    .line 50
    .line 51
    const/16 v2, 0x33

    .line 52
    .line 53
    if-eq v0, v2, :cond_1

    .line 54
    .line 55
    packed-switch v0, :pswitch_data_0

    .line 56
    .line 57
    .line 58
    packed-switch v0, :pswitch_data_1

    .line 59
    .line 60
    .line 61
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->T0()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    goto :goto_0

    .line 66
    :pswitch_0
    const v0, 0x7f1405e4

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    goto :goto_0

    .line 74
    :pswitch_1
    const v0, 0x7f1405e5

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    goto :goto_0

    .line 82
    :pswitch_2
    const v0, 0x7f1405e3

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    goto :goto_0

    .line 90
    :pswitch_3
    const v0, 0x7f1405e6

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    goto :goto_0

    .line 98
    :pswitch_4
    const v0, 0x7f1405e0

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    goto :goto_0

    .line 106
    :pswitch_5
    const v0, 0x7f1405df

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    goto :goto_0

    .line 114
    :pswitch_6
    const v0, 0x7f1405e1

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    goto :goto_0

    .line 122
    :cond_1
    const v0, 0x7f1405de

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    goto :goto_0

    .line 130
    :cond_2
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->T0()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    goto :goto_0

    .line 135
    :cond_3
    const v0, 0x7f1405d9

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    goto :goto_0

    .line 143
    :cond_4
    const v0, 0x7f1405e2

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    :goto_0
    if-nez v0, :cond_5

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_5
    return-object v0

    .line 154
    :cond_6
    :goto_1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->T0()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    return-object p0

    .line 159
    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    :pswitch_data_1
    .packed-switch 0x14
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public abstract canLoadContent()Z
.end method

.method public d0(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    if-eq v0, v1, :cond_4

    .line 17
    .line 18
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 27
    .line 28
    if-ne v0, v1, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getIgnoreAllLibraryImportUpdates()Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    iget p0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 42
    .line 43
    const/16 p1, 0x32

    .line 44
    .line 45
    if-eq p0, p1, :cond_3

    .line 46
    .line 47
    const/16 p1, 0x33

    .line 48
    .line 49
    if-eq p0, p1, :cond_3

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    iget p0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 53
    .line 54
    if-eqz p0, :cond_4

    .line 55
    .line 56
    if-eq p0, v2, :cond_4

    .line 57
    .line 58
    const/4 p1, 0x2

    .line 59
    if-eq p0, p1, :cond_4

    .line 60
    .line 61
    const/4 p1, 0x3

    .line 62
    if-eq p0, p1, :cond_4

    .line 63
    .line 64
    const/16 p1, 0xa

    .line 65
    .line 66
    if-eq p0, p1, :cond_4

    .line 67
    .line 68
    const/16 p1, 0x3c

    .line 69
    .line 70
    if-eq p0, p1, :cond_4

    .line 71
    .line 72
    const/16 p1, 0x65

    .line 73
    .line 74
    if-eq p0, p1, :cond_4

    .line 75
    .line 76
    const/16 p1, 0x13

    .line 77
    .line 78
    if-eq p0, p1, :cond_4

    .line 79
    .line 80
    const/16 p1, 0x14

    .line 81
    .line 82
    if-eq p0, p1, :cond_4

    .line 83
    .line 84
    :cond_3
    const/4 p0, 0x0

    .line 85
    return p0

    .line 86
    :cond_4
    :goto_1
    return v2
.end method

.method public abstract e0()Lcom/apple/android/music/common/views/Loader;
.end method

.method public f()V
    .locals 2

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "generateState(...)"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyModeChanged(Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public f0(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 5

    .line 1
    iget v0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq v0, v1, :cond_5

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    if-eq v0, v3, :cond_5

    .line 9
    .line 10
    const/4 v3, 0x3

    .line 11
    if-eq v0, v3, :cond_5

    .line 12
    .line 13
    const/16 v3, 0xc

    .line 14
    .line 15
    if-eq v0, v3, :cond_4

    .line 16
    .line 17
    const/16 v3, 0x13

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    if-eq v0, v3, :cond_1

    .line 21
    .line 22
    const/16 v3, 0x32

    .line 23
    .line 24
    if-eq v0, v3, :cond_0

    .line 25
    .line 26
    const/16 v3, 0x33

    .line 27
    .line 28
    if-eq v0, v3, :cond_0

    .line 29
    .line 30
    packed-switch v0, :pswitch_data_0

    .line 31
    .line 32
    .line 33
    iget-object p0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->b:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 34
    .line 35
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    invoke-interface {p0, v4, v4, v4, v1}, Lcom/apple/android/music/library2/J;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    instance-of v0, p1, Ly6/b;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    move-object v4, p1

    .line 48
    check-cast v4, Ly6/b;

    .line 49
    .line 50
    :cond_2
    if-eqz v4, :cond_3

    .line 51
    .line 52
    iget-wide v0, v4, Ly6/b;->d:D

    .line 53
    .line 54
    double-to-int p1, v0

    .line 55
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const v1, 0x7f1405fc

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-interface {p0, p1, v0, v2}, Lcom/apple/android/music/library2/J;->K0(ILjava/lang/String;Z)V

    .line 67
    .line 68
    .line 69
    :cond_3
    return-void

    .line 70
    :cond_4
    :pswitch_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const v0, 0x7f1405f6

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-interface {p0, v2, p1, v1}, Lcom/apple/android/music/library2/J;->K0(ILjava/lang/String;Z)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_5
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->requireContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const v0, 0x7f1405f8

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-interface {p0, v2, p1, v1}, Lcom/apple/android/music/library2/J;->K0(ILjava/lang/String;Z)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    nop

    .line 101
    :pswitch_data_0
    .packed-switch 0x16
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public abstract finish()V
.end method

.method public g0()V
    .locals 1

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->e0()Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public abstract getActivity()Landroid/app/Activity;
.end method

.method public abstract getContext()Landroid/content/Context;
.end method

.method public abstract getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;
.end method

.method public abstract getPlaylistSession()LJ9/a;
.end method

.method public abstract getViewLifecycleOwner()Landroidx/lifecycle/C;
.end method

.method public abstract getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Landroidx/lifecycle/C;",
            ">;"
        }
    .end annotation
.end method

.method public i0()V
    .locals 5

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->x0()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->removeErrorPage()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->showLoader(Z)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 12
    .line 13
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->UserInitiatedPoll:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 18
    .line 19
    new-instance v2, LD9/k;

    .line 20
    .line 21
    const/4 v3, 0x3

    .line 22
    invoke-direct {v2, p0, v3}, LD9/k;-><init>(Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    new-instance v4, LJ4/m1;

    .line 26
    .line 27
    invoke-direct {v4, p0, v3}, LJ4/m1;-><init>(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, v4}, Lcom/apple/android/music/AppleMusicApplication;->l(Lcom/apple/android/medialibrary/library/MediaLibrary$g;LDh/e;LDh/e;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public j()Z
    .locals 1

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->d0()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_1
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 7

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_7

    .line 6
    .line 7
    sget-object v0, LQb/a;->a:LQb/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, LQb/a;->j()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto/16 :goto_1

    .line 19
    .line 20
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 27
    .line 28
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :cond_1
    if-nez p1, :cond_2

    .line 33
    .line 34
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->u0()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    :cond_2
    move-object v3, p1

    .line 39
    const-string p1, "getString(...)"

    .line 40
    .line 41
    if-nez p2, :cond_3

    .line 42
    .line 43
    const p2, 0x7f140499

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    move-object v4, p2

    .line 54
    const/4 p2, 0x0

    .line 55
    if-eqz p4, :cond_5

    .line 56
    .line 57
    if-nez p3, :cond_4

    .line 58
    .line 59
    const p3, 0x7f1405f9

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_4
    move-object v5, p3

    .line 70
    goto :goto_0

    .line 71
    :cond_5
    move-object v5, p2

    .line 72
    :goto_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->g0()V

    .line 73
    .line 74
    .line 75
    const/4 p1, 0x0

    .line 76
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->setDisplayOfflineBanner(Z)V

    .line 77
    .line 78
    .line 79
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/s0;

    .line 80
    .line 81
    const/4 v6, 0x1

    .line 82
    move-object v2, p0

    .line 83
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/collection/mediaapi/fragment/s0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 84
    .line 85
    .line 86
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-interface {p0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-virtual {p0}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    sget-object p1, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-eqz p0, :cond_6

    .line 105
    .line 106
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/s0;->invoke()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_6
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    new-instance p1, Lcom/apple/android/music/library2/J$d;

    .line 119
    .line 120
    invoke-direct {p1, v2, v1, p2}, Lcom/apple/android/music/library2/J$d;-><init>(Lcom/apple/android/music/library2/J;Lcom/apple/android/music/collection/mediaapi/fragment/s0;Lkotlin/coroutines/Continuation;)V

    .line 121
    .line 122
    .line 123
    const/4 p3, 0x3

    .line 124
    invoke-static {p0, p2, p2, p1, p3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 125
    .line 126
    .line 127
    :cond_7
    :goto_1
    return-void
.end method

.method public l(Z)V
    .locals 4

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadedMusicMode()Z

    .line 6
    .line 7
    .line 8
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->isCommitingEditPinChanges()Z

    .line 13
    .line 14
    .line 15
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->isCommitingEditPinChanges()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->y()LNj/r0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const/4 v1, 0x0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v2, 0x1

    .line 38
    if-ne v0, v2, :cond_1

    .line 39
    .line 40
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->y()LNj/r0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->V0()Lcom/apple/android/music/library2/S;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    new-instance v3, Lcom/apple/android/music/library2/J$c;

    .line 62
    .line 63
    invoke-direct {v3, p0, p1, v1}, Lcom/apple/android/music/library2/J$c;-><init>(Lcom/apple/android/music/library2/J;ZLkotlin/coroutines/Continuation;)V

    .line 64
    .line 65
    .line 66
    const/4 p1, 0x2

    .line 67
    invoke-static {v0, v2, v1, v3, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->R0(LNj/J0;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public abstract m()LNj/r0;
.end method

.method public abstract n(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
.end method

.method public n0(Landroid/view/MenuItem;Loi/l;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/MenuItem;",
            "Loi/l<",
            "-",
            "Landroid/view/MenuItem;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->j()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const v1, 0x102002c

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    if-eq v0, v1, :cond_3

    .line 27
    .line 28
    const v1, 0x7f0a0772

    .line 29
    .line 30
    .line 31
    if-eq v0, v1, :cond_2

    .line 32
    .line 33
    const v1, 0x7f0a083b

    .line 34
    .line 35
    .line 36
    if-eq v0, v1, :cond_1

    .line 37
    .line 38
    invoke-interface {p2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    return p0

    .line 49
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_4

    .line 54
    .line 55
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    const-wide/16 v0, -0x1

    .line 60
    .line 61
    invoke-virtual {p0, p1, v0, v1}, Lcom/apple/android/music/library2/LibraryViewModel;->createNewPlaylist(Landroid/content/Context;J)V

    .line 62
    .line 63
    .line 64
    return v2

    .line 65
    :cond_2
    invoke-interface {p0, v2}, Lcom/apple/android/music/library2/J;->W0(Z)V

    .line 66
    .line 67
    .line 68
    return v2

    .line 69
    :cond_3
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->O0()Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-eqz p0, :cond_5

    .line 74
    .line 75
    :cond_4
    return v2

    .line 76
    :cond_5
    invoke-interface {p2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Ljava/lang/Boolean;

    .line 81
    .line 82
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    return p0
.end method

.method public abstract notifyActivityOfEvent(I)V
.end method

.method public o0(Loi/a;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isLibrarySectionEditMode()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-static {p1, v0, v2, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->commitChangesToLibrarySections$default(Lcom/apple/android/music/library2/LibraryViewModel;Ljava/util/List;ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->f()V

    .line 29
    .line 30
    .line 31
    return v2

    .line 32
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isLibraryPinsEditMode()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->updatePinItemNewPositions()V

    .line 43
    .line 44
    .line 45
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->f()V

    .line 46
    .line 47
    .line 48
    return v2

    .line 49
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->O0()Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-eqz p0, :cond_2

    .line 60
    .line 61
    return v2

    .line 62
    :cond_2
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast p0, Ljava/lang/Boolean;

    .line 67
    .line 68
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    return p0
.end method

.method public abstract p0()LNj/r0;
.end method

.method public q(Landroidx/lifecycle/x;Loi/a;)LNj/J0;
    .locals 3

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getMediaLibraryCreationFlow()LQj/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/apple/android/music/library2/O;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p2, p0, v2}, Lcom/apple/android/music/library2/O;-><init>(Loi/a;Lcom/apple/android/music/library2/J;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    new-instance p0, LQj/v;

    .line 16
    .line 17
    invoke-direct {p0, v0, v1}, LQj/v;-><init>(LQj/g;Loi/q;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p0, p1}, Lcom/apple/android/music/library3/Q0;->B(LQj/g;LNj/G;)LNj/J0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public q0()V
    .locals 3

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->removeErrorPage()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/apple/android/music/library2/P;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/library2/P;-><init>(Lcom/apple/android/music/library2/J;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x3

    .line 19
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public r()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->B(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public abstract removeErrorPage()V
.end method

.method public abstract requireContext()Landroid/content/Context;
.end method

.method public abstract setDisplayOfflineBanner(Z)V
.end method

.method public abstract showLoader(Z)V
.end method

.method public abstract showResponseErrorPage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation
.end method

.method public t(Lcom/apple/android/medialibrary/results/h;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p1, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    goto :goto_2

    .line 13
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :cond_2
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->N0()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_3

    .line 30
    .line 31
    const p0, 0x7f1405e7

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const-string p1, "getString(...)"

    .line 39
    .line 40
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_3
    iget-object p0, p1, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 45
    .line 46
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    if-nez p0, :cond_4

    .line 50
    .line 51
    const/4 p0, -0x1

    .line 52
    goto :goto_1

    .line 53
    :cond_4
    sget-object p1, Lcom/apple/android/music/library2/J$b;->b:[I

    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    aget p0, p1, p0

    .line 60
    .line 61
    :goto_1
    const/4 p1, 0x1

    .line 62
    const v1, 0x7f140587

    .line 63
    .line 64
    .line 65
    if-eq p0, p1, :cond_6

    .line 66
    .line 67
    const/4 p1, 0x2

    .line 68
    if-eq p0, p1, :cond_5

    .line 69
    .line 70
    :goto_2
    const-string p0, ""

    .line 71
    .line 72
    return-object p0

    .line 73
    :cond_5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_6
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    return-object p0
.end method

.method public u()V
    .locals 3

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->canLoadContent()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, LF9/o;->t()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->H0()LNj/r0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, LCk/v;

    .line 29
    .line 30
    const/4 v2, 0x3

    .line 31
    invoke-direct {v1, p0, v2}, LCk/v;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/library2/J;->X(Landroidx/lifecycle/x;LCk/v;)LNj/J0;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->W(LNj/r0;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    :goto_0
    return-void
.end method

.method public u0()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->N0()Z

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->N0()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;

    .line 22
    .line 23
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->t(Lcom/apple/android/medialibrary/results/h;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->c()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 40
    .line 41
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :cond_2
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->N0()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_3

    .line 50
    .line 51
    const p0, 0x7f1405e7

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    const p0, 0x7f1405d9

    .line 56
    .line 57
    .line 58
    :goto_0
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    return-object p0
.end method

.method public x0()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->B(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public abstract y()LNj/r0;
.end method
