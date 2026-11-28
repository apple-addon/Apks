.class public final Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J3\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\t2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J3\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00100\t2\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u00062\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\t\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ;\u0010!\u001a\u00020\u00062\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010%\u001a\u00020\u00062\u0008\u0010$\u001a\u0004\u0018\u00010#\u00a2\u0006\u0004\u0008%\u0010&J\u001f\u0010)\u001a\u00020\u00062\u0006\u0010\'\u001a\u00020\u00172\u0008\u0010(\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008)\u0010*J\u001f\u0010,\u001a\u00020\u00062\u0008\u0010+\u001a\u0004\u0018\u00010#2\u0006\u0010\'\u001a\u00020\u0017\u00a2\u0006\u0004\u0008,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010.R\u001c\u00100\u001a\n /*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101R \u00103\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00100\t028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u001a\u00105\u001a\u0008\u0012\u0004\u0012\u00020#028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00104R\u001a\u00106\u001a\u0008\u0012\u0004\u0012\u00020#028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u00104R\u001a\u00107\u001a\u0008\u0012\u0004\u0012\u00020#028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00104R \u0010\u000b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00100\t028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u00104R\u0016\u0010\u001f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u00108R\u0016\u0010 \u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008 \u00108R\u0016\u00109\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u00108R#\u0010<\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00100\t028\u0006\u00a2\u0006\u000c\n\u0004\u0008<\u00104\u001a\u0004\u0008=\u0010>\u00a8\u0006?"
    }
    d2 = {
        "Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;",
        "Landroidx/lifecycle/b0;",
        "Lea/d;",
        "stringResource",
        "<init>",
        "(Lea/d;)V",
        "",
        "updateDataItems",
        "()V",
        "",
        "Lfa/e;",
        "queueItems",
        "Lcom/apple/android/music/player/e1;",
        "controller",
        "",
        "isRepeatOn",
        "Lfa/a;",
        "decorateQueueItems",
        "(Ljava/util/List;Lcom/apple/android/music/player/e1;Z)Ljava/util/List;",
        "items",
        "isAutoPlayOn",
        "addHeadersInEachSection",
        "(Ljava/util/List;ZZ)Ljava/util/List;",
        "",
        "type",
        "Lfa/c;",
        "getHeaderItemByType",
        "(I)Lfa/c;",
        "Lfa/d;",
        "updateHistory",
        "(Ljava/util/List;)V",
        "hasQueueSection",
        "hasMultipleContainers",
        "updateQueue",
        "(Ljava/util/List;Lcom/apple/android/music/player/e1;ZZZ)V",
        "",
        "title",
        "updateContinuePlayingSubtitle",
        "(Ljava/lang/String;)V",
        "repeatableSongsCount",
        "currentTrackNumber",
        "updateNumberOfMoreSongsTitle",
        "(ILjava/lang/Integer;)V",
        "containerTitle",
        "updateRepeatModeTitle",
        "(Ljava/lang/String;I)V",
        "Lea/d;",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "Landroidx/lifecycle/MutableLiveData;",
        "historyItems",
        "Landroidx/lifecycle/MutableLiveData;",
        "continuePlayingSubtitle",
        "numberOfMoreSongsTitle",
        "repeatModeTitle",
        "Z",
        "numOfQueuedSongs",
        "I",
        "onlyHasAutoplayItems",
        "dataItems",
        "getDataItems",
        "()Landroidx/lifecycle/MutableLiveData;",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final TAG:Ljava/lang/String;

.field private final continuePlayingSubtitle:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final dataItems:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lfa/a;",
            ">;>;"
        }
    .end annotation
.end field

.field private hasMultipleContainers:Z

.field private hasQueueSection:Z

.field private final historyItems:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lfa/a;",
            ">;>;"
        }
    .end annotation
.end field

.field private numOfQueuedSongs:I

.field private final numberOfMoreSongsTitle:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private onlyHasAutoplayItems:Z

.field private final queueItems:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lfa/a;",
            ">;>;"
        }
    .end annotation
.end field

.field private final repeatModeTitle:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final stringResource:Lea/d;


# direct methods
.method public constructor <init>(Lea/d;)V
    .locals 1

    .line 1
    const-string v0, "stringResource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->stringResource:Lea/d;

    .line 10
    .line 11
    const-string p1, "NewPlayerQueueViewModel"

    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->TAG:Ljava/lang/String;

    .line 14
    .line 15
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 16
    .line 17
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 18
    .line 19
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->historyItems:Landroidx/lifecycle/MutableLiveData;

    .line 23
    .line 24
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 25
    .line 26
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->continuePlayingSubtitle:Landroidx/lifecycle/MutableLiveData;

    .line 30
    .line 31
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 32
    .line 33
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->numberOfMoreSongsTitle:Landroidx/lifecycle/MutableLiveData;

    .line 37
    .line 38
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 39
    .line 40
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->repeatModeTitle:Landroidx/lifecycle/MutableLiveData;

    .line 44
    .line 45
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->queueItems:Landroidx/lifecycle/MutableLiveData;

    .line 51
    .line 52
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 53
    .line 54
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->dataItems:Landroidx/lifecycle/MutableLiveData;

    .line 58
    .line 59
    return-void
.end method

.method private final addHeadersInEachSection(Ljava/util/List;ZZ)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lfa/e;",
            ">;ZZ)",
            "Ljava/util/List<",
            "Lfa/a;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->numOfQueuedSongs:I

    .line 3
    .line 4
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lfa/e;

    .line 23
    .line 24
    iget v2, v2, Lfa/a;->a:I

    .line 25
    .line 26
    const/16 v3, 0x9

    .line 27
    .line 28
    if-ne v2, v3, :cond_1

    .line 29
    .line 30
    const/4 v3, 0x7

    .line 31
    invoke-direct {p0, v3}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->getHeaderItemByType(I)Lfa/c;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    iput-boolean v3, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->onlyHasAutoplayItems:Z

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-direct {p0, v2}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->getHeaderItemByType(I)Lfa/c;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    iput-boolean v0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->onlyHasAutoplayItems:Z

    .line 50
    .line 51
    :goto_0
    new-instance v3, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    const/4 v5, 0x4

    .line 61
    if-ge v0, v4, :cond_4

    .line 62
    .line 63
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    check-cast v4, Lfa/e;

    .line 68
    .line 69
    iget v6, v4, Lfa/a;->a:I

    .line 70
    .line 71
    if-ne v6, v2, :cond_2

    .line 72
    .line 73
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    add-int/lit8 v0, v0, 0x1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 80
    .line 81
    .line 82
    if-ne v2, v5, :cond_3

    .line 83
    .line 84
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    iput v2, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->numOfQueuedSongs:I

    .line 89
    .line 90
    :cond_3
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 91
    .line 92
    .line 93
    iget v2, v4, Lfa/a;->a:I

    .line 94
    .line 95
    invoke-direct {p0, v2}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->getHeaderItemByType(I)Lfa/c;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_4
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-nez p1, :cond_5

    .line 108
    .line 109
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 110
    .line 111
    .line 112
    if-ne v2, v5, :cond_5

    .line 113
    .line 114
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    iput p1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->numOfQueuedSongs:I

    .line 119
    .line 120
    :cond_5
    if-eqz p2, :cond_6

    .line 121
    .line 122
    new-instance p1, Lfa/g;

    .line 123
    .line 124
    iget-object v0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->repeatModeTitle:Landroidx/lifecycle/MutableLiveData;

    .line 125
    .line 126
    invoke-direct {p1, v0}, Lfa/g;-><init>(Landroidx/lifecycle/H;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    :cond_6
    if-nez p3, :cond_7

    .line 133
    .line 134
    if-nez p2, :cond_7

    .line 135
    .line 136
    new-instance p1, Lfa/f;

    .line 137
    .line 138
    iget-object p0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->numberOfMoreSongsTitle:Landroidx/lifecycle/MutableLiveData;

    .line 139
    .line 140
    invoke-direct {p1, p0}, Lfa/f;-><init>(Landroidx/lifecycle/H;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    :cond_7
    return-object v1
.end method

.method private final decorateQueueItems(Ljava/util/List;Lcom/apple/android/music/player/e1;Z)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lfa/e;",
            ">;",
            "Lcom/apple/android/music/player/e1;",
            "Z)",
            "Ljava/util/List<",
            "Lfa/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p2, p2, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 2
    .line 3
    iget v0, p2, Lcom/apple/android/music/player/Y0;->H:I

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move v0, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v2

    .line 12
    :goto_0
    iget p2, p2, Lcom/apple/android/music/player/Y0;->L:I

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    if-ne p2, v3, :cond_1

    .line 16
    .line 17
    move p2, v1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move p2, v2

    .line 20
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-interface {p1, v1, v3}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/Iterable;

    .line 29
    .line 30
    new-instance v3, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    :cond_2
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_6

    .line 44
    .line 45
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    move-object v5, v4

    .line 50
    check-cast v5, Lfa/e;

    .line 51
    .line 52
    iget-object v5, v5, Lfa/e;->b:Lz3/w;

    .line 53
    .line 54
    iget-object v5, v5, Lz3/w;->d:Lz3/y;

    .line 55
    .line 56
    iget-object v5, v5, Lz3/y;->J:Landroid/os/Bundle;

    .line 57
    .line 58
    if-eqz v5, :cond_3

    .line 59
    .line 60
    const-string v6, "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"

    .line 61
    .line 62
    invoke-virtual {v5, v6, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    goto :goto_3

    .line 67
    :cond_3
    move v5, v2

    .line 68
    :goto_3
    if-eqz v5, :cond_5

    .line 69
    .line 70
    if-nez v0, :cond_4

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_4
    move v5, v2

    .line 74
    goto :goto_5

    .line 75
    :cond_5
    :goto_4
    move v5, v1

    .line 76
    :goto_5
    if-eqz v5, :cond_2

    .line 77
    .line 78
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_6
    invoke-direct {p0, v3, p3, p2}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->addHeadersInEachSection(Ljava/util/List;ZZ)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0
.end method

.method private final getHeaderItemByType(I)Lfa/c;
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    if-eq p1, v0, :cond_2

    .line 3
    .line 4
    const/4 v1, 0x7

    .line 5
    if-eq p1, v1, :cond_1

    .line 6
    .line 7
    const/16 p0, 0x9

    .line 8
    .line 9
    if-ne p1, p0, :cond_0

    .line 10
    .line 11
    new-instance p0, Lfa/c;

    .line 12
    .line 13
    const/16 p1, 0x8

    .line 14
    .line 15
    invoke-direct {p0, p1, v0}, Lfa/c;-><init>(II)V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/Exception;

    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    new-instance p1, Lfa/b;

    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->continuePlayingSubtitle:Landroidx/lifecycle/MutableLiveData;

    .line 28
    .line 29
    invoke-direct {p1, p0}, Lfa/b;-><init>(Landroidx/lifecycle/H;)V

    .line 30
    .line 31
    .line 32
    return-object p1

    .line 33
    :cond_2
    new-instance p0, Lfa/c;

    .line 34
    .line 35
    const/4 p1, 0x3

    .line 36
    const/4 v0, 0x2

    .line 37
    invoke-direct {p0, p1, v0}, Lfa/c;-><init>(II)V

    .line 38
    .line 39
    .line 40
    return-object p0
.end method

.method private final updateDataItems()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->historyItems:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Ljava/util/List;

    .line 13
    .line 14
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    check-cast v1, Ljava/util/Collection;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v1, v2

    .line 22
    :goto_0
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->queueItems:Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/util/Collection;

    .line 32
    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->queueItems:Landroidx/lifecycle/MutableLiveData;

    .line 43
    .line 44
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Ljava/util/List;

    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    move-object v2, v1

    .line 53
    check-cast v2, Ljava/util/Collection;

    .line 54
    .line 55
    :cond_2
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_3
    :goto_1
    new-instance v1, Lfa/a;

    .line 60
    .line 61
    const/16 v2, 0xb

    .line 62
    .line 63
    invoke-direct {v1, v2}, Lfa/a;-><init>(I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->dataItems:Landroidx/lifecycle/MutableLiveData;

    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method


# virtual methods
.method public final getDataItems()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lfa/a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->dataItems:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final updateContinuePlayingSubtitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->onlyHasAutoplayItems:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->continuePlayingSubtitle:Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->stringResource:Lea/d;

    .line 8
    .line 9
    invoke-interface {p0}, Lea/d;->b()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    if-eqz p1, :cond_2

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->continuePlayingSubtitle:Landroidx/lifecycle/MutableLiveData;

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->stringResource:Lea/d;

    .line 29
    .line 30
    invoke-interface {p0, p1}, Lea/d;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->continuePlayingSubtitle:Landroidx/lifecycle/MutableLiveData;

    .line 39
    .line 40
    const-string p1, ""

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final updateHistory(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lfa/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "items"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->historyItems:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->updateDataItems()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final updateNumberOfMoreSongsTitle(ILjava/lang/Integer;)V
    .locals 2

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->numberOfMoreSongsTitle:Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    sub-int/2addr p1, p2

    .line 16
    add-int/lit8 p2, p1, 0x1

    .line 17
    .line 18
    const/16 v1, 0x64

    .line 19
    .line 20
    if-le p2, v1, :cond_1

    .line 21
    .line 22
    add-int/lit8 p1, p1, -0x63

    .line 23
    .line 24
    iget-object p2, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->numberOfMoreSongsTitle:Landroidx/lifecycle/MutableLiveData;

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->stringResource:Lea/d;

    .line 27
    .line 28
    invoke-interface {p0, p1}, Lea/d;->e(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p2, p0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->numberOfMoreSongsTitle:Landroidx/lifecycle/MutableLiveData;

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final updateQueue(Ljava/util/List;Lcom/apple/android/music/player/e1;ZZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lfa/e;",
            ">;",
            "Lcom/apple/android/music/player/e1;",
            "ZZZ)V"
        }
    .end annotation

    .line 1
    const-string v0, "items"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "controller"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-boolean p4, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->hasQueueSection:Z

    .line 12
    .line 13
    iput-boolean p5, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->hasMultipleContainers:Z

    .line 14
    .line 15
    iget-object p4, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->queueItems:Landroidx/lifecycle/MutableLiveData;

    .line 16
    .line 17
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->decorateQueueItems(Ljava/util/List;Lcom/apple/android/music/player/e1;Z)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p4, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->updateDataItems()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final updateRepeatModeTitle(Ljava/lang/String;I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->repeatModeTitle:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->stringResource:Lea/d;

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->hasQueueSection:Z

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->hasMultipleContainers:Z

    .line 8
    .line 9
    iget v6, p0, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->numOfQueuedSongs:I

    .line 10
    .line 11
    move-object v4, p1

    .line 12
    move v5, p2

    .line 13
    invoke-interface/range {v1 .. v6}, Lea/d;->d(ZZLjava/lang/String;II)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
