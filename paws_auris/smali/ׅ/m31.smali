.class public final Lׅ/m31;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;


# instance fields
.field public final A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/m31;->B:I

    iput-object p1, p0, Lׅ/m31;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/m31;->X:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/uz0;)V
    .locals 2

    const/4 v0, 0x1

    iput v0, p0, Lׅ/m31;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lׅ/m31;->A:Ljava/lang/Object;

    .line 4
    new-instance v0, Lׅ/u70;

    const/16 v1, 0x19

    invoke-direct {v0, v1, p1}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    iput-object v0, p0, Lׅ/m31;->X:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 6

    .line 1
    iget p4, p0, Lׅ/m31;->B:I

    .line 2
    .line 3
    packed-switch p4, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const p3, 0x7f0d03ea

    .line 7
    .line 8
    .line 9
    if-ne p2, p3, :cond_0

    .line 10
    .line 11
    invoke-interface {p1, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    instance-of p1, p5, Landroid/net/Uri;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    new-instance v4, Landroid/os/Bundle;

    .line 19
    .line 20
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string p1, "uri"

    .line 24
    .line 25
    check-cast p5, Landroid/os/Parcelable;

    .line 26
    .line 27
    invoke-virtual {v4, p1, p5}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 31
    .line 32
    iget-object p1, p0, Lׅ/m31;->A:Ljava/lang/Object;

    .line 33
    .line 34
    move-object v1, p1

    .line 35
    check-cast v1, Landroid/net/Uri;

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    const/16 v5, 0x10

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-direct/range {v0 .. v5}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lׅ/m31;->X:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Landroid/content/Context;

    .line 47
    .line 48
    const p2, 0x7f0d0037

    .line 49
    .line 50
    .line 51
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const p2, 0x7f0d0465

    .line 56
    .line 57
    .line 58
    const/4 p3, 0x0

    .line 59
    invoke-interface {p1, p2, p3, p3, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_0
    return-void

    .line 63
    :pswitch_0
    iget-object p3, p0, Lׅ/m31;->A:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p3, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 66
    .line 67
    const p4, 0x7f0d03e8

    .line 68
    .line 69
    .line 70
    if-ne p2, p4, :cond_1

    .line 71
    .line 72
    invoke-interface {p1, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 73
    .line 74
    .line 75
    instance-of p1, p5, Landroid/net/Uri;

    .line 76
    .line 77
    if-eqz p1, :cond_1

    .line 78
    .line 79
    iget-object p1, p3, Lcom/auris/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 80
    .line 81
    const-string p2, "uri"

    .line 82
    .line 83
    check-cast p5, Landroid/os/Parcelable;

    .line 84
    .line 85
    invoke-virtual {p1, p2, p5}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lׅ/m31;->X:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p1, Landroid/content/Context;

    .line 91
    .line 92
    const p2, 0x7f0d0037

    .line 93
    .line 94
    .line 95
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const p2, 0x7f0d0463

    .line 100
    .line 101
    .line 102
    const/4 p4, 0x0

    .line 103
    invoke-interface {p1, p2, p4, p4, p3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_1
    return-void

    .line 107
    :pswitch_1
    const p1, 0x7f0d0669

    .line 108
    .line 109
    .line 110
    if-ne p2, p1, :cond_2

    .line 111
    .line 112
    iget-object p1, p0, Lׅ/m31;->A:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast p1, Landroid/os/Handler;

    .line 115
    .line 116
    iget-object p2, p0, Lׅ/m31;->X:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast p2, Lׅ/u70;

    .line 119
    .line 120
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 124
    .line 125
    .line 126
    :cond_2
    return-void

    .line 127
    :pswitch_2
    const p1, 0x7f0d0049

    .line 128
    .line 129
    .line 130
    if-ne p2, p1, :cond_3

    .line 131
    .line 132
    and-int/lit8 p1, p3, 0x20

    .line 133
    .line 134
    if-eqz p1, :cond_3

    .line 135
    .line 136
    iget-object p1, p0, Lׅ/m31;->A:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast p1, Landroid/content/DialogInterface;

    .line 139
    .line 140
    check-cast p1, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 141
    .line 142
    const p2, 0x7f0801b7

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1, p2}, Lcom/auris/widget/app/PseudoAlertDialog;->toToast(I)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 146
    .line 147
    .line 148
    iget-object p1, p0, Lׅ/m31;->X:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast p1, Lcom/auris/widget/MsgBus;

    .line 151
    .line 152
    invoke-interface {p1, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 153
    .line 154
    .line 155
    :cond_3
    return-void

    .line 156
    nop

    .line 157
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
