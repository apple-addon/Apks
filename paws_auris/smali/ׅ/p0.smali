.class public final synthetic Lׅ/p0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/p0;->B:I

    .line 2
    .line 3
    iput-object p3, p0, Lׅ/p0;->X:Ljava/lang/Object;

    .line 4
    .line 5
    iput p1, p0, Lׅ/p0;->A:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/p0;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    packed-switch v0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lׅ/p0;->X:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lׅ/cy0;

    .line 10
    .line 11
    iget v1, p0, Lׅ/p0;->A:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lׅ/cy0;->i(I)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_0
    iget-object v0, p0, Lׅ/p0;->X:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lcom/auris/audioplayer/dialogs/PlaylistsExportActivity;

    .line 20
    .line 21
    iget v2, p0, Lׅ/p0;->A:I

    .line 22
    .line 23
    sget v3, Lcom/auris/audioplayer/dialogs/PlaylistsExportActivity;->h:I

    .line 24
    .line 25
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const/4 v3, 0x1

    .line 30
    new-array v3, v3, [Ljava/lang/Object;

    .line 31
    .line 32
    aput-object v2, v3, v1

    .line 33
    .line 34
    const v1, 0x7f0805fb

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    invoke-static {v0}, Lcom/auris/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    const/4 v5, 0x0

    .line 46
    const/16 v9, 0x3e8

    .line 47
    .line 48
    const/4 v7, 0x0

    .line 49
    const/4 v8, 0x1

    .line 50
    invoke-virtual/range {v4 .. v9}, Lcom/auris/widget/base/DialogBehavior;->c(ILjava/lang/CharSequence;Ljava/lang/CharSequence;ZI)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_1
    iget-object v0, p0, Lׅ/p0;->X:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, Landroid/content/Context;

    .line 57
    .line 58
    iget v1, p0, Lׅ/p0;->A:I

    .line 59
    .line 60
    invoke-static {v0, v1}, Lׅ/l11;->В(Landroid/content/Context;I)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :pswitch_2
    iget-object v0, p0, Lׅ/p0;->X:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v0, Lׅ/ma;

    .line 67
    .line 68
    iget v2, p0, Lׅ/p0;->A:I

    .line 69
    .line 70
    iget-boolean v3, v0, Lׅ/na;->B:Z

    .line 71
    .line 72
    if-nez v3, :cond_0

    .line 73
    .line 74
    iget-object v3, v0, Lׅ/ma;->A:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 75
    .line 76
    if-eqz v3, :cond_0

    .line 77
    .line 78
    iget-object v4, v0, Lׅ/na;->В:Landroid/content/Context;

    .line 79
    .line 80
    const v5, 0x7f0801b7

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    iget-object v0, v0, Lׅ/na;->В:Landroid/content/Context;

    .line 88
    .line 89
    const v5, 0x7f0802b5

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-static {v2, v0}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const/16 v2, 0x7d0

    .line 105
    .line 106
    invoke-virtual {v3, v1, v4, v0, v2}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 107
    .line 108
    .line 109
    :cond_0
    return-void

    .line 110
    :pswitch_3
    iget-object v0, p0, Lׅ/p0;->X:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v0, Lׅ/r0;

    .line 113
    .line 114
    iget v1, p0, Lׅ/p0;->A:I

    .line 115
    .line 116
    iget-object v0, v0, Lׅ/r0;->B:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v0, Lׅ/s0;

    .line 119
    .line 120
    iget-object v0, v0, Lׅ/s0;->A:Lׅ/nq1;

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Lׅ/nq1;->W(I)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :pswitch_4
    iget-object v0, p0, Lׅ/p0;->X:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v0, Lׅ/s0;

    .line 129
    .line 130
    iget v1, p0, Lׅ/p0;->A:I

    .line 131
    .line 132
    iget-object v0, v0, Lׅ/s0;->A:Lׅ/nq1;

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Lׅ/nq1;->W(I)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    nop

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
