.class public final Lׅ/la;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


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
.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 7

    .line 1
    iget p3, p0, Lׅ/la;->B:I

    .line 2
    .line 3
    const/4 p4, 0x0

    .line 4
    const v0, 0x7f080a97

    .line 5
    .line 6
    .line 7
    const-string v1, "skipping service run, device is shutting down"

    .line 8
    .line 9
    const v2, 0x7f0d03f8

    .line 10
    .line 11
    .line 12
    const v3, 0x7f0d015b

    .line 13
    .line 14
    .line 15
    const-string v4, "null cannot be cast to non-null type com.maxmpz.widget.StateBusHost"

    .line 16
    .line 17
    const v5, 0x7f0d03ea

    .line 18
    .line 19
    .line 20
    iget-object v6, p0, Lׅ/la;->A:Ljava/lang/Object;

    .line 21
    .line 22
    packed-switch p3, :pswitch_data_0

    .line 23
    .line 24
    .line 25
    if-ne p2, v5, :cond_2

    .line 26
    .line 27
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    .line 30
    instance-of p1, p5, Landroid/net/Uri;

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    check-cast p5, Landroid/net/Uri;

    .line 35
    .line 36
    check-cast v6, Lׅ/ne0;

    .line 37
    .line 38
    iget-object p1, v6, Lׅ/ne0;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast p1, Lׅ/bx1;

    .line 48
    .line 49
    invoke-interface {p1, v3}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-interface {p1, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_0

    .line 58
    .line 59
    const-string p1, "ImporterHelper"

    .line 60
    .line 61
    invoke-static {p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    iget-object p1, v6, Lׅ/ne0;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 65
    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->forceDismiss()Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    iget-object p1, v6, Lׅ/ne0;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 73
    .line 74
    if-eqz p1, :cond_1

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toProgress(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 77
    .line 78
    .line 79
    :cond_1
    sget-object p1, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 80
    .line 81
    new-instance p2, Lׅ/ka;

    .line 82
    .line 83
    const/16 p3, 0xf

    .line 84
    .line 85
    invoke-direct {p2, v6, p3, p5}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, p2}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 89
    .line 90
    .line 91
    :cond_2
    :goto_0
    return-void

    .line 92
    :pswitch_0
    const p3, 0x7f0d03e8

    .line 93
    .line 94
    .line 95
    if-ne p2, p3, :cond_4

    .line 96
    .line 97
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 98
    .line 99
    .line 100
    instance-of p1, p5, Landroid/net/Uri;

    .line 101
    .line 102
    if-eqz p1, :cond_4

    .line 103
    .line 104
    check-cast v6, Lׅ/m10;

    .line 105
    .line 106
    check-cast p5, Landroid/net/Uri;

    .line 107
    .line 108
    iget-object p1, v6, Lׅ/m10;->y:Lׅ/s;

    .line 109
    .line 110
    iget-object p2, v6, Lׅ/m10;->X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 111
    .line 112
    if-eqz p2, :cond_3

    .line 113
    .line 114
    invoke-virtual {p2, p4}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->setCancelable(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 115
    .line 116
    .line 117
    :cond_3
    sget-object p2, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 118
    .line 119
    new-instance p3, Lׅ/m;

    .line 120
    .line 121
    const/4 p4, 0x5

    .line 122
    invoke-direct {p3, v6, p5, p1, p4}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2, p3}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 126
    .line 127
    .line 128
    :cond_4
    return-void

    .line 129
    :pswitch_1
    if-ne p2, v5, :cond_7

    .line 130
    .line 131
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 132
    .line 133
    .line 134
    instance-of p1, p5, Landroid/net/Uri;

    .line 135
    .line 136
    if-eqz p1, :cond_7

    .line 137
    .line 138
    check-cast p5, Landroid/net/Uri;

    .line 139
    .line 140
    check-cast v6, Lׅ/ma;

    .line 141
    .line 142
    iget-object p1, v6, Lׅ/ma;->А:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 143
    .line 144
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-static {p1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    check-cast p1, Lׅ/bx1;

    .line 152
    .line 153
    invoke-interface {p1, v3}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-interface {p1, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    if-eqz p1, :cond_5

    .line 162
    .line 163
    const-string p1, "AutoEqImporterHelper"

    .line 164
    .line 165
    invoke-static {p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    iget-object p1, v6, Lׅ/ma;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 169
    .line 170
    if-eqz p1, :cond_7

    .line 171
    .line 172
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->forceDismiss()Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 173
    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_5
    iget-object p1, v6, Lׅ/ma;->A:Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 177
    .line 178
    if-eqz p1, :cond_6

    .line 179
    .line 180
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toProgress(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 181
    .line 182
    .line 183
    :cond_6
    sget-object p1, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 184
    .line 185
    new-instance p2, Lׅ/ka;

    .line 186
    .line 187
    invoke-direct {p2, v6, p4, p5}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p1, p2}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 191
    .line 192
    .line 193
    :cond_7
    :goto_1
    return-void

    .line 194
    nop

    .line 195
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
