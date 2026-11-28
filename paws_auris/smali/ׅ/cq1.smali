.class public final synthetic Lׅ/cq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/gq1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/gq1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/cq1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/cq1;->B:Lׅ/gq1;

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
    .locals 8

    .line 1
    iget v0, p0, Lׅ/cq1;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "null cannot be cast to non-null type kotlin.Boolean"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    move-object v0, p2

    .line 12
    check-cast v0, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v1, p0, Lׅ/cq1;->B:Lׅ/gq1;

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    if-ne v0, v2, :cond_0

    .line 22
    .line 23
    new-instance v0, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 24
    .line 25
    iget-object v2, v1, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 26
    .line 27
    invoke-direct {v0, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 28
    .line 29
    .line 30
    const v2, 0x7f0809ba

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const v2, 0x7f080465

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v2, Lׅ/bf0;

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    invoke-direct {v2, p1, v1, p2, v3}, Lׅ/bf0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    const p1, 0x7f0801da

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p1, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const p2, 0x7f080205

    .line 58
    .line 59
    .line 60
    const/4 v0, 0x0

    .line 61
    invoke-virtual {p1, p2, v0}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 66
    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    goto :goto_0

    .line 70
    :cond_0
    iget-object v0, v1, Lׅ/gq1;->G:Lׅ/cq1;

    .line 71
    .line 72
    invoke-virtual {v0, p1, p2}, Lׅ/cq1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    :goto_0
    return v2

    .line 76
    :pswitch_0
    const/4 p1, 0x5

    .line 77
    iget-object v0, p0, Lׅ/cq1;->B:Lׅ/gq1;

    .line 78
    .line 79
    invoke-static {v0, p1}, Lׅ/bq1;->Q(Lׅ/bq1;I)V

    .line 80
    .line 81
    .line 82
    iget-object p1, v0, Lׅ/js1;->O:Lcom/auris/widget/StateBus;

    .line 83
    .line 84
    const p2, 0x7f0d00b4

    .line 85
    .line 86
    .line 87
    invoke-interface {p1, p2}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 88
    .line 89
    .line 90
    move-result p2

    .line 91
    const v1, 0x7f0d00bb

    .line 92
    .line 93
    .line 94
    invoke-interface {p1, v1}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    iget-object p1, v0, Lׅ/gq1;->w:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 99
    .line 100
    invoke-virtual {p1, p2}, Lcom/auris/audioplayer/plugin/NativePluginManager;->A(I)Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    sget-object p2, Lׅ/qq0;->o:[Ljava/lang/Integer;

    .line 105
    .line 106
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-static {p2, v1}, Lkotlin/collections/ArraysKt;->х([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-eqz p2, :cond_1

    .line 115
    .line 116
    if-eqz p1, :cond_1

    .line 117
    .line 118
    iget p2, p1, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 119
    .line 120
    const/4 v1, 0x0

    .line 121
    invoke-static {p2, v3, v1}, Lcom/auris/audioplayer/plugin/OutputInternalHelper;->А(II[B)J

    .line 122
    .line 123
    .line 124
    move-result-wide v1

    .line 125
    const-wide/32 v4, 0x800000

    .line 126
    .line 127
    .line 128
    and-long/2addr v1, v4

    .line 129
    const-wide/16 v4, 0x0

    .line 130
    .line 131
    cmp-long p2, v1, v4

    .line 132
    .line 133
    if-eqz p2, :cond_1

    .line 134
    .line 135
    iget-object v2, p1, Lcom/auris/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 136
    .line 137
    const/4 v6, 0x0

    .line 138
    const/16 v7, 0x1f4

    .line 139
    .line 140
    const-string v1, "SettingsHelperAudioBitPerfect"

    .line 141
    .line 142
    const/4 v4, 0x0

    .line 143
    const/4 v5, 0x0

    .line 144
    invoke-virtual/range {v0 .. v7}, Lׅ/rq1;->V(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V

    .line 145
    .line 146
    .line 147
    :cond_1
    const/4 p1, 0x1

    .line 148
    return p1

    .line 149
    :pswitch_1
    const/4 p1, 0x5

    .line 150
    iget-object v0, p0, Lׅ/cq1;->B:Lׅ/gq1;

    .line 151
    .line 152
    invoke-static {v0, p1}, Lׅ/bq1;->Q(Lׅ/bq1;I)V

    .line 153
    .line 154
    .line 155
    iget-object p1, v0, Lׅ/js1;->O:Lcom/auris/widget/StateBus;

    .line 156
    .line 157
    const p2, 0x7f0d00b4

    .line 158
    .line 159
    .line 160
    invoke-interface {p1, p2}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 161
    .line 162
    .line 163
    move-result p2

    .line 164
    const v1, 0x7f0d00bb

    .line 165
    .line 166
    .line 167
    invoke-interface {p1, v1}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    iget-object p1, v0, Lׅ/gq1;->w:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 172
    .line 173
    invoke-virtual {p1, p2}, Lcom/auris/audioplayer/plugin/NativePluginManager;->A(I)Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    if-eqz p1, :cond_2

    .line 178
    .line 179
    iget-object v2, p1, Lcom/auris/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 180
    .line 181
    const/4 v6, 0x0

    .line 182
    const/16 v7, 0x1f4

    .line 183
    .line 184
    const-string v1, "SettingsHelperAudioBitPerfect"

    .line 185
    .line 186
    const/4 v4, 0x0

    .line 187
    const/4 v5, 0x0

    .line 188
    invoke-virtual/range {v0 .. v7}, Lׅ/rq1;->V(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V

    .line 189
    .line 190
    .line 191
    :cond_2
    const/4 p1, 0x1

    .line 192
    return p1

    .line 193
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
