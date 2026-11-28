.class public final Lec/a;
.super Landroid/telephony/PhoneStateListener;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lec/b;


# direct methods
.method public constructor <init>(Lec/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lec/a;->a:Lec/b;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/telephony/PhoneStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onCellInfoChanged(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/telephony/CellInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onCellInfoChanged(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lec/b;->INSTANCE:Lec/b;

    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Landroid/telephony/CellInfo;

    .line 24
    .line 25
    sget-object v2, Lec/b;->INSTANCE:Lec/b;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/telephony/CellInfo;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object p0, p0, Lec/a;->a:Lec/b;

    .line 32
    .line 33
    invoke-static {p0}, Lec/b;->e(Lec/b;)LXh/d;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {p0, p1}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final onDataConnectionStateChanged(II)V
    .locals 8

    .line 1
    invoke-super {p0, p1, p2}, Landroid/telephony/PhoneStateListener;->onDataConnectionStateChanged(II)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lec/b;->INSTANCE:Lec/b;

    .line 5
    .line 6
    iget-object p0, p0, Lec/a;->a:Lec/b;

    .line 7
    .line 8
    invoke-static {p0}, Lec/b;->g(Lec/b;)LXh/d;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/16 p1, 0x14

    .line 13
    .line 14
    const-string v0, "5G"

    .line 15
    .line 16
    const-string v1, "2G"

    .line 17
    .line 18
    const-string v2, "3G"

    .line 19
    .line 20
    const-string v3, "4G"

    .line 21
    .line 22
    const-string v4, ""

    .line 23
    .line 24
    if-eq p2, p1, :cond_0

    .line 25
    .line 26
    packed-switch p2, :pswitch_data_0

    .line 27
    .line 28
    .line 29
    move-object p1, v4

    .line 30
    goto :goto_0

    .line 31
    :pswitch_0
    move-object p1, v3

    .line 32
    goto :goto_0

    .line 33
    :pswitch_1
    move-object p1, v2

    .line 34
    goto :goto_0

    .line 35
    :pswitch_2
    move-object p1, v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move-object p1, v0

    .line 38
    :goto_0
    const/16 v5, 0x12

    .line 39
    .line 40
    if-ne p2, v5, :cond_1

    .line 41
    .line 42
    sget-object p1, Lcom/apple/android/music/metrics/f$d;->IWLAN:Lcom/apple/android/music/metrics/f$d;

    .line 43
    .line 44
    goto/16 :goto_3

    .line 45
    .line 46
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    const/4 v5, 0x1

    .line 51
    const/4 v6, 0x2

    .line 52
    const/4 v7, 0x3

    .line 53
    if-eqz p2, :cond_6

    .line 54
    .line 55
    const/16 v4, 0x655

    .line 56
    .line 57
    if-eq p2, v4, :cond_5

    .line 58
    .line 59
    const/16 v1, 0x674

    .line 60
    .line 61
    if-eq p2, v1, :cond_4

    .line 62
    .line 63
    const/16 v1, 0x693

    .line 64
    .line 65
    if-eq p2, v1, :cond_3

    .line 66
    .line 67
    const/16 v1, 0x6b2

    .line 68
    .line 69
    if-eq p2, v1, :cond_2

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_7

    .line 77
    .line 78
    move p1, v7

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_7

    .line 85
    .line 86
    move p1, v6

    .line 87
    goto :goto_2

    .line 88
    :cond_4
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_7

    .line 93
    .line 94
    move p1, v5

    .line 95
    goto :goto_2

    .line 96
    :cond_5
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_7

    .line 101
    .line 102
    const/4 p1, 0x0

    .line 103
    goto :goto_2

    .line 104
    :cond_6
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-eqz p1, :cond_7

    .line 109
    .line 110
    const/4 p1, 0x4

    .line 111
    goto :goto_2

    .line 112
    :cond_7
    :goto_1
    const/4 p1, -0x1

    .line 113
    :goto_2
    if-eqz p1, :cond_b

    .line 114
    .line 115
    if-eq p1, v5, :cond_a

    .line 116
    .line 117
    if-eq p1, v6, :cond_9

    .line 118
    .line 119
    if-eq p1, v7, :cond_8

    .line 120
    .line 121
    sget-object p1, Lcom/apple/android/music/metrics/f$d;->UNKNOWN:Lcom/apple/android/music/metrics/f$d;

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_8
    sget-object p1, Lcom/apple/android/music/metrics/f$d;->NR:Lcom/apple/android/music/metrics/f$d;

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_9
    sget-object p1, Lcom/apple/android/music/metrics/f$d;->LTE:Lcom/apple/android/music/metrics/f$d;

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_a
    sget-object p1, Lcom/apple/android/music/metrics/f$d;->RAT_3G:Lcom/apple/android/music/metrics/f$d;

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_b
    sget-object p1, Lcom/apple/android/music/metrics/f$d;->RAT_2G:Lcom/apple/android/music/metrics/f$d;

    .line 134
    .line 135
    :goto_3
    invoke-interface {p0, p1}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public final onSignalStrengthsChanged(Landroid/telephony/SignalStrength;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/telephony/PhoneStateListener;->onSignalStrengthsChanged(Landroid/telephony/SignalStrength;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lec/b;->INSTANCE:Lec/b;

    .line 5
    .line 6
    iget-object p0, p0, Lec/a;->a:Lec/b;

    .line 7
    .line 8
    invoke-static {p0}, Lec/b;->n(Lec/b;)LXh/d;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0, p1}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
