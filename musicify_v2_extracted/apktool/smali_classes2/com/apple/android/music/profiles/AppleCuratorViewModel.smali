.class public final Lcom/apple/android/music/profiles/AppleCuratorViewModel;
.super Lcom/apple/android/music/profiles/GenericProfileViewModel;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/android/music/profiles/AppleCuratorViewModel;",
        "Lcom/apple/android/music/profiles/GenericProfileViewModel;",
        "Lcom/apple/android/music/viewmodel/a;",
        "activityLevelAttributesReaderInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "<init>",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V",
        "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;",
        "requestProfileType",
        "",
        "getPageResponse",
        "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entity",
        "Lcom/apple/android/music/profiles/d0;",
        "createProfileHeaderData",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;",
        "",
        "getPlayActivityFeatureName",
        "()Ljava/lang/String;",
        "LNj/r0;",
        "curatorPageRequestJob",
        "LNj/r0;",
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
.field private curatorPageRequestJob:LNj/r0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
    .locals 1

    .line 1
    const-string v0, "activityLevelAttributesReaderInterface"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playerLevelAttributesReaderInterface"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "notifyActivityOfChanges"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/GenericProfileViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic g()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/profiles/AppleCuratorViewModel;->getPageResponse$lambda$0()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final getPageResponse$lambda$0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "AppleCuratorViewModel: Curator ID is null"

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public createProfileHeaderData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;
    .locals 8

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/profiles/AppleCuratorViewModel$a;

    .line 7
    .line 8
    const-string v6, "isHeroImageDark(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Z"

    .line 9
    .line 10
    const/4 v7, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    const-class v4, Lcom/apple/android/music/profiles/AppleCuratorViewModel;

    .line 13
    .line 14
    const-string v5, "isHeroImageDark"

    .line 15
    .line 16
    move-object v3, p0

    .line 17
    invoke-direct/range {v1 .. v7}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 18
    .line 19
    .line 20
    invoke-static {p1, v1}, Lcom/apple/android/music/profiles/a;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;)Lcom/apple/android/music/profiles/d0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public getPageResponse(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    const-string v1, "requestProfileType"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/x;

    .line 15
    .line 16
    invoke-direct {p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/x;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 20
    .line 21
    .line 22
    new-instance p1, Lcom/apple/android/music/profiles/W$a;

    .line 23
    .line 24
    invoke-direct {p1, v1}, Lcom/apple/android/music/profiles/W$a;-><init>(Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setUiState(Lcom/apple/android/music/profiles/W;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object v2, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel;->curatorPageRequestJob:LNj/r0;

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-interface {v2}, LNj/r0;->isActive()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const/4 v3, 0x1

    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    iget-object v2, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel;->curatorPageRequestJob:LNj/r0;

    .line 43
    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    invoke-interface {v2, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 54
    .line 55
    sget-object v3, LXj/b;->b:LXj/b;

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getGenericProfileErrorHandler()LNj/D;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v3, v4}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    new-instance v4, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;

    .line 66
    .line 67
    invoke-direct {v4, p1, p0, v1}, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;-><init>(Ljava/lang/String;Lcom/apple/android/music/profiles/AppleCuratorViewModel;Lkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v2, v3, v1, v4, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iput-object p1, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel;->curatorPageRequestJob:LNj/r0;

    .line 75
    .line 76
    return-void
.end method

.method public getPlayActivityFeatureName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "apple_curator"

    .line 2
    .line 3
    return-object p0
.end method
