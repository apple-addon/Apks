.class public final Lׅ/l10;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnMultiChoiceClickListener;


# instance fields
.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic А:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/l10;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/l10;->B:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/l10;->А:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;IZ)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/l10;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/l10;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lׅ/k10;

    .line 15
    .line 16
    iget p2, p2, Lׅ/k10;->y:I

    .line 17
    .line 18
    iget-object v0, p0, Lׅ/l10;->А:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lׅ/s;

    .line 21
    .line 22
    iget-object v1, v0, Lׅ/s;->A:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Lׅ/k10;

    .line 31
    .line 32
    iput-boolean p3, p2, Lׅ/k10;->A:Z

    .line 33
    .line 34
    const-string p2, "null cannot be cast to non-null type com.maxmpz.widget.app.PseudoAlertDialog"

    .line 35
    .line 36
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    check-cast p1, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 40
    .line 41
    if-nez p3, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0}, Lׅ/s;->A()Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 p2, 0x0

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    :goto_0
    const/4 p2, 0x1

    .line 53
    :goto_1
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setPositiveButtonEnabled(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_0
    iget-object v0, p0, Lׅ/l10;->B:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, Lׅ/m10;

    .line 60
    .line 61
    iget-object v0, v0, Lׅ/m10;->y:Lׅ/s;

    .line 62
    .line 63
    iget-object v1, v0, Lׅ/s;->A:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v1, Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    check-cast p2, Lׅ/k10;

    .line 72
    .line 73
    iput-boolean p3, p2, Lׅ/k10;->A:Z

    .line 74
    .line 75
    const-string p2, "null cannot be cast to non-null type com.maxmpz.widget.app.PseudoAlertDialog"

    .line 76
    .line 77
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    check-cast p1, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 81
    .line 82
    if-nez p3, :cond_3

    .line 83
    .line 84
    invoke-virtual {v0}, Lׅ/s;->A()Z

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    if-eqz p2, :cond_2

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    const/4 p2, 0x0

    .line 92
    goto :goto_3

    .line 93
    :cond_3
    :goto_2
    const/4 p2, 0x1

    .line 94
    :goto_3
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setPositiveButtonEnabled(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Lׅ/l10;->В()V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public В()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/l10;->B:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/m10;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/m10;->y:Lׅ/s;

    .line 6
    .line 7
    invoke-virtual {v1}, Lׅ/s;->O()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, Lׅ/l10;->А:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 14
    .line 15
    iget-boolean v3, v2, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 16
    .line 17
    if-eq v1, v3, :cond_1

    .line 18
    .line 19
    iput-boolean v1, v2, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 20
    .line 21
    iget-object v2, v0, Lׅ/m10;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    const v1, 0x7f080378

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const v1, 0x7f08037c

    .line 32
    .line 33
    .line 34
    :goto_0
    iget-object v0, v0, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v2, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method
