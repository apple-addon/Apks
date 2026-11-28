.class public final Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;
.super Lׅ/vz1;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static final synthetic S:I


# instance fields
.field public M:Lcom/maxmpz/widget/MsgBus;

.field public N:Lcom/maxmpz/widget/StateBus;

.field public Q:[Ljava/lang/String;

.field public final R:Ljava/util/ArrayList;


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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/vz1;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->M:Lcom/maxmpz/widget/MsgBus;

    .line 6
    sget-object p1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->N:Lcom/maxmpz/widget/StateBus;

    .line 7
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->R:Ljava/util/ArrayList;

    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lׅ/vz1;->E:Z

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

    .line 9
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/vz1;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x7f0d015d

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->N:Lcom/maxmpz/widget/StateBus;

    .line 16
    .line 17
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->M:Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->y1()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0644

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->y1()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final onClick(Landroid/view/View;)V
    .locals 9

    .line 1
    instance-of v0, p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->Q:[Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v0, :cond_4

    .line 9
    .line 10
    array-length v1, v0

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_1
    array-length v1, v0

    .line 15
    div-int/lit8 v1, v1, 0x2

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    :goto_0
    if-ge v2, v1, :cond_3

    .line 19
    .line 20
    mul-int/lit8 v3, v2, 0x2

    .line 21
    .line 22
    add-int/lit8 v4, v3, 0x1

    .line 23
    .line 24
    aget-object v4, v0, v4

    .line 25
    .line 26
    move-object v5, p1

    .line 27
    check-cast v5, Lcom/maxmpz/widget/base/FastTextView;

    .line 28
    .line 29
    iget-object v5, v5, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 30
    .line 31
    invoke-static {v5}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-static {v5, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    aget-object v3, v0, v3

    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-lez v4, :cond_2

    .line 48
    .line 49
    new-instance v4, Lׅ/ka;

    .line 50
    .line 51
    const/16 v5, 0x14

    .line 52
    .line 53
    invoke-direct {v4, p0, v5, v3}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget v3, p0, Lׅ/vz1;->J:I

    .line 57
    .line 58
    int-to-long v5, v3

    .line 59
    const-wide/16 v7, 0x0

    .line 60
    .line 61
    invoke-static {v7, v8, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 62
    .line 63
    .line 64
    move-result-wide v5

    .line 65
    invoke-virtual {p0, v4, v5, v6}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 66
    .line 67
    .line 68
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    invoke-static {p1}, Lׅ/ww0;->b(Landroid/view/View;)Z

    .line 72
    .line 73
    .line 74
    :cond_4
    :goto_1
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->M:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->M:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->N:Lcom/maxmpz/widget/StateBus;

    .line 13
    .line 14
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final y1()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->N:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    const v1, 0x7f0d06dc

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, [Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->Q:[Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v2}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-nez v3, :cond_7

    .line 23
    .line 24
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->R:Ljava/util/ArrayList;

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    array-length v2, v2

    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v3}, Lׅ/vz1;->v1(Ljava/util/ArrayList;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    const/4 v2, 0x0

    .line 39
    if-eqz v0, :cond_6

    .line 40
    .line 41
    array-length v4, v0

    .line 42
    if-nez v4, :cond_2

    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_2
    array-length v4, v0

    .line 46
    div-int/lit8 v4, v4, 0x2

    .line 47
    .line 48
    const/4 v5, 0x0

    .line 49
    const/4 v6, 0x0

    .line 50
    :goto_1
    if-ge v6, v4, :cond_5

    .line 51
    .line 52
    mul-int/lit8 v7, v6, 0x2

    .line 53
    .line 54
    aget-object v8, v0, v7

    .line 55
    .line 56
    add-int/lit8 v7, v7, 0x1

    .line 57
    .line 58
    aget-object v7, v0, v7

    .line 59
    .line 60
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    if-lez v8, :cond_4

    .line 65
    .line 66
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 67
    .line 68
    .line 69
    move-result v8

    .line 70
    if-lez v8, :cond_4

    .line 71
    .line 72
    const-string v8, "<this>"

    .line 73
    .line 74
    invoke-static {v3, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    if-eqz v8, :cond_3

    .line 82
    .line 83
    move-object v8, v2

    .line 84
    goto :goto_2

    .line 85
    :cond_3
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    :goto_2
    check-cast v8, Landroid/view/View;

    .line 90
    .line 91
    invoke-virtual {p0, v1, v8, v7, v5}, Lׅ/vz1;->u1(Landroid/content/Context;Landroid/view/View;Ljava/lang/String;Z)Lׅ/uz1;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    invoke-virtual {v7, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 96
    .line 97
    .line 98
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, [Ljava/lang/String;

    .line 106
    .line 107
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->Q:[Ljava/lang/String;

    .line 108
    .line 109
    return-void

    .line 110
    :cond_6
    :goto_3
    iput-object v2, p0, Lcom/maxmpz/audioplayer/widget/NavExtSettingsTags;->Q:[Ljava/lang/String;

    .line 111
    .line 112
    :cond_7
    return-void
.end method
