.class Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils$SdcardReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SdcardReceiver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils$SdcardReceiver;->this$0:Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 6

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "android.intent.action.MEDIA_MOUNTED"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_6

    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 p2, 0x7

    .line 22
    invoke-virtual {p1, p2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 27
    .line 28
    new-instance v0, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v1, "substring : "

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    const-string v0, "usb"

    .line 53
    .line 54
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-nez p2, :cond_0

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    const-string v0, "otg"

    .line 65
    .line 66
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-eqz p2, :cond_5

    .line 71
    .line 72
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/NameString;->synchronization_to_otg:Ljava/lang/String;

    .line 77
    .line 78
    iget-object v1, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils$SdcardReceiver;->this$0:Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;

    .line 79
    .line 80
    invoke-static {v1}, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->access$000(Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;)Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    const/4 v2, 0x0

    .line 85
    invoke-virtual {p2, v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    if-nez p2, :cond_1

    .line 90
    .line 91
    return-void

    .line 92
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    iget-object v0, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils$SdcardReceiver;->this$0:Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;

    .line 97
    .line 98
    invoke-static {v0}, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->access$000(Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;)Landroid/content/Context;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    const-string v1, "Synchronization_PATHS"

    .line 103
    .line 104
    invoke-virtual {p2, v1, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getSringArraySharedPreference(Ljava/lang/String;Landroid/content/Context;)[Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    new-instance v0, Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 111
    .line 112
    .line 113
    array-length v1, p2

    .line 114
    const/4 v3, 0x0

    .line 115
    :goto_0
    if-ge v3, v1, :cond_3

    .line 116
    .line 117
    aget-object v4, p2, v3

    .line 118
    .line 119
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-nez v5, :cond_2

    .line 124
    .line 125
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_3
    new-instance p2, Ljava/io/File;

    .line 132
    .line 133
    invoke-direct {p2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    if-nez p1, :cond_4

    .line 141
    .line 142
    invoke-virtual {p2}, Ljava/io/File;->mkdirs()Z

    .line 143
    .line 144
    .line 145
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils$SdcardReceiver;->this$0:Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;

    .line 146
    .line 147
    invoke-static {p1}, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->access$100(Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;)LG4/a;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-virtual {p1, v0, p2, v2}, LG4/a;->P(Ljava/util/List;Ljava/lang/String;Z)Ljava/lang/Boolean;

    .line 156
    .line 157
    .line 158
    :cond_5
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 159
    .line 160
    const-string p2, "ACTION_MEDIA_MOUNTED"

    .line 161
    .line 162
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    :cond_6
    return-void
.end method
