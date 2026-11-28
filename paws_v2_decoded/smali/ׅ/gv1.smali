.class public abstract Lׅ/gv1;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final В(Lׅ/m81;ILjava/lang/String;Z)V
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    const p1, 0x7f020345

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const p1, 0x7f020344

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setIcon(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p3, :cond_1

    .line 28
    .line 29
    const/16 p1, 0xfa0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/16 p1, 0x7d0

    .line 33
    .line 34
    :goto_1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setAutoDismissDelay(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 39
    .line 40
    .line 41
    return-void
.end method
