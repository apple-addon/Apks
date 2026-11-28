.class public final synthetic Lׅ/rb;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/rb;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/dy1;)V
    .locals 0

    .line 2
    const/16 p1, 0xe

    iput p1, p0, Lׅ/rb;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, Lׅ/rb;->B:I

    .line 2
    .line 3
    const-class v1, Landroid/bluetooth/BluetoothDevice;

    .line 4
    .line 5
    const-class v2, Landroid/bluetooth/BluetoothA2dp;

    .line 6
    .line 7
    const/4 v3, 0x4

    .line 8
    const-string v4, ""

    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    const/4 v6, 0x2

    .line 12
    const/4 v7, 0x0

    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    const-string v0, "http(s?)://.*$|www\\.[\\w.-=_&;]+|\\([^)]*\\)|\\[[^\\]]*\\]"

    .line 17
    .line 18
    invoke-static {v0, v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0

    .line 27
    :pswitch_0
    sget-object v0, Lׅ/dj0;->В:Ljava/nio/ByteBuffer;

    .line 28
    .line 29
    invoke-static {v0, v6}, Lׅ/ul1;->В(Ljava/nio/ByteBuffer;I)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-lt v1, v5, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {v0, v5}, Lׅ/ul1;->В(Ljava/nio/ByteBuffer;I)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-ne v0, v3, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v5, 0x0

    .line 44
    :goto_0
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0

    .line 49
    :pswitch_1
    const/4 v0, 0x0

    .line 50
    return-object v0

    .line 51
    :pswitch_2
    new-instance v0, Lׅ/er;

    .line 52
    .line 53
    invoke-direct {v0}, Lׅ/er;-><init>()V

    .line 54
    .line 55
    .line 56
    return-object v0

    .line 57
    :pswitch_3
    sget-object v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;->Companion:Lׅ/sk1;

    .line 58
    .line 59
    const-string v0, "[^.,\\-\\d]"

    .line 60
    .line 61
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    return-object v0

    .line 66
    :pswitch_4
    new-instance v0, Lׅ/ki1;

    .line 67
    .line 68
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 69
    .line 70
    .line 71
    return-object v0

    .line 72
    :pswitch_5
    invoke-static {}, Lorg/xmlpull/v1/XmlPullParserFactory;->newInstance()Lorg/xmlpull/v1/XmlPullParserFactory;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, Lorg/xmlpull/v1/XmlPullParserFactory;->newPullParser()Lorg/xmlpull/v1/XmlPullParser;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    return-object v0

    .line 81
    :pswitch_6
    new-instance v0, Lׅ/py;

    .line 82
    .line 83
    invoke-direct {v0}, Lׅ/py;-><init>()V

    .line 84
    .line 85
    .line 86
    return-object v0

    .line 87
    :pswitch_7
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 88
    .line 89
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 90
    .line 91
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    return-object v0

    .line 96
    :pswitch_8
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 97
    .line 98
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 99
    .line 100
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    return-object v0

    .line 105
    :pswitch_9
    new-instance v0, Lׅ/oy;

    .line 106
    .line 107
    const-class v1, Lׅ/x61;

    .line 108
    .line 109
    invoke-direct {v0, v7, v3, v1}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 110
    .line 111
    .line 112
    return-object v0

    .line 113
    :pswitch_a
    sget-object v0, Lׅ/ul1;->В:Ljava/nio/ByteBuffer;

    .line 114
    .line 115
    return-object v0

    .line 116
    :pswitch_b
    new-instance v0, Lkotlin/text/Regex;

    .line 117
    .line 118
    const-string v1, "[\ud83c\udf00-\ud83d\ude4f]|[\ud83d\ude80-\ud83d\udeff]"

    .line 119
    .line 120
    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0}, Lkotlin/text/Regex;->toPattern()Ljava/util/regex/Pattern;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    return-object v0

    .line 136
    :pswitch_c
    new-instance v0, Lׅ/er;

    .line 137
    .line 138
    invoke-direct {v0}, Lׅ/er;-><init>()V

    .line 139
    .line 140
    .line 141
    return-object v0

    .line 142
    :pswitch_d
    sget-object v0, Lׅ/wb;->В:Lkotlin/Lazy;

    .line 143
    .line 144
    sget-object v0, Lׅ/wb;->В:Lkotlin/Lazy;

    .line 145
    .line 146
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Ljava/lang/Class;

    .line 151
    .line 152
    new-array v3, v6, [Ljava/lang/Class;

    .line 153
    .line 154
    aput-object v1, v3, v7

    .line 155
    .line 156
    aput-object v0, v3, v5

    .line 157
    .line 158
    const-string v0, "setCodecConfigPreference"

    .line 159
    .line 160
    invoke-virtual {v2, v0, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    return-object v0

    .line 165
    :pswitch_e
    new-array v0, v5, [Ljava/lang/Class;

    .line 166
    .line 167
    aput-object v1, v0, v7

    .line 168
    .line 169
    const-string v1, "getCodecStatus"

    .line 170
    .line 171
    invoke-virtual {v2, v1, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    return-object v0

    .line 176
    :pswitch_f
    const-string v0, "android.bluetooth.BluetoothCodecConfig"

    .line 177
    .line 178
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    return-object v0

    .line 183
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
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
