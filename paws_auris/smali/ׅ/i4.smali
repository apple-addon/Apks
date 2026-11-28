.class public final Lׅ/i4;
.super Lׅ/p90;
.source "_"


# instance fields
.field public final O:Lkotlin/jvm/functions/Function0;


# direct methods
.method public constructor <init>(Landroid/view/View;FLkotlin/jvm/functions/Function0;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Lׅ/h4;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p1, v2}, Lׅ/h4;-><init>(Landroid/view/View;I)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, v0, p2, v1}, Lׅ/p90;-><init>(FFLkotlin/jvm/functions/Function1;)V

    .line 12
    .line 13
    .line 14
    iput-object p3, p0, Lׅ/i4;->O:Lkotlin/jvm/functions/Function0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final А(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lׅ/p90;->А(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/i4;->O:Lkotlin/jvm/functions/Function0;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lkotlin/Unit;

    .line 13
    .line 14
    :cond_0
    return-void
.end method
