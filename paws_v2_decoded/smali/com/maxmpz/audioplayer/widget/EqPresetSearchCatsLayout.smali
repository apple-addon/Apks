.class public final Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;
.super Lׅ/ol0;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public v:Lcom/maxmpz/widget/base/FastCheckBox;

.field public w:Lcom/maxmpz/widget/base/FastCheckBox;

.field public z:I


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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/ol0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p1, -0x1

    .line 5
    iput p1, p0, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->z:I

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

    .line 6
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final A1()V
    .locals 7

    .line 1
    sget-object v0, Lׅ/n20;->P:Lׅ/yx1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    :cond_0
    const/16 v1, 0x2c

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-static {v1, v0, v2, v3}, Lcom/maxmpz/utils/TUtils;->B(CLjava/lang/String;IZ)Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-ltz v1, :cond_2

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    :goto_0
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    instance-of v5, v4, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 30
    .line 31
    if-eqz v5, :cond_1

    .line 32
    .line 33
    check-cast v4, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 34
    .line 35
    invoke-virtual {v4}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    instance-of v6, v5, Ljava/lang/String;

    .line 40
    .line 41
    if-eqz v6, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    invoke-virtual {v4, v5, v2}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4}, Lcom/maxmpz/widget/base/FastTextView;->jumpDrawablesToCurrentState()V

    .line 51
    .line 52
    .line 53
    :cond_1
    if-eq v3, v1, :cond_2

    .line 54
    .line 55
    add-int/lit8 v3, v3, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->y1()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Lׅ/ol0;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d058d

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->v:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 14
    .line 15
    const v0, 0x7f0d0671

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->w:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->A1()V

    .line 27
    .line 28
    .line 29
    const-class v0, Lׅ/c2;

    .line 30
    .line 31
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->p(Landroid/view/View;Ljava/lang/Class;)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lׅ/c2;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    check-cast v0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;

    .line 40
    .line 41
    iget-object v0, v0, Lׅ/be;->i0:Lׅ/ae;

    .line 42
    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 v0, -0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/4 v0, 0x0

    .line 53
    :goto_0
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->z:I

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    sget-object v0, Lcom/maxmpz/widget/MsgBusHelper;->INSTANCE:Lcom/maxmpz/widget/MsgBusHelper;

    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iget v2, p0, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->z:I

    .line 64
    .line 65
    invoke-virtual {v0, v1, v2, p0}, Lcom/maxmpz/widget/MsgBusHelper;->subscribe(Landroid/content/Context;ILcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 66
    .line 67
    .line 68
    :cond_2
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d050b

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    const-string p1, "g/user,g/built_in,g/auto_eq,t/graphic,t/parametric"

    .line 7
    .line 8
    sget-object p2, Lׅ/n20;->P:Lׅ/yx1;

    .line 9
    .line 10
    invoke-virtual {p2, p1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->A1()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->z1()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->z:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v1, p0, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->z:I

    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-super {p0}, Lׅ/ol0;->onDetachedFromWindow()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final v1()V
    .locals 0

    .line 1
    return-void
.end method

.method public final w1(Lcom/maxmpz/widget/base/FastCheckBox;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p1, v0, v1}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v2, "null cannot be cast to non-null type kotlin.String"

    .line 11
    .line 12
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast v0, Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-ltz v2, :cond_1

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    :goto_0
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    instance-of v5, v4, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 33
    .line 34
    if-eqz v5, :cond_0

    .line 35
    .line 36
    invoke-virtual {v4, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-nez v5, :cond_0

    .line 41
    .line 42
    check-cast v4, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 43
    .line 44
    invoke-virtual {v4}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    instance-of v6, v5, Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v6, :cond_0

    .line 51
    .line 52
    check-cast v5, Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {v5, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_0

    .line 59
    .line 60
    invoke-virtual {v4, v1, v1}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 61
    .line 62
    .line 63
    :cond_0
    if-eq v3, v2, :cond_1

    .line 64
    .line 65
    add-int/lit8 v3, v3, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->z1()V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final x1(Lcom/maxmpz/widget/base/FastCheckBox;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->z1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final y1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->v:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-boolean v0, v0, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->w:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-boolean v0, v0, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 16
    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    sget-object v0, Lׅ/n20;->P:Lׅ/yx1;

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 23
    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    const-string v0, ""

    .line 27
    .line 28
    :cond_2
    const/16 v2, 0x2c

    .line 29
    .line 30
    const/4 v3, -0x1

    .line 31
    invoke-static {v2, v0, v3, v1}, Lcom/maxmpz/utils/TUtils;->B(CLjava/lang/String;IZ)Ljava/util/ArrayList;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const-string v2, "t/parametric"

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/4 v2, 0x0

    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->w:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 45
    .line 46
    if-eqz v0, :cond_4

    .line 47
    .line 48
    invoke-virtual {v0, v1, v2}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->v:Lcom/maxmpz/widget/base/FastCheckBox;

    .line 53
    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    invoke-virtual {v0, v1, v2}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 57
    .line 58
    .line 59
    :cond_4
    :goto_0
    return-void
.end method

.method public final z1()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/EqPresetSearchCatsLayout;->y1()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-ltz v1, :cond_1

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    instance-of v5, v4, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 22
    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    check-cast v4, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 26
    .line 27
    iget-boolean v5, v4, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 28
    .line 29
    if-eqz v5, :cond_0

    .line 30
    .line 31
    invoke-virtual {v4}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    instance-of v5, v4, Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    check-cast v4, Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const/16 v4, 0x2c

    .line 45
    .line 46
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    :cond_0
    if-eq v3, v1, :cond_1

    .line 50
    .line 51
    add-int/lit8 v3, v3, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sget-object v1, Lׅ/n20;->P:Lׅ/yx1;

    .line 59
    .line 60
    iget-object v3, v1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-nez v3, :cond_4

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sget-object v0, Lׅ/n20;->INSTANCE:Lׅ/n20;

    .line 72
    .line 73
    invoke-virtual {v0, v2}, Lׅ/m30;->c(Z)V

    .line 74
    .line 75
    .line 76
    const-class v0, Lׅ/c2;

    .line 77
    .line 78
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->p(Landroid/view/View;Ljava/lang/Class;)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Lׅ/c2;

    .line 83
    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    check-cast v0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;

    .line 87
    .line 88
    iget-object v0, v0, Lׅ/be;->i0:Lׅ/ae;

    .line 89
    .line 90
    if-eqz v0, :cond_2

    .line 91
    .line 92
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    goto :goto_1

    .line 97
    :cond_2
    const/4 v0, -0x1

    .line 98
    goto :goto_1

    .line 99
    :cond_3
    const/4 v0, 0x0

    .line 100
    :goto_1
    if-eqz v0, :cond_4

    .line 101
    .line 102
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-static {v1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const v1, 0x7f0d051f

    .line 111
    .line 112
    .line 113
    const/4 v3, 0x0

    .line 114
    invoke-interface {v0, v1, v2, v2, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_4
    return-void
.end method
