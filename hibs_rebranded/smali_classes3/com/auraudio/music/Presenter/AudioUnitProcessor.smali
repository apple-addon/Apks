.class public Lcom/auraudio/music/Presenter/AudioUnitProcessor;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;,
        Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;,
        Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;,
        Lcom/auraudio/music/Presenter/AudioUnitProcessor$InstanceHolder;,
        Lcom/auraudio/music/Presenter/AudioUnitProcessor$ICurrentPlayingAudioServiceName;,
        Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;,
        Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;,
        Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;,
        Lcom/auraudio/music/Presenter/AudioUnitProcessor$CustomValue;
    }
.end annotation


# static fields
.field private static final INDEX_HIBY_CORE:I = 0x1

.field private static final enablePattern:Ljava/util/regex/Pattern;

.field private static final fromPattern:Ljava/util/regex/Pattern;

.field private static final infoPattern:Ljava/util/regex/Pattern;

.field private static final latencyPattern:Ljava/util/regex/Pattern;

.field private static final toPattern:Ljava/util/regex/Pattern;


# instance fields
.field private final audioUnitItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;",
            ">;"
        }
    .end annotation
.end field

.field private currentPlayingAudioServiceNameImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$ICurrentPlayingAudioServiceName;

.field private itemClickFuncImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;

.field private final itemParserMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;",
            ">;"
        }
    .end annotation
.end field

.field private lastAudioSourcePath:Ljava/lang/String;

.field private onDataChangedListener:Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;

.field private stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "from->(.*?),"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->fromPattern:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    const-string v0, "to->(.*?),"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->toPattern:Ljava/util/regex/Pattern;

    .line 16
    .line 17
    const-string v0, "info->(.*?),"

    .line 18
    .line 19
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->infoPattern:Ljava/util/regex/Pattern;

    .line 24
    .line 25
    const-string v0, "latency->(.*?),"

    .line 26
    .line 27
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->latencyPattern:Ljava/util/regex/Pattern;

    .line 32
    .line 33
    const-string v0, "enable->(.*?),"

    .line 34
    .line 35
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->enablePattern:Ljava/util/regex/Pattern;

    .line 40
    .line 41
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$1;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->itemParserMap:Ljava/util/Map;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/AudioUnitProcessor;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->lambda$loadCurrentPlayingAudioDetail$3(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getCurrentEnabledDspPlugins()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->onDataChangedListener:Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->lastAudioSourcePath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getCurrentPlayingAudioServiceName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getCurrentEqName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->itemClickFuncImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getCurrentPeqName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getCurrentMsebName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getDspPluginEnable()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/AudioUnitProcessor;ILcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->lambda$loadCurrentPlayingAudioDetail$2(ILcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    return-void
.end method

.method public static synthetic c(Ljava/lang/String;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->lambda$putMQAUnitItem$8(Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic d(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->lambda$process$4()V

    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/Presenter/AudioUnitProcessor;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->lambda$process$5(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->lambda$process$6()Landroid/view/View;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic g(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->lambda$loadCurrentPlayingAudioDetail$1()Landroid/view/View;

    move-result-object p0

    return-object p0
.end method

.method private getCurrentEnabledDspPlugins()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v1, v1, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    :goto_0
    if-ge v2, v1, :cond_1

    .line 18
    .line 19
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    iget-object v3, v3, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    sget-object v5, LE5/a;->d:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v4, v2, v5}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoInt(ILjava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    const/4 v5, 0x1

    .line 42
    if-lt v4, v5, :cond_0

    .line 43
    .line 44
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    return-object v0
.end method

.method private getCurrentEqName()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const v2, 0x7f1303fe

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v3, "_none_"

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    :cond_0
    return-object v1
.end method

.method private getCurrentMsebName()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedMSEBSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const v2, 0x7f1303fe

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v3, "_none_"

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    :cond_0
    return-object v1
.end method

.method private getCurrentPeqName()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedPEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const v2, 0x7f1303fe

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v3, "_none_"

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    :cond_0
    return-object v1
.end method

.method private getCurrentPlayingAudioServiceName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->currentPlayingAudioServiceNameImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$ICurrentPlayingAudioServiceName;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ICurrentPlayingAudioServiceName;->getCurrentPlayingAudioServiceName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const-string v0, "online"

    .line 11
    .line 12
    return-object v0
.end method

.method private getDspPluginEnable()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    xor-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    return v0
.end method

.method public static getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$InstanceHolder;->access$000()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private getOutputInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Ljava/util/Map;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->currentRender()Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_3

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    packed-switch v3, :pswitch_data_0

    .line 29
    .line 30
    .line 31
    :pswitch_0
    goto/16 :goto_0

    .line 32
    .line 33
    :pswitch_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const v3, 0x7f1302f9

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :pswitch_2
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const v3, 0x7f130355

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    goto :goto_1

    .line 58
    :pswitch_3
    invoke-virtual {v2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->displayName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-eqz v2, :cond_0

    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_4

    .line 69
    .line 70
    :cond_0
    const-string v2, "Smart Render"

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :pswitch_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    const-string v3, " "

    .line 78
    .line 79
    if-eqz v2, :cond_1

    .line 80
    .line 81
    new-instance v2, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    sget-object v4, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    goto :goto_1

    .line 104
    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 107
    .line 108
    .line 109
    sget-object v4, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const-string v3, " HiFi"

    .line 123
    .line 124
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    goto :goto_1

    .line 132
    :pswitch_5
    invoke-virtual {v2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->displayName()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    if-eqz v2, :cond_2

    .line 137
    .line 138
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-eqz v3, :cond_4

    .line 143
    .line 144
    :cond_2
    const-string v2, ": USB DAC"

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :pswitch_6
    const-string v2, ": Hiby Magic Device"

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :pswitch_7
    invoke-virtual {v2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->displayName()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    goto :goto_1

    .line 155
    :cond_3
    :goto_0
    const-string v2, ""

    .line 156
    .line 157
    :cond_4
    :goto_1
    const-string v3, " kHz"

    .line 158
    .line 159
    if-nez p1, :cond_5

    .line 160
    .line 161
    const-string v4, ": 0 kHz"

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_5
    new-instance v4, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;->currentOutputSampleRate()F

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    const/high16 v6, 0x447a0000    # 1000.0f

    .line 174
    .line 175
    div-float/2addr v5, v6

    .line 176
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    :goto_2
    const-string v5, " bits"

    .line 187
    .line 188
    const-string v6, " bit"

    .line 189
    .line 190
    const/4 v7, 0x1

    .line 191
    if-nez p1, :cond_6

    .line 192
    .line 193
    const-string v8, ": 0 bits"

    .line 194
    .line 195
    goto :goto_4

    .line 196
    :cond_6
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;->currentOutputBits()I

    .line 197
    .line 198
    .line 199
    move-result v8

    .line 200
    new-instance v9, Ljava/lang/StringBuilder;

    .line 201
    .line 202
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 203
    .line 204
    .line 205
    const-string v10, ": "

    .line 206
    .line 207
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    if-ne v8, v7, :cond_7

    .line 214
    .line 215
    move-object v8, v6

    .line 216
    goto :goto_3

    .line 217
    :cond_7
    move-object v8, v5

    .line 218
    :goto_3
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v8

    .line 225
    :goto_4
    const-string v9, ": PCM"

    .line 226
    .line 227
    const-string v10, ": DSD(NATIVE)"

    .line 228
    .line 229
    const/4 v11, 0x0

    .line 230
    if-nez p1, :cond_8

    .line 231
    .line 232
    const-string v4, ": 0"

    .line 233
    .line 234
    goto :goto_5

    .line 235
    :cond_8
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;->currentOutputFormat()I

    .line 236
    .line 237
    .line 238
    move-result p1

    .line 239
    if-eqz p1, :cond_d

    .line 240
    .line 241
    if-eq p1, v7, :cond_c

    .line 242
    .line 243
    const/4 v1, 0x2

    .line 244
    if-eq p1, v1, :cond_b

    .line 245
    .line 246
    const/4 v1, 0x3

    .line 247
    if-eq p1, v1, :cond_a

    .line 248
    .line 249
    const/4 v1, 0x4

    .line 250
    if-eq p1, v1, :cond_9

    .line 251
    .line 252
    goto :goto_5

    .line 253
    :cond_9
    move-object v11, v10

    .line 254
    goto :goto_5

    .line 255
    :cond_a
    const-string v11, ": DSD(RAW)"

    .line 256
    .line 257
    goto :goto_5

    .line 258
    :cond_b
    const-string v11, ": DSD(DoP)"

    .line 259
    .line 260
    goto :goto_5

    .line 261
    :cond_c
    move-object v11, v9

    .line 262
    goto :goto_5

    .line 263
    :cond_d
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    const v1, 0x7f130737

    .line 268
    .line 269
    .line 270
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v11

    .line 274
    :goto_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 279
    .line 280
    .line 281
    move-result p1

    .line 282
    if-eqz p1, :cond_f

    .line 283
    .line 284
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 285
    .line 286
    .line 287
    move-result-object p1

    .line 288
    invoke-virtual {p1}, Lcom/hiby/music/sdk/SmartAv;->native_getRoonSampleBit()I

    .line 289
    .line 290
    .line 291
    move-result p1

    .line 292
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    invoke-virtual {v1}, Lcom/hiby/music/sdk/SmartAv;->native_getRoonSampleRate()I

    .line 297
    .line 298
    .line 299
    move-result v1

    .line 300
    new-instance v4, Ljava/lang/StringBuilder;

    .line 301
    .line 302
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 303
    .line 304
    .line 305
    div-int/lit16 v8, v1, 0x3e8

    .line 306
    .line 307
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v4

    .line 317
    new-instance v3, Ljava/lang/StringBuilder;

    .line 318
    .line 319
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    if-ne p1, v7, :cond_e

    .line 326
    .line 327
    move-object v5, v6

    .line 328
    :cond_e
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v8

    .line 335
    const p1, 0x2b1100

    .line 336
    .line 337
    .line 338
    if-lt v1, p1, :cond_10

    .line 339
    .line 340
    move-object v9, v10

    .line 341
    goto :goto_6

    .line 342
    :cond_f
    move-object v9, v11

    .line 343
    :cond_10
    :goto_6
    const-string p1, "output"

    .line 344
    .line 345
    invoke-interface {v0, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    const-string p1, "mSampleRate"

    .line 349
    .line 350
    invoke-interface {v0, p1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    const-string p1, "mBit_tv"

    .line 354
    .line 355
    invoke-interface {v0, p1, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    const-string p1, "mForma_tv"

    .line 359
    .line 360
    invoke-interface {v0, p1, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    return-object v0

    .line 364
    nop

    .line 365
    :pswitch_data_0
    .packed-switch 0xdf
        :pswitch_7
        :pswitch_0
        :pswitch_6
        :pswitch_0
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static synthetic h(Lcom/auraudio/music/Presenter/AudioUnitProcessor;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->lambda$loadCurrentPlayingAudioDetail$0(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic i(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->lambda$process$7()V

    return-void
.end method

.method private synthetic lambda$loadCurrentPlayingAudioDetail$0(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->itemClickFuncImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;->startUSBHIDSettings()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$loadCurrentPlayingAudioDetail$1()Landroid/view/View;
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f0d01e6

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const v1, 0x7f0a08e3

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/widget/TextView;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 27
    .line 28
    invoke-interface {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->usbHidSettings()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v3}, LZ6/n;->C0()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    const/4 v4, 0x1

    .line 41
    new-array v4, v4, [Ljava/lang/Object;

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    aput-object v3, v4, v5

    .line 45
    .line 46
    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    const v1, 0x7f0a08d5

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    new-instance v2, Lcom/auraudio/music/Presenter/N0;

    .line 61
    .line 62
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/N0;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    return-object v0
.end method

.method private synthetic lambda$loadCurrentPlayingAudioDetail$2(ILcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 5

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 4
    .line 5
    const-string p2, "Get AudioDetail failed , code < 0"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 31
    .line 32
    invoke-interface {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->sampleRateIn()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    new-instance v2, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    iget-wide v3, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 46
    .line 47
    long-to-float v3, v3

    .line 48
    const/high16 v4, 0x447a0000    # 1000.0f

    .line 49
    .line 50
    div-float/2addr v3, v4

    .line 51
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v3, " kHz"

    .line 55
    .line 56
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 67
    .line 68
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    sub-int/2addr v1, v0

    .line 73
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 78
    .line 79
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 80
    .line 81
    invoke-interface {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->channels()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    iget v2, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    .line 90
    .line 91
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->onDataChangedListener:Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;

    .line 99
    .line 100
    if-eqz p1, :cond_1

    .line 101
    .line 102
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 103
    .line 104
    invoke-interface {p1, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;->onUpdated(Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :catchall_0
    move-exception p1

    .line 109
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 113
    :try_start_1
    instance-of v1, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 114
    .line 115
    if-nez v1, :cond_3

    .line 116
    .line 117
    invoke-static {p4}, Lcom/auraudio/music/tools/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 118
    .line 119
    .line 120
    move-result p4

    .line 121
    if-nez p4, :cond_3

    .line 122
    .line 123
    instance-of p4, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 124
    .line 125
    if-eqz p4, :cond_2

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_2
    iget-object p3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 129
    .line 130
    if-eqz p3, :cond_4

    .line 131
    .line 132
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 133
    .line 134
    .line 135
    move-result p3

    .line 136
    if-nez p3, :cond_4

    .line 137
    .line 138
    iget-object p3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 139
    .line 140
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p3

    .line 144
    check-cast p3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 145
    .line 146
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 147
    .line 148
    .line 149
    move-result-object p4

    .line 150
    iget-object p4, p4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 151
    .line 152
    iput-object p4, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->lastAudioSourcePath:Ljava/lang/String;

    .line 153
    .line 154
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 155
    .line 156
    invoke-interface {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->path()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {p3, v1, p4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 161
    .line 162
    .line 163
    iget-object p3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->onDataChangedListener:Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;

    .line 164
    .line 165
    if-eqz p3, :cond_4

    .line 166
    .line 167
    iget-object p4, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 168
    .line 169
    invoke-interface {p3, p4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;->onUpdated(Ljava/util/List;)V

    .line 170
    .line 171
    .line 172
    goto :goto_3

    .line 173
    :catchall_1
    move-exception p3

    .line 174
    goto :goto_2

    .line 175
    :cond_3
    :goto_1
    new-instance p4, Ljava/lang/Exception;

    .line 176
    .line 177
    new-instance v1, Ljava/lang/StringBuilder;

    .line 178
    .line 179
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 180
    .line 181
    .line 182
    const-string v2, "not local audio: "

    .line 183
    .line 184
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object p3

    .line 194
    invoke-direct {p4, p3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p4}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 198
    .line 199
    .line 200
    goto :goto_3

    .line 201
    :goto_2
    invoke-static {p3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 202
    .line 203
    .line 204
    :cond_4
    :goto_3
    :try_start_2
    iget-object p3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 205
    .line 206
    if-eqz p3, :cond_8

    .line 207
    .line 208
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 209
    .line 210
    .line 211
    move-result p3

    .line 212
    if-nez p3, :cond_8

    .line 213
    .line 214
    iget-object p3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 215
    .line 216
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 217
    .line 218
    .line 219
    move-result p4

    .line 220
    sub-int/2addr p4, v0

    .line 221
    invoke-interface {p3, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object p3

    .line 225
    check-cast p3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 226
    .line 227
    iget-object p4, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 228
    .line 229
    invoke-interface {p4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->channels()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p4

    .line 233
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 234
    .line 235
    .line 236
    move-result-object p2

    .line 237
    iget p2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    .line 238
    .line 239
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object p2

    .line 243
    invoke-virtual {p3, p4, p2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 244
    .line 245
    .line 246
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 247
    .line 248
    .line 249
    move-result-object p2

    .line 250
    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbDac()Z

    .line 251
    .line 252
    .line 253
    move-result p2

    .line 254
    if-eqz p2, :cond_8

    .line 255
    .line 256
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 257
    .line 258
    .line 259
    move-result-object p2

    .line 260
    invoke-virtual {p2}, LZ6/n;->w0()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object p2

    .line 264
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 265
    .line 266
    .line 267
    move-result p2

    .line 268
    if-nez p2, :cond_5

    .line 269
    .line 270
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 271
    .line 272
    invoke-interface {p2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->usbHidVersion()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object p2

    .line 276
    new-array p4, v0, [Ljava/lang/Object;

    .line 277
    .line 278
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-virtual {v1}, LZ6/n;->C0()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    aput-object v1, p4, p1

    .line 287
    .line 288
    invoke-static {p2, p4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object p2

    .line 292
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 293
    .line 294
    .line 295
    move-result-object p4

    .line 296
    invoke-virtual {p4}, LZ6/n;->w0()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object p4

    .line 300
    invoke-virtual {p3, p2, p4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 301
    .line 302
    .line 303
    goto :goto_4

    .line 304
    :catchall_2
    move-exception p1

    .line 305
    goto :goto_5

    .line 306
    :cond_5
    :goto_4
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 307
    .line 308
    .line 309
    move-result-object p2

    .line 310
    invoke-virtual {p2}, LZ6/n;->w0()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object p2

    .line 314
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 315
    .line 316
    .line 317
    move-result p2

    .line 318
    if-nez p2, :cond_6

    .line 319
    .line 320
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 321
    .line 322
    invoke-interface {p2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->usbHidSettings()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object p2

    .line 326
    new-array p4, v0, [Ljava/lang/Object;

    .line 327
    .line 328
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    invoke-virtual {v0}, LZ6/n;->C0()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    aput-object v0, p4, p1

    .line 337
    .line 338
    invoke-static {p2, p4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    new-instance p2, Lcom/auraudio/music/Presenter/O0;

    .line 343
    .line 344
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/O0;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {p3, p1, p2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 348
    .line 349
    .line 350
    :cond_6
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 351
    .line 352
    .line 353
    move-result-object p1

    .line 354
    invoke-virtual {p1}, LZ6/n;->w0()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object p1

    .line 358
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 359
    .line 360
    .line 361
    move-result p1

    .line 362
    if-nez p1, :cond_7

    .line 363
    .line 364
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->onDataChangedListener:Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;

    .line 365
    .line 366
    if-eqz p1, :cond_7

    .line 367
    .line 368
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 369
    .line 370
    invoke-interface {p1, p2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;->onUpdated(Ljava/util/List;)V

    .line 371
    .line 372
    .line 373
    :cond_7
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    new-instance p2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;

    .line 378
    .line 379
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {p1, p2}, LZ6/n;->I0(LZ6/d;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 383
    .line 384
    .line 385
    goto :goto_6

    .line 386
    :goto_5
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 387
    .line 388
    .line 389
    :cond_8
    :goto_6
    return-void
.end method

.method private synthetic lambda$loadCurrentPlayingAudioDetail$3(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 8

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v7, Lcom/auraudio/music/Presenter/M0;

    .line 7
    .line 8
    move-object v1, v7

    .line 9
    move-object v2, p0

    .line 10
    move v3, p2

    .line 11
    move-object v4, p4

    .line 12
    move-object v5, p3

    .line 13
    move-object v6, p1

    .line 14
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/Presenter/M0;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;ILcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private synthetic lambda$process$4()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->itemClickFuncImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;->startSampleRateSettings()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$process$5(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->itemClickFuncImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;->startUSBHIDSettings()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$process$6()Landroid/view/View;
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f0d01e6

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const v1, 0x7f0a08e3

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/widget/TextView;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 27
    .line 28
    invoke-interface {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->usbHidSettings()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v3}, LZ6/n;->C0()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    const/4 v4, 0x1

    .line 41
    new-array v4, v4, [Ljava/lang/Object;

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    aput-object v3, v4, v5

    .line 45
    .line 46
    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    const v1, 0x7f0a08d5

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    new-instance v2, Lcom/auraudio/music/Presenter/P0;

    .line 61
    .line 62
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/P0;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    return-object v0
.end method

.method private synthetic lambda$process$7()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbDac()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->itemClickFuncImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;->startUSBHIDSettings()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private static synthetic lambda$putMQAUnitItem$8(Ljava/lang/String;)Landroid/view/View;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f0d01ad

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const v1, 0x7f0a0441

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/widget/ImageView;

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const v3, 0x7f080363

    .line 31
    .line 32
    .line 33
    invoke-static {v2, v3}, LJ/d;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 38
    .line 39
    .line 40
    const v1, 0x7f0a08ed

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Landroid/widget/TextView;

    .line 48
    .line 49
    invoke-virtual {v1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    return-object v0
.end method

.method private loadCurrentPlayingAudioDetail(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Lcom/auraudio/music/Presenter/Q0;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/Q0;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static parseAudioPath(Ljava/lang/String;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "from->"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    :cond_1
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    new-instance v1, Ljava/util/ArrayList;

    .line 30
    .line 31
    array-length v2, p0

    .line 32
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    .line 34
    .line 35
    array-length v2, p0

    .line 36
    const/4 v3, 0x0

    .line 37
    :goto_0
    if-ge v3, v2, :cond_7

    .line 38
    .line 39
    aget-object v4, p0, v3

    .line 40
    .line 41
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    goto/16 :goto_1

    .line 48
    .line 49
    :cond_2
    new-instance v5, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    new-instance v5, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string v6, "###fromStr:"

    .line 70
    .line 71
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    invoke-static {v5}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    sget-object v5, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->fromPattern:Ljava/util/regex/Pattern;

    .line 85
    .line 86
    invoke-virtual {v5, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->find()Z

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    if-eqz v6, :cond_6

    .line 95
    .line 96
    new-instance v6, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;

    .line 97
    .line 98
    invoke-direct {v6}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-interface {v1, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    const/4 v7, 0x1

    .line 105
    invoke-virtual {v5, v7}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    iput-object v5, v6, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;->from:Ljava/lang/String;

    .line 110
    .line 111
    sget-object v5, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->toPattern:Ljava/util/regex/Pattern;

    .line 112
    .line 113
    invoke-virtual {v5, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->find()Z

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    if-eqz v8, :cond_3

    .line 122
    .line 123
    invoke-virtual {v5, v7}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    iput-object v5, v6, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;->to:Ljava/lang/String;

    .line 128
    .line 129
    :cond_3
    sget-object v5, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->infoPattern:Ljava/util/regex/Pattern;

    .line 130
    .line 131
    invoke-virtual {v5, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->find()Z

    .line 136
    .line 137
    .line 138
    move-result v8

    .line 139
    if-eqz v8, :cond_4

    .line 140
    .line 141
    invoke-virtual {v5, v7}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    iput-object v5, v6, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;->info:Ljava/lang/String;

    .line 146
    .line 147
    :cond_4
    sget-object v5, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->latencyPattern:Ljava/util/regex/Pattern;

    .line 148
    .line 149
    invoke-virtual {v5, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    invoke-virtual {v5}, Ljava/util/regex/Matcher;->find()Z

    .line 154
    .line 155
    .line 156
    move-result v8

    .line 157
    if-eqz v8, :cond_5

    .line 158
    .line 159
    invoke-virtual {v5, v7}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    iput-object v5, v6, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;->latency:Ljava/lang/String;

    .line 164
    .line 165
    :cond_5
    sget-object v5, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->enablePattern:Ljava/util/regex/Pattern;

    .line 166
    .line 167
    invoke-virtual {v5, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->find()Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    if-eqz v5, :cond_6

    .line 176
    .line 177
    const-string v5, "1"

    .line 178
    .line 179
    invoke-virtual {v4, v7}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v4

    .line 183
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v4

    .line 187
    iput-boolean v4, v6, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;->enable:Z

    .line 188
    .line 189
    :cond_6
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 190
    .line 191
    goto/16 :goto_0

    .line 192
    .line 193
    :cond_7
    return-object v1
.end method


# virtual methods
.method public getAudioUnitItems()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOnDataChangedListener()Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->onDataChangedListener:Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;

    .line 2
    .line 3
    return-object v0
.end method

.method public process(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/util/List;)Z
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const/4 v2, 0x0

    .line 13
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_2

    .line 18
    .line 19
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;

    .line 24
    .line 25
    iget-object v4, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->itemParserMap:Ljava/util/Map;

    .line 26
    .line 27
    iget-object v5, v3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;->from:Ljava/lang/String;

    .line 28
    .line 29
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    check-cast v4, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;

    .line 34
    .line 35
    if-nez v4, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iput-object v3, v4, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;->audioPathItem:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioPathItem;

    .line 39
    .line 40
    invoke-virtual {v4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemParser;->toAudioUnitItem()Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    iget-object v4, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    iget-object v4, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 52
    .line 53
    invoke-interface {v4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->dsdConverter()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iget-object v5, v3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->title:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_0

    .line 64
    .line 65
    move-object v2, v3

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    new-instance p2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 68
    .line 69
    const-string v3, "HiBy Engine"

    .line 70
    .line 71
    invoke-direct {p2, v3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const v3, 0x7f10000f

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2, v3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setIconRes(I)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 82
    .line 83
    invoke-interface {v3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->appVersion()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    const-string v4, "4.3.11"

    .line 88
    .line 89
    invoke-virtual {p2, v3, v4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 94
    .line 95
    invoke-interface {v3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->sampleRateIn()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    new-instance v4, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleRate()J

    .line 105
    .line 106
    .line 107
    move-result-wide v5

    .line 108
    long-to-float v5, v5

    .line 109
    const/high16 v6, 0x447a0000    # 1000.0f

    .line 110
    .line 111
    div-float/2addr v5, v6

    .line 112
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v5, " kHz"

    .line 116
    .line 117
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-virtual {p2, v3, v4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 129
    .line 130
    invoke-interface {v3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->sampleRateOut()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    const-string v4, ""

    .line 135
    .line 136
    invoke-virtual {p2, v3, v4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 141
    .line 142
    invoke-interface {v3, v1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    if-eqz v2, :cond_3

    .line 146
    .line 147
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 148
    .line 149
    invoke-interface {v3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->sampleRateIn()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    new-instance v7, Ljava/lang/StringBuilder;

    .line 154
    .line 155
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleRate()J

    .line 159
    .line 160
    .line 161
    move-result-wide v8

    .line 162
    long-to-float v8, v8

    .line 163
    div-float/2addr v8, v6

    .line 164
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    invoke-virtual {v2, v3, v5}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 175
    .line 176
    .line 177
    :cond_3
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-virtual {v2}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    if-eqz v2, :cond_4

    .line 186
    .line 187
    invoke-virtual {v2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isForceRateEnable()Z

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    invoke-virtual {v2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->getForceRate()I

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    goto :goto_1

    .line 196
    :cond_4
    const/4 v2, 0x0

    .line 197
    const/4 v3, 0x0

    .line 198
    :goto_1
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    invoke-virtual {v5}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    if-eqz v3, :cond_5

    .line 207
    .line 208
    if-nez v5, :cond_5

    .line 209
    .line 210
    if-eqz v2, :cond_5

    .line 211
    .line 212
    new-instance v3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 213
    .line 214
    iget-object v5, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 215
    .line 216
    invoke-interface {v5}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->forceSampleRate()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    invoke-direct {v3, v5}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    const v5, 0x7f100014

    .line 224
    .line 225
    .line 226
    invoke-virtual {v3, v5}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setIconRes(I)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    iget-object v5, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 231
    .line 232
    invoke-interface {v5}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->sampleRateOut()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    invoke-virtual {v3, v5, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    new-instance v3, Lcom/auraudio/music/Presenter/J0;

    .line 245
    .line 246
    invoke-direct {v3, p0}, Lcom/auraudio/music/Presenter/J0;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v2, v3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setOnClickListener(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$OnClickListener;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 254
    .line 255
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    :cond_5
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getOutputInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Ljava/util/Map;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    const-string v3, "output"

    .line 263
    .line 264
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    check-cast v3, Ljava/lang/String;

    .line 269
    .line 270
    const-string v5, "mSampleRate"

    .line 271
    .line 272
    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v5

    .line 276
    check-cast v5, Ljava/lang/String;

    .line 277
    .line 278
    iget-object v6, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 279
    .line 280
    invoke-interface {v6}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->sampleRateOut()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v6

    .line 284
    invoke-virtual {p2, v6, v5}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 285
    .line 286
    .line 287
    const-string p2, "mBit_tv"

    .line 288
    .line 289
    invoke-interface {v2, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    check-cast p2, Ljava/lang/String;

    .line 294
    .line 295
    const-string v6, ":"

    .line 296
    .line 297
    if-eqz p2, :cond_6

    .line 298
    .line 299
    invoke-virtual {p2, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 300
    .line 301
    .line 302
    move-result v7

    .line 303
    if-eqz v7, :cond_6

    .line 304
    .line 305
    invoke-virtual {p2, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object p2

    .line 309
    :cond_6
    const-string v7, "mForma_tv"

    .line 310
    .line 311
    invoke-interface {v2, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    check-cast v2, Ljava/lang/String;

    .line 316
    .line 317
    if-eqz v2, :cond_7

    .line 318
    .line 319
    invoke-virtual {v2, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 320
    .line 321
    .line 322
    move-result v6

    .line 323
    if-eqz v6, :cond_7

    .line 324
    .line 325
    invoke-virtual {v2, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    :cond_7
    new-instance v6, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 330
    .line 331
    iget-object v7, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 332
    .line 333
    invoke-interface {v7}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->signalOut()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v7

    .line 337
    invoke-direct {v6, v7}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;-><init>(Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    const v7, 0x7f100012

    .line 341
    .line 342
    .line 343
    invoke-virtual {v6, v7}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setIconRes(I)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 344
    .line 345
    .line 346
    move-result-object v6

    .line 347
    iget-object v7, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 348
    .line 349
    invoke-interface {v7}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->audioOutputPort()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v7

    .line 353
    invoke-virtual {v6, v7, v3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    iget-object v6, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 358
    .line 359
    invoke-interface {v6}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->sampleRate()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v6

    .line 363
    invoke-virtual {v3, v6, v5}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    iget-object v5, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 368
    .line 369
    invoke-interface {v5}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->bitdepth()Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v5

    .line 373
    invoke-virtual {v3, v5, p2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 374
    .line 375
    .line 376
    move-result-object p2

    .line 377
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 378
    .line 379
    invoke-interface {v3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->channels()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v3

    .line 383
    invoke-virtual {p2, v3, v4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 384
    .line 385
    .line 386
    move-result-object p2

    .line 387
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 388
    .line 389
    invoke-interface {v3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->format()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v3

    .line 393
    invoke-virtual {p2, v3, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 394
    .line 395
    .line 396
    move-result-object p2

    .line 397
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 398
    .line 399
    .line 400
    move-result-object v2

    .line 401
    invoke-virtual {v2}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbDac()Z

    .line 402
    .line 403
    .line 404
    move-result v2

    .line 405
    if-eqz v2, :cond_9

    .line 406
    .line 407
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 408
    .line 409
    .line 410
    move-result-object v2

    .line 411
    invoke-virtual {v2}, LZ6/n;->w0()Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v2

    .line 415
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 416
    .line 417
    .line 418
    move-result v2

    .line 419
    if-nez v2, :cond_8

    .line 420
    .line 421
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 422
    .line 423
    invoke-interface {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->usbHidVersion()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v2

    .line 427
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 428
    .line 429
    .line 430
    move-result-object v3

    .line 431
    invoke-virtual {v3}, LZ6/n;->C0()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v3

    .line 435
    new-array v4, v1, [Ljava/lang/Object;

    .line 436
    .line 437
    aput-object v3, v4, v0

    .line 438
    .line 439
    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v2

    .line 443
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 444
    .line 445
    .line 446
    move-result-object v3

    .line 447
    invoke-virtual {v3}, LZ6/n;->w0()Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v3

    .line 451
    invoke-virtual {p2, v2, v3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 452
    .line 453
    .line 454
    :cond_8
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 455
    .line 456
    .line 457
    move-result-object v2

    .line 458
    invoke-virtual {v2}, LZ6/n;->w0()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v2

    .line 462
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 463
    .line 464
    .line 465
    move-result v2

    .line 466
    if-nez v2, :cond_9

    .line 467
    .line 468
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 469
    .line 470
    invoke-interface {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->usbHidSettings()Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v2

    .line 474
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 475
    .line 476
    .line 477
    move-result-object v3

    .line 478
    invoke-virtual {v3}, LZ6/n;->C0()Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v3

    .line 482
    new-array v4, v1, [Ljava/lang/Object;

    .line 483
    .line 484
    aput-object v3, v4, v0

    .line 485
    .line 486
    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    new-instance v2, Lcom/auraudio/music/Presenter/K0;

    .line 491
    .line 492
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/K0;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {p2, v0, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 496
    .line 497
    .line 498
    :cond_9
    new-instance v0, Lcom/auraudio/music/Presenter/L0;

    .line 499
    .line 500
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/L0;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)V

    .line 501
    .line 502
    .line 503
    invoke-virtual {p2, v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setOnClickListener(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$OnClickListener;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 504
    .line 505
    .line 506
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 507
    .line 508
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->loadCurrentPlayingAudioDetail(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 512
    .line 513
    .line 514
    return v1
.end method

.method public putMQAUnitItem(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 2
    .line 3
    const-string v1, "MQA"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v2, 0x7f100013

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->setIconRes(I)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v2, Lcom/auraudio/music/Presenter/R0;

    .line 16
    .line 17
    invoke-direct {v2, p1}, Lcom/auraudio/music/Presenter/R0;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    invoke-virtual {v0, v1, v2, p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;Z)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->audioUnitItems:Ljava/util/List;

    .line 33
    .line 34
    const/4 v1, 0x2

    .line 35
    invoke-interface {p1, v1, v0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public setCurrentPlayingAudioServiceNameImpl(Lcom/auraudio/music/Presenter/AudioUnitProcessor$ICurrentPlayingAudioServiceName;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->currentPlayingAudioServiceNameImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$ICurrentPlayingAudioServiceName;

    .line 2
    .line 3
    return-void
.end method

.method public setItemClickImpl(Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->itemClickFuncImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;

    .line 2
    .line 3
    return-void
.end method

.method public setOnDataChangedListener(Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->onDataChangedListener:Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;

    .line 2
    .line 3
    return-void
.end method

.method public setStringImpl(Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->stringImpl:Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 2
    .line 3
    return-void
.end method
