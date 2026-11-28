.class public final Lׅ/i51;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;
.implements Lcom/auris/widget/MsgBusSubscriber;
.implements Lׅ/qn1;


# static fields
.field public static final f:Z


# instance fields
.field public A:I

.field public final B:Landroid/view/View;

.field public final C:Lcom/auris/widget/StateBus;

.field public H:I

.field public final K:I

.field public O:Lׅ/yn1;

.field public P:D

.field public X:J

.field public a:J

.field public b:Z

.field public final c:Landroid/app/Activity;

.field public d:J

.field public e:Z

.field public final o:Lcom/auris/widget/StateBus;

.field public p:D

.field public x:I

.field public y:I

.field public final О:Landroid/view/Choreographer;

.field public Р:Z

.field public final С:Lcom/auris/widget/MsgBus;

.field public final о:Lcom/auris/widget/MsgBus;

.field public р:D

.field public final с:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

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
    sput-boolean v0, Lׅ/i51;->f:Z

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/h51;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Lׅ/i51;->X:J

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lׅ/i51;->x:I

    .line 10
    .line 11
    const/16 v0, 0xfff

    .line 12
    .line 13
    iput v0, p0, Lׅ/i51;->K:I

    .line 14
    .line 15
    const-wide v0, 0x3f947ae147ae147bL    # 0.02

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    iput-wide v0, p0, Lׅ/i51;->p:D

    .line 21
    .line 22
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lׅ/i51;->О:Landroid/view/Choreographer;

    .line 27
    .line 28
    check-cast p2, Landroid/view/View;

    .line 29
    .line 30
    iput-object p2, p0, Lׅ/i51;->B:Landroid/view/View;

    .line 31
    .line 32
    const p2, 0x7f0d0033

    .line 33
    .line 34
    .line 35
    invoke-static {p1, p2}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    iput-object p2, p0, Lׅ/i51;->o:Lcom/auris/widget/StateBus;

    .line 40
    .line 41
    const p2, 0x7f0d0034

    .line 42
    .line 43
    .line 44
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    iput-object p2, p0, Lׅ/i51;->С:Lcom/auris/widget/MsgBus;

    .line 49
    .line 50
    const p2, 0x7f0d015d

    .line 51
    .line 52
    .line 53
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Lׅ/i51;->о:Lcom/auris/widget/MsgBus;

    .line 58
    .line 59
    invoke-static {p1, p2}, Lcom/auris/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    iput-object p2, p0, Lׅ/i51;->C:Lcom/auris/widget/StateBus;

    .line 64
    .line 65
    if-nez p2, :cond_0

    .line 66
    .line 67
    const/16 p2, 0xeff

    .line 68
    .line 69
    iput p2, p0, Lׅ/i51;->K:I

    .line 70
    .line 71
    :cond_0
    invoke-static {p1}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iput-object p1, p0, Lׅ/i51;->c:Landroid/app/Activity;

    .line 76
    .line 77
    const/4 p1, 0x1

    .line 78
    iput-boolean p1, p0, Lׅ/i51;->с:Z

    .line 79
    .line 80
    return-void
.end method


# virtual methods
.method public final A(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lׅ/yu0;->Р(Landroid/view/View;)Lׅ/yn1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lׅ/i51;->O:Lׅ/yn1;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast v0, Lׅ/do1;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lׅ/do1;->В(Lׅ/qn1;)V

    .line 12
    .line 13
    .line 14
    iget v0, v0, Lׅ/do1;->B:I

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    iget v0, p0, Lׅ/i51;->H:I

    .line 19
    .line 20
    or-int/lit16 v0, v0, 0x80

    .line 21
    .line 22
    iput v0, p0, Lׅ/i51;->H:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget v0, p0, Lׅ/i51;->H:I

    .line 26
    .line 27
    or-int/lit16 v0, v0, 0x80

    .line 28
    .line 29
    iput v0, p0, Lׅ/i51;->H:I

    .line 30
    .line 31
    :cond_1
    :goto_0
    iget v0, p0, Lׅ/i51;->H:I

    .line 32
    .line 33
    or-int/lit16 v0, v0, 0x648

    .line 34
    .line 35
    iput v0, p0, Lׅ/i51;->H:I

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/view/View;->isShown()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    iget v0, p0, Lׅ/i51;->H:I

    .line 44
    .line 45
    or-int/lit8 v0, v0, 0x2

    .line 46
    .line 47
    iput v0, p0, Lׅ/i51;->H:I

    .line 48
    .line 49
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getWindowVisibility()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-nez p1, :cond_3

    .line 54
    .line 55
    iget p1, p0, Lׅ/i51;->H:I

    .line 56
    .line 57
    or-int/lit8 p1, p1, 0x4

    .line 58
    .line 59
    iput p1, p0, Lׅ/i51;->H:I

    .line 60
    .line 61
    :cond_3
    const p1, 0x7f0d00a0

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lׅ/i51;->o:Lcom/auris/widget/StateBus;

    .line 65
    .line 66
    invoke-interface {v0, p1}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_4

    .line 71
    .line 72
    iget p1, p0, Lׅ/i51;->H:I

    .line 73
    .line 74
    or-int/lit8 p1, p1, 0x10

    .line 75
    .line 76
    iput p1, p0, Lׅ/i51;->H:I

    .line 77
    .line 78
    const p1, 0x7f0d00a2

    .line 79
    .line 80
    .line 81
    invoke-interface {v0, p1}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Lׅ/z22;

    .line 86
    .line 87
    invoke-virtual {p0, p1}, Lׅ/i51;->x(Lׅ/z22;)V

    .line 88
    .line 89
    .line 90
    :cond_4
    iget-object p1, p0, Lׅ/i51;->C:Lcom/auris/widget/StateBus;

    .line 91
    .line 92
    if-eqz p1, :cond_5

    .line 93
    .line 94
    const v1, 0x7f0d0038

    .line 95
    .line 96
    .line 97
    invoke-interface {p1, v1}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    const v1, 0x7f0d0053

    .line 102
    .line 103
    .line 104
    if-ne p1, v1, :cond_5

    .line 105
    .line 106
    iget p1, p0, Lׅ/i51;->H:I

    .line 107
    .line 108
    or-int/lit16 p1, p1, 0x100

    .line 109
    .line 110
    iput p1, p0, Lׅ/i51;->H:I

    .line 111
    .line 112
    :cond_5
    const p1, 0x7f0d00a7

    .line 113
    .line 114
    .line 115
    invoke-interface {v0, p1}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    const/4 v1, 0x1

    .line 120
    if-ne p1, v1, :cond_6

    .line 121
    .line 122
    iget v2, p0, Lׅ/i51;->H:I

    .line 123
    .line 124
    or-int/lit8 v2, v2, 0x20

    .line 125
    .line 126
    iput v2, p0, Lׅ/i51;->H:I

    .line 127
    .line 128
    :cond_6
    invoke-virtual {p0, v1}, Lׅ/i51;->А(I)V

    .line 129
    .line 130
    .line 131
    iget-object v1, p0, Lׅ/i51;->B:Landroid/view/View;

    .line 132
    .line 133
    invoke-interface {v1, p1}, Lׅ/h51;->x(I)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v0}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-interface {p1, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 141
    .line 142
    .line 143
    iget-object p1, p0, Lׅ/i51;->о:Lcom/auris/widget/MsgBus;

    .line 144
    .line 145
    invoke-interface {p1, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method public final B(Lׅ/do1;I)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lׅ/i51;->e:Z

    .line 3
    .line 4
    if-eqz p2, :cond_2

    .line 5
    .line 6
    invoke-static {p2}, Lׅ/yz1;->y(I)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_2

    .line 11
    .line 12
    const p1, 0x7f0d014e

    .line 13
    .line 14
    .line 15
    if-eq p2, p1, :cond_2

    .line 16
    .line 17
    const p1, 0x7f0d06da

    .line 18
    .line 19
    .line 20
    if-eq p2, p1, :cond_2

    .line 21
    .line 22
    const p1, 0x7f0d014f

    .line 23
    .line 24
    .line 25
    if-eq p2, p1, :cond_2

    .line 26
    .line 27
    const p1, 0x7f0d0150

    .line 28
    .line 29
    .line 30
    if-eq p2, p1, :cond_2

    .line 31
    .line 32
    const p1, 0x7f0d06db

    .line 33
    .line 34
    .line 35
    if-ne p2, p1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    sget-boolean p1, Lׅ/i51;->f:Z

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    invoke-static {p2}, Lׅ/yz1;->x(I)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/16 p1, 0x80

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lׅ/i51;->у(I)V

    .line 52
    .line 53
    .line 54
    iget-boolean p1, p0, Lׅ/i51;->Р:Z

    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    iget-object p1, p0, Lׅ/i51;->О:Landroid/view/Choreographer;

    .line 59
    .line 60
    invoke-virtual {p1, p0}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 61
    .line 62
    .line 63
    const/4 p1, 0x0

    .line 64
    iput-boolean p1, p0, Lׅ/i51;->Р:Z

    .line 65
    .line 66
    :cond_2
    :goto_0
    return-void
.end method

.method public final X()V
    .locals 12

    .line 1
    iget v3, p0, Lׅ/i51;->x:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-eq v3, v0, :cond_0

    .line 5
    .line 6
    const/16 v0, 0x400

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lׅ/i51;->у(I)V

    .line 9
    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    const/4 v5, 0x0

    .line 13
    iget-object v0, p0, Lׅ/i51;->С:Lcom/auris/widget/MsgBus;

    .line 14
    .line 15
    const v2, 0x7f0d00d3

    .line 16
    .line 17
    .line 18
    move-object v1, p0

    .line 19
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v1, p0

    .line 24
    :goto_0
    const-wide/16 v2, -0x1

    .line 25
    .line 26
    iput-wide v2, v1, Lׅ/i51;->X:J

    .line 27
    .line 28
    const/16 v0, 0x40

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lׅ/i51;->А(I)V

    .line 31
    .line 32
    .line 33
    const/4 v10, 0x0

    .line 34
    const/4 v11, 0x0

    .line 35
    iget-object v6, v1, Lׅ/i51;->о:Lcom/auris/widget/MsgBus;

    .line 36
    .line 37
    const v8, 0x7f0d00ef

    .line 38
    .line 39
    .line 40
    const/4 v9, 0x0

    .line 41
    move-object v7, v1

    .line 42
    invoke-interface/range {v6 .. v11}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final doFrame(J)V
    .locals 11

    .line 1
    iget-boolean v0, p0, Lׅ/i51;->Р:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Lׅ/i51;->H:I

    .line 7
    .line 8
    iget v1, p0, Lׅ/i51;->K:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    iput-boolean v2, p0, Lׅ/i51;->Р:Z

    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    iget-object v0, p0, Lׅ/i51;->О:Landroid/view/Choreographer;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 19
    .line 20
    .line 21
    iget v0, p0, Lׅ/i51;->A:I

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    add-int/2addr v0, v1

    .line 25
    iput v0, p0, Lׅ/i51;->A:I

    .line 26
    .line 27
    const/16 v3, 0x4b

    .line 28
    .line 29
    iget-object v4, p0, Lׅ/i51;->B:Landroid/view/View;

    .line 30
    .line 31
    const-wide/16 v5, 0x0

    .line 32
    .line 33
    if-ge v0, v3, :cond_2

    .line 34
    .line 35
    iget-wide v7, p0, Lׅ/i51;->a:J

    .line 36
    .line 37
    cmp-long v0, v7, v5

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    cmp-long v0, v7, p1

    .line 42
    .line 43
    if-lez v0, :cond_4

    .line 44
    .line 45
    :cond_2
    iput v2, p0, Lׅ/i51;->A:I

    .line 46
    .line 47
    iget-object v0, p0, Lׅ/i51;->o:Lcom/auris/widget/StateBus;

    .line 48
    .line 49
    const v3, 0x7f0d00aa

    .line 50
    .line 51
    .line 52
    invoke-interface {v0, v3}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-gez v0, :cond_3

    .line 57
    .line 58
    :goto_0
    return-void

    .line 59
    :cond_3
    int-to-double v7, v0

    .line 60
    iget v0, p0, Lׅ/i51;->y:I

    .line 61
    .line 62
    int-to-double v9, v0

    .line 63
    div-double/2addr v7, v9

    .line 64
    iget-wide v9, p0, Lׅ/i51;->a:J

    .line 65
    .line 66
    cmp-long v0, v9, v5

    .line 67
    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    iget-wide v5, p0, Lׅ/i51;->р:D

    .line 71
    .line 72
    sub-double v5, v7, v5

    .line 73
    .line 74
    invoke-static {v5, v6}, Ljava/lang/Math;->abs(D)D

    .line 75
    .line 76
    .line 77
    move-result-wide v5

    .line 78
    iget-wide v9, p0, Lׅ/i51;->p:D

    .line 79
    .line 80
    cmpg-double v0, v5, v9

    .line 81
    .line 82
    if-gez v0, :cond_5

    .line 83
    .line 84
    :cond_4
    iget-wide v2, p0, Lׅ/i51;->a:J

    .line 85
    .line 86
    sub-long v2, p1, v2

    .line 87
    .line 88
    long-to-double v2, v2

    .line 89
    iget-wide v5, p0, Lׅ/i51;->P:D

    .line 90
    .line 91
    mul-double v2, v2, v5

    .line 92
    .line 93
    iget-wide v5, p0, Lׅ/i51;->р:D

    .line 94
    .line 95
    add-double/2addr v5, v2

    .line 96
    iput-wide v5, p0, Lׅ/i51;->р:D

    .line 97
    .line 98
    double-to-float v0, v5

    .line 99
    invoke-interface {v4, v0, v1}, Lׅ/h51;->К(FZ)V

    .line 100
    .line 101
    .line 102
    iput-wide p1, p0, Lׅ/i51;->a:J

    .line 103
    .line 104
    return-void

    .line 105
    :cond_5
    iput-wide v7, p0, Lׅ/i51;->р:D

    .line 106
    .line 107
    double-to-float v0, v7

    .line 108
    iget-boolean v3, p0, Lׅ/i51;->b:Z

    .line 109
    .line 110
    xor-int/2addr v1, v3

    .line 111
    invoke-interface {v4, v0, v1}, Lׅ/h51;->К(FZ)V

    .line 112
    .line 113
    .line 114
    iput-boolean v2, p0, Lׅ/i51;->b:Z

    .line 115
    .line 116
    iput-wide p1, p0, Lׅ/i51;->a:J

    .line 117
    .line 118
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 4

    .line 1
    const p1, 0x7f0d008e

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/i51;->o:Lcom/auris/widget/StateBus;

    .line 7
    .line 8
    const p2, 0x7f0d00a2

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p2}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lׅ/z22;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lׅ/i51;->x(Lׅ/z22;)V

    .line 18
    .line 19
    .line 20
    const/16 p1, 0x10

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lׅ/i51;->А(I)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    const p1, 0x7f0d0097

    .line 27
    .line 28
    .line 29
    const-wide/16 v0, 0x0

    .line 30
    .line 31
    const/16 p4, 0x4b

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    iget-object v3, p0, Lׅ/i51;->B:Landroid/view/View;

    .line 35
    .line 36
    if-ne p2, p1, :cond_2

    .line 37
    .line 38
    invoke-interface {v3, p3}, Lׅ/h51;->x(I)V

    .line 39
    .line 40
    .line 41
    const/16 p1, 0x20

    .line 42
    .line 43
    if-ne p3, v2, :cond_1

    .line 44
    .line 45
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 46
    .line 47
    .line 48
    move-result-wide p2

    .line 49
    iput-wide p2, p0, Lׅ/i51;->a:J

    .line 50
    .line 51
    iput p4, p0, Lׅ/i51;->A:I

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Lׅ/i51;->А(I)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    invoke-virtual {p0, p1}, Lׅ/i51;->у(I)V

    .line 58
    .line 59
    .line 60
    iput-wide v0, p0, Lׅ/i51;->a:J

    .line 61
    .line 62
    iput p4, p0, Lׅ/i51;->A:I

    .line 63
    .line 64
    return-void

    .line 65
    :cond_2
    const p1, 0x7f0d0099

    .line 66
    .line 67
    .line 68
    if-ne p2, p1, :cond_5

    .line 69
    .line 70
    iget p1, p0, Lׅ/i51;->H:I

    .line 71
    .line 72
    const/16 p2, 0xa40

    .line 73
    .line 74
    and-int/2addr p1, p2

    .line 75
    if-ne p1, p2, :cond_f

    .line 76
    .line 77
    const/16 p1, 0x400

    .line 78
    .line 79
    invoke-virtual {p0, p1}, Lׅ/i51;->А(I)V

    .line 80
    .line 81
    .line 82
    iget p1, p0, Lׅ/i51;->y:I

    .line 83
    .line 84
    if-gez p3, :cond_3

    .line 85
    .line 86
    const/4 p3, 0x0

    .line 87
    :cond_3
    if-lez p1, :cond_4

    .line 88
    .line 89
    int-to-double p2, p3

    .line 90
    int-to-double p4, p1

    .line 91
    div-double/2addr p2, p4

    .line 92
    goto :goto_0

    .line 93
    :cond_4
    const-wide/16 p2, 0x0

    .line 94
    .line 95
    :goto_0
    iput-wide p2, p0, Lׅ/i51;->р:D

    .line 96
    .line 97
    double-to-float p1, p2

    .line 98
    invoke-interface {v3, p1, v2}, Lׅ/h51;->К(FZ)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_5
    const p1, 0x7f0d0096

    .line 103
    .line 104
    .line 105
    if-ne p2, p1, :cond_6

    .line 106
    .line 107
    check-cast p5, Lׅ/z22;

    .line 108
    .line 109
    invoke-virtual {p0, p5}, Lׅ/i51;->x(Lׅ/z22;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_6
    const p1, 0x7f0d009e

    .line 114
    .line 115
    .line 116
    if-ne p2, p1, :cond_7

    .line 117
    .line 118
    instance-of p1, p5, Lׅ/z22;

    .line 119
    .line 120
    if-eqz p1, :cond_f

    .line 121
    .line 122
    check-cast p5, Lׅ/z22;

    .line 123
    .line 124
    iget-wide p1, p5, Lׅ/z22;->В:J

    .line 125
    .line 126
    iget-wide p3, p0, Lׅ/i51;->d:J

    .line 127
    .line 128
    cmp-long v0, p1, p3

    .line 129
    .line 130
    if-nez v0, :cond_f

    .line 131
    .line 132
    invoke-interface {v3, p5}, Lׅ/h51;->А(Lׅ/z22;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_7
    const p1, 0x7f0d0187

    .line 137
    .line 138
    .line 139
    const/16 p3, 0x200

    .line 140
    .line 141
    iget-object v2, p0, Lׅ/i51;->c:Landroid/app/Activity;

    .line 142
    .line 143
    if-ne p2, p1, :cond_8

    .line 144
    .line 145
    if-ne p5, v2, :cond_f

    .line 146
    .line 147
    instance-of p1, p5, Lׅ/in0;

    .line 148
    .line 149
    if-eqz p1, :cond_f

    .line 150
    .line 151
    check-cast p5, Lׅ/in0;

    .line 152
    .line 153
    invoke-interface {p5}, Lׅ/in0;->getLockScreenHelper()Lׅ/jn0;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    if-eqz p1, :cond_f

    .line 158
    .line 159
    check-cast p1, Lׅ/ln0;

    .line 160
    .line 161
    iget-boolean p1, p1, Lׅ/ln0;->K:Z

    .line 162
    .line 163
    if-eqz p1, :cond_f

    .line 164
    .line 165
    invoke-virtual {p0, p3}, Lׅ/i51;->у(I)V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :cond_8
    const p1, 0x7f0d0186

    .line 170
    .line 171
    .line 172
    if-ne p2, p1, :cond_9

    .line 173
    .line 174
    if-ne p5, v2, :cond_f

    .line 175
    .line 176
    invoke-virtual {p0, p3}, Lׅ/i51;->А(I)V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_9
    const p1, 0x7f0d0188

    .line 181
    .line 182
    .line 183
    const/16 p3, 0x8

    .line 184
    .line 185
    if-eq p2, p1, :cond_e

    .line 186
    .line 187
    const p1, 0x7f0d0189

    .line 188
    .line 189
    .line 190
    if-ne p2, p1, :cond_a

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_a
    const p1, 0x7f0d0185

    .line 194
    .line 195
    .line 196
    if-ne p2, p1, :cond_b

    .line 197
    .line 198
    if-ne p5, v2, :cond_f

    .line 199
    .line 200
    invoke-virtual {p0, p3}, Lׅ/i51;->А(I)V

    .line 201
    .line 202
    .line 203
    return-void

    .line 204
    :cond_b
    const p1, 0x7f0d0053

    .line 205
    .line 206
    .line 207
    const/16 p3, 0x100

    .line 208
    .line 209
    if-ne p2, p1, :cond_c

    .line 210
    .line 211
    invoke-virtual {p0, p3}, Lׅ/i51;->А(I)V

    .line 212
    .line 213
    .line 214
    return-void

    .line 215
    :cond_c
    const p1, 0x7f0d0052

    .line 216
    .line 217
    .line 218
    if-eq p2, p1, :cond_d

    .line 219
    .line 220
    const p1, 0x7f0d0628

    .line 221
    .line 222
    .line 223
    if-eq p2, p1, :cond_d

    .line 224
    .line 225
    const p1, 0x7f0d0055

    .line 226
    .line 227
    .line 228
    if-eq p2, p1, :cond_d

    .line 229
    .line 230
    const p1, 0x7f0d0054

    .line 231
    .line 232
    .line 233
    if-ne p2, p1, :cond_f

    .line 234
    .line 235
    :cond_d
    invoke-virtual {p0, p3}, Lׅ/i51;->А(I)V

    .line 236
    .line 237
    .line 238
    return-void

    .line 239
    :cond_e
    :goto_1
    if-ne p5, v2, :cond_f

    .line 240
    .line 241
    iput-wide v0, p0, Lׅ/i51;->a:J

    .line 242
    .line 243
    iput p4, p0, Lׅ/i51;->A:I

    .line 244
    .line 245
    invoke-virtual {p0, p3}, Lׅ/i51;->у(I)V

    .line 246
    .line 247
    .line 248
    :cond_f
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " mProgressBar="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lׅ/i51;->B:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public final x(Lׅ/z22;)V
    .locals 9

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lׅ/i51;->a:J

    .line 4
    .line 5
    const/16 v2, 0x4b

    .line 6
    .line 7
    iput v2, p0, Lׅ/i51;->A:I

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/i51;->B:Landroid/view/View;

    .line 10
    .line 11
    invoke-interface {v2, p1}, Lׅ/h51;->y(Lׅ/z22;)V

    .line 12
    .line 13
    .line 14
    const/16 v3, 0xa00

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    iput v4, p0, Lׅ/i51;->y:I

    .line 20
    .line 21
    invoke-virtual {p0, v3}, Lׅ/i51;->у(I)V

    .line 22
    .line 23
    .line 24
    iput-wide v0, p0, Lׅ/i51;->d:J

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-virtual {p1}, Lׅ/z22;->Н()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-wide v5, p1, Lׅ/z22;->В:J

    .line 32
    .line 33
    iput-wide v5, p0, Lׅ/i51;->d:J

    .line 34
    .line 35
    iput v0, p0, Lׅ/i51;->y:I

    .line 36
    .line 37
    const v1, 0xea60

    .line 38
    .line 39
    .line 40
    if-lt v0, v1, :cond_1

    .line 41
    .line 42
    const-wide v5, 0x3f947ae147ae147bL    # 0.02

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    iput-wide v5, p0, Lׅ/i51;->p:D

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const-wide v5, 0x3fb3333333333333L    # 0.075

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    iput-wide v5, p0, Lׅ/i51;->p:D

    .line 56
    .line 57
    :goto_0
    const-wide/16 v5, 0x0

    .line 58
    .line 59
    if-lez v0, :cond_2

    .line 60
    .line 61
    int-to-double v0, v0

    .line 62
    const-wide v7, 0x412e848000000000L    # 1000000.0

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    mul-double v0, v0, v7

    .line 68
    .line 69
    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    .line 70
    .line 71
    div-double/2addr v7, v0

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    move-wide v7, v5

    .line 74
    :goto_1
    iput-wide v7, p0, Lׅ/i51;->P:D

    .line 75
    .line 76
    iget p1, p1, Lׅ/z22;->d:I

    .line 77
    .line 78
    invoke-static {p1}, Lׅ/u31;->g(I)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_3

    .line 83
    .line 84
    const/16 p1, 0x200

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Lׅ/i51;->А(I)V

    .line 87
    .line 88
    .line 89
    const/16 p1, 0x800

    .line 90
    .line 91
    invoke-virtual {p0, p1}, Lׅ/i51;->у(I)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_3
    iget-object p1, p0, Lׅ/i51;->o:Lcom/auris/widget/StateBus;

    .line 96
    .line 97
    const v0, 0x7f0d00aa

    .line 98
    .line 99
    .line 100
    invoke-interface {p1, v0}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-ltz p1, :cond_6

    .line 105
    .line 106
    iget v0, p0, Lׅ/i51;->y:I

    .line 107
    .line 108
    if-gez p1, :cond_4

    .line 109
    .line 110
    const/4 p1, 0x0

    .line 111
    :cond_4
    if-lez v0, :cond_5

    .line 112
    .line 113
    int-to-double v5, p1

    .line 114
    int-to-double v0, v0

    .line 115
    div-double/2addr v5, v0

    .line 116
    :cond_5
    iput-wide v5, p0, Lׅ/i51;->р:D

    .line 117
    .line 118
    double-to-float p1, v5

    .line 119
    invoke-interface {v2, p1, v4}, Lׅ/h51;->К(FZ)V

    .line 120
    .line 121
    .line 122
    :cond_6
    invoke-virtual {p0, v3}, Lׅ/i51;->А(I)V

    .line 123
    .line 124
    .line 125
    return-void
.end method

.method public final y(I)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/i51;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    iput-wide v0, p0, Lׅ/i51;->a:J

    .line 8
    .line 9
    const/16 v0, 0x4b

    .line 10
    .line 11
    iput v0, p0, Lׅ/i51;->A:I

    .line 12
    .line 13
    :cond_0
    if-nez p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lׅ/i51;->B:Landroid/view/View;

    .line 16
    .line 17
    invoke-interface {p1}, Lׅ/h51;->isShown()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    :goto_0
    const/4 v0, 0x2

    .line 24
    if-nez p1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lׅ/i51;->у(I)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_2
    invoke-virtual {p0, v0}, Lׅ/i51;->А(I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final А(I)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/i51;->H:I

    .line 2
    .line 3
    or-int/2addr p1, v0

    .line 4
    iput p1, p0, Lׅ/i51;->H:I

    .line 5
    .line 6
    iget v1, p0, Lׅ/i51;->K:I

    .line 7
    .line 8
    if-ne p1, v1, :cond_0

    .line 9
    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    iget-boolean p1, p0, Lׅ/i51;->Р:Z

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, Lׅ/i51;->Р:Z

    .line 18
    .line 19
    iput-boolean p1, p0, Lׅ/i51;->b:Z

    .line 20
    .line 21
    iget-object p1, p0, Lׅ/i51;->О:Landroid/view/Choreographer;

    .line 22
    .line 23
    invoke-virtual {p1, p0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final В(Lׅ/do1;ZII)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lׅ/i51;->e:Z

    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-static {p3}, Lׅ/yz1;->x(I)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const-wide/16 p1, 0x0

    .line 13
    .line 14
    iput-wide p1, p0, Lׅ/i51;->a:J

    .line 15
    .line 16
    const/16 p1, 0x4b

    .line 17
    .line 18
    iput p1, p0, Lׅ/i51;->A:I

    .line 19
    .line 20
    :cond_0
    const/16 p1, 0x80

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lׅ/i51;->А(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final Х(FZ)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/i51;->B:Landroid/view/View;

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/h51;->isFocused()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz p2, :cond_4

    .line 8
    .line 9
    iget p2, p0, Lׅ/i51;->H:I

    .line 10
    .line 11
    and-int/lit8 p2, p2, 0x40

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    if-eqz v0, :cond_4

    .line 16
    .line 17
    :cond_0
    iget p2, p0, Lׅ/i51;->y:I

    .line 18
    .line 19
    int-to-float p2, p2

    .line 20
    mul-float p2, p2, p1

    .line 21
    .line 22
    const/high16 p1, 0x3f000000    # 0.5f

    .line 23
    .line 24
    add-float/2addr p2, p1

    .line 25
    float-to-int v4, p2

    .line 26
    iput v4, p0, Lׅ/i51;->x:I

    .line 27
    .line 28
    const/16 p1, 0x400

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lׅ/i51;->у(I)V

    .line 33
    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x0

    .line 37
    iget-object v1, p0, Lׅ/i51;->С:Lcom/auris/widget/MsgBus;

    .line 38
    .line 39
    const v3, 0x7f0d00d3

    .line 40
    .line 41
    .line 42
    move-object v2, p0

    .line 43
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move-object v2, p0

    .line 48
    iget-boolean p2, v2, Lׅ/i51;->с:Z

    .line 49
    .line 50
    if-nez p2, :cond_3

    .line 51
    .line 52
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 53
    .line 54
    .line 55
    move-result-wide v0

    .line 56
    iget-wide v5, v2, Lׅ/i51;->X:J

    .line 57
    .line 58
    const-wide/16 v7, -0x1

    .line 59
    .line 60
    cmp-long p2, v5, v7

    .line 61
    .line 62
    if-eqz p2, :cond_2

    .line 63
    .line 64
    sub-long v5, v0, v5

    .line 65
    .line 66
    sget p2, Lׅ/d81;->А:I

    .line 67
    .line 68
    int-to-long v7, p2

    .line 69
    cmp-long p2, v5, v7

    .line 70
    .line 71
    if-ltz p2, :cond_3

    .line 72
    .line 73
    :cond_2
    iput-wide v0, v2, Lׅ/i51;->X:J

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lׅ/i51;->у(I)V

    .line 76
    .line 77
    .line 78
    const/4 v5, 0x1

    .line 79
    const/4 v6, 0x0

    .line 80
    iget-object v1, v2, Lׅ/i51;->С:Lcom/auris/widget/MsgBus;

    .line 81
    .line 82
    const v3, 0x7f0d00d3

    .line 83
    .line 84
    .line 85
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    :goto_0
    const/4 v5, 0x0

    .line 89
    const/4 v6, 0x0

    .line 90
    iget-object v1, v2, Lׅ/i51;->о:Lcom/auris/widget/MsgBus;

    .line 91
    .line 92
    const v3, 0x7f0d00ee

    .line 93
    .line 94
    .line 95
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_4
    return-void
.end method

.method public final у(I)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i51;->H:I

    .line 2
    .line 3
    not-int p1, p1

    .line 4
    and-int/2addr p1, v0

    .line 5
    iput p1, p0, Lׅ/i51;->H:I

    .line 6
    .line 7
    iget p1, p0, Lׅ/i51;->K:I

    .line 8
    .line 9
    if-ne v0, p1, :cond_0

    .line 10
    .line 11
    iget-boolean p1, p0, Lׅ/i51;->Р:Z

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lׅ/i51;->О:Landroid/view/Choreographer;

    .line 16
    .line 17
    invoke-virtual {p1, p0}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    iput-boolean p1, p0, Lׅ/i51;->Р:Z

    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final х()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/i51;->O:Lׅ/yn1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast v0, Lׅ/do1;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lׅ/do1;->l(Lׅ/qn1;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lׅ/i51;->O:Lׅ/yn1;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/i51;->o:Lcom/auris/widget/StateBus;

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lׅ/i51;->о:Lcom/auris/widget/MsgBus;

    .line 23
    .line 24
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    invoke-virtual {p0, v0}, Lׅ/i51;->у(I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
