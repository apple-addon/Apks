.class public final Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;
.super Lׅ/ol0;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public D:Lcom/maxmpz/widget/MsgBus;

.field public E:Lcom/maxmpz/widget/MsgBus;

.field public F:Z

.field public G:Lcom/maxmpz/widget/base/FastCheckBox;

.field public I:I

.field public J:I

.field public final v:Lׅ/bf1;

.field public w:Lcom/maxmpz/widget/StateBus;

.field public z:Lcom/maxmpz/widget/MsgBus;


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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/ol0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    sget-object p2, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->w:Lcom/maxmpz/widget/StateBus;

    .line 6
    sget-object p2, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->z:Lcom/maxmpz/widget/MsgBus;

    .line 7
    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->D:Lcom/maxmpz/widget/MsgBus;

    .line 8
    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->E:Lcom/maxmpz/widget/MsgBus;

    .line 9
    instance-of p2, p1, Landroid/app/Application;

    if-nez p2, :cond_0

    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    .line 11
    :cond_0
    const-string p2, "RestLibrary"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lׅ/bf1;

    if-eqz p1, :cond_1

    .line 12
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->v:Lׅ/bf1;

    const/16 p1, 0x8

    .line 13
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    return-void

    .line 14
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1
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

    .line 15
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Lׅ/ol0;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const v2, 0x7f0d0208

    .line 17
    .line 18
    .line 19
    invoke-interface {v1, v2}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->w:Lcom/maxmpz/widget/StateBus;

    .line 24
    .line 25
    invoke-interface {v1}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->z:Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    invoke-interface {v0}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const v1, 0x7f0d015d

    .line 36
    .line 37
    .line 38
    invoke-interface {v0, v1}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->D:Lcom/maxmpz/widget/MsgBus;

    .line 47
    .line 48
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const v2, 0x7f0d015b

    .line 56
    .line 57
    .line 58
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->E:Lcom/maxmpz/widget/MsgBus;

    .line 63
    .line 64
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->F:Z

    .line 65
    .line 66
    if-nez v1, :cond_0

    .line 67
    .line 68
    const v1, 0x7f0d04e2

    .line 69
    .line 70
    .line 71
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    const v1, 0x7f0d0054

    .line 76
    .line 77
    .line 78
    if-ne v0, v1, :cond_0

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->y1()V

    .line 81
    .line 82
    .line 83
    const/4 v0, 0x1

    .line 84
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->F:Z

    .line 85
    .line 86
    :cond_0
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0049

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->F:Z

    .line 7
    .line 8
    if-eqz p1, :cond_4

    .line 9
    .line 10
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->v:Lׅ/bf1;

    .line 11
    .line 12
    invoke-virtual {p1}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p5, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_4

    .line 21
    .line 22
    const/4 p1, 0x4

    .line 23
    if-ne p3, p1, :cond_4

    .line 24
    .line 25
    iget p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->J:I

    .line 26
    .line 27
    sget-object p2, Lׅ/n20;->H:Lׅ/yf0;

    .line 28
    .line 29
    iget p2, p2, Lׅ/zf0;->А:I

    .line 30
    .line 31
    if-eq p1, p2, :cond_4

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->z1()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    const p1, 0x7f0d0055

    .line 38
    .line 39
    .line 40
    const/4 p3, 0x0

    .line 41
    if-eq p2, p1, :cond_3

    .line 42
    .line 43
    const p1, 0x7f0d0052

    .line 44
    .line 45
    .line 46
    if-eq p2, p1, :cond_3

    .line 47
    .line 48
    const p1, 0x7f0d0053

    .line 49
    .line 50
    .line 51
    if-eq p2, p1, :cond_3

    .line 52
    .line 53
    const p1, 0x7f0d0628

    .line 54
    .line 55
    .line 56
    if-ne p2, p1, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const p1, 0x7f0d0054

    .line 60
    .line 61
    .line 62
    if-ne p2, p1, :cond_2

    .line 63
    .line 64
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->F:Z

    .line 65
    .line 66
    if-nez p1, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->y1()V

    .line 69
    .line 70
    .line 71
    const/4 p1, 0x1

    .line 72
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->F:Z

    .line 73
    .line 74
    return-void

    .line 75
    :cond_2
    const p1, 0x7f0d04ef

    .line 76
    .line 77
    .line 78
    if-ne p2, p1, :cond_4

    .line 79
    .line 80
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->F:Z

    .line 81
    .line 82
    if-eqz p1, :cond_4

    .line 83
    .line 84
    invoke-virtual {p0, p3}, Landroid/view/View;->setVisibility(I)V

    .line 85
    .line 86
    .line 87
    const/high16 p1, 0x3f800000    # 1.0f

    .line 88
    .line 89
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 90
    .line 91
    .line 92
    const p1, 0x7f0d0032

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const-string p2, "null cannot be cast to non-null type com.maxmpz.widget.base.SceneParams.CapturedSceneParams"

    .line 100
    .line 101
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    check-cast p1, Lׅ/nm1;

    .line 105
    .line 106
    invoke-virtual {p1, p3}, Lׅ/nm1;->А(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->z1()V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_3
    :goto_0
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->F:Z

    .line 114
    .line 115
    if-eqz p1, :cond_4

    .line 116
    .line 117
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->z:Lcom/maxmpz/widget/MsgBus;

    .line 118
    .line 119
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->E:Lcom/maxmpz/widget/MsgBus;

    .line 123
    .line 124
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 125
    .line 126
    .line 127
    iput-boolean p3, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->F:Z

    .line 128
    .line 129
    :cond_4
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->D:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->D:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->z:Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->z:Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    sget-object v1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 18
    .line 19
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->w:Lcom/maxmpz/widget/StateBus;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->E:Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    invoke-super {p0}, Lׅ/ol0;->onDetachedFromWindow()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final v1()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->v:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lׅ/yh1;->w1()[Lׅ/ai1;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lׅ/n20;->H:Lׅ/yf0;

    .line 12
    .line 13
    iget v1, v1, Lׅ/zf0;->А:I

    .line 14
    .line 15
    array-length v2, v0

    .line 16
    const/4 v3, 0x1

    .line 17
    shl-int v2, v3, v2

    .line 18
    .line 19
    sub-int/2addr v2, v3

    .line 20
    iput v2, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->I:I

    .line 21
    .line 22
    const/4 v2, -0x1

    .line 23
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const v3, 0x7f080941

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v3, v2}, Lׅ/ol0;->u1(ILjava/lang/Integer;)Lcom/maxmpz/widget/base/FastCheckBox;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iput-object v2, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->G:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 35
    .line 36
    array-length v2, v0

    .line 37
    const/4 v3, 0x0

    .line 38
    :goto_0
    if-ge v3, v2, :cond_0

    .line 39
    .line 40
    aget-object v4, v0, v3

    .line 41
    .line 42
    const-string v5, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity"

    .line 43
    .line 44
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast v4, Lׅ/rg1;

    .line 48
    .line 49
    invoke-interface {v4}, Lׅ/ae1;->E0()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {p0, v4, v5}, Lׅ/ol0;->u1(ILjava/lang/Integer;)Lcom/maxmpz/widget/base/FastCheckBox;

    .line 58
    .line 59
    .line 60
    add-int/lit8 v3, v3, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    iput v1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->J:I

    .line 64
    .line 65
    return-void
.end method

.method public final w1(Lcom/maxmpz/widget/base/FastCheckBox;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->G:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->x1(Lcom/maxmpz/widget/base/FastCheckBox;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {p1, v0, v1}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->G:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v2, v1, v1}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-ltz v2, :cond_3

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    :goto_0
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    instance-of v5, v4, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 37
    .line 38
    if-eqz v5, :cond_2

    .line 39
    .line 40
    iget-object v5, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->G:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 41
    .line 42
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-nez v5, :cond_2

    .line 47
    .line 48
    invoke-virtual {v4, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-nez v5, :cond_2

    .line 53
    .line 54
    check-cast v4, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 55
    .line 56
    invoke-virtual {v4, v1, v1}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 57
    .line 58
    .line 59
    :cond_2
    if-eq v3, v2, :cond_3

    .line 60
    .line 61
    add-int/lit8 v3, v3, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    sget-object v1, Lׅ/n20;->H:Lׅ/yf0;

    .line 65
    .line 66
    iget v2, v1, Lׅ/zf0;->А:I

    .line 67
    .line 68
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const-string v3, "null cannot be cast to non-null type kotlin.Int"

    .line 73
    .line 74
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    check-cast p1, Ljava/lang/Integer;

    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    shl-int p1, v0, p1

    .line 84
    .line 85
    if-eq v2, p1, :cond_4

    .line 86
    .line 87
    invoke-virtual {v1, p1}, Lׅ/zf0;->у(I)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->v:Lׅ/bf1;

    .line 91
    .line 92
    invoke-virtual {v0}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const v1, 0x7f0d015b

    .line 101
    .line 102
    .line 103
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    const v3, 0x7f0d0049

    .line 108
    .line 109
    .line 110
    const/4 v5, 0x0

    .line 111
    const/4 v4, 0x4

    .line 112
    move-object v2, p0

    .line 113
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_4
    move-object v2, p0

    .line 118
    :goto_1
    iput p1, v2, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->J:I

    .line 119
    .line 120
    return-void
.end method

.method public final x1(Lcom/maxmpz/widget/base/FastCheckBox;)V
    .locals 8

    .line 1
    sget-object v0, Lׅ/n20;->H:Lׅ/yf0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->G:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 6
    .line 7
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget v1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->I:I

    .line 16
    .line 17
    invoke-virtual {p1, v3, v2}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-ltz v4, :cond_4

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    :goto_0
    invoke-virtual {p0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    instance-of v7, v6, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 32
    .line 33
    if-eqz v7, :cond_0

    .line 34
    .line 35
    invoke-virtual {v6, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    if-nez v7, :cond_0

    .line 40
    .line 41
    check-cast v6, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 42
    .line 43
    invoke-virtual {v6, v3, v2}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 44
    .line 45
    .line 46
    :cond_0
    if-eq v5, v4, :cond_4

    .line 47
    .line 48
    add-int/lit8 v5, v5, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const-string v4, "null cannot be cast to non-null type kotlin.Int"

    .line 56
    .line 57
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    check-cast v1, Ljava/lang/Integer;

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    shl-int v1, v3, v1

    .line 67
    .line 68
    iget-boolean p1, p1, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 69
    .line 70
    if-eqz p1, :cond_2

    .line 71
    .line 72
    or-int p1, v0, v1

    .line 73
    .line 74
    :goto_1
    move v1, p1

    .line 75
    goto :goto_2

    .line 76
    :cond_2
    not-int p1, v1

    .line 77
    and-int/2addr p1, v0

    .line 78
    goto :goto_1

    .line 79
    :goto_2
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->G:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 80
    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    iget v4, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->I:I

    .line 84
    .line 85
    and-int v5, v1, v4

    .line 86
    .line 87
    if-ne v5, v4, :cond_3

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_3
    const/4 v3, 0x0

    .line 91
    :goto_3
    invoke-virtual {p1, v3, v2}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 92
    .line 93
    .line 94
    :cond_4
    if-eq v0, v1, :cond_5

    .line 95
    .line 96
    sget-object p1, Lׅ/n20;->H:Lׅ/yf0;

    .line 97
    .line 98
    invoke-virtual {p1, v1}, Lׅ/zf0;->у(I)V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->v:Lׅ/bf1;

    .line 102
    .line 103
    invoke-virtual {p1}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const v0, 0x7f0d015b

    .line 112
    .line 113
    .line 114
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    const v4, 0x7f0d0049

    .line 119
    .line 120
    .line 121
    const/4 v6, 0x0

    .line 122
    const/4 v5, 0x4

    .line 123
    move-object v3, p0

    .line 124
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_5
    move-object v3, p0

    .line 129
    :goto_4
    iput v1, v3, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->J:I

    .line 130
    .line 131
    return-void
.end method

.method public final y1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->z:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->E:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->w:Lcom/maxmpz/widget/StateBus;

    .line 12
    .line 13
    const v1, 0x7f0d03bd

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "null cannot be cast to non-null type com.maxmpz.widget.base.SceneParams.CapturedSceneParams"

    .line 21
    .line 22
    const v2, 0x7f0d0032

    .line 23
    .line 24
    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    const/high16 v3, 0x3f800000    # 1.0f

    .line 32
    .line 33
    invoke-virtual {p0, v3}, Landroid/view/View;->setAlpha(F)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    check-cast v2, Lׅ/nm1;

    .line 44
    .line 45
    invoke-virtual {v2, v0}, Lׅ/nm1;->А(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->z1()V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/16 v0, 0x8

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    check-cast v2, Lׅ/nm1;

    .line 65
    .line 66
    invoke-virtual {v2, v0}, Lׅ/nm1;->А(I)V

    .line 67
    .line 68
    .line 69
    :goto_0
    return-void
.end method

.method public final z1()V
    .locals 8

    .line 1
    sget-object v0, Lׅ/n20;->H:Lׅ/yf0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->G:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    iget v5, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->I:I

    .line 16
    .line 17
    and-int v6, v0, v5

    .line 18
    .line 19
    if-ne v6, v5, :cond_0

    .line 20
    .line 21
    const/4 v5, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v5, 0x0

    .line 24
    :goto_0
    invoke-virtual {v2, v5, v4}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 25
    .line 26
    .line 27
    :cond_1
    if-ltz v1, :cond_4

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    :goto_1
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    instance-of v6, v5, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 35
    .line 36
    if-eqz v6, :cond_3

    .line 37
    .line 38
    iget-object v6, p0, Lcom/maxmpz/audioplayer/widget/ListSearchCatsLayout;->G:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 39
    .line 40
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-nez v6, :cond_3

    .line 45
    .line 46
    check-cast v5, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 47
    .line 48
    invoke-virtual {v5}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    const-string v7, "null cannot be cast to non-null type kotlin.Int"

    .line 53
    .line 54
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    check-cast v6, Ljava/lang/Integer;

    .line 58
    .line 59
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    shl-int v6, v3, v6

    .line 64
    .line 65
    and-int/2addr v6, v0

    .line 66
    if-eqz v6, :cond_2

    .line 67
    .line 68
    const/4 v6, 0x1

    .line 69
    goto :goto_2

    .line 70
    :cond_2
    const/4 v6, 0x0

    .line 71
    :goto_2
    invoke-virtual {v5, v6, v4}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 72
    .line 73
    .line 74
    :cond_3
    if-eq v2, v1, :cond_4

    .line 75
    .line 76
    add-int/lit8 v2, v2, 0x1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_4
    return-void
.end method
