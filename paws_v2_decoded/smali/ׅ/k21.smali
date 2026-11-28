.class public final Lׅ/k21;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/k21;->B:I

    iput-object p1, p0, Lׅ/k21;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/k21;->X:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/oy0;)V
    .locals 2

    const/4 v0, 0x1

    iput v0, p0, Lׅ/k21;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lׅ/k21;->A:Ljava/lang/Object;

    .line 4
    new-instance v0, Lׅ/f50;

    const/16 v1, 0x1c

    invoke-direct {v0, v1, p1}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    iput-object v0, p0, Lׅ/k21;->X:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    iget v4, v0, Lׅ/k21;->B:I

    .line 10
    .line 11
    const v5, 0x7f0d0037

    .line 12
    .line 13
    .line 14
    const-string v6, "uri"

    .line 15
    .line 16
    const/4 v7, 0x0

    .line 17
    iget-object v8, v0, Lׅ/k21;->X:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v9, v0, Lׅ/k21;->A:Ljava/lang/Object;

    .line 20
    .line 21
    packed-switch v4, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    const v4, 0x7f0d03ea

    .line 25
    .line 26
    .line 27
    if-ne v2, v4, :cond_0

    .line 28
    .line 29
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    .line 32
    instance-of v1, v3, Landroid/net/Uri;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    new-instance v14, Landroid/os/Bundle;

    .line 37
    .line 38
    invoke-direct {v14}, Landroid/os/Bundle;-><init>()V

    .line 39
    .line 40
    .line 41
    move-object v1, v3

    .line 42
    check-cast v1, Landroid/os/Parcelable;

    .line 43
    .line 44
    invoke-virtual {v14, v6, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 45
    .line 46
    .line 47
    new-instance v10, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 48
    .line 49
    move-object v11, v9

    .line 50
    check-cast v11, Landroid/net/Uri;

    .line 51
    .line 52
    const/4 v13, 0x0

    .line 53
    const/16 v15, 0x10

    .line 54
    .line 55
    const/4 v12, 0x0

    .line 56
    invoke-direct/range {v10 .. v15}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 57
    .line 58
    .line 59
    check-cast v8, Landroid/content/Context;

    .line 60
    .line 61
    invoke-static {v8, v5}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const v2, 0x7f0d0465

    .line 66
    .line 67
    .line 68
    invoke-interface {v1, v2, v7, v7, v10}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_0
    return-void

    .line 72
    :pswitch_0
    check-cast v9, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 73
    .line 74
    const v4, 0x7f0d03e8

    .line 75
    .line 76
    .line 77
    if-ne v2, v4, :cond_1

    .line 78
    .line 79
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 80
    .line 81
    .line 82
    instance-of v1, v3, Landroid/net/Uri;

    .line 83
    .line 84
    if-eqz v1, :cond_1

    .line 85
    .line 86
    iget-object v1, v9, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 87
    .line 88
    move-object v2, v3

    .line 89
    check-cast v2, Landroid/os/Parcelable;

    .line 90
    .line 91
    invoke-virtual {v1, v6, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 92
    .line 93
    .line 94
    check-cast v8, Landroid/content/Context;

    .line 95
    .line 96
    invoke-static {v8, v5}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    const v2, 0x7f0d0463

    .line 101
    .line 102
    .line 103
    invoke-interface {v1, v2, v7, v7, v9}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_1
    return-void

    .line 107
    :pswitch_1
    const v1, 0x7f0d0669

    .line 108
    .line 109
    .line 110
    if-ne v2, v1, :cond_2

    .line 111
    .line 112
    check-cast v9, Landroid/os/Handler;

    .line 113
    .line 114
    check-cast v8, Lׅ/f50;

    .line 115
    .line 116
    invoke-virtual {v9, v8}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v9, v8}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 120
    .line 121
    .line 122
    :cond_2
    return-void

    .line 123
    :pswitch_2
    const v1, 0x7f0d0049

    .line 124
    .line 125
    .line 126
    if-ne v2, v1, :cond_3

    .line 127
    .line 128
    and-int/lit8 v1, p3, 0x20

    .line 129
    .line 130
    if-eqz v1, :cond_3

    .line 131
    .line 132
    check-cast v9, Landroid/content/DialogInterface;

    .line 133
    .line 134
    check-cast v9, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 135
    .line 136
    const v1, 0x7f08021e

    .line 137
    .line 138
    .line 139
    invoke-virtual {v9, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 140
    .line 141
    .line 142
    check-cast v8, Lcom/maxmpz/widget/MsgBus;

    .line 143
    .line 144
    invoke-interface {v8, v0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 145
    .line 146
    .line 147
    :cond_3
    return-void

    .line 148
    nop

    .line 149
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
