.class public final synthetic Lׅ/f4;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Landroid/view/View;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/f4;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/f4;->A:Landroid/view/View;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lׅ/f4;->B:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const-string v2, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayoutParams"

    .line 5
    .line 6
    sget-object v3, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 7
    .line 8
    iget-object v4, p0, Lׅ/f4;->A:Landroid/view/View;

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast p1, Lׅ/nm1;

    .line 14
    .line 15
    sget v0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->k0:I

    .line 16
    .line 17
    new-instance v0, Lׅ/f30;

    .line 18
    .line 19
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast v4, Lׅ/f30;

    .line 27
    .line 28
    invoke-direct {v0, v4}, Lׅ/f30;-><init>(Lׅ/f30;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p1, Lׅ/nm1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 32
    .line 33
    const v0, 0x7f0d0725

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lׅ/nm1;->B(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v1}, Lׅ/nm1;->В(I)V

    .line 40
    .line 41
    .line 42
    return-object v3

    .line 43
    :pswitch_0
    check-cast p1, Lׅ/nm1;

    .line 44
    .line 45
    sget v0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->k0:I

    .line 46
    .line 47
    new-instance v0, Lׅ/f30;

    .line 48
    .line 49
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    check-cast v4, Lׅ/f30;

    .line 57
    .line 58
    invoke-direct {v0, v4}, Lׅ/f30;-><init>(Lׅ/f30;)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p1, Lׅ/nm1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 62
    .line 63
    const v0, 0x7f0d0291

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v0}, Lׅ/nm1;->B(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v1}, Lׅ/nm1;->В(I)V

    .line 70
    .line 71
    .line 72
    return-object v3

    .line 73
    :pswitch_1
    check-cast p1, Ljava/lang/Float;

    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    invoke-virtual {v4, p1}, Landroid/view/View;->setAlpha(F)V

    .line 80
    .line 81
    .line 82
    return-object v3

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
