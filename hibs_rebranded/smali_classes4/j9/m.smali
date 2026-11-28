.class public Lj9/m;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final g:I = 0x64

.field public static final h:I = 0x3

.field public static final i:I = 0x1

.field public static final j:I = 0x2

.field public static final k:I = 0x3

.field public static final l:I = 0x1c

.field public static final m:I = 0x4

.field public static final n:I = 0x8

.field public static final o:I = 0xc

.field public static final p:I = 0x10

.field public static final q:I = 0x20


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:[B

.field public e:I

.field public f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lj9/k;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lj9/m;->d:[B

    const/4 v1, 0x0

    .line 10
    iput v1, p0, Lj9/m;->e:I

    .line 11
    iput-object v0, p0, Lj9/m;->f:Ljava/lang/String;

    .line 12
    invoke-virtual {p1}, Lj9/k;->f()Lj9/e;

    move-result-object v0

    .line 13
    invoke-virtual {p1}, Lj9/k;->d()Lj9/o;

    move-result-object p1

    invoke-virtual {p1, v0}, Lj9/o;->b(Lj9/e;)Lj9/e;

    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lj9/e;->a()[B

    move-result-object v0

    iput-object v0, p0, Lj9/m;->d:[B

    .line 15
    invoke-virtual {p1}, Lj9/e;->b()I

    move-result p1

    add-int/lit8 p1, p1, -0x2

    iput p1, p0, Lj9/m;->c:I

    .line 16
    invoke-direct {p0}, Lj9/m;->m()V

    return-void
.end method

.method public constructor <init>(Lj9/m;)V
    .locals 2

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lj9/m;->d:[B

    const/4 v1, 0x0

    .line 19
    iput v1, p0, Lj9/m;->e:I

    .line 20
    iput-object v0, p0, Lj9/m;->f:Ljava/lang/String;

    .line 21
    iget v0, p1, Lj9/m;->a:I

    iput v0, p0, Lj9/m;->a:I

    .line 22
    iget v0, p1, Lj9/m;->c:I

    iput v0, p0, Lj9/m;->c:I

    .line 23
    iget-object v0, p1, Lj9/m;->d:[B

    iput-object v0, p0, Lj9/m;->d:[B

    .line 24
    iget v0, p1, Lj9/m;->e:I

    iput v0, p0, Lj9/m;->e:I

    .line 25
    iget-object p1, p1, Lj9/m;->f:Ljava/lang/String;

    iput-object p1, p0, Lj9/m;->f:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lj9/m;->d:[B

    const/4 v1, 0x0

    .line 3
    iput v1, p0, Lj9/m;->e:I

    .line 4
    iput-object v0, p0, Lj9/m;->f:Ljava/lang/String;

    .line 5
    invoke-static {p1}, Lcom/sun/mail/util/ASCIIUtility;->getBytes(Ljava/lang/String;)[B

    move-result-object p1

    iput-object p1, p0, Lj9/m;->d:[B

    .line 6
    array-length p1, p1

    iput p1, p0, Lj9/m;->c:I

    .line 7
    invoke-direct {p0}, Lj9/m;->m()V

    return-void
.end method

.method public static a(Ljava/lang/Exception;)Lj9/m;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "* BYE JavaMail Exception: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const/16 v0, 0xd

    .line 20
    .line 21
    const/16 v1, 0x20

    .line 22
    .line 23
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const/16 v0, 0xa

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    new-instance v0, Lj9/m;

    .line 34
    .line 35
    invoke-direct {v0, p0}, Lj9/m;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget p0, v0, Lj9/m;->e:I

    .line 39
    .line 40
    or-int/2addr p0, v1

    .line 41
    iput p0, v0, Lj9/m;->e:I

    .line 42
    .line 43
    return-object v0
.end method

.method private m()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lj9/m;->a:I

    .line 3
    .line 4
    iget-object v1, p0, Lj9/m;->d:[B

    .line 5
    .line 6
    aget-byte v0, v1, v0

    .line 7
    .line 8
    const/16 v1, 0x2b

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    iget v0, p0, Lj9/m;->e:I

    .line 14
    .line 15
    or-int/2addr v0, v2

    .line 16
    iput v0, p0, Lj9/m;->e:I

    .line 17
    .line 18
    iput v2, p0, Lj9/m;->a:I

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/16 v1, 0x2a

    .line 22
    .line 23
    if-ne v0, v1, :cond_1

    .line 24
    .line 25
    iget v0, p0, Lj9/m;->e:I

    .line 26
    .line 27
    or-int/lit8 v0, v0, 0x3

    .line 28
    .line 29
    iput v0, p0, Lj9/m;->e:I

    .line 30
    .line 31
    iput v2, p0, Lj9/m;->a:I

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget v0, p0, Lj9/m;->e:I

    .line 35
    .line 36
    or-int/lit8 v0, v0, 0x2

    .line 37
    .line 38
    iput v0, p0, Lj9/m;->e:I

    .line 39
    .line 40
    invoke-virtual {p0}, Lj9/m;->p()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lj9/m;->f:Ljava/lang/String;

    .line 45
    .line 46
    :goto_0
    iget v0, p0, Lj9/m;->a:I

    .line 47
    .line 48
    invoke-virtual {p0}, Lj9/m;->p()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    if-nez v1, :cond_2

    .line 53
    .line 54
    const-string v1, ""

    .line 55
    .line 56
    :cond_2
    const-string v2, "OK"

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_3

    .line 63
    .line 64
    iget v0, p0, Lj9/m;->e:I

    .line 65
    .line 66
    or-int/lit8 v0, v0, 0x4

    .line 67
    .line 68
    iput v0, p0, Lj9/m;->e:I

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    const-string v2, "NO"

    .line 72
    .line 73
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_4

    .line 78
    .line 79
    iget v0, p0, Lj9/m;->e:I

    .line 80
    .line 81
    or-int/lit8 v0, v0, 0x8

    .line 82
    .line 83
    iput v0, p0, Lj9/m;->e:I

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    const-string v2, "BAD"

    .line 87
    .line 88
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_5

    .line 93
    .line 94
    iget v0, p0, Lj9/m;->e:I

    .line 95
    .line 96
    or-int/lit8 v0, v0, 0xc

    .line 97
    .line 98
    iput v0, p0, Lj9/m;->e:I

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_5
    const-string v2, "BYE"

    .line 102
    .line 103
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_6

    .line 108
    .line 109
    iget v0, p0, Lj9/m;->e:I

    .line 110
    .line 111
    or-int/lit8 v0, v0, 0x10

    .line 112
    .line 113
    iput v0, p0, Lj9/m;->e:I

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_6
    iput v0, p0, Lj9/m;->a:I

    .line 117
    .line 118
    :goto_1
    iget v0, p0, Lj9/m;->a:I

    .line 119
    .line 120
    iput v0, p0, Lj9/m;->b:I

    .line 121
    .line 122
    return-void
.end method


# virtual methods
.method public A()V
    .locals 1

    .line 1
    iget v0, p0, Lj9/m;->b:I

    .line 2
    .line 3
    iput v0, p0, Lj9/m;->a:I

    .line 4
    .line 5
    return-void
.end method

.method public B(I)V
    .locals 1

    .line 1
    iget v0, p0, Lj9/m;->a:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    iput v0, p0, Lj9/m;->a:I

    .line 5
    .line 6
    return-void
.end method

.method public C()V
    .locals 3

    .line 1
    :goto_0
    iget v0, p0, Lj9/m;->a:I

    .line 2
    .line 3
    iget v1, p0, Lj9/m;->c:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lj9/m;->d:[B

    .line 8
    .line 9
    aget-byte v1, v1, v0

    .line 10
    .line 11
    const/16 v2, 0x20

    .line 12
    .line 13
    if-eq v1, v2, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 17
    .line 18
    iput v0, p0, Lj9/m;->a:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    :goto_1
    return-void
.end method

.method public D()V
    .locals 3

    .line 1
    :goto_0
    iget v0, p0, Lj9/m;->a:I

    .line 2
    .line 3
    iget v1, p0, Lj9/m;->c:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lj9/m;->d:[B

    .line 8
    .line 9
    aget-byte v1, v1, v0

    .line 10
    .line 11
    const/16 v2, 0x20

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 17
    .line 18
    iput v0, p0, Lj9/m;->a:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    :goto_1
    return-void
.end method

.method public b()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lj9/m;->C()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lj9/m;->d:[B

    .line 5
    .line 6
    iget v1, p0, Lj9/m;->a:I

    .line 7
    .line 8
    iget v2, p0, Lj9/m;->c:I

    .line 9
    .line 10
    invoke-static {v0, v1, v2}, Lcom/sun/mail/util/ASCIIUtility;->toString([BII)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/m;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, Lj9/m;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public e()Z
    .locals 2

    .line 1
    iget v0, p0, Lj9/m;->e:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x1c

    .line 4
    .line 5
    const/16 v1, 0xc

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public f()Z
    .locals 2

    .line 1
    iget v0, p0, Lj9/m;->e:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x1c

    .line 4
    .line 5
    const/16 v1, 0x10

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public g()Z
    .locals 2

    .line 1
    iget v0, p0, Lj9/m;->e:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x3

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public h()Z
    .locals 2

    .line 1
    iget v0, p0, Lj9/m;->e:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x1c

    .line 4
    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public i()Z
    .locals 2

    .line 1
    iget v0, p0, Lj9/m;->e:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x1c

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public j()Z
    .locals 2

    .line 1
    iget v0, p0, Lj9/m;->e:I

    .line 2
    .line 3
    const/16 v1, 0x20

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public k()Z
    .locals 2

    .line 1
    iget v0, p0, Lj9/m;->e:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x3

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public l()Z
    .locals 2

    .line 1
    iget v0, p0, Lj9/m;->e:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final n(ZZ)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lj9/m;->C()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lj9/m;->d:[B

    .line 5
    .line 6
    iget v1, p0, Lj9/m;->a:I

    .line 7
    .line 8
    aget-byte v0, v0, v1

    .line 9
    .line 10
    const/16 v2, 0x22

    .line 11
    .line 12
    if-ne v0, v2, :cond_4

    .line 13
    .line 14
    add-int/lit8 v3, v1, 0x1

    .line 15
    .line 16
    iput v3, p0, Lj9/m;->a:I

    .line 17
    .line 18
    move p1, v3

    .line 19
    :goto_0
    iget-object v0, p0, Lj9/m;->d:[B

    .line 20
    .line 21
    iget v1, p0, Lj9/m;->a:I

    .line 22
    .line 23
    aget-byte v4, v0, v1

    .line 24
    .line 25
    if-ne v4, v2, :cond_1

    .line 26
    .line 27
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    iput v1, p0, Lj9/m;->a:I

    .line 30
    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    invoke-static {v0, v3, p1}, Lcom/sun/mail/util/ASCIIUtility;->toString([BII)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :cond_0
    new-instance p2, Lj9/e;

    .line 39
    .line 40
    sub-int/2addr p1, v3

    .line 41
    invoke-direct {p2, v0, v3, p1}, Lj9/e;-><init>([BII)V

    .line 42
    .line 43
    .line 44
    return-object p2

    .line 45
    :cond_1
    const/16 v5, 0x5c

    .line 46
    .line 47
    if-ne v4, v5, :cond_2

    .line 48
    .line 49
    add-int/lit8 v1, v1, 0x1

    .line 50
    .line 51
    iput v1, p0, Lj9/m;->a:I

    .line 52
    .line 53
    :cond_2
    iget v1, p0, Lj9/m;->a:I

    .line 54
    .line 55
    if-eq v1, p1, :cond_3

    .line 56
    .line 57
    aget-byte v4, v0, v1

    .line 58
    .line 59
    aput-byte v4, v0, p1

    .line 60
    .line 61
    :cond_3
    add-int/lit8 p1, p1, 0x1

    .line 62
    .line 63
    add-int/lit8 v1, v1, 0x1

    .line 64
    .line 65
    iput v1, p0, Lj9/m;->a:I

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_4
    const/16 v2, 0x7b

    .line 69
    .line 70
    const/4 v3, 0x0

    .line 71
    if-ne v0, v2, :cond_7

    .line 72
    .line 73
    add-int/lit8 v2, v1, 0x1

    .line 74
    .line 75
    iput v2, p0, Lj9/m;->a:I

    .line 76
    .line 77
    :goto_1
    iget-object p1, p0, Lj9/m;->d:[B

    .line 78
    .line 79
    iget v0, p0, Lj9/m;->a:I

    .line 80
    .line 81
    aget-byte v1, p1, v0

    .line 82
    .line 83
    const/16 v4, 0x7d

    .line 84
    .line 85
    if-ne v1, v4, :cond_6

    .line 86
    .line 87
    :try_start_0
    invoke-static {p1, v2, v0}, Lcom/sun/mail/util/ASCIIUtility;->parseInt([BII)I

    .line 88
    .line 89
    .line 90
    move-result p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    iget v0, p0, Lj9/m;->a:I

    .line 92
    .line 93
    add-int/lit8 v0, v0, 0x3

    .line 94
    .line 95
    add-int v1, v0, p1

    .line 96
    .line 97
    iput v1, p0, Lj9/m;->a:I

    .line 98
    .line 99
    if-eqz p2, :cond_5

    .line 100
    .line 101
    iget-object p1, p0, Lj9/m;->d:[B

    .line 102
    .line 103
    invoke-static {p1, v0, v1}, Lcom/sun/mail/util/ASCIIUtility;->toString([BII)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    return-object p1

    .line 108
    :cond_5
    new-instance p2, Lj9/e;

    .line 109
    .line 110
    iget-object v1, p0, Lj9/m;->d:[B

    .line 111
    .line 112
    invoke-direct {p2, v1, v0, p1}, Lj9/e;-><init>([BII)V

    .line 113
    .line 114
    .line 115
    return-object p2

    .line 116
    :catch_0
    return-object v3

    .line 117
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 118
    .line 119
    iput v0, p0, Lj9/m;->a:I

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_7
    if-eqz p1, :cond_9

    .line 123
    .line 124
    invoke-virtual {p0}, Lj9/m;->p()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    if-eqz p2, :cond_8

    .line 129
    .line 130
    return-object p1

    .line 131
    :cond_8
    new-instance p1, Lj9/e;

    .line 132
    .line 133
    iget-object p2, p0, Lj9/m;->d:[B

    .line 134
    .line 135
    iget v0, p0, Lj9/m;->a:I

    .line 136
    .line 137
    invoke-direct {p1, p2, v1, v0}, Lj9/e;-><init>([BII)V

    .line 138
    .line 139
    .line 140
    return-object p1

    .line 141
    :cond_9
    const/16 p1, 0x4e

    .line 142
    .line 143
    if-eq v0, p1, :cond_b

    .line 144
    .line 145
    const/16 p1, 0x6e

    .line 146
    .line 147
    if-ne v0, p1, :cond_a

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_a
    return-object v3

    .line 151
    :cond_b
    :goto_2
    add-int/lit8 v1, v1, 0x3

    .line 152
    .line 153
    iput v1, p0, Lj9/m;->a:I

    .line 154
    .line 155
    return-object v3
.end method

.method public o()B
    .locals 2

    .line 1
    iget v0, p0, Lj9/m;->a:I

    .line 2
    .line 3
    iget v1, p0, Lj9/m;->c:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lj9/m;->d:[B

    .line 8
    .line 9
    aget-byte v0, v1, v0

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method public p()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lj9/m;->q(C)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public q(C)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lj9/m;->C()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lj9/m;->a:I

    .line 5
    .line 6
    iget v1, p0, Lj9/m;->c:I

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return-object p1

    .line 12
    :cond_0
    :goto_0
    iget v1, p0, Lj9/m;->a:I

    .line 13
    .line 14
    iget v2, p0, Lj9/m;->c:I

    .line 15
    .line 16
    if-ge v1, v2, :cond_2

    .line 17
    .line 18
    iget-object v2, p0, Lj9/m;->d:[B

    .line 19
    .line 20
    aget-byte v2, v2, v1

    .line 21
    .line 22
    const/16 v3, 0x20

    .line 23
    .line 24
    if-le v2, v3, :cond_2

    .line 25
    .line 26
    const/16 v3, 0x28

    .line 27
    .line 28
    if-eq v2, v3, :cond_2

    .line 29
    .line 30
    const/16 v3, 0x29

    .line 31
    .line 32
    if-eq v2, v3, :cond_2

    .line 33
    .line 34
    const/16 v3, 0x25

    .line 35
    .line 36
    if-eq v2, v3, :cond_2

    .line 37
    .line 38
    const/16 v3, 0x2a

    .line 39
    .line 40
    if-eq v2, v3, :cond_2

    .line 41
    .line 42
    const/16 v3, 0x22

    .line 43
    .line 44
    if-eq v2, v3, :cond_2

    .line 45
    .line 46
    const/16 v3, 0x5c

    .line 47
    .line 48
    if-eq v2, v3, :cond_2

    .line 49
    .line 50
    const/16 v3, 0x7f

    .line 51
    .line 52
    if-eq v2, v3, :cond_2

    .line 53
    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    if-ne v2, p1, :cond_1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 60
    .line 61
    iput v1, p0, Lj9/m;->a:I

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    :goto_1
    iget-object p1, p0, Lj9/m;->d:[B

    .line 65
    .line 66
    invoke-static {p1, v0, v1}, Lcom/sun/mail/util/ASCIIUtility;->toString([BII)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    return-object p1
.end method

.method public r()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, v0}, Lj9/m;->n(ZZ)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    check-cast v0, Ljava/lang/String;

    .line 7
    .line 8
    return-object v0
.end method

.method public s()B
    .locals 3

    .line 1
    iget v0, p0, Lj9/m;->a:I

    .line 2
    .line 3
    iget v1, p0, Lj9/m;->c:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lj9/m;->d:[B

    .line 8
    .line 9
    add-int/lit8 v2, v0, 0x1

    .line 10
    .line 11
    iput v2, p0, Lj9/m;->a:I

    .line 12
    .line 13
    aget-byte v0, v1, v0

    .line 14
    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public t()Lj9/e;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lj9/m;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lj9/m;->C()V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lj9/e;

    .line 11
    .line 12
    iget-object v1, p0, Lj9/m;->d:[B

    .line 13
    .line 14
    iget v2, p0, Lj9/m;->a:I

    .line 15
    .line 16
    iget v3, p0, Lj9/m;->c:I

    .line 17
    .line 18
    sub-int/2addr v3, v2

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lj9/e;-><init>([BII)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    invoke-virtual {p0, v0, v0}, Lj9/m;->n(ZZ)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lj9/e;

    .line 29
    .line 30
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lj9/m;->d:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget v2, p0, Lj9/m;->c:I

    .line 5
    .line 6
    invoke-static {v0, v1, v2}, Lcom/sun/mail/util/ASCIIUtility;->toString([BII)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public u()Ljava/io/ByteArrayInputStream;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lj9/m;->t()Lj9/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lj9/e;->g()Ljava/io/ByteArrayInputStream;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public v()J
    .locals 3

    .line 1
    invoke-virtual {p0}, Lj9/m;->C()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lj9/m;->a:I

    .line 5
    .line 6
    :goto_0
    iget v1, p0, Lj9/m;->a:I

    .line 7
    .line 8
    iget v2, p0, Lj9/m;->c:I

    .line 9
    .line 10
    if-ge v1, v2, :cond_1

    .line 11
    .line 12
    iget-object v2, p0, Lj9/m;->d:[B

    .line 13
    .line 14
    aget-byte v1, v2, v1

    .line 15
    .line 16
    int-to-char v1, v1

    .line 17
    invoke-static {v1}, Ljava/lang/Character;->isDigit(C)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget v1, p0, Lj9/m;->a:I

    .line 25
    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    iput v1, p0, Lj9/m;->a:I

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    :goto_1
    iget v1, p0, Lj9/m;->a:I

    .line 32
    .line 33
    if-le v1, v0, :cond_2

    .line 34
    .line 35
    :try_start_0
    iget-object v2, p0, Lj9/m;->d:[B

    .line 36
    .line 37
    invoke-static {v2, v0, v1}, Lcom/sun/mail/util/ASCIIUtility;->parseLong([BII)J

    .line 38
    .line 39
    .line 40
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    return-wide v0

    .line 42
    :catch_0
    :cond_2
    const-wide/16 v0, -0x1

    .line 43
    .line 44
    return-wide v0
.end method

.method public w()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lj9/m;->C()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lj9/m;->a:I

    .line 5
    .line 6
    :goto_0
    iget v1, p0, Lj9/m;->a:I

    .line 7
    .line 8
    iget v2, p0, Lj9/m;->c:I

    .line 9
    .line 10
    if-ge v1, v2, :cond_1

    .line 11
    .line 12
    iget-object v2, p0, Lj9/m;->d:[B

    .line 13
    .line 14
    aget-byte v1, v2, v1

    .line 15
    .line 16
    int-to-char v1, v1

    .line 17
    invoke-static {v1}, Ljava/lang/Character;->isDigit(C)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget v1, p0, Lj9/m;->a:I

    .line 25
    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    iput v1, p0, Lj9/m;->a:I

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    :goto_1
    iget v1, p0, Lj9/m;->a:I

    .line 32
    .line 33
    if-le v1, v0, :cond_2

    .line 34
    .line 35
    :try_start_0
    iget-object v2, p0, Lj9/m;->d:[B

    .line 36
    .line 37
    invoke-static {v2, v0, v1}, Lcom/sun/mail/util/ASCIIUtility;->parseInt([BII)I

    .line 38
    .line 39
    .line 40
    move-result v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    return v0

    .line 42
    :catch_0
    :cond_2
    const/4 v0, -0x1

    .line 43
    return v0
.end method

.method public x()Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1}, Lj9/m;->n(ZZ)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0
.end method

.method public y(C)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lj9/m;->C()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lj9/m;->a:I

    .line 5
    .line 6
    iget v1, p0, Lj9/m;->c:I

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return-object p1

    .line 12
    :cond_0
    :goto_0
    iget v1, p0, Lj9/m;->a:I

    .line 13
    .line 14
    iget v2, p0, Lj9/m;->c:I

    .line 15
    .line 16
    if-ge v1, v2, :cond_2

    .line 17
    .line 18
    iget-object v2, p0, Lj9/m;->d:[B

    .line 19
    .line 20
    aget-byte v2, v2, v1

    .line 21
    .line 22
    if-ne v2, p1, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    iput v1, p0, Lj9/m;->a:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    :goto_1
    iget-object p1, p0, Lj9/m;->d:[B

    .line 31
    .line 32
    invoke-static {p1, v0, v1}, Lcom/sun/mail/util/ASCIIUtility;->toString([BII)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public z()[Ljava/lang/String;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lj9/m;->C()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lj9/m;->d:[B

    .line 5
    .line 6
    iget v1, p0, Lj9/m;->a:I

    .line 7
    .line 8
    aget-byte v0, v0, v1

    .line 9
    .line 10
    const/16 v2, 0x28

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    if-eq v0, v2, :cond_0

    .line 14
    .line 15
    return-object v3

    .line 16
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    iput v1, p0, Lj9/m;->a:I

    .line 19
    .line 20
    new-instance v0, Ljava/util/Vector;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0}, Lj9/m;->x()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lj9/m;->d:[B

    .line 33
    .line 34
    iget v2, p0, Lj9/m;->a:I

    .line 35
    .line 36
    add-int/lit8 v4, v2, 0x1

    .line 37
    .line 38
    iput v4, p0, Lj9/m;->a:I

    .line 39
    .line 40
    aget-byte v1, v1, v2

    .line 41
    .line 42
    const/16 v2, 0x29

    .line 43
    .line 44
    if-ne v1, v2, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-lez v1, :cond_2

    .line 51
    .line 52
    new-array v1, v1, [Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-object v1

    .line 58
    :cond_2
    return-object v3
.end method
