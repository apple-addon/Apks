.class public abstract Lׅ/fq;
.super Lׅ/rd;
.source "_"


# instance fields
.field public D0:I

.field public E0:Ljava/lang/String;

.field public F0:I

.field public G0:Lcom/maxmpz/widget/MsgBus;

.field public H0:Lcom/maxmpz/widget/StateBus;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/be;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 5
    .line 6
    iput-object p1, p0, Lׅ/fq;->G0:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    sget-object p1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 9
    .line 10
    iput-object p1, p0, Lׅ/fq;->H0:Lcom/maxmpz/widget/StateBus;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final E1()V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/fq;->D0:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    sget-object v1, Lׅ/q20;->J:Lׅ/ci0;

    .line 6
    .line 7
    iget v2, v1, Lׅ/zf0;->А:I

    .line 8
    .line 9
    and-int v3, v2, v0

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    or-int/2addr v0, v2

    .line 15
    invoke-virtual {v1, v0}, Lׅ/zf0;->у(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const v1, 0x7f0d015d

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const v2, 0x7f0803a4

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const v2, 0x7f0d0056

    .line 37
    .line 38
    .line 39
    const v3, 0x7f010677

    .line 40
    .line 41
    .line 42
    const/16 v4, 0xfa0

    .line 43
    .line 44
    invoke-interface {v1, v2, v3, v4, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    return-void
.end method

.method public final J1()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/be;->J1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/fq;->G0:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x7f0d0035

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lׅ/fq;->H0:Lcom/maxmpz/widget/StateBus;

    .line 22
    .line 23
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lׅ/fq;->G0:Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, Lׅ/fq;->H0:Lcom/maxmpz/widget/StateBus;

    .line 33
    .line 34
    const v1, 0x7f0d05af

    .line 35
    .line 36
    .line 37
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {p0, v0}, Lׅ/fq;->setEnabled(Z)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public O1()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/rd;->O1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/fq;->G0:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    iput-object v1, p0, Lׅ/fq;->G0:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public X1()V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/fq;->Y1()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 12
    .line 13
    iget v1, v0, Lׅ/wn1;->B:I

    .line 14
    .line 15
    if-lez v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Lׅ/wn1;->X()[J

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    array-length v1, v4

    .line 24
    if-lez v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Lׅ/rd;->T1()Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v0}, Lׅ/wn1;->Х()Z

    .line 31
    .line 32
    .line 33
    new-instance v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    const/16 v7, 0x1c

    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    invoke-direct/range {v2 .. v7}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 40
    .line 41
    .line 42
    iget v0, p0, Lׅ/fq;->F0:I

    .line 43
    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    new-instance v1, Lׅ/s71;

    .line 47
    .line 48
    new-instance v3, Lׅ/yz;

    .line 49
    .line 50
    const-wide/16 v4, 0x0

    .line 51
    .line 52
    const/4 v6, 0x7

    .line 53
    invoke-direct {v3, v6, v4, v5}, Lׅ/yz;-><init>(IJ)V

    .line 54
    .line 55
    .line 56
    iget-object v4, p0, Lׅ/fq;->E0:Ljava/lang/String;

    .line 57
    .line 58
    invoke-direct {v1, v0, v3, v4}, Lׅ/s71;-><init>(ILׅ/rv0;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iput-object v1, v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->K:Lׅ/uy1;

    .line 62
    .line 63
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const v1, 0x7f0d0037

    .line 68
    .line 69
    .line 70
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    const/4 v8, 0x0

    .line 75
    const/4 v9, 0x0

    .line 76
    const v7, 0x7f0d0065

    .line 77
    .line 78
    .line 79
    move-object v6, p0

    .line 80
    move-object v10, v2

    .line 81
    invoke-interface/range {v5 .. v10}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    :cond_1
    return-void
.end method

.method public final Y1()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    iget-boolean v1, p0, Lׅ/be;->y0:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget v1, v0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 15
    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 19
    .line 20
    iget v0, v0, Lׅ/ej0;->x:I

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    return v2

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    return v0
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 8

    .line 1
    const v0, 0x7f0d00f1

    .line 2
    .line 3
    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/fq;->H0:Lcom/maxmpz/widget/StateBus;

    .line 7
    .line 8
    const v1, 0x7f0d05af

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p0, v0}, Lׅ/fq;->setEnabled(Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const v0, 0x7f0d0176

    .line 19
    .line 20
    .line 21
    if-ne p2, v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lׅ/fq;->X1()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    const v0, 0x7f0d006c

    .line 28
    .line 29
    .line 30
    if-ne p2, v0, :cond_3

    .line 31
    .line 32
    iget-object p1, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 33
    .line 34
    invoke-virtual {p0}, Lׅ/rd;->T1()Landroid/net/Uri;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {p0}, Lׅ/fq;->Y1()Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-eqz p2, :cond_2

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 47
    .line 48
    iget p2, p1, Lׅ/wn1;->B:I

    .line 49
    .line 50
    const/4 p3, 0x1

    .line 51
    if-ne p2, p3, :cond_2

    .line 52
    .line 53
    invoke-virtual {p1}, Lׅ/wn1;->X()[J

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p1}, Lׅ/wn1;->x()[I

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-eqz p2, :cond_2

    .line 62
    .line 63
    array-length v1, p2

    .line 64
    if-lt v1, p3, :cond_2

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    aget-wide v2, p2, v1

    .line 68
    .line 69
    const-wide/16 v5, 0x0

    .line 70
    .line 71
    cmp-long v7, v2, v5

    .line 72
    .line 73
    if-lez v7, :cond_2

    .line 74
    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    array-length v2, v0

    .line 78
    if-lez v2, :cond_2

    .line 79
    .line 80
    iget-object v2, p0, Lׅ/be;->j0:Lׅ/c4;

    .line 81
    .line 82
    instance-of v3, v2, Lׅ/cd;

    .line 83
    .line 84
    if-eqz v3, :cond_2

    .line 85
    .line 86
    check-cast v2, Lׅ/cd;

    .line 87
    .line 88
    aget v0, v0, v1

    .line 89
    .line 90
    invoke-virtual {v2, v0}, Lׅ/cd;->e(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    if-eqz v3, :cond_2

    .line 95
    .line 96
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    aget-wide v1, p2, v1

    .line 101
    .line 102
    const-string v5, "name"

    .line 103
    .line 104
    invoke-static/range {v0 .. v5}, Lׅ/yn1;->о(Landroid/content/Context;JLjava/lang/String;Landroid/net/Uri;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, p3}, Lׅ/wn1;->х(Z)V

    .line 108
    .line 109
    .line 110
    :cond_2
    return-void

    .line 111
    :cond_3
    invoke-super/range {p0 .. p5}, Lׅ/rd;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method public final setEnabled(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setEnabled(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
