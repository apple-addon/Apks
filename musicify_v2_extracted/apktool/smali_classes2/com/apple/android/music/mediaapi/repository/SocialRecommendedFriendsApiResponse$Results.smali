.class public final Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Results"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results$$serializer;,
        Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000c\u0008\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B/\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\u0008\u0002\u0010\u000bJ\'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010\u0015\u0012\u0004\u0008\u0018\u0010\u0003\u001a\u0004\u0008\u0016\u0010\u0017R\"\u0010\u0008\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\u0015\u0012\u0004\u0008\u001a\u0010\u0003\u001a\u0004\u0008\u0019\u0010\u0017\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;",
        "friendsToFollow",
        "contactsToInvite",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;Lek/b;Ldk/e;)V",
        "write$Self",
        "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;",
        "getFriendsToFollow",
        "()Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;",
        "getFriendsToFollow$annotations",
        "getContactsToInvite",
        "getContactsToInvite$annotations",
        "Companion",
        "$serializer",
        "SV_MediaApi_release"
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results$Companion;


# instance fields
.field private final contactsToInvite:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;

.field private final friendsToFollow:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;->Companion:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p4, p1, 0x1

    const/4 v0, 0x0

    if-nez p4, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;->friendsToFollow:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;->friendsToFollow:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;

    :goto_0
    and-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;->contactsToInvite:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;

    return-void

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;->contactsToInvite:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;

    return-void
.end method

.method public static synthetic getContactsToInvite$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getFriendsToFollow$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;Lek/b;Ldk/e;)V
    .locals 3

    .line 1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;->friendsToFollow:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup$$serializer;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;->friendsToFollow:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;->contactsToInvite:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    :goto_1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup$$serializer;

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;->contactsToInvite:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_3
    return-void
.end method


# virtual methods
.method public final getContactsToInvite()Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;->contactsToInvite:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFriendsToFollow()Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;->friendsToFollow:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;

    .line 2
    .line 3
    return-object p0
.end method
