.class public final Lׅ/yw;
.super Lׅ/xw;
.source "_"


# static fields
.field public static final К:Lׅ/cx0;


# instance fields
.field public A:Lׅ/qe0;

.field public B:Lׅ/zs;

.field public final X:Ljava/util/ArrayList;

.field public x:Ljava/nio/ByteBuffer;

.field public final y:Ljava/util/Random;

.field public final А:Ljava/util/ArrayList;

.field public Х:Lׅ/yp;

.field public final у:I

.field public final х:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lׅ/tn0;->В:I

    .line 2
    .line 3
    const-class v0, Lׅ/yw;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lׅ/tn0;->B(Ljava/lang/String;)Lׅ/cx0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lׅ/yw;->К:Lׅ/cx0;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/List;I)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lׅ/xw;->В:I

    .line 6
    .line 7
    new-instance v1, Lׅ/zs;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lׅ/yw;->B:Lׅ/zs;

    .line 13
    .line 14
    new-instance v1, Ljava/util/Random;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lׅ/yw;->y:Ljava/util/Random;

    .line 20
    .line 21
    if-eqz p1, :cond_3

    .line 22
    .line 23
    if-eqz p2, :cond_3

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    if-lt p3, v1, :cond_3

    .line 27
    .line 28
    new-instance v2, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 35
    .line 36
    .line 37
    iput-object v2, p0, Lׅ/yw;->А:Ljava/util/ArrayList;

    .line 38
    .line 39
    new-instance v2, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 46
    .line 47
    .line 48
    iput-object v2, p0, Lׅ/yw;->х:Ljava/util/ArrayList;

    .line 49
    .line 50
    new-instance v2, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v2, p0, Lׅ/yw;->X:Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_1

    .line 66
    .line 67
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    check-cast v3, Lׅ/zs;

    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const-class v4, Lׅ/zs;

    .line 78
    .line 79
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-eqz v3, :cond_0

    .line 84
    .line 85
    const/4 v0, 0x1

    .line 86
    goto :goto_0

    .line 87
    :cond_1
    iget-object v1, p0, Lׅ/yw;->А:Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 90
    .line 91
    .line 92
    if-nez v0, :cond_2

    .line 93
    .line 94
    iget-object p1, p0, Lׅ/yw;->А:Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    iget-object v1, p0, Lׅ/yw;->B:Lׅ/zs;

    .line 101
    .line 102
    invoke-virtual {p1, v0, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :cond_2
    iget-object p1, p0, Lׅ/yw;->х:Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 108
    .line 109
    .line 110
    iput p3, p0, Lׅ/yw;->у:I

    .line 111
    .line 112
    return-void

    .line 113
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 114
    .line 115
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 116
    .line 117
    .line 118
    throw p1
.end method

.method public static К(Lׅ/p92;Ljava/lang/RuntimeException;)V
    .locals 2

    .line 1
    sget-object v0, Lׅ/yw;->К:Lׅ/cx0;

    .line 2
    .line 3
    const-string v1, "Runtime exception during onWebsocketMessage"

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lׅ/cx0;->B(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lׅ/p92;->А:Lׅ/u92;

    .line 9
    .line 10
    check-cast p0, Lׅ/dk;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    const-string p0, "CcWSServer"

    .line 16
    .line 17
    const-string v0, ""

    .line 18
    .line 19
    invoke-static {p0, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static р(II)V
    .locals 0

    .line 1
    if-lt p0, p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-object p0, Lׅ/yw;->К:Lׅ/cx0;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    new-instance p0, Lׅ/mf0;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lׅ/mf0;-><init>(I)V

    .line 12
    .line 13
    .line 14
    throw p0
.end method


# virtual methods
.method public final H(Ljava/nio/ByteBuffer;)Ljava/util/List;
    .locals 7

    .line 1
    :goto_0
    new-instance v0, Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/yw;->x:Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    const-string v2, "Negative count"

    .line 9
    .line 10
    const/16 v3, 0x3ea

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    :try_start_0
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->mark()Ljava/nio/Buffer;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v4, p0, Lׅ/yw;->x:Ljava/nio/ByteBuffer;

    .line 22
    .line 23
    invoke-virtual {v4}, Ljava/nio/Buffer;->remaining()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-le v4, v1, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lׅ/yw;->x:Ljava/nio/ByteBuffer;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    invoke-virtual {v0, v4, v5, v1}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    add-int/2addr v0, v1

    .line 47
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 48
    .line 49
    .line 50
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 51
    .line 52
    return-object p1

    .line 53
    :catch_0
    move-exception v0

    .line 54
    goto :goto_1

    .line 55
    :cond_0
    iget-object v1, p0, Lׅ/yw;->x:Ljava/nio/ByteBuffer;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    invoke-virtual {v1, v5, v6, v4}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    add-int/2addr v1, v4

    .line 73
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 74
    .line 75
    .line 76
    iget-object v1, p0, Lׅ/yw;->x:Ljava/nio/ByteBuffer;

    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const/4 v4, 0x0

    .line 83
    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Ljava/nio/ByteBuffer;

    .line 88
    .line 89
    invoke-virtual {p0, v1}, Lׅ/yw;->Р(Ljava/nio/ByteBuffer;)Lׅ/yp;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    const/4 v1, 0x0

    .line 97
    iput-object v1, p0, Lׅ/yw;->x:Ljava/nio/ByteBuffer;
    :try_end_0
    .catch Lׅ/mf0; {:try_start_0 .. :try_end_0} :catch_0

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :goto_1
    iget v0, v0, Lׅ/mf0;->B:I

    .line 101
    .line 102
    if-ltz v0, :cond_1

    .line 103
    .line 104
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    iget-object v1, p0, Lׅ/yw;->x:Ljava/nio/ByteBuffer;

    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 111
    .line 112
    .line 113
    iget-object v1, p0, Lׅ/yw;->x:Ljava/nio/ByteBuffer;

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 116
    .line 117
    .line 118
    iput-object v0, p0, Lׅ/yw;->x:Ljava/nio/ByteBuffer;

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_1
    new-instance p1, Lׅ/hh0;

    .line 122
    .line 123
    invoke-direct {p1, v3, v2}, Lׅ/hh0;-><init>(ILjava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw p1

    .line 127
    :cond_2
    :goto_2
    invoke-virtual {p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-eqz v1, :cond_4

    .line 132
    .line 133
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->mark()Ljava/nio/Buffer;

    .line 134
    .line 135
    .line 136
    :try_start_1
    invoke-virtual {p0, p1}, Lׅ/yw;->Р(Ljava/nio/ByteBuffer;)Lׅ/yp;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {v0, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Lׅ/mf0; {:try_start_1 .. :try_end_1} :catch_1

    .line 141
    .line 142
    .line 143
    goto :goto_2

    .line 144
    :catch_1
    move-exception v1

    .line 145
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->reset()Ljava/nio/Buffer;

    .line 146
    .line 147
    .line 148
    iget v1, v1, Lׅ/mf0;->B:I

    .line 149
    .line 150
    if-ltz v1, :cond_3

    .line 151
    .line 152
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    iput-object v1, p0, Lׅ/yw;->x:Ljava/nio/ByteBuffer;

    .line 157
    .line 158
    invoke-virtual {v1, p1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 159
    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_3
    new-instance p1, Lׅ/hh0;

    .line 163
    .line 164
    invoke-direct {p1, v3, v2}, Lׅ/hh0;-><init>(ILjava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw p1

    .line 168
    :cond_4
    :goto_3
    return-object v0
.end method

.method public final K(Lׅ/fb0;Lׅ/gb0;)Lׅ/gb0;
    .locals 3

    .line 1
    const-string v0, "Upgrade"

    .line 2
    .line 3
    const-string v1, "websocket"

    .line 4
    .line 5
    invoke-virtual {p2, v0, v1}, Lׅ/zt;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p1, Lׅ/zt;

    .line 9
    .line 10
    const-string v0, "Connection"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lׅ/zt;->х(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p2, v0, v1}, Lׅ/zt;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "Sec-WebSocket-Key"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lׅ/zt;->х(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v0, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"

    .line 30
    .line 31
    invoke-static {p1, v0}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    :try_start_0
    const-string v0, "SHA1"

    .line 36
    .line 37
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 38
    .line 39
    .line 40
    move-result-object v0
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_1

    .line 41
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v0, p1}, Ljava/security/MessageDigest;->digest([B)[B

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    :try_start_1
    array-length v0, p1

    .line 50
    invoke-static {p1, v0}, Lׅ/u31;->у([BI)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 54
    goto :goto_0

    .line 55
    :catch_0
    const/4 p1, 0x0

    .line 56
    :goto_0
    const-string v0, "Sec-WebSocket-Accept"

    .line 57
    .line 58
    invoke-virtual {p2, v0, p1}, Lׅ/zt;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lׅ/yw;->B:Lׅ/zs;

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    const-string p1, "Web Socket Protocol Handshake"

    .line 67
    .line 68
    iput-object p1, p2, Lׅ/gb0;->B:Ljava/lang/String;

    .line 69
    .line 70
    const-string p1, "Server"

    .line 71
    .line 72
    const-string v0, "TooTallNate Java-WebSocket"

    .line 73
    .line 74
    invoke-virtual {p2, p1, v0}, Lׅ/zt;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 82
    .line 83
    const-string v1, "EEE, dd MMM yyyy HH:mm:ss z"

    .line 84
    .line 85
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 86
    .line 87
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 88
    .line 89
    .line 90
    const-string v1, "GMT"

    .line 91
    .line 92
    invoke-static {v1}, Lj$/util/DesugarTimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {v0, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    const-string v0, "Date"

    .line 108
    .line 109
    invoke-virtual {p2, v0, p1}, Lׅ/zt;->X(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    return-object p2

    .line 113
    :catch_1
    move-exception p1

    .line 114
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 115
    .line 116
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 117
    .line 118
    .line 119
    throw p2
.end method

.method public final P(J)V
    .locals 5

    .line 1
    const-wide/32 v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    sget-object v2, Lׅ/yw;->К:Lׅ/cx0;

    .line 5
    .line 6
    cmp-long v3, p1, v0

    .line 7
    .line 8
    if-gtz v3, :cond_2

    .line 9
    .line 10
    iget v0, p0, Lׅ/yw;->у:I

    .line 11
    .line 12
    int-to-long v3, v0

    .line 13
    cmp-long v1, p1, v3

    .line 14
    .line 15
    if-gtz v1, :cond_1

    .line 16
    .line 17
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    cmp-long v3, p1, v0

    .line 20
    .line 21
    if-ltz v3, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    new-instance p1, Lׅ/uk0;

    .line 28
    .line 29
    const-string p2, "Payloadsize is to little..."

    .line 30
    .line 31
    invoke-direct {p1, p2}, Lׅ/uk0;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    new-instance p1, Lׅ/uk0;

    .line 39
    .line 40
    const-string p2, "Payload limit reached."

    .line 41
    .line 42
    invoke-direct {p1, p2, v0}, Lׅ/uk0;-><init>(Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    throw p1

    .line 46
    :cond_2
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    new-instance p1, Lׅ/uk0;

    .line 50
    .line 51
    const-string p2, "Payloadsize is to big..."

    .line 52
    .line 53
    invoke-direct {p1, p2}, Lׅ/uk0;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public final X(Ljava/nio/ByteBuffer;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/yw;->X:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/yw;->X:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    if-eqz p1, :cond_6

    .line 5
    .line 6
    const-class v0, Lׅ/yw;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    check-cast p1, Lׅ/yw;

    .line 16
    .line 17
    iget v0, p0, Lׅ/yw;->у:I

    .line 18
    .line 19
    iget v1, p1, Lׅ/yw;->у:I

    .line 20
    .line 21
    if-eq v0, v1, :cond_2

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_2
    iget-object v0, p0, Lׅ/yw;->B:Lׅ/zs;

    .line 25
    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    iget-object v1, p1, Lׅ/yw;->B:Lׅ/zs;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lׅ/zs;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_4

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_3
    iget-object v0, p1, Lׅ/yw;->B:Lׅ/zs;

    .line 38
    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_4
    iget-object v0, p0, Lׅ/yw;->A:Lׅ/qe0;

    .line 43
    .line 44
    if-eqz v0, :cond_5

    .line 45
    .line 46
    iget-object p1, p1, Lׅ/yw;->A:Lׅ/qe0;

    .line 47
    .line 48
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    return p1

    .line 53
    :cond_5
    iget-object p1, p1, Lׅ/yw;->A:Lׅ/qe0;

    .line 54
    .line 55
    if-nez p1, :cond_6

    .line 56
    .line 57
    :goto_0
    const/4 p1, 0x1

    .line 58
    return p1

    .line 59
    :cond_6
    :goto_1
    const/4 p1, 0x0

    .line 60
    return p1
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/yw;->B:Lׅ/zs;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-class v0, Lׅ/zs;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    mul-int/lit16 v0, v0, 0x3c1

    .line 14
    .line 15
    iget v1, p0, Lׅ/yw;->у:I

    .line 16
    .line 17
    ushr-int/lit8 v2, v1, 0x20

    .line 18
    .line 19
    xor-int/2addr v1, v2

    .line 20
    add-int/2addr v0, v1

    .line 21
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/xw;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lׅ/yw;->B:Lׅ/zs;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v0, " extension: "

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lׅ/yw;->B:Lׅ/zs;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    const-class v0, Lׅ/zs;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    :cond_0
    iget-object v1, p0, Lׅ/yw;->A:Lׅ/qe0;

    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    new-instance v1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v0, " protocol: "

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lׅ/yw;->A:Lׅ/qe0;

    .line 58
    .line 59
    check-cast v0, Lׅ/p91;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v0, " max frame size: "

    .line 77
    .line 78
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    iget v0, p0, Lׅ/yw;->у:I

    .line 82
    .line 83
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    return-object v0
.end method

.method public final x()V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/yw;->X:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/yw;->X:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    :goto_0
    if-ge v5, v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    add-int/lit8 v5, v5, 0x1

    .line 20
    .line 21
    check-cast v6, Ljava/nio/ByteBuffer;

    .line 22
    .line 23
    invoke-virtual {v6}, Ljava/nio/Buffer;->limit()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    int-to-long v6, v6

    .line 28
    add-long/2addr v3, v6

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    iget v0, p0, Lׅ/yw;->у:I

    .line 34
    .line 35
    int-to-long v0, v0

    .line 36
    cmp-long v2, v3, v0

    .line 37
    .line 38
    if-gtz v2, :cond_1

    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    invoke-virtual {p0}, Lׅ/yw;->y()V

    .line 42
    .line 43
    .line 44
    sget-object v0, Lׅ/yw;->К:Lׅ/cx0;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    new-instance v0, Lׅ/uk0;

    .line 50
    .line 51
    iget v1, p0, Lׅ/yw;->у:I

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lׅ/uk0;-><init>(I)V

    .line 54
    .line 55
    .line 56
    throw v0

    .line 57
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 58
    throw v1
.end method

.method public final y()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/yw;->X:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/yw;->X:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 7
    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v1

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw v1
.end method

.method public final В()Lׅ/yw;
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/yw;->А:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    :goto_0
    if-ge v4, v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    add-int/lit8 v4, v4, 0x1

    .line 21
    .line 22
    check-cast v5, Lׅ/zs;

    .line 23
    .line 24
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    new-instance v5, Lׅ/zs;

    .line 28
    .line 29
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    iget-object v2, p0, Lׅ/yw;->х:Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    :goto_1
    if-ge v3, v4, :cond_1

    .line 48
    .line 49
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    add-int/lit8 v3, v3, 0x1

    .line 54
    .line 55
    check-cast v5, Lׅ/qe0;

    .line 56
    .line 57
    check-cast v5, Lׅ/p91;

    .line 58
    .line 59
    new-instance v6, Lׅ/p91;

    .line 60
    .line 61
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    new-instance v2, Lׅ/yw;

    .line 72
    .line 73
    iget v3, p0, Lׅ/yw;->у:I

    .line 74
    .line 75
    invoke-direct {v2, v0, v1, v3}, Lׅ/yw;-><init>(Ljava/util/List;Ljava/util/List;I)V

    .line 76
    .line 77
    .line 78
    return-object v2
.end method

.method public final Н(Lׅ/p92;Lׅ/yp;)V
    .locals 8

    .line 1
    iget v0, p2, Lׅ/yp;->B:I

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    const/4 v2, 0x3

    .line 5
    const/4 v3, 0x1

    .line 6
    if-ne v0, v1, :cond_2

    .line 7
    .line 8
    instance-of v0, p2, Lׅ/qm;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p2, Lׅ/qm;

    .line 13
    .line 14
    iget v0, p2, Lׅ/qm;->x:I

    .line 15
    .line 16
    iget-object p2, p2, Lׅ/qm;->y:Ljava/lang/String;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/16 v0, 0x3ed

    .line 20
    .line 21
    const-string p2, ""

    .line 22
    .line 23
    :goto_0
    iget v1, p1, Lׅ/p92;->x:I

    .line 24
    .line 25
    if-ne v1, v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1, p2, v0, v3}, Lׅ/p92;->B(Ljava/lang/String;IZ)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    invoke-virtual {p1, p2, v0, v3}, Lׅ/p92;->В(Ljava/lang/String;IZ)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    const/4 v1, 0x4

    .line 36
    const/4 v4, 0x5

    .line 37
    if-ne v0, v1, :cond_3

    .line 38
    .line 39
    iget-object v0, p1, Lׅ/p92;->А:Lׅ/u92;

    .line 40
    .line 41
    check-cast v0, Lׅ/dk;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    new-instance v0, Lׅ/j61;

    .line 47
    .line 48
    check-cast p2, Lׅ/o41;

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-direct {v0, v4, v1}, Lׅ/yp;-><init>(II)V

    .line 52
    .line 53
    .line 54
    iget-object p2, p2, Lׅ/yp;->А:Ljava/nio/ByteBuffer;

    .line 55
    .line 56
    iput-object p2, v0, Lׅ/yp;->А:Ljava/nio/ByteBuffer;

    .line 57
    .line 58
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p1, p2}, Lׅ/p92;->у(Ljava/util/Collection;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    if-ne v0, v4, :cond_4

    .line 67
    .line 68
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    iput-wide v0, p1, Lׅ/p92;->P:J

    .line 73
    .line 74
    iget-object p1, p1, Lׅ/p92;->А:Lׅ/u92;

    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_4
    iget-boolean v1, p2, Lׅ/yp;->В:Z

    .line 81
    .line 82
    const/4 v4, 0x2

    .line 83
    const/16 v5, 0x3ea

    .line 84
    .line 85
    if-eqz v1, :cond_9

    .line 86
    .line 87
    if-ne v0, v3, :cond_5

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_5
    iget-object v1, p0, Lׅ/yw;->Х:Lׅ/yp;

    .line 91
    .line 92
    if-nez v1, :cond_8

    .line 93
    .line 94
    if-ne v0, v4, :cond_6

    .line 95
    .line 96
    :try_start_0
    iget-object v0, p1, Lׅ/p92;->А:Lׅ/u92;

    .line 97
    .line 98
    invoke-virtual {p2}, Lׅ/yp;->В()Ljava/nio/ByteBuffer;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-static {p2}, Lׅ/yk;->B(Ljava/nio/ByteBuffer;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {v0, p1, p2}, Lׅ/u92;->q(Lׅ/p92;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 107
    .line 108
    .line 109
    goto/16 :goto_5

    .line 110
    .line 111
    :catch_0
    move-exception p2

    .line 112
    invoke-static {p1, p2}, Lׅ/yw;->К(Lׅ/p92;Ljava/lang/RuntimeException;)V

    .line 113
    .line 114
    .line 115
    goto/16 :goto_5

    .line 116
    .line 117
    :cond_6
    if-ne v0, v2, :cond_7

    .line 118
    .line 119
    :try_start_1
    iget-object v0, p1, Lׅ/p92;->А:Lׅ/u92;

    .line 120
    .line 121
    invoke-virtual {p2}, Lׅ/yp;->В()Ljava/nio/ByteBuffer;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 125
    .line 126
    .line 127
    goto/16 :goto_5

    .line 128
    .line 129
    :catch_1
    move-exception p2

    .line 130
    invoke-static {p1, p2}, Lׅ/yw;->К(Lׅ/p92;Ljava/lang/RuntimeException;)V

    .line 131
    .line 132
    .line 133
    goto/16 :goto_5

    .line 134
    .line 135
    :cond_7
    sget-object p1, Lׅ/yw;->К:Lׅ/cx0;

    .line 136
    .line 137
    const-string p2, "non control or continious frame expected"

    .line 138
    .line 139
    invoke-virtual {p1, p2}, Lׅ/cx0;->В(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    new-instance p1, Lׅ/hh0;

    .line 143
    .line 144
    invoke-direct {p1, v5, p2}, Lׅ/hh0;-><init>(ILjava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw p1

    .line 148
    :cond_8
    sget-object p1, Lׅ/yw;->К:Lׅ/cx0;

    .line 149
    .line 150
    const-string p2, "Protocol error: Continuous frame sequence not completed."

    .line 151
    .line 152
    invoke-virtual {p1, p2}, Lׅ/cx0;->В(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    new-instance p1, Lׅ/hh0;

    .line 156
    .line 157
    const-string p2, "Continuous frame sequence not completed."

    .line 158
    .line 159
    invoke-direct {p1, v5, p2}, Lׅ/hh0;-><init>(ILjava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw p1

    .line 163
    :cond_9
    :goto_1
    sget-object v6, Lׅ/yw;->К:Lׅ/cx0;

    .line 164
    .line 165
    if-eq v0, v3, :cond_b

    .line 166
    .line 167
    iget-object p1, p0, Lׅ/yw;->Х:Lׅ/yp;

    .line 168
    .line 169
    if-nez p1, :cond_a

    .line 170
    .line 171
    iput-object p2, p0, Lׅ/yw;->Х:Lׅ/yp;

    .line 172
    .line 173
    invoke-virtual {p2}, Lׅ/yp;->В()Ljava/nio/ByteBuffer;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-virtual {p0, p1}, Lׅ/yw;->X(Ljava/nio/ByteBuffer;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0}, Lׅ/yw;->x()V

    .line 181
    .line 182
    .line 183
    goto/16 :goto_3

    .line 184
    .line 185
    :cond_a
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    .line 187
    .line 188
    new-instance p1, Lׅ/hh0;

    .line 189
    .line 190
    const-string p2, "Previous continuous frame sequence not completed."

    .line 191
    .line 192
    invoke-direct {p1, v5, p2}, Lׅ/hh0;-><init>(ILjava/lang/String;)V

    .line 193
    .line 194
    .line 195
    throw p1

    .line 196
    :cond_b
    const-string v7, "Continuous frame sequence was not started."

    .line 197
    .line 198
    if-eqz v1, :cond_f

    .line 199
    .line 200
    iget-object v1, p0, Lׅ/yw;->Х:Lׅ/yp;

    .line 201
    .line 202
    if-eqz v1, :cond_e

    .line 203
    .line 204
    invoke-virtual {p2}, Lׅ/yp;->В()Ljava/nio/ByteBuffer;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-virtual {p0, v1}, Lׅ/yw;->X(Ljava/nio/ByteBuffer;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Lׅ/yw;->x()V

    .line 212
    .line 213
    .line 214
    iget-object v1, p0, Lׅ/yw;->Х:Lׅ/yp;

    .line 215
    .line 216
    iget v5, v1, Lׅ/yp;->B:I

    .line 217
    .line 218
    if-ne v5, v4, :cond_c

    .line 219
    .line 220
    invoke-virtual {p0}, Lׅ/yw;->у()Ljava/nio/ByteBuffer;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    invoke-virtual {v1, v2}, Lׅ/yp;->A(Ljava/nio/ByteBuffer;)V

    .line 225
    .line 226
    .line 227
    iget-object v1, p0, Lׅ/yw;->Х:Lׅ/yp;

    .line 228
    .line 229
    invoke-virtual {v1}, Lׅ/yp;->B()V

    .line 230
    .line 231
    .line 232
    :try_start_2
    iget-object v1, p1, Lׅ/p92;->А:Lׅ/u92;

    .line 233
    .line 234
    iget-object v2, p0, Lׅ/yw;->Х:Lׅ/yp;

    .line 235
    .line 236
    invoke-virtual {v2}, Lׅ/yp;->В()Ljava/nio/ByteBuffer;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    invoke-static {v2}, Lׅ/yk;->B(Ljava/nio/ByteBuffer;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    invoke-virtual {v1, p1, v2}, Lׅ/u92;->q(Lׅ/p92;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2

    .line 245
    .line 246
    .line 247
    goto :goto_2

    .line 248
    :catch_2
    move-exception v1

    .line 249
    invoke-static {p1, v1}, Lׅ/yw;->К(Lׅ/p92;Ljava/lang/RuntimeException;)V

    .line 250
    .line 251
    .line 252
    goto :goto_2

    .line 253
    :cond_c
    if-ne v5, v2, :cond_d

    .line 254
    .line 255
    invoke-virtual {p0}, Lׅ/yw;->у()Ljava/nio/ByteBuffer;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    invoke-virtual {v1, v2}, Lׅ/yp;->A(Ljava/nio/ByteBuffer;)V

    .line 260
    .line 261
    .line 262
    iget-object v1, p0, Lׅ/yw;->Х:Lׅ/yp;

    .line 263
    .line 264
    invoke-virtual {v1}, Lׅ/yp;->B()V

    .line 265
    .line 266
    .line 267
    :try_start_3
    iget-object v1, p1, Lׅ/p92;->А:Lׅ/u92;

    .line 268
    .line 269
    iget-object v2, p0, Lׅ/yw;->Х:Lׅ/yp;

    .line 270
    .line 271
    invoke-virtual {v2}, Lׅ/yp;->В()Ljava/nio/ByteBuffer;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_3

    .line 275
    .line 276
    .line 277
    goto :goto_2

    .line 278
    :catch_3
    move-exception v1

    .line 279
    invoke-static {p1, v1}, Lׅ/yw;->К(Lׅ/p92;Ljava/lang/RuntimeException;)V

    .line 280
    .line 281
    .line 282
    :cond_d
    :goto_2
    const/4 p1, 0x0

    .line 283
    iput-object p1, p0, Lׅ/yw;->Х:Lׅ/yp;

    .line 284
    .line 285
    invoke-virtual {p0}, Lׅ/yw;->y()V

    .line 286
    .line 287
    .line 288
    goto :goto_3

    .line 289
    :cond_e
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 290
    .line 291
    .line 292
    new-instance p1, Lׅ/hh0;

    .line 293
    .line 294
    invoke-direct {p1, v5, v7}, Lׅ/hh0;-><init>(ILjava/lang/String;)V

    .line 295
    .line 296
    .line 297
    throw p1

    .line 298
    :cond_f
    iget-object p1, p0, Lׅ/yw;->Х:Lׅ/yp;

    .line 299
    .line 300
    if-eqz p1, :cond_13

    .line 301
    .line 302
    :goto_3
    if-ne v0, v4, :cond_11

    .line 303
    .line 304
    invoke-virtual {p2}, Lׅ/yp;->В()Ljava/nio/ByteBuffer;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    invoke-static {p1}, Lׅ/yk;->В(Ljava/nio/ByteBuffer;)Z

    .line 309
    .line 310
    .line 311
    move-result p1

    .line 312
    if-eqz p1, :cond_10

    .line 313
    .line 314
    goto :goto_4

    .line 315
    :cond_10
    const-string p1, "Protocol error: Payload is not UTF8"

    .line 316
    .line 317
    invoke-virtual {v6, p1}, Lׅ/cx0;->В(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    new-instance p1, Lׅ/hh0;

    .line 321
    .line 322
    const/16 p2, 0x3ef

    .line 323
    .line 324
    invoke-direct {p1, p2}, Lׅ/hh0;-><init>(I)V

    .line 325
    .line 326
    .line 327
    throw p1

    .line 328
    :cond_11
    :goto_4
    if-ne v0, v3, :cond_12

    .line 329
    .line 330
    iget-object p1, p0, Lׅ/yw;->Х:Lׅ/yp;

    .line 331
    .line 332
    if-eqz p1, :cond_12

    .line 333
    .line 334
    invoke-virtual {p2}, Lׅ/yp;->В()Ljava/nio/ByteBuffer;

    .line 335
    .line 336
    .line 337
    move-result-object p1

    .line 338
    invoke-virtual {p0, p1}, Lׅ/yw;->X(Ljava/nio/ByteBuffer;)V

    .line 339
    .line 340
    .line 341
    :cond_12
    :goto_5
    return-void

    .line 342
    :cond_13
    const-string p1, "Protocol error: Continuous frame sequence was not started."

    .line 343
    .line 344
    invoke-virtual {v6, p1}, Lׅ/cx0;->В(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    new-instance p1, Lׅ/hh0;

    .line 348
    .line 349
    invoke-direct {p1, v5, v7}, Lׅ/hh0;-><init>(ILjava/lang/String;)V

    .line 350
    .line 351
    .line 352
    throw p1
.end method

.method public final Р(Ljava/nio/ByteBuffer;)Lׅ/yp;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    if-eqz v1, :cond_18

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/nio/Buffer;->remaining()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x2

    .line 12
    invoke-static {v2, v3}, Lׅ/yw;->р(II)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->get()B

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    shr-int/lit8 v5, v4, 0x8

    .line 20
    .line 21
    const/4 v6, 0x1

    .line 22
    if-eqz v5, :cond_0

    .line 23
    .line 24
    const/4 v5, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v5, 0x0

    .line 27
    :goto_0
    and-int/lit8 v8, v4, 0x40

    .line 28
    .line 29
    if-eqz v8, :cond_1

    .line 30
    .line 31
    const/4 v8, 0x1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 v8, 0x0

    .line 34
    :goto_1
    and-int/lit8 v9, v4, 0x20

    .line 35
    .line 36
    if-eqz v9, :cond_2

    .line 37
    .line 38
    const/4 v9, 0x1

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    const/4 v9, 0x0

    .line 41
    :goto_2
    and-int/lit8 v10, v4, 0x10

    .line 42
    .line 43
    if-eqz v10, :cond_3

    .line 44
    .line 45
    const/4 v10, 0x1

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    const/4 v10, 0x0

    .line 48
    :goto_3
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->get()B

    .line 49
    .line 50
    .line 51
    move-result v11

    .line 52
    and-int/lit8 v12, v11, -0x80

    .line 53
    .line 54
    if-eqz v12, :cond_4

    .line 55
    .line 56
    const/4 v12, 0x1

    .line 57
    goto :goto_4

    .line 58
    :cond_4
    const/4 v12, 0x0

    .line 59
    :goto_4
    and-int/lit8 v11, v11, 0x7f

    .line 60
    .line 61
    int-to-byte v11, v11

    .line 62
    and-int/lit8 v4, v4, 0xf

    .line 63
    .line 64
    int-to-byte v4, v4

    .line 65
    const/4 v13, 0x3

    .line 66
    const/4 v14, 0x6

    .line 67
    const/4 v15, 0x4

    .line 68
    const/4 v7, 0x5

    .line 69
    if-eqz v4, :cond_7

    .line 70
    .line 71
    if-eq v4, v6, :cond_6

    .line 72
    .line 73
    if-eq v4, v3, :cond_5

    .line 74
    .line 75
    packed-switch v4, :pswitch_data_0

    .line 76
    .line 77
    .line 78
    new-instance v1, Lׅ/ih0;

    .line 79
    .line 80
    new-instance v2, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    const-string v3, "Unknown opcode "

    .line 83
    .line 84
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    int-to-short v3, v4

    .line 88
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-direct {v1, v2}, Lׅ/ih0;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw v1

    .line 99
    :pswitch_0
    const/4 v4, 0x5

    .line 100
    goto :goto_5

    .line 101
    :pswitch_1
    const/4 v4, 0x4

    .line 102
    goto :goto_5

    .line 103
    :pswitch_2
    const/4 v4, 0x6

    .line 104
    goto :goto_5

    .line 105
    :cond_5
    const/4 v4, 0x3

    .line 106
    goto :goto_5

    .line 107
    :cond_6
    const/4 v4, 0x2

    .line 108
    goto :goto_5

    .line 109
    :cond_7
    const/4 v4, 0x1

    .line 110
    :goto_5
    sget-object v17, Lׅ/yw;->К:Lׅ/cx0;

    .line 111
    .line 112
    const/16 v18, 0x2

    .line 113
    .line 114
    if-ltz v11, :cond_9

    .line 115
    .line 116
    const/16 v3, 0x7d

    .line 117
    .line 118
    if-le v11, v3, :cond_8

    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_8
    move v3, v11

    .line 122
    const/16 v19, 0x2

    .line 123
    .line 124
    move v11, v8

    .line 125
    goto :goto_8

    .line 126
    :cond_9
    :goto_6
    if-eq v4, v15, :cond_17

    .line 127
    .line 128
    if-eq v4, v7, :cond_17

    .line 129
    .line 130
    if-eq v4, v14, :cond_17

    .line 131
    .line 132
    const/16 v3, 0x7e

    .line 133
    .line 134
    if-ne v11, v3, :cond_a

    .line 135
    .line 136
    invoke-static {v2, v15}, Lׅ/yw;->р(II)V

    .line 137
    .line 138
    .line 139
    new-array v3, v13, [B

    .line 140
    .line 141
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->get()B

    .line 142
    .line 143
    .line 144
    move-result v11

    .line 145
    aput-byte v11, v3, v6

    .line 146
    .line 147
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->get()B

    .line 148
    .line 149
    .line 150
    move-result v11

    .line 151
    aput-byte v11, v3, v18

    .line 152
    .line 153
    new-instance v11, Ljava/math/BigInteger;

    .line 154
    .line 155
    invoke-direct {v11, v3}, Ljava/math/BigInteger;-><init>([B)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v11}, Ljava/math/BigInteger;->intValue()I

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    move v11, v8

    .line 163
    const/16 v19, 0x4

    .line 164
    .line 165
    goto :goto_8

    .line 166
    :cond_a
    const/16 v3, 0xa

    .line 167
    .line 168
    invoke-static {v2, v3}, Lׅ/yw;->р(II)V

    .line 169
    .line 170
    .line 171
    const/16 v11, 0x8

    .line 172
    .line 173
    new-array v14, v11, [B

    .line 174
    .line 175
    const/4 v3, 0x0

    .line 176
    :goto_7
    if-ge v3, v11, :cond_b

    .line 177
    .line 178
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->get()B

    .line 179
    .line 180
    .line 181
    move-result v20

    .line 182
    aput-byte v20, v14, v3

    .line 183
    .line 184
    add-int/lit8 v3, v3, 0x1

    .line 185
    .line 186
    goto :goto_7

    .line 187
    :cond_b
    new-instance v3, Ljava/math/BigInteger;

    .line 188
    .line 189
    invoke-direct {v3, v14}, Ljava/math/BigInteger;-><init>([B)V

    .line 190
    .line 191
    .line 192
    move v11, v8

    .line 193
    invoke-virtual {v3}, Ljava/math/BigInteger;->longValue()J

    .line 194
    .line 195
    .line 196
    move-result-wide v7

    .line 197
    invoke-virtual {v0, v7, v8}, Lׅ/yw;->P(J)V

    .line 198
    .line 199
    .line 200
    long-to-int v3, v7

    .line 201
    const/16 v19, 0xa

    .line 202
    .line 203
    :goto_8
    int-to-long v7, v3

    .line 204
    invoke-virtual {v0, v7, v8}, Lׅ/yw;->P(J)V

    .line 205
    .line 206
    .line 207
    if-eqz v12, :cond_c

    .line 208
    .line 209
    const/4 v7, 0x4

    .line 210
    goto :goto_9

    .line 211
    :cond_c
    const/4 v7, 0x0

    .line 212
    :goto_9
    add-int v19, v19, v7

    .line 213
    .line 214
    add-int v7, v19, v3

    .line 215
    .line 216
    invoke-static {v2, v7}, Lׅ/yw;->р(II)V

    .line 217
    .line 218
    .line 219
    if-ltz v3, :cond_16

    .line 220
    .line 221
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    if-eqz v12, :cond_d

    .line 226
    .line 227
    new-array v7, v15, [B

    .line 228
    .line 229
    invoke-virtual {v1, v7}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 230
    .line 231
    .line 232
    const/4 v8, 0x0

    .line 233
    :goto_a
    if-ge v8, v3, :cond_e

    .line 234
    .line 235
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->get()B

    .line 236
    .line 237
    .line 238
    move-result v12

    .line 239
    rem-int/lit8 v16, v8, 0x4

    .line 240
    .line 241
    aget-byte v16, v7, v16

    .line 242
    .line 243
    xor-int v12, v12, v16

    .line 244
    .line 245
    int-to-byte v12, v12

    .line 246
    invoke-virtual {v2, v12}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 247
    .line 248
    .line 249
    add-int/lit8 v8, v8, 0x1

    .line 250
    .line 251
    goto :goto_a

    .line 252
    :cond_d
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 257
    .line 258
    .line 259
    move-result v7

    .line 260
    invoke-virtual {v2}, Ljava/nio/Buffer;->limit()I

    .line 261
    .line 262
    .line 263
    move-result v8

    .line 264
    invoke-virtual {v2, v3, v7, v8}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 265
    .line 266
    .line 267
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 268
    .line 269
    .line 270
    move-result v3

    .line 271
    invoke-virtual {v2}, Ljava/nio/Buffer;->limit()I

    .line 272
    .line 273
    .line 274
    move-result v7

    .line 275
    add-int/2addr v7, v3

    .line 276
    invoke-virtual {v1, v7}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 277
    .line 278
    .line 279
    :cond_e
    invoke-static {v4}, Lׅ/fw1;->с(I)I

    .line 280
    .line 281
    .line 282
    move-result v1

    .line 283
    if-eqz v1, :cond_14

    .line 284
    .line 285
    if-eq v1, v6, :cond_13

    .line 286
    .line 287
    const/4 v3, 0x2

    .line 288
    if-eq v1, v3, :cond_12

    .line 289
    .line 290
    if-eq v1, v13, :cond_11

    .line 291
    .line 292
    if-eq v1, v15, :cond_10

    .line 293
    .line 294
    const/4 v14, 0x5

    .line 295
    if-ne v1, v14, :cond_f

    .line 296
    .line 297
    new-instance v1, Lׅ/qm;

    .line 298
    .line 299
    invoke-direct {v1}, Lׅ/qm;-><init>()V

    .line 300
    .line 301
    .line 302
    goto :goto_b

    .line 303
    :cond_f
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 304
    .line 305
    const-string v2, "Supplied opcode is invalid"

    .line 306
    .line 307
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    throw v1

    .line 311
    :cond_10
    const/4 v14, 0x5

    .line 312
    new-instance v1, Lׅ/j61;

    .line 313
    .line 314
    const/4 v3, 0x0

    .line 315
    invoke-direct {v1, v14, v3}, Lׅ/yp;-><init>(II)V

    .line 316
    .line 317
    .line 318
    goto :goto_b

    .line 319
    :cond_11
    new-instance v1, Lׅ/o41;

    .line 320
    .line 321
    const/4 v3, 0x0

    .line 322
    invoke-direct {v1, v15, v3}, Lׅ/yp;-><init>(II)V

    .line 323
    .line 324
    .line 325
    goto :goto_b

    .line 326
    :cond_12
    new-instance v1, Lׅ/sg;

    .line 327
    .line 328
    const/4 v3, 0x0

    .line 329
    invoke-direct {v1, v13, v3}, Lׅ/sg;-><init>(II)V

    .line 330
    .line 331
    .line 332
    goto :goto_b

    .line 333
    :cond_13
    new-instance v1, Lׅ/sg;

    .line 334
    .line 335
    const/4 v3, 0x2

    .line 336
    const/4 v4, 0x2

    .line 337
    invoke-direct {v1, v4, v3}, Lׅ/sg;-><init>(II)V

    .line 338
    .line 339
    .line 340
    goto :goto_b

    .line 341
    :cond_14
    new-instance v1, Lׅ/sg;

    .line 342
    .line 343
    const/4 v3, 0x1

    .line 344
    invoke-direct {v1, v6, v3}, Lׅ/sg;-><init>(II)V

    .line 345
    .line 346
    .line 347
    :goto_b
    iput-boolean v5, v1, Lׅ/yp;->В:Z

    .line 348
    .line 349
    iput-boolean v11, v1, Lׅ/yp;->A:Z

    .line 350
    .line 351
    iput-boolean v9, v1, Lׅ/yp;->х:Z

    .line 352
    .line 353
    iput-boolean v10, v1, Lׅ/yp;->Х:Z

    .line 354
    .line 355
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 356
    .line 357
    .line 358
    invoke-virtual {v1, v2}, Lׅ/yp;->A(Ljava/nio/ByteBuffer;)V

    .line 359
    .line 360
    .line 361
    iget-object v2, v0, Lׅ/yw;->B:Lׅ/zs;

    .line 362
    .line 363
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 364
    .line 365
    .line 366
    iget-boolean v2, v1, Lׅ/yp;->A:Z

    .line 367
    .line 368
    if-nez v2, :cond_15

    .line 369
    .line 370
    iget-boolean v2, v1, Lׅ/yp;->х:Z

    .line 371
    .line 372
    if-nez v2, :cond_15

    .line 373
    .line 374
    iget-boolean v2, v1, Lׅ/yp;->Х:Z

    .line 375
    .line 376
    if-nez v2, :cond_15

    .line 377
    .line 378
    iget-object v2, v0, Lׅ/yw;->B:Lׅ/zs;

    .line 379
    .line 380
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 381
    .line 382
    .line 383
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v1}, Lׅ/yp;->B()V

    .line 387
    .line 388
    .line 389
    return-object v1

    .line 390
    :cond_15
    new-instance v2, Lׅ/ih0;

    .line 391
    .line 392
    new-instance v3, Ljava/lang/StringBuilder;

    .line 393
    .line 394
    const-string v4, "bad rsv RSV1: "

    .line 395
    .line 396
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    iget-boolean v4, v1, Lׅ/yp;->A:Z

    .line 400
    .line 401
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    const-string v4, " RSV2: "

    .line 405
    .line 406
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    iget-boolean v4, v1, Lׅ/yp;->х:Z

    .line 410
    .line 411
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    const-string v4, " RSV3: "

    .line 415
    .line 416
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    iget-boolean v1, v1, Lׅ/yp;->Х:Z

    .line 420
    .line 421
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 422
    .line 423
    .line 424
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v1

    .line 428
    invoke-direct {v2, v1}, Lׅ/ih0;-><init>(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    throw v2

    .line 432
    :cond_16
    new-instance v1, Lׅ/hh0;

    .line 433
    .line 434
    const/16 v2, 0x3ea

    .line 435
    .line 436
    const-string v3, "Negative count"

    .line 437
    .line 438
    invoke-direct {v1, v2, v3}, Lׅ/hh0;-><init>(ILjava/lang/String;)V

    .line 439
    .line 440
    .line 441
    throw v1

    .line 442
    :cond_17
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 443
    .line 444
    .line 445
    new-instance v1, Lׅ/ih0;

    .line 446
    .line 447
    const-string v2, "more than 125 octets"

    .line 448
    .line 449
    invoke-direct {v1, v2}, Lׅ/ih0;-><init>(Ljava/lang/String;)V

    .line 450
    .line 451
    .line 452
    throw v1

    .line 453
    :cond_18
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 454
    .line 455
    invoke-direct {v1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 456
    .line 457
    .line 458
    throw v1

    .line 459
    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final Х(Lׅ/fb0;)I
    .locals 14

    .line 1
    check-cast p1, Lׅ/zt;

    .line 2
    .line 3
    const-string v0, "Sec-WebSocket-Version"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lׅ/zt;->х(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, -0x1

    .line 14
    if-lez v1, :cond_0

    .line 15
    .line 16
    :try_start_0
    new-instance v1, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v2
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    goto :goto_0

    .line 30
    :catch_0
    nop

    .line 31
    :cond_0
    :goto_0
    const/16 v0, 0xd

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    sget-object v3, Lׅ/yw;->К:Lׅ/cx0;

    .line 35
    .line 36
    if-eq v2, v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_1
    const-string v0, "Sec-WebSocket-Extensions"

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lׅ/zt;->х(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lׅ/yw;->А:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    const/4 v4, 0x1

    .line 58
    if-eqz v2, :cond_2

    .line 59
    .line 60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lׅ/zs;

    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    iput-object v0, p0, Lׅ/yw;->B:Lׅ/zs;

    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    const/4 v0, 0x1

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    const/4 v0, 0x2

    .line 77
    :goto_1
    const-string v2, "Sec-WebSocket-Protocol"

    .line 78
    .line 79
    invoke-virtual {p1, v2}, Lׅ/zt;->х(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iget-object v2, p0, Lׅ/yw;->х:Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    const/4 v6, 0x0

    .line 90
    const/4 v7, 0x0

    .line 91
    :cond_3
    if-ge v7, v5, :cond_5

    .line 92
    .line 93
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    add-int/lit8 v7, v7, 0x1

    .line 98
    .line 99
    check-cast v8, Lׅ/qe0;

    .line 100
    .line 101
    move-object v9, v8

    .line 102
    check-cast v9, Lׅ/p91;

    .line 103
    .line 104
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    sget-object v9, Lׅ/p91;->В:Ljava/util/regex/Pattern;

    .line 108
    .line 109
    invoke-virtual {v9, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    const-string v10, ""

    .line 114
    .line 115
    invoke-virtual {v9, v10}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    sget-object v11, Lׅ/p91;->B:Ljava/util/regex/Pattern;

    .line 120
    .line 121
    invoke-virtual {v11, v9}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;)[Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    array-length v11, v9

    .line 126
    const/4 v12, 0x0

    .line 127
    :goto_2
    if-ge v12, v11, :cond_3

    .line 128
    .line 129
    aget-object v13, v9, v12

    .line 130
    .line 131
    invoke-virtual {v10, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v13

    .line 135
    if-eqz v13, :cond_4

    .line 136
    .line 137
    iput-object v8, p0, Lׅ/yw;->A:Lׅ/qe0;

    .line 138
    .line 139
    sget-object p1, Lׅ/yw;->К:Lׅ/cx0;

    .line 140
    .line 141
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    const/4 p1, 0x1

    .line 145
    goto :goto_3

    .line 146
    :cond_4
    add-int/lit8 v12, v12, 0x1

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_5
    const/4 p1, 0x2

    .line 150
    :goto_3
    if-ne p1, v4, :cond_6

    .line 151
    .line 152
    if-ne v0, v4, :cond_6

    .line 153
    .line 154
    return v4

    .line 155
    :cond_6
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    return v1
.end method

.method public final у()Ljava/nio/ByteBuffer;
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/yw;->X:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/yw;->X:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x0

    .line 11
    const-wide/16 v4, 0x0

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    :goto_0
    if-ge v6, v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v7

    .line 20
    add-int/lit8 v6, v6, 0x1

    .line 21
    .line 22
    check-cast v7, Ljava/nio/ByteBuffer;

    .line 23
    .line 24
    invoke-virtual {v7}, Ljava/nio/Buffer;->limit()I

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    int-to-long v7, v7

    .line 29
    add-long/2addr v4, v7

    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v1

    .line 32
    goto :goto_2

    .line 33
    :cond_0
    invoke-virtual {p0}, Lׅ/yw;->x()V

    .line 34
    .line 35
    .line 36
    long-to-int v1, v4

    .line 37
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v2, p0, Lׅ/yw;->X:Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    :goto_1
    if-ge v3, v4, :cond_1

    .line 48
    .line 49
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    add-int/lit8 v3, v3, 0x1

    .line 54
    .line 55
    check-cast v5, Ljava/nio/ByteBuffer;

    .line 56
    .line 57
    invoke-virtual {v1, v5}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 63
    .line 64
    .line 65
    return-object v1

    .line 66
    :goto_2
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    throw v1
.end method

.method public final х(Lׅ/gb0;)I
    .locals 2

    .line 1
    check-cast p1, Lׅ/zt;

    .line 2
    .line 3
    const-string v0, "Upgrade"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lׅ/zt;->х(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "websocket"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const-string v0, "Connection"

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lׅ/zt;->х(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v0, "upgrade"

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    throw p1

    .line 40
    :cond_1
    :goto_0
    sget-object p1, Lׅ/yw;->К:Lׅ/cx0;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x2

    .line 46
    return p1
.end method
