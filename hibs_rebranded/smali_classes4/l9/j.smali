.class public Ll9/j;
.super Lj9/m;
.source "SourceFile"


# instance fields
.field public r:Ljava/lang/String;

.field public s:I


# direct methods
.method public constructor <init>(Lj9/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lj9/m;-><init>(Lj9/k;)V

    .line 2
    invoke-virtual {p0}, Lj9/m;->l()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lj9/m;->i()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lj9/m;->h()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lj9/m;->e()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lj9/m;->f()Z

    move-result p1

    if-nez p1, :cond_0

    .line 3
    invoke-virtual {p0}, Lj9/m;->p()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ll9/j;->r:Ljava/lang/String;

    .line 4
    :try_start_0
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p1

    iput p1, p0, Ll9/j;->s:I

    .line 5
    invoke-virtual {p0}, Lj9/m;->p()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ll9/j;->r:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    return-void
.end method

.method public constructor <init>(Ll9/j;)V
    .locals 1

    .line 6
    invoke-direct {p0, p1}, Lj9/m;-><init>(Lj9/m;)V

    .line 7
    iget-object v0, p1, Ll9/j;->r:Ljava/lang/String;

    iput-object v0, p0, Ll9/j;->r:Ljava/lang/String;

    .line 8
    iget p1, p1, Ll9/j;->s:I

    iput p1, p0, Ll9/j;->s:I

    return-void
.end method

.method public static H(Lj9/k;)Ll9/j;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    new-instance v0, Ll9/j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ll9/j;-><init>(Lj9/k;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "FETCH"

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    new-instance p0, Ll9/g;

    .line 15
    .line 16
    invoke-direct {p0, v0}, Ll9/g;-><init>(Ll9/j;)V

    .line 17
    .line 18
    .line 19
    move-object v0, p0

    .line 20
    :cond_0
    return-object v0
.end method


# virtual methods
.method public E()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/j;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public F()I
    .locals 1

    .line 1
    iget v0, p0, Ll9/j;->s:I

    .line 2
    .line 3
    return v0
.end method

.method public G(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/j;->r:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public I()[Ljava/lang/String;
    .locals 7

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
    iget v1, p0, Lj9/m;->a:I

    .line 26
    .line 27
    :goto_0
    iget-object v2, p0, Lj9/m;->d:[B

    .line 28
    .line 29
    iget v4, p0, Lj9/m;->a:I

    .line 30
    .line 31
    aget-byte v5, v2, v4

    .line 32
    .line 33
    const/16 v6, 0x29

    .line 34
    .line 35
    if-ne v5, v6, :cond_3

    .line 36
    .line 37
    if-le v4, v1, :cond_1

    .line 38
    .line 39
    invoke-static {v2, v1, v4}, Lcom/sun/mail/util/ASCIIUtility;->toString([BII)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget v1, p0, Lj9/m;->a:I

    .line 47
    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    iput v1, p0, Lj9/m;->a:I

    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-lez v1, :cond_2

    .line 57
    .line 58
    new-array v1, v1, [Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-object v1

    .line 64
    :cond_2
    return-object v3

    .line 65
    :cond_3
    const/16 v6, 0x20

    .line 66
    .line 67
    if-ne v5, v6, :cond_4

    .line 68
    .line 69
    invoke-static {v2, v1, v4}, Lcom/sun/mail/util/ASCIIUtility;->toString([BII)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v0, v1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget v1, p0, Lj9/m;->a:I

    .line 77
    .line 78
    add-int/lit8 v1, v1, 0x1

    .line 79
    .line 80
    :cond_4
    iget v2, p0, Lj9/m;->a:I

    .line 81
    .line 82
    add-int/lit8 v2, v2, 0x1

    .line 83
    .line 84
    iput v2, p0, Lj9/m;->a:I

    .line 85
    .line 86
    goto :goto_0
.end method
