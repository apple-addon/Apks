.class Ljavax/mail/internet/AsciiOutputStream;
.super Ljava/io/OutputStream;
.source "SourceFile"


# instance fields
.field private ascii:I

.field private badEOL:Z

.field private breakOnNonAscii:Z

.field private checkEOL:Z

.field private lastb:I

.field private linelen:I

.field private longLine:Z

.field private non_ascii:I

.field private ret:I


# direct methods
.method public constructor <init>(ZZ)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Ljavax/mail/internet/AsciiOutputStream;->ascii:I

    .line 6
    .line 7
    iput v0, p0, Ljavax/mail/internet/AsciiOutputStream;->non_ascii:I

    .line 8
    .line 9
    iput v0, p0, Ljavax/mail/internet/AsciiOutputStream;->linelen:I

    .line 10
    .line 11
    iput-boolean v0, p0, Ljavax/mail/internet/AsciiOutputStream;->longLine:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Ljavax/mail/internet/AsciiOutputStream;->badEOL:Z

    .line 14
    .line 15
    iput-boolean v0, p0, Ljavax/mail/internet/AsciiOutputStream;->checkEOL:Z

    .line 16
    .line 17
    iput v0, p0, Ljavax/mail/internet/AsciiOutputStream;->lastb:I

    .line 18
    .line 19
    iput v0, p0, Ljavax/mail/internet/AsciiOutputStream;->ret:I

    .line 20
    .line 21
    iput-boolean p1, p0, Ljavax/mail/internet/AsciiOutputStream;->breakOnNonAscii:Z

    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    :cond_0
    iput-boolean v0, p0, Ljavax/mail/internet/AsciiOutputStream;->checkEOL:Z

    .line 29
    .line 30
    return-void
.end method

.method private final check(I)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    and-int/lit16 p1, p1, 0xff

    .line 2
    .line 3
    iget-boolean v0, p0, Ljavax/mail/internet/AsciiOutputStream;->checkEOL:Z

    .line 4
    .line 5
    const/16 v1, 0xa

    .line 6
    .line 7
    const/16 v2, 0xd

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget v0, p0, Ljavax/mail/internet/AsciiOutputStream;->lastb:I

    .line 13
    .line 14
    if-ne v0, v2, :cond_0

    .line 15
    .line 16
    if-ne p1, v1, :cond_1

    .line 17
    .line 18
    :cond_0
    if-eq v0, v2, :cond_2

    .line 19
    .line 20
    if-ne p1, v1, :cond_2

    .line 21
    .line 22
    :cond_1
    iput-boolean v3, p0, Ljavax/mail/internet/AsciiOutputStream;->badEOL:Z

    .line 23
    .line 24
    :cond_2
    if-eq p1, v2, :cond_4

    .line 25
    .line 26
    if-ne p1, v1, :cond_3

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_3
    iget v0, p0, Ljavax/mail/internet/AsciiOutputStream;->linelen:I

    .line 30
    .line 31
    add-int/2addr v0, v3

    .line 32
    iput v0, p0, Ljavax/mail/internet/AsciiOutputStream;->linelen:I

    .line 33
    .line 34
    const/16 v1, 0x3e6

    .line 35
    .line 36
    if-le v0, v1, :cond_5

    .line 37
    .line 38
    iput-boolean v3, p0, Ljavax/mail/internet/AsciiOutputStream;->longLine:Z

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_4
    :goto_0
    const/4 v0, 0x0

    .line 42
    iput v0, p0, Ljavax/mail/internet/AsciiOutputStream;->linelen:I

    .line 43
    .line 44
    :cond_5
    :goto_1
    invoke-static {p1}, Ljavax/mail/internet/MimeUtility;->nonascii(I)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_7

    .line 49
    .line 50
    iget v0, p0, Ljavax/mail/internet/AsciiOutputStream;->non_ascii:I

    .line 51
    .line 52
    add-int/2addr v0, v3

    .line 53
    iput v0, p0, Ljavax/mail/internet/AsciiOutputStream;->non_ascii:I

    .line 54
    .line 55
    iget-boolean v0, p0, Ljavax/mail/internet/AsciiOutputStream;->breakOnNonAscii:Z

    .line 56
    .line 57
    if-nez v0, :cond_6

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_6
    const/4 p1, 0x3

    .line 61
    iput p1, p0, Ljavax/mail/internet/AsciiOutputStream;->ret:I

    .line 62
    .line 63
    new-instance p1, Ljava/io/EOFException;

    .line 64
    .line 65
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 66
    .line 67
    .line 68
    throw p1

    .line 69
    :cond_7
    iget v0, p0, Ljavax/mail/internet/AsciiOutputStream;->ascii:I

    .line 70
    .line 71
    add-int/2addr v0, v3

    .line 72
    iput v0, p0, Ljavax/mail/internet/AsciiOutputStream;->ascii:I

    .line 73
    .line 74
    :goto_2
    iput p1, p0, Ljavax/mail/internet/AsciiOutputStream;->lastb:I

    .line 75
    .line 76
    return-void
.end method


# virtual methods
.method public getAscii()I
    .locals 4

    .line 1
    iget v0, p0, Ljavax/mail/internet/AsciiOutputStream;->ret:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    iget-boolean v0, p0, Ljavax/mail/internet/AsciiOutputStream;->badEOL:Z

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    return v1

    .line 12
    :cond_1
    iget v0, p0, Ljavax/mail/internet/AsciiOutputStream;->non_ascii:I

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    if-nez v0, :cond_3

    .line 16
    .line 17
    iget-boolean v0, p0, Ljavax/mail/internet/AsciiOutputStream;->longLine:Z

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    return v2

    .line 22
    :cond_2
    const/4 v0, 0x1

    .line 23
    return v0

    .line 24
    :cond_3
    iget v3, p0, Ljavax/mail/internet/AsciiOutputStream;->ascii:I

    .line 25
    .line 26
    if-le v3, v0, :cond_4

    .line 27
    .line 28
    return v2

    .line 29
    :cond_4
    return v1
.end method

.method public write(I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ljavax/mail/internet/AsciiOutputStream;->check(I)V

    return-void
.end method

.method public write([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Ljavax/mail/internet/AsciiOutputStream;->write([BII)V

    return-void
.end method

.method public write([BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    add-int/2addr p3, p2

    :goto_0
    if-lt p2, p3, :cond_0

    return-void

    .line 3
    :cond_0
    aget-byte v0, p1, p2

    invoke-direct {p0, v0}, Ljavax/mail/internet/AsciiOutputStream;->check(I)V

    add-int/lit8 p2, p2, 0x1

    goto :goto_0
.end method
