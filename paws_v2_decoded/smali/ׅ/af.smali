.class public abstract Lׅ/af;
.super Lׅ/xc;
.source "_"

# interfaces
.implements Lׅ/wc;


# instance fields
.field public final j:[I

.field public k:I

.field public final l:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/md;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;)V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, Lׅ/af;->j:[I

    .line 5
    .line 6
    sget-object p1, Lׅ/q20;->i0:Lׅ/pt1;

    .line 7
    .line 8
    iget p1, p1, Lׅ/zf0;->А:I

    .line 9
    .line 10
    iput p1, p0, Lׅ/af;->l:I

    .line 11
    .line 12
    iget-object p1, p0, Lׅ/md;->O:Lׅ/ld;

    .line 13
    .line 14
    check-cast p1, Lׅ/tc;

    .line 15
    .line 16
    iget-object p2, p3, Lׅ/ii1;->В:Lׅ/rg1;

    .line 17
    .line 18
    sget-object p3, Lׅ/q20;->U:Lׅ/pt1;

    .line 19
    .line 20
    iget p3, p3, Lׅ/zf0;->А:I

    .line 21
    .line 22
    const/4 p4, 0x1

    .line 23
    if-ne p3, p4, :cond_1

    .line 24
    .line 25
    instance-of p5, p2, Lׅ/ie1;

    .line 26
    .line 27
    if-eqz p5, :cond_1

    .line 28
    .line 29
    check-cast p2, Lׅ/ie1;

    .line 30
    .line 31
    invoke-virtual {p2}, Lׅ/je1;->m1()Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_0

    .line 36
    .line 37
    const/4 p3, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 p3, 0x0

    .line 40
    :cond_1
    :goto_0
    iput p3, p1, Lׅ/tc;->P:I

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public F(Lׅ/qd;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lׅ/xc;->a(Lׅ/kl0;)V

    .line 2
    .line 3
    .line 4
    iget p1, p1, Lׅ/qd;->о:I

    .line 5
    .line 6
    iput p1, p0, Lׅ/xc;->c:I

    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic a(Lׅ/kl0;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/qd;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/af;->F(Lׅ/qd;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e(Lׅ/s51;ILandroid/database/Cursor;Landroid/view/View;)Z
    .locals 3

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/xc;->e(Lׅ/s51;ILandroid/database/Cursor;Landroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p2, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return p2

    .line 9
    :cond_0
    instance-of p1, p4, Lׅ/zg0;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    if-eqz p1, :cond_4

    .line 13
    .line 14
    iget p1, p0, Lׅ/af;->l:I

    .line 15
    .line 16
    if-eqz p1, :cond_3

    .line 17
    .line 18
    const/16 v1, 0x9

    .line 19
    .line 20
    if-eq p1, v0, :cond_2

    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    if-eq p1, v2, :cond_1

    .line 24
    .line 25
    invoke-interface {p3, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-ne p1, v0, :cond_3

    .line 30
    .line 31
    :cond_1
    :goto_0
    const/4 p2, 0x1

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    invoke-interface {p3, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-ne p1, v0, :cond_3

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    :goto_1
    check-cast p4, Lׅ/zg0;

    .line 41
    .line 42
    check-cast p4, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 43
    .line 44
    iput-boolean p2, p4, Lcom/maxmpz/widget/player/list/AAItemView;->j0:Z

    .line 45
    .line 46
    iget-object p1, p4, Lcom/maxmpz/widget/player/list/AAItemView;->J:Lcom/maxmpz/widget/player/list/LyricsButton;

    .line 47
    .line 48
    if-eqz p1, :cond_4

    .line 49
    .line 50
    xor-int/2addr p2, v0

    .line 51
    iput-boolean p2, p1, Lcom/maxmpz/widget/player/list/LyricsButton;->z0:Z

    .line 52
    .line 53
    :cond_4
    return v0
.end method

.method public f(Landroid/database/Cursor;JJI)I
    .locals 0

    .line 1
    if-lez p6, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/af;->j:[I

    .line 4
    .line 5
    array-length p2, p1

    .line 6
    if-gt p6, p2, :cond_0

    .line 7
    .line 8
    add-int/lit8 p6, p6, -0x1

    .line 9
    .line 10
    aget p1, p1, p6

    .line 11
    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public final i(Landroid/database/Cursor;)I
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final k(Landroid/database/Cursor;)I
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    if-gez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return p1

    .line 10
    :cond_0
    const/16 v0, 0x3e7

    .line 11
    .line 12
    if-le p1, v0, :cond_1

    .line 13
    .line 14
    return v0

    .line 15
    :cond_1
    return p1
.end method

.method public final l(Landroid/database/Cursor;Lׅ/vg0;)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    iget-object p2, p2, Lׅ/vg0;->А:Ljava/lang/String;

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    return-object p2

    .line 9
    :cond_1
    :goto_0
    const/4 p2, 0x2

    .line 10
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final m(Landroid/database/Cursor;)I
    .locals 1

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x1

    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    iget p1, p0, Lׅ/af;->k:I

    .line 11
    .line 12
    return p1

    .line 13
    :cond_0
    iget p1, p0, Lׅ/xc;->a:I

    .line 14
    .line 15
    return p1
.end method

.method public o(I)I
    .locals 0

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const p1, 0x7f0d0140

    .line 4
    .line 5
    .line 6
    return p1

    .line 7
    :cond_0
    invoke-super {p0, p1}, Lׅ/md;->o(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public final q(Landroid/database/Cursor;Lׅ/vg0;)I
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget p2, p2, Lׅ/vg0;->В:I

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    and-int/lit8 p1, p2, 0x7

    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p2, 0x4

    .line 11
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getInt(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public final r(Landroid/database/Cursor;Lׅ/vg0;)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    iget-object p2, p2, Lׅ/vg0;->B:Ljava/lang/String;

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    return-object p2

    .line 9
    :cond_1
    :goto_0
    const/4 p2, 0x1

    .line 10
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final w(Landroid/content/res/TypedArray;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lׅ/xc;->w(Landroid/content/res/TypedArray;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lׅ/af;->k:I

    .line 11
    .line 12
    return-void
.end method

.method public final А(JIIIZ)I
    .locals 7

    .line 1
    const/4 v3, -0x1

    .line 2
    const/4 v6, 0x1

    .line 3
    move-object v0, p0

    .line 4
    move-wide v1, p1

    .line 5
    move v4, p4

    .line 6
    move v5, p5

    .line 7
    invoke-virtual/range {v0 .. v6}, Lׅ/xc;->В(JIIIZ)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
