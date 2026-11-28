.class public final Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010!\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u0015\u0010\u000c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J%\u0010\u0015\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00140\u00130\u00120\u00110\n\u00a2\u0006\u0004\u0008\u0015\u0010\rJ\u0019\u0010\u0018\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00170\u00160\n\u00a2\u0006\u0004\u0008\u0018\u0010\rJ\u0013\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\'\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001c2\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001c\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0008\u0010#\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008$\u0010%J!\u0010(\u001a\u00020\u00172\u0008\u0010&\u001a\u0004\u0018\u00010\u00172\u0008\u0010\'\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008(\u0010)R\u001a\u0010+\u001a\u0008\u0012\u0004\u0012\u00020\u00170*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u001a\u0010-\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R \u00100\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00170\u00160/8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101R,\u00102\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00140\u00130\u00120\u00110/8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00101R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0/8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00101\u00a8\u00066"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "clearState",
        "()V",
        "onCleared",
        "Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
        "getSongInfoLiveResult",
        "()Landroidx/lifecycle/H;",
        "songInfoPtr",
        "setSongInfo",
        "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V",
        "Lcom/apple/android/music/player/viewmodel/a;",
        "Lcom/apple/android/music/common/T0;",
        "Lkotlin/Function0;",
        "",
        "getInteractionLiveResult",
        "Ljava/util/SortedSet;",
        "",
        "getLiveSelectedLines",
        "getSelectedLyricLines",
        "()Ljava/util/SortedSet;",
        "lineId",
        "",
        "canAddToSelection",
        "notifyObservers",
        "toggleSelectedLine",
        "(IZZ)Z",
        "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;",
        "songInfo",
        "initialSelectedLine",
        "buildCharacterCounts",
        "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Ljava/lang/Integer;)V",
        "from",
        "to",
        "sumCharacterCount",
        "(Ljava/lang/Integer;Ljava/lang/Integer;)I",
        "",
        "mCharCounts",
        "Ljava/util/List;",
        "mSelectedLines",
        "Ljava/util/SortedSet;",
        "Landroidx/lifecycle/MutableLiveData;",
        "mLiveSelectedLines",
        "Landroidx/lifecycle/MutableLiveData;",
        "mLiveResult",
        "mLiveSongInfo",
        "Companion",
        "a",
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

.field public static final Companion:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel$a;

.field private static final TAG:Ljava/lang/String; = "ShareLyricsLineStateViewModel"


# instance fields
.field private final mCharCounts:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final mLiveResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Lcom/apple/android/music/common/T0<",
            "Loi/a<",
            "Ljava/lang/Object;",
            ">;>;>;>;"
        }
    .end annotation
.end field

.field private final mLiveSelectedLines:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/SortedSet<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mLiveSongInfo:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
            ">;"
        }
    .end annotation
.end field

.field private final mSelectedLines:Ljava/util/SortedSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/SortedSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->Companion:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mCharCounts:Ljava/util/List;

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    new-array p1, p1, [Ljava/lang/Integer;

    .line 18
    .line 19
    new-instance v0, Ljava/util/TreeSet;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/TreeSet;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-static {p1, v0}, Lbi/n;->h0([Ljava/lang/Object;Ljava/util/AbstractSet;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 28
    .line 29
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 30
    .line 31
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mLiveSelectedLines:Landroidx/lifecycle/MutableLiveData;

    .line 35
    .line 36
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 37
    .line 38
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 42
    .line 43
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 44
    .line 45
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mLiveSongInfo:Landroidx/lifecycle/MutableLiveData;

    .line 49
    .line 50
    return-void
.end method

.method public static synthetic a(ILjava/lang/Integer;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->toggleSelectedLine$lambda$0(ILjava/lang/Integer;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->toggleSelectedLine$lambda$1(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final clearState()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mCharCounts:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mLiveSelectedLines:Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mLiveSongInfo:Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static synthetic toggleSelectedLine$default(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;IZZILjava/lang/Object;)Z
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x1

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->toggleSelectedLine(IZZ)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private static final toggleSelectedLine$lambda$0(ILjava/lang/Integer;)Z
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eq p1, p0, :cond_1

    .line 9
    .line 10
    :goto_0
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_1
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method private static final toggleSelectedLine$lambda$1(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;I)Lkotlin/Unit;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mLiveSelectedLines:Landroidx/lifecycle/MutableLiveData;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 18
    .line 19
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0
.end method


# virtual methods
.method public final buildCharacterCounts(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Ljava/lang/Integer;)V
    .locals 6

    .line 1
    const-string v0, "songInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mCharCounts:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getSections()Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance v0, Lcom/apple/android/music/ttml/j;

    .line 16
    .line 17
    invoke-direct {v0, p1}, Lcom/apple/android/music/ttml/j;-><init>(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/j;->b()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mCharCounts:Ljava/util/List;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move v1, v2

    .line 35
    :goto_0
    if-ge v1, p1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v3}, Lcom/apple/android/music/common/actionsheet/lyrics/a;->a(Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    iget-object v4, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mCharCounts:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    check-cast v5, Ljava/lang/Number;

    .line 59
    .line 60
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v3, :cond_0

    .line 65
    .line 66
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    goto :goto_1

    .line 71
    :cond_0
    move v3, v2

    .line 72
    :goto_1
    add-int/2addr v5, v3

    .line 73
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    add-int/lit8 v1, v1, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    if-eqz p2, :cond_2

    .line 84
    .line 85
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    const/4 p2, 0x1

    .line 90
    invoke-virtual {p0, p1, p2, v2}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->toggleSelectedLine(IZZ)Z

    .line 91
    .line 92
    .line 93
    :cond_2
    return-void
.end method

.method public final getInteractionLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Lcom/apple/android/music/common/T0<",
            "Loi/a<",
            "Ljava/lang/Object;",
            ">;>;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLiveSelectedLines()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/util/SortedSet<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mLiveSelectedLines:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedLyricLines()Ljava/util/SortedSet;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/SortedSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSongInfoLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mLiveSongInfo:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public onCleared()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->clearState()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final setSongInfo(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V
    .locals 1

    .line 1
    const-string v0, "songInfoPtr"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mLiveSongInfo:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final sumCharacterCount(Ljava/lang/Integer;Ljava/lang/Integer;)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    if-ltz v1, :cond_1

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move p1, v0

    .line 20
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mCharCounts:Ljava/util/List;

    .line 21
    .line 22
    invoke-static {v1}, Lbi/o;->s(Ljava/util/List;)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-gt p1, v1, :cond_2

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mCharCounts:Ljava/util/List;

    .line 30
    .line 31
    invoke-static {p1}, Lbi/o;->s(Ljava/util/List;)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    :goto_2
    if-eqz p2, :cond_3

    .line 36
    .line 37
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    goto :goto_3

    .line 42
    :cond_3
    move v1, v0

    .line 43
    :goto_3
    if-ltz v1, :cond_4

    .line 44
    .line 45
    if-eqz p2, :cond_4

    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    :cond_4
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mCharCounts:Ljava/util/List;

    .line 52
    .line 53
    invoke-static {p2}, Lbi/o;->s(Ljava/util/List;)I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    if-gt v0, p2, :cond_5

    .line 58
    .line 59
    goto :goto_4

    .line 60
    :cond_5
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mCharCounts:Ljava/util/List;

    .line 61
    .line 62
    invoke-static {p2}, Lbi/o;->s(Ljava/util/List;)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    :goto_4
    if-le p1, v0, :cond_6

    .line 67
    .line 68
    goto :goto_5

    .line 69
    :cond_6
    move v2, v0

    .line 70
    move v0, p1

    .line 71
    move p1, v2

    .line 72
    :goto_5
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mCharCounts:Ljava/util/List;

    .line 73
    .line 74
    add-int/lit8 p1, p1, 0x1

    .line 75
    .line 76
    invoke-static {p2}, Lbi/o;->s(Ljava/util/List;)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Ljava/lang/Number;

    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mCharCounts:Ljava/util/List;

    .line 95
    .line 96
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    check-cast p0, Ljava/lang/Number;

    .line 101
    .line 102
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    sub-int/2addr p1, p0

    .line 107
    return p1
.end method

.method public final toggleSelectedLine(IZZ)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 16
    .line 17
    invoke-interface {p2}, Ljava/util/Set;->size()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-ne p2, v2, :cond_0

    .line 22
    .line 23
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 24
    .line 25
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-interface {p2, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    goto/16 :goto_3

    .line 33
    .line 34
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 35
    .line 36
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/n;

    .line 37
    .line 38
    invoke-direct {v0, p1}, Lcom/apple/android/music/common/actionsheet/lyrics/n;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-static {p2, v0}, Lbi/s;->J(Ljava/lang/Iterable;Loi/l;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    :goto_0
    move v1, v2

    .line 45
    goto/16 :goto_3

    .line 46
    .line 47
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_7

    .line 54
    .line 55
    if-eqz p2, :cond_5

    .line 56
    .line 57
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 58
    .line 59
    invoke-interface {p2}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    check-cast p2, Ljava/lang/Number;

    .line 64
    .line 65
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    if-ge p1, p2, :cond_3

    .line 70
    .line 71
    move p2, p1

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 74
    .line 75
    invoke-interface {p2}, Ljava/util/SortedSet;->last()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    check-cast p2, Ljava/lang/Number;

    .line 80
    .line 81
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    add-int/2addr p2, v2

    .line 86
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 87
    .line 88
    invoke-interface {v0}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Ljava/lang/Number;

    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-ge p1, v0, :cond_4

    .line 99
    .line 100
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 101
    .line 102
    invoke-interface {p1}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    check-cast p1, Ljava/lang/Number;

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    sub-int/2addr p1, v2

    .line 113
    :cond_4
    if-gt p2, p1, :cond_1

    .line 114
    .line 115
    :goto_2
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 116
    .line 117
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    if-eq p2, p1, :cond_1

    .line 125
    .line 126
    add-int/lit8 p2, p2, 0x1

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_5
    new-instance p2, Lcom/apple/android/music/common/actionsheet/lyrics/o;

    .line 130
    .line 131
    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/common/actionsheet/lyrics/o;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;I)V

    .line 132
    .line 133
    .line 134
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 135
    .line 136
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-le v0, v2, :cond_6

    .line 141
    .line 142
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 143
    .line 144
    new-instance p1, Lcom/apple/android/music/player/viewmodel/a;

    .line 145
    .line 146
    new-instance p3, Lcom/apple/android/music/common/T0;

    .line 147
    .line 148
    sget-object v0, Lcom/apple/android/music/common/U0;->CONFIRMATION_REQUIRED:Lcom/apple/android/music/common/U0;

    .line 149
    .line 150
    const/4 v2, 0x0

    .line 151
    invoke-direct {p3, v0, p2, v2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    invoke-direct {p1, p3}, Lcom/apple/android/music/player/viewmodel/a;-><init>(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    return v1

    .line 161
    :cond_6
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 162
    .line 163
    invoke-interface {p2}, Ljava/util/Set;->clear()V

    .line 164
    .line 165
    .line 166
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 167
    .line 168
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-interface {p2, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    goto/16 :goto_0

    .line 176
    .line 177
    :cond_7
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 178
    .line 179
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-interface {p2, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    goto/16 :goto_0

    .line 187
    .line 188
    :goto_3
    if-eqz p3, :cond_8

    .line 189
    .line 190
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mLiveSelectedLines:Landroidx/lifecycle/MutableLiveData;

    .line 191
    .line 192
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->mSelectedLines:Ljava/util/SortedSet;

    .line 193
    .line 194
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    :cond_8
    return v1
.end method
