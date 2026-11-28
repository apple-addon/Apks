.class public final synthetic Lׅ/ja;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/ja;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/ja;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 5

    .line 1
    iget p1, p0, Lׅ/ja;->B:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lׅ/ja;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Lׅ/ne0;

    .line 11
    .line 12
    iget-object v2, p1, Lׅ/ne0;->x:Lׅ/se0;

    .line 13
    .line 14
    iput-boolean v1, v2, Lׅ/r10;->A:Z

    .line 15
    .line 16
    iget-object v1, p1, Lׅ/ne0;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->dismiss()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iput-object v0, p1, Lׅ/ne0;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object p1, p0, Lׅ/ja;->A:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p1, Lׅ/m10;

    .line 29
    .line 30
    iput-object v0, p1, Lׅ/m10;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 31
    .line 32
    iget-object v0, p1, Lׅ/m10;->x:Lׅ/mx1;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iput-boolean v1, v0, Lׅ/mx1;->А:Z

    .line 37
    .line 38
    :cond_1
    iget-object v0, p1, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 39
    .line 40
    invoke-static {v0}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-interface {v0, p1}, Lׅ/bx1;->В(Lcom/maxmpz/widget/StateBus;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :pswitch_1
    iget-object p1, p0, Lׅ/ja;->A:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p1, Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 55
    .line 56
    iput-object v0, p1, Lcom/maxmpz/widget/base/BusActionBehavior;->d:Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_2
    iget-object p1, p0, Lׅ/ja;->A:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 62
    .line 63
    sget v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m0:I

    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_3
    iget-object p1, p0, Lׅ/ja;->A:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p1, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

    .line 72
    .line 73
    const/4 v0, 0x0

    .line 74
    iput-boolean v0, p1, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->f:Z

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-nez v2, :cond_2

    .line 81
    .line 82
    iget-boolean v2, p1, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->n:Z

    .line 83
    .line 84
    if-nez v2, :cond_2

    .line 85
    .line 86
    iput-boolean v1, p1, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->n:Z

    .line 87
    .line 88
    iget-object v1, p1, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 89
    .line 90
    new-instance v2, Lׅ/le;

    .line 91
    .line 92
    invoke-direct {v2, p1, v0}, Lׅ/le;-><init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;I)V

    .line 93
    .line 94
    .line 95
    const-wide/16 v3, 0xfa

    .line 96
    .line 97
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 98
    .line 99
    .line 100
    :cond_2
    return-void

    .line 101
    :pswitch_4
    iget-object p1, p0, Lׅ/ja;->A:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast p1, Lׅ/ma;

    .line 104
    .line 105
    iput-boolean v1, p1, Lׅ/na;->B:Z

    .line 106
    .line 107
    iget-object v1, p1, Lׅ/ma;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 108
    .line 109
    if-eqz v1, :cond_3

    .line 110
    .line 111
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->dismiss()V

    .line 112
    .line 113
    .line 114
    :cond_3
    iput-object v0, p1, Lׅ/ma;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 115
    .line 116
    return-void

    .line 117
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
