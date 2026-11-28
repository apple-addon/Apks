.class public final synthetic Lׅ/le0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Lׅ/ne0;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/ne0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/le0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/le0;->A:Lׅ/ne0;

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
    iget p2, p0, Lׅ/le0;->B:I

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/le0;->A:Lׅ/ne0;

    .line 4
    .line 5
    packed-switch p2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    new-instance p2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/ne0;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 11
    .line 12
    invoke-direct {p2, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0805c8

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
    const/4 v2, 0x7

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
    iget-object p2, v0, Lׅ/ne0;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 55
    .line 56
    const-string v1, "null cannot be cast to non-null type com.maxmpz.widget.app.PseudoAlertDialog"

    .line 57
    .line 58
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    check-cast p1, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 62
    .line 63
    sget-object v1, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 64
    .line 65
    iget v1, v1, Lׅ/zf0;->А:I

    .line 66
    .line 67
    const/16 v2, 0x110

    .line 68
    .line 69
    if-eq v1, v2, :cond_0

    .line 70
    .line 71
    const/16 v2, 0x111

    .line 72
    .line 73
    if-eq v1, v2, :cond_0

    .line 74
    .line 75
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    const v0, 0x7f010564

    .line 80
    .line 81
    .line 82
    invoke-static {p2, v0}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    const v0, 0x7f0802a6

    .line 87
    .line 88
    .line 89
    const/16 v1, 0x7d0

    .line 90
    .line 91
    const v2, 0x7f0806fa

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, p2, v2, v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(IIII)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_0
    const p1, 0x7f0d015b

    .line 99
    .line 100
    .line 101
    invoke-static {p2, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    new-instance p2, Lׅ/la;

    .line 106
    .line 107
    const/4 v1, 0x2

    .line 108
    invoke-direct {p2, v1, v0}, Lׅ/la;-><init>(ILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {p1, p2}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 112
    .line 113
    .line 114
    invoke-static {}, Lcom/maxmpz/widget/app/AlertDialogActivity;->getLastStarted()Lcom/maxmpz/widget/app/AlertDialogActivity;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    if-eqz p1, :cond_1

    .line 119
    .line 120
    new-instance p2, Lׅ/dz0;

    .line 121
    .line 122
    const-string v0, "application/*"

    .line 123
    .line 124
    invoke-direct {p2, v0}, Lׅ/dz0;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-static {p1, p2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->askToOpenFile(Landroid/app/Activity;Lׅ/dz0;)Z

    .line 128
    .line 129
    .line 130
    :cond_1
    :goto_0
    return-void

    .line 131
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
