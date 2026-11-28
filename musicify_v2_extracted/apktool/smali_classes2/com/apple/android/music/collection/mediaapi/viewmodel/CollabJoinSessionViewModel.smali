.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;
.super Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0008\n\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\u0008\u001a\u00020\u0007\"\u0004\u0008\u0000\u0010\u0004*\u0008\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\'\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000c2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J%\u0010\u0012\u001a\u00020\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000cH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00072\u0008\u0010\u001c\u001a\u0004\u0018\u00010\r2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\rH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008 \u0010\u0015J\r\u0010!\u001a\u00020\u0007\u00a2\u0006\u0004\u0008!\u0010\u0003R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&\"\u0004\u0008\'\u0010(R\u0017\u0010)\u001a\u00020\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010\u0015R\u0018\u0010,\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010*R$\u0010-\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008-\u0010*\u001a\u0004\u0008.\u0010\u0015\"\u0004\u0008/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u001d\u00105\u001a\u0008\u0012\u0004\u0012\u0002040\u00058\u0006\u00a2\u0006\u000c\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108R\u001d\u0010:\u001a\u0008\u0012\u0004\u0012\u0002090\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008:\u00106\u001a\u0004\u0008;\u00108R\u001d\u0010<\u001a\u0008\u0012\u0004\u0012\u00020\"0\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008<\u00106\u001a\u0004\u0008=\u00108R\u001d\u0010?\u001a\u0008\u0012\u0004\u0012\u00020\"0>8\u0006\u00a2\u0006\u000c\n\u0004\u0008?\u0010@\u001a\u0004\u0008?\u0010AR$\u0010B\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008B\u0010*\u001a\u0004\u0008C\u0010\u0015\"\u0004\u0008D\u00100R$\u0010F\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008F\u0010G\u001a\u0004\u0008H\u0010I\"\u0004\u0008J\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008M\u0010N\u00a8\u0006O"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;",
        "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;",
        "<init>",
        "()V",
        "T",
        "Landroidx/lifecycle/H;",
        "value",
        "",
        "post",
        "(Landroidx/lifecycle/H;Ljava/lang/Object;)V",
        "Landroid/os/Bundle;",
        "arguments",
        "",
        "",
        "",
        "parseArguments",
        "(Landroid/os/Bundle;)Ljava/util/Map;",
        "dataInfo",
        "getUpsellTitle",
        "(Ljava/util/Map;)Ljava/lang/String;",
        "getUpsellMessage",
        "()Ljava/lang/String;",
        "getUpsellButtonLabel",
        "getUpsellWarningMessage",
        "getLoaderDisplayText",
        "",
        "getUpsellTopImage",
        "()I",
        "socialProfileName",
        "socialProfileId",
        "proceedWithSession",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "getUpsellHeader",
        "checkUsersAge",
        "",
        "approveCollabChecked",
        "Z",
        "getApproveCollabChecked",
        "()Z",
        "setApproveCollabChecked",
        "(Z)V",
        "TAG",
        "Ljava/lang/String;",
        "getTAG",
        "collabUrl",
        "title",
        "getTitle",
        "setTitle",
        "(Ljava/lang/String;)V",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;",
        "upsellType",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;",
        "Lr9/f;",
        "joinCollabLiveData",
        "Landroidx/lifecycle/H;",
        "getJoinCollabLiveData",
        "()Landroidx/lifecycle/H;",
        "Lr9/j;",
        "startCollabLiveData",
        "getStartCollabLiveData",
        "inProgressLiveData",
        "getInProgressLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "isUserUnder18",
        "Landroidx/lifecycle/MutableLiveData;",
        "()Landroidx/lifecycle/MutableLiveData;",
        "playlistId",
        "getPlaylistId",
        "setPlaylistId",
        "",
        "playlistPID",
        "Ljava/lang/Long;",
        "getPlaylistPID",
        "()Ljava/lang/Long;",
        "setPlaylistPID",
        "(Ljava/lang/Long;)V",
        "Lq9/l;",
        "collaborationApi",
        "Lq9/l;",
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

.field private approveCollabChecked:Z

.field private collabUrl:Ljava/lang/String;

.field private final collaborationApi:Lq9/l;

.field private final inProgressLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isUserUnder18:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final joinCollabLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lr9/f;",
            ">;"
        }
    .end annotation
.end field

.field private playlistId:Ljava/lang/String;

.field private playlistPID:Ljava/lang/Long;

.field private final startCollabLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lr9/j;",
            ">;"
        }
    .end annotation
.end field

.field private title:Ljava/lang/String;

.field private upsellType:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "CollabJoinSessionViewModel"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->joinCollabLiveData:Landroidx/lifecycle/H;

    .line 14
    .line 15
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 16
    .line 17
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->startCollabLiveData:Landroidx/lifecycle/H;

    .line 21
    .line 22
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 23
    .line 24
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->inProgressLiveData:Landroidx/lifecycle/H;

    .line 28
    .line 29
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 30
    .line 31
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-direct {v0, v1}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->isUserUnder18:Landroidx/lifecycle/MutableLiveData;

    .line 37
    .line 38
    new-instance v0, Lq9/l;

    .line 39
    .line 40
    invoke-direct {v0}, Lq9/l;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->collaborationApi:Lq9/l;

    .line 44
    .line 45
    return-void
.end method

.method public static final synthetic access$getCollabUrl$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->collabUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getCollaborationApi$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;)Lq9/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->collaborationApi:Lq9/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getUpsellType$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;)Lcom/apple/android/music/collection/mediaapi/viewmodel/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->upsellType:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$post(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final post(Landroidx/lifecycle/H;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/H<",
            "TT;>;TT;)V"
        }
    .end annotation

    .line 1
    instance-of p0, p1, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final checkUsersAge()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$b;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final getApproveCollabChecked()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->approveCollabChecked:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getInProgressLiveData()Landroidx/lifecycle/H;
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->inProgressLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getJoinCollabLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lr9/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->joinCollabLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLoaderDisplayText()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->upsellType:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, -0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$a;->a:[I

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    aget p0, v1, p0

    .line 20
    .line 21
    :goto_0
    const/4 v1, 0x1

    .line 22
    if-eq p0, v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    if-eq p0, v1, :cond_1

    .line 26
    .line 27
    const-string p0, ""

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_1
    const p0, 0x7f14034b

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string v0, "getString(...)"

    .line 38
    .line 39
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public final getPlaylistId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->playlistId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistPID()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->playlistPID:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStartCollabLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lr9/j;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->startCollabLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTAG()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUpsellButtonLabel()Ljava/lang/String;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->upsellType:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$a;->a:[I

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    aget v1, v2, v1

    .line 20
    .line 21
    :goto_0
    const/4 v2, 0x1

    .line 22
    const-string v3, "getString(...)"

    .line 23
    .line 24
    if-eq v1, v2, :cond_4

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    if-eq v1, v2, :cond_2

    .line 28
    .line 29
    const/4 p0, 0x3

    .line 30
    if-eq v1, p0, :cond_1

    .line 31
    .line 32
    const-string p0, " "

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_1
    const p0, 0x7f140329

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->hasProfile()Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_3

    .line 51
    .line 52
    const p0, 0x7f140310

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_3
    const p0, 0x7f140334

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    return-object p0

    .line 74
    :cond_4
    const p0, 0x7f14032e

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return-object p0
.end method

.method public getUpsellHeader()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    const p0, 0x7f140338

    .line 4
    .line 5
    .line 6
    const-string v0, "getString(...)"

    .line 7
    .line 8
    invoke-static {p0, v0}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public getUpsellMessage()Ljava/lang/String;
    .locals 8

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->userProfile(J)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->hasProfile()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getHasAcceptedTerms()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    move v1, v2

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v1, 0x0

    .line 45
    :goto_0
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 46
    .line 47
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->upsellType:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 52
    .line 53
    if-nez v4, :cond_1

    .line 54
    .line 55
    const/4 v4, -0x1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    sget-object v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$a;->a:[I

    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    aget v4, v5, v4

    .line 64
    .line 65
    :goto_1
    const-string v5, " (@%s)"

    .line 66
    .line 67
    const-string v6, ""

    .line 68
    .line 69
    if-eq v4, v2, :cond_8

    .line 70
    .line 71
    const/4 v7, 0x2

    .line 72
    if-eq v4, v7, :cond_4

    .line 73
    .line 74
    const/4 v0, 0x3

    .line 75
    if-eq v4, v0, :cond_2

    .line 76
    .line 77
    const-string p0, " "

    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->upsellType:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 81
    .line 82
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/f;->INVITATION_UPSELL:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 83
    .line 84
    if-ne p0, v0, :cond_3

    .line 85
    .line 86
    if-eqz v1, :cond_3

    .line 87
    .line 88
    const p0, 0x7f14032b

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    return-object p0

    .line 99
    :cond_3
    const p0, 0x7f14032d

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    return-object p0

    .line 110
    :cond_4
    if-eqz v1, :cond_7

    .line 111
    .line 112
    if-eqz v0, :cond_7

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getName()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getHandle()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    if-eqz v1, :cond_6

    .line 123
    .line 124
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-nez v1, :cond_5

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_5
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getHandle()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-static {v5, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    :cond_6
    :goto_2
    filled-new-array {p0, v6}, [Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    const v0, 0x7f140311

    .line 152
    .line 153
    .line 154
    invoke-virtual {v3, v0, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    return-object p0

    .line 162
    :cond_7
    const p0, 0x7f140335

    .line 163
    .line 164
    .line 165
    invoke-virtual {v3, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    return-object p0

    .line 173
    :cond_8
    if-eqz v1, :cond_b

    .line 174
    .line 175
    if-eqz v0, :cond_b

    .line 176
    .line 177
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getName()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getHandle()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    if-eqz v1, :cond_a

    .line 186
    .line 187
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-nez v1, :cond_9

    .line 192
    .line 193
    goto :goto_3

    .line 194
    :cond_9
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getHandle()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-static {v5, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v6

    .line 210
    :cond_a
    :goto_3
    filled-new-array {p0, v6}, [Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    const v0, 0x7f14032f

    .line 215
    .line 216
    .line 217
    invoke-virtual {v3, v0, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    return-object p0

    .line 225
    :cond_b
    const p0, 0x7f140339

    .line 226
    .line 227
    .line 228
    invoke-virtual {v3, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    return-object p0
.end method

.method public getUpsellTitle(Ljava/util/Map;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->upsellType:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$a;->a:[I

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    aget v0, v1, v0

    .line 20
    .line 21
    :goto_0
    const/4 v1, 0x1

    .line 22
    if-eq v0, v1, :cond_4

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    if-eq v0, v1, :cond_2

    .line 26
    .line 27
    const/4 p0, 0x3

    .line 28
    if-eq v0, p0, :cond_1

    .line 29
    .line 30
    const-string p0, " "

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_1
    const p0, 0x7f14032c

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const-string p1, "getString(...)"

    .line 41
    .line 42
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->hasProfile()Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_3

    .line 51
    .line 52
    const p0, 0x7f140312

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_3
    const p0, 0x7f140336

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    return-object p0

    .line 74
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->hasProfile()Z

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    if-eqz p0, :cond_5

    .line 79
    .line 80
    const p0, 0x7f140330

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_5
    const p0, 0x7f14033b

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    return-object p0
.end method

.method public getUpsellTopImage()I
    .locals 0

    .line 1
    const p0, 0x7f0807ab

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public getUpsellWarningMessage()Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->upsellType:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$a;->a:[I

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    aget v1, v2, v1

    .line 20
    .line 21
    :goto_0
    const/4 v2, 0x1

    .line 22
    if-eq v1, v2, :cond_3

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    if-eq v1, v2, :cond_3

    .line 26
    .line 27
    const/4 v2, 0x3

    .line 28
    if-eq v1, v2, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->approveCollabChecked:Z

    .line 32
    .line 33
    if-eqz p0, :cond_2

    .line 34
    .line 35
    const p0, 0x7f1401e5

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_2
    const p0, 0x7f1401e6

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->hasProfile()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_4

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getHasAcceptedTerms()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-eqz p0, :cond_4

    .line 66
    .line 67
    :goto_1
    const/4 p0, 0x0

    .line 68
    return-object p0

    .line 69
    :cond_4
    const p0, 0x7f14033a

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0
.end method

.method public final isUserUnder18()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->isUserUnder18:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public parseArguments(Landroid/os/Bundle;)Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Bundle;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/utils/i;->j()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->setUserName(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const-string v1, "collab_url"

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v1, v0

    .line 19
    :goto_0
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->collabUrl:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const-string v1, "titleOfPage"

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v1, v0

    .line 31
    :goto_1
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->title:Ljava/lang/String;

    .line 32
    .line 33
    const-string v1, "collab_upsell_type"

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    move-object v2, v0

    .line 43
    :goto_2
    if-eqz v2, :cond_3

    .line 44
    .line 45
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/f;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->upsellType:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 57
    .line 58
    :cond_3
    if-eqz p1, :cond_4

    .line 59
    .line 60
    const-string v1, "adamId"

    .line 61
    .line 62
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    goto :goto_3

    .line 67
    :cond_4
    move-object v1, v0

    .line 68
    :goto_3
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->playlistId:Ljava/lang/String;

    .line 69
    .line 70
    if-eqz p1, :cond_5

    .line 71
    .line 72
    const-string v1, "medialibrary_pid"

    .line 73
    .line 74
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 75
    .line 76
    .line 77
    move-result-wide v1

    .line 78
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    goto :goto_4

    .line 83
    :cond_5
    move-object p1, v0

    .line 84
    :goto_4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->playlistPID:Ljava/lang/Long;

    .line 85
    .line 86
    return-object v0
.end method

.method public proceedWithSession(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->upsellType:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x3

    .line 17
    invoke-static {p1, v0, v0, p2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final setApproveCollabChecked(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->approveCollabChecked:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->playlistId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistPID(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->playlistPID:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public final setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
