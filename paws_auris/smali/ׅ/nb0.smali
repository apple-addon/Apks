.class public final Lׅ/nb0;
.super Landroid/content/BroadcastReceiver;
.source "_"


# static fields
.field public static A:J

.field public static B:I

.field public static А:J

.field public static final synthetic х:I


# instance fields
.field public final synthetic В:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/nb0;->В:I

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final В(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/nb0;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const-string v0, "android.intent.action.CLOSE_SYSTEM_DIALOGS"

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p2}, Landroid/os/BaseBundle;->size()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 32
    .line 33
    .line 34
    move-result-wide p1

    .line 35
    sput-wide p1, Lׅ/nb0;->A:J

    .line 36
    .line 37
    :cond_1
    return-void

    .line 38
    :pswitch_1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v1, "android.media.AUDIO_BECOMING_NOISY"

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/4 v1, 0x1

    .line 49
    const/4 v2, 0x0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 53
    .line 54
    const/16 v0, 0x1a

    .line 55
    .line 56
    if-ge p2, v0, :cond_2

    .line 57
    .line 58
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 59
    .line 60
    .line 61
    move-result-wide v3

    .line 62
    sget-wide v5, Lׅ/nb0;->А:J

    .line 63
    .line 64
    sub-long/2addr v3, v5

    .line 65
    const-wide/16 v5, 0x3e8

    .line 66
    .line 67
    cmp-long p2, v3, v5

    .line 68
    .line 69
    if-gez p2, :cond_2

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_2
    const/4 p2, 0x0

    .line 73
    const/4 v4, 0x1

    .line 74
    const/4 v8, 0x1

    .line 75
    goto :goto_2

    .line 76
    :cond_3
    const-string v0, "state"

    .line 77
    .line 78
    invoke-virtual {p2, v0, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    sget v3, Lׅ/nb0;->B:I

    .line 83
    .line 84
    if-ne v3, v0, :cond_4

    .line 85
    .line 86
    const/high16 p1, -0x80000000

    .line 87
    .line 88
    sput p1, Lׅ/nb0;->B:I

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_4
    const-string v3, "portName"

    .line 92
    .line 93
    invoke-virtual {p2, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    if-eqz p2, :cond_5

    .line 98
    .line 99
    const-string v3, "USB-Audio"

    .line 100
    .line 101
    invoke-static {p2, v3}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result p2

    .line 105
    if-eqz p2, :cond_5

    .line 106
    .line 107
    const/4 p2, 0x1

    .line 108
    goto :goto_0

    .line 109
    :cond_5
    const/4 p2, 0x0

    .line 110
    :goto_0
    if-eqz v0, :cond_7

    .line 111
    .line 112
    if-eq v0, v1, :cond_6

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_6
    const/4 v4, 0x0

    .line 116
    :goto_1
    const/4 v8, 0x0

    .line 117
    goto :goto_2

    .line 118
    :cond_7
    const/4 v4, 0x1

    .line 119
    goto :goto_1

    .line 120
    :goto_2
    if-eqz p2, :cond_8

    .line 121
    .line 122
    const/4 v2, 0x3

    .line 123
    const/4 v5, 0x3

    .line 124
    goto :goto_3

    .line 125
    :cond_8
    const/4 v5, 0x0

    .line 126
    :goto_3
    const/4 v7, 0x0

    .line 127
    const/4 v9, 0x0

    .line 128
    const-string v6, "HeadsetPlugReceiver"

    .line 129
    .line 130
    move-object v3, p1

    .line 131
    invoke-static/range {v3 .. v9}, Lׅ/fc0;->х(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 132
    .line 133
    .line 134
    :goto_4
    return-void

    .line 135
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
