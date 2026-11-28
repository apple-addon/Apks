.class public final synthetic Lׅ/qe1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/qe1;->B:I

    iput-object p2, p0, Lׅ/qe1;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ZZLׅ/zp1;)V
    .locals 0

    .line 2
    const/16 p1, 0xa

    iput p1, p0, Lׅ/qe1;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lׅ/qe1;->A:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lׅ/qe1;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 5
    .line 6
    iget-object v3, p0, Lׅ/qe1;->A:Ljava/lang/Object;

    .line 7
    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v3, Lׅ/a42;

    .line 12
    .line 13
    new-instance v0, Lׅ/m3;

    .line 14
    .line 15
    iget-object v1, v3, Lׅ/a42;->В:Lׅ/О;

    .line 16
    .line 17
    iget-object v1, v1, Lׅ/О;->A:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Lcom/maxmpz/app/base/BaseApplication;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/maxmpz/app/base/BaseApplication;->P()[Lׅ/j3;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, [Lׅ/j3;

    .line 26
    .line 27
    array-length v2, v1

    .line 28
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, [Lׅ/j3;

    .line 33
    .line 34
    invoke-direct {v0, v1}, Lׅ/m3;-><init>([Lׅ/j3;)V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :pswitch_0
    check-cast v3, Lׅ/iv1;

    .line 39
    .line 40
    iget-object v0, v3, Lׅ/iv1;->K:Lׅ/g71;

    .line 41
    .line 42
    check-cast v0, Lׅ/yq1;

    .line 43
    .line 44
    invoke-virtual {v0}, Lׅ/yq1;->у()Z

    .line 45
    .line 46
    .line 47
    return-object v2

    .line 48
    :pswitch_1
    check-cast v3, Lׅ/jn0;

    .line 49
    .line 50
    invoke-virtual {v3}, Lׅ/jn0;->X()V

    .line 51
    .line 52
    .line 53
    return-object v2

    .line 54
    :pswitch_2
    check-cast v3, Lׅ/zp1;

    .line 55
    .line 56
    new-instance v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 57
    .line 58
    iget-object v2, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    invoke-direct {v0, v2, v3, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 62
    .line 63
    .line 64
    const-string v4, "safe"

    .line 65
    .line 66
    invoke-virtual {v0, v4}, Landroid/preference/Preference;->setKey(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setApplyIconTint(Z)V

    .line 70
    .line 71
    .line 72
    const v1, 0x7f020231

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 76
    .line 77
    .line 78
    const/4 v1, 0x1

    .line 79
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setKeepPaddings(Z)V

    .line 80
    .line 81
    .line 82
    const v1, 0x7f020561

    .line 83
    .line 84
    .line 85
    :try_start_0
    invoke-virtual {v2, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 86
    .line 87
    .line 88
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    goto :goto_0

    .line 90
    :catchall_0
    sget v2, Lkotlin/text/HexFormat;->В:I

    .line 91
    .line 92
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-static {v1, v2}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    const-string v2, "BAD drawable=0x"

    .line 101
    .line 102
    const-string v4, "AUtils"

    .line 103
    .line 104
    invoke-static {v2, v1, v4}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    :goto_0
    invoke-virtual {v0, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 108
    .line 109
    .line 110
    return-object v0

    .line 111
    :pswitch_3
    check-cast v3, Lׅ/dp1;

    .line 112
    .line 113
    const/4 v0, 0x7

    .line 114
    invoke-static {v3, v0}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 115
    .line 116
    .line 117
    return-object v2

    .line 118
    :pswitch_4
    check-cast v3, Lׅ/mk0;

    .line 119
    .line 120
    return-object v3

    .line 121
    :pswitch_5
    check-cast v3, Lׅ/gl1;

    .line 122
    .line 123
    invoke-interface {v3}, Lׅ/zj0;->getLifecycle()Lׅ/tj0;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    new-instance v4, Lׅ/oa1;

    .line 128
    .line 129
    invoke-direct {v4, v1, v3}, Lׅ/oa1;-><init>(ILjava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v4}, Lׅ/tj0;->В(Lׅ/yj0;)V

    .line 133
    .line 134
    .line 135
    return-object v2

    .line 136
    :pswitch_6
    check-cast v3, Lׅ/x72;

    .line 137
    .line 138
    invoke-static {v3}, Lׅ/th;->o(Lׅ/x72;)Lׅ/al1;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    return-object v0

    .line 143
    :pswitch_7
    check-cast v3, Lׅ/li1;

    .line 144
    .line 145
    new-instance v0, Lׅ/ni1;

    .line 146
    .line 147
    invoke-direct {v0, v3}, Lׅ/ni1;-><init>(Lׅ/li1;)V

    .line 148
    .line 149
    .line 150
    return-object v0

    .line 151
    :pswitch_8
    check-cast v3, Lׅ/hh1;

    .line 152
    .line 153
    new-instance v0, Lׅ/ih1;

    .line 154
    .line 155
    iget-object v1, v3, Lׅ/ge;->B:Lׅ/bf1;

    .line 156
    .line 157
    invoke-direct {v0, v1}, Lׅ/je1;-><init>(Lׅ/bf1;)V

    .line 158
    .line 159
    .line 160
    return-object v0

    .line 161
    :pswitch_9
    check-cast v3, Lׅ/gh1;

    .line 162
    .line 163
    new-instance v0, Lׅ/hh1;

    .line 164
    .line 165
    invoke-direct {v0, v3}, Lׅ/hh1;-><init>(Lׅ/gh1;)V

    .line 166
    .line 167
    .line 168
    return-object v0

    .line 169
    :pswitch_a
    check-cast v3, Lׅ/ve1;

    .line 170
    .line 171
    new-instance v0, Lׅ/we1;

    .line 172
    .line 173
    invoke-direct {v0, v3}, Lׅ/we1;-><init>(Lׅ/ve1;)V

    .line 174
    .line 175
    .line 176
    return-object v0

    .line 177
    :pswitch_b
    check-cast v3, Lׅ/ue1;

    .line 178
    .line 179
    new-instance v0, Lׅ/ve1;

    .line 180
    .line 181
    invoke-direct {v0, v3}, Lׅ/ve1;-><init>(Lׅ/ue1;)V

    .line 182
    .line 183
    .line 184
    return-object v0

    .line 185
    :pswitch_c
    check-cast v3, Lׅ/se1;

    .line 186
    .line 187
    new-instance v0, Lׅ/te1;

    .line 188
    .line 189
    invoke-direct {v0, v3}, Lׅ/te1;-><init>(Lׅ/se1;)V

    .line 190
    .line 191
    .line 192
    return-object v0

    .line 193
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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
