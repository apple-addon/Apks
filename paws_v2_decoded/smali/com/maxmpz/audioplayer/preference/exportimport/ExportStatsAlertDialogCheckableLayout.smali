.class public final Lcom/maxmpz/audioplayer/preference/exportimport/ExportStatsAlertDialogCheckableLayout;
.super Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;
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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/preference/exportimport/ExportStatsAlertDialogCheckableLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/preference/exportimport/ExportStatsAlertDialogCheckableLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/preference/exportimport/ExportStatsAlertDialogCheckableLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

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
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/preference/exportimport/ExportStatsAlertDialogCheckableLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final q0(ILjava/lang/CharSequence;Lׅ/d31;ZZ)V
    .locals 6

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x1

    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move v5, p5

    .line 7
    invoke-super/range {v0 .. v5}, Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;->q0(ILjava/lang/CharSequence;Lׅ/d31;ZZ)V

    .line 8
    .line 9
    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    iget-object p1, p3, Lׅ/d31;->B:Ljava/lang/CharSequence;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    const-string p2, "null cannot be cast to non-null type com.maxmpz.widget.player.BusStatusText"

    .line 17
    .line 18
    if-eqz p1, :cond_3

    .line 19
    .line 20
    iget-object p1, p3, Lׅ/d31;->B:Ljava/lang/CharSequence;

    .line 21
    .line 22
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/16 p3, 0xa

    .line 27
    .line 28
    invoke-static {p3}, Lkotlin/text/CharsKt;->В(I)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1, p3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    iget-object p3, v0, Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;->v:Landroid/view/View;

    .line 36
    .line 37
    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    check-cast p3, Lcom/maxmpz/widget/player/BusStatusText;

    .line 41
    .line 42
    iget-object p2, p3, Lcom/maxmpz/widget/player/BusStatusText;->w0:Lׅ/mi;

    .line 43
    .line 44
    iput p1, p2, Lׅ/mi;->Р:I

    .line 45
    .line 46
    iput p1, p2, Lׅ/mi;->K:I

    .line 47
    .line 48
    iget-boolean p1, p2, Lׅ/mi;->A:Z

    .line 49
    .line 50
    if-nez p1, :cond_2

    .line 51
    .line 52
    iget-object p1, p2, Lׅ/mi;->B:Lcom/maxmpz/widget/base/FastTextView;

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    return-void

    .line 62
    :cond_2
    :goto_1
    invoke-virtual {p2}, Lׅ/mi;->A()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    iget-object p1, v0, Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;->v:Landroid/view/View;

    .line 67
    .line 68
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    check-cast p1, Lcom/maxmpz/widget/player/BusStatusText;

    .line 72
    .line 73
    iget-object p2, p1, Lcom/maxmpz/widget/player/BusStatusText;->w0:Lׅ/mi;

    .line 74
    .line 75
    const/4 p3, 0x0

    .line 76
    iput p3, p2, Lׅ/mi;->Р:I

    .line 77
    .line 78
    iput p3, p2, Lׅ/mi;->K:I

    .line 79
    .line 80
    const-string p2, ""

    .line 81
    .line 82
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method
