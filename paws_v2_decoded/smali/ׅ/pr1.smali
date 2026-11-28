.class public final synthetic Lׅ/pr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/qr1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/qr1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/pr1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/pr1;->B:Lׅ/qr1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 5

    .line 1
    iget p1, p0, Lׅ/pr1;->В:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lׅ/pr1;->B:Lׅ/qr1;

    .line 7
    .line 8
    packed-switch p1, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    new-instance p1, Landroid/content/Intent;

    .line 15
    .line 16
    iget-object v0, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 17
    .line 18
    const-class v1, Lcom/maxmpz/audioplayer/dialogs/PlaylistsExportActivity;

    .line 19
    .line 20
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, v3, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 24
    .line 25
    invoke-static {v0, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->addParentActivityIntentInfo(Landroid/app/Activity;Landroid/content/Intent;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 29
    .line 30
    .line 31
    return v2

    .line 32
    :pswitch_0
    new-instance p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 33
    .line 34
    iget-object v4, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 35
    .line 36
    invoke-direct {p1, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 37
    .line 38
    .line 39
    const v4, 0x7f080689

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const v4, 0x7f08068b

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    new-instance v1, Lׅ/X;

    .line 58
    .line 59
    const/16 v4, 0xb

    .line 60
    .line 61
    invoke-direct {v1, v4, v3}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnActivityRequestPermissionResultListener(Lׅ/r81;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    new-instance v1, Lׅ/yf;

    .line 69
    .line 70
    const/16 v4, 0xe

    .line 71
    .line 72
    invoke-direct {v1, v4, v3}, Lׅ/yf;-><init>(ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    const v3, 0x7f0805fa

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v3, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    const v1, 0x7f080169

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, v1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show()V

    .line 94
    .line 95
    .line 96
    return v2

    .line 97
    :pswitch_1
    invoke-virtual {v3, v0, v0, v1}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 98
    .line 99
    .line 100
    return v2

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
