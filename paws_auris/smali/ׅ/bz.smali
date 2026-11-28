.class public final Lׅ/bz;
.super Lׅ/j01;
.source "_"


# instance fields
.field public final synthetic H:Lcom/auris/audioplayer/dialogs/EditNameActivity;

.field public final synthetic K:I


# direct methods
.method public synthetic constructor <init>(Lcom/auris/audioplayer/dialogs/EditNameActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/bz;->K:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/bz;->H:Lcom/auris/audioplayer/dialogs/EditNameActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Lׅ/j01;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    iget v0, p0, Lׅ/bz;->K:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lׅ/dz;

    .line 7
    .line 8
    iget-object p1, p1, Lׅ/dz;->A:Landroid/database/Cursor;

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-lez v2, :cond_0

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v2, 0x0

    .line 29
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 v2, 0x0

    .line 34
    :goto_1
    iget-object p1, p0, Lׅ/bz;->H:Lcom/auris/audioplayer/dialogs/EditNameActivity;

    .line 35
    .line 36
    iget-object v3, p1, Lcom/auris/audioplayer/dialogs/EditNameActivity;->h:Lcom/auris/widget/base/EditText;

    .line 37
    .line 38
    iget-object v4, p1, Lcom/auris/audioplayer/dialogs/EditNameActivity;->i:Lcom/auris/widget/base/FastButton;

    .line 39
    .line 40
    if-eqz v3, :cond_4

    .line 41
    .line 42
    if-eqz v4, :cond_4

    .line 43
    .line 44
    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-nez v5, :cond_2

    .line 61
    .line 62
    invoke-virtual {v4, v1}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    xor-int/lit8 v1, v2, 0x1

    .line 67
    .line 68
    invoke-virtual {v4, v1}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 69
    .line 70
    .line 71
    if-eqz v2, :cond_3

    .line 72
    .line 73
    const v1, 0x7f0803e4

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    const/4 p1, 0x0

    .line 85
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    .line 86
    .line 87
    .line 88
    :cond_4
    :goto_2
    return v0

    .line 89
    :pswitch_0
    check-cast p1, Lׅ/dz;

    .line 90
    .line 91
    iget-object v0, p0, Lׅ/bz;->H:Lcom/auris/audioplayer/dialogs/EditNameActivity;

    .line 92
    .line 93
    iget-object v0, v0, Lcom/auris/audioplayer/dialogs/EditNameActivity;->h:Lcom/auris/widget/base/EditText;

    .line 94
    .line 95
    if-eqz v0, :cond_5

    .line 96
    .line 97
    iget-object p1, p1, Lׅ/dz;->B:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, Landroid/widget/EditText;->selectAll()V

    .line 103
    .line 104
    .line 105
    :cond_5
    const/4 p1, 0x1

    .line 106
    return p1

    .line 107
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
