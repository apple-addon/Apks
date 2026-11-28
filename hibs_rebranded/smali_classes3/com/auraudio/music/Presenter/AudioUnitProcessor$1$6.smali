.class Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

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

.method public static synthetic a(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;->lambda$toAudioUnitItem$1()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;->lambda$toAudioUnitItem$0(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;Landroid/widget/ImageView;)V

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
    const v0, 0x7f100016

    .line 6
    .line 7
    .line 8
    invoke-static {p0, v0}, LJ/d;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private synthetic lambda$toAudioUnitItem$1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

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
    invoke-interface {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;->startEQ()V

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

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
    invoke-interface {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->eq()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;->audioPathItem:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;

    .line 19
    .line 20
    iget-boolean v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;->enable:Z

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setFeatureEnabled(Z)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 27
    .line 28
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 29
    .line 30
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->status()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-boolean v2, v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->featureEnabled:Z

    .line 39
    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 43
    .line 44
    iget-object v2, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 45
    .line 46
    invoke-static {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-interface {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->enabled()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 56
    .line 57
    iget-object v2, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 58
    .line 59
    invoke-static {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-interface {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->disabled()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    :goto_0
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 68
    .line 69
    .line 70
    iget-boolean v1, v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->featureEnabled:Z

    .line 71
    .line 72
    if-eqz v1, :cond_1

    .line 73
    .line 74
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 75
    .line 76
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 77
    .line 78
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-interface {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->config()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;->this$1:Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 87
    .line 88
    iget-object v2, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 89
    .line 90
    invoke-static {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$500(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 95
    .line 96
    .line 97
    :cond_1
    new-instance v1, Lcom/auraudio/music/Presenter/S0;

    .line 98
    .line 99
    invoke-direct {v1}, Lcom/auraudio/music/Presenter/S0;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setIconProcessor(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$IconProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    new-instance v2, Lcom/auraudio/music/Presenter/T0;

    .line 107
    .line 108
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/T0;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$1$6;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setOnClickListener(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$OnClickListener;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 112
    .line 113
    .line 114
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;->audioPathItem:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;

    .line 115
    .line 116
    iget-object v1, v1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;->latency:Ljava/lang/String;

    .line 117
    .line 118
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 119
    .line 120
    .line 121
    return-object v0
.end method
