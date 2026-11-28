.class public final Lׅ/y82;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public A:Lׅ/x82;

.field public final B:Landroid/content/Context;

.field public H:I

.field public K:Landroid/content/res/Resources$Theme;

.field public P:Lcom/maxmpz/widget/MsgBus;

.field public X:Landroid/view/View;

.field public final x:Lׅ/v8;

.field public y:Lcom/maxmpz/widget/player/RoundKnob;

.field public Р:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lׅ/y82;->B:Landroid/content/Context;

    .line 9
    .line 10
    new-instance p1, Lׅ/v8;

    .line 11
    .line 12
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/16 v1, 0x12

    .line 17
    .line 18
    invoke-direct {p1, p0, v0, v1}, Lׅ/v8;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lׅ/y82;->x:Lׅ/v8;

    .line 22
    .line 23
    const/4 p1, -0x1

    .line 24
    iput p1, p0, Lׅ/y82;->Р:I

    .line 25
    .line 26
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 27
    .line 28
    iput-object p1, p0, Lׅ/y82;->P:Lcom/maxmpz/widget/MsgBus;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0188

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_2

    .line 5
    .line 6
    :try_start_0
    iget-object p1, p0, Lׅ/y82;->A:Lׅ/x82;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    nop

    .line 15
    :cond_0
    :goto_0
    iget-object p1, p0, Lׅ/y82;->x:Lׅ/v8;

    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lׅ/y82;->P:Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    sget-object p2, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 24
    .line 25
    if-eq p1, p2, :cond_1

    .line 26
    .line 27
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    .line 30
    iput-object p2, p0, Lׅ/y82;->P:Lcom/maxmpz/widget/MsgBus;

    .line 31
    .line 32
    :cond_1
    const/4 p1, -0x1

    .line 33
    iput p1, p0, Lׅ/y82;->Р:I

    .line 34
    .line 35
    :cond_2
    return-void
.end method

.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/y82;->x:Lׅ/v8;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lׅ/y82;->P:Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 10
    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/y82;->P:Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    :cond_0
    const/4 p1, -0x1

    .line 19
    iput p1, p0, Lׅ/y82;->Р:I

    .line 20
    .line 21
    return-void
.end method
