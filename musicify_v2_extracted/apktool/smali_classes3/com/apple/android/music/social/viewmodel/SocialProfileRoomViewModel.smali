.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;
.super Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0008\u0008\n\u0002\u0010\u0008\n\u0002\u0008\n\n\u0002\u0010!\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001d\u0010\u0011\u001a\u00020\u00102\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0006*\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0015H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00082\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 \u00a2\u0006\u0004\u0008!\u0010\"J\r\u0010#\u001a\u00020\u0008\u00a2\u0006\u0004\u0008#\u0010\u000cJ\r\u0010$\u001a\u00020\u0008\u00a2\u0006\u0004\u0008$\u0010\u000cJ\u0015\u0010%\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008%\u0010\nR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010&R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010&R\u0018\u0010\'\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010&R\u0016\u0010(\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010&R\u001a\u0010,\u001a\u0008\u0012\u0004\u0012\u00020\u00060+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u001a\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u000e0+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010-R\u001a\u0010/\u001a\u0008\u0012\u0004\u0012\u00020\u000e0+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u0010-R\u001a\u00102\u001a\u0008\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u001d\u00105\u001a\u0008\u0012\u0004\u0012\u000201048\u0006\u00a2\u0006\u000c\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108\u00a8\u0006;"
    }
    d2 = {
        "Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;",
        "Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;",
        "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;",
        "metricsPageRenderEvent",
        "<init>",
        "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V",
        "Ldb/g;",
        "person",
        "",
        "revertFollowState",
        "(Ldb/g;)V",
        "publish",
        "()V",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "newEntities",
        "",
        "addPeople",
        "(Ljava/util/List;)Z",
        "toRoomPerson",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ldb/g;",
        "",
        "url",
        "",
        "nextPageQueryParams",
        "(Ljava/lang/String;)Ljava/util/Map;",
        "moduleType",
        "relationshipKeyFor",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "profileId",
        "init",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "",
        "titleRes",
        "()I",
        "load",
        "loadMore",
        "toggleFollow",
        "Ljava/lang/String;",
        "relationshipKey",
        "isPeople",
        "Z",
        "nextPageUrl",
        "",
        "people",
        "Ljava/util/List;",
        "peopleEntities",
        "content",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/social/viewmodel/c;",
        "_uiState",
        "Landroidx/lifecycle/MutableLiveData;",
        "Landroidx/lifecycle/H;",
        "uiState",
        "Landroidx/lifecycle/H;",
        "getUiState",
        "()Landroidx/lifecycle/H;",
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

.field public static final ATTRIBUTE_FOLLOW_STATE:Ljava/lang/String; = "followState"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final Companion:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$a;

.field public static final MAX_PAGES_PER_LOAD_MORE:I = 0x5
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final QUERY_PARAM_EXTEND:Ljava/lang/String; = "extend"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final _uiState:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/social/viewmodel/c;",
            ">;"
        }
    .end annotation
.end field

.field private final content:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private isPeople:Z

.field private moduleType:Ljava/lang/String;

.field private nextPageUrl:Ljava/lang/String;

.field private final people:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ldb/g;",
            ">;"
        }
    .end annotation
.end field

.field private final peopleEntities:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private profileId:Ljava/lang/String;

.field private relationshipKey:Ljava/lang/String;

.field private final uiState:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/social/viewmodel/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->Companion:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 1

    .line 1
    const-string v0, "metricsPageRenderEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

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
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->people:Ljava/util/List;

    .line 15
    .line 16
    new-instance p1, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->peopleEntities:Ljava/util/List;

    .line 22
    .line 23
    new-instance p1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->content:Ljava/util/List;

    .line 29
    .line 30
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    sget-object v0, Lcom/apple/android/music/social/viewmodel/c$d;->a:Lcom/apple/android/music/social/viewmodel/c$d;

    .line 33
    .line 34
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->_uiState:Landroidx/lifecycle/MutableLiveData;

    .line 38
    .line 39
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->uiState:Landroidx/lifecycle/H;

    .line 40
    .line 41
    return-void
.end method

.method public static final synthetic access$addPeople(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Ljava/util/List;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->addPeople(Ljava/util/List;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$getContent$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->content:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getPeople$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->people:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getPeopleEntities$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->peopleEntities:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getProfileId$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->profileId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getRelationshipKey$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->relationshipKey:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_uiState$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->_uiState:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isPeople$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->isPeople:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$nextPageQueryParams(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Ljava/lang/String;)Ljava/util/Map;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->nextPageQueryParams(Ljava/lang/String;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$publish(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->publish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$revertFollowState(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Ldb/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->revertFollowState(Ldb/g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setNextPageUrl$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->nextPageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method private final addPeople(Ljava/util/List;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->people:Ljava/util/List;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/Iterable;

    .line 4
    .line 5
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ldb/g;

    .line 25
    .line 26
    iget-object v2, v2, Ldb/g;->a:Ljava/lang/String;

    .line 27
    .line 28
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    check-cast p1, Ljava/lang/Iterable;

    .line 33
    .line 34
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const/4 v0, 0x0

    .line 39
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_3

    .line 44
    .line 45
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 50
    .line 51
    invoke-direct {p0, v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->toRoomPerson(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ldb/g;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    if-nez v3, :cond_1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    iget-object v4, v3, Ldb/g;->a:Ljava/lang/String;

    .line 59
    .line 60
    invoke-interface {v1, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-nez v4, :cond_2

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->people:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->peopleEntities:Ljava/util/List;

    .line 73
    .line 74
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    const/4 v0, 0x1

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    return v0
.end method

.method public static synthetic b(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->toRoomPerson$lambda$4(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->toRoomPerson$lambda$6$lambda$5(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final nextPageQueryParams(Ljava/lang/String;)Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->isPeople:Z

    .line 2
    .line 3
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    const-string v1, "extend="

    .line 10
    .line 11
    invoke-static {p1, v1, p0}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    :goto_0
    return-object v0

    .line 18
    :cond_1
    const-string p0, "extend"

    .line 19
    .line 20
    const-string p1, "followState"

    .line 21
    .line 22
    invoke-static {p0, p1}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method private final publish()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->_uiState:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->isPeople:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->people:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    sget-object p0, Lcom/apple/android/music/social/viewmodel/c$b;->a:Lcom/apple/android/music/social/viewmodel/c$b;

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-boolean v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->isPeople:Z

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    new-instance v1, Lcom/apple/android/music/social/viewmodel/c$e;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->people:Ljava/util/List;

    .line 25
    .line 26
    check-cast v2, Ljava/lang/Iterable;

    .line 27
    .line 28
    invoke-static {v2}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->peopleEntities:Ljava/util/List;

    .line 33
    .line 34
    check-cast p0, Ljava/lang/Iterable;

    .line 35
    .line 36
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-direct {v1, v2, p0}, Lcom/apple/android/music/social/viewmodel/c$e;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    move-object p0, v1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->content:Ljava/util/List;

    .line 46
    .line 47
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    sget-object p0, Lcom/apple/android/music/social/viewmodel/c$b;->a:Lcom/apple/android/music/social/viewmodel/c$b;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    new-instance v1, Lcom/apple/android/music/social/viewmodel/c$a;

    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->content:Ljava/util/List;

    .line 59
    .line 60
    check-cast p0, Ljava/lang/Iterable;

    .line 61
    .line 62
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-direct {v1, p0}, Lcom/apple/android/music/social/viewmodel/c$a;-><init>(Ljava/util/List;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :goto_1
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method private final relationshipKeyFor(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    sparse-switch p0, :sswitch_data_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :sswitch_0
    const-string p0, "USER_PLAYLISTS"

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-string p0, "shared-playlists"

    .line 21
    .line 22
    return-object p0

    .line 23
    :sswitch_1
    const-string p0, "USER_ENGAGEMENT"

    .line 24
    .line 25
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const-string p0, "listening-to"

    .line 33
    .line 34
    return-object p0

    .line 35
    :sswitch_2
    const-string p0, "USER_FOLLOWERS"

    .line 36
    .line 37
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-nez p0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const-string p0, "followers"

    .line 45
    .line 46
    return-object p0

    .line 47
    :sswitch_3
    const-string p0, "USER_FOLLOWEES"

    .line 48
    .line 49
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-nez p0, :cond_3

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    const-string p0, "followees"

    .line 57
    .line 58
    return-object p0

    .line 59
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 60
    return-object p0

    .line 61
    :sswitch_data_0
    .sparse-switch
        -0x6dbe3112 -> :sswitch_3
        -0x6dbe2f7f -> :sswitch_2
        -0x2e8106cd -> :sswitch_1
        -0xa9b5ab3 -> :sswitch_0
    .end sparse-switch
.end method

.method private final revertFollowState(Ldb/g;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->people:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Ldb/g;

    .line 19
    .line 20
    iget-object v2, v2, Ldb/g;->a:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v3, p1, Ldb/g;->a:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v1, -0x1

    .line 35
    :goto_1
    if-ltz v1, :cond_2

    .line 36
    .line 37
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->people:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ldb/g;

    .line 44
    .line 45
    iget-object p1, p1, Ldb/g;->f:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 46
    .line 47
    invoke-static {v2, p1}, Ldb/g;->a(Ldb/g;Lcom/apple/android/music/model/SocialProfileStatus;)Ldb/g;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {v0, v1, p1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    invoke-direct {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->publish()V

    .line 55
    .line 56
    .line 57
    :cond_2
    return-void
.end method

.method private final toRoomPerson(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ldb/g;
    .locals 7

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const/4 p0, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    return-object p0

    .line 9
    :cond_0
    invoke-static {p1}, LP0/o;->l(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    new-instance v0, LO4/u;

    .line 16
    .line 17
    const/4 v2, 0x6

    .line 18
    invoke-direct {v0, v1, v2}, LO4/u;-><init>(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1, v0}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 22
    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getFollowState()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    :try_start_0
    invoke-static {v2}, Lcom/apple/android/music/model/SocialProfileStatus;->fromString(Ljava/lang/String;)Lcom/apple/android/music/model/SocialProfileStatus;

    .line 38
    .line 39
    .line 40
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    goto :goto_0

    .line 42
    :catch_0
    new-instance v3, Lcom/apple/android/music/library/fragments/N;

    .line 43
    .line 44
    const/4 v4, 0x1

    .line 45
    invoke-direct {v3, v2, v4, v1}, Lcom/apple/android/music/library/fragments/N;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p1, v3}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 49
    .line 50
    .line 51
    move-object v2, p0

    .line 52
    :goto_0
    move-object v6, v2

    .line 53
    :goto_1
    move-object v2, v0

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    move-object v6, p0

    .line 56
    goto :goto_1

    .line 57
    :goto_2
    new-instance v0, Ldb/g;

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    if-nez v3, :cond_3

    .line 64
    .line 65
    const-string v3, ""

    .line 66
    .line 67
    :cond_3
    if-eqz v2, :cond_4

    .line 68
    .line 69
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHandle()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    if-eqz v2, :cond_5

    .line 78
    .line 79
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPrivate()Ljava/lang/Boolean;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 84
    .line 85
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    :goto_3
    move v5, p1

    .line 90
    move-object v2, v3

    .line 91
    move-object v3, p0

    .line 92
    goto :goto_4

    .line 93
    :cond_5
    const/4 p1, 0x0

    .line 94
    goto :goto_3

    .line 95
    :goto_4
    invoke-direct/range {v0 .. v6}, Ldb/g;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/android/music/model/SocialProfileStatus;)V

    .line 96
    .line 97
    .line 98
    return-object v0
.end method

.method private static final toRoomPerson$lambda$4(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "Skipping social profile "

    .line 2
    .line 3
    const-string v1, " with no name or handle"

    .line 4
    .line 5
    invoke-static {v0, p0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static final toRoomPerson$lambda$6$lambda$5(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "Unrecognized followState \'"

    .line 2
    .line 3
    const-string v1, "\' for profile "

    .line 4
    .line 5
    invoke-static {v0, p0, v1, p1}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public final getUiState()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/social/viewmodel/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->uiState:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final init(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->moduleType:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->profileId:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->relationshipKeyFor(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->relationshipKey:Ljava/lang/String;

    .line 10
    .line 11
    const-string p2, "USER_FOLLOWERS"

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-nez p2, :cond_1

    .line 18
    .line 19
    const-string p2, "USER_FOLLOWEES"

    .line 20
    .line 21
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 31
    :goto_1
    iput-boolean p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->isPeople:Z

    .line 32
    .line 33
    return-void
.end method

.method public final load()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->_uiState:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/social/viewmodel/c$d;->a:Lcom/apple/android/music/social/viewmodel/c$d;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/apple/android/music/common/T0;

    .line 13
    .line 14
    sget-object v2, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-direct {v1, v2, v3, v3}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;

    .line 28
    .line 29
    invoke-direct {v1, p0, v3}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x3

    .line 33
    invoke-static {v0, v3, v3, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final loadMore()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->nextPageUrl:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->nextPageUrl:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    new-instance v3, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;

    .line 14
    .line 15
    invoke-direct {v3, v0, p0, v1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;-><init>(Ljava/lang/String;Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x3

    .line 19
    invoke-static {v2, v1, v1, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final titleRes()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->moduleType:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p0, :cond_3

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    sparse-switch v0, :sswitch_data_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :sswitch_0
    const-string v0, "USER_PLAYLISTS"

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const p0, 0x7f140aab

    .line 23
    .line 24
    .line 25
    return p0

    .line 26
    :sswitch_1
    const-string v0, "USER_ENGAGEMENT"

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-nez p0, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const p0, 0x7f140a9b

    .line 36
    .line 37
    .line 38
    return p0

    .line 39
    :sswitch_2
    const-string v0, "USER_FOLLOWERS"

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :sswitch_3
    const-string v0, "USER_FOLLOWEES"

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-nez p0, :cond_2

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    const p0, 0x7f140a97

    .line 55
    .line 56
    .line 57
    return p0

    .line 58
    :cond_3
    :goto_0
    const p0, 0x7f140a96

    .line 59
    .line 60
    .line 61
    return p0

    .line 62
    nop

    .line 63
    :sswitch_data_0
    .sparse-switch
        -0x6dbe3112 -> :sswitch_3
        -0x6dbe2f7f -> :sswitch_2
        -0x2e8106cd -> :sswitch_1
        -0xa9b5ab3 -> :sswitch_0
    .end sparse-switch
.end method

.method public final toggleFollow(Ldb/g;)V
    .locals 11

    .line 1
    const-string v0, "person"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->people:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    move v2, v1

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Ldb/g;

    .line 25
    .line 26
    iget-object v3, v3, Ldb/g;->a:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v4, p1, Ldb/g;->a:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v2, -0x1

    .line 41
    :goto_1
    if-gez v2, :cond_2

    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    sget-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    iget-object v4, p1, Ldb/g;->f:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 48
    .line 49
    if-ne v4, v0, :cond_3

    .line 50
    .line 51
    move v6, v3

    .line 52
    goto :goto_2

    .line 53
    :cond_3
    move v6, v1

    .line 54
    :goto_2
    sget-object v5, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 55
    .line 56
    if-eq v4, v5, :cond_5

    .line 57
    .line 58
    if-eqz v6, :cond_4

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_4
    move v8, v1

    .line 62
    goto :goto_4

    .line 63
    :cond_5
    :goto_3
    move v8, v3

    .line 64
    :goto_4
    if-eqz v8, :cond_6

    .line 65
    .line 66
    sget-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NOT_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 67
    .line 68
    goto :goto_5

    .line 69
    :cond_6
    iget-boolean v1, p1, Ldb/g;->e:Z

    .line 70
    .line 71
    if-eqz v1, :cond_7

    .line 72
    .line 73
    goto :goto_5

    .line 74
    :cond_7
    move-object v0, v5

    .line 75
    :goto_5
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->people:Ljava/util/List;

    .line 76
    .line 77
    invoke-static {p1, v0}, Ldb/g;->a(Ldb/g;Lcom/apple/android/music/model/SocialProfileStatus;)Ldb/g;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-interface {v1, v2, v0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    invoke-direct {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->publish()V

    .line 85
    .line 86
    .line 87
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    new-instance v5, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;

    .line 92
    .line 93
    const/4 v10, 0x0

    .line 94
    move-object v9, p0

    .line 95
    move-object v7, p1

    .line 96
    invoke-direct/range {v5 .. v10}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$d;-><init>(ZLdb/g;ZLcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 97
    .line 98
    .line 99
    const/4 p0, 0x3

    .line 100
    const/4 p1, 0x0

    .line 101
    invoke-static {v0, p1, p1, v5, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 102
    .line 103
    .line 104
    return-void
.end method
