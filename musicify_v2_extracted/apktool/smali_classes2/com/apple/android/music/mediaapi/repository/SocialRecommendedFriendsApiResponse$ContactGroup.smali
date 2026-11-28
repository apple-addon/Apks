.class public final Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;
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
    name = "ContactGroup"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup$$serializer;,
        Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000c\u0008\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B;\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u0002\u0010\u000cJ\'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R(\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\u0016\u0012\u0004\u0008\u0019\u0010\u0003\u001a\u0004\u0008\u0017\u0010\u0018R(\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\t\u0010\u0016\u0012\u0004\u0008\u001b\u0010\u0003\u001a\u0004\u0008\u001a\u0010\u0018\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "",
        "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;",
        "friends",
        "contacts",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/util/List;Ljava/util/List;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/util/List;",
        "getFriends",
        "()Ljava/util/List;",
        "getFriends$annotations",
        "getContacts",
        "getContacts$annotations",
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
.field private static final $childSerializers:[Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup$Companion;


# instance fields
.field private final contacts:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;",
            ">;"
        }
    .end annotation
.end field

.field private final friends:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->Companion:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/e;

    .line 10
    .line 11
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry$$serializer;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lfk/e;-><init>(Lbk/c;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lfk/e;

    .line 17
    .line 18
    invoke-direct {v2, v1}, Lfk/e;-><init>(Lbk/c;)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    new-array v1, v1, [Lbk/c;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    aput-object v0, v1, v3

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    aput-object v2, v1, v0

    .line 29
    .line 30
    sput-object v1, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->$childSerializers:[Lbk/c;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/util/List;Ljava/util/List;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p4, p1, 0x1

    const/4 v0, 0x0

    if-nez p4, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->friends:Ljava/util/List;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->friends:Ljava/util/List;

    :goto_0
    and-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->contacts:Ljava/util/List;

    return-void

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->contacts:Ljava/util/List;

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic getContacts$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getFriends$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->friends:Ljava/util/List;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    const/4 v1, 0x0

    .line 15
    aget-object v2, v0, v1

    .line 16
    .line 17
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->friends:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->contacts:Ljava/util/List;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    const/4 v1, 0x1

    .line 34
    aget-object v0, v0, v1

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->contacts:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    return-void
.end method


# virtual methods
.method public final getContacts()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->contacts:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFriends()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->friends:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
