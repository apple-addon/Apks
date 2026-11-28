.class public final Lׅ/dk1;
.super Lׅ/kd;
.source "_"


# static fields
.field public static final k:Lׅ/dk1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lׅ/dk1;

    .line 2
    .line 3
    const-string v1, "pa-unlock"

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    const v3, 0xf0d0147

    .line 8
    .line 9
    .line 10
    const-string v4, "rsIS"

    .line 11
    .line 12
    invoke-direct {v0, v3, v4, v2, v1}, Lׅ/kd;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lׅ/dk1;->k:Lׅ/dk1;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 6

    .line 1
    const v0, 0xf0d0166

    .line 2
    .line 3
    .line 4
    if-ne p2, v0, :cond_3

    .line 5
    .line 6
    instance-of p1, p5, Ljava/lang/String;

    .line 7
    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    move-object p1, p5

    .line 11
    check-cast p1, Ljava/lang/CharSequence;

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    instance-of p2, p1, Lׅ/m81;

    .line 25
    .line 26
    if-nez p2, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    new-instance p2, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 30
    .line 31
    check-cast p1, Lׅ/m81;

    .line 32
    .line 33
    invoke-direct {p2, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 34
    .line 35
    .line 36
    const p1, 0x7f0808b4

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const p2, 0x7f020573

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setIcon(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const p2, 0x7f0808b5

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const p2, 0x7f080169

    .line 58
    .line 59
    .line 60
    const/4 p3, 0x0

    .line 61
    invoke-virtual {p1, p2, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance p2, Lׅ/yf;

    .line 66
    .line 67
    check-cast p5, Ljava/lang/String;

    .line 68
    .line 69
    const/16 p3, 0x9

    .line 70
    .line 71
    invoke-direct {p2, p3, p5}, Lׅ/yf;-><init>(ILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const p3, 0x7f0801de

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, p3, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 82
    .line 83
    .line 84
    :cond_2
    :goto_0
    return-void

    .line 85
    :cond_3
    move-object v0, p0

    .line 86
    move-object v1, p1

    .line 87
    move v2, p2

    .line 88
    move v3, p3

    .line 89
    move v4, p4

    .line 90
    move-object v5, p5

    .line 91
    invoke-super/range {v0 .. v5}, Lׅ/kd;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method
