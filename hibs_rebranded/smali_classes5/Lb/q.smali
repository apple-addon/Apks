.class public LLb/q;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static c:[B

.field public static d:I

.field public static e:I

.field public static f:I


# instance fields
.field public a:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

.field public b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x2

    .line 3
    new-array v2, v1, [B

    .line 4
    .line 5
    fill-array-data v2, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v2, LLb/q;->c:[B

    .line 9
    .line 10
    sput v1, LLb/q;->d:I

    .line 11
    .line 12
    sput v1, LLb/q;->e:I

    .line 13
    .line 14
    sput v0, LLb/q;->f:I

    .line 15
    .line 16
    return-void

    .line 17
    :array_0
    .array-data 1
        0x4t
        0x1t
    .end array-data
.end method

.method public constructor <init>(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;Ljava/lang/String;)V
    .locals 0

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    iput-object p1, p0, LLb/q;->a:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 25
    iput-object p2, p0, LLb/q;->b:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>([B)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    array-length v0, p1

    sget v1, LLb/q;->d:I

    sget v2, LLb/q;->e:I

    add-int/2addr v1, v2

    if-lt v0, v1, :cond_5

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 3
    :goto_0
    sget-object v2, LLb/q;->c:[B

    array-length v3, v2

    if-ge v1, v3, :cond_1

    .line 4
    aget-byte v2, v2, v1

    aget-byte v3, p1, v1

    if-ne v2, v3, :cond_0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :cond_1
    add-int/lit8 v2, v1, 0x1

    .line 6
    aget-byte v3, p1, v1

    shl-int/lit8 v3, v3, 0x8

    const v4, 0xff00

    and-int/2addr v3, v4

    add-int/lit8 v1, v1, 0x2

    .line 7
    aget-byte v2, p1, v2

    and-int/lit16 v2, v2, 0xff

    or-int/2addr v2, v3

    .line 8
    array-length v3, p1

    add-int v5, v1, v2

    if-lt v3, v5, :cond_4

    .line 9
    new-array v3, v2, [B

    .line 10
    invoke-static {p1, v1, v3, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    invoke-static {v3}, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;->getInstance(Ljava/lang/Object;)Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    move-result-object v0

    iput-object v0, p0, LLb/q;->a:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 12
    array-length v0, p1

    sget v1, LLb/q;->f:I

    add-int/2addr v1, v5

    if-lt v0, v1, :cond_3

    add-int/lit8 v0, v5, 0x1

    .line 13
    aget-byte v1, p1, v5

    shl-int/lit8 v1, v1, 0x18

    const/high16 v2, -0x1000000

    and-int/2addr v1, v2

    add-int/lit8 v2, v5, 0x2

    .line 14
    aget-byte v0, p1, v0

    shl-int/lit8 v0, v0, 0x10

    const/high16 v3, 0xff0000

    and-int/2addr v0, v3

    or-int/2addr v0, v1

    add-int/lit8 v1, v5, 0x3

    .line 15
    aget-byte v2, p1, v2

    shl-int/lit8 v2, v2, 0x8

    and-int/2addr v2, v4

    or-int/2addr v0, v2

    add-int/lit8 v5, v5, 0x4

    .line 16
    aget-byte v1, p1, v1

    and-int/lit16 v1, v1, 0xff

    or-int/2addr v0, v1

    .line 17
    array-length v1, p1

    add-int v2, v5, v0

    if-lt v1, v2, :cond_2

    .line 18
    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, p1, v5, v0}, Ljava/lang/String;-><init>([BII)V

    iput-object v1, p0, LLb/q;->b:Ljava/lang/String;

    return-void

    .line 19
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    .line 20
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    .line 21
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    .line 22
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, LLb/q;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    check-cast p1, LLb/q;

    .line 6
    .line 7
    iget-object v0, p0, LLb/q;->a:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 8
    .line 9
    iget-object v1, p1, LLb/q;->a:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 10
    .line 11
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, LLb/q;->b:Ljava/lang/String;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    iget-object v1, p1, LLb/q;->b:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    :cond_0
    if-eqz v0, :cond_2

    .line 26
    .line 27
    iget-object p1, p1, LLb/q;->b:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    :cond_1
    const/4 p1, 0x1

    .line 36
    return p1

    .line 37
    :cond_2
    const/4 p1, 0x0

    .line 38
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LLb/q;->a:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/q;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
