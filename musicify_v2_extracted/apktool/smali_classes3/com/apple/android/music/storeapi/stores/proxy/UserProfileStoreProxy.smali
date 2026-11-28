.class public final Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0012\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0008\u0010\u0013\u001a\u00020\u0010H\u0016R\u001a\u0010\u0004\u001a\u00020\u0001X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006\"\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;",
        "Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;",
        "<init>",
        "()V",
        "userProfileStore",
        "getUserProfileStore",
        "()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;",
        "setUserProfileStore",
        "(Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;)V",
        "userProfiles",
        "",
        "Lcom/apple/android/music/storeapi/model/UserProfile;",
        "userProfile",
        "dsid",
        "",
        "addProfile",
        "",
        "profile",
        "removeProfile",
        "clear",
        "Companion",
        "StoreApi_musicRelease"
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
.field public static final Companion:Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field public userProfileStore:Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;->Companion:Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy$Companion;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;->TAG:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public addProfile(Lcom/apple/android/music/storeapi/model/UserProfile;)V
    .locals 1

    .line 1
    const-string v0, "profile"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;->getUserProfileStore()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->addProfile(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public clear()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;->getUserProfileStore()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->clear()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final getUserProfileStore()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;->userProfileStore:Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "userProfileStore"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public removeProfile(Lcom/apple/android/music/storeapi/model/UserProfile;)V
    .locals 1

    .line 1
    const-string v0, "profile"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;->getUserProfileStore()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->removeProfile(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setUserProfileStore(Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;->userProfileStore:Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 7
    .line 8
    return-void
.end method

.method public userProfile(J)Lcom/apple/android/music/storeapi/model/UserProfile;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;->getUserProfileStore()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->userProfile(J)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public userProfiles()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/UserProfile;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;->getUserProfileStore()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->userProfiles()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
