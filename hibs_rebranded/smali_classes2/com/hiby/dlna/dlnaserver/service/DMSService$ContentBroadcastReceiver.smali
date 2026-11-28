.class Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/dlna/dlnaserver/service/DMSService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ContentBroadcastReceiver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;


# direct methods
.method private constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;Lcom/hiby/dlna/dlnaserver/service/DMSService$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;-><init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;)V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "android.intent.action.MEDIA_UNMOUNTED"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    const-string p2, "android.intent.action.MEDIA_BAD_REMOVAL"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    const-string p2, "android.intent.action.MEDIA_SHARED"

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-nez p2, :cond_0

    .line 28
    .line 29
    const-string p2, "android.intent.action.MEDIA_SCANNER_FINISHED"

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_4

    .line 36
    .line 37
    :cond_0
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    const-string p2, ""

    .line 44
    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    new-instance p1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string p2, "ev,"

    .line 56
    .line 57
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$104()I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    :cond_1
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 72
    .line 73
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$200(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_2

    .line 78
    .line 79
    new-instance p1, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string p2, ",ea,"

    .line 88
    .line 89
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$104()I

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    :cond_2
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 104
    .line 105
    invoke-static {p1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$300(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-eqz p1, :cond_3

    .line 110
    .line 111
    new-instance p1, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string p2, ",ei,"

    .line 120
    .line 121
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$104()I

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    :cond_3
    iget-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$ContentBroadcastReceiver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 136
    .line 137
    invoke-static {p1, p2}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$400(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    :cond_4
    return-void
.end method
