.class public abstract LC3/b;
.super Lx3/b;
.source "SourceFile"


# static fields
.field public static final Ab:I = 0x2

.field public static final Bb:I = 0x3

.field public static final Cb:I = 0x4

.field public static final Db:I = 0x5

.field public static final Eb:I = 0x7

.field public static final Fb:I = 0x8

.field public static final Gb:I = 0x9

.field public static final Hb:I = 0xa

.field public static final Ib:I = 0xc

.field public static final Jb:I = 0xd

.field public static final Kb:I = 0xe

.field public static final Lb:I = 0xf

.field public static final Mb:I = 0x10

.field public static final Nb:I = 0x11

.field public static final Ob:I = 0x12

.field public static final Pb:I = 0x13

.field public static final Qb:I = 0x17

.field public static final Rb:I = 0x18

.field public static final Sb:I = 0x19

.field public static final Tb:I = 0x1a

.field public static final Ub:I = 0x1e

.field public static final Vb:I = 0x1f

.field public static final Wb:I = 0x20

.field public static final Xb:I = 0x28

.field public static final Yb:I = 0x29

.field public static final Zb:I = 0x2a

.field public static final ac:I = 0x2b

.field public static final bc:I = 0x2c

.field public static final cc:I = 0x2d

.field public static final dc:I = 0x32

.field public static final ec:I = 0x33

.field public static final fc:I = 0x34

.field public static final gc:I = 0x35

.field public static final hc:I = 0x36

.field public static final ic:I = 0x37

.field public static final jc:I = 0x0

.field public static final kc:I = 0x1

.field public static final lc:I = 0x2

.field public static final mc:I = 0x3

.field public static final nc:[Ljava/lang/String;

.field public static final oc:[D

.field public static final rb:I = 0x0

.field public static final sb:I = 0x1

.field public static final tb:I = 0x2

.field public static final ub:I = 0x3

.field public static final vb:I = 0x4

.field public static final wb:I = 0x5

.field public static final xb:I = 0x6

.field public static final yb:I = 0x7

.field public static final zb:I = 0x1


# instance fields
.field public final bb:LD3/a;

.field public cb:[I

.field public db:I

.field public eb:I

.field public fb:I

.field public gb:I

.field public hb:I

.field public ib:I

.field public jb:I

.field public kb:I

.field public lb:I

.field public mb:I

.field public nb:Z

.field public ob:I

.field public pb:I

.field public qb:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "+Infinity"

    .line 2
    .line 3
    const-string v1, "-Infinity"

    .line 4
    .line 5
    const-string v2, "NaN"

    .line 6
    .line 7
    const-string v3, "Infinity"

    .line 8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, LC3/b;->nc:[Ljava/lang/String;

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    new-array v0, v0, [D

    .line 17
    .line 18
    fill-array-data v0, :array_0

    .line 19
    .line 20
    .line 21
    sput-object v0, LC3/b;->oc:[D

    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :array_0
    .array-data 8
        0x7ff8000000000000L    # Double.NaN
        0x7ff0000000000000L    # Double.POSITIVE_INFINITY
        0x7ff0000000000000L    # Double.POSITIVE_INFINITY
        -0x10000000000000L    # Double.NEGATIVE_INFINITY
    .end array-data
.end method

.method public constructor <init>(LA3/d;ILD3/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lx3/b;-><init>(LA3/d;I)V

    .line 2
    .line 3
    .line 4
    const/16 p1, 0x8

    .line 5
    .line 6
    new-array p1, p1, [I

    .line 7
    .line 8
    iput-object p1, p0, LC3/b;->cb:[I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, LC3/b;->nb:Z

    .line 12
    .line 13
    iput p1, p0, LC3/b;->pb:I

    .line 14
    .line 15
    const/4 p2, 0x1

    .line 16
    iput p2, p0, LC3/b;->qb:I

    .line 17
    .line 18
    iput-object p3, p0, LC3/b;->bb:LD3/a;

    .line 19
    .line 20
    const/4 p3, 0x0

    .line 21
    iput-object p3, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 22
    .line 23
    iput p1, p0, LC3/b;->jb:I

    .line 24
    .line 25
    iput p2, p0, LC3/b;->kb:I

    .line 26
    .line 27
    return-void
.end method

.method public static final G5(II)I
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    shl-int/lit8 p1, p1, 0x3

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    shl-int p1, v0, p1

    .line 9
    .line 10
    or-int/2addr p0, p1

    .line 11
    :goto_0
    return p0
.end method


# virtual methods
.method public A1()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->p:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lx3/b;->R8:[B

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public final A5(Ljava/lang/String;)Lcom/fasterxml/jackson/core/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    iput v0, p0, LC3/b;->jb:I

    .line 3
    .line 4
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, LB3/d;->B(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object p1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 10
    .line 11
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 12
    .line 13
    return-object p1
.end method

.method public final B5(II)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LC3/b;->G5(II)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, LC3/b;->bb:LD3/a;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LD3/a;->H(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, LC3/b;->cb:[I

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    aput p1, v0, v1

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    invoke-virtual {p0, v0, p1, p2}, LC3/b;->w5([III)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public final C5(III)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    invoke-static {p2, p3}, LC3/b;->G5(II)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    iget-object v0, p0, LC3/b;->bb:LD3/a;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, LD3/a;->I(II)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, LC3/b;->cb:[I

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    aput p1, v0, v1

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    aput p2, v0, p1

    .line 21
    .line 22
    const/4 p1, 0x2

    .line 23
    invoke-virtual {p0, v0, p1, p3}, LC3/b;->w5([III)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final D5(IIII)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    invoke-static {p3, p4}, LC3/b;->G5(II)I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    iget-object v0, p0, LC3/b;->bb:LD3/a;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2, p3}, LD3/a;->J(III)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, LC3/b;->cb:[I

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    aput p1, v0, v1

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    aput p2, v0, p1

    .line 21
    .line 22
    const/4 p1, 0x2

    .line 23
    invoke-static {p3, p4}, LC3/b;->G5(II)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    aput p2, v0, p1

    .line 28
    .line 29
    const/4 p1, 0x3

    .line 30
    invoke-virtual {p0, v0, p1, p4}, LC3/b;->w5([III)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public final E5(Lcom/fasterxml/jackson/core/p;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/p;->d()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, -0x1

    .line 10
    if-eq v1, v2, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x5

    .line 13
    if-eq v1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x6

    .line 16
    if-eq v1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x7

    .line 19
    if-eq v1, v0, :cond_1

    .line 20
    .line 21
    const/16 v0, 0x8

    .line 22
    .line 23
    if-eq v1, v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/p;->c()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_1
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 31
    .line 32
    invoke-virtual {p1}, LF3/n;->l()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1

    .line 37
    :cond_2
    iget-object p1, p0, Lx3/b;->b4:LB3/d;

    .line 38
    .line 39
    invoke-virtual {p1}, LB3/d;->b()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :cond_3
    return-object v0
.end method

.method public F2()Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 8
    .line 9
    invoke-virtual {v0}, LF3/n;->l()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-virtual {p0, v0}, LC3/b;->E5(Lcom/fasterxml/jackson/core/p;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public final F5(I)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LC3/b;->nc:[Ljava/lang/String;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public H2()[C
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->d()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x5

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x6

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x7

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    const/16 v1, 0x8

    .line 19
    .line 20
    if-eq v0, v1, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->b()[C

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    return-object v0

    .line 29
    :cond_0
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 30
    .line 31
    invoke-virtual {v0}, LF3/n;->x()[C

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0

    .line 36
    :cond_1
    iget-boolean v0, p0, Lx3/b;->h5:Z

    .line 37
    .line 38
    if-nez v0, :cond_4

    .line 39
    .line 40
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 41
    .line 42
    invoke-virtual {v0}, LB3/d;->b()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    iget-object v2, p0, Lx3/b;->R4:[C

    .line 51
    .line 52
    if-nez v2, :cond_2

    .line 53
    .line 54
    iget-object v2, p0, Lx3/b;->p2:LA3/d;

    .line 55
    .line 56
    invoke-virtual {v2, v1}, LA3/d;->g(I)[C

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    iput-object v2, p0, Lx3/b;->R4:[C

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    array-length v2, v2

    .line 64
    if-ge v2, v1, :cond_3

    .line 65
    .line 66
    new-array v2, v1, [C

    .line 67
    .line 68
    iput-object v2, p0, Lx3/b;->R4:[C

    .line 69
    .line 70
    :cond_3
    :goto_0
    iget-object v2, p0, Lx3/b;->R4:[C

    .line 71
    .line 72
    const/4 v3, 0x0

    .line 73
    invoke-virtual {v0, v3, v1, v2, v3}, Ljava/lang/String;->getChars(II[CI)V

    .line 74
    .line 75
    .line 76
    const/4 v0, 0x1

    .line 77
    iput-boolean v0, p0, Lx3/b;->h5:Z

    .line 78
    .line 79
    :cond_4
    iget-object v0, p0, Lx3/b;->R4:[C

    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_5
    const/4 v0, 0x0

    .line 83
    return-object v0
.end method

.method public H5(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    if-ge p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lx3/c;->z4(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0, p1}, LC3/b;->I5(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public I5(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Invalid UTF-8 start byte 0x"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1}, Lx3/c;->n4(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public J1()Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public J5(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Invalid UTF-8 middle byte 0x"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1}, Lx3/c;->n4(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public K4()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LC3/b;->pb:I

    .line 3
    .line 4
    iput v0, p0, Lx3/b;->y2:I

    .line 5
    .line 6
    return-void
.end method

.method public K5(II)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    iput p2, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LC3/b;->J5(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public L2()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->d()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x5

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x6

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x7

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    const/16 v1, 0x8

    .line 19
    .line 20
    if-eq v0, v1, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->b()[C

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    array-length v0, v0

    .line 29
    return v0

    .line 30
    :cond_0
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 31
    .line 32
    invoke-virtual {v0}, LF3/n;->K()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    return v0

    .line 37
    :cond_1
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 38
    .line 39
    invoke-virtual {v0}, LB3/d;->b()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    return v0

    .line 48
    :cond_2
    const/4 v0, 0x0

    .line 49
    return v0
.end method

.method public final L5()Lcom/fasterxml/jackson/core/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-virtual {v0, v1, v1}, LB3/d;->t(II)LB3/d;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    iput v0, p0, LC3/b;->jb:I

    .line 12
    .line 13
    const/4 v0, 0x6

    .line 14
    iput v0, p0, LC3/b;->kb:I

    .line 15
    .line 16
    sget-object v0, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 17
    .line 18
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 19
    .line 20
    return-object v0
.end method

.method public M3(Lcom/fasterxml/jackson/core/a;Ljava/io/OutputStream;)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LC3/b;->y0(Lcom/fasterxml/jackson/core/a;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2, p1}, Ljava/io/OutputStream;->write([B)V

    .line 6
    .line 7
    .line 8
    array-length p1, p1

    .line 9
    return p1
.end method

.method public final M5()Lcom/fasterxml/jackson/core/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-virtual {v0, v1, v1}, LB3/d;->u(II)LB3/d;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    iput v0, p0, LC3/b;->jb:I

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    iput v0, p0, LC3/b;->kb:I

    .line 15
    .line 16
    sget-object v0, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 17
    .line 18
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 19
    .line 20
    return-object v0
.end method

.method public N0()Lcom/fasterxml/jackson/core/s;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final N5()V
    .locals 5

    .line 1
    iget v0, p0, Lx3/b;->I2:I

    .line 2
    .line 3
    iget v1, p0, LC3/b;->qb:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, Lx3/b;->q3:I

    .line 10
    .line 11
    iget v0, p0, Lx3/b;->x2:I

    .line 12
    .line 13
    iget v1, p0, Lx3/b;->V2:I

    .line 14
    .line 15
    sub-int v1, v0, v1

    .line 16
    .line 17
    iput v1, p0, Lx3/b;->V3:I

    .line 18
    .line 19
    iget-wide v1, p0, Lx3/b;->C2:J

    .line 20
    .line 21
    iget v3, p0, LC3/b;->pb:I

    .line 22
    .line 23
    sub-int/2addr v0, v3

    .line 24
    int-to-long v3, v0

    .line 25
    add-long/2addr v1, v3

    .line 26
    iput-wide v1, p0, Lx3/b;->h3:J

    .line 27
    .line 28
    return-void
.end method

.method public final O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, LC3/b;->kb:I

    .line 2
    .line 3
    iput v0, p0, LC3/b;->jb:I

    .line 4
    .line 5
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 6
    .line 7
    return-object p1
.end method

.method public P0()Lcom/fasterxml/jackson/core/j;
    .locals 9

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->V2:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    add-int/lit8 v8, v0, 0x1

    .line 7
    .line 8
    iget v0, p0, Lx3/b;->I2:I

    .line 9
    .line 10
    iget v1, p0, LC3/b;->qb:I

    .line 11
    .line 12
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result v7

    .line 16
    new-instance v0, Lcom/fasterxml/jackson/core/j;

    .line 17
    .line 18
    invoke-virtual {p0}, Lx3/b;->R4()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-wide v3, p0, Lx3/b;->C2:J

    .line 23
    .line 24
    iget v1, p0, Lx3/b;->x2:I

    .line 25
    .line 26
    iget v5, p0, LC3/b;->pb:I

    .line 27
    .line 28
    sub-int/2addr v1, v5

    .line 29
    int-to-long v5, v1

    .line 30
    add-long/2addr v3, v5

    .line 31
    const-wide/16 v5, -0x1

    .line 32
    .line 33
    move-object v1, v0

    .line 34
    invoke-direct/range {v1 .. v8}, Lcom/fasterxml/jackson/core/j;-><init>(Ljava/lang/Object;JJII)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public P2()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->d()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x6

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x7

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    const/16 v1, 0x8

    .line 16
    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 21
    .line 22
    invoke-virtual {v0}, LF3/n;->y()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    return v0

    .line 27
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 28
    return v0
.end method

.method public final P5(ILjava/lang/String;)Lcom/fasterxml/jackson/core/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, LF3/n;->G(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    iput p2, p0, Lx3/b;->Ya:I

    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    iput p2, p0, Lx3/b;->ba:I

    .line 14
    .line 15
    iput p1, p0, Lx3/b;->Sa:I

    .line 16
    .line 17
    iget p1, p0, LC3/b;->kb:I

    .line 18
    .line 19
    iput p1, p0, LC3/b;->jb:I

    .line 20
    .line 21
    sget-object p1, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 22
    .line 23
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 24
    .line 25
    return-object p1
.end method

.method public final Q5(I)Lcom/fasterxml/jackson/core/p;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LC3/b;->nc:[Ljava/lang/String;

    .line 2
    .line 3
    aget-object v0, v0, p1

    .line 4
    .line 5
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, LF3/n;->G(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lcom/fasterxml/jackson/core/l$a;->k:Lcom/fasterxml/jackson/core/l$a;

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Lcom/fasterxml/jackson/core/l;->w3(Lcom/fasterxml/jackson/core/l$a;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    const-string v1, "Non-standard token \'%s\': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"

    .line 19
    .line 20
    invoke-virtual {p0, v1, v0}, Lx3/c;->o4(Ljava/lang/String;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    iput v0, p0, Lx3/b;->Ya:I

    .line 25
    .line 26
    const/16 v0, 0x8

    .line 27
    .line 28
    iput v0, p0, Lx3/b;->ba:I

    .line 29
    .line 30
    sget-object v0, LC3/b;->oc:[D

    .line 31
    .line 32
    aget-wide v1, v0, p1

    .line 33
    .line 34
    iput-wide v1, p0, Lx3/b;->Ua:D

    .line 35
    .line 36
    iget p1, p0, LC3/b;->kb:I

    .line 37
    .line 38
    iput p1, p0, LC3/b;->jb:I

    .line 39
    .line 40
    sget-object p1, Lcom/fasterxml/jackson/core/p;->s:Lcom/fasterxml/jackson/core/p;

    .line 41
    .line 42
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 43
    .line 44
    return-object p1
.end method

.method public R5()LD3/a;
    .locals 1

    .line 1
    iget-object v0, p0, LC3/b;->bb:LD3/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public T2()Lcom/fasterxml/jackson/core/j;
    .locals 9

    .line 1
    new-instance v8, Lcom/fasterxml/jackson/core/j;

    .line 2
    .line 3
    invoke-virtual {p0}, Lx3/b;->R4()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-wide v2, p0, Lx3/b;->h3:J

    .line 8
    .line 9
    iget v6, p0, Lx3/b;->q3:I

    .line 10
    .line 11
    iget v7, p0, Lx3/b;->V3:I

    .line 12
    .line 13
    const-wide/16 v4, -0x1

    .line 14
    .line 15
    move-object v0, v8

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/fasterxml/jackson/core/j;-><init>(Ljava/lang/Object;JJII)V

    .line 17
    .line 18
    .line 19
    return-object v8
.end method

.method public abstract T3(Ljava/io/OutputStream;)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public W3(Lcom/fasterxml/jackson/core/s;)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Can not use ObjectMapper with non-blocking parser"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public Y4()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lx3/b;->Y4()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LC3/b;->bb:LD3/a;

    .line 5
    .line 6
    invoke-virtual {v0}, LD3/a;->S()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public m()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public q3()Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 8
    .line 9
    invoke-virtual {v0}, LF3/n;->l()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 15
    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lx3/b;->S0()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    invoke-super {p0, v0}, Lx3/c;->r3(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    return-object v0
.end method

.method public r3(Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 8
    .line 9
    invoke-virtual {p1}, LF3/n;->l()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 15
    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lx3/b;->S0()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_1
    invoke-super {p0, p1}, Lx3/c;->r3(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public t3()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 8
    .line 9
    invoke-virtual {v0}, LF3/n;->z()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 15
    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    iget-boolean v0, p0, Lx3/b;->h5:Z

    .line 19
    .line 20
    return v0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public final w5([III)Ljava/lang/String;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    shl-int/lit8 v4, v2, 0x2

    .line 10
    .line 11
    const/4 v5, 0x4

    .line 12
    sub-int/2addr v4, v5

    .line 13
    add-int/2addr v4, v3

    .line 14
    const/4 v7, 0x3

    .line 15
    if-ge v3, v5, :cond_0

    .line 16
    .line 17
    add-int/lit8 v8, v2, -0x1

    .line 18
    .line 19
    aget v9, v1, v8

    .line 20
    .line 21
    rsub-int/lit8 v10, v3, 0x4

    .line 22
    .line 23
    shl-int/2addr v10, v7

    .line 24
    shl-int v10, v9, v10

    .line 25
    .line 26
    aput v10, v1, v8

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v9, 0x0

    .line 30
    :goto_0
    iget-object v8, v0, Lx3/b;->I4:LF3/n;

    .line 31
    .line 32
    invoke-virtual {v8}, LF3/n;->n()[C

    .line 33
    .line 34
    .line 35
    move-result-object v8

    .line 36
    const/4 v10, 0x0

    .line 37
    const/4 v11, 0x0

    .line 38
    :goto_1
    if-ge v10, v4, :cond_c

    .line 39
    .line 40
    shr-int/lit8 v12, v10, 0x2

    .line 41
    .line 42
    aget v12, v1, v12

    .line 43
    .line 44
    and-int/lit8 v13, v10, 0x3

    .line 45
    .line 46
    rsub-int/lit8 v13, v13, 0x3

    .line 47
    .line 48
    shl-int/2addr v13, v7

    .line 49
    shr-int/2addr v12, v13

    .line 50
    and-int/lit16 v13, v12, 0xff

    .line 51
    .line 52
    add-int/lit8 v14, v10, 0x1

    .line 53
    .line 54
    const/16 v15, 0x7f

    .line 55
    .line 56
    if-le v13, v15, :cond_a

    .line 57
    .line 58
    and-int/lit16 v15, v12, 0xe0

    .line 59
    .line 60
    const/16 v5, 0xc0

    .line 61
    .line 62
    if-ne v15, v5, :cond_1

    .line 63
    .line 64
    and-int/lit8 v5, v12, 0x1f

    .line 65
    .line 66
    :goto_2
    const/4 v12, 0x1

    .line 67
    goto :goto_3

    .line 68
    :cond_1
    and-int/lit16 v5, v12, 0xf0

    .line 69
    .line 70
    const/16 v15, 0xe0

    .line 71
    .line 72
    if-ne v5, v15, :cond_2

    .line 73
    .line 74
    and-int/lit8 v5, v12, 0xf

    .line 75
    .line 76
    const/4 v12, 0x2

    .line 77
    goto :goto_3

    .line 78
    :cond_2
    and-int/lit16 v5, v12, 0xf8

    .line 79
    .line 80
    const/16 v15, 0xf0

    .line 81
    .line 82
    if-ne v5, v15, :cond_3

    .line 83
    .line 84
    and-int/lit8 v5, v12, 0x7

    .line 85
    .line 86
    const/4 v12, 0x3

    .line 87
    goto :goto_3

    .line 88
    :cond_3
    invoke-virtual {v0, v13}, LC3/b;->I5(I)V

    .line 89
    .line 90
    .line 91
    const/4 v5, 0x1

    .line 92
    goto :goto_2

    .line 93
    :goto_3
    add-int v13, v14, v12

    .line 94
    .line 95
    if-le v13, v4, :cond_4

    .line 96
    .line 97
    const-string v13, " in field name"

    .line 98
    .line 99
    sget-object v15, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 100
    .line 101
    invoke-virtual {v0, v13, v15}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 102
    .line 103
    .line 104
    :cond_4
    shr-int/lit8 v13, v14, 0x2

    .line 105
    .line 106
    aget v13, v1, v13

    .line 107
    .line 108
    and-int/lit8 v14, v14, 0x3

    .line 109
    .line 110
    rsub-int/lit8 v14, v14, 0x3

    .line 111
    .line 112
    shl-int/2addr v14, v7

    .line 113
    shr-int/2addr v13, v14

    .line 114
    add-int/lit8 v14, v10, 0x2

    .line 115
    .line 116
    and-int/lit16 v15, v13, 0xc0

    .line 117
    .line 118
    const/16 v6, 0x80

    .line 119
    .line 120
    if-eq v15, v6, :cond_5

    .line 121
    .line 122
    invoke-virtual {v0, v13}, LC3/b;->J5(I)V

    .line 123
    .line 124
    .line 125
    :cond_5
    shl-int/lit8 v5, v5, 0x6

    .line 126
    .line 127
    and-int/lit8 v13, v13, 0x3f

    .line 128
    .line 129
    or-int/2addr v5, v13

    .line 130
    const/4 v13, 0x1

    .line 131
    if-le v12, v13, :cond_8

    .line 132
    .line 133
    shr-int/lit8 v13, v14, 0x2

    .line 134
    .line 135
    aget v13, v1, v13

    .line 136
    .line 137
    and-int/lit8 v14, v14, 0x3

    .line 138
    .line 139
    rsub-int/lit8 v14, v14, 0x3

    .line 140
    .line 141
    shl-int/2addr v14, v7

    .line 142
    shr-int/2addr v13, v14

    .line 143
    add-int/lit8 v14, v10, 0x3

    .line 144
    .line 145
    and-int/lit16 v15, v13, 0xc0

    .line 146
    .line 147
    if-eq v15, v6, :cond_6

    .line 148
    .line 149
    invoke-virtual {v0, v13}, LC3/b;->J5(I)V

    .line 150
    .line 151
    .line 152
    :cond_6
    shl-int/lit8 v5, v5, 0x6

    .line 153
    .line 154
    and-int/lit8 v13, v13, 0x3f

    .line 155
    .line 156
    or-int/2addr v5, v13

    .line 157
    const/4 v13, 0x2

    .line 158
    if-le v12, v13, :cond_8

    .line 159
    .line 160
    shr-int/lit8 v13, v14, 0x2

    .line 161
    .line 162
    aget v13, v1, v13

    .line 163
    .line 164
    and-int/lit8 v14, v14, 0x3

    .line 165
    .line 166
    rsub-int/lit8 v14, v14, 0x3

    .line 167
    .line 168
    shl-int/2addr v14, v7

    .line 169
    shr-int/2addr v13, v14

    .line 170
    add-int/lit8 v14, v10, 0x4

    .line 171
    .line 172
    and-int/lit16 v10, v13, 0xc0

    .line 173
    .line 174
    if-eq v10, v6, :cond_7

    .line 175
    .line 176
    and-int/lit16 v6, v13, 0xff

    .line 177
    .line 178
    invoke-virtual {v0, v6}, LC3/b;->J5(I)V

    .line 179
    .line 180
    .line 181
    :cond_7
    shl-int/lit8 v5, v5, 0x6

    .line 182
    .line 183
    and-int/lit8 v6, v13, 0x3f

    .line 184
    .line 185
    or-int/2addr v5, v6

    .line 186
    :cond_8
    move v13, v5

    .line 187
    const/4 v5, 0x2

    .line 188
    if-le v12, v5, :cond_a

    .line 189
    .line 190
    const/high16 v5, 0x10000

    .line 191
    .line 192
    sub-int/2addr v13, v5

    .line 193
    array-length v5, v8

    .line 194
    if-lt v11, v5, :cond_9

    .line 195
    .line 196
    iget-object v5, v0, Lx3/b;->I4:LF3/n;

    .line 197
    .line 198
    invoke-virtual {v5}, LF3/n;->q()[C

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    :cond_9
    add-int/lit8 v5, v11, 0x1

    .line 203
    .line 204
    shr-int/lit8 v6, v13, 0xa

    .line 205
    .line 206
    const v10, 0xd800

    .line 207
    .line 208
    .line 209
    add-int/2addr v6, v10

    .line 210
    int-to-char v6, v6

    .line 211
    aput-char v6, v8, v11

    .line 212
    .line 213
    and-int/lit16 v6, v13, 0x3ff

    .line 214
    .line 215
    const v10, 0xdc00

    .line 216
    .line 217
    .line 218
    or-int v13, v6, v10

    .line 219
    .line 220
    move v11, v5

    .line 221
    :cond_a
    move v10, v14

    .line 222
    array-length v5, v8

    .line 223
    if-lt v11, v5, :cond_b

    .line 224
    .line 225
    iget-object v5, v0, Lx3/b;->I4:LF3/n;

    .line 226
    .line 227
    invoke-virtual {v5}, LF3/n;->q()[C

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    move-object v8, v5

    .line 232
    :cond_b
    add-int/lit8 v5, v11, 0x1

    .line 233
    .line 234
    int-to-char v6, v13

    .line 235
    aput-char v6, v8, v11

    .line 236
    .line 237
    move v11, v5

    .line 238
    const/4 v5, 0x4

    .line 239
    goto/16 :goto_1

    .line 240
    .line 241
    :cond_c
    new-instance v4, Ljava/lang/String;

    .line 242
    .line 243
    const/4 v5, 0x0

    .line 244
    invoke-direct {v4, v8, v5, v11}, Ljava/lang/String;-><init>([CII)V

    .line 245
    .line 246
    .line 247
    const/4 v5, 0x4

    .line 248
    if-ge v3, v5, :cond_d

    .line 249
    .line 250
    add-int/lit8 v3, v2, -0x1

    .line 251
    .line 252
    aput v9, v1, v3

    .line 253
    .line 254
    :cond_d
    iget-object v3, v0, LC3/b;->bb:LD3/a;

    .line 255
    .line 256
    invoke-virtual {v3, v4, v1, v2}, LD3/a;->z(Ljava/lang/String;[II)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    return-object v1
.end method

.method public final x5()Lcom/fasterxml/jackson/core/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/o;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x5d

    .line 10
    .line 11
    const/16 v1, 0x7d

    .line 12
    .line 13
    invoke-virtual {p0, v0, v1}, Lx3/b;->Z4(IC)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 17
    .line 18
    invoke-virtual {v0}, LB3/d;->z()LB3/d;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/o;->l()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x3

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/o;->k()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    const/4 v0, 0x6

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 v0, 0x1

    .line 41
    :goto_0
    iput v0, p0, LC3/b;->jb:I

    .line 42
    .line 43
    iput v0, p0, LC3/b;->kb:I

    .line 44
    .line 45
    sget-object v0, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 46
    .line 47
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 48
    .line 49
    return-object v0
.end method

.method public y0(Lcom/fasterxml/jackson/core/a;)[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    const-string v1, "Current token (%s) not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary"

    .line 8
    .line 9
    invoke-virtual {p0, v1, v0}, Lx3/c;->o4(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lx3/b;->R8:[B

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lx3/b;->Q4()LF3/c;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0}, LC3/b;->F2()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p0, v1, v0, p1}, Lx3/c;->h4(Ljava/lang/String;LF3/c;Lcom/fasterxml/jackson/core/a;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, LF3/c;->J()[B

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lx3/b;->R8:[B

    .line 32
    .line 33
    :cond_1
    iget-object p1, p0, Lx3/b;->R8:[B

    .line 34
    .line 35
    return-object p1
.end method

.method public final y5()Lcom/fasterxml/jackson/core/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/o;->l()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x7d

    .line 10
    .line 11
    const/16 v1, 0x5d

    .line 12
    .line 13
    invoke-virtual {p0, v0, v1}, Lx3/b;->Z4(IC)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 17
    .line 18
    invoke-virtual {v0}, LB3/d;->z()LB3/d;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/o;->l()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x3

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/o;->k()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    const/4 v0, 0x6

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 v0, 0x1

    .line 41
    :goto_0
    iput v0, p0, LC3/b;->jb:I

    .line 42
    .line 43
    iput v0, p0, LC3/b;->kb:I

    .line 44
    .line 45
    sget-object v0, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    .line 46
    .line 47
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 48
    .line 49
    return-object v0
.end method

.method public z2(Ljava/io/Writer;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, LF3/n;->m(Ljava/io/Writer;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 15
    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 19
    .line 20
    invoke-virtual {v0}, LB3/d;->b()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1

    .line 32
    :cond_1
    if-eqz v0, :cond_4

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->f()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, LF3/n;->m(Ljava/io/Writer;)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    return p1

    .line 47
    :cond_2
    sget-object v1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 48
    .line 49
    if-ne v0, v1, :cond_3

    .line 50
    .line 51
    const-string v1, "Current token not available: can not call this method"

    .line 52
    .line 53
    invoke-virtual {p0, v1}, Lx3/c;->n4(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :cond_3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->b()[C

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p1, v0}, Ljava/io/Writer;->write([C)V

    .line 61
    .line 62
    .line 63
    array-length p1, v0

    .line 64
    return p1

    .line 65
    :cond_4
    const/4 p1, 0x0

    .line 66
    return p1
.end method

.method public final z5()Lcom/fasterxml/jackson/core/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x7

    .line 2
    iput v0, p0, LC3/b;->jb:I

    .line 3
    .line 4
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/o;->m()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lx3/b;->j4()V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lx3/b;->close()V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 20
    .line 21
    return-object v0
.end method
