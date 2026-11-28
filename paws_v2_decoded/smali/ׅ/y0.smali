.class public final synthetic Lׅ/y0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/y0;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/y0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lׅ/y0;->B:I

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const-string v4, "it"

    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    sget-object v6, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 12
    .line 13
    iget-object v7, v0, Lׅ/y0;->A:Ljava/lang/Object;

    .line 14
    .line 15
    packed-switch v2, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    check-cast v7, Ljava/lang/String;

    .line 19
    .line 20
    check-cast v1, Ljava/lang/String;

    .line 21
    .line 22
    const-string v2, "line"

    .line 23
    .line 24
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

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
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    return-object v1

    .line 43
    :pswitch_0
    check-cast v7, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 44
    .line 45
    check-cast v1, Ljava/lang/Boolean;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 48
    .line 49
    .line 50
    iget-boolean v1, v7, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 51
    .line 52
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    return-object v1

    .line 57
    :pswitch_1
    check-cast v7, Lׅ/zp1;

    .line 58
    .line 59
    move-object v8, v1

    .line 60
    check-cast v8, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 61
    .line 62
    const v1, 0x7f080a60

    .line 63
    .line 64
    .line 65
    iget-object v2, v7, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 66
    .line 67
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v11

    .line 71
    const v1, 0x7f080a5f

    .line 72
    .line 73
    .line 74
    iget-object v2, v7, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 75
    .line 76
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v13

    .line 80
    const/16 v19, 0x3e0

    .line 81
    .line 82
    const/16 v20, 0x0

    .line 83
    .line 84
    const/4 v9, 0x0

    .line 85
    const/4 v10, 0x0

    .line 86
    const/4 v12, 0x0

    .line 87
    const/4 v14, 0x0

    .line 88
    const/4 v15, 0x0

    .line 89
    const/16 v16, 0x0

    .line 90
    .line 91
    const/16 v17, 0x0

    .line 92
    .line 93
    const/16 v18, 0x0

    .line 94
    .line 95
    invoke-static/range {v8 .. v20}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setLines$default(Lcom/maxmpz/audioplayer/preference/RawTextPreference;ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    return-object v6

    .line 99
    :pswitch_2
    check-cast v7, Lcom/maxmpz/audioplayer/widget/PlaylistSelectShortcutListLayout;

    .line 100
    .line 101
    check-cast v1, Landroid/content/Intent;

    .line 102
    .line 103
    sget v2, Lcom/maxmpz/audioplayer/widget/PlaylistSelectShortcutListLayout;->H0:I

    .line 104
    .line 105
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-static {v2}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v2, v3, v5}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 114
    .line 115
    .line 116
    if-eqz v1, :cond_0

    .line 117
    .line 118
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-static {v2}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    const/4 v3, -0x1

    .line 127
    invoke-virtual {v2, v3, v1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 128
    .line 129
    .line 130
    :cond_0
    return-object v6

    .line 131
    :pswitch_3
    check-cast v7, Lkotlin/text/MatcherMatchResult$groups$1;

    .line 132
    .line 133
    check-cast v1, Ljava/lang/Integer;

    .line 134
    .line 135
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    invoke-virtual {v7, v1}, Lkotlin/text/MatcherMatchResult$groups$1;->get(I)Lkotlin/text/MatchGroup;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    return-object v1

    .line 144
    :pswitch_4
    check-cast v7, Lokio/ForwardingFileSystem;

    .line 145
    .line 146
    check-cast v1, Lokio/Path;

    .line 147
    .line 148
    sget v2, Lokio/ForwardingFileSystem;->A:I

    .line 149
    .line 150
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    const-string v2, "listRecursively"

    .line 154
    .line 155
    invoke-virtual {v7, v1, v2}, Lokio/ForwardingFileSystem;->onPathResult(Lokio/Path;Ljava/lang/String;)Lokio/Path;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    return-object v1

    .line 160
    :pswitch_5
    check-cast v7, Ljava/util/ArrayList;

    .line 161
    .line 162
    check-cast v1, Ljava/lang/String;

    .line 163
    .line 164
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    return-object v6

    .line 171
    :pswitch_6
    check-cast v7, Lׅ/uu;

    .line 172
    .line 173
    check-cast v1, Ljava/io/IOException;

    .line 174
    .line 175
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    sget-object v1, Lׅ/vb2;->В:Ljava/util/TimeZone;

    .line 179
    .line 180
    iput-boolean v5, v7, Lׅ/uu;->p:Z

    .line 181
    .line 182
    return-object v6

    .line 183
    :pswitch_7
    check-cast v7, Lcom/maxmpz/app/base/BaseApplication;

    .line 184
    .line 185
    check-cast v1, Ljava/lang/Throwable;

    .line 186
    .line 187
    iget-object v2, v7, Lcom/maxmpz/app/base/BaseApplication;->d:Lׅ/sv1;

    .line 188
    .line 189
    if-eqz v2, :cond_3

    .line 190
    .line 191
    iget-object v4, v2, Lׅ/sv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 192
    .line 193
    if-eqz v4, :cond_2

    .line 194
    .line 195
    iget-boolean v4, v4, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р:Z

    .line 196
    .line 197
    if-nez v4, :cond_2

    .line 198
    .line 199
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedActivity()Landroid/app/Activity;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    invoke-virtual {v2, v1, v4}, Lׅ/sv1;->A(Ljava/lang/Throwable;Landroid/app/Activity;)V

    .line 204
    .line 205
    .line 206
    iget-object v1, v2, Lׅ/sv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 207
    .line 208
    if-eqz v1, :cond_1

    .line 209
    .line 210
    iget-boolean v1, v1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р:Z

    .line 211
    .line 212
    if-nez v1, :cond_1

    .line 213
    .line 214
    const/4 v1, 0x1

    .line 215
    goto :goto_0

    .line 216
    :cond_1
    const/4 v1, 0x0

    .line 217
    :goto_0
    xor-int/2addr v1, v5

    .line 218
    goto :goto_1

    .line 219
    :cond_2
    const/4 v1, 0x0

    .line 220
    :goto_1
    if-eqz v1, :cond_3

    .line 221
    .line 222
    const/4 v3, 0x1

    .line 223
    :cond_3
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    return-object v1

    .line 228
    :pswitch_8
    check-cast v7, Lkotlin/collections/AbstractCollection;

    .line 229
    .line 230
    if-ne v1, v7, :cond_4

    .line 231
    .line 232
    const-string v1, "(this Collection)"

    .line 233
    .line 234
    goto :goto_2

    .line 235
    :cond_4
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    :goto_2
    return-object v1

    .line 240
    nop

    .line 241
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
