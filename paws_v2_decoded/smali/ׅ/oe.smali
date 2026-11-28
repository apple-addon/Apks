.class public final synthetic Lׅ/oe;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/oe;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/oe;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/oe;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/oe;->A:Ljava/lang/Object;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v1, Lru/rustore/sdk/pay/internal/g8;

    .line 9
    .line 10
    invoke-static {v1, p1}, Lru/rustore/sdk/pay/internal/g8;->b(Lru/rustore/sdk/pay/internal/g8;Landroid/content/DialogInterface;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    check-cast v1, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

    .line 15
    .line 16
    sget-boolean p1, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->K()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    check-cast v1, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

    .line 23
    .line 24
    sget-boolean p1, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->K()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
