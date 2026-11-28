.class public LCb/a;
.super Lvb/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "LCb/b;",
        ">;"
    }
.end annotation


# static fields
.field public static final C2:I = 0x8

.field public static final I2:I = 0x10

.field public static final I4:I = 0x800

.field public static final V2:I = 0x20

.field public static final V3:I = 0x100

.field public static final b4:I = 0x200

.field public static final h3:I = 0x40

.field public static final h4:I = 0x400

.field public static final p2:I = 0x1

.field public static final q2:I = 0x1

.field public static final q3:I = 0x80

.field public static final x2:I = 0x2

.field public static final y2:I = 0x4


# instance fields
.field public final V1:[B

.field public b2:I

.field public g2:I

.field public h2:I


# direct methods
.method public constructor <init>(Ldb/i;[B)V
    .locals 1

    .line 1
    const/16 v0, 0xf

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ldb/i;->m()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, LCb/a;->b2:I

    .line 11
    .line 12
    iput-object p2, p0, LCb/a;->V1:[B

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public M0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public W0([BI)I
    .locals 4

    .line 1
    const-wide/16 v0, 0x20

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LCb/a;->g2:I

    .line 7
    .line 8
    int-to-long v0, v0

    .line 9
    add-int/lit8 v2, p2, 0x2

    .line 10
    .line 11
    invoke-static {v0, v1, p1, v2}, LFb/a;->f(J[BI)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v0, p2, 0x4

    .line 15
    .line 16
    iget v1, p0, LCb/a;->b2:I

    .line 17
    .line 18
    int-to-long v1, v1

    .line 19
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 20
    .line 21
    .line 22
    add-int/lit8 v0, p2, 0x8

    .line 23
    .line 24
    iget-object v1, p0, LCb/a;->V1:[B

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    const/16 v3, 0x10

    .line 28
    .line 29
    invoke-static {v1, v2, p1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 30
    .line 31
    .line 32
    add-int/lit8 v0, p2, 0x18

    .line 33
    .line 34
    iget v1, p0, LCb/a;->h2:I

    .line 35
    .line 36
    int-to-long v1, v1

    .line 37
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 p1, p2, 0x20

    .line 41
    .line 42
    sub-int/2addr p1, p2

    .line 43
    return p1
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LCb/a;->e1(Ldb/d;Lvb/c;)LCb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)LCb/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "LCb/b;",
            ">;)",
            "LCb/b;"
        }
    .end annotation

    .line 1
    new-instance p2, LCb/b;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p2, p1}, LCb/b;-><init>(Ldb/i;)V

    .line 8
    .line 9
    .line 10
    return-object p2
.end method

.method public f1(I)V
    .locals 0

    .line 1
    iput p1, p0, LCb/a;->h2:I

    .line 2
    .line 3
    return-void
.end method

.method public g1(I)V
    .locals 0

    .line 1
    iput p1, p0, LCb/a;->g2:I

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    const/16 v0, 0x60

    .line 2
    .line 3
    invoke-static {v0}, Lvb/b;->U0(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
