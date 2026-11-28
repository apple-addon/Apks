.class public final Lׅ/la;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/la;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/la;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 1

    .line 1
    iget p3, p0, Lׅ/la;->B:I

    .line 2
    .line 3
    packed-switch p3, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const p3, 0x7f0d03ea

    .line 7
    .line 8
    .line 9
    if-ne p2, p3, :cond_2

    .line 10
    .line 11
    invoke-interface {p1, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    instance-of p1, p5, Landroid/net/Uri;

    .line 15
    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    check-cast p5, Landroid/net/Uri;

    .line 19
    .line 20
    iget-object p1, p0, Lׅ/la;->A:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Lׅ/cf0;

    .line 23
    .line 24
    iget-object p2, p1, Lׅ/cf0;->A:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 25
    .line 26
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const-string p3, "null cannot be cast to non-null type com.auris.widget.StateBusHost"

    .line 31
    .line 32
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    check-cast p2, Lׅ/ix1;

    .line 36
    .line 37
    const p3, 0x7f0d015b

    .line 38
    .line 39
    .line 40
    invoke-interface {p2, p3}, Lׅ/ix1;->B(I)Lcom/auris/widget/StateBus;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    const p3, 0x7f0d03f8

    .line 45
    .line 46
    .line 47
    invoke-interface {p2, p3}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_0

    .line 52
    .line 53
    const-string p2, "ImporterHelper"

    .line 54
    .line 55
    const-string p3, "skipping service run, device is shutting down"

    .line 56
    .line 57
    invoke-static {p2, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    iget-object p1, p1, Lׅ/cf0;->X:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 61
    .line 62
    if-eqz p1, :cond_2

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog;->forceDismiss()Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    iget-object p2, p1, Lׅ/cf0;->X:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 69
    .line 70
    if-eqz p2, :cond_1

    .line 71
    .line 72
    const p3, 0x7f0809cd

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2, p3}, Lcom/auris/widget/app/PseudoAlertDialog;->toProgress(I)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 76
    .line 77
    .line 78
    :cond_1
    sget-object p2, Lׅ/d12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 79
    .line 80
    new-instance p3, Lׅ/ka;

    .line 81
    .line 82
    const/16 p4, 0xc

    .line 83
    .line 84
    invoke-direct {p3, p1, p4, p5}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2, p3}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    :goto_0
    return-void

    .line 91
    :pswitch_0
    const p3, 0x7f0d03e8

    .line 92
    .line 93
    .line 94
    if-ne p2, p3, :cond_4

    .line 95
    .line 96
    invoke-interface {p1, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 97
    .line 98
    .line 99
    instance-of p1, p5, Landroid/net/Uri;

    .line 100
    .line 101
    if-eqz p1, :cond_4

    .line 102
    .line 103
    iget-object p1, p0, Lׅ/la;->A:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast p1, Lׅ/y20;

    .line 106
    .line 107
    check-cast p5, Landroid/net/Uri;

    .line 108
    .line 109
    iget-object p2, p1, Lׅ/y20;->y:Lׅ/s;

    .line 110
    .line 111
    iget-object p3, p1, Lׅ/y20;->X:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 112
    .line 113
    if-eqz p3, :cond_3

    .line 114
    .line 115
    const/4 p4, 0x0

    .line 116
    invoke-virtual {p3, p4}, Lcom/auris/widget/app/PseudoAlertDialog;->setCancelable(Z)Lcom/auris/widget/app/PseudoAlertDialog;

    .line 117
    .line 118
    .line 119
    :cond_3
    sget-object p3, Lׅ/d12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 120
    .line 121
    new-instance p4, Lׅ/m;

    .line 122
    .line 123
    const/4 v0, 0x5

    .line 124
    invoke-direct {p4, p1, p5, p2, v0}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p3, p4}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 128
    .line 129
    .line 130
    :cond_4
    return-void

    .line 131
    :pswitch_1
    const p3, 0x7f0d03ea

    .line 132
    .line 133
    .line 134
    if-ne p2, p3, :cond_7

    .line 135
    .line 136
    invoke-interface {p1, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 137
    .line 138
    .line 139
    instance-of p1, p5, Landroid/net/Uri;

    .line 140
    .line 141
    if-eqz p1, :cond_7

    .line 142
    .line 143
    check-cast p5, Landroid/net/Uri;

    .line 144
    .line 145
    iget-object p1, p0, Lׅ/la;->A:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast p1, Lׅ/ma;

    .line 148
    .line 149
    iget-object p2, p1, Lׅ/ma;->А:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 150
    .line 151
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    const-string p3, "null cannot be cast to non-null type com.auris.widget.StateBusHost"

    .line 156
    .line 157
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    check-cast p2, Lׅ/ix1;

    .line 161
    .line 162
    const p3, 0x7f0d015b

    .line 163
    .line 164
    .line 165
    invoke-interface {p2, p3}, Lׅ/ix1;->B(I)Lcom/auris/widget/StateBus;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    const p3, 0x7f0d03f8

    .line 170
    .line 171
    .line 172
    invoke-interface {p2, p3}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 173
    .line 174
    .line 175
    move-result p2

    .line 176
    if-eqz p2, :cond_5

    .line 177
    .line 178
    const-string p2, "AutoEqImporterHelper"

    .line 179
    .line 180
    const-string p3, "skipping service run, device is shutting down"

    .line 181
    .line 182
    invoke-static {p2, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 183
    .line 184
    .line 185
    iget-object p1, p1, Lׅ/ma;->A:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 186
    .line 187
    if-eqz p1, :cond_7

    .line 188
    .line 189
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog;->forceDismiss()Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 190
    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_5
    iget-object p2, p1, Lׅ/ma;->A:Lcom/auris/widget/app/PseudoAlertDialog;

    .line 194
    .line 195
    if-eqz p2, :cond_6

    .line 196
    .line 197
    const p3, 0x7f0809cd

    .line 198
    .line 199
    .line 200
    invoke-virtual {p2, p3}, Lcom/auris/widget/app/PseudoAlertDialog;->toProgress(I)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 201
    .line 202
    .line 203
    :cond_6
    sget-object p2, Lׅ/d12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 204
    .line 205
    new-instance p3, Lׅ/ka;

    .line 206
    .line 207
    const/4 p4, 0x0

    .line 208
    invoke-direct {p3, p1, p4, p5}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p2, p3}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 212
    .line 213
    .line 214
    :cond_7
    :goto_1
    return-void

    .line 215
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
