.class public final synthetic Lׅ/ve;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/ze;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/ze;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ve;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ve;->A:Lׅ/ze;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ve;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ve;->A:Lׅ/ze;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastLayout;->forceLayout()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/view/View;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->о(Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, Lׅ/ve;->A:Lׅ/ze;

    .line 22
    .line 23
    invoke-virtual {v0}, Lׅ/ze;->v1()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
