.class public abstract Lׅ/pd;
.super Lׅ/yc;
.source "_"


# instance fields
.field public b:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Lׅ/g21;Lׅ/ii1;Lׅ/v11;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lׅ/sd;-><init>(Lׅ/g21;Lׅ/ii1;Lׅ/v11;)V

    .line 2
    instance-of p1, p0, Lׅ/e21;

    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Lׅ/sd;->P:Lׅ/md;

    check-cast p1, Lׅ/xc;

    const/4 p2, 0x2

    const/4 p3, 0x0

    invoke-virtual {p1, p2, p3}, Lׅ/xc;->D(II)V

    :cond_0
    return-void
.end method

.method public constructor <init>(Lׅ/pd;IZ)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3}, Lׅ/sd;-><init>(Lׅ/pd;IZ)V

    .line 5
    iget-object p1, p1, Lׅ/pd;->j:Landroid/net/Uri;

    iput-object p1, p0, Lׅ/pd;->j:Landroid/net/Uri;

    return-void
.end method

.method public static final y0(Lׅ/rg1;I)[Ljava/lang/String;
    .locals 4

    .line 1
    add-int/lit8 p1, p1, 0x4

    .line 2
    .line 3
    new-array v0, p1, [Ljava/lang/String;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, p1, :cond_0

    .line 8
    .line 9
    const-string v3, "NULL"

    .line 10
    .line 11
    aput-object v3, v0, v2

    .line 12
    .line 13
    add-int/lit8 v2, v2, 0x1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-interface {p0}, Lׅ/rg1;->U()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    aput-object p1, v0, v1

    .line 21
    .line 22
    invoke-interface {p0}, Lׅ/rg1;->e()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 v1, 0x1

    .line 27
    aput-object p1, v0, v1

    .line 28
    .line 29
    const/4 p1, 0x2

    .line 30
    invoke-interface {p0}, Lׅ/rg1;->B0()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    aput-object v1, v0, p1

    .line 35
    .line 36
    const/4 p1, 0x3

    .line 37
    invoke-interface {p0}, Lׅ/rg1;->l0()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    aput-object p0, v0, p1

    .line 42
    .line 43
    return-object v0
.end method


# virtual methods
.method public A0(Lׅ/nk0;Lׅ/xk;Lׅ/q62;)Lׅ/q62;
    .locals 7

    .line 1
    new-instance v0, Lׅ/q62;

    .line 2
    .line 3
    iget v1, p0, Lׅ/pd;->e:I

    .line 4
    .line 5
    iget v3, p0, Lׅ/pd;->f:I

    .line 6
    .line 7
    iget v4, p0, Lׅ/pd;->g:I

    .line 8
    .line 9
    iget v5, p1, Lׅ/nk0;->В:F

    .line 10
    .line 11
    sget-object p1, Lׅ/q20;->f0:Lׅ/pt1;

    .line 12
    .line 13
    iget p1, p1, Lׅ/zf0;->А:I

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    const/4 v6, 0x2

    .line 19
    :goto_0
    move-object v2, p2

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    const/4 v6, 0x0

    .line 23
    goto :goto_0

    .line 24
    :goto_1
    invoke-direct/range {v0 .. v6}, Lׅ/q62;-><init>(ILׅ/xk;IIFI)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method

.method public B0(Lׅ/nk0;)Lׅ/z12;
    .locals 3

    .line 1
    new-instance p1, Lׅ/z12;

    .line 2
    .line 3
    new-instance v0, Lׅ/k90;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 6
    .line 7
    invoke-interface {v1}, Lׅ/g21;->х()Lׅ/qo;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v0, v1, v2}, Lׅ/k90;-><init>(Lׅ/qo;Z)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p1, v0}, Lׅ/z12;-><init>(Lׅ/fc;)V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method public C0([Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    const-string v0, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibrarySortable"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast p1, Lׅ/gg1;

    .line 11
    .line 12
    invoke-interface {p1}, Lׅ/gg1;->b()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    return p1

    .line 20
    :cond_0
    const/4 p1, -0x1

    .line 21
    return p1
.end method

.method public final D()I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lׅ/pd;->J0()Lׅ/lg1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lׅ/kx1;->х:[I

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lׅ/lg1;->u([I)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Lׅ/lg1;->p0()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/high16 v2, -0x80000000

    .line 15
    .line 16
    if-eq v0, v2, :cond_0

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    aget v2, v1, v2

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    aget v1, v1, v3

    .line 23
    .line 24
    invoke-static {v0, v2, v1}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    :cond_0
    return v0
.end method

.method public final D0(Lׅ/nk0;)I
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lׅ/pd;->E0(Lׅ/nk0;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p1, Lׅ/nk0;->u:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    invoke-virtual {p0}, Lׅ/sd;->d()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const v2, 0x7f0d0140

    .line 13
    .line 14
    .line 15
    if-ne v1, v2, :cond_1

    .line 16
    .line 17
    iget v1, p0, Lׅ/pd;->h:I

    .line 18
    .line 19
    const v2, 0x7f0d0289

    .line 20
    .line 21
    .line 22
    if-eq v1, v2, :cond_0

    .line 23
    .line 24
    const v2, 0x7f0d027d

    .line 25
    .line 26
    .line 27
    if-ne v1, v2, :cond_1

    .line 28
    .line 29
    :cond_0
    iget p1, p1, Lׅ/nk0;->w:I

    .line 30
    .line 31
    add-int/2addr v0, p1

    .line 32
    :cond_1
    return v0
.end method

.method public final E()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/pd;->J0()Lׅ/lg1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lׅ/lg1;->C()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public abstract E0(Lׅ/nk0;)I
.end method

.method public G0(Lׅ/nk0;)I
    .locals 0

    .line 1
    iget p1, p1, Lׅ/nk0;->f0:I

    .line 2
    .line 3
    return p1
.end method

.method public final H(Ljava/lang/Object;Lׅ/aj0;)Lׅ/aj0;
    .locals 5

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    check-cast p2, Lׅ/q62;

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Lׅ/pd;->N0(Lׅ/nk0;Lׅ/kl0;)V

    .line 8
    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    iget-object v0, p2, Lׅ/k0;->O:Lׅ/xk;

    .line 13
    .line 14
    iget-object v1, p2, Lׅ/n62;->J:Lׅ/rh;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/pd;->z0(Lׅ/nk0;)Lׅ/xk;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0, p1}, Lׅ/pd;->x0(Lׅ/nk0;)Lׅ/rh;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    :goto_0
    invoke-virtual {p0, p1, v0, p2}, Lׅ/pd;->A0(Lׅ/nk0;Lׅ/xk;Lׅ/q62;)Lׅ/q62;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iget v3, p0, Lׅ/pd;->b:I

    .line 30
    .line 31
    iput v3, v2, Lׅ/k0;->с:I

    .line 32
    .line 33
    iget v3, p0, Lׅ/pd;->d:I

    .line 34
    .line 35
    iput v3, v2, Lׅ/q62;->L:I

    .line 36
    .line 37
    invoke-virtual {p0, v2}, Lׅ/pd;->Q0(Lׅ/q62;)V

    .line 38
    .line 39
    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    iget-object v3, v2, Lׅ/n62;->J:Lׅ/rh;

    .line 43
    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    invoke-virtual {v2}, Lׅ/n62;->e0()V

    .line 47
    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    iput v4, v3, Lׅ/rh;->y:I

    .line 51
    .line 52
    :cond_1
    iput-object v1, v2, Lׅ/n62;->J:Lׅ/rh;

    .line 53
    .line 54
    iget-object v3, v2, Lׅ/k0;->a:Lׅ/bx;

    .line 55
    .line 56
    iget-object v1, v1, Lׅ/rh;->x:[Lׅ/s51;

    .line 57
    .line 58
    array-length v4, v1

    .line 59
    invoke-virtual {v3, v4, v1}, Lׅ/bx;->А(I[Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    if-eqz p2, :cond_4

    .line 63
    .line 64
    instance-of p2, v0, Lׅ/xk;

    .line 65
    .line 66
    if-eqz p2, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0, p1}, Lׅ/pd;->D0(Lׅ/nk0;)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    iget p2, v0, Lׅ/xk;->y:I

    .line 73
    .line 74
    if-eq p1, p2, :cond_3

    .line 75
    .line 76
    iput-object v2, v0, Lׅ/xk;->о:Lׅ/q62;

    .line 77
    .line 78
    iput p1, v0, Lׅ/xk;->y:I

    .line 79
    .line 80
    return-object v2

    .line 81
    :cond_3
    const/4 p1, 0x1

    .line 82
    iput-boolean p1, v0, Lׅ/xk;->x:Z

    .line 83
    .line 84
    :cond_4
    return-object v2
.end method

.method public H0()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    invoke-interface {v0}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lׅ/ae1;->E0()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    const-string v0, ""

    .line 23
    .line 24
    return-object v0
.end method

.method public bridge synthetic I(Ljava/lang/Object;Lׅ/ld;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    check-cast p2, Lׅ/tc;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lׅ/pd;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public I0()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    invoke-interface {v0}, Lׅ/ae1;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 16
    .line 17
    iget-object v2, v2, Lׅ/ii1;->В:Lׅ/rg1;

    .line 18
    .line 19
    instance-of v2, v2, Lׅ/ig1;

    .line 20
    .line 21
    if-nez v2, :cond_2

    .line 22
    .line 23
    iget-object v2, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    iget-object v3, v2, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v3, 0x0

    .line 31
    :goto_0
    if-eqz v3, :cond_2

    .line 32
    .line 33
    iget-object v2, v2, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 34
    .line 35
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    const v4, 0x7f0803b6

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const/4 v4, 0x2

    .line 60
    new-array v4, v4, [Ljava/lang/Object;

    .line 61
    .line 62
    const/4 v5, 0x0

    .line 63
    aput-object v0, v4, v5

    .line 64
    .line 65
    aput-object v2, v4, v3

    .line 66
    .line 67
    invoke-static {v1, v4}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    :cond_2
    :goto_1
    return-object v0
.end method

.method public J0()Lׅ/lg1;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibraryZoomable"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lׅ/lg1;

    .line 11
    .line 12
    return-object v0
.end method

.method public K0(Lׅ/ii1;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/net/Uri;->getEncodedQuery()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-string v1, "from_search"

    .line 10
    .line 11
    invoke-static {v1, v0}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    :goto_0
    iput-object p1, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 30
    .line 31
    return-void
.end method

.method public L0(Lׅ/nk0;Lׅ/tc;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    invoke-interface {v0}, Lׅ/rg1;->Р()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p2, Lׅ/tc;->y:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/sd;->d()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p2, Lׅ/ld;->В:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lׅ/sd;->b()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput v0, p2, Lׅ/tc;->у:I

    .line 22
    .line 23
    iget p1, p1, Lׅ/nk0;->U:F

    .line 24
    .line 25
    iput p1, p2, Lׅ/ld;->х:F

    .line 26
    .line 27
    invoke-virtual {p0}, Lׅ/sd;->С()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iput p1, p2, Lׅ/ld;->B:I

    .line 32
    .line 33
    invoke-virtual {p0}, Lׅ/pd;->H0()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p2, Lׅ/ld;->x:Ljava/lang/String;

    .line 38
    .line 39
    return-void
.end method

.method public final M0(Lׅ/kl0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/g21;->A0()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/nk0;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Lׅ/pd;->N0(Lׅ/nk0;Lׅ/kl0;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 13
    .line 14
    check-cast p1, Lׅ/q62;

    .line 15
    .line 16
    iget v0, p0, Lׅ/pd;->b:I

    .line 17
    .line 18
    iput v0, p1, Lׅ/k0;->с:I

    .line 19
    .line 20
    iget v0, p0, Lׅ/pd;->d:I

    .line 21
    .line 22
    iput v0, p1, Lׅ/q62;->L:I

    .line 23
    .line 24
    iget v0, p0, Lׅ/pd;->f:I

    .line 25
    .line 26
    iput v0, p1, Lׅ/n62;->s:I

    .line 27
    .line 28
    iget v1, p0, Lׅ/pd;->e:I

    .line 29
    .line 30
    iput v1, p1, Lׅ/k0;->p:I

    .line 31
    .line 32
    iget v1, p0, Lׅ/pd;->g:I

    .line 33
    .line 34
    iput v1, p1, Lׅ/n62;->t:I

    .line 35
    .line 36
    add-int/2addr v0, v1

    .line 37
    iput v0, p1, Lׅ/k0;->О:I

    .line 38
    .line 39
    iget-object v0, p1, Lׅ/k0;->O:Lׅ/xk;

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    iget v1, p0, Lׅ/pd;->h:I

    .line 44
    .line 45
    iput v1, v0, Lׅ/xk;->P:I

    .line 46
    .line 47
    :cond_0
    iget-object p1, p1, Lׅ/n62;->J:Lׅ/rh;

    .line 48
    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    iget v0, p0, Lׅ/pd;->i:I

    .line 52
    .line 53
    iput v0, p1, Lׅ/rh;->B:I

    .line 54
    .line 55
    :cond_1
    return-void
.end method

.method public N0(Lׅ/nk0;Lׅ/kl0;)V
    .locals 6

    .line 1
    iget v3, p0, Lׅ/sd;->O:I

    .line 2
    .line 3
    const v0, 0x7f0d0289

    .line 4
    .line 5
    .line 6
    iput v0, p0, Lׅ/pd;->h:I

    .line 7
    .line 8
    const v0, 0x7f0d04f4

    .line 9
    .line 10
    .line 11
    iput v0, p0, Lׅ/pd;->i:I

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget v1, v1, Landroid/content/res/Configuration;->orientation:I

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x2

    .line 28
    if-ne v1, v5, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget v1, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 39
    .line 40
    int-to-float v1, v1

    .line 41
    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 42
    .line 43
    int-to-float v0, v0

    .line 44
    div-float/2addr v1, v0

    .line 45
    const v0, 0x3fe66666    # 1.8f

    .line 46
    .line 47
    .line 48
    cmpl-float v0, v1, v0

    .line 49
    .line 50
    if-ltz v0, :cond_0

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 v5, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 v5, 0x0

    .line 56
    :goto_0
    invoke-virtual {p0}, Lׅ/pd;->J0()Lׅ/lg1;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    instance-of v1, v0, Lׅ/kg1;

    .line 61
    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    check-cast v0, Lׅ/kg1;

    .line 65
    .line 66
    check-cast v0, Lׅ/ie;

    .line 67
    .line 68
    sget-object v1, Lׅ/a20;->j:Lׅ/ci0;

    .line 69
    .line 70
    iget v1, v1, Lׅ/zf0;->А:I

    .line 71
    .line 72
    invoke-virtual {v0}, Lׅ/ie;->C()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    shl-int v0, v2, v0

    .line 77
    .line 78
    and-int/2addr v0, v1

    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    move v4, v5

    .line 82
    const/4 v5, 0x1

    .line 83
    :goto_1
    move-object v0, p0

    .line 84
    move-object v1, p1

    .line 85
    move-object v2, p2

    .line 86
    goto :goto_2

    .line 87
    :cond_2
    move v4, v5

    .line 88
    const/4 v5, 0x0

    .line 89
    goto :goto_1

    .line 90
    :goto_2
    invoke-virtual/range {v0 .. v5}, Lׅ/pd;->O0(Lׅ/nk0;Lׅ/kl0;IIZ)V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public O0(Lׅ/nk0;Lׅ/kl0;IIZ)V
    .locals 8

    .line 1
    const p2, 0x7f0d0293

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d013a

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    const/4 v2, -0x1

    .line 9
    const v3, 0x7f0d0296

    .line 10
    .line 11
    .line 12
    const v4, 0x7f0d04a8

    .line 13
    .line 14
    .line 15
    const v5, 0x7f0d069f

    .line 16
    .line 17
    .line 18
    const/4 v6, 0x1

    .line 19
    const/4 v7, 0x0

    .line 20
    packed-switch p3, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    if-eqz p5, :cond_0

    .line 24
    .line 25
    const p2, 0x7f0d04a8

    .line 26
    .line 27
    .line 28
    :cond_0
    iput p2, p0, Lׅ/pd;->b:I

    .line 29
    .line 30
    iput v4, p0, Lׅ/pd;->d:I

    .line 31
    .line 32
    iput v6, p0, Lׅ/pd;->e:I

    .line 33
    .line 34
    iget p1, p1, Lׅ/nk0;->k:I

    .line 35
    .line 36
    iput p1, p0, Lׅ/pd;->f:I

    .line 37
    .line 38
    iput v7, p0, Lׅ/pd;->g:I

    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_0
    const p2, 0x7f0d0298

    .line 42
    .line 43
    .line 44
    if-eqz p5, :cond_1

    .line 45
    .line 46
    const p3, 0x7f0d0298

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const p3, 0x7f0d0297

    .line 51
    .line 52
    .line 53
    :goto_0
    iput p3, p0, Lׅ/pd;->b:I

    .line 54
    .line 55
    iput p2, p0, Lׅ/pd;->d:I

    .line 56
    .line 57
    add-int/2addr p4, v1

    .line 58
    iput p4, p0, Lׅ/pd;->e:I

    .line 59
    .line 60
    iput v2, p0, Lׅ/pd;->f:I

    .line 61
    .line 62
    if-eqz p5, :cond_2

    .line 63
    .line 64
    iget p1, p1, Lׅ/nk0;->c0:I

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    iget p1, p1, Lׅ/nk0;->e0:I

    .line 68
    .line 69
    :goto_1
    iput p1, p0, Lׅ/pd;->g:I

    .line 70
    .line 71
    return-void

    .line 72
    :pswitch_1
    const p2, 0x7f0d0292

    .line 73
    .line 74
    .line 75
    if-eqz p5, :cond_3

    .line 76
    .line 77
    const p3, 0x7f0d0292

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    const p3, 0x7f0d013b

    .line 82
    .line 83
    .line 84
    :goto_2
    iput p3, p0, Lׅ/pd;->b:I

    .line 85
    .line 86
    iput p2, p0, Lׅ/pd;->d:I

    .line 87
    .line 88
    iput v6, p0, Lׅ/pd;->e:I

    .line 89
    .line 90
    iget p1, p1, Lׅ/nk0;->q:I

    .line 91
    .line 92
    iput p1, p0, Lׅ/pd;->f:I

    .line 93
    .line 94
    iput v7, p0, Lׅ/pd;->g:I

    .line 95
    .line 96
    return-void

    .line 97
    :pswitch_2
    const p2, 0x7f0d0291

    .line 98
    .line 99
    .line 100
    if-eqz p5, :cond_4

    .line 101
    .line 102
    const p3, 0x7f0d0291

    .line 103
    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_4
    const/4 p3, 0x0

    .line 107
    :goto_3
    iput p3, p0, Lׅ/pd;->b:I

    .line 108
    .line 109
    iput p2, p0, Lׅ/pd;->d:I

    .line 110
    .line 111
    iput v6, p0, Lׅ/pd;->e:I

    .line 112
    .line 113
    iget p1, p1, Lׅ/nk0;->j:I

    .line 114
    .line 115
    iput p1, p0, Lׅ/pd;->f:I

    .line 116
    .line 117
    iput v7, p0, Lׅ/pd;->g:I

    .line 118
    .line 119
    return-void

    .line 120
    :pswitch_3
    if-eqz p5, :cond_5

    .line 121
    .line 122
    const v0, 0x7f0d0296

    .line 123
    .line 124
    .line 125
    :cond_5
    iput v0, p0, Lׅ/pd;->b:I

    .line 126
    .line 127
    iput v3, p0, Lׅ/pd;->d:I

    .line 128
    .line 129
    add-int/lit8 p4, p4, 0x3

    .line 130
    .line 131
    iput p4, p0, Lׅ/pd;->e:I

    .line 132
    .line 133
    iput v2, p0, Lׅ/pd;->f:I

    .line 134
    .line 135
    if-eqz p5, :cond_6

    .line 136
    .line 137
    iget p1, p1, Lׅ/nk0;->b0:I

    .line 138
    .line 139
    goto :goto_4

    .line 140
    :cond_6
    iget p1, p1, Lׅ/nk0;->d0:I

    .line 141
    .line 142
    :goto_4
    iput p1, p0, Lׅ/pd;->g:I

    .line 143
    .line 144
    return-void

    .line 145
    :pswitch_4
    if-eqz p5, :cond_7

    .line 146
    .line 147
    const v0, 0x7f0d0296

    .line 148
    .line 149
    .line 150
    :cond_7
    iput v0, p0, Lׅ/pd;->b:I

    .line 151
    .line 152
    iput v3, p0, Lׅ/pd;->d:I

    .line 153
    .line 154
    add-int/lit8 p4, p4, 0x4

    .line 155
    .line 156
    iput p4, p0, Lׅ/pd;->e:I

    .line 157
    .line 158
    iput v2, p0, Lׅ/pd;->f:I

    .line 159
    .line 160
    if-eqz p5, :cond_8

    .line 161
    .line 162
    iget p1, p1, Lׅ/nk0;->b0:I

    .line 163
    .line 164
    goto :goto_5

    .line 165
    :cond_8
    iget p1, p1, Lׅ/nk0;->d0:I

    .line 166
    .line 167
    :goto_5
    iput p1, p0, Lׅ/pd;->g:I

    .line 168
    .line 169
    return-void

    .line 170
    :pswitch_5
    if-eqz p5, :cond_9

    .line 171
    .line 172
    const p2, 0x7f0d04a8

    .line 173
    .line 174
    .line 175
    :cond_9
    iput p2, p0, Lׅ/pd;->b:I

    .line 176
    .line 177
    iput v4, p0, Lׅ/pd;->d:I

    .line 178
    .line 179
    iput v6, p0, Lׅ/pd;->e:I

    .line 180
    .line 181
    iget p1, p1, Lׅ/nk0;->k:I

    .line 182
    .line 183
    iput p1, p0, Lׅ/pd;->f:I

    .line 184
    .line 185
    iput v7, p0, Lׅ/pd;->g:I

    .line 186
    .line 187
    return-void

    .line 188
    :pswitch_6
    if-eqz p5, :cond_a

    .line 189
    .line 190
    const p2, 0x7f0d069f

    .line 191
    .line 192
    .line 193
    goto :goto_6

    .line 194
    :cond_a
    const p2, 0x7f0d069e

    .line 195
    .line 196
    .line 197
    :goto_6
    iput p2, p0, Lׅ/pd;->b:I

    .line 198
    .line 199
    iput v5, p0, Lׅ/pd;->d:I

    .line 200
    .line 201
    iput v6, p0, Lׅ/pd;->e:I

    .line 202
    .line 203
    iget p1, p1, Lׅ/nk0;->l:I

    .line 204
    .line 205
    iput p1, p0, Lׅ/pd;->f:I

    .line 206
    .line 207
    iput v7, p0, Lׅ/pd;->g:I

    .line 208
    .line 209
    return-void

    .line 210
    :pswitch_7
    iput v5, p0, Lׅ/pd;->d:I

    .line 211
    .line 212
    iput v5, p0, Lׅ/pd;->b:I

    .line 213
    .line 214
    iput v6, p0, Lׅ/pd;->e:I

    .line 215
    .line 216
    iget p1, p1, Lׅ/nk0;->m:I

    .line 217
    .line 218
    iput p1, p0, Lׅ/pd;->f:I

    .line 219
    .line 220
    iput v7, p0, Lׅ/pd;->g:I

    .line 221
    .line 222
    return-void

    .line 223
    :pswitch_8
    iput v5, p0, Lׅ/pd;->d:I

    .line 224
    .line 225
    iput v5, p0, Lׅ/pd;->b:I

    .line 226
    .line 227
    iput v6, p0, Lׅ/pd;->e:I

    .line 228
    .line 229
    iget p1, p1, Lׅ/nk0;->n:I

    .line 230
    .line 231
    iput p1, p0, Lׅ/pd;->f:I

    .line 232
    .line 233
    iput v7, p0, Lׅ/pd;->g:I

    .line 234
    .line 235
    return-void

    .line 236
    :pswitch_9
    iput v5, p0, Lׅ/pd;->d:I

    .line 237
    .line 238
    iput v5, p0, Lׅ/pd;->b:I

    .line 239
    .line 240
    iput v1, p0, Lׅ/pd;->e:I

    .line 241
    .line 242
    iget p1, p1, Lׅ/nk0;->n:I

    .line 243
    .line 244
    iput p1, p0, Lׅ/pd;->f:I

    .line 245
    .line 246
    iput v7, p0, Lׅ/pd;->g:I

    .line 247
    .line 248
    return-void

    .line 249
    :pswitch_data_0
    .packed-switch -0x4
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final Q()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public Q0(Lׅ/q62;)V
    .locals 1

    .line 1
    instance-of v0, p0, Lׅ/qt0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lׅ/qt0;

    .line 7
    .line 8
    iput-object v0, p1, Lׅ/k0;->С:Lׅ/qt0;

    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public d0(Lׅ/pt0;Lׅ/a61;)V
    .locals 2

    .line 1
    iget-object p2, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    invoke-virtual {p2}, Lׅ/m22;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    :goto_0
    iput v0, p1, Lׅ/pt0;->B:I

    .line 15
    .line 16
    sget-object v0, Lׅ/rt0;->x:Lׅ/rt0;

    .line 17
    .line 18
    iput-object v0, p1, Lׅ/pt0;->A:Lׅ/rt0;

    .line 19
    .line 20
    iget-wide v0, p2, Lׅ/m22;->В:J

    .line 21
    .line 22
    iput-wide v0, p1, Lׅ/pt0;->В:J

    .line 23
    .line 24
    iget p2, p2, Lׅ/m22;->y:I

    .line 25
    .line 26
    iput p2, p1, Lׅ/pt0;->А:I

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    const/4 p2, 0x0

    .line 30
    iput p2, p1, Lׅ/pt0;->B:I

    .line 31
    .line 32
    return-void
.end method

.method public i()I
    .locals 1

    .line 1
    const v0, 0x7f0d0052

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final j(I)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/pd;->J0()Lׅ/lg1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lׅ/lg1;->A()[I

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    array-length v2, v0

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    add-int/lit8 v2, v1, 0x1

    .line 14
    .line 15
    aget v2, v0, v2

    .line 16
    .line 17
    if-ne v2, p1, :cond_0

    .line 18
    .line 19
    add-int/lit8 v1, v1, 0x4

    .line 20
    .line 21
    array-length p1, v0

    .line 22
    if-ge v1, p1, :cond_1

    .line 23
    .line 24
    aget p1, v0, v1

    .line 25
    .line 26
    return p1

    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x3

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/high16 p1, -0x80000000

    .line 31
    .line 32
    return p1
.end method

.method public final n0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/n62;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/n62;->J:Lׅ/rh;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 10
    .line 11
    invoke-interface {v1}, Lׅ/g21;->A0()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lׅ/nk0;

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Lׅ/pd;->x0(Lׅ/nk0;)Lׅ/rh;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, v0, Lׅ/n62;->J:Lׅ/rh;

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/n62;->e0()V

    .line 26
    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    iput v3, v2, Lׅ/rh;->y:I

    .line 30
    .line 31
    :cond_0
    iput-object v1, v0, Lׅ/n62;->J:Lׅ/rh;

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    iget-object v0, v0, Lׅ/k0;->a:Lׅ/bx;

    .line 36
    .line 37
    iget-object v2, v1, Lׅ/rh;->x:[Lׅ/s51;

    .line 38
    .line 39
    array-length v3, v2

    .line 40
    invoke-virtual {v0, v3, v2}, Lׅ/bx;->А(I[Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    if-eqz v1, :cond_3

    .line 44
    .line 45
    iget-object v0, v1, Lׅ/rh;->X:Lׅ/s51;

    .line 46
    .line 47
    iget-object v1, v0, Lׅ/s51;->A:Landroid/view/View;

    .line 48
    .line 49
    if-eqz v1, :cond_3

    .line 50
    .line 51
    iget-object v2, p0, Lׅ/sd;->P:Lׅ/md;

    .line 52
    .line 53
    instance-of v3, v2, Lׅ/vc;

    .line 54
    .line 55
    if-eqz v3, :cond_2

    .line 56
    .line 57
    const-string v3, "null cannot be cast to non-null type com.maxmpz.audioplayer.list.provider.BaseCursorItemsProvider.HeaderRebindSupport"

    .line 58
    .line 59
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    check-cast v2, Lׅ/vc;

    .line 63
    .line 64
    check-cast v2, Lׅ/xc;

    .line 65
    .line 66
    iget-object v3, v2, Lׅ/eh0;->р:Lׅ/kl0;

    .line 67
    .line 68
    if-eqz v3, :cond_3

    .line 69
    .line 70
    iget-object v3, v3, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 71
    .line 72
    if-eqz v3, :cond_3

    .line 73
    .line 74
    iget v3, v0, Lׅ/s51;->В:I

    .line 75
    .line 76
    invoke-virtual {v2, v0, v1, v3}, Lׅ/xc;->С(Lׅ/s51;Landroid/view/View;I)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_2
    instance-of v0, v2, Lׅ/uc;

    .line 81
    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    const-string v0, "null cannot be cast to non-null type com.maxmpz.audioplayer.list.provider.BaseCursorItemsProvider.HeaderMetaRebindSupport"

    .line 85
    .line 86
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    check-cast v2, Lׅ/uc;

    .line 90
    .line 91
    check-cast v2, Lׅ/xc;

    .line 92
    .line 93
    invoke-virtual {v2, v1}, Lׅ/xc;->u(Landroid/view/View;)V

    .line 94
    .line 95
    .line 96
    :cond_3
    return-void
.end method

.method public o0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/k0;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/k0;->O:Lׅ/xk;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 10
    .line 11
    invoke-interface {v1}, Lׅ/g21;->A0()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lׅ/nk0;

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Lׅ/pd;->z0(Lׅ/nk0;)Lׅ/xk;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lׅ/k0;->Z(Lׅ/xk;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    if-eqz v1, :cond_3

    .line 25
    .line 26
    iget-object v0, v1, Lׅ/xk;->K:Lׅ/ct;

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    new-instance v0, Lׅ/ct;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lׅ/sd;->d()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    iput v2, v0, Lׅ/ct;->B:I

    .line 40
    .line 41
    const/4 v2, -0x1

    .line 42
    iput v2, v0, Lׅ/ct;->В:I

    .line 43
    .line 44
    iput-object v0, v1, Lׅ/xk;->K:Lׅ/ct;

    .line 45
    .line 46
    :cond_1
    iget-object v0, v1, Lׅ/xk;->p:Lׅ/s51;

    .line 47
    .line 48
    iget-object v1, v0, Lׅ/s51;->A:Landroid/view/View;

    .line 49
    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    iget-object v2, p0, Lׅ/sd;->P:Lׅ/md;

    .line 53
    .line 54
    instance-of v3, v2, Lׅ/vc;

    .line 55
    .line 56
    if-eqz v3, :cond_2

    .line 57
    .line 58
    const-string v3, "null cannot be cast to non-null type com.maxmpz.audioplayer.list.provider.BaseCursorItemsProvider.HeaderRebindSupport"

    .line 59
    .line 60
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast v2, Lׅ/vc;

    .line 64
    .line 65
    check-cast v2, Lׅ/xc;

    .line 66
    .line 67
    iget-object v3, v2, Lׅ/eh0;->р:Lׅ/kl0;

    .line 68
    .line 69
    if-eqz v3, :cond_3

    .line 70
    .line 71
    iget-object v3, v3, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 72
    .line 73
    if-eqz v3, :cond_3

    .line 74
    .line 75
    iget v3, v0, Lׅ/s51;->В:I

    .line 76
    .line 77
    invoke-virtual {v2, v0, v1, v3}, Lׅ/xc;->С(Lׅ/s51;Landroid/view/View;I)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_2
    instance-of v0, v2, Lׅ/uc;

    .line 82
    .line 83
    if-eqz v0, :cond_3

    .line 84
    .line 85
    const-string v0, "null cannot be cast to non-null type com.maxmpz.audioplayer.list.provider.BaseCursorItemsProvider.HeaderMetaRebindSupport"

    .line 86
    .line 87
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    check-cast v2, Lׅ/uc;

    .line 91
    .line 92
    check-cast v2, Lׅ/xc;

    .line 93
    .line 94
    invoke-virtual {v2, v1}, Lׅ/xc;->u(Landroid/view/View;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    return-void
.end method

.method public p0(Lׅ/ii1;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lׅ/sd;->p0(Lׅ/ii1;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lׅ/pd;->K0(Lׅ/ii1;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final q(I)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/pd;->J0()Lׅ/lg1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lׅ/lg1;->A()[I

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    array-length v1, v0

    .line 10
    add-int/lit8 v1, v1, -0x3

    .line 11
    .line 12
    :goto_0
    if-ltz v1, :cond_1

    .line 13
    .line 14
    add-int/lit8 v2, v1, 0x1

    .line 15
    .line 16
    aget v2, v0, v2

    .line 17
    .line 18
    if-ne v2, p1, :cond_0

    .line 19
    .line 20
    add-int/lit8 v1, v1, -0x2

    .line 21
    .line 22
    if-ltz v1, :cond_1

    .line 23
    .line 24
    aget p1, v0, v1

    .line 25
    .line 26
    return p1

    .line 27
    :cond_0
    add-int/lit8 v1, v1, -0x3

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/high16 p1, -0x80000000

    .line 31
    .line 32
    return p1
.end method

.method public r()I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    instance-of v1, v0, Lׅ/gg1;

    .line 6
    .line 7
    const/4 v2, 0x3

    .line 8
    const/4 v3, 0x2

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    check-cast v0, Lׅ/gg1;

    .line 12
    .line 13
    invoke-interface {v0}, Lׅ/gg1;->b()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    sget-object v0, Lׅ/p20;->k1:Lׅ/mt1;

    .line 20
    .line 21
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x3

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x1

    .line 30
    :goto_0
    iget-object v1, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 31
    .line 32
    if-ne v0, v3, :cond_3

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    iget-object v1, v1, Lׅ/kl0;->р:[I

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    const/4 v1, 0x0

    .line 40
    :goto_1
    if-nez v1, :cond_3

    .line 41
    .line 42
    return v2

    .line 43
    :cond_3
    return v0
.end method

.method public final t0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/pd;->J0()Lׅ/lg1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lׅ/sd;->O:I

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lׅ/lg1;->F(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public u0(I)Z
    .locals 3

    .line 1
    sget-object v0, Lׅ/kx1;->х:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/pd;->J0()Lׅ/lg1;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1, v0}, Lׅ/lg1;->u([I)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    aget v2, v0, v1

    .line 12
    .line 13
    if-lt p1, v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    aget v0, v0, v2

    .line 17
    .line 18
    if-gt p1, v0, :cond_0

    .line 19
    .line 20
    return v2

    .line 21
    :cond_0
    return v1
.end method

.method public final x0(Lׅ/nk0;)Lׅ/rh;
    .locals 2

    .line 1
    sget-object v0, Lׅ/q20;->e0:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lׅ/sd;->L()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    invoke-virtual {p0}, Lׅ/sd;->d()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    :goto_0
    const/4 p1, 0x0

    .line 22
    return-object p1

    .line 23
    :cond_2
    new-instance v0, Lׅ/rh;

    .line 24
    .line 25
    iget v1, p0, Lׅ/pd;->i:I

    .line 26
    .line 27
    iget p1, p1, Lׅ/nk0;->T:I

    .line 28
    .line 29
    invoke-direct {v0, v1, p1}, Lׅ/rh;-><init>(II)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public final z()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/p9;->B()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final z0(Lׅ/nk0;)Lׅ/xk;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lׅ/sd;->L()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lׅ/sd;->d()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    :goto_0
    const/4 p1, 0x0

    .line 15
    return-object p1

    .line 16
    :cond_1
    new-instance v0, Lׅ/xk;

    .line 17
    .line 18
    iget v1, p0, Lׅ/pd;->h:I

    .line 19
    .line 20
    invoke-virtual {p0}, Lׅ/sd;->o()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {p0, p1}, Lׅ/pd;->G0(Lׅ/nk0;)I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-virtual {p0, p1}, Lׅ/pd;->D0(Lׅ/nk0;)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-direct {v0, v1, v2, v3, p1}, Lׅ/xk;-><init>(IIII)V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method

.method public А()Landroid/net/Uri;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    invoke-interface {v0}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v0, v0, Lׅ/ff1;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 14
    .line 15
    iget-object v1, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 16
    .line 17
    iget-object v0, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 18
    .line 19
    invoke-interface {v1, v0}, Lׅ/ae1;->w0(Landroid/net/Uri;)Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    return-object v0
.end method

.method public В(IJ)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string p2, ""

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->fragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public bridge synthetic р(Ljava/lang/Object;)Lׅ/x61;
    .locals 0

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/pd;->B0(Lׅ/nk0;)Lׅ/z12;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public у()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lׅ/pd;->K0(Lׅ/ii1;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
