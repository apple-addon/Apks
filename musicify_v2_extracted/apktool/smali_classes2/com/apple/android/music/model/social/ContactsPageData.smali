.class public Lcom/apple/android/music/model/social/ContactsPageData;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private contactsToFollow:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialProfile;",
            ">;"
        }
    .end annotation
.end field

.field private contactsToInvite:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialProfile;",
            ">;"
        }
    .end annotation
.end field

.field private socialNetworks:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialNetwork;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialProfile;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialProfile;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/model/social/ContactsPageData;->contactsToFollow:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/model/social/ContactsPageData;->contactsToInvite:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getContactsToFollow()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialProfile;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/ContactsPageData;->contactsToFollow:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContactsToInvite()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialProfile;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/ContactsPageData;->contactsToInvite:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSocialNetworks()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialNetwork;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/social/ContactsPageData;->socialNetworks:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public setContactsToFollow(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialProfile;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/social/ContactsPageData;->contactsToFollow:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setContactsToInvite(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialProfile;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/social/ContactsPageData;->contactsToInvite:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setSocialNetworks(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialNetwork;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/social/ContactsPageData;->socialNetworks:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method
