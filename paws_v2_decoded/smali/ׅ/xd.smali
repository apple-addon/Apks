.class public final Lׅ/xd;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/rl;


# instance fields
.field public final synthetic A:Landroid/view/ViewGroup;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Landroid/view/ViewGroup;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/xd;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final B(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method private final А(Landroid/view/View;Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method private final В(Landroid/view/View;Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final J0(Landroid/view/View;)I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/xd;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 7
    .line 8
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lׅ/vl0;->J0(Landroid/view/View;)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :pswitch_0
    iget-object v0, p0, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 16
    .line 17
    check-cast v0, Lcom/maxmpz/widget/base/В;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/В;->J0(Landroid/view/View;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final l(Landroid/view/View;)I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/xd;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 7
    .line 8
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/list/PowerList;->l(Landroid/view/View;)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :pswitch_0
    iget-object v0, p0, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 16
    .line 17
    check-cast v0, Lcom/maxmpz/widget/base/В;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/В;->l(Landroid/view/View;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
