.class public abstract Lׅ/sd;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Landroid/content/Context;

.field public final B:Lׅ/h31;

.field public C:Lׅ/z22;

.field public H:Lׅ/tj1;

.field public final K:Lׅ/mg1;

.field public O:I

.field public final P:Lׅ/md;

.field public final X:Lׅ/j;

.field public a:Z

.field public final c:Lׅ/w21;

.field public o:J

.field public final p:Lׅ/c81;

.field public x:I

.field public y:Z

.field public О:Lׅ/em0;

.field public Р:Lׅ/j01;

.field public С:Lׅ/em0;

.field public о:Landroid/net/Uri;

.field public final р:Lׅ/rj0;

.field public final с:Z


# direct methods
.method public constructor <init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-interface {p1}, Lׅ/h31;->getContext()Landroid/content/Context;

    move-result-object v0

    iput-object v0, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 3
    iget-object v0, p2, Lׅ/tj1;->В:Lׅ/ci1;

    invoke-interface {v0}, Lׅ/lf1;->d()Lׅ/mg1;

    move-result-object v0

    iput-object v0, p0, Lׅ/sd;->K:Lׅ/mg1;

    .line 4
    iput-object p2, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 5
    iput-object p1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 6
    iput-object p3, p0, Lׅ/sd;->c:Lׅ/w21;

    const/4 p2, 0x0

    .line 7
    iput-boolean p2, p0, Lׅ/sd;->с:Z

    const/4 p2, 0x1

    .line 8
    iput-boolean p2, p0, Lׅ/sd;->y:Z

    .line 9
    invoke-virtual {p0}, Lׅ/sd;->E()I

    move-result p2

    iput p2, p0, Lׅ/sd;->O:I

    .line 10
    new-instance p2, Lׅ/j;

    invoke-interface {p1}, Lׅ/h31;->k()Lׅ/i;

    move-result-object p3

    invoke-direct {p2, p3}, Lׅ/j;-><init>(Lׅ/i;)V

    iput-object p2, p0, Lׅ/sd;->X:Lׅ/j;

    .line 11
    invoke-virtual {p0}, Lׅ/sd;->у()V

    .line 12
    invoke-interface {p1}, Lׅ/h31;->z0()Ljava/lang/Object;

    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lׅ/sd;->P(Ljava/lang/Object;)Lׅ/md;

    move-result-object p2

    iput-object p2, p0, Lׅ/sd;->P:Lׅ/md;

    const/4 p2, 0x0

    .line 14
    invoke-virtual {p0, p1, p2}, Lׅ/sd;->H(Ljava/lang/Object;Lׅ/rj0;)Lׅ/rj0;

    move-result-object p2

    iput-object p2, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 15
    invoke-virtual {p0, p1}, Lׅ/sd;->р(Ljava/lang/Object;)Lׅ/c81;

    move-result-object p1

    iput-object p1, p0, Lׅ/sd;->p:Lׅ/c81;

    return-void
.end method

.method public constructor <init>(Lׅ/pd;IZ)V
    .locals 2

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    iget-object v0, p1, Lׅ/sd;->A:Landroid/content/Context;

    iput-object v0, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 18
    iget-object v0, p1, Lׅ/sd;->K:Lׅ/mg1;

    iput-object v0, p0, Lׅ/sd;->K:Lׅ/mg1;

    .line 19
    iget-object v0, p1, Lׅ/sd;->H:Lׅ/tj1;

    iput-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 20
    iget-object v0, p1, Lׅ/sd;->B:Lׅ/h31;

    iput-object v0, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 21
    iget-object v1, p1, Lׅ/sd;->c:Lׅ/w21;

    iput-object v1, p0, Lׅ/sd;->c:Lׅ/w21;

    .line 22
    iget v1, p1, Lׅ/sd;->x:I

    iput v1, p0, Lׅ/sd;->x:I

    .line 23
    invoke-virtual {p0, p2}, Lׅ/sd;->w0(I)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 24
    iput p2, p0, Lׅ/sd;->O:I

    goto :goto_0

    .line 25
    :cond_0
    iget p2, p1, Lׅ/sd;->O:I

    iput p2, p0, Lׅ/sd;->O:I

    .line 26
    :goto_0
    iget-object p2, p1, Lׅ/sd;->X:Lׅ/j;

    iput-object p2, p0, Lׅ/sd;->X:Lׅ/j;

    .line 27
    iget-object p2, p1, Lׅ/sd;->P:Lׅ/md;

    iput-object p2, p0, Lׅ/sd;->P:Lׅ/md;

    .line 28
    iget v1, p2, Lׅ/md;->o:I

    add-int/lit8 v1, v1, 0x1

    .line 29
    iput v1, p2, Lׅ/md;->o:I

    .line 30
    iget-boolean p2, p1, Lׅ/sd;->y:Z

    iput-boolean p2, p0, Lׅ/sd;->y:Z

    .line 31
    iget-object p2, p1, Lׅ/sd;->О:Lׅ/em0;

    if-eqz p2, :cond_1

    .line 32
    iget v1, p2, Lׅ/em0;->A:I

    if-lez v1, :cond_1

    add-int/lit8 v1, v1, 0x1

    .line 33
    iput v1, p2, Lׅ/em0;->A:I

    .line 34
    :cond_1
    iput-object p2, p0, Lׅ/sd;->О:Lׅ/em0;

    .line 35
    iget-object p2, p1, Lׅ/sd;->С:Lׅ/em0;

    if-eqz p2, :cond_2

    .line 36
    iget v1, p2, Lׅ/em0;->A:I

    if-lez v1, :cond_2

    add-int/lit8 v1, v1, 0x1

    .line 37
    iput v1, p2, Lׅ/em0;->A:I

    .line 38
    :cond_2
    iput-object p2, p0, Lׅ/sd;->С:Lׅ/em0;

    .line 39
    iget-object p2, p1, Lׅ/sd;->о:Landroid/net/Uri;

    iput-object p2, p0, Lׅ/sd;->о:Landroid/net/Uri;

    .line 40
    iput-boolean p3, p0, Lׅ/sd;->с:Z

    .line 41
    iget-wide p2, p1, Lׅ/sd;->o:J

    iput-wide p2, p0, Lׅ/sd;->o:J

    .line 42
    iget-object p2, p1, Lׅ/sd;->C:Lׅ/z22;

    iput-object p2, p0, Lׅ/sd;->C:Lׅ/z22;

    .line 43
    invoke-virtual {p0, p1}, Lׅ/sd;->К(Lׅ/pd;)V

    .line 44
    invoke-interface {v0}, Lׅ/h31;->z0()Ljava/lang/Object;

    move-result-object p2

    .line 45
    iget-object p1, p1, Lׅ/sd;->р:Lׅ/rj0;

    invoke-virtual {p0, p2, p1}, Lׅ/sd;->H(Ljava/lang/Object;Lׅ/rj0;)Lׅ/rj0;

    move-result-object p1

    iput-object p1, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 46
    invoke-virtual {p0, p2}, Lׅ/sd;->р(Ljava/lang/Object;)Lׅ/c81;

    move-result-object p1

    iput-object p1, p0, Lׅ/sd;->p:Lׅ/c81;

    return-void
.end method

.method public static h(Lׅ/tj1;[JZ)Lcom/auris/audioplayer/rest/library/UriAndIds;
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/tf1;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    array-length v1, p1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    iget-object p0, p0, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 11
    .line 12
    invoke-interface {v0, p2, p0}, Lׅ/ci1;->l0(ZLandroid/net/Uri;)Landroid/net/Uri;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    new-instance v6, Landroid/os/Bundle;

    .line 17
    .line 18
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string p0, "num_cats"

    .line 22
    .line 23
    invoke-virtual {v6, p0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    new-instance v2, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    const/16 v7, 0x10

    .line 30
    .line 31
    move-object v4, p1

    .line 32
    invoke-direct/range {v2 .. v7}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 33
    .line 34
    .line 35
    return-object v2
.end method

.method public static o(Landroid/content/res/Resources;Lׅ/tj1;Lcom/auris/audioplayer/rest/library/UriAndIds;Z)V
    .locals 4

    .line 1
    sget-object v0, Lׅ/rx1;->х:[I

    .line 2
    .line 3
    iget-object v1, p1, Lׅ/tj1;->В:Lׅ/ci1;

    .line 4
    .line 5
    invoke-interface {v1, v0, p2, p3}, Lׅ/ci1;->E([ILcom/auris/audioplayer/rest/library/UriAndIds;Z)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p2, Lcom/auris/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aget v2, v0, v2

    .line 12
    .line 13
    iget-object p2, p2, Lcom/auris/audioplayer/rest/library/UriAndIds;->A:[J

    .line 14
    .line 15
    array-length v3, p2

    .line 16
    invoke-virtual {p0, v2, v3}, Landroid/content/res/Resources;->getQuantityString(II)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const-string v3, "dialog_title"

    .line 21
    .line 22
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    aget v0, v0, v2

    .line 27
    .line 28
    array-length p2, p2

    .line 29
    invoke-virtual {p0, v0, p2}, Landroid/content/res/Resources;->getQuantityString(II)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    const-string v0, "dialog_message"

    .line 34
    .line 35
    invoke-virtual {v1, v0, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p1, Lׅ/tj1;->В:Lׅ/ci1;

    .line 39
    .line 40
    instance-of p1, p1, Lׅ/bi1;

    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    sget-object p1, Lׅ/b40;->Y:Lׅ/xu1;

    .line 45
    .line 46
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 47
    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    if-nez p3, :cond_0

    .line 51
    .line 52
    const p1, 0x7f080198

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    const-string p1, "dialog_neutral_button"

    .line 60
    .line 61
    invoke-virtual {v1, p1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_0
    const-string p0, "force_files_deletion"

    .line 66
    .line 67
    invoke-virtual {v1, p0, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 68
    .line 69
    .line 70
    :cond_1
    return-void
.end method


# virtual methods
.method public abstract D()I
.end method

.method public abstract E()I
.end method

.method public abstract F()I
.end method

.method public G()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract H(Ljava/lang/Object;Lׅ/rj0;)Lׅ/rj0;
.end method

.method public final I(I)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/sd;->x:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 7
    .line 8
    invoke-interface {v0}, Lׅ/h31;->z0()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v2, p0, Lׅ/sd;->P:Lׅ/md;

    .line 13
    .line 14
    iget-object v2, v2, Lׅ/md;->O:Lׅ/ld;

    .line 15
    .line 16
    invoke-virtual {p0, v0, v2}, Lׅ/sd;->J(Ljava/lang/Object;Lׅ/ld;)V

    .line 17
    .line 18
    .line 19
    iput v1, p0, Lׅ/sd;->x:I

    .line 20
    .line 21
    :cond_0
    iget v0, p0, Lׅ/sd;->x:I

    .line 22
    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    iget-boolean v1, p0, Lׅ/sd;->y:Z

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    :cond_1
    const/4 v1, -0x1

    .line 30
    if-ne v0, v1, :cond_3

    .line 31
    .line 32
    :cond_2
    return-void

    .line 33
    :cond_3
    const/4 v0, 0x0

    .line 34
    iput-boolean v0, p0, Lׅ/sd;->y:Z

    .line 35
    .line 36
    invoke-virtual {p0}, Lׅ/sd;->h0()V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lׅ/sd;->Р:Lׅ/j01;

    .line 40
    .line 41
    const/4 v1, 0x2

    .line 42
    iput v1, p0, Lׅ/sd;->x:I

    .line 43
    .line 44
    const-wide/16 v1, 0x0

    .line 45
    .line 46
    iput-wide v1, p0, Lׅ/sd;->o:J

    .line 47
    .line 48
    if-nez v0, :cond_4

    .line 49
    .line 50
    iget-object v0, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const-string v1, "__Executors"

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const-string v2, "null cannot be cast to non-null type com.auris.async.Executors"

    .line 63
    .line 64
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    check-cast v1, Lׅ/p20;

    .line 68
    .line 69
    const-string v2, "__DataAPI"

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-string v2, "null cannot be cast to non-null type com.auris.audioplayer.data.api.DataAPI"

    .line 76
    .line 77
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    check-cast v0, Lׅ/fs;

    .line 81
    .line 82
    invoke-virtual {p0, v0, v1}, Lׅ/sd;->Р(Lׅ/fs;Lׅ/p20;)Lׅ/t8;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iput-object v0, p0, Lׅ/sd;->Р:Lׅ/j01;

    .line 87
    .line 88
    :cond_4
    iget-object v1, p0, Lׅ/sd;->X:Lׅ/j;

    .line 89
    .line 90
    invoke-virtual {v1}, Lׅ/j;->В()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0, p1}, Lׅ/sd;->i0(Lׅ/j01;I)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public J(Ljava/lang/Object;Lׅ/ld;)V
    .locals 0

    .line 1
    return-void
.end method

.method public K(Lׅ/sd;)Z
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 8
    .line 9
    invoke-virtual {p1}, Lׅ/sd;->a()Lׅ/ci1;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {v0, p1}, Lׅ/lf1;->g0(Lׅ/ci1;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public N(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/sd;->S(I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final O()V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/h31;->b()Lcom/auris/widget/StateBus;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const v2, 0x7f0d00a9

    .line 8
    .line 9
    .line 10
    invoke-interface {v1, v2}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x3

    .line 15
    if-eq v1, v2, :cond_0

    .line 16
    .line 17
    const/4 v2, 0x4

    .line 18
    if-eq v1, v2, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-interface {v0}, Lׅ/h31;->с()Lcom/auris/widget/MsgBus;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const/4 v7, 0x0

    .line 26
    const/4 v8, 0x0

    .line 27
    const v5, 0x7f0d00d8

    .line 28
    .line 29
    .line 30
    const/4 v6, 0x2

    .line 31
    move-object v4, p0

    .line 32
    invoke-interface/range {v3 .. v8}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public abstract P(Ljava/lang/Object;)Lׅ/md;
.end method

.method public final Q()Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/sd;->x:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method

.method public abstract R()Z
.end method

.method public S(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public T(Lׅ/tj1;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/sd;->Q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lׅ/sd;->x:I

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 13
    .line 14
    iget-object v0, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 15
    .line 16
    iget-object v1, p1, Lׅ/tj1;->В:Lׅ/ci1;

    .line 17
    .line 18
    invoke-interface {v0, v1}, Lׅ/ci1;->q(Lׅ/ci1;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object p1, p1, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 25
    .line 26
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 27
    .line 28
    iget-object v0, v0, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    const/4 p1, 0x1

    .line 45
    return p1

    .line 46
    :cond_1
    const/4 p1, 0x0

    .line 47
    return p1
.end method

.method public U()V
    .locals 0

    .line 1
    return-void
.end method

.method public V(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 4
    .line 5
    instance-of v0, v0, Lׅ/he;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p1, Lׅ/b40;->Z1:Lׅ/av1;

    .line 10
    .line 11
    iget p1, p1, Lׅ/qg0;->А:I

    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x4

    .line 17
    :cond_0
    return p1
.end method

.method public W(Lׅ/lf1;ILandroid/net/Uri;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0}, Lׅ/sd;->a()Lׅ/ci1;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1, p2}, Lkotlin/jvm/internal/ClassReference;->isInstance(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    if-eqz p3, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 22
    .line 23
    iget-object p1, p1, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-static {p1, p2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    :cond_0
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_1
    const/4 p1, 0x0

    .line 42
    return p1
.end method

.method public Y()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/sd;->a:Z

    .line 3
    .line 4
    iget-boolean v0, p0, Lׅ/sd;->с:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lׅ/sd;->v0()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public Z()V
    .locals 0

    .line 1
    return-void
.end method

.method public final a()Lׅ/ci1;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 4
    .line 5
    const-string v1, "null cannot be cast to non-null type E of com.auris.audioplayer.list.BasePage"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public a0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/sd;->a:Z

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/sd;->X:Lׅ/j;

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/j;->В()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/sd;->U()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public b()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/em0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/em0;->B()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-lez v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    return v1
.end method

.method public b0()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/sd;->x:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    iput v0, p0, Lׅ/sd;->x:I

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/sd;->c:Lׅ/w21;

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lׅ/w21;->Z(Lׅ/sd;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public abstract c()I
.end method

.method public abstract d()I
.end method

.method public d0(Lׅ/x61;Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract e()I
.end method

.method public e0(Lׅ/em0;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public abstract f(I)Landroid/net/Uri;
.end method

.method public f0(Lׅ/sd;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public g(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2
    .line 3
    invoke-static {v0, p2, p1}, Lׅ/sd;->h(Lׅ/tj1;[JZ)Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez p1, :cond_2

    .line 8
    .line 9
    array-length p1, p2

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 14
    .line 15
    invoke-interface {p1}, Lׅ/h31;->Х()Lcom/auris/widget/list/PowerList;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object p1, p1, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 20
    .line 21
    invoke-virtual {p1}, Lׅ/jp1;->x()[I

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Lׅ/sd;->u([I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-nez p2, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object p2, v0, Lcom/auris/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 39
    .line 40
    const-string v1, "title"

    .line 41
    .line 42
    invoke-virtual {p2, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    :goto_0
    return-object v0
.end method

.method public g0(I)V
    .locals 6

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/sd;->V(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/sd;->z(I)Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object v5

    .line 11
    invoke-virtual {p0}, Lׅ/sd;->O()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 15
    .line 16
    invoke-interface {v0}, Lׅ/h31;->с()Lcom/auris/widget/MsgBus;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    const v2, 0x7f0d00ca

    .line 23
    .line 24
    .line 25
    move-object v1, p0

    .line 26
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lׅ/sd;->r0(I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public h0()V
    .locals 0

    .line 1
    return-void
.end method

.method public i()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 4
    .line 5
    invoke-interface {v0}, Lׅ/lf1;->F0()I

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
    return-object v0
.end method

.method public i0(Lׅ/j01;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lׅ/sd;->Н(I)Lׅ/em0;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1}, Lׅ/j01;->В()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public abstract j()I
.end method

.method public j0()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/sd;->x:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lׅ/sd;->a:Z

    .line 9
    .line 10
    iput v1, p0, Lׅ/sd;->x:I

    .line 11
    .line 12
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    iput-wide v2, p0, Lׅ/sd;->o:J

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/sd;->Р:Lׅ/j01;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lׅ/j01;->В()V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, Lׅ/sd;->X:Lׅ/j;

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/j;->В()V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 29
    .line 30
    iget v2, v0, Lׅ/md;->o:I

    .line 31
    .line 32
    add-int/2addr v2, v1

    .line 33
    iput v2, v0, Lׅ/md;->o:I

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    if-nez v2, :cond_3

    .line 37
    .line 38
    iget v2, v0, Lׅ/f71;->A:I

    .line 39
    .line 40
    if-gtz v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Lׅ/md;->d()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    iput-boolean v1, v0, Lׅ/md;->о:Z

    .line 47
    .line 48
    :cond_3
    :goto_0
    iput-boolean v1, p0, Lׅ/sd;->y:Z

    .line 49
    .line 50
    invoke-virtual {p0}, Lׅ/sd;->k0()V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public abstract k(I)I
.end method

.method public final k0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->С:Lׅ/em0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lׅ/sd;->С:Lׅ/em0;

    .line 5
    .line 6
    iget-object v1, p0, Lׅ/sd;->О:Lׅ/em0;

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/em0;->A()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public l()J
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 6
    .line 7
    invoke-interface {v1, v0}, Lׅ/ci1;->х(Landroid/net/Uri;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public l0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/sd;->y:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/sd;->q()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-virtual {p0, v0}, Lׅ/sd;->I(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public m()Landroid/net/Uri;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->о:Landroid/net/Uri;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 10
    .line 11
    invoke-interface {v1, v0}, Lׅ/lf1;->O(Landroid/net/Uri;)Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lׅ/sd;->о:Landroid/net/Uri;

    .line 16
    .line 17
    :cond_0
    return-object v0
.end method

.method public m0(ILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/sd;->l0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public n([I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public abstract n0(JILׅ/sd;Z)I
.end method

.method public abstract o0()V
.end method

.method public abstract p(IZ)Lׅ/sd;
.end method

.method public abstract p0()V
.end method

.method public q()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/rj0;->B:Lׅ/u9;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/u9;->B()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public q0(Lׅ/tj1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lׅ/sd;->о:Landroid/net/Uri;

    .line 5
    .line 6
    return-void
.end method

.method public abstract r(I)I
.end method

.method public r0(I)V
    .locals 7

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 4
    .line 5
    invoke-interface {v0}, Lׅ/h31;->o()Lcom/auris/widget/MsgBus;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x0

    .line 11
    const v3, 0x7f0d054f

    .line 12
    .line 13
    .line 14
    move-object v2, p0

    .line 15
    move v4, p1

    .line 16
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public abstract s()I
.end method

.method public s0(Lׅ/f71;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public t()I
    .locals 1

    .line 1
    instance-of v0, p0, Lׅ/d31;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0400b9

    .line 6
    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    const v0, 0x7f040092

    .line 10
    .line 11
    .line 12
    return v0
.end method

.method public t0(Lׅ/z22;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/sd;->C:Lׅ/z22;

    .line 2
    .line 3
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 8

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 6
    .line 7
    iget v2, p0, Lׅ/sd;->x:I

    .line 8
    .line 9
    iget-boolean v3, p0, Lׅ/sd;->y:Z

    .line 10
    .line 11
    iget v4, p0, Lׅ/sd;->O:I

    .line 12
    .line 13
    iget-wide v5, p0, Lׅ/sd;->o:J

    .line 14
    .line 15
    new-instance v7, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v0, " restUriMatch="

    .line 24
    .line 25
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v0, " state="

    .line 32
    .line 33
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v0, " dataLoadRequested="

    .line 40
    .line 41
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v0, " zoom="

    .line 48
    .line 49
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, " lastLoadTime="

    .line 56
    .line 57
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v7, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    return-object v0
.end method

.method public u([I)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/xc;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    array-length v1, p1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    aget v2, p1, v1

    .line 15
    .line 16
    if-ltz v2, :cond_0

    .line 17
    .line 18
    const-string v2, "null cannot be cast to non-null type com.auris.audioplayer.list.provider.BaseCursorItemsProvider<*, *>"

    .line 19
    .line 20
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast v0, Lׅ/xc;

    .line 24
    .line 25
    aget p1, p1, v1

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Lׅ/xc;->s(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :cond_0
    const/4 p1, 0x0

    .line 33
    return-object p1
.end method

.method public final v()Lׅ/l22;
    .locals 5

    .line 1
    new-instance v0, Lׅ/l22;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/sd;->p:Lׅ/c81;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 7
    .line 8
    iget-object v4, p0, Lׅ/sd;->P:Lׅ/md;

    .line 9
    .line 10
    invoke-direct {v0, v3, v4, v1, v2}, Lׅ/l22;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public abstract v0()V
.end method

.method public w()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public abstract w0(I)Z
.end method

.method public z(I)Landroid/net/Uri;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "shf"

    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, v1, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public К(Lׅ/pd;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract Н(I)Lׅ/em0;
.end method

.method public final О(Lׅ/em0;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lׅ/sd;->e0(Lׅ/em0;)Z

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
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/f71;->y()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    invoke-virtual {p1}, Lׅ/em0;->B()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {v0, v1}, Lׅ/f71;->p(I)V

    .line 21
    .line 22
    .line 23
    iput-object p1, v0, Lׅ/vh0;->р:Lׅ/em0;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Lׅ/md;->a(Lׅ/em0;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Lׅ/f71;->К()V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/em0;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    if-eq v0, p1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, Lׅ/em0;->A()V

    .line 38
    .line 39
    .line 40
    :cond_1
    iput-object p1, p0, Lׅ/sd;->О:Lׅ/em0;

    .line 41
    .line 42
    invoke-virtual {p0}, Lׅ/sd;->p0()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lׅ/sd;->o0()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lׅ/sd;->b0()V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    return-void
.end method

.method public abstract Р(Lׅ/fs;Lׅ/p20;)Lׅ/t8;
.end method

.method public С()I
    .locals 1

    .line 1
    const v0, 0x7f0d027e

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public о(Lcom/auris/audioplayer/rest/library/UriAndIds;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 8
    .line 9
    invoke-static {v0, v1, p1, p2}, Lׅ/sd;->o(Landroid/content/res/Resources;Lׅ/tj1;Lcom/auris/audioplayer/rest/library/UriAndIds;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public abstract р(Ljava/lang/Object;)Lׅ/c81;
.end method

.method public с(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p2}, Lׅ/sd;->g(Z[J)Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 3
    .line 4
    .line 5
    move-result-object p2

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p2, p1}, Lׅ/sd;->о(Lcom/auris/audioplayer/rest/library/UriAndIds;Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-object p2
.end method

.method public у()V
    .locals 0

    .line 1
    return-void
.end method
