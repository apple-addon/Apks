.class public final Lcom/auris/player/player/auraudioAPI$Commands;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final BEGIN_FAST_FORWARD:I = 0xa

.field public static final BEGIN_REWIND:I = 0xc

.field public static final END_FAST_FORWARD:I = 0xb

.field public static final END_FF_OR_RW:I = 0xb

.field public static final END_REWIND:I = 0xd

.field public static final LIKE:I = 0x12

.field public static final NEXT:I = 0x4

.field public static final NEXT_IN_CAT:I = 0x6

.field public static final OPEN:I = 0x14

.field public static final OPEN_TO_PLAY:I = 0x14

.field public static final PAUSE:I = 0x2

.field public static final PLAY:I = 0x3

.field public static final POS_SYNC:I = 0x10

.field public static final PREV:I = 0x5

.field public static final PREVIOUS:I = 0x5

.field public static final PREVIOUS_IN_CAT:I = 0x7

.field public static final REPEAT:I = 0x8

.field public static final RESUME:I = 0x3

.field public static final SEEK:I = 0xf

.field public static final SEEK_JUMP_BACKWARD:I = 0x17

.field public static final SEEK_JUMP_FORWARD:I = 0x16

.field public static final SET_EQU_BAND:I = 0x34

.field public static final SET_EQU_ENABLED:I = 0x35

.field public static final SET_EQU_PRESET:I = 0x32

.field public static final SET_EQU_STRING:I = 0x33

.field public static final SET_RATING:I = 0x18

.field public static final SET_VIS_PRESET:I = 0xc8

.field public static final SHUFFLE:I = 0x9

.field public static final SLEEP_TIMER:I = 0x11

.field public static final STOP:I = 0xe

.field public static final STOP_SERVICE:I = 0x64

.field public static final TOGGLE_PLAY_PAUSE:I = 0x1

.field public static final TOGGLE_RATING:I = 0x15

.field public static final UNLIKE:I = 0x13


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static cmdToString(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/16 v0, 0x64

    .line 2
    .line 3
    if-eq p0, v0, :cond_1

    .line 4
    .line 5
    const/16 v0, 0xc8

    .line 6
    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    packed-switch p0, :pswitch_data_1

    .line 13
    .line 14
    .line 15
    const-string v0, "unknown cmd="

    .line 16
    .line 17
    invoke-static {p0, v0}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :pswitch_0
    const-string p0, "SET_EQU_ENABLED"

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_1
    const-string p0, "SET_EQU_BAND"

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_2
    const-string p0, "SET_EQU_STRING"

    .line 29
    .line 30
    return-object p0

    .line 31
    :pswitch_3
    const-string p0, "SET_EQU_PRESET"

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_4
    const-string p0, "SET_RATING"

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_5
    const-string p0, "SEEK_JUMP_BACKWARD"

    .line 38
    .line 39
    return-object p0

    .line 40
    :pswitch_6
    const-string p0, "SEEK_JUMP_FORWARD"

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_7
    const-string p0, "TOGGLE_RATING"

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_8
    const-string p0, "OPEN_TO_PLAY"

    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_9
    const-string p0, "UNLIKE"

    .line 50
    .line 51
    return-object p0

    .line 52
    :pswitch_a
    const-string p0, "LIKE"

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_b
    const-string p0, "SLEEP_TIMER"

    .line 56
    .line 57
    return-object p0

    .line 58
    :pswitch_c
    const-string p0, "POS_SYNC"

    .line 59
    .line 60
    return-object p0

    .line 61
    :pswitch_d
    const-string p0, "SEEK"

    .line 62
    .line 63
    return-object p0

    .line 64
    :pswitch_e
    const-string p0, "STOP"

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_f
    const-string p0, "END_REWIND"

    .line 68
    .line 69
    return-object p0

    .line 70
    :pswitch_10
    const-string p0, "BEGIN_REWIND"

    .line 71
    .line 72
    return-object p0

    .line 73
    :pswitch_11
    const-string p0, "END_FAST_FORWARD"

    .line 74
    .line 75
    return-object p0

    .line 76
    :pswitch_12
    const-string p0, "BEGIN_FAST_FORWARD"

    .line 77
    .line 78
    return-object p0

    .line 79
    :pswitch_13
    const-string p0, "SHUFFLE"

    .line 80
    .line 81
    return-object p0

    .line 82
    :pswitch_14
    const-string p0, "REPEAT"

    .line 83
    .line 84
    return-object p0

    .line 85
    :pswitch_15
    const-string p0, "PREVIOUS_IN_CAT"

    .line 86
    .line 87
    return-object p0

    .line 88
    :pswitch_16
    const-string p0, "NEXT_IN_CAT"

    .line 89
    .line 90
    return-object p0

    .line 91
    :pswitch_17
    const-string p0, "PREVIOUS"

    .line 92
    .line 93
    return-object p0

    .line 94
    :pswitch_18
    const-string p0, "NEXT"

    .line 95
    .line 96
    return-object p0

    .line 97
    :pswitch_19
    const-string p0, "RESUME"

    .line 98
    .line 99
    return-object p0

    .line 100
    :pswitch_1a
    const-string p0, "PAUSE"

    .line 101
    .line 102
    return-object p0

    .line 103
    :pswitch_1b
    const-string p0, "TOGGLE_PLAY_PAUSE"

    .line 104
    .line 105
    return-object p0

    .line 106
    :cond_0
    const-string p0, "SET_VIS_PRESET"

    .line 107
    .line 108
    return-object p0

    .line 109
    :cond_1
    const-string p0, "STOP_SERVICE"

    .line 110
    .line 111
    return-object p0

    .line 112
    nop

    .line 113
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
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
    .end packed-switch

    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    :pswitch_data_1
    .packed-switch 0x32
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
