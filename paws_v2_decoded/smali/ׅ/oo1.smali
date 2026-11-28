.class public final synthetic Lׅ/oo1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/so1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/so1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/oo1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/oo1;->B:Lׅ/so1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget v3, v0, Lׅ/oo1;->В:I

    .line 8
    .line 9
    const v4, 0x7f0d00bb

    .line 10
    .line 11
    .line 12
    const v5, 0x7f0d00b4

    .line 13
    .line 14
    .line 15
    const/4 v6, 0x5

    .line 16
    const/4 v7, 0x0

    .line 17
    const/4 v8, 0x1

    .line 18
    packed-switch v3, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    const-string v3, "null cannot be cast to non-null type kotlin.Boolean"

    .line 22
    .line 23
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    move-object v3, v2

    .line 27
    check-cast v3, Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    iget-object v4, v0, Lׅ/oo1;->B:Lׅ/so1;

    .line 34
    .line 35
    if-ne v3, v8, :cond_0

    .line 36
    .line 37
    new-instance v3, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 38
    .line 39
    iget-object v5, v4, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 40
    .line 41
    invoke-direct {v3, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 42
    .line 43
    .line 44
    const v5, 0x7f080a84

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    const v5, 0x7f0804ef

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    new-instance v5, Lׅ/me0;

    .line 59
    .line 60
    invoke-direct {v5, v1, v4, v2, v8}, Lׅ/me0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 61
    .line 62
    .line 63
    const v1, 0x7f080246

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3, v1, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const v2, 0x7f080205

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v2, v7}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 78
    .line 79
    .line 80
    const/4 v8, 0x0

    .line 81
    goto :goto_0

    .line 82
    :cond_0
    iget-object v3, v4, Lׅ/so1;->J:Lׅ/oo1;

    .line 83
    .line 84
    invoke-virtual {v3, v1, v2}, Lׅ/oo1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    :goto_0
    return v8

    .line 88
    :pswitch_0
    iget-object v9, v0, Lׅ/oo1;->B:Lׅ/so1;

    .line 89
    .line 90
    invoke-static {v9, v6}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 91
    .line 92
    .line 93
    iget-object v1, v9, Lׅ/yq1;->O:Lcom/maxmpz/widget/StateBus;

    .line 94
    .line 95
    invoke-interface {v1, v5}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    invoke-interface {v1, v4}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 100
    .line 101
    .line 102
    move-result v12

    .line 103
    iget-object v1, v9, Lׅ/so1;->D:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 104
    .line 105
    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->A(I)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    sget-object v2, Lׅ/vp0;->Р:[Ljava/lang/Integer;

    .line 110
    .line 111
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-static {v2, v3}, Lkotlin/collections/ArraysKt;->х([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-eqz v2, :cond_1

    .line 120
    .line 121
    if-eqz v1, :cond_1

    .line 122
    .line 123
    iget v2, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 124
    .line 125
    invoke-static {v2, v12, v7}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->А(II[B)J

    .line 126
    .line 127
    .line 128
    move-result-wide v2

    .line 129
    const-wide/32 v4, 0x800000

    .line 130
    .line 131
    .line 132
    and-long/2addr v2, v4

    .line 133
    const-wide/16 v4, 0x0

    .line 134
    .line 135
    cmp-long v6, v2, v4

    .line 136
    .line 137
    if-eqz v6, :cond_1

    .line 138
    .line 139
    iget-object v11, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 140
    .line 141
    const/4 v15, 0x0

    .line 142
    const/16 v16, 0x1f4

    .line 143
    .line 144
    const-string v10, "SettingsHelperAudioBitPerfect"

    .line 145
    .line 146
    const/4 v13, 0x0

    .line 147
    const/4 v14, 0x0

    .line 148
    invoke-virtual/range {v9 .. v16}, Lׅ/dp1;->b0(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V

    .line 149
    .line 150
    .line 151
    :cond_1
    return v8

    .line 152
    :pswitch_1
    iget-object v1, v0, Lׅ/oo1;->B:Lׅ/so1;

    .line 153
    .line 154
    invoke-static {v1, v6}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 155
    .line 156
    .line 157
    iget-object v2, v1, Lׅ/yq1;->O:Lcom/maxmpz/widget/StateBus;

    .line 158
    .line 159
    invoke-interface {v2, v5}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    invoke-interface {v2, v4}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 164
    .line 165
    .line 166
    move-result v20

    .line 167
    iget-object v2, v1, Lׅ/so1;->D:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 168
    .line 169
    invoke-virtual {v2, v3}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->A(I)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    if-eqz v2, :cond_2

    .line 174
    .line 175
    iget-object v2, v2, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 176
    .line 177
    const/16 v23, 0x0

    .line 178
    .line 179
    const/16 v24, 0x1f4

    .line 180
    .line 181
    const-string v18, "SettingsHelperAudioBitPerfect"

    .line 182
    .line 183
    const/16 v21, 0x0

    .line 184
    .line 185
    const/16 v22, 0x0

    .line 186
    .line 187
    move-object/from16 v17, v1

    .line 188
    .line 189
    move-object/from16 v19, v2

    .line 190
    .line 191
    invoke-virtual/range {v17 .. v24}, Lׅ/dp1;->b0(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V

    .line 192
    .line 193
    .line 194
    :cond_2
    return v8

    .line 195
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
