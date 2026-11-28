.class Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;
.super Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;->lambda$toAudioUnitItem$1()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;->lambda$toAudioUnitItem$0(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;Landroid/widget/ImageView;)V

    return-void
.end method

.method private static synthetic lambda$toAudioUnitItem$0(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-static {p0, v0}, LP6/L;->b(Landroid/content/Context;I)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    invoke-virtual {p1, p0, p0, p0, p0}, Landroid/view/View;->setPadding(IIII)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private synthetic lambda$toAudioUnitItem$1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$600(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;->startMSEB()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public toAudioUnitItem()Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 4
    .line 5
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 6
    .line 7
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->mseb()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const v1, 0x7f10001c

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setIconRes(I)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;->audioPathItem:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;

    .line 26
    .line 27
    iget-boolean v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;->enable:Z

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setFeatureEnabled(Z)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 34
    .line 35
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 36
    .line 37
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-interface {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->status()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iget-boolean v2, v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->featureEnabled:Z

    .line 46
    .line 47
    if-eqz v2, :cond_0

    .line 48
    .line 49
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 50
    .line 51
    iget-object v2, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 52
    .line 53
    invoke-static {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-interface {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->enabled()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 63
    .line 64
    iget-object v2, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 65
    .line 66
    invoke-static {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-interface {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->disabled()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    :goto_0
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 75
    .line 76
    .line 77
    iget-boolean v1, v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->featureEnabled:Z

    .line 78
    .line 79
    if-eqz v1, :cond_1

    .line 80
    .line 81
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 82
    .line 83
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 84
    .line 85
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-interface {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->config()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 94
    .line 95
    iget-object v2, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 96
    .line 97
    invoke-static {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$800(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 102
    .line 103
    .line 104
    :cond_1
    new-instance v1, Lcom/auraudio/music/Presenter/W0;

    .line 105
    .line 106
    invoke-direct {v1}, Lcom/auraudio/music/Presenter/W0;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setIconProcessor(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$IconProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    new-instance v2, Lcom/auraudio/music/Presenter/X0;

    .line 114
    .line 115
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/X0;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$8;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setOnClickListener(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$OnClickListener;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 119
    .line 120
    .line 121
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;->audioPathItem:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;

    .line 122
    .line 123
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;->latency:Ljava/lang/String;

    .line 124
    .line 125
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 126
    .line 127
    .line 128
    return-object v0
.end method
