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
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p2, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/ia;->A:Lׅ/ma;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/ma;->А:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 11
    .line 12
    invoke-direct {p2, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0802ac

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const v1, 0x7f080075

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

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
    invoke-virtual {p2, v1, v2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    new-instance v1, Lׅ/c3;

    .line 38
    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-direct {v1, v0, v2, p1}, Lׅ/c3;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    const p1, 0x7f080001

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, p1, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_0
    iget-object p1, p0, Lׅ/ia;->A:Lׅ/ma;

    .line 55
    .line 56
    iget-object p2, p1, Lׅ/ma;->А:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 57
    .line 58
    const v0, 0x7f0d015b

    .line 59
    .line 60
    .line 61
    invoke-static {p2, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    new-instance v0, Lׅ/la;

    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    invoke-direct {v0, v1, p1}, Lׅ/la;-><init>(ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {p2, v0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lcom/auris/widget/app/AlertDialogActivity;->getLastStarted()Lcom/auris/widget/app/AlertDialogActivity;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eqz p1, :cond_0

    .line 79
    .line 80
    new-instance p2, Lׅ/i01;

    .line 81
    .line 82
    const-string v0, "application/zip"

    .line 83
    .line 84
    invoke-direct {p2, v0}, Lׅ/i01;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-static {p1, p2}, Lcom/auris/audioplayer/common/BaseActivity;->askToOpenFile(Landroid/app/Activity;Lׅ/i01;)Z

    .line 88
    .line 89
    .line 90
    :cond_0
    return-void

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
