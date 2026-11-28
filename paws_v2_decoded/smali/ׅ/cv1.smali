.class public final synthetic Lׅ/cv1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    sget v0, Lcom/maxmpz/audioplayer/preference/SkinSelectableRadiosOptionPreference;->X:I

    .line 2
    .line 3
    check-cast p1, Lcom/maxmpz/widget/base/FastLayout;

    .line 4
    .line 5
    const v0, 0x7f0d01f2

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroid/widget/RadioButton;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
