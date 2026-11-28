.class public final synthetic Lׅ/af0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Lׅ/cf0;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/cf0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/af0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/af0;->A:Lׅ/cf0;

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
    iget p2, p0, Lׅ/af0;->B:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p2, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/af0;->A:Lׅ/cf0;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/cf0;->A:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 11
    .line 12
    invoke-direct {p2, v1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f08053d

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
    const/4 v2, 0x7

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
    iget-object p2, p0, Lׅ/af0;->A:Lׅ/cf0;

    .line 55
    .line 56
    iget-object v0, p2, Lׅ/cf0;->A:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 57
    .line 58
    const-string v1, "null cannot be cast to non-null type com.auris.widget.app.PseudoAlertDialog"

    .line 59
    .line 60
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast p1, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 64
    .line 65
    sget-object v1, Lׅ/aj0;->H:Lׅ/pg0;

    .line 66
    .line 67
    iget v1, v1, Lׅ/qg0;->А:I

    .line 68
    .line 69
    const/16 v2, 0x110

    .line 70
    .line 71
    if-eq v1, v2, :cond_0

    .line 72
    .line 73
    const/16 v2, 0x111

    .line 74
    .line 75
    if-eq v1, v2, :cond_0

    .line 76
    .line 77
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    const v0, 0x7f010564

    .line 82
    .line 83
    .line 84
    invoke-static {p2, v0}, Lcom/auris/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    const v0, 0x7f080239

    .line 89
    .line 90
    .line 91
    const/16 v1, 0x7d0

    .line 92
    .line 93
    const v2, 0x7f080667

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p2, v2, v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(IIII)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_0
    const p1, 0x7f0d015b

    .line 101
    .line 102
    .line 103
    invoke-static {v0, p1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    new-instance v0, Lׅ/la;

    .line 108
    .line 109
    const/4 v1, 0x2

    .line 110
    invoke-direct {v0, v1, p2}, Lׅ/la;-><init>(ILjava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {p1, v0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lcom/auris/widget/app/AlertDialogActivity;->getLastStarted()Lcom/auris/widget/app/AlertDialogActivity;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    if-eqz p1, :cond_1

    .line 121
    .line 122
    new-instance p2, Lׅ/i01;

    .line 123
    .line 124
    const-string v0, "application/*"

    .line 125
    .line 126
    invoke-direct {p2, v0}, Lׅ/i01;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-static {p1, p2}, Lcom/auris/audioplayer/common/BaseActivity;->askToOpenFile(Landroid/app/Activity;Lׅ/i01;)Z

    .line 130
    .line 131
    .line 132
    :cond_1
    :goto_0
    return-void

    .line 133
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
