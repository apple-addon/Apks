.class public LXb/i0;
.super Ljava/io/IOException;
.source "SourceFile"

# interfaces
.implements LXb/p;
.implements LXb/g;
.implements LXb/Q0;


# instance fields
.field public a:I

.field public b:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/io/IOException;-><init>()V

    return-void
.end method

.method public constructor <init>(ILjava/lang/Throwable;)V
    .locals 1

    .line 5
    invoke-static {p1}, LXb/i0;->a(I)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 6
    invoke-static {p1}, LXb/i0;->e(I)I

    move-result p1

    iput p1, p0, LXb/i0;->a:I

    .line 7
    iput-object p2, p0, LXb/i0;->b:Ljava/lang/Throwable;

    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    invoke-static {p1}, LXb/i0;->b(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-static {p1}, LXb/i0;->a(I)Ljava/lang/String;

    move-result-object v0

    :goto_0
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    if-eqz p2, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    invoke-static {p1}, LXb/i0;->e(I)I

    move-result p1

    :goto_1
    iput p1, p0, LXb/i0;->a:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 8
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    const p1, -0x3fffffff    # -2.0000002f

    .line 9
    iput p1, p0, LXb/i0;->a:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 10
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 11
    iput-object p2, p0, LXb/i0;->b:Ljava/lang/Throwable;

    const p1, -0x3fffffff    # -2.0000002f

    .line 12
    iput p1, p0, LXb/i0;->a:I

    return-void
.end method

.method public static a(I)Ljava/lang/String;
    .locals 5

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, "NT_STATUS_SUCCESS"

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const/high16 v0, -0x40000000    # -2.0f

    .line 7
    .line 8
    and-int v1, p0, v0

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v0, :cond_3

    .line 12
    .line 13
    sget-object v0, LXb/p;->c4:[I

    .line 14
    .line 15
    array-length v0, v0

    .line 16
    sub-int/2addr v0, v2

    .line 17
    :goto_0
    if-lt v0, v2, :cond_6

    .line 18
    .line 19
    add-int v1, v2, v0

    .line 20
    .line 21
    div-int/lit8 v1, v1, 0x2

    .line 22
    .line 23
    sget-object v3, LXb/p;->c4:[I

    .line 24
    .line 25
    aget v3, v3, v1

    .line 26
    .line 27
    if-le p0, v3, :cond_1

    .line 28
    .line 29
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    move v2, v1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    if-ge p0, v3, :cond_2

    .line 34
    .line 35
    add-int/lit8 v1, v1, -0x1

    .line 36
    .line 37
    move v0, v1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    sget-object p0, LXb/p;->d4:[Ljava/lang/String;

    .line 40
    .line 41
    aget-object p0, p0, v1

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_3
    sget-object v0, LXb/g;->L2:[[I

    .line 45
    .line 46
    array-length v0, v0

    .line 47
    sub-int/2addr v0, v2

    .line 48
    const/4 v1, 0x0

    .line 49
    const/4 v2, 0x0

    .line 50
    :goto_1
    if-lt v0, v2, :cond_6

    .line 51
    .line 52
    add-int v3, v2, v0

    .line 53
    .line 54
    div-int/lit8 v3, v3, 0x2

    .line 55
    .line 56
    sget-object v4, LXb/g;->L2:[[I

    .line 57
    .line 58
    aget-object v4, v4, v3

    .line 59
    .line 60
    aget v4, v4, v1

    .line 61
    .line 62
    if-le p0, v4, :cond_4

    .line 63
    .line 64
    add-int/lit8 v2, v3, 0x1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_4
    if-ge p0, v4, :cond_5

    .line 68
    .line 69
    add-int/lit8 v3, v3, -0x1

    .line 70
    .line 71
    move v0, v3

    .line 72
    goto :goto_1

    .line 73
    :cond_5
    sget-object p0, LXb/g;->M2:[Ljava/lang/String;

    .line 74
    .line 75
    aget-object p0, p0, v3

    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    const-string v1, "0x"

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const/16 v1, 0x8

    .line 89
    .line 90
    invoke-static {p0, v1}, LYb/e;->d(II)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0
.end method

.method public static b(I)Ljava/lang/String;
    .locals 4

    .line 1
    sget-object v0, LXb/Q0;->C6:[I

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    add-int/lit8 v0, v0, -0x1

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    if-lt v0, v1, :cond_2

    .line 8
    .line 9
    add-int v2, v1, v0

    .line 10
    .line 11
    div-int/lit8 v2, v2, 0x2

    .line 12
    .line 13
    sget-object v3, LXb/Q0;->C6:[I

    .line 14
    .line 15
    aget v3, v3, v2

    .line 16
    .line 17
    if-le p0, v3, :cond_0

    .line 18
    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    move v1, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    if-ge p0, v3, :cond_1

    .line 24
    .line 25
    add-int/lit8 v2, v2, -0x1

    .line 26
    .line 27
    move v0, v2

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    sget-object p0, LXb/Q0;->D6:[Ljava/lang/String;

    .line 30
    .line 31
    aget-object p0, p0, v2

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string p0, ""

    .line 43
    .line 44
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method

.method public static e(I)I
    .locals 7

    .line 1
    const/high16 v0, -0x40000000    # -2.0f

    .line 2
    .line 3
    and-int/2addr v0, p0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return p0

    .line 7
    :cond_0
    sget-object v0, LXb/g;->L2:[[I

    .line 8
    .line 9
    array-length v0, v0

    .line 10
    const/4 v1, 0x1

    .line 11
    sub-int/2addr v0, v1

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    if-lt v0, v3, :cond_3

    .line 15
    .line 16
    add-int v4, v3, v0

    .line 17
    .line 18
    div-int/lit8 v4, v4, 0x2

    .line 19
    .line 20
    sget-object v5, LXb/g;->L2:[[I

    .line 21
    .line 22
    aget-object v5, v5, v4

    .line 23
    .line 24
    aget v6, v5, v2

    .line 25
    .line 26
    if-le p0, v6, :cond_1

    .line 27
    .line 28
    add-int/lit8 v3, v4, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    if-ge p0, v6, :cond_2

    .line 32
    .line 33
    add-int/lit8 v4, v4, -0x1

    .line 34
    .line 35
    move v0, v4

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    aget p0, v5, v1

    .line 38
    .line 39
    return p0

    .line 40
    :cond_3
    const p0, -0x3fffffff    # -2.0000002f

    .line 41
    .line 42
    .line 43
    return p0
.end method


# virtual methods
.method public c()I
    .locals 1

    .line 1
    iget v0, p0, LXb/i0;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public d()Ljava/lang/Throwable;
    .locals 1

    .line 1
    iget-object v0, p0, LXb/i0;->b:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LXb/i0;->b:Ljava/lang/Throwable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/io/StringWriter;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Ljava/io/PrintWriter;

    .line 11
    .line 12
    invoke-direct {v1, v0}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, LXb/i0;->b:Ljava/lang/Throwable;

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintWriter;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-super {p0}, Ljava/io/IOException;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v2, "\n"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0

    .line 45
    :cond_0
    invoke-super {p0}, Ljava/io/IOException;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method
