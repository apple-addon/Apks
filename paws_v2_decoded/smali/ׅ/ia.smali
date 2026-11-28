.class public final synthetic Lׅ/ia;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Lׅ/ma;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/ma;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ia;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ia;->A:Lׅ/ma;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    .line 1
    iget p2, p0, Lׅ/ia;->B:I

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/ia;->A:Lׅ/ma;

    .line 4
    .line 5
    packed-switch p2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    new-instance p2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/ma;->А:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 11
    .line 12
    invoke-direct {p2, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f080338

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const v1, 0x7f0800d6

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const v1, 0x7f080205

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-virtual {p2, v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    new-instance v1, Lׅ/z2;

    .line 38
    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-direct {v1, v0, v2, p1}, Lׅ/z2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    const p1, 0x7f080001

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, p1, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_0
    iget-object p1, v0, Lׅ/ma;->А:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 55
    .line 56
    const p2, 0x7f0d015b

    .line 57
    .line 58
    .line 59
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    new-instance p2, Lׅ/la;

    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    invoke-direct {p2, v1, v0}, Lׅ/la;-><init>(ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p1, p2}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 70
    .line 71
    .line 72
    invoke-static {}, Lcom/maxmpz/widget/app/AlertDialogActivity;->getLastStarted()Lcom/maxmpz/widget/app/AlertDialogActivity;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-eqz p1, :cond_0

    .line 77
    .line 78
    new-instance p2, Lׅ/dz0;

    .line 79
    .line 80
    const-string v0, "application/zip"

    .line 81
    .line 82
    invoke-direct {p2, v0}, Lׅ/dz0;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-static {p1, p2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->askToOpenFile(Landroid/app/Activity;Lׅ/dz0;)Z

    .line 86
    .line 87
    .line 88
    :cond_0
    return-void

    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
