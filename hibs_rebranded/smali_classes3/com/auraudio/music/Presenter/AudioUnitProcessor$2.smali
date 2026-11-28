.class Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AudioUnitProcessor;->loadCurrentPlayingAudioDetail(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

.field final synthetic val$outUnitItem:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor;Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;->val$outUnitItem:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;->lambda$onSuccess$0(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;->lambda$onSuccess$1()Landroid/view/View;

    move-result-object p0

    return-object p0
.end method

.method private synthetic lambda$onSuccess$0(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$600(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;->startUSBHIDSettings()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private synthetic lambda$onSuccess$1()Landroid/view/View;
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
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 27
    .line 28
    invoke-static {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->usbHidSettings()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v3}, LZ6/n;->C0()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const/4 v4, 0x1

    .line 45
    new-array v4, v4, [Ljava/lang/Object;

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    aput-object v3, v4, v5

    .line 49
    .line 50
    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    const v1, 0x7f0a08d5

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    new-instance v2, Lcom/auraudio/music/Presenter/b1;

    .line 65
    .line 66
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/b1;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 70
    .line 71
    .line 72
    return-object v0
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onSuccess([B)V
    .locals 5

    .line 1
    const/4 p1, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, LZ6/n;->w0()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;->val$outUnitItem:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 20
    .line 21
    invoke-static {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-interface {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->usbHidVersion()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v3}, LZ6/n;->C0()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    new-array v4, v0, [Ljava/lang/Object;

    .line 38
    .line 39
    aput-object v3, v4, p1

    .line 40
    .line 41
    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v3}, LZ6/n;->w0()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 54
    .line 55
    .line 56
    :cond_0
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v1}, LZ6/n;->w0()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_1

    .line 69
    .line 70
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;->val$outUnitItem:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 71
    .line 72
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 73
    .line 74
    invoke-static {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-interface {v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;->usbHidSettings()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v3}, LZ6/n;->C0()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    new-array v0, v0, [Ljava/lang/Object;

    .line 91
    .line 92
    aput-object v3, v0, p1

    .line 93
    .line 94
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    new-instance v0, Lcom/auraudio/music/Presenter/a1;

    .line 99
    .line 100
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/a1;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, p1, v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 104
    .line 105
    .line 106
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 107
    .line 108
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$1100(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-eqz p1, :cond_2

    .line 113
    .line 114
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 115
    .line 116
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$1100(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$2;->this$0:Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 121
    .line 122
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->access$1200(Lcom/auraudio/music/Presenter/AudioUnitProcessor;)Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-interface {p1, v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;->onUpdated(Ljava/util/List;)V

    .line 127
    .line 128
    .line 129
    :cond_2
    return-void
.end method
