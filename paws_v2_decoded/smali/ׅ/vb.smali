.class public final Lׅ/vb;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static A:Ljava/lang/reflect/Method;

.field public static final B:Lkotlin/Lazy;

.field public static final X:Lׅ/g7;

.field public static final x:Lׅ/g7;

.field public static final y:Lׅ/g7;

.field public static final А:Lkotlin/Lazy;

.field public static final В:Lkotlin/Lazy;

.field public static final Х:Lׅ/g7;

.field public static х:Ljava/lang/reflect/Constructor;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/b0;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Lׅ/b0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lׅ/vb;->В:Lkotlin/Lazy;

    .line 12
    .line 13
    new-instance v0, Lׅ/b0;

    .line 14
    .line 15
    const/4 v1, 0x4

    .line 16
    invoke-direct {v0, v1}, Lׅ/b0;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lׅ/vb;->B:Lkotlin/Lazy;

    .line 24
    .line 25
    new-instance v0, Lׅ/b0;

    .line 26
    .line 27
    const/4 v1, 0x5

    .line 28
    invoke-direct {v0, v1}, Lׅ/b0;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lׅ/vb;->А:Lkotlin/Lazy;

    .line 36
    .line 37
    new-instance v0, Lׅ/g7;

    .line 38
    .line 39
    const-string v1, "getCodecType"

    .line 40
    .line 41
    const/16 v2, 0xa

    .line 42
    .line 43
    invoke-direct {v0, v2, v1}, Lׅ/g7;-><init>(ILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    sput-object v0, Lׅ/vb;->Х:Lׅ/g7;

    .line 47
    .line 48
    new-instance v0, Lׅ/g7;

    .line 49
    .line 50
    const-string v1, "getSampleRate"

    .line 51
    .line 52
    invoke-direct {v0, v2, v1}, Lׅ/g7;-><init>(ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lׅ/vb;->X:Lׅ/g7;

    .line 56
    .line 57
    new-instance v0, Lׅ/g7;

    .line 58
    .line 59
    const-string v1, "getBitsPerSample"

    .line 60
    .line 61
    invoke-direct {v0, v2, v1}, Lׅ/g7;-><init>(ILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    sput-object v0, Lׅ/vb;->x:Lׅ/g7;

    .line 65
    .line 66
    new-instance v0, Lׅ/g7;

    .line 67
    .line 68
    const-string v1, "getChannelMode"

    .line 69
    .line 70
    invoke-direct {v0, v2, v1}, Lׅ/g7;-><init>(ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lׅ/vb;->y:Lׅ/g7;

    .line 74
    .line 75
    return-void
.end method

.method public static final A(Lkotlin/jvm/internal/Ref$IntRef;Lׅ/sb;I)Lׅ/tb;
    .locals 9

    .line 1
    sget-object v0, Lׅ/yn1;->A:[I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    shl-int v2, v1, p2

    .line 5
    .line 6
    iget v3, p0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 7
    .line 8
    and-int v4, v3, v2

    .line 9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    goto/16 :goto_5

    .line 13
    .line 14
    :cond_0
    or-int/2addr v2, v3

    .line 15
    iput v2, p0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 16
    .line 17
    invoke-static {p2}, Lׅ/yn1;->Н(I)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    sget-object v2, Lׅ/yn1;->А:[I

    .line 22
    .line 23
    const/4 v3, 0x2

    .line 24
    mul-int/lit8 p2, p2, 0x2

    .line 25
    .line 26
    add-int/2addr p2, v1

    .line 27
    aget p2, v2, p2

    .line 28
    .line 29
    iget v1, p1, Lׅ/sb;->B:I

    .line 30
    .line 31
    iget v2, p1, Lׅ/sb;->А:I

    .line 32
    .line 33
    iget-object v4, p1, Lׅ/sb;->X:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v4, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    const/4 v6, -0x1

    .line 39
    if-ne v1, v6, :cond_4

    .line 40
    .line 41
    iget v0, v4, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 42
    .line 43
    and-int/lit8 v1, v0, 0x4

    .line 44
    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    const/16 v5, 0x20

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    and-int/lit8 v1, v0, 0x2

    .line 51
    .line 52
    if-eqz v1, :cond_2

    .line 53
    .line 54
    const/16 v5, 0x18

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    and-int/lit8 v1, v0, 0x1

    .line 58
    .line 59
    if-eqz v1, :cond_3

    .line 60
    .line 61
    const/16 v5, 0x10

    .line 62
    .line 63
    :cond_3
    :goto_0
    invoke-static {p1, p0, p2, v5, v0}, Lׅ/vb;->х(Lׅ/sb;IIII)Lׅ/tb;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :cond_4
    new-instance v1, Lkotlin/jvm/internal/Ref$IntRef;

    .line 69
    .line 70
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 71
    .line 72
    .line 73
    const/4 v4, 0x0

    .line 74
    :goto_1
    const/4 v7, 0x3

    .line 75
    if-ge v4, v7, :cond_6

    .line 76
    .line 77
    mul-int/lit8 v8, v4, 0x2

    .line 78
    .line 79
    aget v8, v0, v8

    .line 80
    .line 81
    if-ne v8, v2, :cond_5

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_6
    const/4 v4, -0x1

    .line 88
    :goto_2
    if-ltz v4, :cond_7

    .line 89
    .line 90
    invoke-static {v1, p1, p0, p2, v4}, Lׅ/vb;->Х(Lkotlin/jvm/internal/Ref$IntRef;Lׅ/sb;III)Lׅ/tb;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    if-eqz v4, :cond_7

    .line 95
    .line 96
    return-object v4

    .line 97
    :cond_7
    :goto_3
    if-ge v5, v7, :cond_9

    .line 98
    .line 99
    mul-int/lit8 v4, v5, 0x2

    .line 100
    .line 101
    aget v4, v0, v4

    .line 102
    .line 103
    if-le v4, v2, :cond_8

    .line 104
    .line 105
    invoke-static {v1, p1, p0, p2, v5}, Lׅ/vb;->Х(Lkotlin/jvm/internal/Ref$IntRef;Lׅ/sb;III)Lׅ/tb;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    if-eqz v4, :cond_8

    .line 110
    .line 111
    return-object v4

    .line 112
    :cond_8
    add-int/lit8 v5, v5, 0x1

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_9
    :goto_4
    if-ge v6, v3, :cond_b

    .line 116
    .line 117
    mul-int/lit8 v4, v3, 0x2

    .line 118
    .line 119
    aget v4, v0, v4

    .line 120
    .line 121
    if-ge v4, v2, :cond_a

    .line 122
    .line 123
    invoke-static {v1, p1, p0, p2, v3}, Lׅ/vb;->Х(Lkotlin/jvm/internal/Ref$IntRef;Lׅ/sb;III)Lׅ/tb;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    if-eqz v4, :cond_a

    .line 128
    .line 129
    return-object v4

    .line 130
    :cond_a
    add-int/lit8 v3, v3, -0x1

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_b
    :goto_5
    const/4 p0, 0x0

    .line 134
    return-object p0
.end method

.method public static final B(Landroid/bluetooth/BluetoothAdapter;Landroid/bluetooth/BluetoothProfile;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    :try_start_0
    invoke-virtual {p0, v0, p1}, Landroid/bluetooth/BluetoothAdapter;->closeProfileProxy(ILandroid/bluetooth/BluetoothProfile;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p0

    .line 7
    const-string p1, "BTCodecParameters"

    .line 8
    .line 9
    const-string v0, "Failed to close A2DP profile proxy"

    .line 10
    .line 11
    invoke-static {p1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static А(Ljava/lang/Object;Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;II)Z
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    sget-object v0, Lׅ/vb;->Х:Lׅ/g7;

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lׅ/g7;->с(Ljava/lang/Object;)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v1, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->B:I

    .line 17
    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    sget-object v0, Lׅ/vb;->X:Lׅ/g7;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Lׅ/g7;->с(Ljava/lang/Object;)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_4

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    and-int/2addr p2, v0

    .line 34
    if-nez p2, :cond_2

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    sget-object p2, Lׅ/vb;->x:Lׅ/g7;

    .line 38
    .line 39
    invoke-virtual {p2, p0}, Lׅ/g7;->с(Ljava/lang/Object;)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    if-eqz p2, :cond_4

    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    and-int/2addr p2, p3

    .line 50
    if-nez p2, :cond_3

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_3
    sget-object p2, Lׅ/vb;->y:Lׅ/g7;

    .line 54
    .line 55
    invoke-virtual {p2, p0}, Lׅ/g7;->с(Ljava/lang/Object;)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-eqz p0, :cond_4

    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    iget p1, p1, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->y:I

    .line 66
    .line 67
    and-int/2addr p0, p1

    .line 68
    if-eqz p0, :cond_4

    .line 69
    .line 70
    const/4 p0, 0x1

    .line 71
    return p0

    .line 72
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 73
    return p0
.end method

.method public static final В(Landroid/content/Context;Landroid/bluetooth/BluetoothA2dp;Lׅ/m31;Z)V
    .locals 23

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v1}, Landroid/bluetooth/BluetoothA2dp;->getConnectedDevices()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_4

    .line 9
    if-eqz v0, :cond_38

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    goto/16 :goto_2a

    .line 18
    .line 19
    :cond_0
    iget-object v3, v2, Lׅ/m31;->Н:Lׅ/pz0;

    .line 20
    .line 21
    iget-object v3, v3, Lׅ/pz0;->А:Ljava/lang/String;

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    if-eqz v3, :cond_5

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-nez v5, :cond_1

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    :cond_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-eqz v6, :cond_3

    .line 42
    .line 43
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    move-object v7, v6

    .line 48
    check-cast v7, Landroid/bluetooth/BluetoothDevice;

    .line 49
    .line 50
    invoke-static {v7}, Lׅ/fk1;->y(Landroid/bluetooth/BluetoothDevice;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v8

    .line 54
    invoke-static {v8, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    if-nez v8, :cond_4

    .line 59
    .line 60
    :try_start_1
    invoke-virtual {v7}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    goto :goto_0

    .line 65
    :catchall_0
    nop

    .line 66
    move-object v7, v4

    .line 67
    :goto_0
    invoke-static {v7, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    if-eqz v7, :cond_2

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    move-object v6, v4

    .line 75
    :cond_4
    :goto_1
    check-cast v6, Landroid/bluetooth/BluetoothDevice;

    .line 76
    .line 77
    if-eqz v6, :cond_5

    .line 78
    .line 79
    goto/16 :goto_a

    .line 80
    .line 81
    :cond_5
    :goto_2
    iget-object v3, v2, Lׅ/m31;->Н:Lׅ/pz0;

    .line 82
    .line 83
    iget-object v3, v3, Lׅ/pz0;->X:Ljava/lang/String;

    .line 84
    .line 85
    if-eqz v3, :cond_a

    .line 86
    .line 87
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    if-nez v5, :cond_6

    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_6
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    :cond_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    if-eqz v6, :cond_8

    .line 103
    .line 104
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    move-object v7, v6

    .line 109
    check-cast v7, Landroid/bluetooth/BluetoothDevice;

    .line 110
    .line 111
    invoke-static {v7}, Lׅ/fk1;->y(Landroid/bluetooth/BluetoothDevice;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v8

    .line 115
    invoke-static {v8, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v8

    .line 119
    if-nez v8, :cond_9

    .line 120
    .line 121
    :try_start_2
    invoke-virtual {v7}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 125
    goto :goto_3

    .line 126
    :catchall_1
    nop

    .line 127
    move-object v7, v4

    .line 128
    :goto_3
    invoke-static {v7, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    if-eqz v7, :cond_7

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_8
    move-object v6, v4

    .line 136
    :cond_9
    :goto_4
    check-cast v6, Landroid/bluetooth/BluetoothDevice;

    .line 137
    .line 138
    if-eqz v6, :cond_a

    .line 139
    .line 140
    goto :goto_a

    .line 141
    :cond_a
    :goto_5
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 142
    .line 143
    const/16 v5, 0x1a

    .line 144
    .line 145
    if-lt v3, v5, :cond_b

    .line 146
    .line 147
    sget-object v3, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->A:Landroid/bluetooth/BluetoothDevice;

    .line 148
    .line 149
    goto :goto_6

    .line 150
    :cond_b
    move-object v3, v4

    .line 151
    :goto_6
    if-eqz v3, :cond_e

    .line 152
    .line 153
    :try_start_3
    invoke-virtual {v3}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 157
    goto :goto_7

    .line 158
    :catchall_2
    move-object v3, v4

    .line 159
    :goto_7
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    :cond_c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 164
    .line 165
    .line 166
    move-result v6

    .line 167
    if-eqz v6, :cond_d

    .line 168
    .line 169
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    move-object v7, v6

    .line 174
    check-cast v7, Landroid/bluetooth/BluetoothDevice;

    .line 175
    .line 176
    :try_start_4
    invoke-virtual {v7}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 180
    goto :goto_8

    .line 181
    :catchall_3
    nop

    .line 182
    move-object v7, v4

    .line 183
    :goto_8
    invoke-static {v7, v3}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 184
    .line 185
    .line 186
    move-result v7

    .line 187
    if-eqz v7, :cond_c

    .line 188
    .line 189
    goto :goto_9

    .line 190
    :cond_d
    move-object v6, v4

    .line 191
    :goto_9
    check-cast v6, Landroid/bluetooth/BluetoothDevice;

    .line 192
    .line 193
    if-eqz v6, :cond_e

    .line 194
    .line 195
    goto :goto_a

    .line 196
    :cond_e
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->О(Ljava/util/List;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    move-object v6, v0

    .line 201
    check-cast v6, Landroid/bluetooth/BluetoothDevice;

    .line 202
    .line 203
    :goto_a
    if-nez v6, :cond_f

    .line 204
    .line 205
    goto/16 :goto_2a

    .line 206
    .line 207
    :cond_f
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 208
    .line 209
    const/16 v3, 0x22

    .line 210
    .line 211
    if-lt v0, v3, :cond_11

    .line 212
    .line 213
    iget-object v0, v2, Lׅ/m31;->Н:Lׅ/pz0;

    .line 214
    .line 215
    iget-object v0, v0, Lׅ/pz0;->А:Ljava/lang/String;

    .line 216
    .line 217
    if-nez v0, :cond_10

    .line 218
    .line 219
    :try_start_5
    invoke-virtual {v6}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 223
    goto :goto_b

    .line 224
    :catchall_4
    nop

    .line 225
    move-object v0, v4

    .line 226
    :goto_b
    if-nez v0, :cond_10

    .line 227
    .line 228
    invoke-static {v6}, Lׅ/fk1;->y(Landroid/bluetooth/BluetoothDevice;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    :cond_10
    move-object/from16 v3, p0

    .line 233
    .line 234
    invoke-static {v3, v0, v4}, Lׅ/si;->B(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/companion/AssociationInfo;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    if-nez v0, :cond_11

    .line 239
    .line 240
    goto/16 :goto_2a

    .line 241
    .line 242
    :cond_11
    const-string v3, "BTCodecParameters"

    .line 243
    .line 244
    const/4 v5, 0x0

    .line 245
    const/4 v7, 0x1

    .line 246
    :try_start_6
    sget-object v0, Lׅ/vb;->B:Lkotlin/Lazy;

    .line 247
    .line 248
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    check-cast v0, Ljava/lang/reflect/Method;

    .line 253
    .line 254
    new-array v8, v7, [Ljava/lang/Object;

    .line 255
    .line 256
    aput-object v6, v8, v5

    .line 257
    .line 258
    invoke-virtual {v0, v1, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v0
    :try_end_6
    .catch Ljava/lang/SecurityException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 262
    move-object v9, v0

    .line 263
    goto :goto_10

    .line 264
    :catchall_5
    move-exception v0

    .line 265
    goto :goto_c

    .line 266
    :catch_0
    move-exception v0

    .line 267
    goto :goto_d

    .line 268
    :catch_1
    move-exception v0

    .line 269
    goto :goto_e

    .line 270
    :goto_c
    const-string v8, "getCodecStatus failed"

    .line 271
    .line 272
    invoke-static {v3, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 273
    .line 274
    .line 275
    goto :goto_f

    .line 276
    :goto_d
    invoke-virtual {v0}, Ljava/lang/reflect/InvocationTargetException;->getTargetException()Ljava/lang/Throwable;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    new-instance v8, Ljava/lang/StringBuilder;

    .line 281
    .line 282
    const-string v9, "getCodecStatus failed: "

    .line 283
    .line 284
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 295
    .line 296
    .line 297
    goto :goto_f

    .line 298
    :goto_e
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    if-nez v0, :cond_12

    .line 303
    .line 304
    const-string v0, "getCodecStatus denied"

    .line 305
    .line 306
    :cond_12
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 307
    .line 308
    .line 309
    :goto_f
    move-object v9, v4

    .line 310
    :goto_10
    if-nez v9, :cond_13

    .line 311
    .line 312
    goto/16 :goto_2a

    .line 313
    .line 314
    :cond_13
    invoke-static {v9}, Lׅ/s11;->А(Ljava/lang/Object;)Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 315
    .line 316
    .line 317
    move-result-object v10

    .line 318
    if-nez v10, :cond_14

    .line 319
    .line 320
    goto/16 :goto_2a

    .line 321
    .line 322
    :cond_14
    iget v11, v2, Lׅ/m31;->x:I

    .line 323
    .line 324
    iget v12, v2, Lׅ/m31;->y:I

    .line 325
    .line 326
    const/4 v0, 0x2

    .line 327
    const/4 v2, -0x1

    .line 328
    if-ne v12, v2, :cond_15

    .line 329
    .line 330
    const/4 v13, 0x0

    .line 331
    goto :goto_13

    .line 332
    :cond_15
    if-ne v12, v2, :cond_16

    .line 333
    .line 334
    const/4 v3, 0x0

    .line 335
    goto :goto_12

    .line 336
    :cond_16
    const/4 v3, 0x3

    .line 337
    packed-switch v12, :pswitch_data_0

    .line 338
    .line 339
    .line 340
    packed-switch v12, :pswitch_data_1

    .line 341
    .line 342
    .line 343
    const/4 v8, 0x0

    .line 344
    goto :goto_11

    .line 345
    :pswitch_0
    const/4 v8, 0x3

    .line 346
    goto :goto_11

    .line 347
    :pswitch_1
    const/16 v8, 0x8

    .line 348
    .line 349
    goto :goto_11

    .line 350
    :pswitch_2
    const/4 v8, 0x4

    .line 351
    goto :goto_11

    .line 352
    :pswitch_3
    const/4 v8, 0x2

    .line 353
    goto :goto_11

    .line 354
    :pswitch_4
    const/4 v8, 0x1

    .line 355
    :goto_11
    if-gt v8, v0, :cond_17

    .line 356
    .line 357
    const/16 v3, 0x10

    .line 358
    .line 359
    goto :goto_12

    .line 360
    :cond_17
    if-ne v8, v3, :cond_18

    .line 361
    .line 362
    const/16 v3, 0x18

    .line 363
    .line 364
    goto :goto_12

    .line 365
    :cond_18
    const/16 v3, 0x20

    .line 366
    .line 367
    :goto_12
    move v13, v3

    .line 368
    :goto_13
    new-instance v8, Lׅ/sb;

    .line 369
    .line 370
    invoke-direct/range {v8 .. v13}, Lׅ/sb;-><init>(Ljava/lang/Object;Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;III)V

    .line 371
    .line 372
    .line 373
    new-instance v3, Lkotlin/jvm/internal/Ref$IntRef;

    .line 374
    .line 375
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 376
    .line 377
    .line 378
    const/4 v9, 0x0

    .line 379
    :goto_14
    const/4 v12, 0x6

    .line 380
    if-ge v9, v12, :cond_1a

    .line 381
    .line 382
    invoke-static {v9}, Lׅ/yn1;->Н(I)I

    .line 383
    .line 384
    .line 385
    move-result v13

    .line 386
    if-ne v13, v11, :cond_19

    .line 387
    .line 388
    goto :goto_15

    .line 389
    :cond_19
    add-int/lit8 v9, v9, 0x1

    .line 390
    .line 391
    goto :goto_14

    .line 392
    :cond_1a
    const/4 v9, -0x1

    .line 393
    :goto_15
    if-ltz v9, :cond_1b

    .line 394
    .line 395
    invoke-static {v3, v8, v9}, Lׅ/vb;->A(Lkotlin/jvm/internal/Ref$IntRef;Lׅ/sb;I)Lׅ/tb;

    .line 396
    .line 397
    .line 398
    move-result-object v9

    .line 399
    if-eqz v9, :cond_1b

    .line 400
    .line 401
    move-object/from16 v16, v4

    .line 402
    .line 403
    goto/16 :goto_1c

    .line 404
    .line 405
    :cond_1b
    const/4 v9, 0x5

    .line 406
    if-eqz p3, :cond_24

    .line 407
    .line 408
    const/4 v13, 0x0

    .line 409
    :goto_16
    const v14, 0xac44

    .line 410
    .line 411
    .line 412
    const v15, 0xbb80

    .line 413
    .line 414
    .line 415
    if-ge v13, v12, :cond_1f

    .line 416
    .line 417
    move-object/from16 v16, v4

    .line 418
    .line 419
    invoke-static {v13}, Lׅ/yn1;->Н(I)I

    .line 420
    .line 421
    .line 422
    move-result v4

    .line 423
    if-le v4, v11, :cond_1e

    .line 424
    .line 425
    rem-int v17, v11, v14

    .line 426
    .line 427
    if-nez v17, :cond_1c

    .line 428
    .line 429
    rem-int v14, v4, v14

    .line 430
    .line 431
    if-eqz v14, :cond_1d

    .line 432
    .line 433
    :cond_1c
    rem-int v14, v11, v15

    .line 434
    .line 435
    if-nez v14, :cond_1e

    .line 436
    .line 437
    rem-int/2addr v4, v15

    .line 438
    if-nez v4, :cond_1e

    .line 439
    .line 440
    :cond_1d
    invoke-static {v3, v8, v13}, Lׅ/vb;->A(Lkotlin/jvm/internal/Ref$IntRef;Lׅ/sb;I)Lׅ/tb;

    .line 441
    .line 442
    .line 443
    move-result-object v4

    .line 444
    if-eqz v4, :cond_1e

    .line 445
    .line 446
    move-object v13, v4

    .line 447
    goto :goto_18

    .line 448
    :cond_1e
    add-int/lit8 v13, v13, 0x1

    .line 449
    .line 450
    move-object/from16 v4, v16

    .line 451
    .line 452
    goto :goto_16

    .line 453
    :cond_1f
    move-object/from16 v16, v4

    .line 454
    .line 455
    const/4 v4, 0x5

    .line 456
    :goto_17
    if-ge v2, v4, :cond_23

    .line 457
    .line 458
    invoke-static {v4}, Lׅ/yn1;->Н(I)I

    .line 459
    .line 460
    .line 461
    move-result v13

    .line 462
    if-ge v13, v11, :cond_22

    .line 463
    .line 464
    rem-int v17, v11, v14

    .line 465
    .line 466
    if-nez v17, :cond_20

    .line 467
    .line 468
    rem-int v17, v13, v14

    .line 469
    .line 470
    if-eqz v17, :cond_21

    .line 471
    .line 472
    :cond_20
    rem-int v17, v11, v15

    .line 473
    .line 474
    if-nez v17, :cond_22

    .line 475
    .line 476
    rem-int/2addr v13, v15

    .line 477
    if-nez v13, :cond_22

    .line 478
    .line 479
    :cond_21
    invoke-static {v3, v8, v4}, Lׅ/vb;->A(Lkotlin/jvm/internal/Ref$IntRef;Lׅ/sb;I)Lׅ/tb;

    .line 480
    .line 481
    .line 482
    move-result-object v13

    .line 483
    if-eqz v13, :cond_22

    .line 484
    .line 485
    goto :goto_18

    .line 486
    :cond_22
    add-int/lit8 v4, v4, -0x1

    .line 487
    .line 488
    goto :goto_17

    .line 489
    :cond_23
    move-object/from16 v13, v16

    .line 490
    .line 491
    :goto_18
    if-eqz v13, :cond_25

    .line 492
    .line 493
    :goto_19
    move-object v9, v13

    .line 494
    goto :goto_1c

    .line 495
    :cond_24
    move-object/from16 v16, v4

    .line 496
    .line 497
    :cond_25
    const/4 v4, 0x0

    .line 498
    :goto_1a
    if-ge v4, v12, :cond_27

    .line 499
    .line 500
    invoke-static {v4}, Lׅ/yn1;->Н(I)I

    .line 501
    .line 502
    .line 503
    move-result v13

    .line 504
    if-le v13, v11, :cond_26

    .line 505
    .line 506
    invoke-static {v3, v8, v4}, Lׅ/vb;->A(Lkotlin/jvm/internal/Ref$IntRef;Lׅ/sb;I)Lׅ/tb;

    .line 507
    .line 508
    .line 509
    move-result-object v13

    .line 510
    if-eqz v13, :cond_26

    .line 511
    .line 512
    goto :goto_19

    .line 513
    :cond_26
    add-int/lit8 v4, v4, 0x1

    .line 514
    .line 515
    goto :goto_1a

    .line 516
    :cond_27
    :goto_1b
    if-ge v2, v9, :cond_29

    .line 517
    .line 518
    invoke-static {v9}, Lׅ/yn1;->Н(I)I

    .line 519
    .line 520
    .line 521
    move-result v4

    .line 522
    if-ge v4, v11, :cond_28

    .line 523
    .line 524
    invoke-static {v3, v8, v9}, Lׅ/vb;->A(Lkotlin/jvm/internal/Ref$IntRef;Lׅ/sb;I)Lׅ/tb;

    .line 525
    .line 526
    .line 527
    move-result-object v4

    .line 528
    if-eqz v4, :cond_28

    .line 529
    .line 530
    move-object v9, v4

    .line 531
    goto :goto_1c

    .line 532
    :cond_28
    add-int/lit8 v9, v9, -0x1

    .line 533
    .line 534
    goto :goto_1b

    .line 535
    :cond_29
    move-object/from16 v9, v16

    .line 536
    .line 537
    :goto_1c
    if-nez v9, :cond_2a

    .line 538
    .line 539
    goto/16 :goto_2a

    .line 540
    .line 541
    :cond_2a
    :try_start_7
    invoke-virtual {v6}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 545
    goto :goto_1d

    .line 546
    :catchall_6
    move-object/from16 v2, v16

    .line 547
    .line 548
    :goto_1d
    sget-object v3, Lׅ/kx;->B:Lׅ/kx;

    .line 549
    .line 550
    iget v4, v10, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->B:I

    .line 551
    .line 552
    monitor-enter v3

    .line 553
    :try_start_8
    sget-object v8, Lׅ/kx;->A:Lׅ/qb;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_7

    .line 554
    .line 555
    if-nez v8, :cond_2b

    .line 556
    .line 557
    monitor-exit v3

    .line 558
    :goto_1e
    move-object/from16 v8, v16

    .line 559
    .line 560
    goto :goto_22

    .line 561
    :cond_2b
    :try_start_9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 562
    .line 563
    .line 564
    move-result-wide v11

    .line 565
    iget-wide v13, v8, Lׅ/qb;->х:J

    .line 566
    .line 567
    sub-long/2addr v11, v13

    .line 568
    const-wide/16 v13, 0x1388

    .line 569
    .line 570
    cmp-long v15, v11, v13

    .line 571
    .line 572
    if-lez v15, :cond_2c

    .line 573
    .line 574
    const/4 v11, 0x1

    .line 575
    goto :goto_1f

    .line 576
    :cond_2c
    const/4 v11, 0x0

    .line 577
    :goto_1f
    if-eqz v11, :cond_2e

    .line 578
    .line 579
    sget-object v4, Lׅ/kx;->A:Lׅ/qb;

    .line 580
    .line 581
    if-ne v4, v8, :cond_2d

    .line 582
    .line 583
    sput-object v16, Lׅ/kx;->A:Lׅ/qb;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 584
    .line 585
    goto :goto_20

    .line 586
    :catchall_7
    move-exception v0

    .line 587
    move-object/from16 v17, v3

    .line 588
    .line 589
    goto/16 :goto_29

    .line 590
    .line 591
    :cond_2d
    :goto_20
    monitor-exit v3

    .line 592
    goto :goto_1e

    .line 593
    :cond_2e
    :try_start_a
    iget-object v11, v8, Lׅ/qb;->В:Ljava/lang/String;

    .line 594
    .line 595
    invoke-static {v11, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 596
    .line 597
    .line 598
    move-result v11

    .line 599
    if-eqz v11, :cond_30

    .line 600
    .line 601
    iget v11, v8, Lׅ/qb;->B:I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 602
    .line 603
    if-eq v11, v4, :cond_2f

    .line 604
    .line 605
    goto :goto_21

    .line 606
    :cond_2f
    monitor-exit v3

    .line 607
    goto :goto_22

    .line 608
    :cond_30
    :goto_21
    monitor-exit v3

    .line 609
    goto :goto_1e

    .line 610
    :goto_22
    if-eqz v8, :cond_31

    .line 611
    .line 612
    iget v4, v10, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 613
    .line 614
    iget v11, v8, Lׅ/qb;->А:I

    .line 615
    .line 616
    if-ne v4, v11, :cond_31

    .line 617
    .line 618
    iget v4, v10, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 619
    .line 620
    iget v11, v8, Lׅ/qb;->A:I

    .line 621
    .line 622
    if-ne v4, v11, :cond_31

    .line 623
    .line 624
    invoke-virtual {v3, v8}, Lׅ/kx;->A(Lׅ/qb;)V

    .line 625
    .line 626
    .line 627
    move-object/from16 v4, v16

    .line 628
    .line 629
    goto :goto_23

    .line 630
    :cond_31
    move-object v4, v8

    .line 631
    :goto_23
    iget v8, v10, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->X:I

    .line 632
    .line 633
    iget v11, v9, Lׅ/tb;->B:I

    .line 634
    .line 635
    if-ne v8, v11, :cond_32

    .line 636
    .line 637
    iget v8, v10, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->x:I

    .line 638
    .line 639
    iget v12, v9, Lׅ/tb;->A:I

    .line 640
    .line 641
    if-ne v8, v12, :cond_32

    .line 642
    .line 643
    const/4 v8, 0x1

    .line 644
    goto :goto_24

    .line 645
    :cond_32
    const/4 v8, 0x0

    .line 646
    :goto_24
    if-eqz v4, :cond_33

    .line 647
    .line 648
    iget v12, v4, Lׅ/qb;->А:I

    .line 649
    .line 650
    if-ne v12, v11, :cond_33

    .line 651
    .line 652
    iget v11, v4, Lׅ/qb;->A:I

    .line 653
    .line 654
    iget v12, v9, Lׅ/tb;->A:I

    .line 655
    .line 656
    if-ne v11, v12, :cond_33

    .line 657
    .line 658
    goto/16 :goto_2a

    .line 659
    .line 660
    :cond_33
    if-eqz v8, :cond_34

    .line 661
    .line 662
    if-nez v4, :cond_34

    .line 663
    .line 664
    goto/16 :goto_2a

    .line 665
    .line 666
    :cond_34
    :try_start_b
    sget-object v4, Lׅ/vb;->А:Lkotlin/Lazy;

    .line 667
    .line 668
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 669
    .line 670
    .line 671
    move-result-object v4

    .line 672
    check-cast v4, Ljava/lang/reflect/Method;

    .line 673
    .line 674
    iget-boolean v8, v9, Lׅ/tb;->Х:Z

    .line 675
    .line 676
    if-eqz v8, :cond_35

    .line 677
    .line 678
    iget-boolean v8, v9, Lׅ/tb;->X:Z

    .line 679
    .line 680
    if-eqz v8, :cond_35

    .line 681
    .line 682
    const/16 v22, 0x1

    .line 683
    .line 684
    goto :goto_25

    .line 685
    :cond_35
    const/16 v22, 0x0

    .line 686
    .line 687
    :goto_25
    iget-object v8, v9, Lׅ/tb;->х:Ljava/lang/Object;

    .line 688
    .line 689
    new-array v0, v0, [Ljava/lang/Object;

    .line 690
    .line 691
    aput-object v6, v0, v5

    .line 692
    .line 693
    aput-object v8, v0, v7

    .line 694
    .line 695
    invoke-virtual {v4, v1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 696
    .line 697
    .line 698
    iget v0, v10, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->B:I

    .line 699
    .line 700
    iget v1, v9, Lׅ/tb;->B:I

    .line 701
    .line 702
    iget v4, v9, Lׅ/tb;->A:I

    .line 703
    .line 704
    move/from16 v19, v0

    .line 705
    .line 706
    move/from16 v20, v1

    .line 707
    .line 708
    move-object/from16 v18, v2

    .line 709
    .line 710
    move-object/from16 v17, v3

    .line 711
    .line 712
    move/from16 v21, v4

    .line 713
    .line 714
    invoke-virtual/range {v17 .. v22}, Lׅ/kx;->B(Ljava/lang/String;IIIZ)V

    .line 715
    .line 716
    .line 717
    const-string v0, "BTCodecParameters"

    .line 718
    .line 719
    iget v1, v9, Lׅ/tb;->В:I

    .line 720
    .line 721
    iget-boolean v2, v9, Lׅ/tb;->Х:Z

    .line 722
    .line 723
    iget v3, v9, Lׅ/tb;->А:I

    .line 724
    .line 725
    iget-boolean v4, v9, Lׅ/tb;->X:Z

    .line 726
    .line 727
    iget-object v5, v9, Lׅ/tb;->х:Ljava/lang/Object;

    .line 728
    .line 729
    new-instance v6, Ljava/lang/StringBuilder;

    .line 730
    .line 731
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 732
    .line 733
    .line 734
    const-string v7, "Requested codec sample rate="

    .line 735
    .line 736
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 737
    .line 738
    .line 739
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 740
    .line 741
    .line 742
    const-string v1, " exact="

    .line 743
    .line 744
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 745
    .line 746
    .line 747
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 748
    .line 749
    .line 750
    const-string v1, " bits="

    .line 751
    .line 752
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 753
    .line 754
    .line 755
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 756
    .line 757
    .line 758
    const-string v1, " bitsExact="

    .line 759
    .line 760
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 761
    .line 762
    .line 763
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 764
    .line 765
    .line 766
    const-string v1, " config="

    .line 767
    .line 768
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 769
    .line 770
    .line 771
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 772
    .line 773
    .line 774
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 775
    .line 776
    .line 777
    move-result-object v1

    .line 778
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_b
    .catch Ljava/lang/SecurityException; {:try_start_b .. :try_end_b} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_b .. :try_end_b} :catch_2
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    .line 779
    .line 780
    .line 781
    goto :goto_2a

    .line 782
    :catchall_8
    move-exception v0

    .line 783
    goto :goto_26

    .line 784
    :catch_2
    move-exception v0

    .line 785
    goto :goto_27

    .line 786
    :catch_3
    move-exception v0

    .line 787
    goto :goto_28

    .line 788
    :goto_26
    const-string v1, "BTCodecParameters"

    .line 789
    .line 790
    const-string v2, "setCodecConfigPreference failed"

    .line 791
    .line 792
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 793
    .line 794
    .line 795
    goto :goto_2a

    .line 796
    :goto_27
    const-string v1, "BTCodecParameters"

    .line 797
    .line 798
    invoke-virtual {v0}, Ljava/lang/reflect/InvocationTargetException;->getTargetException()Ljava/lang/Throwable;

    .line 799
    .line 800
    .line 801
    move-result-object v0

    .line 802
    new-instance v2, Ljava/lang/StringBuilder;

    .line 803
    .line 804
    const-string v3, "setCodecConfigPreference failed: "

    .line 805
    .line 806
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 807
    .line 808
    .line 809
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 810
    .line 811
    .line 812
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 813
    .line 814
    .line 815
    move-result-object v0

    .line 816
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 817
    .line 818
    .line 819
    goto :goto_2a

    .line 820
    :goto_28
    const-string v1, "BTCodecParameters"

    .line 821
    .line 822
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 823
    .line 824
    .line 825
    move-result-object v0

    .line 826
    if-nez v0, :cond_36

    .line 827
    .line 828
    const-string v0, "setCodecConfigPreference denied"

    .line 829
    .line 830
    :cond_36
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 831
    .line 832
    .line 833
    goto :goto_2a

    .line 834
    :goto_29
    :try_start_c
    monitor-exit v17
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_9

    .line 835
    throw v0

    .line 836
    :catchall_9
    move-exception v0

    .line 837
    goto :goto_29

    .line 838
    :catch_4
    move-exception v0

    .line 839
    const-string v1, "BTCodecParameters"

    .line 840
    .line 841
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 842
    .line 843
    .line 844
    move-result-object v0

    .line 845
    if-nez v0, :cond_37

    .line 846
    .line 847
    const-string v0, "A2DP connected devices denied"

    .line 848
    .line 849
    :cond_37
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 850
    .line 851
    .line 852
    :cond_38
    :goto_2a
    return-void

    .line 853
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    :pswitch_data_1
    .packed-switch 0x13
        :pswitch_2
        :pswitch_0
        :pswitch_2
        :pswitch_0
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_4
    .end packed-switch
.end method

.method public static final Х(Lkotlin/jvm/internal/Ref$IntRef;Lׅ/sb;III)Lׅ/tb;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    shl-int v1, v0, p4

    .line 3
    .line 4
    iget v2, p0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 5
    .line 6
    and-int v3, v2, v1

    .line 7
    .line 8
    if-eqz v3, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return-object p0

    .line 12
    :cond_0
    or-int/2addr v1, v2

    .line 13
    iput v1, p0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 14
    .line 15
    sget-object p0, Lׅ/yn1;->A:[I

    .line 16
    .line 17
    mul-int/lit8 p4, p4, 0x2

    .line 18
    .line 19
    aget v1, p0, p4

    .line 20
    .line 21
    add-int/2addr p4, v0

    .line 22
    aget p0, p0, p4

    .line 23
    .line 24
    invoke-static {p1, p2, p3, v1, p0}, Lׅ/vb;->х(Lׅ/sb;IIII)Lׅ/tb;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static х(Lׅ/sb;IIII)Lׅ/tb;
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p2

    .line 4
    .line 5
    move/from16 v4, p4

    .line 6
    .line 7
    iget-object v0, v1, Lׅ/sb;->X:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v3, v0

    .line 10
    check-cast v3, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;

    .line 11
    .line 12
    const-string v5, "BTCodecParameters"

    .line 13
    .line 14
    const/4 v7, 0x1

    .line 15
    :try_start_0
    sget-object v0, Lׅ/vb;->х:Ljava/lang/reflect/Constructor;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 16
    .line 17
    const/16 v9, 0x8

    .line 18
    .line 19
    const/4 v10, 0x7

    .line 20
    const/4 v11, 0x6

    .line 21
    const/4 v12, 0x5

    .line 22
    const/4 v13, 0x4

    .line 23
    const/4 v14, 0x3

    .line 24
    const/4 v15, 0x2

    .line 25
    const/16 v16, 0x0

    .line 26
    .line 27
    const/16 v6, 0x9

    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    :try_start_1
    sget-object v0, Lׅ/vb;->В:Lkotlin/Lazy;

    .line 32
    .line 33
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 38
    .line 39
    const/16 v17, 0x0

    .line 40
    .line 41
    :try_start_2
    new-array v8, v6, [Ljava/lang/Class;

    .line 42
    .line 43
    sget-object v18, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 44
    .line 45
    aput-object v18, v8, v16

    .line 46
    .line 47
    aput-object v18, v8, v7

    .line 48
    .line 49
    aput-object v18, v8, v15

    .line 50
    .line 51
    aput-object v18, v8, v14

    .line 52
    .line 53
    aput-object v18, v8, v13

    .line 54
    .line 55
    sget-object v18, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 56
    .line 57
    aput-object v18, v8, v12

    .line 58
    .line 59
    aput-object v18, v8, v11

    .line 60
    .line 61
    aput-object v18, v8, v10

    .line 62
    .line 63
    aput-object v18, v8, v9

    .line 64
    .line 65
    invoke-virtual {v0, v8}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sput-object v0, Lׅ/vb;->х:Ljava/lang/reflect/Constructor;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catchall_0
    move-exception v0

    .line 73
    goto :goto_3

    .line 74
    :catchall_1
    move-exception v0

    .line 75
    goto :goto_2

    .line 76
    :cond_0
    const/16 v17, 0x0

    .line 77
    .line 78
    :goto_0
    :try_start_3
    iget v8, v3, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->B:I

    .line 79
    .line 80
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    const/16 v18, 0x8

    .line 85
    .line 86
    iget v9, v3, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->A:I

    .line 87
    .line 88
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v19

    .line 96
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v20

    .line 100
    const/16 v21, 0x7

    .line 101
    .line 102
    iget v10, v3, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->y:I

    .line 103
    .line 104
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v10

    .line 108
    const/16 v22, 0x6

    .line 109
    .line 110
    const/16 v23, 0x5

    .line 111
    .line 112
    iget-wide v11, v3, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->K:J

    .line 113
    .line 114
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 115
    .line 116
    .line 117
    move-result-object v11

    .line 118
    const/4 v12, 0x4

    .line 119
    const/16 v24, 0x3

    .line 120
    .line 121
    iget-wide v13, v3, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->H:J

    .line 122
    .line 123
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 124
    .line 125
    .line 126
    move-result-object v13

    .line 127
    move-object/from16 v25, v13

    .line 128
    .line 129
    const/4 v14, 0x4

    .line 130
    iget-wide v12, v3, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->Р:J

    .line 131
    .line 132
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 133
    .line 134
    .line 135
    move-result-object v12

    .line 136
    const/4 v13, 0x2

    .line 137
    const/16 v26, 0x4

    .line 138
    .line 139
    iget-wide v14, v3, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->P:J

    .line 140
    .line 141
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 142
    .line 143
    .line 144
    move-result-object v14

    .line 145
    new-array v6, v6, [Ljava/lang/Object;

    .line 146
    .line 147
    aput-object v8, v6, v16

    .line 148
    .line 149
    aput-object v9, v6, v7

    .line 150
    .line 151
    aput-object v19, v6, v13

    .line 152
    .line 153
    aput-object v20, v6, v24

    .line 154
    .line 155
    aput-object v10, v6, v26

    .line 156
    .line 157
    aput-object v11, v6, v23

    .line 158
    .line 159
    aput-object v25, v6, v22

    .line 160
    .line 161
    aput-object v12, v6, v21

    .line 162
    .line 163
    aput-object v14, v6, v18

    .line 164
    .line 165
    invoke-virtual {v0, v6}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 169
    move-object v5, v0

    .line 170
    goto :goto_4

    .line 171
    :catchall_2
    move-exception v0

    .line 172
    const-string v6, "Failed to build BluetoothCodecConfig"

    .line 173
    .line 174
    invoke-static {v5, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 175
    .line 176
    .line 177
    :goto_1
    move-object/from16 v5, v17

    .line 178
    .line 179
    goto :goto_4

    .line 180
    :catchall_3
    move-exception v0

    .line 181
    const/16 v16, 0x0

    .line 182
    .line 183
    :goto_2
    const/16 v17, 0x0

    .line 184
    .line 185
    :goto_3
    const-string v6, "BluetoothCodecConfig constructor is not available"

    .line 186
    .line 187
    invoke-static {v5, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 188
    .line 189
    .line 190
    goto :goto_1

    .line 191
    :goto_4
    if-nez v5, :cond_1

    .line 192
    .line 193
    goto/16 :goto_d

    .line 194
    .line 195
    :cond_1
    iget v0, v1, Lׅ/sb;->В:I

    .line 196
    .line 197
    move/from16 v6, p1

    .line 198
    .line 199
    if-ne v6, v0, :cond_2

    .line 200
    .line 201
    const/4 v6, 0x1

    .line 202
    goto :goto_5

    .line 203
    :cond_2
    const/4 v6, 0x0

    .line 204
    :goto_5
    iget v0, v1, Lׅ/sb;->B:I

    .line 205
    .line 206
    const/4 v8, -0x1

    .line 207
    if-eq v0, v8, :cond_4

    .line 208
    .line 209
    iget v0, v1, Lׅ/sb;->А:I

    .line 210
    .line 211
    move/from16 v8, p3

    .line 212
    .line 213
    if-ne v8, v0, :cond_3

    .line 214
    .line 215
    goto :goto_6

    .line 216
    :cond_3
    const/4 v0, 0x0

    .line 217
    goto :goto_7

    .line 218
    :cond_4
    move/from16 v8, p3

    .line 219
    .line 220
    :goto_6
    const/4 v0, 0x1

    .line 221
    :goto_7
    iget-object v9, v1, Lׅ/sb;->х:Ljava/lang/Object;

    .line 222
    .line 223
    invoke-interface {v9}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v9

    .line 227
    check-cast v9, Ljava/lang/reflect/Method;

    .line 228
    .line 229
    if-eqz v9, :cond_6

    .line 230
    .line 231
    :try_start_4
    iget-object v10, v1, Lׅ/sb;->A:Ljava/lang/Object;

    .line 232
    .line 233
    new-array v11, v7, [Ljava/lang/Object;

    .line 234
    .line 235
    aput-object v5, v11, v16

    .line 236
    .line 237
    invoke-virtual {v9, v10, v11}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v9

    .line 241
    instance-of v10, v9, Ljava/lang/Boolean;

    .line 242
    .line 243
    if-eqz v10, :cond_5

    .line 244
    .line 245
    check-cast v9, Ljava/lang/Boolean;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 246
    .line 247
    goto/16 :goto_c

    .line 248
    .line 249
    :cond_5
    :goto_8
    move-object/from16 v9, v17

    .line 250
    .line 251
    goto/16 :goto_c

    .line 252
    .line 253
    :catchall_4
    nop

    .line 254
    :cond_6
    if-eqz v2, :cond_d

    .line 255
    .line 256
    add-int/lit8 v9, v2, -0x1

    .line 257
    .line 258
    and-int/2addr v9, v2

    .line 259
    if-nez v9, :cond_d

    .line 260
    .line 261
    if-eqz v4, :cond_d

    .line 262
    .line 263
    add-int/lit8 v9, v4, -0x1

    .line 264
    .line 265
    and-int/2addr v9, v4

    .line 266
    if-nez v9, :cond_d

    .line 267
    .line 268
    iget v9, v3, Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;->y:I

    .line 269
    .line 270
    if-eqz v9, :cond_d

    .line 271
    .line 272
    add-int/lit8 v10, v9, -0x1

    .line 273
    .line 274
    and-int/2addr v9, v10

    .line 275
    if-nez v9, :cond_d

    .line 276
    .line 277
    iget-object v1, v1, Lׅ/sb;->Х:Ljava/lang/Object;

    .line 278
    .line 279
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    if-nez v1, :cond_7

    .line 284
    .line 285
    goto :goto_8

    .line 286
    :cond_7
    instance-of v9, v1, [Ljava/lang/Object;

    .line 287
    .line 288
    if-eqz v9, :cond_a

    .line 289
    .line 290
    const/4 v9, 0x0

    .line 291
    :goto_9
    move-object v10, v1

    .line 292
    check-cast v10, [Ljava/lang/Object;

    .line 293
    .line 294
    array-length v11, v10

    .line 295
    if-ge v9, v11, :cond_9

    .line 296
    .line 297
    aget-object v10, v10, v9

    .line 298
    .line 299
    invoke-static {v10, v3, v2, v4}, Lׅ/vb;->А(Ljava/lang/Object;Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;II)Z

    .line 300
    .line 301
    .line 302
    move-result v10

    .line 303
    if-eqz v10, :cond_8

    .line 304
    .line 305
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 306
    .line 307
    :goto_a
    move-object v9, v1

    .line 308
    goto :goto_c

    .line 309
    :cond_8
    add-int/lit8 v9, v9, 0x1

    .line 310
    .line 311
    goto :goto_9

    .line 312
    :cond_9
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 313
    .line 314
    goto :goto_a

    .line 315
    :cond_a
    instance-of v9, v1, Ljava/util/List;

    .line 316
    .line 317
    if-eqz v9, :cond_5

    .line 318
    .line 319
    check-cast v1, Ljava/util/List;

    .line 320
    .line 321
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 322
    .line 323
    .line 324
    move-result v9

    .line 325
    const/4 v10, 0x0

    .line 326
    :goto_b
    if-ge v10, v9, :cond_c

    .line 327
    .line 328
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v11

    .line 332
    invoke-static {v11, v3, v2, v4}, Lׅ/vb;->А(Ljava/lang/Object;Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;II)Z

    .line 333
    .line 334
    .line 335
    move-result v11

    .line 336
    if-eqz v11, :cond_b

    .line 337
    .line 338
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 339
    .line 340
    goto :goto_a

    .line 341
    :cond_b
    add-int/lit8 v10, v10, 0x1

    .line 342
    .line 343
    goto :goto_b

    .line 344
    :cond_c
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 345
    .line 346
    goto :goto_a

    .line 347
    :cond_d
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 348
    .line 349
    goto :goto_a

    .line 350
    :goto_c
    if-nez v9, :cond_e

    .line 351
    .line 352
    if-eqz v6, :cond_e

    .line 353
    .line 354
    if-eqz v0, :cond_e

    .line 355
    .line 356
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 357
    .line 358
    const/16 v3, 0x1d

    .line 359
    .line 360
    if-gt v1, v3, :cond_e

    .line 361
    .line 362
    const/16 v16, 0x1

    .line 363
    .line 364
    :cond_e
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 365
    .line 366
    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    if-nez v1, :cond_f

    .line 371
    .line 372
    if-eqz v16, :cond_10

    .line 373
    .line 374
    :cond_f
    move v7, v0

    .line 375
    goto :goto_e

    .line 376
    :cond_10
    :goto_d
    return-object v17

    .line 377
    :goto_e
    new-instance v0, Lׅ/tb;

    .line 378
    .line 379
    move/from16 v1, p1

    .line 380
    .line 381
    move v3, v8

    .line 382
    invoke-direct/range {v0 .. v7}, Lׅ/tb;-><init>(IIIILjava/lang/Object;ZZ)V

    .line 383
    .line 384
    .line 385
    return-object v0
.end method
