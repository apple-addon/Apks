.class public final Lorg/apache/log4j/pattern/FormattingInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final DEFAULT:Lorg/apache/log4j/pattern/FormattingInfo;

.field private static final SPACES:[C


# instance fields
.field private final leftAlign:Z

.field private final maxLength:I

.field private final minLength:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [C

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lorg/apache/log4j/pattern/FormattingInfo;->SPACES:[C

    .line 9
    .line 10
    new-instance v0, Lorg/apache/log4j/pattern/FormattingInfo;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const v2, 0x7fffffff

    .line 14
    .line 15
    .line 16
    invoke-direct {v0, v1, v1, v2}, Lorg/apache/log4j/pattern/FormattingInfo;-><init>(ZII)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lorg/apache/log4j/pattern/FormattingInfo;->DEFAULT:Lorg/apache/log4j/pattern/FormattingInfo;

    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :array_0
    .array-data 2
        0x20s
        0x20s
        0x20s
        0x20s
        0x20s
        0x20s
        0x20s
        0x20s
    .end array-data
.end method

.method public constructor <init>(ZII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lorg/apache/log4j/pattern/FormattingInfo;->leftAlign:Z

    .line 5
    .line 6
    iput p2, p0, Lorg/apache/log4j/pattern/FormattingInfo;->minLength:I

    .line 7
    .line 8
    iput p3, p0, Lorg/apache/log4j/pattern/FormattingInfo;->maxLength:I

    .line 9
    .line 10
    return-void
.end method

.method public static getDefault()Lorg/apache/log4j/pattern/FormattingInfo;
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/log4j/pattern/FormattingInfo;->DEFAULT:Lorg/apache/log4j/pattern/FormattingInfo;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public format(ILjava/lang/StringBuffer;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sub-int/2addr v0, p1

    .line 6
    iget v1, p0, Lorg/apache/log4j/pattern/FormattingInfo;->maxLength:I

    .line 7
    .line 8
    if-le v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->length()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget v1, p0, Lorg/apache/log4j/pattern/FormattingInfo;->maxLength:I

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    invoke-virtual {p2, p1, v0}, Ljava/lang/StringBuffer;->delete(II)Ljava/lang/StringBuffer;

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    iget v1, p0, Lorg/apache/log4j/pattern/FormattingInfo;->minLength:I

    .line 22
    .line 23
    if-ge v0, v1, :cond_3

    .line 24
    .line 25
    iget-boolean v2, p0, Lorg/apache/log4j/pattern/FormattingInfo;->leftAlign:Z

    .line 26
    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->length()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget v1, p0, Lorg/apache/log4j/pattern/FormattingInfo;->minLength:I

    .line 34
    .line 35
    add-int/2addr p1, v1

    .line 36
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->setLength(I)V

    .line 37
    .line 38
    .line 39
    :goto_0
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->length()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-ge v0, p1, :cond_3

    .line 44
    .line 45
    const/16 p1, 0x20

    .line 46
    .line 47
    invoke-virtual {p2, v0, p1}, Ljava/lang/StringBuffer;->setCharAt(IC)V

    .line 48
    .line 49
    .line 50
    add-int/lit8 v0, v0, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    sub-int/2addr v1, v0

    .line 54
    :goto_1
    const/16 v0, 0x8

    .line 55
    .line 56
    if-le v1, v0, :cond_2

    .line 57
    .line 58
    sget-object v0, Lorg/apache/log4j/pattern/FormattingInfo;->SPACES:[C

    .line 59
    .line 60
    invoke-virtual {p2, p1, v0}, Ljava/lang/StringBuffer;->insert(I[C)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    add-int/lit8 v1, v1, -0x8

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    sget-object v0, Lorg/apache/log4j/pattern/FormattingInfo;->SPACES:[C

    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    invoke-virtual {p2, p1, v0, v2, v1}, Ljava/lang/StringBuffer;->insert(I[CII)Ljava/lang/StringBuffer;

    .line 70
    .line 71
    .line 72
    :cond_3
    :goto_2
    return-void
.end method

.method public getMaxLength()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/apache/log4j/pattern/FormattingInfo;->maxLength:I

    .line 2
    .line 3
    return v0
.end method

.method public getMinLength()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/apache/log4j/pattern/FormattingInfo;->minLength:I

    .line 2
    .line 3
    return v0
.end method

.method public isLeftAligned()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lorg/apache/log4j/pattern/FormattingInfo;->leftAlign:Z

    .line 2
    .line 3
    return v0
.end method
