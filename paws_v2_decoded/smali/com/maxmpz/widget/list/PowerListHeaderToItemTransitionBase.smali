.class public abstract Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;
.super Lcom/maxmpz/widget/list/PowerListTransitionBase;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/list/TransType$TransTypeHeaderToItem;
.implements Lׅ/v22;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition;
    }
.end annotation


# instance fields
.field public A:Lcom/maxmpz/widget/list/PowerList;

.field public H:Lcom/maxmpz/widget/base/FastTextView;

.field public K:Z

.field public P:Z

.field public X:Lׅ/ct;

.field public x:Lׅ/k0;

.field public y:Lcom/maxmpz/widget/base/FastTextView;

.field public Р:Lׅ/nm1;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/list/PowerListTransitionBase;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final P(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 9

    .line 1
    iget-object v1, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->A:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->x:Lׅ/k0;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->X:Lׅ/ct;

    .line 6
    .line 7
    const/4 v7, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    iget-object v3, v1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 17
    .line 18
    iget-object v3, v3, Lׅ/ej0;->А:Lׅ/rt;

    .line 19
    .line 20
    iget-object v3, v3, Lׅ/rt;->X:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v3, Lׅ/aj0;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    iget-object v0, v0, Lׅ/k0;->O:Lׅ/xk;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-object v4, v0, Lׅ/xk;->p:Lׅ/s51;

    .line 31
    .line 32
    iget-object v5, v4, Lׅ/s51;->A:Landroid/view/View;

    .line 33
    .line 34
    iput-object v7, v4, Lׅ/s51;->A:Landroid/view/View;

    .line 35
    .line 36
    invoke-virtual {v0}, Lׅ/xk;->A()V

    .line 37
    .line 38
    .line 39
    iput-object v7, v0, Lׅ/xk;->О:Lׅ/vx1;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object v5, v7

    .line 43
    :goto_0
    if-eqz v5, :cond_1

    .line 44
    .line 45
    move-object v0, v2

    .line 46
    iget v2, v0, Lׅ/ct;->B:I

    .line 47
    .line 48
    iget v4, v0, Lׅ/ct;->А:I

    .line 49
    .line 50
    iget v0, v0, Lׅ/ct;->В:I

    .line 51
    .line 52
    const/4 v6, 0x1

    .line 53
    move-object v8, v5

    .line 54
    move v5, v0

    .line 55
    move-object v0, v3

    .line 56
    move-object v3, v8

    .line 57
    invoke-static/range {v0 .. v6}, Lׅ/s21;->G(Lׅ/aj0;Lcom/maxmpz/widget/list/PowerList;ILandroid/view/View;IIZ)Lׅ/s51;

    .line 58
    .line 59
    .line 60
    instance-of v0, v3, Lׅ/ch0;

    .line 61
    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    move-object v5, v3

    .line 65
    check-cast v5, Lׅ/ch0;

    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    invoke-interface {v5, v0}, Lׅ/ch0;->Р(Z)V

    .line 69
    .line 70
    .line 71
    :cond_1
    iput-object v7, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->A:Lcom/maxmpz/widget/list/PowerList;

    .line 72
    .line 73
    iput-object v7, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->X:Lׅ/ct;

    .line 74
    .line 75
    iput-object v7, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->x:Lׅ/k0;

    .line 76
    .line 77
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/list/PowerListTransitionBase;->P(Lcom/maxmpz/widget/list/PowerList;Z)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final g0(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->K:Z

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->y:Lcom/maxmpz/widget/base/FastTextView;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->y:Lcom/maxmpz/widget/base/FastTextView;

    .line 15
    .line 16
    iput-boolean p2, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->K:Z

    .line 17
    .line 18
    iput-object p1, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->H:Lcom/maxmpz/widget/base/FastTextView;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->Р:Lׅ/nm1;

    .line 21
    .line 22
    return-void
.end method

.method public final В()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase;->P:Z

    .line 2
    .line 3
    return v0
.end method
