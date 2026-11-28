.class public abstract Lpb/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Llb/c;
.implements Llb/d;
.implements Llb/g;


# static fields
.field public static final C1:B = 0x2et

.field public static final C2:B = -0x5ft

.field public static final I1:B = 0x2ft

.field public static final I2:B = -0x5et

.field public static final L:Lorg/slf4j/Logger;

.field public static final M:B = 0x0t

.field public static final O:B = 0x1t

.field public static final Q:B = 0x4t

.field public static final T:B = 0x6t

.field public static final T1:B = 0x32t

.field public static final V1:B = 0x34t

.field public static final X:B = 0x7t

.field public static final Y:B = 0x8t

.field public static final Z:B = 0x9t

.field public static final b1:B = 0x10t

.field public static final b2:B = 0x71t

.field public static final g1:B = 0x12t

.field public static final g2:B = 0x72t

.field public static final h1:B = 0x24t

.field public static final h2:B = 0x73t

.field public static final k0:B = 0xbt

.field public static final k1:B = 0x25t

.field public static final p1:B = 0x26t

.field public static final p2:B = 0x74t

.field public static final q1:B = 0x2at

.field public static final q2:B = 0x75t

.field public static final x1:B = 0x2bt

.field public static final x2:B = -0x60t

.field public static final y1:B = 0x2dt

.field public static final y2:B = -0x5ct


# instance fields
.field public C:[B

.field public D:Z

.field public E:Ljava/lang/String;

.field public H:Ljava/lang/String;

.field public I:Ljava/lang/String;

.field public K:Ljava/lang/Integer;

.field public a:B

.field public b:B

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:Z

.field public o:Z

.field public p:Z

.field public volatile q:Z

.field public r:I

.field public s:Z

.field public t:Ljava/lang/String;

.field public u:Lpb/b;

.field public v:Lpb/c;

.field public w:Ldb/i;

.field public x:Ljava/lang/Long;

.field public y:Ljava/lang/Exception;

.field public z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lpb/c;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lpb/c;->L:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/i;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lpb/c;-><init>(Ldb/i;B)V

    return-void
.end method

.method public constructor <init>(Ldb/i;B)V
    .locals 1

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, p2, v0}, Lpb/c;-><init>(Ldb/i;BLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ldb/i;BLjava/lang/String;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0xffff

    .line 6
    iput v0, p0, Lpb/c;->m:I

    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lpb/c;->u:Lpb/b;

    .line 8
    iput-object p1, p0, Lpb/c;->w:Ldb/i;

    .line 9
    iput-byte p2, p0, Lpb/c;->a:B

    .line 10
    iput-object p3, p0, Lpb/c;->t:Ljava/lang/String;

    const/16 p2, 0x18

    .line 11
    iput-byte p2, p0, Lpb/c;->b:B

    .line 12
    invoke-interface {p1}, Ldb/i;->a()I

    move-result p1

    iput p1, p0, Lpb/c;->h:I

    const/4 p1, 0x0

    .line 13
    iput p1, p0, Lpb/c;->e:I

    return-void
.end method


# virtual methods
.method public A(Z)V
    .locals 1

    .line 1
    const/16 v0, 0x1000

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lpb/c;->t(I)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0, v0}, Lpb/c;->K0(I)V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-void
.end method

.method public A0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lpb/c;->o:Z

    .line 2
    .line 3
    return v0
.end method

.method public B()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lpb/c;->r0()B

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x1000

    .line 6
    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return v0
.end method

.method public B0()Z
    .locals 2

    .line 1
    iget-byte v0, p0, Lpb/c;->b:B

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public final C0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lpb/c;->n:Z

    .line 2
    .line 3
    return v0
.end method

.method public D()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lpb/c;->z:Z

    .line 2
    .line 3
    return v0
.end method

.method public abstract D0([BI)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation
.end method

.method public E0([BI)I
    .locals 1

    .line 1
    add-int/lit8 v0, p2, 0x4

    .line 2
    .line 3
    aget-byte v0, p1, v0

    .line 4
    .line 5
    iput-byte v0, p0, Lpb/c;->a:B

    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x5

    .line 8
    .line 9
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, Lpb/c;->f:I

    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x9

    .line 16
    .line 17
    aget-byte v0, p1, v0

    .line 18
    .line 19
    iput-byte v0, p0, Lpb/c;->b:B

    .line 20
    .line 21
    add-int/lit8 v0, p2, 0xa

    .line 22
    .line 23
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iput v0, p0, Lpb/c;->g:I

    .line 28
    .line 29
    add-int/lit8 v0, p2, 0x18

    .line 30
    .line 31
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iput v0, p0, Lpb/c;->m:I

    .line 36
    .line 37
    add-int/lit8 v0, p2, 0x1a

    .line 38
    .line 39
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iput v0, p0, Lpb/c;->h:I

    .line 44
    .line 45
    add-int/lit8 v0, p2, 0x1c

    .line 46
    .line 47
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iput v0, p0, Lpb/c;->i:I

    .line 52
    .line 53
    add-int/lit8 p2, p2, 0x1e

    .line 54
    .line 55
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    iput p1, p0, Lpb/c;->j:I

    .line 60
    .line 61
    const/16 p1, 0x20

    .line 62
    .line 63
    return p1
.end method

.method public F()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/c;->E:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract F0([BI)I
.end method

.method public final G(I)V
    .locals 0

    .line 1
    iput p1, p0, Lpb/c;->i:I

    .line 2
    .line 3
    return-void
.end method

.method public G0([BI)Ljava/lang/String;
    .locals 2

    .line 1
    const/16 v0, 0xff

    .line 2
    .line 3
    iget-boolean v1, p0, Lpb/c;->n:Z

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, v0, v1}, Lpb/c;->I0([BIIZ)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public H()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lpb/c;->D:Z

    .line 3
    .line 4
    return-void
.end method

.method public H0([BIIIZ)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p5, :cond_1

    .line 2
    .line 3
    iget p3, p0, Lpb/c;->c:I

    .line 4
    .line 5
    sub-int p3, p2, p3

    .line 6
    .line 7
    rem-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    add-int/lit8 p2, p2, 0x1

    .line 12
    .line 13
    :cond_0
    invoke-static {p1, p2, p4}, LNb/f;->b([BII)I

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    invoke-static {p1, p2, p3}, LNb/f;->d([BII)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_1
    invoke-static {p1, p2, p4}, LNb/f;->a([BII)I

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 27
    .line 28
    .line 29
    move-result-object p4

    .line 30
    invoke-static {p1, p2, p3, p4}, LNb/f;->c([BIILdb/i;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public I([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lpb/c;->C:[B

    .line 2
    .line 3
    return-void
.end method

.method public I0([BIIZ)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p4, :cond_1

    .line 2
    .line 3
    iget p4, p0, Lpb/c;->c:I

    .line 4
    .line 5
    sub-int p4, p2, p4

    .line 6
    .line 7
    rem-int/lit8 p4, p4, 0x2

    .line 8
    .line 9
    if-eqz p4, :cond_0

    .line 10
    .line 11
    add-int/lit8 p2, p2, 0x1

    .line 12
    .line 13
    :cond_0
    invoke-static {p1, p2, p3}, LNb/f;->b([BII)I

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    invoke-static {p1, p2, p3}, LNb/f;->d([BII)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_1
    invoke-static {p1, p2, p3}, LNb/f;->a([BII)I

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 27
    .line 28
    .line 29
    move-result-object p4

    .line 30
    invoke-static {p1, p2, p3, p4}, LNb/f;->c([BIILdb/i;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public J()Llb/c;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public J0([BII)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    add-int v1, p2, v0

    .line 3
    .line 4
    aget-byte v1, p1, v1

    .line 5
    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    add-int/lit8 v1, v0, 0x1

    .line 9
    .line 10
    if-gt v0, p3, :cond_0

    .line 11
    .line 12
    move v0, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ldb/x;

    .line 15
    .line 16
    new-instance p2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string p3, "zero termination not found: "

    .line 22
    .line 23
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-direct {p1, p2}, Ldb/x;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p1

    .line 37
    :cond_1
    return v0
.end method

.method public K()Llb/b;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final K0(I)V
    .locals 1

    .line 1
    iget v0, p0, Lpb/c;->g:I

    .line 2
    .line 3
    not-int p1, p1

    .line 4
    and-int/2addr p1, v0

    .line 5
    iput p1, p0, Lpb/c;->g:I

    .line 6
    .line 7
    return-void
.end method

.method public final L0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lpb/c;->f:I

    .line 2
    .line 3
    return-void
.end method

.method public final M0(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lpb/c;->b:B

    .line 2
    .line 3
    return-void
.end method

.method public N()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/c;->C:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public final N0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lpb/c;->g:I

    .line 2
    .line 3
    return-void
.end method

.method public O()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final O0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lpb/c;->K:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final P(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public final P0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lpb/c;->h:I

    .line 2
    .line 3
    return-void
.end method

.method public final Q0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lpb/c;->r:I

    .line 2
    .line 3
    return-void
.end method

.method public final R0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lpb/c;->n:Z

    .line 2
    .line 3
    return-void
.end method

.method public S0(Ljava/lang/String;I)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    iget-boolean v1, p0, Lpb/c;->n:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    mul-int/lit8 p1, p1, 0x2

    .line 16
    .line 17
    add-int/lit8 v0, p1, 0x2

    .line 18
    .line 19
    rem-int/lit8 p2, p2, 0x2

    .line 20
    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    add-int/lit8 p1, p1, 0x3

    .line 24
    .line 25
    move v0, p1

    .line 26
    :cond_0
    return v0
.end method

.method public abstract T0([BI)I
.end method

.method public final U()I
    .locals 1

    .line 1
    iget v0, p0, Lpb/c;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public U0([BI)I
    .locals 3

    .line 1
    sget-object v0, LFb/a;->a:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    array-length v2, v0

    .line 5
    invoke-static {v0, v1, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 6
    .line 7
    .line 8
    add-int/lit8 v0, p2, 0x4

    .line 9
    .line 10
    iget-byte v1, p0, Lpb/c;->a:B

    .line 11
    .line 12
    aput-byte v1, p1, v0

    .line 13
    .line 14
    add-int/lit8 v0, p2, 0x9

    .line 15
    .line 16
    iget-byte v1, p0, Lpb/c;->b:B

    .line 17
    .line 18
    aput-byte v1, p1, v0

    .line 19
    .line 20
    iget v0, p0, Lpb/c;->g:I

    .line 21
    .line 22
    int-to-long v0, v0

    .line 23
    add-int/lit8 v2, p2, 0xa

    .line 24
    .line 25
    invoke-static {v0, v1, p1, v2}, LFb/a;->f(J[BI)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v0, p2, 0x18

    .line 29
    .line 30
    iget v1, p0, Lpb/c;->m:I

    .line 31
    .line 32
    int-to-long v1, v1

    .line 33
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 34
    .line 35
    .line 36
    iget v0, p0, Lpb/c;->h:I

    .line 37
    .line 38
    int-to-long v0, v0

    .line 39
    add-int/lit8 v2, p2, 0x1a

    .line 40
    .line 41
    invoke-static {v0, v1, p1, v2}, LFb/a;->f(J[BI)V

    .line 42
    .line 43
    .line 44
    iget v0, p0, Lpb/c;->i:I

    .line 45
    .line 46
    int-to-long v0, v0

    .line 47
    add-int/lit8 v2, p2, 0x1c

    .line 48
    .line 49
    invoke-static {v0, v1, p1, v2}, LFb/a;->f(J[BI)V

    .line 50
    .line 51
    .line 52
    iget v0, p0, Lpb/c;->j:I

    .line 53
    .line 54
    int-to-long v0, v0

    .line 55
    add-int/lit8 p2, p2, 0x1e

    .line 56
    .line 57
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 58
    .line 59
    .line 60
    const/16 p1, 0x20

    .line 61
    .line 62
    return p1
.end method

.method public V(Llb/c;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract V0([BI)I
.end method

.method public W0(Ljava/lang/String;[BI)I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lpb/c;->n:Z

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, v0}, Lpb/c;->X0(Ljava/lang/String;[BIZ)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final X()I
    .locals 1

    .line 1
    iget-byte v0, p0, Lpb/c;->a:B

    .line 2
    .line 3
    return v0
.end method

.method public X0(Ljava/lang/String;[BIZ)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p4, :cond_1

    .line 3
    .line 4
    iget p4, p0, Lpb/c;->c:I

    .line 5
    .line 6
    sub-int p4, p3, p4

    .line 7
    .line 8
    rem-int/lit8 p4, p4, 0x2

    .line 9
    .line 10
    if-eqz p4, :cond_0

    .line 11
    .line 12
    add-int/lit8 p4, p3, 0x1

    .line 13
    .line 14
    aput-byte v0, p2, p3

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p4, p3

    .line 18
    :goto_0
    invoke-static {p1}, LNb/f;->h(Ljava/lang/String;)[B

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    mul-int/lit8 v2, v2, 0x2

    .line 27
    .line 28
    invoke-static {v1, v0, p2, p4, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    mul-int/lit8 p1, p1, 0x2

    .line 36
    .line 37
    add-int/2addr p4, p1

    .line 38
    add-int/lit8 p1, p4, 0x1

    .line 39
    .line 40
    aput-byte v0, p2, p4

    .line 41
    .line 42
    add-int/lit8 p4, p4, 0x2

    .line 43
    .line 44
    aput-byte v0, p2, p1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 48
    .line 49
    .line 50
    move-result-object p4

    .line 51
    invoke-static {p1, p4}, LNb/f;->g(Ljava/lang/String;Ldb/i;)[B

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    array-length p4, p1

    .line 56
    invoke-static {p1, v0, p2, p3, p4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 57
    .line 58
    .line 59
    array-length p1, p1

    .line 60
    add-int/2addr p1, p3

    .line 61
    add-int/lit8 p4, p1, 0x1

    .line 62
    .line 63
    aput-byte v0, p2, p1

    .line 64
    .line 65
    :goto_1
    sub-int/2addr p4, p3

    .line 66
    return p4
.end method

.method public final Y(Llb/i;)V
    .locals 0

    .line 1
    check-cast p1, Lpb/b;

    .line 2
    .line 3
    iput-object p1, p0, Lpb/c;->u:Lpb/b;

    .line 4
    .line 5
    return-void
.end method

.method public a()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lpb/c;->z:Z

    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 6
    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    throw v0
.end method

.method public a0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final b()J
    .locals 2

    .line 1
    iget v0, p0, Lpb/c;->j:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    return-wide v0
.end method

.method public final b0()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/c;->K:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c(J)V
    .locals 0

    .line 1
    long-to-int p2, p1

    .line 2
    iput p2, p0, Lpb/c;->j:I

    .line 3
    .line 4
    return-void
.end method

.method public final c0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lpb/c;->m:I

    .line 2
    .line 3
    return-void
.end method

.method public d0(Llb/c;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public bridge synthetic e()LOb/e;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lpb/c;->e()Llb/d;

    move-result-object v0

    return-object v0
.end method

.method public e()Llb/d;
    .locals 1

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final e0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lpb/c;->q:Z

    .line 3
    .line 4
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lpb/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lpb/c;

    .line 6
    .line 7
    iget p1, p1, Lpb/c;->j:I

    .line 8
    .line 9
    iget v0, p0, Lpb/c;->j:I

    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public f0(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lpb/c;->x:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public final g0(Llb/d;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lpb/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lpb/c;

    .line 6
    .line 7
    iput-object p1, p0, Lpb/c;->v:Lpb/c;

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public bridge synthetic getDigest()Llb/i;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lpb/c;->q0()Lpb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getDomain()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/c;->I:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getException()Ljava/lang/Exception;
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/c;->y:Ljava/lang/Exception;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic getNext()LOb/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lpb/c;->u0()Lpb/c;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getNext()Llb/c;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lpb/c;->u0()Lpb/c;

    move-result-object v0

    return-object v0
.end method

.method public final getPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/c;->t:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic getResponse()LOb/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lpb/c;->w0()Lpb/c;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getResponse()Llb/d;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lpb/c;->w0()Lpb/c;

    move-result-object v0

    return-object v0
.end method

.method public getServer()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/c;->H:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h0(I)V
    .locals 0

    .line 1
    int-to-byte p1, p1

    .line 2
    iput-byte p1, p0, Lpb/c;->a:B

    .line 3
    .line 4
    return-void
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget v0, p0, Lpb/c;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public i0([BI)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    iput p2, p0, Lpb/c;->c:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lpb/c;->E0([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    add-int/lit8 v1, v0, 0x1

    .line 9
    .line 10
    aget-byte v0, p1, v0

    .line 11
    .line 12
    iput v0, p0, Lpb/c;->k:I

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, p1, v1}, Lpb/c;->F0([BI)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget v2, p0, Lpb/c;->k:I

    .line 21
    .line 22
    mul-int/lit8 v2, v2, 0x2

    .line 23
    .line 24
    if-eq v0, v2, :cond_0

    .line 25
    .line 26
    sget-object v2, Lpb/c;->L:Lorg/slf4j/Logger;

    .line 27
    .line 28
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    new-instance v3, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v4, "wordCount * 2="

    .line 40
    .line 41
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    iget v4, p0, Lpb/c;->k:I

    .line 45
    .line 46
    mul-int/lit8 v4, v4, 0x2

    .line 47
    .line 48
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v4, " but readParameterWordsWireFormat returned "

    .line 52
    .line 53
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    iget v0, p0, Lpb/c;->k:I

    .line 67
    .line 68
    mul-int/lit8 v0, v0, 0x2

    .line 69
    .line 70
    add-int/2addr v1, v0

    .line 71
    :cond_1
    invoke-static {p1, v1}, LFb/a;->a([BI)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    iput v0, p0, Lpb/c;->l:I

    .line 76
    .line 77
    add-int/lit8 v1, v1, 0x2

    .line 78
    .line 79
    if-eqz v0, :cond_3

    .line 80
    .line 81
    invoke-virtual {p0, p1, v1}, Lpb/c;->D0([BI)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    iget v2, p0, Lpb/c;->l:I

    .line 86
    .line 87
    if-eq v0, v2, :cond_2

    .line 88
    .line 89
    sget-object v2, Lpb/c;->L:Lorg/slf4j/Logger;

    .line 90
    .line 91
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-eqz v3, :cond_2

    .line 96
    .line 97
    new-instance v3, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    const-string v4, "byteCount="

    .line 103
    .line 104
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    iget v4, p0, Lpb/c;->l:I

    .line 108
    .line 109
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string v4, " but readBytesWireFormat returned "

    .line 113
    .line 114
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    :cond_2
    iget v0, p0, Lpb/c;->l:I

    .line 128
    .line 129
    add-int/2addr v1, v0

    .line 130
    :cond_3
    sub-int/2addr v1, p2

    .line 131
    iput v1, p0, Lpb/c;->d:I

    .line 132
    .line 133
    invoke-virtual {p0}, Lpb/c;->z()Z

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    const/4 v0, 0x4

    .line 138
    if-eqz p2, :cond_4

    .line 139
    .line 140
    new-array p2, v1, [B

    .line 141
    .line 142
    const/4 v2, 0x0

    .line 143
    invoke-static {p1, v0, p2, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, p2}, Lpb/c;->I([B)V

    .line 147
    .line 148
    .line 149
    :cond_4
    invoke-virtual {p0, p1, v0, v1}, Lpb/c;->y([BII)Z

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    if-eqz p1, :cond_5

    .line 154
    .line 155
    return v1

    .line 156
    :cond_5
    new-instance p1, Llb/h;

    .line 157
    .line 158
    new-instance p2, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    const-string v0, "Signature verification failed for "

    .line 164
    .line 165
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    throw p1
.end method

.method public j()Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/c;->x:Ljava/lang/Long;

    .line 2
    .line 3
    return-object v0
.end method

.method public j0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public k([BI)I
    .locals 8

    .line 1
    iput p2, p0, Lpb/c;->c:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lpb/c;->U0([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    add-int/lit8 v1, v0, 0x1

    .line 9
    .line 10
    invoke-virtual {p0, p1, v1}, Lpb/c;->V0([BI)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    div-int/lit8 v3, v2, 0x2

    .line 15
    .line 16
    and-int/lit16 v3, v3, 0xff

    .line 17
    .line 18
    int-to-byte v3, v3

    .line 19
    aput-byte v3, p1, v0

    .line 20
    .line 21
    add-int/2addr v1, v2

    .line 22
    div-int/lit8 v2, v2, 0x2

    .line 23
    .line 24
    iput v2, p0, Lpb/c;->k:I

    .line 25
    .line 26
    add-int/lit8 v0, v1, 0x2

    .line 27
    .line 28
    invoke-virtual {p0, p1, v0}, Lpb/c;->T0([BI)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iput v0, p0, Lpb/c;->l:I

    .line 33
    .line 34
    add-int/lit8 v2, v1, 0x1

    .line 35
    .line 36
    and-int/lit16 v3, v0, 0xff

    .line 37
    .line 38
    int-to-byte v3, v3

    .line 39
    aput-byte v3, p1, v1

    .line 40
    .line 41
    add-int/lit8 v1, v1, 0x2

    .line 42
    .line 43
    shr-int/lit8 v3, v0, 0x8

    .line 44
    .line 45
    and-int/lit16 v3, v3, 0xff

    .line 46
    .line 47
    int-to-byte v3, v3

    .line 48
    aput-byte v3, p1, v2

    .line 49
    .line 50
    add-int/2addr v1, v0

    .line 51
    sub-int v5, v1, p2

    .line 52
    .line 53
    iput v5, p0, Lpb/c;->d:I

    .line 54
    .line 55
    iget-object v2, p0, Lpb/c;->u:Lpb/b;

    .line 56
    .line 57
    if-eqz v2, :cond_0

    .line 58
    .line 59
    iget v4, p0, Lpb/c;->c:I

    .line 60
    .line 61
    iget-object v7, p0, Lpb/c;->v:Lpb/c;

    .line 62
    .line 63
    move-object v3, p1

    .line 64
    move-object v6, p0

    .line 65
    invoke-virtual/range {v2 .. v7}, Lpb/b;->b([BIILlb/b;Llb/b;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    iget p1, p0, Lpb/c;->d:I

    .line 69
    .line 70
    return p1
.end method

.method public final k0()I
    .locals 1

    .line 1
    iget v0, p0, Lpb/c;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public l0()Llb/c;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public n(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lpb/c;->y:Ljava/lang/Exception;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw p1
.end method

.method public final n0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lpb/c;->q:Z

    .line 2
    .line 3
    return v0
.end method

.method public o()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final o0()I
    .locals 1

    .line 1
    iget v0, p0, Lpb/c;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public p()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final p0()Ldb/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/c;->w:Ldb/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final q0()Lpb/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/c;->u:Lpb/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lpb/c;->I:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lpb/c;->H:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lpb/c;->E:Ljava/lang/String;

    .line 6
    .line 7
    return-void
.end method

.method public final r0()B
    .locals 1

    .line 1
    iget-byte v0, p0, Lpb/c;->b:B

    .line 2
    .line 3
    return v0
.end method

.method public reset()V
    .locals 2

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    iput-byte v0, p0, Lpb/c;->b:B

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lpb/c;->g:I

    .line 7
    .line 8
    iput v0, p0, Lpb/c;->f:I

    .line 9
    .line 10
    iput-boolean v0, p0, Lpb/c;->q:Z

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput-object v1, p0, Lpb/c;->u:Lpb/b;

    .line 14
    .line 15
    iput v0, p0, Lpb/c;->i:I

    .line 16
    .line 17
    const v0, 0xffff

    .line 18
    .line 19
    .line 20
    iput v0, p0, Lpb/c;->m:I

    .line 21
    .line 22
    return-void
.end method

.method public s(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final s0()I
    .locals 1

    .line 1
    iget v0, p0, Lpb/c;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public final setPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lpb/c;->t:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final t(I)V
    .locals 1

    .line 1
    iget v0, p0, Lpb/c;->g:I

    .line 2
    .line 3
    or-int/2addr p1, v0

    .line 4
    iput p1, p0, Lpb/c;->g:I

    .line 5
    .line 6
    return-void
.end method

.method public final t0()I
    .locals 1

    .line 1
    iget v0, p0, Lpb/c;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-byte v0, p0, Lpb/c;->a:B

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-eqz v0, :cond_a

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v2, :cond_9

    .line 8
    .line 9
    if-eq v0, v1, :cond_8

    .line 10
    .line 11
    const/16 v2, 0x10

    .line 12
    .line 13
    if-eq v0, v2, :cond_7

    .line 14
    .line 15
    const/16 v2, 0x32

    .line 16
    .line 17
    if-eq v0, v2, :cond_6

    .line 18
    .line 19
    const/16 v2, 0x34

    .line 20
    .line 21
    if-eq v0, v2, :cond_5

    .line 22
    .line 23
    const/4 v2, 0x6

    .line 24
    if-eq v0, v2, :cond_4

    .line 25
    .line 26
    const/4 v2, 0x7

    .line 27
    if-eq v0, v2, :cond_3

    .line 28
    .line 29
    const/16 v2, 0x8

    .line 30
    .line 31
    if-eq v0, v2, :cond_2

    .line 32
    .line 33
    const/16 v2, 0x2a

    .line 34
    .line 35
    if-eq v0, v2, :cond_1

    .line 36
    .line 37
    const/16 v2, 0x2b

    .line 38
    .line 39
    if-eq v0, v2, :cond_0

    .line 40
    .line 41
    packed-switch v0, :pswitch_data_0

    .line 42
    .line 43
    .line 44
    packed-switch v0, :pswitch_data_1

    .line 45
    .line 46
    .line 47
    packed-switch v0, :pswitch_data_2

    .line 48
    .line 49
    .line 50
    packed-switch v0, :pswitch_data_3

    .line 51
    .line 52
    .line 53
    const-string v0, "UNKNOWN"

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :pswitch_0
    const-string v0, "SMB_COM_TREE_CONNECT_ANDX"

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :pswitch_1
    const-string v0, "SMB_COM_LOGOFF_ANDX"

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :pswitch_2
    const-string v0, "SMB_COM_SESSION_SETUP_ANDX"

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :pswitch_3
    const-string v0, "SMB_COM_NEGOTIATE"

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :pswitch_4
    const-string v0, "SMB_COM_TREE_DISCONNECT"

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :pswitch_5
    const-string v0, "SMB_COM_WRITE_ANDX"

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :pswitch_6
    const-string v0, "SMB_COM_READ_ANDX"

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :pswitch_7
    const-string v0, "SMB_COM_OPEN_ANDX"

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :pswitch_8
    const-string v0, "SMB_COM_TRANSACTION_SECONDARY"

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :pswitch_9
    const-string v0, "SMB_COM_TRANSACTION"

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :pswitch_a
    const-string v0, "SMB_COM_LOCKING_ANDX"

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :pswitch_b
    const-string v0, "SMB_COM_NT_CREATE_ANDX"

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :pswitch_c
    const-string v0, "SMB_COM_NT_TRANSACT_SECONDARY"

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :pswitch_d
    const-string v0, "SMB_COM_NT_TRANSACT"

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_0
    const-string v0, "SMB_COM_ECHO"

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_1
    const-string v0, "SMB_COM_MOVE"

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_2
    const-string v0, "SMB_COM_QUERY_INFORMATION"

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_3
    const-string v0, "SMB_COM_RENAME"

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_4
    const-string v0, "SMB_COM_DELETE"

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_5
    const-string v0, "SMB_COM_FIND_CLOSE2"

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_6
    const-string v0, "SMB_COM_TRANSACTION2"

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_7
    const-string v0, "SMB_COM_CHECK_DIRECTORY"

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_8
    const-string v0, "SMB_COM_CLOSE"

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_9
    const-string v0, "SMB_COM_DELETE_DIRECTORY"

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_a
    const-string v0, "SMB_COM_CREATE_DIRECTORY"

    .line 129
    .line 130
    :goto_0
    iget v2, p0, Lpb/c;->f:I

    .line 131
    .line 132
    if-nez v2, :cond_b

    .line 133
    .line 134
    const-string v2, "0"

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_b
    invoke-static {v2}, LLb/O;->a(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    :goto_1
    new-instance v3, Ljava/lang/String;

    .line 142
    .line 143
    new-instance v4, Ljava/lang/StringBuilder;

    .line 144
    .line 145
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 146
    .line 147
    .line 148
    const-string v5, "command="

    .line 149
    .line 150
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string v0, ",received="

    .line 157
    .line 158
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    iget-boolean v0, p0, Lpb/c;->q:Z

    .line 162
    .line 163
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string v0, ",errorCode="

    .line 167
    .line 168
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    const-string v0, ",flags=0x"

    .line 175
    .line 176
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    iget-byte v0, p0, Lpb/c;->b:B

    .line 180
    .line 181
    and-int/lit16 v0, v0, 0xff

    .line 182
    .line 183
    invoke-static {v0, v1}, LNb/e;->c(II)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    const-string v0, ",flags2=0x"

    .line 191
    .line 192
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    iget v0, p0, Lpb/c;->g:I

    .line 196
    .line 197
    invoke-static {v0, v1}, LNb/e;->c(II)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    const-string v0, ",signSeq="

    .line 205
    .line 206
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    iget v0, p0, Lpb/c;->r:I

    .line 210
    .line 211
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    const-string v0, ",tid="

    .line 215
    .line 216
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    iget v0, p0, Lpb/c;->m:I

    .line 220
    .line 221
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    const-string v0, ",pid="

    .line 225
    .line 226
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    iget v0, p0, Lpb/c;->h:I

    .line 230
    .line 231
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    const-string v0, ",uid="

    .line 235
    .line 236
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    iget v0, p0, Lpb/c;->i:I

    .line 240
    .line 241
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    const-string v0, ",mid="

    .line 245
    .line 246
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    iget v0, p0, Lpb/c;->j:I

    .line 250
    .line 251
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    const-string v0, ",wordCount="

    .line 255
    .line 256
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    iget v0, p0, Lpb/c;->k:I

    .line 260
    .line 261
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    const-string v0, ",byteCount="

    .line 265
    .line 266
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    iget v0, p0, Lpb/c;->l:I

    .line 270
    .line 271
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    invoke-direct {v3, v0}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    return-object v3

    .line 282
    nop

    .line 283
    :pswitch_data_0
    .packed-switch -0x60
        :pswitch_d
        :pswitch_c
        :pswitch_b
    .end packed-switch

    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    :pswitch_data_1
    .packed-switch 0x24
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch

    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    :pswitch_data_2
    .packed-switch 0x2d
        :pswitch_7
        :pswitch_6
        :pswitch_5
    .end packed-switch

    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    :pswitch_data_3
    .packed-switch 0x71
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public u(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lpb/c;->p:Z

    .line 2
    .line 3
    return-void
.end method

.method public u0()Lpb/c;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final v0()I
    .locals 1

    .line 1
    iget v0, p0, Lpb/c;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public w()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lpb/c;->q:Z

    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 6
    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    throw v0
.end method

.method public w0()Lpb/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lpb/c;->v:Lpb/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lpb/c;->s:Z

    .line 2
    .line 3
    return v0
.end method

.method public x0()I
    .locals 1

    .line 1
    iget v0, p0, Lpb/c;->r:I

    .line 2
    .line 3
    return v0
.end method

.method public y([BII)Z
    .locals 8

    .line 1
    iget-object v0, p0, Lpb/c;->u:Lpb/b;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lpb/c;->U()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v2, p0, Lpb/c;->u:Lpb/b;

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v3, p1

    .line 16
    move v4, p2

    .line 17
    move v5, p3

    .line 18
    move-object v7, p0

    .line 19
    invoke-virtual/range {v2 .. v7}, Lpb/b;->a([BIIILlb/b;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput-boolean p1, p0, Lpb/c;->s:Z

    .line 24
    .line 25
    xor-int/2addr p1, v1

    .line 26
    return p1

    .line 27
    :cond_0
    return v1
.end method

.method public final y0()I
    .locals 1

    .line 1
    iget v0, p0, Lpb/c;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public z()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lpb/c;->D:Z

    .line 2
    .line 3
    return v0
.end method

.method public z0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lpb/c;->p:Z

    .line 2
    .line 3
    return v0
.end method
