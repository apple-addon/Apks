.class public final synthetic Lׅ/wz;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/wz;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/wz;->A:Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;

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
    .locals 14

    .line 1
    iget p1, p0, Lׅ/wz;->B:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    const v1, 0x7f0d0037

    .line 5
    .line 6
    .line 7
    const-string v2, "eq_preset_song_bind_data"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const v4, 0x7f0d0615

    .line 11
    .line 12
    .line 13
    const v5, 0x7f0d060d

    .line 14
    .line 15
    .line 16
    const-class v6, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;

    .line 17
    .line 18
    const/4 v7, 0x0

    .line 19
    packed-switch p1, :pswitch_data_0

    .line 20
    .line 21
    .line 22
    iget-object v9, p0, Lׅ/wz;->A:Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;

    .line 23
    .line 24
    iget-object v13, v9, Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;->f:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 25
    .line 26
    if-nez v13, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    iget-object p1, v13, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 30
    .line 31
    invoke-virtual {v9, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-static {v6, v5, v4}, Lׅ/tt0;->p(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;

    .line 40
    .line 41
    const/4 v5, 0x1

    .line 42
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    const/4 v6, 0x0

    .line 47
    :goto_0
    iget-object v8, v4, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->Р:[Lׅ/ce1;

    .line 48
    .line 49
    array-length v10, v8

    .line 50
    if-ge v6, v10, :cond_1

    .line 51
    .line 52
    aget-object v8, v8, v6

    .line 53
    .line 54
    iget-object v8, v8, Lׅ/ce1;->В:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v10

    .line 60
    invoke-virtual {p1, v8, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 61
    .line 62
    .line 63
    add-int/lit8 v6, v6, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    const-string v4, "__unbind_from_all_track_ids"

    .line 67
    .line 68
    invoke-virtual {p1, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 69
    .line 70
    .line 71
    const-string v4, "__unbind_from_all_devices"

    .line 72
    .line 73
    invoke-virtual {p1, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 74
    .line 75
    .line 76
    new-instance p1, Lׅ/s71;

    .line 77
    .line 78
    invoke-direct {p1, v7, v3, v2}, Lׅ/s71;-><init>(ILׅ/rv0;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iput-object p1, v13, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->K:Lׅ/uy1;

    .line 82
    .line 83
    invoke-static {v9, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    const/4 v11, 0x0

    .line 88
    const/4 v12, 0x0

    .line 89
    const v10, 0x7f0d006d

    .line 90
    .line 91
    .line 92
    invoke-interface/range {v8 .. v13}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v9, v0}, Landroid/app/Activity;->setResult(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v9}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 99
    .line 100
    .line 101
    :goto_1
    return-void

    .line 102
    :pswitch_0
    sget p1, Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;->g:I

    .line 103
    .line 104
    iget-object p1, p0, Lׅ/wz;->A:Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;

    .line 105
    .line 106
    invoke-virtual {p1, v7}, Landroid/app/Activity;->setResult(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :pswitch_1
    move-object p1, v2

    .line 114
    iget-object v2, p0, Lׅ/wz;->A:Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;

    .line 115
    .line 116
    move-object v8, v6

    .line 117
    iget-object v6, v2, Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;->f:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 118
    .line 119
    if-nez v6, :cond_2

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_2
    iget-object v9, v6, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 123
    .line 124
    invoke-virtual {v2, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    invoke-static {v8, v5, v4}, Lׅ/tt0;->p(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    check-cast v4, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;

    .line 133
    .line 134
    invoke-virtual {v4, v9}, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->B(Landroid/content/ContentValues;)Z

    .line 135
    .line 136
    .line 137
    new-instance v4, Lׅ/s71;

    .line 138
    .line 139
    invoke-direct {v4, v7, v3, p1}, Lׅ/s71;-><init>(ILׅ/rv0;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    iput-object v4, v6, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->K:Lׅ/uy1;

    .line 143
    .line 144
    invoke-static {v2, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    const/4 v4, 0x0

    .line 149
    const/4 v5, 0x0

    .line 150
    const v3, 0x7f0d006d

    .line 151
    .line 152
    .line 153
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2, v0}, Landroid/app/Activity;->setResult(I)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 160
    .line 161
    .line 162
    :goto_2
    return-void

    .line 163
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
