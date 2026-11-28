.class public final synthetic Lׅ/mx;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/mx;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/mx;->A:Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget p1, p0, Lׅ/mx;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget p1, Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;->r:I

    .line 7
    .line 8
    iget-object p1, p0, Lׅ/mx;->A:Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p1, v0}, Landroid/app/Activity;->setResult(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :pswitch_0
    sget p1, Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;->r:I

    .line 25
    .line 26
    iget-object v1, p0, Lׅ/mx;->A:Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_5

    .line 33
    .line 34
    iget-object p1, v1, Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;->h:Lcom/maxmpz/widget/base/EditText;

    .line 35
    .line 36
    iget-object v5, v1, Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;->k:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_5

    .line 43
    .line 44
    if-eqz v5, :cond_5

    .line 45
    .line 46
    if-eqz p1, :cond_5

    .line 47
    .line 48
    iget-object v0, v1, Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;->j:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_5

    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iget-object v0, v5, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 69
    .line 70
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_5

    .line 75
    .line 76
    iget-boolean v2, v1, Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;->f:Z

    .line 77
    .line 78
    if-nez v2, :cond_1

    .line 79
    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    :cond_1
    if-eqz v0, :cond_2

    .line 83
    .line 84
    iget-object v2, v1, Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;->j:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :cond_2
    iget-boolean v0, v1, Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;->f:Z

    .line 90
    .line 91
    if-eqz v0, :cond_3

    .line 92
    .line 93
    iget-object v0, v5, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 94
    .line 95
    const-string v2, "new_name"

    .line 96
    .line 97
    invoke-virtual {v0, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    :cond_3
    new-instance p1, Lׅ/px;

    .line 101
    .line 102
    invoke-direct {p1, v1}, Lׅ/px;-><init>(Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;)V

    .line 103
    .line 104
    .line 105
    iput-object p1, v5, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->K:Lׅ/uy1;

    .line 106
    .line 107
    const p1, 0x7f0d0037

    .line 108
    .line 109
    .line 110
    invoke-static {v1, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    iget-boolean p1, v1, Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;->f:Z

    .line 115
    .line 116
    if-eqz p1, :cond_4

    .line 117
    .line 118
    const p1, 0x7f0d006e

    .line 119
    .line 120
    .line 121
    const v2, 0x7f0d006e

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_4
    const p1, 0x7f0d0082

    .line 126
    .line 127
    .line 128
    const v2, 0x7f0d0082

    .line 129
    .line 130
    .line 131
    :goto_0
    const/4 v3, 0x0

    .line 132
    const/4 v4, 0x0

    .line 133
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    const/4 p1, -0x1

    .line 137
    invoke-virtual {v1, p1}, Landroid/app/Activity;->setResult(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 141
    .line 142
    .line 143
    :cond_5
    return-void

    .line 144
    nop

    .line 145
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
