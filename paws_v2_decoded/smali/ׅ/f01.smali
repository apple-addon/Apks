.class public final Lׅ/f01;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final A:Landroid/os/Handler;

.field public final B:Lcom/maxmpz/widget/StateBus;

.field public X:Z


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/StateBus;Landroid/os/Handler;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/f01;->B:Lcom/maxmpz/widget/StateBus;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/f01;->A:Landroid/os/Handler;

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Lׅ/f01;->X:Z

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/f01;->B:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    const v1, 0x7f0d030a

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/app/Activity;

    .line 11
    .line 12
    instance-of v1, v0, Lcom/maxmpz/audioplayer/common/BaseActivity;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-boolean v1, p0, Lׅ/f01;->X:Z

    .line 18
    .line 19
    new-instance v1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 20
    .line 21
    move-object v2, v0

    .line 22
    check-cast v2, Lׅ/m81;

    .line 23
    .line 24
    invoke-direct {v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 25
    .line 26
    .line 27
    const v2, 0x7f0804c0

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    move-object v2, v0

    .line 35
    check-cast v2, Lcom/maxmpz/audioplayer/common/BaseActivity;

    .line 36
    .line 37
    const v3, 0x7f0804c1

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const v4, 0x7f0804be

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    const-string v4, "<br><br>"

    .line 52
    .line 53
    invoke-static {v3, v4, v2}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const/16 v3, 0x3f

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    invoke-static {v0, v2, v3, v4, v4}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const v1, 0x7f080205

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    new-instance v1, Lׅ/yf;

    .line 76
    .line 77
    const/4 v2, 0x7

    .line 78
    invoke-direct {v1, v2, p0}, Lׅ/yf;-><init>(ILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    const v2, 0x7f08020c

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v2, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    new-instance v1, Lׅ/qe;

    .line 89
    .line 90
    const/4 v2, 0x2

    .line 91
    invoke-direct {v1, v2}, Lׅ/qe;-><init>(I)V

    .line 92
    .line 93
    .line 94
    const v2, 0x7f08021f

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v2, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setCheckbox(ILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 102
    .line 103
    .line 104
    :cond_0
    return-void
.end method
