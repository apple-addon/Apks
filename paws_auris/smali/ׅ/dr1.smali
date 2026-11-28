.class public final synthetic Lׅ/dr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic А:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/dr1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/dr1;->B:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/dr1;->А:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 7

    .line 1
    iget v0, p0, Lׅ/dr1;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/dr1;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lׅ/yp1;

    .line 9
    .line 10
    iget-object p2, p0, Lׅ/dr1;->А:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p2, Landroid/preference/Preference;

    .line 13
    .line 14
    iget-object v0, p1, Lׅ/js1;->B:Landroid/os/Handler;

    .line 15
    .line 16
    new-instance v1, Lׅ/us1;

    .line 17
    .line 18
    const/4 v2, 0x6

    .line 19
    invoke-direct {v1, p1, v2, p2}, Lׅ/us1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :pswitch_0
    iget-object p1, p0, Lׅ/dr1;->B:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lׅ/nt1;

    .line 30
    .line 31
    iget-object v0, p0, Lׅ/dr1;->А:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Ljava/io/File;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    :try_start_0
    check-cast p2, Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    if-eqz p2, :cond_0

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/io/File;->createNewFile()Z

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    move-object p1, v0

    .line 53
    goto :goto_1

    .line 54
    :cond_0
    invoke-virtual {p1}, Lׅ/nt1;->G()V

    .line 55
    .line 56
    .line 57
    :goto_0
    invoke-virtual {p1, v1}, Lׅ/js1;->h(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :goto_1
    const-string p2, "SettingsHelperMisc"

    .line 62
    .line 63
    const-string v0, ""

    .line 64
    .line 65
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 66
    .line 67
    .line 68
    :goto_2
    return v1

    .line 69
    :pswitch_1
    iget-object p1, p0, Lׅ/dr1;->B:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p1, Lׅ/ht1;

    .line 72
    .line 73
    iget-object v0, p0, Lׅ/dr1;->А:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v0, Landroid/preference/Preference;

    .line 76
    .line 77
    invoke-static {p1, v0, p2}, Lׅ/ht1;->F(Lׅ/ht1;Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    return p1

    .line 82
    :pswitch_2
    iget-object v0, p0, Lׅ/dr1;->B:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v1, v0

    .line 85
    check-cast v1, Lׅ/yp1;

    .line 86
    .line 87
    iget-object v0, p0, Lׅ/dr1;->А:Ljava/lang/Object;

    .line 88
    .line 89
    move-object v3, v0

    .line 90
    check-cast v3, Lcom/auris/audioplayer/preference/NumberListPreference;

    .line 91
    .line 92
    iget-object v0, v1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 93
    .line 94
    move-object v2, p2

    .line 95
    check-cast v2, Ljava/lang/Integer;

    .line 96
    .line 97
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    new-instance v6, Lׅ/zr1;

    .line 102
    .line 103
    move-object v5, p1

    .line 104
    move-object v2, v1

    .line 105
    move-object v1, v6

    .line 106
    move-object v6, p2

    .line 107
    invoke-direct/range {v1 .. v6}, Lׅ/zr1;-><init>(Lׅ/yp1;Lcom/auris/audioplayer/preference/NumberListPreference;ILandroid/preference/Preference;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    move-object v6, v1

    .line 111
    move-object v1, v2

    .line 112
    if-eqz v4, :cond_2

    .line 113
    .line 114
    const p1, 0x7f0807a3

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    new-instance p1, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    const p2, 0x7f0807a4

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string p2, "\n\n"

    .line 137
    .line 138
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const v3, 0x7f08053a

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 155
    .line 156
    const/16 v4, 0x16

    .line 157
    .line 158
    if-ge v3, v4, :cond_1

    .line 159
    .line 160
    const v3, 0x7f0807a7

    .line 161
    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_1
    const v3, 0x7f08079f

    .line 165
    .line 166
    .line 167
    :goto_3
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    const p2, 0x7f0804cb

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    const p1, 0x7f0801b7

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    const p1, 0x7f08052c

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    invoke-virtual/range {v1 .. v6}, Lׅ/js1;->w(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 206
    .line 207
    .line 208
    const/4 p1, 0x0

    .line 209
    goto :goto_4

    .line 210
    :cond_2
    invoke-virtual {v6}, Lׅ/zr1;->run()V

    .line 211
    .line 212
    .line 213
    const/4 p1, 0x1

    .line 214
    :goto_4
    return p1

    .line 215
    :pswitch_3
    move-object v5, p1

    .line 216
    move-object v6, p2

    .line 217
    iget-object p1, p0, Lׅ/dr1;->B:Ljava/lang/Object;

    .line 218
    .line 219
    check-cast p1, Lׅ/ni;

    .line 220
    .line 221
    iget-object p2, p0, Lׅ/dr1;->А:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast p2, Lׅ/nr1;

    .line 224
    .line 225
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 226
    .line 227
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    move-object v0, v6

    .line 231
    check-cast v0, Ljava/lang/Integer;

    .line 232
    .line 233
    invoke-interface {p1, v0}, Lkotlin/reflect/KMutableProperty0;->set(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    const/16 p1, 0x3e8

    .line 237
    .line 238
    invoke-virtual {p2, p1, v5}, Lׅ/nr1;->b0(ILandroid/preference/Preference;)V

    .line 239
    .line 240
    .line 241
    const/4 p1, 0x1

    .line 242
    return p1

    .line 243
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
