.class public final Lj7/c;
.super Landroid/os/Handler;
.source "SourceFile"


# static fields
.field public static final d:Ljava/lang/String; = "c"


# instance fields
.field public final a:Lk7/k;

.field public final b:Lcom/google/zxing/MultiFormatReader;

.field public c:Landroid/graphics/Bitmap;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lk7/k;Ljava/util/Hashtable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk7/k;",
            "Ljava/util/Hashtable<",
            "Lcom/google/zxing/DecodeHintType;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/zxing/MultiFormatReader;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/google/zxing/MultiFormatReader;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lj7/c;->b:Lcom/google/zxing/MultiFormatReader;

    .line 10
    .line 11
    invoke-virtual {v0, p2}, Lcom/google/zxing/MultiFormatReader;->setHints(Ljava/util/Map;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lj7/c;->a:Lk7/k;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a([BII)V
    .locals 8

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    array-length v2, p1

    .line 6
    new-array v2, v2, [B

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    :goto_0
    if-ge v4, p3, :cond_1

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    :goto_1
    if-ge v5, p2, :cond_0

    .line 14
    .line 15
    mul-int v6, v5, p3

    .line 16
    .line 17
    add-int/2addr v6, p3

    .line 18
    sub-int/2addr v6, v4

    .line 19
    add-int/lit8 v6, v6, -0x1

    .line 20
    .line 21
    mul-int v7, v4, p2

    .line 22
    .line 23
    add-int/2addr v7, v5

    .line 24
    aget-byte v7, p1, v7

    .line 25
    .line 26
    aput-byte v7, v2, v6

    .line 27
    .line 28
    add-int/lit8 v5, v5, 0x1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1, v2, p3, p2}, Li7/d;->a([BII)Li7/f;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance p2, Lcom/google/zxing/BinaryBitmap;

    .line 43
    .line 44
    new-instance p3, Lcom/google/zxing/common/HybridBinarizer;

    .line 45
    .line 46
    invoke-direct {p3, p1}, Lcom/google/zxing/common/HybridBinarizer;-><init>(Lcom/google/zxing/LuminanceSource;)V

    .line 47
    .line 48
    .line 49
    invoke-direct {p2, p3}, Lcom/google/zxing/BinaryBitmap;-><init>(Lcom/google/zxing/Binarizer;)V

    .line 50
    .line 51
    .line 52
    :try_start_0
    iget-object p3, p0, Lj7/c;->b:Lcom/google/zxing/MultiFormatReader;

    .line 53
    .line 54
    invoke-virtual {p3, p2}, Lcom/google/zxing/MultiFormatReader;->decodeWithState(Lcom/google/zxing/BinaryBitmap;)Lcom/google/zxing/Result;

    .line 55
    .line 56
    .line 57
    move-result-object p2
    :try_end_0
    .catch Lcom/google/zxing/ReaderException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    iget-object p3, p0, Lj7/c;->b:Lcom/google/zxing/MultiFormatReader;

    .line 59
    .line 60
    invoke-virtual {p3}, Lcom/google/zxing/MultiFormatReader;->reset()V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    iget-object p2, p0, Lj7/c;->b:Lcom/google/zxing/MultiFormatReader;

    .line 66
    .line 67
    invoke-virtual {p2}, Lcom/google/zxing/MultiFormatReader;->reset()V

    .line 68
    .line 69
    .line 70
    throw p1

    .line 71
    :catch_0
    iget-object p2, p0, Lj7/c;->b:Lcom/google/zxing/MultiFormatReader;

    .line 72
    .line 73
    invoke-virtual {p2}, Lcom/google/zxing/MultiFormatReader;->reset()V

    .line 74
    .line 75
    .line 76
    const/4 p2, 0x0

    .line 77
    :goto_2
    if-eqz p2, :cond_2

    .line 78
    .line 79
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 80
    .line 81
    .line 82
    move-result-wide v2

    .line 83
    sget-object p3, Lj7/c;->d:Ljava/lang/String;

    .line 84
    .line 85
    new-instance v4, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    const-string v5, "Found barcode ("

    .line 91
    .line 92
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    sub-long/2addr v2, v0

    .line 96
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v0, " ms):\n"

    .line 100
    .line 101
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p2}, Lcom/google/zxing/Result;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-static {p3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 116
    .line 117
    .line 118
    iget-object p3, p0, Lj7/c;->a:Lk7/k;

    .line 119
    .line 120
    invoke-interface {p3}, Lk7/k;->n0()Landroid/os/Handler;

    .line 121
    .line 122
    .line 123
    move-result-object p3

    .line 124
    sget v0, Lcom/auraudio/xqrcode/R$id;->decode_succeeded:I

    .line 125
    .line 126
    invoke-static {p3, v0, p2}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    new-instance p3, Landroid/os/Bundle;

    .line 131
    .line 132
    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1}, Li7/f;->c()Landroid/graphics/Bitmap;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    iput-object p1, p0, Lj7/c;->c:Landroid/graphics/Bitmap;

    .line 140
    .line 141
    invoke-virtual {p2, p3}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p2}, Landroid/os/Message;->sendToTarget()V

    .line 145
    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_2
    iget-object p1, p0, Lj7/c;->a:Lk7/k;

    .line 149
    .line 150
    invoke-interface {p1}, Lk7/k;->n0()Landroid/os/Handler;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    sget p2, Lcom/auraudio/xqrcode/R$id;->decode_failed:I

    .line 155
    .line 156
    invoke-static {p1, p2}, Landroid/os/Message;->obtain(Landroid/os/Handler;I)Landroid/os/Message;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 161
    .line 162
    .line 163
    :goto_3
    return-void
.end method

.method public b()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lj7/c;->c:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    sget v1, Lcom/auraudio/xqrcode/R$id;->decode:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, [B

    .line 10
    .line 11
    iget v1, p1, Landroid/os/Message;->arg1:I

    .line 12
    .line 13
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 14
    .line 15
    invoke-virtual {p0, v0, v1, p1}, Lj7/c;->a([BII)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget p1, Lcom/auraudio/xqrcode/R$id;->quit:I

    .line 20
    .line 21
    if-ne v0, p1, :cond_1

    .line 22
    .line 23
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/os/Looper;->quit()V

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    return-void
.end method
