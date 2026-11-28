.class public interface abstract Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u0008f\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H&J\u0008\u0010\u000c\u001a\u00020\tH&\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;",
        "",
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


# virtual methods
.method public abstract addProfile(Lcom/apple/android/music/storeapi/model/UserProfile;)V
.end method

.method public abstract clear()V
.end method

.method public abstract removeProfile(Lcom/apple/android/music/storeapi/model/UserProfile;)V
.end method

.method public abstract userProfile(J)Lcom/apple/android/music/storeapi/model/UserProfile;
.end method

.method public abstract userProfiles()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/UserProfile;",
            ">;"
        }
    .end annotation
.end method
