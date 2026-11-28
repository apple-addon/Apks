.class public final Lׅ/a91;
.super Lׅ/n22;
.source "_"


# instance fields
.field public final m:[I

.field public final n:Lׅ/en0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[II[I)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lׅ/n22;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[I)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iput-object p7, p1, Lׅ/a91;->m:[I

    .line 6
    .line 7
    new-instance p2, Lׅ/en0;

    .line 8
    .line 9
    const/16 p3, 0x64

    .line 10
    .line 11
    const/4 p4, 0x0

    .line 12
    invoke-direct {p2, p3, p4}, Lׅ/en0;-><init>(II)V

    .line 13
    .line 14
    .line 15
    iput-object p2, p1, Lׅ/a91;->n:Lׅ/en0;

    .line 16
    .line 17
    iget-object p2, p1, Lׅ/md;->O:Lׅ/ld;

    .line 18
    .line 19
    check-cast p2, Lׅ/tc;

    .line 20
    .line 21
    iput p6, p2, Lׅ/tc;->К:I

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final F(Lׅ/qd;)V
    .locals 3

    .line 1
    sget-object v0, Lׅ/a20;->С:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v2, v1}, Lׅ/xc;->D(II)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p0, v1, v2}, Lׅ/xc;->D(II)V

    .line 14
    .line 15
    .line 16
    :goto_0
    invoke-super {p0, p1}, Lׅ/af;->F(Lׅ/qd;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lׅ/a91;->n:Lׅ/en0;

    .line 20
    .line 21
    invoke-virtual {p1}, Lׅ/en0;->clear()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final bridge synthetic a(Lׅ/kl0;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/qd;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/a91;->F(Lׅ/qd;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final f(Landroid/database/Cursor;JJI)I
    .locals 7

    .line 1
    iget-wide v0, p0, Lׅ/xc;->С:J

    .line 2
    .line 3
    cmp-long v2, v0, p2

    .line 4
    .line 5
    if-eqz v2, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/a91;->n:Lׅ/en0;

    .line 8
    .line 9
    invoke-virtual {v0, p2, p3}, Lׅ/en0;->B(J)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x5

    .line 16
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    if-lez p6, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, Lׅ/a91;->m:[I

    .line 26
    .line 27
    array-length p2, p1

    .line 28
    if-gt p6, p2, :cond_0

    .line 29
    .line 30
    sub-int/2addr p6, v1

    .line 31
    aget p1, p1, p6

    .line 32
    .line 33
    return p1

    .line 34
    :cond_0
    iget-object p1, p0, Lׅ/md;->O:Lׅ/ld;

    .line 35
    .line 36
    check-cast p1, Lׅ/tc;

    .line 37
    .line 38
    iget p1, p1, Lׅ/tc;->К:I

    .line 39
    .line 40
    return p1

    .line 41
    :cond_1
    move-object v0, p0

    .line 42
    move-object v1, p1

    .line 43
    move-wide v2, p2

    .line 44
    move-wide v4, p4

    .line 45
    move v6, p6

    .line 46
    invoke-super/range {v0 .. v6}, Lׅ/af;->f(Landroid/database/Cursor;JJI)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    return p1
.end method

.method public final h()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lׅ/xc;->С:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final z(J)V
    .locals 2

    .line 1
    iput-wide p1, p0, Lׅ/xc;->С:J

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/a91;->n:Lׅ/en0;

    .line 4
    .line 5
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2, v1}, Lׅ/en0;->Х(JLjava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final С(Lׅ/s51;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lׅ/xc;->С(Lׅ/s51;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, -0x2

    .line 5
    if-eq p3, p1, :cond_0

    .line 6
    .line 7
    const/16 p1, -0xa

    .line 8
    .line 9
    if-ne p3, p1, :cond_1

    .line 10
    .line 11
    :cond_0
    instance-of p1, p2, Lׅ/g61;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    check-cast p2, Lׅ/g61;

    .line 16
    .line 17
    const p1, 0x7f0d028e

    .line 18
    .line 19
    .line 20
    check-cast p2, Lcom/maxmpz/widget/player/list/TextItemView;

    .line 21
    .line 22
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/player/list/TextItemView;->A1(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method
