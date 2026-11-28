.class public final Lcom/maxmpz/audioplayer/widget/ListSearchEditText;
.super Lׅ/pl0;
.source "_"


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/ListSearchEditText;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/ListSearchEditText;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 3
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/ListSearchEditText;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/pl0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 5
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/widget/ListSearchEditText;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/pl0;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/pl0;->O:Lcom/maxmpz/widget/StateBus;

    .line 5
    .line 6
    iget-boolean v1, p0, Lׅ/pl0;->с:Z

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    const v1, 0x7f0d04e2

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const v1, 0x7f0d0054

    .line 18
    .line 19
    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widget/ListSearchEditText;->х(Z)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0174

    .line 2
    .line 3
    .line 4
    if-eq p2, p1, :cond_7

    .line 5
    .line 6
    const p1, 0x7f0d0160

    .line 7
    .line 8
    .line 9
    if-ne p2, p1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const p1, 0x7f0d0055

    .line 13
    .line 14
    .line 15
    const/4 p4, 0x0

    .line 16
    if-eq p2, p1, :cond_6

    .line 17
    .line 18
    const p1, 0x7f0d0052

    .line 19
    .line 20
    .line 21
    if-eq p2, p1, :cond_6

    .line 22
    .line 23
    const p1, 0x7f0d0628

    .line 24
    .line 25
    .line 26
    if-eq p2, p1, :cond_6

    .line 27
    .line 28
    const p1, 0x7f0d0053

    .line 29
    .line 30
    .line 31
    if-ne p2, p1, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const p1, 0x7f0d0054

    .line 35
    .line 36
    .line 37
    const/4 p5, 0x1

    .line 38
    if-ne p2, p1, :cond_3

    .line 39
    .line 40
    iget-boolean p1, p0, Lׅ/pl0;->с:Z

    .line 41
    .line 42
    if-nez p1, :cond_8

    .line 43
    .line 44
    if-ne p3, p5, :cond_2

    .line 45
    .line 46
    const/4 p4, 0x1

    .line 47
    :cond_2
    invoke-virtual {p0, p4}, Lcom/maxmpz/audioplayer/widget/ListSearchEditText;->х(Z)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    const p1, 0x7f0d004f

    .line 52
    .line 53
    .line 54
    if-ne p2, p1, :cond_5

    .line 55
    .line 56
    iget-boolean p1, p0, Lׅ/pl0;->с:Z

    .line 57
    .line 58
    if-nez p1, :cond_4

    .line 59
    .line 60
    invoke-virtual {p0, p5}, Lcom/maxmpz/audioplayer/widget/ListSearchEditText;->х(Z)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_4
    iget-boolean p1, p0, Lׅ/pl0;->c:Z

    .line 65
    .line 66
    if-nez p1, :cond_8

    .line 67
    .line 68
    invoke-virtual {p0}, Lׅ/pl0;->B()V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_5
    const p1, 0x7f0d0161

    .line 73
    .line 74
    .line 75
    if-ne p2, p1, :cond_8

    .line 76
    .line 77
    iget-boolean p1, p0, Lׅ/pl0;->с:Z

    .line 78
    .line 79
    if-eqz p1, :cond_8

    .line 80
    .line 81
    if-ne p3, p5, :cond_8

    .line 82
    .line 83
    invoke-virtual {p0}, Lׅ/pl0;->А()V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_6
    :goto_0
    iget-boolean p1, p0, Lׅ/pl0;->с:Z

    .line 88
    .line 89
    if-eqz p1, :cond_8

    .line 90
    .line 91
    invoke-virtual {p0}, Lׅ/pl0;->А()V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lׅ/pl0;->О:Lcom/maxmpz/widget/MsgBus;

    .line 95
    .line 96
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 97
    .line 98
    .line 99
    iput-boolean p4, p0, Lׅ/pl0;->с:Z

    .line 100
    .line 101
    return-void

    .line 102
    :cond_7
    :goto_1
    iget-boolean p1, p0, Lׅ/pl0;->с:Z

    .line 103
    .line 104
    if-eqz p1, :cond_8

    .line 105
    .line 106
    invoke-virtual {p0}, Lׅ/pl0;->A()V

    .line 107
    .line 108
    .line 109
    :cond_8
    return-void
.end method

.method public final х(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/pl0;->с:Z

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/pl0;->О:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/pl0;->A()V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lׅ/pl0;->B()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
