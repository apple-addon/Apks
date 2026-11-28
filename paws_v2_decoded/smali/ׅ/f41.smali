.class public final Lׅ/f41;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Lׅ/em1;


# static fields
.field public static final i:Z


# instance fields
.field public A:I

.field public final B:Landroid/view/View;

.field public final C:Lcom/maxmpz/widget/StateBus;

.field public H:I

.field public final K:I

.field public O:Lׅ/mm1;

.field public P:D

.field public X:J

.field public a:D

.field public final b:Landroid/app/Activity;

.field public final c:Lcom/maxmpz/widget/StateBus;

.field public final d:Z

.field public e:J

.field public f:Z

.field public g:J

.field public h:Z

.field public final o:Lcom/maxmpz/widget/StateBus;

.field public p:D

.field public x:I

.field public y:I

.field public final О:Landroid/view/Choreographer;

.field public Р:Z

.field public final С:Lcom/maxmpz/widget/MsgBus;

.field public final о:Lcom/maxmpz/widget/MsgBus;

.field public р:D

.field public final с:Lcom/maxmpz/widget/MsgBus;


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
    sput-boolean v0, Lׅ/f41;->i:Z

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/e41;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Lׅ/f41;->X:J

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lׅ/f41;->x:I

    .line 10
    .line 11
    const/16 v0, 0x1fff

    .line 12
    .line 13
    iput v0, p0, Lׅ/f41;->K:I

    .line 14
    .line 15
    const-wide v0, 0x3f947ae147ae147bL    # 0.02

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    iput-wide v0, p0, Lׅ/f41;->p:D

    .line 21
    .line 22
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lׅ/f41;->О:Landroid/view/Choreographer;

    .line 27
    .line 28
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 29
    .line 30
    iput-wide v0, p0, Lׅ/f41;->a:D

    .line 31
    .line 32
    check-cast p2, Landroid/view/View;

    .line 33
    .line 34
    iput-object p2, p0, Lׅ/f41;->B:Landroid/view/View;

    .line 35
    .line 36
    const p2, 0x7f0d0033

    .line 37
    .line 38
    .line 39
    invoke-static {p1, p2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    iput-object p2, p0, Lׅ/f41;->o:Lcom/maxmpz/widget/StateBus;

    .line 44
    .line 45
    const p2, 0x7f0d0034

    .line 46
    .line 47
    .line 48
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    iput-object p2, p0, Lׅ/f41;->С:Lcom/maxmpz/widget/MsgBus;

    .line 53
    .line 54
    const p2, 0x7f0d015d

    .line 55
    .line 56
    .line 57
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iput-object v0, p0, Lׅ/f41;->о:Lcom/maxmpz/widget/MsgBus;

    .line 62
    .line 63
    const v0, 0x7f0d0035

    .line 64
    .line 65
    .line 66
    invoke-static {p1, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lׅ/f41;->c:Lcom/maxmpz/widget/StateBus;

    .line 71
    .line 72
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iput-object v0, p0, Lׅ/f41;->с:Lcom/maxmpz/widget/MsgBus;

    .line 77
    .line 78
    invoke-static {p1, p2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    iput-object p2, p0, Lׅ/f41;->C:Lcom/maxmpz/widget/StateBus;

    .line 83
    .line 84
    if-nez p2, :cond_0

    .line 85
    .line 86
    const/16 p2, 0x1eff

    .line 87
    .line 88
    iput p2, p0, Lׅ/f41;->K:I

    .line 89
    .line 90
    :cond_0
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    iput-object p1, p0, Lׅ/f41;->b:Landroid/app/Activity;

    .line 95
    .line 96
    const/4 p1, 0x1

    .line 97
    iput-boolean p1, p0, Lׅ/f41;->d:Z

    .line 98
    .line 99
    return-void
.end method


# virtual methods
.method public final A(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/f41;->c:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    const v1, 0x7f0d057b

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getFloatState(I)F

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    cmpl-float v1, v0, v1

    .line 12
    .line 13
    if-lez v1, :cond_0

    .line 14
    .line 15
    float-to-double v0, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 18
    .line 19
    :goto_0
    iput-wide v0, p0, Lׅ/f41;->a:D

    .line 20
    .line 21
    iget v2, p0, Lׅ/f41;->y:I

    .line 22
    .line 23
    if-lez v2, :cond_1

    .line 24
    .line 25
    int-to-double v2, v2

    .line 26
    const-wide v4, 0x412e848000000000L    # 1000000.0

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    mul-double v2, v2, v4

    .line 32
    .line 33
    div-double/2addr v0, v2

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const-wide/16 v0, 0x0

    .line 36
    .line 37
    :goto_1
    iput-wide v0, p0, Lׅ/f41;->P:D

    .line 38
    .line 39
    invoke-static {p1}, Lׅ/yn1;->y(Landroid/view/View;)Lׅ/mm1;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Lׅ/f41;->O:Lׅ/mm1;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    check-cast v0, Lׅ/rm1;

    .line 48
    .line 49
    invoke-virtual {v0, p0}, Lׅ/rm1;->В(Lׅ/em1;)V

    .line 50
    .line 51
    .line 52
    iget v0, v0, Lׅ/rm1;->B:I

    .line 53
    .line 54
    if-nez v0, :cond_3

    .line 55
    .line 56
    iget v0, p0, Lׅ/f41;->H:I

    .line 57
    .line 58
    or-int/lit16 v0, v0, 0x80

    .line 59
    .line 60
    iput v0, p0, Lׅ/f41;->H:I

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    iget v0, p0, Lׅ/f41;->H:I

    .line 64
    .line 65
    or-int/lit16 v0, v0, 0x80

    .line 66
    .line 67
    iput v0, p0, Lׅ/f41;->H:I

    .line 68
    .line 69
    :cond_3
    :goto_2
    iget v0, p0, Lׅ/f41;->H:I

    .line 70
    .line 71
    or-int/lit16 v0, v0, 0x648

    .line 72
    .line 73
    iput v0, p0, Lׅ/f41;->H:I

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/view/View;->isShown()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    iget v0, p0, Lׅ/f41;->H:I

    .line 82
    .line 83
    or-int/lit8 v0, v0, 0x2

    .line 84
    .line 85
    iput v0, p0, Lׅ/f41;->H:I

    .line 86
    .line 87
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getWindowVisibility()I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-nez p1, :cond_5

    .line 92
    .line 93
    iget p1, p0, Lׅ/f41;->H:I

    .line 94
    .line 95
    or-int/lit8 p1, p1, 0x4

    .line 96
    .line 97
    iput p1, p0, Lׅ/f41;->H:I

    .line 98
    .line 99
    :cond_5
    const p1, 0x7f0d00a0

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lׅ/f41;->o:Lcom/maxmpz/widget/StateBus;

    .line 103
    .line 104
    invoke-interface {v0, p1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-eqz p1, :cond_6

    .line 109
    .line 110
    iget p1, p0, Lׅ/f41;->H:I

    .line 111
    .line 112
    or-int/lit8 p1, p1, 0x10

    .line 113
    .line 114
    iput p1, p0, Lׅ/f41;->H:I

    .line 115
    .line 116
    const p1, 0x7f0d00a2

    .line 117
    .line 118
    .line 119
    invoke-interface {v0, p1}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    check-cast p1, Lׅ/m22;

    .line 124
    .line 125
    invoke-virtual {p0, p1}, Lׅ/f41;->X(Lׅ/m22;)V

    .line 126
    .line 127
    .line 128
    :cond_6
    iget-object p1, p0, Lׅ/f41;->C:Lcom/maxmpz/widget/StateBus;

    .line 129
    .line 130
    if-eqz p1, :cond_7

    .line 131
    .line 132
    const v1, 0x7f0d0038

    .line 133
    .line 134
    .line 135
    invoke-interface {p1, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    const v1, 0x7f0d0053

    .line 140
    .line 141
    .line 142
    if-ne p1, v1, :cond_7

    .line 143
    .line 144
    iget p1, p0, Lׅ/f41;->H:I

    .line 145
    .line 146
    or-int/lit16 p1, p1, 0x100

    .line 147
    .line 148
    iput p1, p0, Lׅ/f41;->H:I

    .line 149
    .line 150
    :cond_7
    const p1, 0x7f0d00a7

    .line 151
    .line 152
    .line 153
    invoke-interface {v0, p1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 154
    .line 155
    .line 156
    move-result p1

    .line 157
    const/4 v1, 0x1

    .line 158
    if-ne p1, v1, :cond_8

    .line 159
    .line 160
    iget v2, p0, Lׅ/f41;->H:I

    .line 161
    .line 162
    or-int/lit8 v2, v2, 0x20

    .line 163
    .line 164
    iput v2, p0, Lׅ/f41;->H:I

    .line 165
    .line 166
    :cond_8
    invoke-virtual {p0, v1}, Lׅ/f41;->А(I)V

    .line 167
    .line 168
    .line 169
    iget-object v1, p0, Lׅ/f41;->B:Landroid/view/View;

    .line 170
    .line 171
    invoke-interface {v1, p1}, Lׅ/e41;->x(I)V

    .line 172
    .line 173
    .line 174
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 179
    .line 180
    .line 181
    iget-object p1, p0, Lׅ/f41;->о:Lcom/maxmpz/widget/MsgBus;

    .line 182
    .line 183
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 184
    .line 185
    .line 186
    iget-object p1, p0, Lׅ/f41;->с:Lcom/maxmpz/widget/MsgBus;

    .line 187
    .line 188
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 189
    .line 190
    .line 191
    return-void
.end method

.method public final B(Lׅ/rm1;I)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lׅ/f41;->h:Z

    .line 3
    .line 4
    if-eqz p2, :cond_2

    .line 5
    .line 6
    invoke-static {p2}, Lׅ/lz1;->X(I)Z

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
    sget-boolean p1, Lׅ/f41;->i:Z

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    invoke-static {p2}, Lׅ/lz1;->Х(I)Z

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
    invoke-virtual {p0, p1}, Lׅ/f41;->y(I)V

    .line 52
    .line 53
    .line 54
    iget-boolean p1, p0, Lׅ/f41;->Р:Z

    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    iget-object p1, p0, Lׅ/f41;->О:Landroid/view/Choreographer;

    .line 59
    .line 60
    invoke-virtual {p1, p0}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 61
    .line 62
    .line 63
    const/4 p1, 0x0

    .line 64
    iput-boolean p1, p0, Lׅ/f41;->Р:Z

    .line 65
    .line 66
    :cond_2
    :goto_0
    return-void
.end method

.method public final X(Lׅ/m22;)V
    .locals 11

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lׅ/f41;->e:J

    .line 4
    .line 5
    const/16 v2, 0x4b

    .line 6
    .line 7
    iput v2, p0, Lׅ/f41;->A:I

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/f41;->B:Landroid/view/View;

    .line 10
    .line 11
    invoke-interface {v2, p1}, Lׅ/e41;->y(Lׅ/m22;)V

    .line 12
    .line 13
    .line 14
    const/16 v3, 0x1800

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    iput v4, p0, Lׅ/f41;->y:I

    .line 20
    .line 21
    invoke-virtual {p0, v3}, Lׅ/f41;->y(I)V

    .line 22
    .line 23
    .line 24
    iput-wide v0, p0, Lׅ/f41;->g:J

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-virtual {p1}, Lׅ/m22;->Н()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-wide v5, p1, Lׅ/m22;->В:J

    .line 32
    .line 33
    iput-wide v5, p0, Lׅ/f41;->g:J

    .line 34
    .line 35
    iput v0, p0, Lׅ/f41;->y:I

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
    iput-wide v5, p0, Lׅ/f41;->p:D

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
    iput-wide v5, p0, Lׅ/f41;->p:D

    .line 56
    .line 57
    :goto_0
    const-wide/16 v5, 0x0

    .line 58
    .line 59
    if-lez v0, :cond_2

    .line 60
    .line 61
    iget-wide v7, p0, Lׅ/f41;->a:D

    .line 62
    .line 63
    int-to-double v0, v0

    .line 64
    const-wide v9, 0x412e848000000000L    # 1000000.0

    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    mul-double v0, v0, v9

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
    iput-wide v7, p0, Lׅ/f41;->P:D

    .line 75
    .line 76
    iget p1, p1, Lׅ/m22;->e:I

    .line 77
    .line 78
    invoke-static {p1}, Lׅ/ww0;->k(I)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_3

    .line 83
    .line 84
    const/16 p1, 0x1000

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Lׅ/f41;->А(I)V

    .line 87
    .line 88
    .line 89
    const/16 p1, 0x800

    .line 90
    .line 91
    invoke-virtual {p0, p1}, Lׅ/f41;->y(I)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_3
    iget-object p1, p0, Lׅ/f41;->o:Lcom/maxmpz/widget/StateBus;

    .line 96
    .line 97
    const v0, 0x7f0d00aa

    .line 98
    .line 99
    .line 100
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-ltz p1, :cond_6

    .line 105
    .line 106
    iget v0, p0, Lׅ/f41;->y:I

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
    iput-wide v5, p0, Lׅ/f41;->р:D

    .line 117
    .line 118
    double-to-float p1, v5

    .line 119
    invoke-interface {v2, p1, v4}, Lׅ/e41;->К(FZ)V

    .line 120
    .line 121
    .line 122
    :cond_6
    invoke-virtual {p0, v3}, Lׅ/f41;->А(I)V

    .line 123
    .line 124
    .line 125
    return-void
.end method

.method public final doFrame(J)V
    .locals 11

    .line 1
    iget-boolean v0, p0, Lׅ/f41;->Р:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Lׅ/f41;->H:I

    .line 7
    .line 8
    iget v1, p0, Lׅ/f41;->K:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    iput-boolean v2, p0, Lׅ/f41;->Р:Z

    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    iget-object v0, p0, Lׅ/f41;->О:Landroid/view/Choreographer;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 19
    .line 20
    .line 21
    iget v0, p0, Lׅ/f41;->A:I

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    add-int/2addr v0, v1

    .line 25
    iput v0, p0, Lׅ/f41;->A:I

    .line 26
    .line 27
    const/16 v3, 0x4b

    .line 28
    .line 29
    iget-object v4, p0, Lׅ/f41;->B:Landroid/view/View;

    .line 30
    .line 31
    const-wide/16 v5, 0x0

    .line 32
    .line 33
    if-ge v0, v3, :cond_2

    .line 34
    .line 35
    iget-wide v7, p0, Lׅ/f41;->e:J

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
    iput v2, p0, Lׅ/f41;->A:I

    .line 46
    .line 47
    iget-object v0, p0, Lׅ/f41;->o:Lcom/maxmpz/widget/StateBus;

    .line 48
    .line 49
    const v3, 0x7f0d00aa

    .line 50
    .line 51
    .line 52
    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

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
    iget v0, p0, Lׅ/f41;->y:I

    .line 61
    .line 62
    int-to-double v9, v0

    .line 63
    div-double/2addr v7, v9

    .line 64
    iget-wide v9, p0, Lׅ/f41;->e:J

    .line 65
    .line 66
    cmp-long v0, v9, v5

    .line 67
    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    iget-wide v5, p0, Lׅ/f41;->р:D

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
    iget-wide v9, p0, Lׅ/f41;->p:D

    .line 79
    .line 80
    cmpg-double v0, v5, v9

    .line 81
    .line 82
    if-gez v0, :cond_5

    .line 83
    .line 84
    :cond_4
    iget-wide v2, p0, Lׅ/f41;->e:J

    .line 85
    .line 86
    sub-long v2, p1, v2

    .line 87
    .line 88
    long-to-double v2, v2

    .line 89
    iget-wide v5, p0, Lׅ/f41;->P:D

    .line 90
    .line 91
    mul-double v2, v2, v5

    .line 92
    .line 93
    iget-wide v5, p0, Lׅ/f41;->р:D

    .line 94
    .line 95
    add-double/2addr v5, v2

    .line 96
    iput-wide v5, p0, Lׅ/f41;->р:D

    .line 97
    .line 98
    double-to-float v0, v5

    .line 99
    invoke-interface {v4, v0, v1}, Lׅ/e41;->К(FZ)V

    .line 100
    .line 101
    .line 102
    iput-wide p1, p0, Lׅ/f41;->e:J

    .line 103
    .line 104
    return-void

    .line 105
    :cond_5
    iput-wide v7, p0, Lׅ/f41;->р:D

    .line 106
    .line 107
    double-to-float v0, v7

    .line 108
    iget-boolean v3, p0, Lׅ/f41;->f:Z

    .line 109
    .line 110
    xor-int/2addr v1, v3

    .line 111
    invoke-interface {v4, v0, v1}, Lׅ/e41;->К(FZ)V

    .line 112
    .line 113
    .line 114
    iput-boolean v2, p0, Lׅ/f41;->f:Z

    .line 115
    .line 116
    iput-wide p1, p0, Lׅ/f41;->e:J

    .line 117
    .line 118
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 6

    .line 1
    iget-object p4, p0, Lׅ/f41;->с:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    if-ne p1, p4, :cond_4

    .line 6
    .line 7
    const p1, 0x7f0d00f6

    .line 8
    .line 9
    .line 10
    if-ne p2, p1, :cond_0

    .line 11
    .line 12
    const p1, 0x7f0d0116

    .line 13
    .line 14
    .line 15
    if-eq p3, p1, :cond_1

    .line 16
    .line 17
    :cond_0
    const p1, 0x7f0d03f4

    .line 18
    .line 19
    .line 20
    if-eq p2, p1, :cond_1

    .line 21
    .line 22
    const p1, 0x7f0d00f1

    .line 23
    .line 24
    .line 25
    if-eq p2, p1, :cond_1

    .line 26
    .line 27
    const p1, 0x7f0d00f2

    .line 28
    .line 29
    .line 30
    if-ne p2, p1, :cond_14

    .line 31
    .line 32
    :cond_1
    iget-object p1, p0, Lׅ/f41;->c:Lcom/maxmpz/widget/StateBus;

    .line 33
    .line 34
    const p2, 0x7f0d057b

    .line 35
    .line 36
    .line 37
    invoke-interface {p1, p2}, Lcom/maxmpz/widget/StateBus;->getFloatState(I)F

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    const/4 p2, 0x0

    .line 42
    cmpl-float p2, p1, p2

    .line 43
    .line 44
    if-lez p2, :cond_2

    .line 45
    .line 46
    float-to-double p1, p1

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const-wide/high16 p1, 0x3ff0000000000000L    # 1.0

    .line 49
    .line 50
    :goto_0
    iput-wide p1, p0, Lׅ/f41;->a:D

    .line 51
    .line 52
    iget p3, p0, Lׅ/f41;->y:I

    .line 53
    .line 54
    if-lez p3, :cond_3

    .line 55
    .line 56
    int-to-double p3, p3

    .line 57
    const-wide v0, 0x412e848000000000L    # 1000000.0

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    mul-double p3, p3, v0

    .line 63
    .line 64
    div-double v0, p1, p3

    .line 65
    .line 66
    :cond_3
    iput-wide v0, p0, Lׅ/f41;->P:D

    .line 67
    .line 68
    return-void

    .line 69
    :cond_4
    const p1, 0x7f0d008e

    .line 70
    .line 71
    .line 72
    if-ne p2, p1, :cond_5

    .line 73
    .line 74
    iget-object p1, p0, Lׅ/f41;->o:Lcom/maxmpz/widget/StateBus;

    .line 75
    .line 76
    const p2, 0x7f0d00a2

    .line 77
    .line 78
    .line 79
    invoke-interface {p1, p2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Lׅ/m22;

    .line 84
    .line 85
    invoke-virtual {p0, p1}, Lׅ/f41;->X(Lׅ/m22;)V

    .line 86
    .line 87
    .line 88
    const/16 p1, 0x10

    .line 89
    .line 90
    invoke-virtual {p0, p1}, Lׅ/f41;->А(I)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_5
    const p1, 0x7f0d0097

    .line 95
    .line 96
    .line 97
    const-wide/16 v2, 0x0

    .line 98
    .line 99
    const/16 p4, 0x4b

    .line 100
    .line 101
    const/4 v4, 0x1

    .line 102
    iget-object v5, p0, Lׅ/f41;->B:Landroid/view/View;

    .line 103
    .line 104
    if-ne p2, p1, :cond_7

    .line 105
    .line 106
    invoke-interface {v5, p3}, Lׅ/e41;->x(I)V

    .line 107
    .line 108
    .line 109
    const/16 p1, 0x20

    .line 110
    .line 111
    if-ne p3, v4, :cond_6

    .line 112
    .line 113
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 114
    .line 115
    .line 116
    move-result-wide p2

    .line 117
    iput-wide p2, p0, Lׅ/f41;->e:J

    .line 118
    .line 119
    iput p4, p0, Lׅ/f41;->A:I

    .line 120
    .line 121
    invoke-virtual {p0, p1}, Lׅ/f41;->А(I)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_6
    invoke-virtual {p0, p1}, Lׅ/f41;->y(I)V

    .line 126
    .line 127
    .line 128
    iput-wide v2, p0, Lׅ/f41;->e:J

    .line 129
    .line 130
    iput p4, p0, Lׅ/f41;->A:I

    .line 131
    .line 132
    return-void

    .line 133
    :cond_7
    const p1, 0x7f0d0099

    .line 134
    .line 135
    .line 136
    if-ne p2, p1, :cond_a

    .line 137
    .line 138
    iget p1, p0, Lׅ/f41;->H:I

    .line 139
    .line 140
    const/16 p2, 0x1840

    .line 141
    .line 142
    and-int/2addr p1, p2

    .line 143
    if-ne p1, p2, :cond_14

    .line 144
    .line 145
    const/16 p1, 0x400

    .line 146
    .line 147
    invoke-virtual {p0, p1}, Lׅ/f41;->А(I)V

    .line 148
    .line 149
    .line 150
    iget p1, p0, Lׅ/f41;->y:I

    .line 151
    .line 152
    if-gez p3, :cond_8

    .line 153
    .line 154
    const/4 p3, 0x0

    .line 155
    :cond_8
    if-lez p1, :cond_9

    .line 156
    .line 157
    int-to-double p2, p3

    .line 158
    int-to-double p4, p1

    .line 159
    div-double v0, p2, p4

    .line 160
    .line 161
    :cond_9
    iput-wide v0, p0, Lׅ/f41;->р:D

    .line 162
    .line 163
    double-to-float p1, v0

    .line 164
    invoke-interface {v5, p1, v4}, Lׅ/e41;->К(FZ)V

    .line 165
    .line 166
    .line 167
    return-void

    .line 168
    :cond_a
    const p1, 0x7f0d0096

    .line 169
    .line 170
    .line 171
    if-ne p2, p1, :cond_b

    .line 172
    .line 173
    check-cast p5, Lׅ/m22;

    .line 174
    .line 175
    invoke-virtual {p0, p5}, Lׅ/f41;->X(Lׅ/m22;)V

    .line 176
    .line 177
    .line 178
    return-void

    .line 179
    :cond_b
    const p1, 0x7f0d009e

    .line 180
    .line 181
    .line 182
    if-ne p2, p1, :cond_c

    .line 183
    .line 184
    instance-of p1, p5, Lׅ/m22;

    .line 185
    .line 186
    if-eqz p1, :cond_14

    .line 187
    .line 188
    check-cast p5, Lׅ/m22;

    .line 189
    .line 190
    iget-wide p1, p5, Lׅ/m22;->В:J

    .line 191
    .line 192
    iget-wide p3, p0, Lׅ/f41;->g:J

    .line 193
    .line 194
    cmp-long v0, p1, p3

    .line 195
    .line 196
    if-nez v0, :cond_14

    .line 197
    .line 198
    invoke-interface {v5, p5}, Lׅ/e41;->А(Lׅ/m22;)V

    .line 199
    .line 200
    .line 201
    return-void

    .line 202
    :cond_c
    const p1, 0x7f0d0187

    .line 203
    .line 204
    .line 205
    const/16 p3, 0x200

    .line 206
    .line 207
    iget-object v0, p0, Lׅ/f41;->b:Landroid/app/Activity;

    .line 208
    .line 209
    if-ne p2, p1, :cond_d

    .line 210
    .line 211
    if-ne p5, v0, :cond_14

    .line 212
    .line 213
    instance-of p1, p5, Lׅ/pm0;

    .line 214
    .line 215
    if-eqz p1, :cond_14

    .line 216
    .line 217
    check-cast p5, Lׅ/pm0;

    .line 218
    .line 219
    invoke-interface {p5}, Lׅ/pm0;->getLockScreenHelper()Lׅ/qm0;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    if-eqz p1, :cond_14

    .line 224
    .line 225
    check-cast p1, Lׅ/sm0;

    .line 226
    .line 227
    iget-boolean p1, p1, Lׅ/sm0;->K:Z

    .line 228
    .line 229
    if-eqz p1, :cond_14

    .line 230
    .line 231
    invoke-virtual {p0, p3}, Lׅ/f41;->y(I)V

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :cond_d
    const p1, 0x7f0d0186

    .line 236
    .line 237
    .line 238
    if-ne p2, p1, :cond_e

    .line 239
    .line 240
    if-ne p5, v0, :cond_14

    .line 241
    .line 242
    invoke-virtual {p0, p3}, Lׅ/f41;->А(I)V

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :cond_e
    const p1, 0x7f0d0188

    .line 247
    .line 248
    .line 249
    const/16 p3, 0x8

    .line 250
    .line 251
    if-eq p2, p1, :cond_13

    .line 252
    .line 253
    const p1, 0x7f0d0189

    .line 254
    .line 255
    .line 256
    if-ne p2, p1, :cond_f

    .line 257
    .line 258
    goto :goto_1

    .line 259
    :cond_f
    const p1, 0x7f0d0185

    .line 260
    .line 261
    .line 262
    if-ne p2, p1, :cond_10

    .line 263
    .line 264
    if-ne p5, v0, :cond_14

    .line 265
    .line 266
    invoke-virtual {p0, p3}, Lׅ/f41;->А(I)V

    .line 267
    .line 268
    .line 269
    return-void

    .line 270
    :cond_10
    const p1, 0x7f0d0053

    .line 271
    .line 272
    .line 273
    const/16 p3, 0x100

    .line 274
    .line 275
    if-ne p2, p1, :cond_11

    .line 276
    .line 277
    invoke-virtual {p0, p3}, Lׅ/f41;->А(I)V

    .line 278
    .line 279
    .line 280
    return-void

    .line 281
    :cond_11
    const p1, 0x7f0d0052

    .line 282
    .line 283
    .line 284
    if-eq p2, p1, :cond_12

    .line 285
    .line 286
    const p1, 0x7f0d0628

    .line 287
    .line 288
    .line 289
    if-eq p2, p1, :cond_12

    .line 290
    .line 291
    const p1, 0x7f0d0055

    .line 292
    .line 293
    .line 294
    if-eq p2, p1, :cond_12

    .line 295
    .line 296
    const p1, 0x7f0d0054

    .line 297
    .line 298
    .line 299
    if-ne p2, p1, :cond_14

    .line 300
    .line 301
    :cond_12
    invoke-virtual {p0, p3}, Lׅ/f41;->А(I)V

    .line 302
    .line 303
    .line 304
    return-void

    .line 305
    :cond_13
    :goto_1
    if-ne p5, v0, :cond_14

    .line 306
    .line 307
    iput-wide v2, p0, Lׅ/f41;->e:J

    .line 308
    .line 309
    iput p4, p0, Lׅ/f41;->A:I

    .line 310
    .line 311
    invoke-virtual {p0, p3}, Lׅ/f41;->y(I)V

    .line 312
    .line 313
    .line 314
    :cond_14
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
    iget-object v1, p0, Lׅ/f41;->B:Landroid/view/View;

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

.method public final x(I)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/f41;->h:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    iput-wide v0, p0, Lׅ/f41;->e:J

    .line 8
    .line 9
    const/16 v0, 0x4b

    .line 10
    .line 11
    iput v0, p0, Lׅ/f41;->A:I

    .line 12
    .line 13
    :cond_0
    if-nez p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lׅ/f41;->B:Landroid/view/View;

    .line 16
    .line 17
    invoke-interface {p1}, Lׅ/e41;->isShown()Z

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
    invoke-virtual {p0, v0}, Lׅ/f41;->y(I)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_2
    invoke-virtual {p0, v0}, Lׅ/f41;->А(I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final y(I)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/f41;->H:I

    .line 2
    .line 3
    not-int p1, p1

    .line 4
    and-int/2addr p1, v0

    .line 5
    iput p1, p0, Lׅ/f41;->H:I

    .line 6
    .line 7
    iget p1, p0, Lׅ/f41;->K:I

    .line 8
    .line 9
    if-ne v0, p1, :cond_0

    .line 10
    .line 11
    iget-boolean p1, p0, Lׅ/f41;->Р:Z

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lׅ/f41;->О:Landroid/view/Choreographer;

    .line 16
    .line 17
    invoke-virtual {p1, p0}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    iput-boolean p1, p0, Lׅ/f41;->Р:Z

    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final А(I)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/f41;->H:I

    .line 2
    .line 3
    or-int/2addr p1, v0

    .line 4
    iput p1, p0, Lׅ/f41;->H:I

    .line 5
    .line 6
    iget v1, p0, Lׅ/f41;->K:I

    .line 7
    .line 8
    if-ne p1, v1, :cond_0

    .line 9
    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    iget-boolean p1, p0, Lׅ/f41;->Р:Z

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, Lׅ/f41;->Р:Z

    .line 18
    .line 19
    iput-boolean p1, p0, Lׅ/f41;->f:Z

    .line 20
    .line 21
    iget-object p1, p0, Lׅ/f41;->О:Landroid/view/Choreographer;

    .line 22
    .line 23
    invoke-virtual {p1, p0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final В(Lׅ/rm1;ZII)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lׅ/f41;->h:Z

    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-static {p3}, Lׅ/lz1;->Х(I)Z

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
    iput-wide p1, p0, Lׅ/f41;->e:J

    .line 15
    .line 16
    const/16 p1, 0x4b

    .line 17
    .line 18
    iput p1, p0, Lׅ/f41;->A:I

    .line 19
    .line 20
    :cond_0
    const/16 p1, 0x80

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lׅ/f41;->А(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final Х(FZ)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/f41;->B:Landroid/view/View;

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/e41;->isFocused()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz p2, :cond_4

    .line 8
    .line 9
    iget p2, p0, Lׅ/f41;->H:I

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
    iget p2, p0, Lׅ/f41;->y:I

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
    iput v4, p0, Lׅ/f41;->x:I

    .line 27
    .line 28
    const/16 p1, 0x400

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lׅ/f41;->y(I)V

    .line 33
    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x0

    .line 37
    iget-object v1, p0, Lׅ/f41;->С:Lcom/maxmpz/widget/MsgBus;

    .line 38
    .line 39
    const v3, 0x7f0d00d3

    .line 40
    .line 41
    .line 42
    move-object v2, p0

    .line 43
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move-object v2, p0

    .line 48
    iget-boolean p2, v2, Lׅ/f41;->d:Z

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
    iget-wide v5, v2, Lׅ/f41;->X:J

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
    sget p2, Lׅ/y61;->А:I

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
    iput-wide v0, v2, Lׅ/f41;->X:J

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lׅ/f41;->y(I)V

    .line 76
    .line 77
    .line 78
    const/4 v5, 0x1

    .line 79
    const/4 v6, 0x0

    .line 80
    iget-object v1, v2, Lׅ/f41;->С:Lcom/maxmpz/widget/MsgBus;

    .line 81
    .line 82
    const v3, 0x7f0d00d3

    .line 83
    .line 84
    .line 85
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    :goto_0
    const/4 v5, 0x0

    .line 89
    const/4 v6, 0x0

    .line 90
    iget-object v1, v2, Lׅ/f41;->о:Lcom/maxmpz/widget/MsgBus;

    .line 91
    .line 92
    const v3, 0x7f0d00ee

    .line 93
    .line 94
    .line 95
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_4
    return-void
.end method

.method public final х()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/f41;->O:Lׅ/mm1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast v0, Lׅ/rm1;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lׅ/rm1;->l(Lׅ/em1;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lׅ/f41;->O:Lׅ/mm1;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/f41;->o:Lcom/maxmpz/widget/StateBus;

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lׅ/f41;->о:Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lׅ/f41;->с:Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    invoke-virtual {p0, v0}, Lׅ/f41;->y(I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
