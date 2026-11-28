.class public final synthetic Lׅ/by1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Lׅ/dy1;

.field public final synthetic B:I

.field public final synthetic X:Lcom/maxmpz/widget/player/SubAAButtonsLayout;


# direct methods
.method public synthetic constructor <init>(Lׅ/dy1;Lcom/maxmpz/widget/player/SubAAButtonsLayout;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/by1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/by1;->A:Lׅ/dy1;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/by1;->X:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/by1;->B:I

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/by1;->X:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/by1;->A:Lׅ/dy1;

    .line 8
    .line 9
    check-cast p1, Ljava/lang/Float;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    packed-switch v0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    sget v0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->k0:I

    .line 19
    .line 20
    iput p1, v3, Lׅ/dy1;->х:F

    .line 21
    .line 22
    invoke-virtual {v2}, Landroid/view/View;->invalidate()V

    .line 23
    .line 24
    .line 25
    return-object v1

    .line 26
    :pswitch_0
    sget v0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->k0:I

    .line 27
    .line 28
    iput p1, v3, Lׅ/dy1;->х:F

    .line 29
    .line 30
    invoke-virtual {v2}, Landroid/view/View;->invalidate()V

    .line 31
    .line 32
    .line 33
    return-object v1

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
