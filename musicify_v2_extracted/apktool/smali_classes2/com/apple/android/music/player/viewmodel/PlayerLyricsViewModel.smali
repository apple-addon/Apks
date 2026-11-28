.class public final Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$a;,
        Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$b;,
        Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$c;,
        Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;,
        Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0019\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u0000 ^2\u00020\u0001:\u0005_`abcB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J)\u0010\u000e\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u000c\u0012\n\u0018\u00010\u000cj\u0004\u0018\u0001`\r0\n0\t\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00190\u00180\t\u00a2\u0006\u0004\u0008\u001a\u0010\u000fJ-\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008!\u0010\"J\u0019\u0010$\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020#0\u00180\t\u00a2\u0006\u0004\u0008$\u0010\u000fJ\u0019\u0010&\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020%0\u00180\t\u00a2\u0006\u0004\u0008&\u0010\u000fJ\u0019\u0010(\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\'0\u00180\t\u00a2\u0006\u0004\u0008(\u0010\u000fJ\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020#\u00a2\u0006\u0004\u0008*\u0010+J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020%\u00a2\u0006\u0004\u0008-\u0010.J%\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u001f\u00a2\u0006\u0004\u00082\u00103J\u0017\u00104\u001a\u0004\u0018\u00010\u001b2\u0006\u00100\u001a\u00020\u001b\u00a2\u0006\u0004\u00084\u00105J\u0019\u00107\u001a\u00020\u00062\u0008\u00106\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u00087\u00108R0\u0010:\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u000c\u0012\n\u0018\u00010\u000cj\u0004\u0018\u0001`\r0\n098\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R \u0010<\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020#0\u0018098\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010;R \u0010=\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020%0\u0018098\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008=\u0010;R \u0010>\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\'0\u0018098\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010;R \u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0?8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR \u0010B\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00190\u0018098\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010;R\"\u0010C\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008C\u0010D\u001a\u0004\u0008E\u0010F\"\u0004\u0008G\u0010HR\"\u0010I\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008I\u0010J\u001a\u0004\u0008K\u0010\u0012\"\u0004\u0008L\u0010MR\u001d\u0010N\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008N\u0010O\u001a\u0004\u0008P\u0010\u000fR%\u0010R\u001a\u0010\u0012\u000c\u0012\n Q*\u0004\u0018\u00010\u001f0\u001f098\u0006\u00a2\u0006\u000c\n\u0004\u0008R\u0010;\u001a\u0004\u0008S\u0010TR\u001d\u0010U\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008U\u0010O\u001a\u0004\u0008V\u0010\u000fR%\u0010W\u001a\u0010\u0012\u000c\u0012\n Q*\u0004\u0018\u00010\u001f0\u001f098\u0006\u00a2\u0006\u000c\n\u0004\u0008W\u0010;\u001a\u0004\u0008X\u0010TR\u001d\u0010Z\u001a\u0008\u0012\u0004\u0012\u00020\u001f0Y8\u0006\u00a2\u0006\u000c\n\u0004\u0008Z\u0010[\u001a\u0004\u0008\\\u0010]\u00a8\u0006d"
    }
    d2 = {
        "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "onCleared",
        "()V",
        "Landroidx/lifecycle/H;",
        "Lkotlin/Pair;",
        "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "getLyricsResult",
        "()Landroidx/lifecycle/H;",
        "",
        "getCurrentLyricsAdamId",
        "()Ljava/lang/String;",
        "getCurrentLyricsId",
        "Lcom/apple/android/music/model/PlaybackItem;",
        "currentPlaybackItem",
        "loadLyrics",
        "(Lcom/apple/android/music/model/PlaybackItem;)V",
        "Lcom/apple/android/music/player/viewmodel/a;",
        "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;",
        "getLiveWordHighlightProperties",
        "",
        "lineId",
        "wordId",
        "wordAnimationDuration",
        "",
        "isBackgroundWord",
        "notifyWordHighlight",
        "(IIIZ)V",
        "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;",
        "getLiveShareLyricsLifetime",
        "Landroid/os/Bundle;",
        "getLiveHighlightedLineVisualProperties",
        "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$c;",
        "getLiveLyricsDeeplink",
        "stage",
        "notifyShareLyricsLifetime",
        "(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;)V",
        "visualProps",
        "describeHighlightedLine",
        "(Landroid/os/Bundle;)V",
        "adamId",
        "startMillis",
        "awaitPlayFromStartMillis",
        "setLyricsDeeplink",
        "(Ljava/lang/String;IZ)V",
        "getLyricLineIndex",
        "(I)Ljava/lang/Integer;",
        "songInfo",
        "buildTimeRangeToLyricsMap",
        "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V",
        "Landroidx/lifecycle/MutableLiveData;",
        "mLyricsResult",
        "Landroidx/lifecycle/MutableLiveData;",
        "mShareLyricsLifetime",
        "mHighlightedLineViewProps",
        "mLyricsDeeplink",
        "Lcom/apple/android/music/utils/z0;",
        "mTimeRangeToLyricIndexMap",
        "Lcom/apple/android/music/utils/z0;",
        "mWordHighlightProps",
        "currentHighlightedLine",
        "I",
        "getCurrentHighlightedLine",
        "()I",
        "setCurrentHighlightedLine",
        "(I)V",
        "currentSystemLyricsLanguage",
        "Ljava/lang/String;",
        "getCurrentSystemLyricsLanguage",
        "setCurrentSystemLyricsLanguage",
        "(Ljava/lang/String;)V",
        "translationSelectedLiveResult",
        "Landroidx/lifecycle/H;",
        "getTranslationSelectedLiveResult",
        "kotlin.jvm.PlatformType",
        "translationAvailableLiveResult",
        "getTranslationAvailableLiveResult",
        "()Landroidx/lifecycle/MutableLiveData;",
        "pronunciationSelectedLiveResult",
        "getPronunciationSelectedLiveResult",
        "pronunciationAvailableLiveResult",
        "getPronunciationAvailableLiveResult",
        "Landroidx/lifecycle/MediatorLiveData;",
        "translationOrPronunciationSelectedLiveResult",
        "Landroidx/lifecycle/MediatorLiveData;",
        "getTranslationOrPronunciationSelectedLiveResult",
        "()Landroidx/lifecycle/MediatorLiveData;",
        "Companion",
        "b",
        "d",
        "c",
        "e",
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

.field public static final Companion:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$b;

.field private static final TAG:Ljava/lang/String; = "PlayerLyricsViewModel"


# instance fields
.field private currentHighlightedLine:I

.field private currentSystemLyricsLanguage:Ljava/lang/String;

.field private final mHighlightedLineViewProps:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Landroid/os/Bundle;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mLyricsDeeplink:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$c;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mLyricsResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lkotlin/Pair<",
            "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
            "Ljava/lang/Exception;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mShareLyricsLifetime:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mTimeRangeToLyricIndexMap:Lcom/apple/android/music/utils/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/utils/z0<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final mWordHighlightProps:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;",
            ">;>;"
        }
    .end annotation
.end field

.field private final pronunciationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final pronunciationSelectedLiveResult:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final translationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final translationOrPronunciationSelectedLiveResult:Landroidx/lifecycle/MediatorLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MediatorLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final translationSelectedLiveResult:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->Companion:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    const-string v2, "application"

    .line 4
    .line 5
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 9
    .line 10
    .line 11
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mLyricsResult:Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mShareLyricsLifetime:Landroidx/lifecycle/MutableLiveData;

    .line 24
    .line 25
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mHighlightedLineViewProps:Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mLyricsDeeplink:Landroidx/lifecycle/MutableLiveData;

    .line 38
    .line 39
    new-instance p1, Lcom/apple/android/music/utils/z0;

    .line 40
    .line 41
    invoke-direct {p1}, Lcom/apple/android/music/utils/z0;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mTimeRangeToLyricIndexMap:Lcom/apple/android/music/utils/z0;

    .line 45
    .line 46
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 47
    .line 48
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mWordHighlightProps:Landroidx/lifecycle/MutableLiveData;

    .line 52
    .line 53
    const/4 p1, -0x1

    .line 54
    iput p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->currentHighlightedLine:I

    .line 55
    .line 56
    invoke-static {}, Lcom/apple/android/music/playback/util/LocaleUtil;->getSystemLyricsLanguage()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->currentSystemLyricsLanguage:Ljava/lang/String;

    .line 61
    .line 62
    sget-object p1, Lja/i0;->a:Lja/i0;

    .line 63
    .line 64
    invoke-static {}, Lja/i0;->j()LQj/b0;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    iget-object v2, v2, Lu3/a;->a:Lei/e;

    .line 73
    .line 74
    invoke-static {p1, v2, v1}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationSelectedLiveResult:Landroidx/lifecycle/H;

    .line 79
    .line 80
    new-instance v2, Landroidx/lifecycle/MutableLiveData;

    .line 81
    .line 82
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 83
    .line 84
    invoke-direct {v2, v3}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    iput-object v2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 88
    .line 89
    invoke-static {}, Lja/i0;->h()Lja/E0;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    sget-object v5, Lja/i0;->k:LO2/e$a;

    .line 94
    .line 95
    invoke-virtual {v4, v5, v3}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    new-instance v5, Lja/p0;

    .line 100
    .line 101
    const/4 v6, 0x0

    .line 102
    invoke-direct {v5, v1, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 103
    .line 104
    .line 105
    new-instance v6, LQj/b0;

    .line 106
    .line 107
    invoke-direct {v6, v4, v5}, LQj/b0;-><init>(LQj/g;Loi/p;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    iget-object v4, v4, Lu3/a;->a:Lei/e;

    .line 115
    .line 116
    invoke-static {v6, v4, v1}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    iput-object v4, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->pronunciationSelectedLiveResult:Landroidx/lifecycle/H;

    .line 121
    .line 122
    new-instance v5, Landroidx/lifecycle/MutableLiveData;

    .line 123
    .line 124
    invoke-direct {v5, v3}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    iput-object v5, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->pronunciationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 128
    .line 129
    new-instance v3, Landroidx/lifecycle/MediatorLiveData;

    .line 130
    .line 131
    invoke-direct {v3}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 132
    .line 133
    .line 134
    new-instance v6, LE1/k;

    .line 135
    .line 136
    invoke-direct {v6, v3, v1, p0}, LE1/k;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    new-instance v7, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0;

    .line 140
    .line 141
    invoke-direct {v7, v6}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3, p1, v7}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 145
    .line 146
    .line 147
    new-instance p1, LS/E0;

    .line 148
    .line 149
    invoke-direct {p1, v3, v0, p0}, LS/E0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    new-instance v6, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0;

    .line 153
    .line 154
    invoke-direct {v6, p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v3, v4, v6}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 158
    .line 159
    .line 160
    new-instance p1, LS/H0;

    .line 161
    .line 162
    invoke-direct {p1, v3, v1, p0}, LS/H0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    new-instance v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0;

    .line 166
    .line 167
    invoke-direct {v1, p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v3, v2, v1}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 171
    .line 172
    .line 173
    new-instance p1, LU5/L;

    .line 174
    .line 175
    invoke-direct {p1, v3, v0, p0}, LU5/L;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    new-instance v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0;

    .line 179
    .line 180
    invoke-direct {v0, p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v3, v5, v0}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 184
    .line 185
    .line 186
    iput-object v3, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationOrPronunciationSelectedLiveResult:Landroidx/lifecycle/MediatorLiveData;

    .line 187
    .line 188
    return-void
.end method

.method public static synthetic a(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationOrPronunciationSelectedLiveResult$lambda$4$lambda$3(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$buildTimeRangeToLyricsMap(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->buildTimeRangeToLyricsMap(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getMLyricsResult$p(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mLyricsResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationOrPronunciationSelectedLiveResult$lambda$4$lambda$2(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final buildTimeRangeToLyricsMap(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mTimeRangeToLyricIndexMap:Lcom/apple/android/music/utils/z0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/utils/z0;->a:Ljava/util/TreeMap;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/TreeMap;->clear()V

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getSections()Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    new-instance v0, Lcom/apple/android/music/ttml/j;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Lcom/apple/android/music/ttml/j;-><init>(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/j;->b()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    const/4 v1, 0x0

    .line 32
    :goto_0
    if-ge v1, p1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iget-object v3, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mTimeRangeToLyricIndexMap:Lcom/apple/android/music/utils/z0;

    .line 43
    .line 44
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getBegin()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;->getEnd()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    iget-object v3, v3, Lcom/apple/android/music/utils/z0;->a:Ljava/util/TreeMap;

    .line 65
    .line 66
    new-instance v6, Lcom/apple/android/music/utils/z0$b;

    .line 67
    .line 68
    invoke-direct {v6, v2, v5}, Lcom/apple/android/music/utils/z0$b;-><init>(Ljava/lang/Comparable;Ljava/io/Serializable;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3, v4, v6}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    check-cast v2, Lcom/apple/android/music/utils/z0$b;

    .line 76
    .line 77
    add-int/lit8 v1, v1, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    return-void
.end method

.method public static synthetic c(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationOrPronunciationSelectedLiveResult$lambda$4$lambda$1(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationOrPronunciationSelectedLiveResult$lambda$4$lambda$0(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final translationOrPronunciationSelectedLiveResult$lambda$4$lambda$0(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    iget-object p2, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    invoke-virtual {p2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_1

    .line 20
    .line 21
    :cond_0
    iget-object p2, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->pronunciationSelectedLiveResult:Landroidx/lifecycle/H;

    .line 22
    .line 23
    invoke-virtual {p2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_2

    .line 34
    .line 35
    iget-object p1, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->pronunciationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    :cond_1
    const/4 p1, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 p1, 0x0

    .line 50
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0
.end method

.method private static final translationOrPronunciationSelectedLiveResult$lambda$4$lambda$1(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    iget-object p2, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->pronunciationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    invoke-virtual {p2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_1

    .line 20
    .line 21
    :cond_0
    iget-object p2, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationSelectedLiveResult:Landroidx/lifecycle/H;

    .line 22
    .line 23
    invoke-virtual {p2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_2

    .line 34
    .line 35
    iget-object p1, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    :cond_1
    const/4 p1, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 p1, 0x0

    .line 50
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0
.end method

.method private static final translationOrPronunciationSelectedLiveResult$lambda$4$lambda$2(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationSelectedLiveResult:Landroidx/lifecycle/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_1

    .line 20
    .line 21
    :cond_0
    iget-object p2, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->pronunciationSelectedLiveResult:Landroidx/lifecycle/H;

    .line 22
    .line 23
    invoke-virtual {p2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    iget-object p1, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->pronunciationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    :cond_1
    const/4 p1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 p1, 0x0

    .line 48
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method

.method private static final translationOrPronunciationSelectedLiveResult$lambda$4$lambda$3(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->pronunciationSelectedLiveResult:Landroidx/lifecycle/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_1

    .line 20
    .line 21
    :cond_0
    iget-object p2, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationSelectedLiveResult:Landroidx/lifecycle/H;

    .line 22
    .line 23
    invoke-virtual {p2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    iget-object p1, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    :cond_1
    const/4 p1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 p1, 0x0

    .line 48
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method


# virtual methods
.method public final describeHighlightedLine(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "visualProps"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mHighlightedLineViewProps:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/player/viewmodel/a;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lcom/apple/android/music/player/viewmodel/a;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final getCurrentHighlightedLine()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->currentHighlightedLine:I

    .line 2
    .line 3
    return p0
.end method

.method public final getCurrentLyricsAdamId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mLyricsResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lkotlin/Pair;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_0
    const/4 p0, 0x0

    .line 39
    return-object p0
.end method

.method public final getCurrentLyricsId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mLyricsResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lkotlin/Pair;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getLyricsId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    const/4 p0, 0x0

    .line 31
    return-object p0
.end method

.method public final getCurrentSystemLyricsLanguage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->currentSystemLyricsLanguage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLiveHighlightedLineVisualProperties()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Landroid/os/Bundle;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mHighlightedLineViewProps:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLiveLyricsDeeplink()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$c;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mLyricsDeeplink:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLiveShareLyricsLifetime()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mShareLyricsLifetime:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLiveWordHighlightProperties()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mWordHighlightProps:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLyricLineIndex(I)Ljava/lang/Integer;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mTimeRangeToLyricIndexMap:Lcom/apple/android/music/utils/z0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v0, v0, Lcom/apple/android/music/utils/z0;->a:Ljava/util/TreeMap;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/TreeMap;->floorEntry(Ljava/lang/Object;)Ljava/util/Map$Entry;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eqz v2, :cond_2

    .line 17
    .line 18
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Lcom/apple/android/music/utils/z0$b;

    .line 23
    .line 24
    iget-object v3, v3, Lcom/apple/android/music/utils/z0$b;->a:Ljava/lang/Comparable;

    .line 25
    .line 26
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-gtz v1, :cond_0

    .line 31
    .line 32
    sget-object v0, Lcom/apple/android/music/utils/z0$a;->IN_RANGE:Lcom/apple/android/music/utils/z0$a;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {v0}, Ljava/util/TreeMap;->lastKey()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    sget-object v0, Lcom/apple/android/music/utils/z0$a;->OUT_OF_RANGE_MAX:Lcom/apple/android/music/utils/z0$a;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    sget-object v0, Lcom/apple/android/music/utils/z0$a;->HOLE:Lcom/apple/android/music/utils/z0$a;

    .line 53
    .line 54
    :goto_0
    if-nez v0, :cond_3

    .line 55
    .line 56
    :cond_2
    sget-object v0, Lcom/apple/android/music/utils/z0$a;->OUT_OF_RANGE_MIN:Lcom/apple/android/music/utils/z0$a;

    .line 57
    .line 58
    :cond_3
    sget-object v1, Lcom/apple/android/music/utils/z0$a;->IN_RANGE:Lcom/apple/android/music/utils/z0$a;

    .line 59
    .line 60
    if-ne v0, v1, :cond_4

    .line 61
    .line 62
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mTimeRangeToLyricIndexMap:Lcom/apple/android/music/utils/z0;

    .line 63
    .line 64
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/z0;->a(Ljava/lang/Comparable;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Ljava/lang/Integer;

    .line 73
    .line 74
    return-object p0

    .line 75
    :cond_4
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    const/4 p0, 0x0

    .line 79
    return-object p0
.end method

.method public final getLyricsResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lkotlin/Pair<",
            "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
            "Ljava/lang/Exception;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mLyricsResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPronunciationAvailableLiveResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->pronunciationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPronunciationSelectedLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->pronunciationSelectedLiveResult:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTranslationAvailableLiveResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTranslationOrPronunciationSelectedLiveResult()Landroidx/lifecycle/MediatorLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MediatorLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationOrPronunciationSelectedLiveResult:Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTranslationSelectedLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationSelectedLiveResult:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final loadLyrics(Lcom/apple/android/music/model/PlaybackItem;)V
    .locals 13

    .line 1
    const-string v0, "currentPlaybackItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->hasLyrics()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->hasCustomLyrics()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mLyricsResult:Landroidx/lifecycle/MutableLiveData;

    .line 23
    .line 24
    new-instance v0, Lkotlin/Pair;

    .line 25
    .line 26
    invoke-direct {v0, v1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p0, v1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->buildTimeRangeToLyricsMap(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 41
    .line 42
    .line 43
    move-result-wide v4

    .line 44
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getQueueId()J

    .line 45
    .line 46
    .line 47
    move-result-wide v7

    .line 48
    iget-object v0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->currentSystemLyricsLanguage:Ljava/lang/String;

    .line 49
    .line 50
    filled-new-array {v0}, [Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {}, Lcom/apple/android/music/playback/util/LocaleUtil;->getSystemLyricsScripts()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    const/4 v3, 0x0

    .line 63
    if-eqz v2, :cond_3

    .line 64
    .line 65
    check-cast v2, Ljava/lang/Iterable;

    .line 66
    .line 67
    new-instance v9, Ljava/util/ArrayList;

    .line 68
    .line 69
    const/16 v10, 0xa

    .line 70
    .line 71
    invoke-static {v2, v10}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    if-eqz v10, :cond_1

    .line 87
    .line 88
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    check-cast v10, Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v11

    .line 98
    new-instance v12, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v11, "-"

    .line 107
    .line 108
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v10

    .line 118
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_1
    new-array v0, v3, [Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, [Ljava/lang/String;

    .line 129
    .line 130
    if-nez v0, :cond_2

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_2
    :goto_1
    move-object v9, v0

    .line 134
    goto :goto_3

    .line 135
    :cond_3
    :goto_2
    new-array v0, v3, [Ljava/lang/String;

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :goto_3
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    new-instance v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;

    .line 143
    .line 144
    const/4 v11, 0x0

    .line 145
    move-object v3, p0

    .line 146
    move-object v10, p1

    .line 147
    invoke-direct/range {v2 .. v11}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$f;-><init>(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;J[Ljava/lang/String;J[Ljava/lang/String;Lcom/apple/android/music/model/PlaybackItem;Lkotlin/coroutines/Continuation;)V

    .line 148
    .line 149
    .line 150
    const/4 p0, 0x3

    .line 151
    invoke-static {v0, v1, v1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public final notifyShareLyricsLifetime(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;)V
    .locals 1

    .line 1
    const-string v0, "stage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mShareLyricsLifetime:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/player/viewmodel/a;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lcom/apple/android/music/player/viewmodel/a;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final notifyWordHighlight(IIIZ)V
    .locals 11

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mWordHighlightProps:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/player/viewmodel/a;

    .line 4
    .line 5
    new-instance v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 6
    .line 7
    const/4 v8, 0x0

    .line 8
    const/4 v9, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const/16 v10, 0x36c

    .line 12
    .line 13
    move v2, p1

    .line 14
    move v3, p2

    .line 15
    move v6, p3

    .line 16
    move v7, p4

    .line 17
    invoke-direct/range {v1 .. v10}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;-><init>(IILjava/lang/String;IIZLq8/K9;Lq8/I9;I)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/apple/android/music/player/viewmodel/a;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onCleared()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mLyricsResult:Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    new-instance v1, Lkotlin/Pair;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationOrPronunciationSelectedLiveResult:Landroidx/lifecycle/MediatorLiveData;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationSelectedLiveResult:Landroidx/lifecycle/H;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->pronunciationSelectedLiveResult:Landroidx/lifecycle/H;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->translationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->pronunciationAvailableLiveResult:Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final setCurrentHighlightedLine(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->currentHighlightedLine:I

    .line 2
    .line 3
    return-void
.end method

.method public final setCurrentSystemLyricsLanguage(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->currentSystemLyricsLanguage:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setLyricsDeeplink(Ljava/lang/String;IZ)V
    .locals 2

    .line 1
    const-string v0, "adamId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->mLyricsDeeplink:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/player/viewmodel/a;

    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$c;

    .line 11
    .line 12
    invoke-direct {v1, p1, p2, p3}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$c;-><init>(Ljava/lang/String;IZ)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1}, Lcom/apple/android/music/player/viewmodel/a;-><init>(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
