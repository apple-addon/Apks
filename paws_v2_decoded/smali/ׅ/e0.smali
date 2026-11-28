.class public final synthetic Lׅ/e0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/widget/APMUnlockContainer;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/widget/APMUnlockContainer;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/e0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/e0;->A:Lcom/maxmpz/audioplayer/widget/APMUnlockContainer;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/e0;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/e0;->A:Lcom/maxmpz/audioplayer/widget/APMUnlockContainer;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/maxmpz/audioplayer/widget/APMUnlockContainer;->F:I

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Lcom/maxmpz/audioplayer/widget/APMUnlockContainer;->J0(Landroid/view/View;)I

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    sget v0, Lcom/maxmpz/audioplayer/widget/APMUnlockContainer;->F:I

    .line 15
    .line 16
    invoke-virtual {v1, p1}, Lcom/maxmpz/audioplayer/widget/APMUnlockContainer;->J0(Landroid/view/View;)I

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
