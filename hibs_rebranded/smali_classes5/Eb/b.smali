.class public LEb/b;
.super Lvb/d;
.source "SourceFile"

# interfaces
.implements Llb/n;


# static fields
.field public static final C2:B = 0x1t

.field public static final I2:B = 0x2t

.field public static final I4:I = 0x100

.field public static final R4:I = 0x200

.field public static final R8:I = 0x1000

.field public static final Sa:I = 0x4000

.field public static final Ta:I = 0x8000

.field public static final Ua:I = 0x8

.field public static final V2:B = 0x3t

.field public static final V3:I = 0x20

.field public static final Va:I = 0x10

.field public static final Wa:I = 0x20

.field public static final Xa:I = 0x40

.field public static final Ya:I = 0x80

.field public static final b4:I = 0x1

.field public static final ba:I = 0x2000

.field public static final h3:I = 0x0

.field public static final h4:I = 0x2

.field public static final h5:I = 0x400

.field public static final h6:I = 0x800

.field public static final q3:I = 0x10


# instance fields
.field public p2:B

.field public q2:I

.field public x2:I

.field public y2:I


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lvb/d;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public E()Z
    .locals 2

    .line 1
    iget v0, p0, LEb/b;->q2:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x3

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, LEb/b;->x2:I

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    and-int/2addr v0, v1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 18
    :goto_1
    return v0
.end method

.method public M0([BI)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x10

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    add-int/lit8 v0, p2, 0x2

    .line 10
    .line 11
    aget-byte v0, p1, v0

    .line 12
    .line 13
    iput-byte v0, p0, LEb/b;->p2:B

    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x4

    .line 16
    .line 17
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput v0, p0, LEb/b;->q2:I

    .line 22
    .line 23
    add-int/lit8 v0, p2, 0x8

    .line 24
    .line 25
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, p0, LEb/b;->x2:I

    .line 30
    .line 31
    add-int/lit8 v0, p2, 0xc

    .line 32
    .line 33
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iput p1, p0, LEb/b;->y2:I

    .line 38
    .line 39
    add-int/lit8 p1, p2, 0x10

    .line 40
    .line 41
    sub-int/2addr p1, p2

    .line 42
    return p1

    .line 43
    :cond_0
    new-instance p1, Llb/h;

    .line 44
    .line 45
    const-string p2, "Structure size is not 16"

    .line 46
    .line 47
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1
.end method

.method public V(Llb/c;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lvb/d;->n0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Lvb/b;

    .line 9
    .line 10
    invoke-virtual {p0}, Lvb/b;->H0()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {v0, v1}, Lvb/b;->T0(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-super {p0, p1}, Lvb/d;->V(Llb/c;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public W0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public Z()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/b;->H0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public b1()I
    .locals 1

    .line 1
    iget v0, p0, LEb/b;->x2:I

    .line 2
    .line 3
    return v0
.end method

.method public c1()I
    .locals 1

    .line 1
    iget v0, p0, LEb/b;->y2:I

    .line 2
    .line 3
    return v0
.end method

.method public d1()I
    .locals 1

    .line 1
    iget v0, p0, LEb/b;->q2:I

    .line 2
    .line 3
    return v0
.end method

.method public e1()B
    .locals 1

    .line 1
    iget-byte v0, p0, LEb/b;->p2:B

    .line 2
    .line 3
    return v0
.end method

.method public getService()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final k0()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/b;->H0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method
