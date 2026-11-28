.class public abstract Lorg/mozilla/intl/chardet/nsVerifier;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static final eBitSft4bits:I = 0x2

.field static final eError:B = 0x1t

.field static final eItsMe:B = 0x2t

.field static final eSftMsk4bits:I = 0x7

.field static final eStart:B = 0x0t

.field static final eUnitMsk4bits:I = 0xf

.field static final eidxSft4bits:I = 0x3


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

.method public static getNextState(Lorg/mozilla/intl/chardet/nsVerifier;BB)B
    .locals 4

    .line 1
    invoke-virtual {p0}, Lorg/mozilla/intl/chardet/nsVerifier;->states()[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lorg/mozilla/intl/chardet/nsVerifier;->stFactor()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    mul-int v1, v1, p2

    .line 10
    .line 11
    invoke-virtual {p0}, Lorg/mozilla/intl/chardet/nsVerifier;->cclass()[I

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    and-int/lit16 v3, p1, 0xff

    .line 16
    .line 17
    shr-int/lit8 v3, v3, 0x3

    .line 18
    .line 19
    aget v2, v2, v3

    .line 20
    .line 21
    and-int/lit8 p1, p1, 0x7

    .line 22
    .line 23
    shl-int/lit8 p1, p1, 0x2

    .line 24
    .line 25
    shr-int/2addr v2, p1

    .line 26
    and-int/lit8 v2, v2, 0xf

    .line 27
    .line 28
    add-int/2addr v1, v2

    .line 29
    and-int/lit16 v1, v1, 0xff

    .line 30
    .line 31
    shr-int/lit8 v1, v1, 0x3

    .line 32
    .line 33
    aget v0, v0, v1

    .line 34
    .line 35
    invoke-virtual {p0}, Lorg/mozilla/intl/chardet/nsVerifier;->stFactor()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    mul-int p2, p2, v1

    .line 40
    .line 41
    invoke-virtual {p0}, Lorg/mozilla/intl/chardet/nsVerifier;->cclass()[I

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    aget p0, p0, v3

    .line 46
    .line 47
    shr-int/2addr p0, p1

    .line 48
    and-int/lit8 p0, p0, 0xf

    .line 49
    .line 50
    add-int/2addr p2, p0

    .line 51
    and-int/lit8 p0, p2, 0x7

    .line 52
    .line 53
    shl-int/lit8 p0, p0, 0x2

    .line 54
    .line 55
    shr-int p0, v0, p0

    .line 56
    .line 57
    and-int/lit8 p0, p0, 0xf

    .line 58
    .line 59
    int-to-byte p0, p0

    .line 60
    return p0
.end method


# virtual methods
.method public abstract cclass()[I
.end method

.method public abstract charset()Ljava/lang/String;
.end method

.method public abstract isUCS2()Z
.end method

.method public abstract stFactor()I
.end method

.method public abstract states()[I
.end method
