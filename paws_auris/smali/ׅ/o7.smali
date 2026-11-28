.class public final Lׅ/o7;
.super Lׅ/f70;
.source "_"


# instance fields
.field public final synthetic p:Landroidx/appcompat/widget/B;

.field public final synthetic р:Lׅ/v7;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/B;Landroidx/appcompat/widget/B;Lׅ/v7;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/o7;->p:Landroidx/appcompat/widget/B;

    .line 2
    .line 3
    iput-object p3, p0, Lׅ/o7;->р:Lׅ/v7;

    .line 4
    .line 5
    invoke-direct {p0, p2}, Lׅ/f70;-><init>(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final B()Lׅ/iv1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o7;->р:Lׅ/v7;

    .line 2
    .line 3
    return-object v0
.end method

.method public final А()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/o7;->p:Landroidx/appcompat/widget/B;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/appcompat/widget/B;->H:Lׅ/w7;

    .line 4
    .line 5
    invoke-interface {v1}, Lׅ/w7;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getTextDirection()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getTextAlignment()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-interface {v1, v2, v0}, Lׅ/w7;->y(II)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
