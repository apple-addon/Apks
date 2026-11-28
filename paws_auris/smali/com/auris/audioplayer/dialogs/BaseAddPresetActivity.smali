.class public abstract Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;
.super Lcom/auris/audioplayer/BaseDialogActivity;
.source "_"

# interfaces
.implements Landroid/text/TextWatcher;


# static fields
.field public static final synthetic l:I


# instance fields
.field public f:Lcom/auris/widget/base/AutoCompleteTextView;

.field public g:Lcom/auris/widget/base/FastButton;

.field public h:Lcom/auris/widget/StateBus;

.field public i:J

.field public j:Ljava/lang/String;

.field public k:Lׅ/t8;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auris/audioplayer/BaseDialogActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public H()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "name=? COLLATE NOCASE"

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract K()[Ljava/lang/String;
.end method

.method public abstract P(Z)Landroid/net/Uri;
.end method

.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/auris/audioplayer/BaseDialogActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const p1, 0x7f0d0035

    .line 12
    .line 13
    .line 14
    invoke-static {p0, p1}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->h:Lcom/auris/widget/StateBus;

    .line 19
    .line 20
    const v0, 0x7f0d0234

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/auris/widget/base/FastButton;

    .line 28
    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auris/audioplayer/BaseDialogActivity;->finish()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    const v1, 0x7f08081d

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 39
    .line 40
    .line 41
    new-instance v1, Lׅ/nc;

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-direct {v1, p0, v2}, Lׅ/nc;-><init>(Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->g:Lcom/auris/widget/base/FastButton;

    .line 51
    .line 52
    const v0, 0x7f0d0233

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/auris/widget/base/FastButton;

    .line 60
    .line 61
    const v1, 0x7f0800f9

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 65
    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    new-instance v1, Lׅ/nc;

    .line 72
    .line 73
    const/4 v2, 0x1

    .line 74
    invoke-direct {v1, p0, v2}, Lׅ/nc;-><init>(Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 78
    .line 79
    .line 80
    const v0, 0x7f0d0232

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const/16 v1, 0x8

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 90
    .line 91
    .line 92
    const v0, 0x7f0d0235

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Lcom/auris/widget/base/AutoCompleteTextView;

    .line 100
    .line 101
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->f:Lcom/auris/widget/base/AutoCompleteTextView;

    .line 102
    .line 103
    const v1, 0x7f0807b1

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setHint(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->О(Lcom/auris/widget/StateBus;)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->j:Ljava/lang/String;

    .line 113
    .line 114
    invoke-static {p1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-nez p1, :cond_2

    .line 119
    .line 120
    const p1, 0x7f080821

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->j:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->К(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_2
    const-wide/16 v1, 0x0

    .line 133
    .line 134
    const/4 p1, 0x0

    .line 135
    invoke-virtual {p0, p1, v1, v2}, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->p(Ljava/lang/String;J)V

    .line 136
    .line 137
    .line 138
    :goto_0
    iget-object p1, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->j:Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0}, Landroid/widget/EditText;->selectAll()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, p0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 147
    .line 148
    .line 149
    new-instance p1, Lׅ/qc;

    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->Р()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-direct {p1, p0, p0, v1}, Lׅ/qc;-><init>(Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0, p1}, Landroid/widget/AutoCompleteTextView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 159
    .line 160
    .line 161
    return-void
.end method

.method public final onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auris/audioplayer/common/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->о()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->о()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->f:Lcom/auris/widget/base/AutoCompleteTextView;

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-string p1, ""

    .line 24
    .line 25
    :goto_0
    iget-object p2, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->j:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {p1, p2}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-nez p2, :cond_1

    .line 32
    .line 33
    const-wide/16 p2, 0x0

    .line 34
    .line 35
    iput-wide p2, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->i:J

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->К(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method

.method public final p(Ljava/lang/String;J)V
    .locals 0

    .line 1
    iput-wide p2, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->i:J

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->j:Ljava/lang/String;

    .line 4
    .line 5
    const p1, 0x7f080821

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->g:Lcom/auris/widget/base/FastButton;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const p2, 0x7f08081d

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public y(Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final К(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "__DataAPI"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lׅ/fs;

    .line 12
    .line 13
    iget-object v1, v0, Lׅ/fs;->А:Lׅ/p20;

    .line 14
    .line 15
    new-instance v2, Lׅ/rc;

    .line 16
    .line 17
    invoke-direct {v2, p1}, Lׅ/rc;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->k:Lׅ/t8;

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    new-instance p1, Lׅ/oc;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {p1, p0, v0, v3}, Lׅ/oc;-><init>(Lcom/auris/widget/MsgBusSubscriber;Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Lׅ/p20;->B()Lׅ/hd;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p1, Lׅ/j01;->X:Lׅ/l20;

    .line 35
    .line 36
    new-instance v0, Lׅ/t8;

    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    invoke-direct {v0, v3, p0}, Lׅ/t8;-><init>(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Lׅ/j01;->А(Lׅ/j01;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, v1, Lׅ/p20;->В:Lׅ/gd;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Lׅ/j01;->y(Lׅ/l20;)V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->k:Lׅ/t8;

    .line 51
    .line 52
    move-object p1, v0

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-virtual {p1}, Lׅ/j01;->В()V

    .line 55
    .line 56
    .line 57
    :goto_0
    invoke-virtual {p1, v2}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public Н(Lׅ/rc;)[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p1, p1, Lׅ/rc;->В:Ljava/lang/String;

    .line 2
    .line 3
    filled-new-array {p1}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public abstract О(Lcom/auris/widget/StateBus;)V
.end method

.method public abstract Р()Ljava/lang/String;
.end method

.method public final о()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->f:Lcom/auris/widget/base/AutoCompleteTextView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auris/audioplayer/dialogs/BaseAddPresetActivity;->g:Lcom/auris/widget/base/FastButton;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-virtual {v1, v0}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    const/4 v0, 0x1

    .line 33
    invoke-virtual {v1, v0}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public р()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract у()V
.end method
