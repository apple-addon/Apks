.class public final synthetic Lׅ/xk0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/xk0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/xk0;->A:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 4

    .line 1
    iget v0, p0, Lׅ/xk0;->B:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, p0, Lׅ/xk0;->A:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 5
    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    sget v0, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->h:I

    .line 10
    .line 11
    instance-of v0, p1, Lcom/maxmpz/widget/base/FastButton;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    move-object v0, p1

    .line 16
    check-cast v0, Lcom/maxmpz/widget/base/FastButton;

    .line 17
    .line 18
    invoke-virtual {v2, v0}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->K(Lcom/maxmpz/widget/base/FastButton;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    add-int/2addr p1, v1

    .line 32
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroid/widget/CheckBox;

    .line 37
    .line 38
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    :goto_0
    return v1

    .line 46
    :pswitch_0
    sget v0, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->h:I

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroid/view/ViewGroup;

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-lez v3, :cond_1

    .line 59
    .line 60
    sub-int/2addr v3, v1

    .line 61
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    instance-of v3, v0, Lcom/maxmpz/widget/base/FastButton;

    .line 66
    .line 67
    if-eqz v3, :cond_1

    .line 68
    .line 69
    check-cast v0, Lcom/maxmpz/widget/base/FastButton;

    .line 70
    .line 71
    invoke-virtual {v2, v0}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->K(Lcom/maxmpz/widget/base/FastButton;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    check-cast p1, Landroid/widget/CompoundButton;

    .line 75
    .line 76
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 77
    .line 78
    .line 79
    return v1

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
