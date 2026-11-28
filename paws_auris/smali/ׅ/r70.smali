.class public final Lׅ/r70;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final synthetic A:Lׅ/s70;

.field public final synthetic B:Landroidx/fragment/app/х;


# direct methods
.method public constructor <init>(Lׅ/s70;Landroidx/fragment/app/х;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/r70;->A:Lׅ/s70;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/r70;->B:Landroidx/fragment/app/х;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/r70;->B:Landroidx/fragment/app/х;

    .line 2
    .line 3
    iget-object v0, p1, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/fragment/app/х;->К()V

    .line 6
    .line 7
    .line 8
    iget-object p1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroid/view/ViewGroup;

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/r70;->A:Lׅ/s70;

    .line 17
    .line 18
    iget-object v0, v0, Lׅ/s70;->B:Landroidx/fragment/app/A;

    .line 19
    .line 20
    invoke-static {p1, v0}, Lׅ/du;->у(Landroid/view/ViewGroup;Landroidx/fragment/app/A;)Lׅ/du;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Lׅ/du;->y()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method
