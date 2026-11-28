.class public final synthetic Lׅ/wu;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/auris/widget/base/DialogBehavior;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/auris/widget/base/DialogBehavior;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/wu;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/wu;->A:Lcom/auris/widget/base/DialogBehavior;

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
    .locals 4

    .line 1
    iget v0, p0, Lׅ/wu;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    iget-object v2, p0, Lׅ/wu;->A:Lcom/auris/widget/base/DialogBehavior;

    .line 9
    .line 10
    invoke-virtual {v2, v0, v1}, Lcom/auris/widget/base/DialogBehavior;->d(ZZ)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lׅ/wu;->A:Lcom/auris/widget/base/DialogBehavior;

    .line 15
    .line 16
    iget-object v1, v0, Lcom/auris/widget/base/DialogBehavior;->j:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auris/widget/base/DialogBehavior;->C(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget-object v0, p0, Lׅ/wu;->A:Lcom/auris/widget/base/DialogBehavior;

    .line 23
    .line 24
    iget v1, v0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 25
    .line 26
    const/4 v2, 0x3

    .line 27
    const/4 v3, 0x1

    .line 28
    if-eq v1, v2, :cond_1

    .line 29
    .line 30
    const/4 v2, 0x4

    .line 31
    if-eq v1, v2, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {v0, v3, v3}, Lcom/auris/widget/base/DialogBehavior;->с(ZZ)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v1, 0x0

    .line 39
    invoke-virtual {v0, v3, v1}, Lcom/auris/widget/base/DialogBehavior;->с(ZZ)V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void

    .line 43
    :pswitch_2
    iget-object v0, p0, Lׅ/wu;->A:Lcom/auris/widget/base/DialogBehavior;

    .line 44
    .line 45
    iget-boolean v1, v0, Lcom/auris/widget/base/DialogBehavior;->q:Z

    .line 46
    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-virtual {v0, v1}, Lcom/auris/widget/base/DialogBehavior;->onViewAttachedToWindow(Landroid/view/View;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
