.class public abstract Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/lifecycle/AndroidViewModel;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0002\u0008\t\u0008\'\u0018\u0000 (*\u0004\u0008\u0000\u0010\u00012\u00020\u0002:\u0001)B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000c\u001a\u00020\t2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0004\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00110\u0010H&\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00110\u0010H&\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001d\u0010\u000f\"\u0004\u0008\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'\u00a8\u0006*"
    }
    d2 = {
        "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;",
        "T",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Lcom/airbnb/epoxy/r;",
        "epoxyCtrl",
        "",
        "onSaveInstanceState",
        "(Lcom/airbnb/epoxy/r;)V",
        "onRestoreInstanceState",
        "",
        "canLoadContent",
        "()Z",
        "Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/common/T0;",
        "getLiveResult",
        "()Landroidx/lifecycle/H;",
        "load",
        "reload",
        "()V",
        "Landroid/os/Bundle;",
        "mEpoxyBundle$delegate",
        "Lai/k;",
        "getMEpoxyBundle",
        "()Landroid/os/Bundle;",
        "mEpoxyBundle",
        "isAddMusicMode",
        "Z",
        "setAddMusicMode",
        "(Z)V",
        "",
        "recommendationId",
        "Ljava/lang/String;",
        "getRecommendationId",
        "()Ljava/lang/String;",
        "setRecommendationId",
        "(Ljava/lang/String;)V",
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

.field public static final Companion:Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel$a;

.field private static final SOCIALPROFILE_ATTRIBUTES_QUERY_PARAMS:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final SONG_ATTRIBUTES_QUERY_PARAMS:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private isAddMusicMode:Z

.field private final mEpoxyBundle$delegate:Lai/k;

.field private recommendationId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->Companion:Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel$a;

    .line 7
    .line 8
    new-instance v0, Lkotlin/Pair;

    .line 9
    .line 10
    const-string v1, "relate[songs]"

    .line 11
    .line 12
    const-string v2, "artists"

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lkotlin/Pair;

    .line 18
    .line 19
    const-string v2, "include[songs]"

    .line 20
    .line 21
    const-string v3, "albums"

    .line 22
    .line 23
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-instance v2, Lkotlin/Pair;

    .line 27
    .line 28
    const-string v3, "extend[albums]"

    .line 29
    .line 30
    const-string v4, "editorialVideo"

    .line 31
    .line 32
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    filled-new-array {v0, v1, v2}, [Lkotlin/Pair;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->SONG_ATTRIBUTES_QUERY_PARAMS:Ljava/util/Map;

    .line 44
    .line 45
    const-string v0, "with"

    .line 46
    .line 47
    const-string v1, "lightProfiles"

    .line 48
    .line 49
    invoke-static {v0, v1}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->SOCIALPROFILE_ATTRIBUTES_QUERY_PARAMS:Ljava/util/Map;

    .line 54
    .line 55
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
    new-instance p1, LRb/l;

    .line 10
    .line 11
    const/4 v0, 0x7

    .line 12
    invoke-direct {p1, v0}, LRb/l;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->mEpoxyBundle$delegate:Lai/k;

    .line 20
    .line 21
    return-void
.end method

.method public static synthetic a()Landroid/os/Bundle;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->mEpoxyBundle_delegate$lambda$0()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$getSOCIALPROFILE_ATTRIBUTES_QUERY_PARAMS$cp()Ljava/util/Map;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->SOCIALPROFILE_ATTRIBUTES_QUERY_PARAMS:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getSONG_ATTRIBUTES_QUERY_PARAMS$cp()Ljava/util/Map;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->SONG_ATTRIBUTES_QUERY_PARAMS:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method private final getMEpoxyBundle()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->mEpoxyBundle$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/os/Bundle;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final mEpoxyBundle_delegate$lambda$0()Landroid/os/Bundle;
    .locals 1

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public final canLoadContent()Z
    .locals 2

    .line 1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getUseCellularData(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lgc/d;->g()Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_1

    .line 46
    .line 47
    :cond_0
    const/4 p0, 0x1

    .line 48
    return p0

    .line 49
    :cond_1
    const/4 p0, 0x0

    .line 50
    return p0
.end method

.method public abstract getLiveResult()Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "TT;>;>;"
        }
    .end annotation
.end method

.method public final getRecommendationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isAddMusicMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->isAddMusicMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public abstract load()Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "TT;>;>;"
        }
    .end annotation
.end method

.method public final onRestoreInstanceState(Lcom/airbnb/epoxy/r;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->getMEpoxyBundle()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "saved_state_view_holders"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->getMEpoxyBundle()Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->onRestoreInstanceState(Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Lcom/airbnb/epoxy/r;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->getMEpoxyBundle()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final reload()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->load()Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final setAddMusicMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->isAddMusicMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setRecommendationId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
