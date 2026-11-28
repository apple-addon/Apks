.class public final synthetic Lׅ/fg1;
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
    iput p1, p0, Lׅ/fg1;->B:I

    iput-object p2, p0, Lׅ/fg1;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ZZLׅ/nr1;)V
    .locals 0

    .line 2
    const/16 p1, 0x8

    iput p1, p0, Lׅ/fg1;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lׅ/fg1;->A:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lׅ/fg1;->B:I

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Lׅ/fg1;->A:Ljava/lang/Object;

    .line 7
    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v3, Lׅ/vb1;

    .line 12
    .line 13
    new-instance v0, Lׅ/o3;

    .line 14
    .line 15
    iget-object v1, v3, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, Lׅ/О;

    .line 18
    .line 19
    iget-object v1, v1, Lׅ/О;->A:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Lcom/auris/app/base/BaseApplication;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/auris/app/base/BaseApplication;->H()[Lׅ/l3;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, [Lׅ/l3;

    .line 28
    .line 29
    array-length v2, v1

    .line 30
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, [Lׅ/l3;

    .line 35
    .line 36
    invoke-direct {v0, v1}, Lׅ/o3;-><init>([Lׅ/l3;)V

    .line 37
    .line 38
    .line 39
    return-object v0

    .line 40
    :pswitch_0
    check-cast v3, Lׅ/nr1;

    .line 41
    .line 42
    new-instance v0, Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 43
    .line 44
    iget-object v1, v3, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 45
    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-direct {v0, v1, v3, v2}, Lcom/auris/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 48
    .line 49
    .line 50
    const-string v4, "safe"

    .line 51
    .line 52
    invoke-virtual {v0, v4}, Landroid/preference/Preference;->setKey(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v2}, Lcom/auris/audioplayer/preference/RawTextPreference;->setApplyIconTint(Z)V

    .line 56
    .line 57
    .line 58
    const v2, 0x7f020231

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v2}, Lcom/auris/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 62
    .line 63
    .line 64
    const/4 v2, 0x1

    .line 65
    invoke-virtual {v0, v2}, Lcom/auris/audioplayer/preference/RawTextPreference;->setKeepPaddings(Z)V

    .line 66
    .line 67
    .line 68
    const v2, 0x7f020561

    .line 69
    .line 70
    .line 71
    :try_start_0
    invoke-virtual {v1, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 72
    .line 73
    .line 74
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    goto :goto_0

    .line 76
    :catchall_0
    sget v1, Lkotlin/text/HexFormat;->В:I

    .line 77
    .line 78
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-static {v2, v1}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    const-string v2, "BAD drawable=0x"

    .line 87
    .line 88
    const-string v4, "AUtils"

    .line 89
    .line 90
    invoke-static {v2, v1, v4}, Lׅ/su0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :goto_0
    invoke-virtual {v0, v3}, Lcom/auris/audioplayer/preference/RawTextPreference;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 94
    .line 95
    .line 96
    return-object v0

    .line 97
    :pswitch_1
    check-cast v3, Lׅ/rq1;

    .line 98
    .line 99
    const/4 v0, 0x7

    .line 100
    invoke-static {v3, v0}, Lׅ/bq1;->Q(Lׅ/bq1;I)V

    .line 101
    .line 102
    .line 103
    return-object v1

    .line 104
    :pswitch_2
    check-cast v3, Lׅ/gl0;

    .line 105
    .line 106
    return-object v3

    .line 107
    :pswitch_3
    check-cast v3, Lׅ/sm1;

    .line 108
    .line 109
    invoke-interface {v3}, Lׅ/qk0;->getLifecycle()Lׅ/kk0;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    new-instance v4, Lׅ/zb1;

    .line 114
    .line 115
    invoke-direct {v4, v2, v3}, Lׅ/zb1;-><init>(ILjava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, v4}, Lׅ/kk0;->В(Lׅ/pk0;)V

    .line 119
    .line 120
    .line 121
    return-object v1

    .line 122
    :pswitch_4
    check-cast v3, Lׅ/h82;

    .line 123
    .line 124
    invoke-static {v3}, Lׅ/uh;->F(Lׅ/h82;)Lׅ/mm1;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    return-object v0

    .line 129
    :pswitch_5
    check-cast v3, Lׅ/wj1;

    .line 130
    .line 131
    new-instance v0, Lׅ/yj1;

    .line 132
    .line 133
    invoke-direct {v0, v3}, Lׅ/yj1;-><init>(Lׅ/wj1;)V

    .line 134
    .line 135
    .line 136
    return-object v0

    .line 137
    :pswitch_6
    check-cast v3, Lׅ/si1;

    .line 138
    .line 139
    new-instance v0, Lׅ/ti1;

    .line 140
    .line 141
    iget-object v1, v3, Lׅ/ge;->В:Lׅ/mg1;

    .line 142
    .line 143
    invoke-direct {v0, v1}, Lׅ/uf1;-><init>(Lׅ/mg1;)V

    .line 144
    .line 145
    .line 146
    return-object v0

    .line 147
    :pswitch_7
    check-cast v3, Lׅ/ri1;

    .line 148
    .line 149
    new-instance v0, Lׅ/si1;

    .line 150
    .line 151
    invoke-direct {v0, v3}, Lׅ/si1;-><init>(Lׅ/ri1;)V

    .line 152
    .line 153
    .line 154
    return-object v0

    .line 155
    :pswitch_8
    check-cast v3, Lׅ/gg1;

    .line 156
    .line 157
    new-instance v0, Lׅ/hg1;

    .line 158
    .line 159
    invoke-direct {v0, v3}, Lׅ/hg1;-><init>(Lׅ/gg1;)V

    .line 160
    .line 161
    .line 162
    return-object v0

    .line 163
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
