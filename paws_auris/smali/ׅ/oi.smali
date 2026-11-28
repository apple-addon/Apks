.class public final Lׅ/oi;
.super Lׅ/ce;
.source "_"

# interfaces
.implements Lׅ/im1;


# instance fields
.field public final A:Ljava/nio/ByteBuffer;

.field public final B:Ljava/nio/ByteOrder;

.field public final А:Lׅ/rb;


# direct methods
.method public constructor <init>(Lׅ/k30;Lׅ/x40;Ljava/nio/ByteOrder;Lׅ/rb;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/ce;-><init>(Lׅ/k30;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lׅ/oi;->B:Ljava/nio/ByteOrder;

    .line 5
    .line 6
    iput-object p4, p0, Lׅ/oi;->А:Lׅ/rb;

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    new-instance p1, Lׅ/pi;

    .line 11
    .line 12
    const/4 p3, 0x0

    .line 13
    invoke-direct {p1, p0, p3, p2}, Lׅ/pi;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, p4, p1}, Lׅ/x40;->В(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object p1, Lׅ/ul1;->В:Ljava/nio/ByteBuffer;

    .line 24
    .line 25
    :goto_0
    if-nez p1, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    invoke-virtual {p2, p3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    invoke-virtual {p2, p3}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    invoke-virtual {p2, p1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 52
    .line 53
    .line 54
    move-object p1, p2

    .line 55
    :goto_1
    iput-object p1, p0, Lׅ/oi;->A:Ljava/nio/ByteBuffer;

    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "ByteBufferPref@"

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, " ="

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lׅ/oi;->A:Ljava/nio/ByteBuffer;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, " isDirect=true order="

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lׅ/oi;->B:Ljava/nio/ByteOrder;

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, " readOnlyAfterLoad=true bbInit="

    .line 36
    .line 37
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lׅ/oi;->А:Lׅ/rb;

    .line 41
    .line 42
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method

.method public final x()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/oi;->A:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    return-object v0
.end method

.method public final y()V
    .locals 0

    .line 1
    return-void
.end method

.method public final А(Lׅ/pw0;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/oi;->A:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/nio/Buffer;->capacity()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/high16 v2, 0x100000

    .line 10
    .line 11
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p1, v1}, Lׅ/pw0;->A(I)V

    .line 16
    .line 17
    .line 18
    if-lez v1, :cond_2

    .line 19
    .line 20
    iget v2, p1, Lׅ/pw0;->B:I

    .line 21
    .line 22
    iget-object v3, p1, Lׅ/pw0;->В:[B

    .line 23
    .line 24
    add-int/2addr v2, v1

    .line 25
    array-length v4, v3

    .line 26
    if-le v2, v4, :cond_0

    .line 27
    .line 28
    array-length v2, v3

    .line 29
    add-int/2addr v2, v1

    .line 30
    mul-int/lit8 v2, v2, 0x2

    .line 31
    .line 32
    const/16 v3, 0x10

    .line 33
    .line 34
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-virtual {p1, v2}, Lׅ/pw0;->X(I)[B

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    :cond_0
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->hasArray()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    iget v4, p1, Lׅ/pw0;->B:I

    .line 57
    .line 58
    invoke-static {v2, v0, v3, v4, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 59
    .line 60
    .line 61
    iget v0, p1, Lׅ/pw0;->B:I

    .line 62
    .line 63
    add-int/2addr v0, v1

    .line 64
    iput v0, p1, Lׅ/pw0;->B:I

    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    const/4 v2, 0x0

    .line 68
    const/4 v4, 0x0

    .line 69
    :goto_0
    if-ge v2, v1, :cond_2

    .line 70
    .line 71
    iget v5, p1, Lׅ/pw0;->B:I

    .line 72
    .line 73
    add-int/lit8 v6, v5, 0x1

    .line 74
    .line 75
    iput v6, p1, Lׅ/pw0;->B:I

    .line 76
    .line 77
    add-int/lit8 v6, v4, 0x1

    .line 78
    .line 79
    invoke-virtual {v0, v4}, Ljava/nio/ByteBuffer;->get(I)B

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    aput-byte v4, v3, v5

    .line 84
    .line 85
    add-int/lit8 v2, v2, 0x1

    .line 86
    .line 87
    move v4, v6

    .line 88
    goto :goto_0

    .line 89
    :cond_2
    return-void

    .line 90
    :cond_3
    const/4 v0, -0x1

    .line 91
    invoke-virtual {p1, v0}, Lׅ/pw0;->A(I)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public final Х(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method
