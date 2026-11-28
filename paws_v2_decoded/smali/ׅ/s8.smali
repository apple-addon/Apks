.class public final Lׅ/s8;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static A:Z = false

.field public static final X:[C

.field public static А:Z = true

.field public static final Х:[B

.field public static volatile х:J


# instance fields
.field public B:Z

.field public final В:Lcom/maxmpz/app/base/BaseApplication;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x60

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/s8;->Х:[B

    .line 9
    .line 10
    const/16 v0, 0x31

    .line 11
    .line 12
    new-array v0, v0, [C

    .line 13
    .line 14
    fill-array-data v0, :array_1

    .line 15
    .line 16
    .line 17
    sput-object v0, Lׅ/s8;->X:[C

    .line 18
    .line 19
    return-void

    .line 20
    nop

    .line 21
    :array_0
    .array-data 1
        -0x7et
        0x2t
        0x50t
        -0x60t
        0x3t
        0x2t
        0x1t
        0x2t
        0x2t
        0x4t
        0x4ct
        -0x54t
        0x33t
        -0x4bt
        0x30t
        0xdt
        0x6t
        0x9t
        0x2at
        -0x7at
        0x48t
        -0x7at
        -0x9t
        0xdt
        0x1t
        0x1t
        0x5t
        0x5t
        0x0t
        0x30t
        0x76t
        0x31t
        0xbt
        0x30t
        0x9t
        0x6t
        0x3t
        0x55t
        0x4t
        0x6t
        0x13t
        0x2t
        0x52t
        0x55t
        0x31t
        0x14t
        0x30t
        0x12t
        0x6t
        0x3t
        0x55t
        0x4t
        0x8t
        0x13t
        0xbt
        0x4dt
        0x6ft
        0x73t
        0x63t
        0x6ft
        0x77t
        0x20t
        0x52t
        0x65t
        0x67t
        0x2et
        0x31t
        0x11t
        0x30t
        0xft
        0x6t
        0x3t
        0x55t
        0x4t
        0x7t
        0x13t
        0x8t
        0x4dt
        0x79t
        0x74t
        0x69t
        0x73t
        0x63t
        0x68t
        0x69t
        0x31t
        0x15t
        0x30t
        0x13t
        0x6t
        0x3t
        0x55t
        0x4t
        0xat
        0x13t
        0xct
    .end array-data

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    :array_1
    .array-data 2
        0x20s
        0x2cs
        0x3fs
        0x26s
        0x28s
        0x39s
        0x77s
        0x62s
        0x62s
        0x29s
        0x28s
        0x39s
        0x2cs
        0x24s
        0x21s
        0x3es
        0x72s
        0x24s
        0x29s
        0x70s
        0x2es
        0x22s
        0x20s
        0x63s
        0x20s
        0x2cs
        0x35s
        0x20s
        0x3ds
        0x37s
        0x63s
        0x2cs
        0x38s
        0x29s
        0x24s
        0x22s
        0x3ds
        0x21s
        0x2cs
        0x34s
        0x28s
        0x3fs
        0x63s
        0x38s
        0x23s
        0x21s
        0x22s
        0x2es
        0x26s
    .end array-data
.end method

.method public constructor <init>(Lcom/maxmpz/app/base/BaseApplication;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/s8;->В:Lcom/maxmpz/app/base/BaseApplication;

    .line 5
    .line 6
    return-void
.end method

.method public static А(Landroid/os/Bundle;Z)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    :try_start_0
    const-string v1, "pending_end_ts"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const-string v2, "store"

    .line 11
    .line 12
    invoke-virtual {p0, v2, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    move p0, v0

    .line 17
    move v0, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    :goto_0
    sget-object v1, Lׅ/ji0;->р:Lׅ/yf0;

    .line 21
    .line 22
    iget v2, v1, Lׅ/zf0;->А:I

    .line 23
    .line 24
    if-eq v2, v0, :cond_1

    .line 25
    .line 26
    invoke-static {p0}, Lׅ/sa0;->B(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v0}, Lׅ/zf0;->у(I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lׅ/ji0;->p:Lׅ/gh;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lׅ/hh;->у(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catch_0
    move-exception p0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    return-void

    .line 41
    :goto_1
    const-string p1, "AppLSHelper"

    .line 42
    .line 43
    const-string v0, ""

    .line 44
    .line 45
    invoke-static {p1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 46
    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public final B(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, ""

    .line 3
    .line 4
    if-eqz p1, :cond_6

    .line 5
    .line 6
    :try_start_0
    const-string v2, "store"

    .line 7
    .line 8
    invoke-virtual {p1, v2, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const-string v3, "error"

    .line 13
    .line 14
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_5

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const v3, 0x7f08010b

    .line 28
    .line 29
    .line 30
    iget-object v4, p0, Lׅ/s8;->В:Lcom/maxmpz/app/base/BaseApplication;

    .line 31
    .line 32
    if-eqz v2, :cond_4

    .line 33
    .line 34
    const/4 v5, 0x1

    .line 35
    if-eq v2, v5, :cond_3

    .line 36
    .line 37
    const/4 v6, 0x2

    .line 38
    if-eq v2, v6, :cond_2

    .line 39
    .line 40
    const/4 v6, 0x7

    .line 41
    if-eq v2, v6, :cond_1

    .line 42
    .line 43
    const/16 v6, 0x9

    .line 44
    .line 45
    if-eq v2, v6, :cond_3

    .line 46
    .line 47
    :try_start_1
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    goto :goto_1

    .line 52
    :catch_0
    move-exception p1

    .line 53
    goto/16 :goto_3

    .line 54
    .line 55
    :cond_1
    new-array v5, v5, [Ljava/lang/Object;

    .line 56
    .line 57
    aput-object p1, v5, v0

    .line 58
    .line 59
    const p1, 0x7f080362

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4, p1, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    new-array v5, v5, [Ljava/lang/Object;

    .line 72
    .line 73
    aput-object p1, v5, v0

    .line 74
    .line 75
    const p1, 0x7f08010d

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4, p1, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    goto :goto_1

    .line 87
    :cond_3
    new-array v5, v5, [Ljava/lang/Object;

    .line 88
    .line 89
    aput-object p1, v5, v0

    .line 90
    .line 91
    const p1, 0x7f08010c

    .line 92
    .line 93
    .line 94
    invoke-virtual {v4, p1, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    goto :goto_1

    .line 103
    :cond_4
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    goto :goto_1

    .line 108
    :cond_5
    :goto_0
    move-object p1, v1

    .line 109
    move-object v0, p1

    .line 110
    goto :goto_1

    .line 111
    :cond_6
    move-object p1, v1

    .line 112
    move-object v0, p1

    .line 113
    const/4 v2, 0x0

    .line 114
    :goto_1
    sget-object v3, Lׅ/ji0;->о:Lׅ/yx1;

    .line 115
    .line 116
    iget-object v4, v3, Lׅ/zx1;->А:Ljava/lang/String;

    .line 117
    .line 118
    if-nez v4, :cond_7

    .line 119
    .line 120
    move-object v4, v1

    .line 121
    :cond_7
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-eqz v4, :cond_a

    .line 126
    .line 127
    sget-object v4, Lׅ/ji0;->o:Lׅ/yx1;

    .line 128
    .line 129
    iget-object v4, v4, Lׅ/zx1;->А:Ljava/lang/String;

    .line 130
    .line 131
    if-nez v4, :cond_8

    .line 132
    .line 133
    move-object v4, v1

    .line 134
    :cond_8
    invoke-static {p1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    if-eqz v4, :cond_a

    .line 139
    .line 140
    if-eqz v2, :cond_9

    .line 141
    .line 142
    sget-object v4, Lׅ/ji0;->P:Lׅ/yf0;

    .line 143
    .line 144
    iget v4, v4, Lׅ/zf0;->А:I

    .line 145
    .line 146
    if-eq v4, v2, :cond_9

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_9
    return-void

    .line 150
    :cond_a
    :goto_2
    invoke-virtual {v3, v0}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    sget-object v0, Lׅ/ji0;->o:Lׅ/yx1;

    .line 154
    .line 155
    invoke-virtual {v0, p1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-static {v2}, Lׅ/sa0;->B(I)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :goto_3
    const-string v0, "AppLSHelper"

    .line 163
    .line 164
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 165
    .line 166
    .line 167
    return-void
.end method

.method public final В(Lcom/maxmpz/widget/MsgBus;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const v0, 0xf0d0154

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-interface {p1, v0, v1, v1, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const p1, 0xf0d0148

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lׅ/s8;->В:Lcom/maxmpz/app/base/BaseApplication;

    .line 12
    .line 13
    invoke-static {v2, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p1, v0, v1, v1, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const p1, 0xf0d0147

    .line 21
    .line 22
    .line 23
    invoke-static {v2, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p1, v0, v1, v1, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    const p1, 0xf0d0146

    .line 31
    .line 32
    .line 33
    invoke-static {v2, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {p1, v0, v1, v1, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    const p1, 0x7f0d04a6

    .line 41
    .line 42
    .line 43
    invoke-static {v2, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {p1, v0, v1, v1, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
