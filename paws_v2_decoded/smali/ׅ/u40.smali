.class public final Lׅ/u40;
.super Lׅ/xc;
.source "_"

# interfaces
.implements Lׅ/wc;
.implements Lׅ/vc;


# instance fields
.field public final j:Lׅ/t40;

.field public k:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[I)V
    .locals 10

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/md;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/md;->O:Lׅ/ld;

    .line 5
    .line 6
    move-object v1, v0

    .line 7
    check-cast v1, Lׅ/tc;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    iput v2, v1, Lׅ/ld;->X:I

    .line 11
    .line 12
    check-cast v0, Lׅ/tc;

    .line 13
    .line 14
    iput v2, v0, Lׅ/ld;->Х:I

    .line 15
    .line 16
    new-instance v3, Lׅ/t40;

    .line 17
    .line 18
    const/4 v9, 0x0

    .line 19
    move-object v4, p1

    .line 20
    move-object v5, p2

    .line 21
    move-object v6, p3

    .line 22
    move-object v7, p4

    .line 23
    move-object v8, p5

    .line 24
    invoke-direct/range {v3 .. v9}, Lׅ/t40;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[II)V

    .line 25
    .line 26
    .line 27
    iget-object p1, v3, Lׅ/md;->O:Lׅ/ld;

    .line 28
    .line 29
    check-cast p1, Lׅ/tc;

    .line 30
    .line 31
    iput v2, p1, Lׅ/tc;->y:I

    .line 32
    .line 33
    iput-object v3, p0, Lׅ/u40;->j:Lׅ/t40;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final B([J)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/u40;->j:Lׅ/t40;

    .line 4
    .line 5
    iget-object v1, v1, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 6
    .line 7
    array-length v2, p1

    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    if-lez v2, :cond_6

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    if-eqz v1, :cond_6

    .line 16
    .line 17
    :cond_0
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v2, 0x0

    .line 25
    :goto_0
    array-length v6, p1

    .line 26
    const/4 v7, 0x0

    .line 27
    :goto_1
    if-ge v7, v6, :cond_5

    .line 28
    .line 29
    aget-wide v8, p1, v7

    .line 30
    .line 31
    long-to-int v9, v8

    .line 32
    if-ge v9, v2, :cond_3

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-interface {v0, v9}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    if-eqz v8, :cond_2

    .line 41
    .line 42
    invoke-interface {v0, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 43
    .line 44
    .line 45
    move-result-wide v8

    .line 46
    neg-long v8, v8

    .line 47
    aput-wide v8, p1, v7

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    aput-wide v3, p1, v7

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_3
    if-eqz v1, :cond_4

    .line 54
    .line 55
    sub-int/2addr v9, v2

    .line 56
    invoke-interface {v1, v9}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    if-eqz v8, :cond_4

    .line 61
    .line 62
    invoke-interface {v1, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 63
    .line 64
    .line 65
    move-result-wide v8

    .line 66
    aput-wide v8, p1, v7

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_4
    aput-wide v3, p1, v7

    .line 70
    .line 71
    :goto_2
    add-int/lit8 v7, v7, 0x1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_5
    return-void

    .line 75
    :cond_6
    array-length v0, p1

    .line 76
    invoke-static {p1, v5, v0, v3, v4}, Ljava/util/Arrays;->fill([JIIJ)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final E(Lׅ/en0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/u40;->j:Lׅ/t40;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/xc;->с:Lׅ/en0;

    .line 4
    .line 5
    return-void
.end method

.method public final F(IIIIILjava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/md;->O:Lׅ/ld;

    .line 2
    .line 3
    check-cast v0, Lׅ/tc;

    .line 4
    .line 5
    iput p1, v0, Lׅ/ld;->В:I

    .line 6
    .line 7
    iput p2, v0, Lׅ/tc;->у:I

    .line 8
    .line 9
    iput p4, v0, Lׅ/ld;->B:I

    .line 10
    .line 11
    iput-object p6, v0, Lׅ/ld;->x:Ljava/lang/String;

    .line 12
    .line 13
    iput p3, v0, Lׅ/tc;->K:I

    .line 14
    .line 15
    iput p5, v0, Lׅ/ld;->А:I

    .line 16
    .line 17
    return-void
.end method

.method public final a(Lׅ/kl0;)V
    .locals 3

    .line 1
    check-cast p1, Lׅ/v40;

    .line 2
    .line 3
    invoke-super {p0, p1}, Lׅ/xc;->a(Lׅ/kl0;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lׅ/v40;->c:Lׅ/kl0;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lׅ/kl0;->А()Landroid/database/Cursor;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    const/4 v0, 0x0

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/4 v1, 0x0

    .line 25
    :goto_1
    iget-object v2, p0, Lׅ/u40;->j:Lׅ/t40;

    .line 26
    .line 27
    iput-object p1, v2, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 28
    .line 29
    iget-object p1, p0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    :cond_2
    iput v0, p0, Lׅ/u40;->k:I

    .line 38
    .line 39
    add-int/2addr v0, v1

    .line 40
    invoke-virtual {p0, v0}, Lׅ/a61;->p(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2, v0}, Lׅ/a61;->p(I)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final h()J
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/u40;->j:Lׅ/t40;

    .line 2
    .line 3
    iget-wide v0, v0, Lׅ/xc;->С:J

    .line 4
    .line 5
    return-wide v0
.end method

.method public final o(I)I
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

.method public final s(I)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 2
    .line 3
    if-ltz p1, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lׅ/u40;->k:I

    .line 6
    .line 7
    if-ge p1, v1, :cond_0

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    return-object p1
.end method

.method public final v(ILׅ/s51;Lׅ/b61;Lׅ/vg0;)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/u40;->k:I

    .line 2
    .line 3
    if-ge p1, v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, p0, Lׅ/u40;->j:Lׅ/t40;

    .line 7
    .line 8
    iget-object v2, v1, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 9
    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    sub-int/2addr p1, v0

    .line 13
    invoke-virtual {v1, p1, p2, p3, p4}, Lׅ/xc;->v(ILׅ/s51;Lׅ/b61;Lׅ/vg0;)V

    .line 14
    .line 15
    .line 16
    :cond_1
    :goto_0
    return-void
.end method

.method public final z(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/u40;->j:Lׅ/t40;

    .line 2
    .line 3
    iput-wide p1, v0, Lׅ/xc;->С:J

    .line 4
    .line 5
    return-void
.end method

.method public final А(JIIIZ)I
    .locals 13

    .line 1
    move/from16 v0, p3

    .line 2
    .line 3
    move/from16 v1, p4

    .line 4
    .line 5
    move/from16 v2, p5

    .line 6
    .line 7
    const-wide/16 v3, 0x0

    .line 8
    .line 9
    const/4 v5, -0x1

    .line 10
    cmp-long v6, p1, v3

    .line 11
    .line 12
    if-nez v6, :cond_0

    .line 13
    .line 14
    goto :goto_3

    .line 15
    :cond_0
    iget-object v3, p0, Lׅ/u40;->j:Lׅ/t40;

    .line 16
    .line 17
    iget-object v6, v3, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 18
    .line 19
    if-eqz v6, :cond_7

    .line 20
    .line 21
    invoke-interface {v6}, Landroid/database/Cursor;->getCount()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    goto :goto_3

    .line 28
    :cond_1
    if-eq v0, v5, :cond_2

    .line 29
    .line 30
    iget v3, p0, Lׅ/u40;->k:I

    .line 31
    .line 32
    sub-int/2addr v0, v3

    .line 33
    if-gez v0, :cond_2

    .line 34
    .line 35
    const/4 v9, -0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    move v9, v0

    .line 38
    :goto_0
    const/4 v0, 0x0

    .line 39
    if-eq v1, v5, :cond_3

    .line 40
    .line 41
    iget v3, p0, Lׅ/u40;->k:I

    .line 42
    .line 43
    sub-int/2addr v1, v3

    .line 44
    if-gez v1, :cond_3

    .line 45
    .line 46
    const/4 v10, 0x0

    .line 47
    goto :goto_1

    .line 48
    :cond_3
    move v10, v1

    .line 49
    :goto_1
    if-eq v2, v5, :cond_5

    .line 50
    .line 51
    iget v1, p0, Lׅ/u40;->k:I

    .line 52
    .line 53
    sub-int v1, v2, v1

    .line 54
    .line 55
    move-wide v7, p1

    .line 56
    move/from16 v12, p6

    .line 57
    .line 58
    if-gez v1, :cond_4

    .line 59
    .line 60
    const/4 v11, 0x0

    .line 61
    goto :goto_2

    .line 62
    :cond_4
    move v11, v1

    .line 63
    goto :goto_2

    .line 64
    :cond_5
    move-wide v7, p1

    .line 65
    move/from16 v12, p6

    .line 66
    .line 67
    move v11, v2

    .line 68
    :goto_2
    invoke-static/range {v6 .. v12}, Lׅ/i2;->g(Landroid/database/Cursor;JIIIZ)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eq p1, v5, :cond_6

    .line 73
    .line 74
    iget p2, p0, Lׅ/u40;->k:I

    .line 75
    .line 76
    add-int/2addr p1, p2

    .line 77
    :cond_6
    return p1

    .line 78
    :cond_7
    :goto_3
    return v5
.end method

.method public final О(Lׅ/s51;Landroid/view/View;II)V
    .locals 3

    .line 1
    if-gez p4, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lׅ/md;->c(Lׅ/s51;Landroid/view/View;II)V

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget v0, p0, Lׅ/u40;->k:I

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/md;->O:Lׅ/ld;

    .line 10
    .line 11
    if-ge p4, v0, :cond_1

    .line 12
    .line 13
    check-cast v1, Lׅ/tc;

    .line 14
    .line 15
    const/4 v0, 0x6

    .line 16
    iput v0, v1, Lׅ/tc;->y:I

    .line 17
    .line 18
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/xc;->О(Lׅ/s51;Landroid/view/View;II)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    check-cast v1, Lׅ/tc;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    iput v2, v1, Lׅ/tc;->y:I

    .line 26
    .line 27
    sub-int v0, p4, v0

    .line 28
    .line 29
    iget-object v1, p0, Lׅ/u40;->j:Lׅ/t40;

    .line 30
    .line 31
    invoke-virtual {v1, p1, p2, p3, v0}, Lׅ/xc;->О(Lׅ/s51;Landroid/view/View;II)V

    .line 32
    .line 33
    .line 34
    instance-of p1, p2, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    check-cast p2, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 39
    .line 40
    iput p4, p2, Lcom/maxmpz/widget/player/list/AAItemView;->v:I

    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public final Р()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/xc;->Р()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/u40;->j:Lׅ/t40;

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/xc;->Р()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final р()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/md;->р()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/u40;->j:Lׅ/t40;

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/md;->р()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final с()Lׅ/ld;
    .locals 1

    .line 1
    new-instance v0, Lׅ/tc;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/tc;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
