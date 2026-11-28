.class public abstract Lׅ/md;
.super Lׅ/eh0;
.source "_"


# instance fields
.field public final O:Lׅ/ld;

.field public o:I

.field public final p:Lׅ/ii1;

.field public final О:Lׅ/j;

.field public о:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/c4;-><init>(Landroid/content/Context;Lׅ/u62;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lׅ/md;->p:Lׅ/ii1;

    .line 5
    .line 6
    iput-object p4, p0, Lׅ/md;->О:Lׅ/j;

    .line 7
    .line 8
    invoke-virtual {p0}, Lׅ/md;->с()Lׅ/ld;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lׅ/md;->O:Lׅ/ld;

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput p1, p0, Lׅ/md;->o:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public abstract a(Lׅ/kl0;)V
.end method

.method public b(Lׅ/s51;)V
    .locals 3

    .line 1
    iget-object v0, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, p1, Lׅ/s51;->А:I

    .line 8
    .line 9
    iget v2, p1, Lׅ/s51;->В:I

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0, v1, v2}, Lׅ/md;->О(Lׅ/s51;Landroid/view/View;II)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public c(Lׅ/s51;Landroid/view/View;II)V
    .locals 0

    .line 1
    const/16 p3, -0xa

    .line 2
    .line 3
    if-eq p4, p3, :cond_2

    .line 4
    .line 5
    const/4 p3, -0x5

    .line 6
    if-eq p4, p3, :cond_0

    .line 7
    .line 8
    const/4 p3, -0x2

    .line 9
    if-eq p4, p3, :cond_2

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    instance-of p1, p2, Lׅ/c61;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Lׅ/c61;

    .line 17
    .line 18
    iget-object p1, p0, Lׅ/md;->O:Lׅ/ld;

    .line 19
    .line 20
    iget-object p1, p1, Lׅ/ld;->x:Ljava/lang/String;

    .line 21
    .line 22
    invoke-interface {p2, p4, p1}, Lׅ/c61;->z0(ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    return-void

    .line 26
    :cond_2
    invoke-virtual {p0, p1, p2, p4}, Lׅ/md;->С(Lׅ/s51;Landroid/view/View;I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/kl0;->A()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Lׅ/a61;->p(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public o(I)I
    .locals 2

    .line 1
    const/16 v0, -0x7d0

    .line 2
    .line 3
    if-eq p1, v0, :cond_5

    .line 4
    .line 5
    const/16 v0, -0x3e8

    .line 6
    .line 7
    if-eq p1, v0, :cond_5

    .line 8
    .line 9
    const/16 v0, -0xa

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/md;->O:Lׅ/ld;

    .line 12
    .line 13
    if-eq p1, v0, :cond_4

    .line 14
    .line 15
    const/4 v0, -0x2

    .line 16
    if-eq p1, v0, :cond_3

    .line 17
    .line 18
    const/16 v0, -0x66

    .line 19
    .line 20
    if-eq p1, v0, :cond_2

    .line 21
    .line 22
    const/16 v0, -0x65

    .line 23
    .line 24
    if-eq p1, v0, :cond_2

    .line 25
    .line 26
    const/4 v0, -0x5

    .line 27
    if-eq p1, v0, :cond_1

    .line 28
    .line 29
    const/4 v0, -0x4

    .line 30
    if-eq p1, v0, :cond_0

    .line 31
    .line 32
    invoke-super {p0, p1}, Lׅ/c4;->o(I)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    return p1

    .line 37
    :cond_0
    iget p1, v1, Lׅ/ld;->А:I

    .line 38
    .line 39
    return p1

    .line 40
    :cond_1
    iget p1, v1, Lׅ/ld;->B:I

    .line 41
    .line 42
    return p1

    .line 43
    :cond_2
    const p1, 0x7f0d0141

    .line 44
    .line 45
    .line 46
    return p1

    .line 47
    :cond_3
    iget p1, v1, Lׅ/ld;->В:I

    .line 48
    .line 49
    return p1

    .line 50
    :cond_4
    iget p1, v1, Lׅ/ld;->В:I

    .line 51
    .line 52
    return p1

    .line 53
    :cond_5
    const p1, 0x7f040067

    .line 54
    .line 55
    .line 56
    return p1
.end method

.method public abstract О(Lׅ/s51;Landroid/view/View;II)V
.end method

.method public С(Lׅ/s51;Landroid/view/View;I)V
    .locals 10

    .line 1
    iget-object p1, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Landroid/content/Context;

    .line 4
    .line 5
    instance-of v0, p2, Lׅ/i61;

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/md;->p:Lׅ/ii1;

    .line 10
    .line 11
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 12
    .line 13
    invoke-interface {v0}, Lׅ/ae1;->E0()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-interface {v0}, Lׅ/ae1;->r()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-static {p1, v0}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    move v8, p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    const/4 v8, 0x0

    .line 35
    :goto_0
    iget-object p1, p0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    iget-object p1, p1, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    const/4 v0, 0x2

    .line 44
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :goto_1
    move-object v6, p1

    .line 49
    goto :goto_2

    .line 50
    :cond_1
    const/4 p1, 0x0

    .line 51
    goto :goto_1

    .line 52
    :goto_2
    move-object v2, p2

    .line 53
    check-cast v2, Lׅ/i61;

    .line 54
    .line 55
    const/4 v9, 0x0

    .line 56
    const-wide/16 v3, 0x0

    .line 57
    .line 58
    move v7, p3

    .line 59
    invoke-interface/range {v2 .. v9}, Lׅ/i61;->r(JLjava/lang/String;Ljava/lang/String;IIZ)V

    .line 60
    .line 61
    .line 62
    :cond_2
    instance-of p1, p2, Lׅ/f61;

    .line 63
    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    check-cast p2, Lׅ/f61;

    .line 67
    .line 68
    iget-object p1, p0, Lׅ/md;->O:Lׅ/ld;

    .line 69
    .line 70
    iget p3, p1, Lׅ/ld;->A:I

    .line 71
    .line 72
    iget p1, p1, Lׅ/ld;->х:F

    .line 73
    .line 74
    check-cast p2, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 75
    .line 76
    iput p3, p2, Lcom/maxmpz/widget/player/list/AAItemView;->g0:I

    .line 77
    .line 78
    iput p1, p2, Lcom/maxmpz/widget/player/list/AAItemView;->h0:F

    .line 79
    .line 80
    :cond_3
    return-void
.end method

.method public р()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/md;->о:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lׅ/md;->о:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Lׅ/md;->d()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public abstract с()Lׅ/ld;
.end method
