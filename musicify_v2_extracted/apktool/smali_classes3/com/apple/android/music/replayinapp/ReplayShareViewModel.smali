.class public final Lcom/apple/android/music/replayinapp/ReplayShareViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/replayinapp/ReplayShareViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J[\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u0012\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J%\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"\u00a8\u0006%"
    }
    d2 = {
        "Lcom/apple/android/music/replayinapp/ReplayShareViewModel;",
        "Landroidx/lifecycle/b0;",
        "Lwa/A0;",
        "dataSource",
        "<init>",
        "(Lwa/A0;)V",
        "",
        "id",
        "Lcom/apple/android/music/replayinapp/a;",
        "assetKind",
        "",
        "year",
        "Lwa/b;",
        "colorTheme",
        "value",
        "Lkotlin/Function0;",
        "",
        "onError",
        "Lkotlin/Function1;",
        "Ljava/io/File;",
        "onFinished",
        "downloadShareAsset",
        "(Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILwa/b;Ljava/lang/String;Loi/a;Loi/l;)V",
        "assetFile",
        "sharePlatformId",
        "Landroid/app/Activity;",
        "activity",
        "shareAssetToPlatform",
        "(Ljava/io/File;Ljava/lang/String;Landroid/app/Activity;)V",
        "cancelDownloading",
        "()V",
        "Lwa/A0;",
        "LNj/r0;",
        "downloadAssetJob",
        "LNj/r0;",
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

.field public static final Companion:Lcom/apple/android/music/replayinapp/ReplayShareViewModel$a;

.field public static final FILE_NAME:Ljava/lang/String; = "replay_share_asset.png"

.field public static final SHARE_ASSET_HEIGHT:I = 0x780

.field public static final SHARE_ASSET_WIDTH:I = 0x438

.field private static final TAG:Ljava/lang/String; = "ReplayShareViewModel"


# instance fields
.field private final dataSource:Lwa/A0;

.field private downloadAssetJob:LNj/r0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->Companion:Lcom/apple/android/music/replayinapp/ReplayShareViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;-><init>(Lwa/A0;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lwa/A0;)V
    .locals 1

    const-string v0, "dataSource"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 6
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->dataSource:Lwa/A0;

    return-void
.end method

.method public constructor <init>(Lwa/A0;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 2
    new-instance p1, Lwa/A0;

    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 4
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;-><init>(Lwa/A0;)V

    return-void
.end method

.method public static final synthetic access$getDataSource$p(Lcom/apple/android/music/replayinapp/ReplayShareViewModel;)Lwa/A0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->dataSource:Lwa/A0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic downloadShareAsset$default(Lcom/apple/android/music/replayinapp/ReplayShareViewModel;Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILwa/b;Ljava/lang/String;Loi/a;Loi/l;ILjava/lang/Object;)V
    .locals 8

    .line 1
    and-int/lit8 v0, p8, 0x10

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p5, 0x0

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move-object v5, p5

    .line 12
    move-object v6, p6

    .line 13
    move-object v7, p7

    .line 14
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->downloadShareAsset(Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILwa/b;Ljava/lang/String;Loi/a;Loi/l;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final cancelDownloading()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->downloadAssetJob:LNj/r0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LNj/r0;->e0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->downloadAssetJob:LNj/r0;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-interface {p0, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final downloadShareAsset(Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILwa/b;Ljava/lang/String;Loi/a;Loi/l;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/replayinapp/a;",
            "I",
            "Lwa/b;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/io/File;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "assetKind"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "colorTheme"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "onError"

    .line 17
    .line 18
    move-object/from16 v8, p6

    .line 19
    .line 20
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "onFinished"

    .line 24
    .line 25
    move-object/from16 v9, p7

    .line 26
    .line 27
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;

    .line 35
    .line 36
    const/4 v10, 0x0

    .line 37
    move-object v7, p0

    .line 38
    move-object v2, p1

    .line 39
    move-object v3, p2

    .line 40
    move v4, p3

    .line 41
    move-object v5, p4

    .line 42
    move-object/from16 v6, p5

    .line 43
    .line 44
    invoke-direct/range {v1 .. v10}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel$b;-><init>(Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILwa/b;Ljava/lang/String;Lcom/apple/android/music/replayinapp/ReplayShareViewModel;Loi/a;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 45
    .line 46
    .line 47
    const/4 p1, 0x3

    .line 48
    const/4 p2, 0x0

    .line 49
    invoke-static {v0, p2, p2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->downloadAssetJob:LNj/r0;

    .line 54
    .line 55
    return-void
.end method

.method public final shareAssetToPlatform(Ljava/io/File;Ljava/lang/String;Landroid/app/Activity;)V
    .locals 0

    .line 1
    const-string p0, "assetFile"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "sharePlatformId"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "activity"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    sget-object p0, Lcom/apple/android/music/common/E0;->a:Lcom/apple/android/music/common/E0;

    .line 17
    .line 18
    invoke-static {p0, p2, p3, p1}, Lcom/apple/android/music/common/E0;->a(Lcom/apple/android/music/common/E0;Ljava/lang/String;Landroid/app/Activity;Ljava/io/File;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0, p1}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    :goto_0
    if-eqz p1, :cond_1

    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    invoke-virtual {p3, p0, p1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catch_0
    move-exception p0

    .line 42
    sget-object p1, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->TAG:Ljava/lang/String;

    .line 43
    .line 44
    const-string p2, "shareAssetToPlatform fails: "

    .line 45
    .line 46
    invoke-static {p1, p2, p0}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void
.end method
