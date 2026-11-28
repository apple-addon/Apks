.class public Lcom/auraudio/music/broadcast/SdCardBroadcast;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/broadcast/SdCardBroadcast$a;
    }
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/broadcast/SdCardBroadcast$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/broadcast/SdCardBroadcast$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/broadcast/SdCardBroadcast;->a:Lcom/auraudio/music/broadcast/SdCardBroadcast$a;

    .line 2
    .line 3
    return-void
.end method

.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    .line 1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v0, "open sdcard ..."

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const-string v0, "android.intent.action.MEDIA_MOUNTED"

    .line 13
    .line 14
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const-string v1, "sd\u5361\u88ab\u63d2\u5165\uff0c\u4e14\u5df2\u7ecf\u6302\u8f7d"

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/broadcast/SdCardBroadcast;->a:Lcom/auraudio/music/broadcast/SdCardBroadcast$a;

    .line 26
    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-interface {p1, p2}, Lcom/auraudio/music/broadcast/SdCardBroadcast$a;->v1(Z)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-string v0, "android.intent.action.MEDIA_UNMOUNTED"

    .line 33
    .line 34
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v2, 0x1

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    const-string p2, "sd\u5361\u5b58\u5728\uff0c\u4f46\u8fd8\u6ca1\u6709\u6302\u8f7d"

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/broadcast/SdCardBroadcast;->a:Lcom/auraudio/music/broadcast/SdCardBroadcast$a;

    .line 47
    .line 48
    invoke-interface {p1, v2}, Lcom/auraudio/music/broadcast/SdCardBroadcast$a;->v1(Z)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const-string v0, "android.intent.action.MEDIA_SCANNER_STARTED"

    .line 53
    .line 54
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    invoke-virtual {p1, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    const-string v0, "android.intent.action.MEDIA_SCANNER_FINISHED"

    .line 65
    .line 66
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    const-string p2, "sd \u5361\u626b\u63cf\u5b8c\u6210"

    .line 73
    .line 74
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    const-string v0, "android.intent.action.MEDIA_BAD_REMOVAL"

    .line 79
    .line 80
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    const-string p2, "sd\u5361\u5df2\u7ecf\u4ecesd\u5361\u63d2\u69fd\u62d4\u51fa\uff0c\u4f46\u662f\u6302\u8f7d\u70b9\u8fd8\u6ca1\u89e3\u9664"

    .line 87
    .line 88
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Lcom/auraudio/music/broadcast/SdCardBroadcast;->a:Lcom/auraudio/music/broadcast/SdCardBroadcast$a;

    .line 92
    .line 93
    invoke-interface {p1, v2}, Lcom/auraudio/music/broadcast/SdCardBroadcast$a;->v1(Z)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_4
    const-string v0, "android.intent.action.MEDIA_EJECT"

    .line 98
    .line 99
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_5

    .line 104
    .line 105
    const-string p2, "\u5df2\u62d4\u6389\u5916\u90e8\u5927\u5bb9\u91cf\u50a8\u5b58\u8bbe\u5907\u53d1\u51fa\u7684\u5e7f\u64ad\uff08\u6bd4\u5982SD\u5361\uff0c\u6216\u79fb\u52a8\u786c\u76d8\uff09,"

    .line 106
    .line 107
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_5
    const-string v0, "android.intent.action.MEDIA_REMOVED"

    .line 112
    .line 113
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    if-eqz p2, :cond_6

    .line 118
    .line 119
    const-string p2, "SD\u5361\u79fb\u9664"

    .line 120
    .line 121
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    iget-object p1, p0, Lcom/auraudio/music/broadcast/SdCardBroadcast;->a:Lcom/auraudio/music/broadcast/SdCardBroadcast$a;

    .line 125
    .line 126
    invoke-interface {p1, v2}, Lcom/auraudio/music/broadcast/SdCardBroadcast$a;->v1(Z)V

    .line 127
    .line 128
    .line 129
    :cond_6
    :goto_0
    return-void
.end method
