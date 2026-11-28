.class public final synthetic LSb/k5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LSb/k5;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/k5;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LSb/k5;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LSb/k5;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LSb/k5;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LSb/k5;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, LSb/k5;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LSb/k5;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 13
    .line 14
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->H:Lk7/e;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    sget-object v2, Lk7/c;->BUTTON:Lk7/c;

    .line 19
    .line 20
    check-cast v1, Ljava/lang/String;

    .line 21
    .line 22
    check-cast v0, Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1, v2}, Lk7/e;->e(Landroid/content/Context;Ljava/lang/String;Lk7/c;)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    const-string p0, "classicalHelper"

    .line 31
    .line 32
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x0

    .line 36
    throw p0

    .line 37
    :pswitch_0
    sget-object p0, LSb/i5;->o:Ljava/util/Set;

    .line 38
    .line 39
    check-cast v2, LSb/i5;

    .line 40
    .line 41
    invoke-virtual {v2}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-nez p0, :cond_1

    .line 46
    .line 47
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    goto/16 :goto_2

    .line 50
    .line 51
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    if-eqz v3, :cond_2

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 58
    .line 59
    .line 60
    move-result-wide v3

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const-wide/16 v3, 0x0

    .line 63
    .line 64
    :goto_0
    check-cast v0, Lt8/b;

    .line 65
    .line 66
    check-cast v1, Lt8/d;

    .line 67
    .line 68
    if-eqz v0, :cond_4

    .line 69
    .line 70
    iget-wide v5, v0, Lt8/b;->c:J

    .line 71
    .line 72
    cmp-long p0, v3, v5

    .line 73
    .line 74
    if-nez p0, :cond_6

    .line 75
    .line 76
    sget-object p0, LSb/i5$a;->a:[I

    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    aget p0, p0, v0

    .line 83
    .line 84
    const/4 v0, 0x0

    .line 85
    const/4 v1, 0x2

    .line 86
    packed-switch p0, :pswitch_data_1

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :pswitch_1
    invoke-virtual {v2}, LSb/i5;->k()V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :pswitch_2
    invoke-virtual {v2, v1, v0}, LSb/i5;->l(IZ)V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :pswitch_3
    invoke-virtual {v2, v1, v0}, LSb/i5;->l(IZ)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :pswitch_4
    invoke-virtual {v2}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    if-eqz p0, :cond_3

    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    if-eqz p0, :cond_3

    .line 113
    .line 114
    const/4 v1, 0x1

    .line 115
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 116
    .line 117
    .line 118
    :cond_3
    const/4 p0, 0x3

    .line 119
    invoke-virtual {v2, p0, v0}, LSb/i5;->l(IZ)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :pswitch_5
    invoke-virtual {v2}, LSb/i5;->k()V

    .line 124
    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_4
    sget-object v0, LSb/i5;->o:Ljava/util/Set;

    .line 128
    .line 129
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_6

    .line 134
    .line 135
    sget-object v0, LSb/i5$a;->a:[I

    .line 136
    .line 137
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    aget v0, v0, v1

    .line 142
    .line 143
    packed-switch v0, :pswitch_data_2

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :pswitch_6
    invoke-virtual {v2}, LSb/i5;->k()V

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :pswitch_7
    const/high16 v0, -0x40800000    # -1.0f

    .line 152
    .line 153
    invoke-virtual {v2, v0}, LSb/i5;->m(F)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    if-eqz p0, :cond_5

    .line 161
    .line 162
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 167
    .line 168
    .line 169
    :cond_5
    invoke-virtual {v2}, LSb/i5;->j()V

    .line 170
    .line 171
    .line 172
    goto :goto_1

    .line 173
    :pswitch_8
    invoke-virtual {v2, p0}, LSb/i5;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 174
    .line 175
    .line 176
    :cond_6
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    :goto_2
    return-object p0

    .line 179
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    :pswitch_data_2
    .packed-switch 0x7
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_6
    .end packed-switch
.end method
