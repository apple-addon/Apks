.class public final synthetic Lׅ/ts1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Lׅ/xs1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/xs1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ts1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ts1;->A:Lׅ/xs1;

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
    iget p2, p0, Lׅ/ts1;->B:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lׅ/ts1;->A:Lׅ/xs1;

    .line 7
    .line 8
    iget-object p2, p2, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 9
    .line 10
    const v0, 0x7f0d0037

    .line 11
    .line 12
    .line 13
    invoke-static {p2, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const/4 v0, 0x1

    .line 18
    const/4 v1, 0x0

    .line 19
    const v2, 0x7f0d0509

    .line 20
    .line 21
    .line 22
    invoke-interface {p2, v2, v0, v0, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    check-cast p1, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 26
    .line 27
    const p2, 0x7f0801b7

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p2}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(I)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_0
    iget-object p1, p0, Lׅ/ts1;->A:Lׅ/xs1;

    .line 35
    .line 36
    iget-object p2, p1, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 37
    .line 38
    invoke-static {p2}, Lׅ/wp0;->A(Landroid/app/Activity;)Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    iput-boolean p2, p1, Lׅ/xs1;->l:Z

    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_1
    iget-object p1, p0, Lׅ/ts1;->A:Lׅ/xs1;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    new-instance p2, Landroid/content/Intent;

    .line 51
    .line 52
    const-string v0, "android.settings.APPLICATION_DETAILS_SETTINGS"

    .line 53
    .line 54
    invoke-direct {p2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v0, "android.intent.category.DEFAULT"

    .line 58
    .line 59
    invoke-virtual {p2, v0}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 60
    .line 61
    .line 62
    new-instance v0, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    const-string v1, "package:"

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 70
    .line 71
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {p2, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 87
    .line 88
    .line 89
    const/high16 v0, 0x50800000

    .line 90
    .line 91
    invoke-virtual {p2, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 92
    .line 93
    .line 94
    iget-object p1, p1, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 95
    .line 96
    invoke-virtual {p1, p2}, Lcom/auris/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    nop

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
