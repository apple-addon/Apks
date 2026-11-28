.class public final synthetic Lׅ/ht;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/widget/base/DialogBehavior;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/widget/base/DialogBehavior;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ht;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ht;->A:Lcom/maxmpz/widget/base/DialogBehavior;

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
    .locals 5

    .line 1
    iget v0, p0, Lׅ/ht;->B:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    iget-object v3, p0, Lׅ/ht;->A:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget v0, Lcom/maxmpz/widget/base/DialogBehavior;->r:I

    .line 11
    .line 12
    invoke-virtual {v3, v2, v1}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, v3, Lcom/maxmpz/widget/base/DialogBehavior;->j:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v3, v0}, Lcom/maxmpz/widget/base/DialogBehavior;->C(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget v0, v3, Lcom/maxmpz/widget/base/DialogBehavior;->f:I

    .line 23
    .line 24
    const/4 v4, 0x3

    .line 25
    if-eq v0, v4, :cond_1

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    if-eq v0, v2, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {v3, v1, v1}, Lcom/maxmpz/widget/base/DialogBehavior;->с(ZZ)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {v3, v1, v2}, Lcom/maxmpz/widget/base/DialogBehavior;->с(ZZ)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void

    .line 39
    :pswitch_2
    iget-boolean v0, v3, Lcom/maxmpz/widget/base/DialogBehavior;->q:Z

    .line 40
    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-virtual {v3, v0}, Lcom/maxmpz/widget/base/DialogBehavior;->onViewAttachedToWindow(Landroid/view/View;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-void

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
