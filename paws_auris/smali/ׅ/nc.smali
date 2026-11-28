.class public final synthetic Lׅ/nc;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic A:Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/nc;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/nc;->A:Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;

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
    .locals 1

    .line 1
    iget p1, p0, Lׅ/nc;->B:I

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/nc;->A:Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;

    .line 4
    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget p1, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->l:I

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auris/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-virtual {v0, p1}, Landroid/app/Activity;->setResult(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :pswitch_0
    sget p1, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->l:I

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auris/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->у()V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
