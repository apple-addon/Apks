.class Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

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

.method public static synthetic a(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;->lambda$toAudioUnitItem$0(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;Landroid/widget/ImageView;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;->lambda$toAudioUnitItem$1()V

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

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
    invoke-interface {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;->startDspPlugin()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public toAudioUnitItem()Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;
    .locals 6

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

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
    invoke-interface {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->dspplugin()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const v1, 0x7f100015

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setIconRes(I)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 26
    .line 27
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 28
    .line 29
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$900(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setFeatureEnabled(Z)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v1, Lcom/auraudio/music/Presenter/Y0;

    .line 38
    .line 39
    invoke-direct {v1}, Lcom/auraudio/music/Presenter/Y0;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setIconProcessor(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$IconProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance v2, Lcom/auraudio/music/Presenter/Z0;

    .line 47
    .line 48
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/Z0;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setOnClickListener(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$OnClickListener;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 55
    .line 56
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 57
    .line 58
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-interface {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->status()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    iget-boolean v2, v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->featureEnabled:Z

    .line 67
    .line 68
    if-eqz v2, :cond_0

    .line 69
    .line 70
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 71
    .line 72
    iget-object v2, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 73
    .line 74
    invoke-static {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-interface {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->enabled()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    goto :goto_0

    .line 83
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 84
    .line 85
    iget-object v2, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 86
    .line 87
    invoke-static {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-interface {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->disabled()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    :goto_0
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$9;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 99
    .line 100
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 101
    .line 102
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$1000(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    const/4 v2, 0x0

    .line 111
    const/4 v3, 0x0

    .line 112
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-eqz v4, :cond_1

    .line 117
    .line 118
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    check-cast v4, Ljava/lang/String;

    .line 123
    .line 124
    add-int/lit8 v3, v3, 0x1

    .line 125
    .line 126
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-virtual {v0, v5, v4, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;Z)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;->audioPathItem:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;

    .line 135
    .line 136
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;->latency:Ljava/lang/String;

    .line 137
    .line 138
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 139
    .line 140
    .line 141
    return-object v0
.end method
