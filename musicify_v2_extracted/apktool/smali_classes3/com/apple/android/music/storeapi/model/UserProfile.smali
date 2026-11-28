.class public final Lcom/apple/android/music/storeapi/model/UserProfile;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/UserProfile$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0011\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u0008\n\u0002\u0008\u0012\u0018\u0000 D2\u00020\u0001:\u0001DB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\"\u0004\u0008\u0008\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fR\"\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\u0008\u0011\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0017\u0010\r\"\u0004\u0008\u0018\u0010\u000fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001a\u0010\r\"\u0004\u0008\u001b\u0010\u000fR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001e\u0010\u001f\"\u0004\u0008 \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'R\u001c\u0010(\u001a\u0004\u0018\u00010#X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008)\u0010%\"\u0004\u0008*\u0010\'R\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008+\u0010\u0007\"\u0004\u0008,\u0010\tR\u001a\u0010-\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008-\u0010\u0007\"\u0004\u0008.\u0010\tR\u001a\u0010/\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u00080\u0010\r\"\u0004\u00081\u0010\u000fR\u001a\u00102\u001a\u000203X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u00084\u00105\"\u0004\u00086\u00107R$\u00109\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u00089\u0010\u0007\"\u0004\u0008:\u0010\tR$\u0010;\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008;\u0010\u0007\"\u0004\u0008<\u0010\tR$\u0010=\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008=\u0010\u0007\"\u0004\u0008>\u0010\tR\u001a\u0010?\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008?\u0010\u0007\"\u0004\u0008@\u0010\tR\u001a\u0010A\u001a\u00020\u001dX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008B\u0010\u001f\"\u0004\u0008C\u0010!\u00a8\u0006E"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/UserProfile;",
        "",
        "<init>",
        "()V",
        "autoFollowEnabled",
        "",
        "getAutoFollowEnabled",
        "()Z",
        "setAutoFollowEnabled",
        "(Z)V",
        "entityType",
        "",
        "getEntityType",
        "()Ljava/lang/String;",
        "setEntityType",
        "(Ljava/lang/String;)V",
        "followable",
        "getFollowable",
        "()Ljava/lang/Boolean;",
        "setFollowable",
        "(Ljava/lang/Boolean;)V",
        "Ljava/lang/Boolean;",
        "handle",
        "getHandle",
        "setHandle",
        "name",
        "getName",
        "setName",
        "profileDSID",
        "",
        "getProfileDSID",
        "()J",
        "setProfileDSID",
        "(J)V",
        "profileImage",
        "Lcom/apple/android/music/storeapi/model/UserProfileImage;",
        "getProfileImage",
        "()Lcom/apple/android/music/storeapi/model/UserProfileImage;",
        "setProfileImage",
        "(Lcom/apple/android/music/storeapi/model/UserProfileImage;)V",
        "backgroundImage",
        "getBackgroundImage",
        "setBackgroundImage",
        "isVerified",
        "setVerified",
        "isOnBoarded",
        "setOnBoarded",
        "socialProfileId",
        "getSocialProfileId",
        "setSocialProfileId",
        "modifiedFlags",
        "",
        "getModifiedFlags",
        "()I",
        "setModifiedFlags",
        "(I)V",
        "value",
        "isPrivate",
        "setPrivate",
        "isDiscoverableByContact",
        "setDiscoverableByContact",
        "isContactsCheckAllowed",
        "setContactsCheckAllowed",
        "isOnboardingBlocked",
        "setOnboardingBlocked",
        "discoverabilityConsentVersion",
        "getDiscoverabilityConsentVersion",
        "setDiscoverabilityConsentVersion",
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
.field public static final Companion:Lcom/apple/android/music/storeapi/model/UserProfile$Companion;

.field private static final TAG:Ljava/lang/String;

.field public static final isContactsCheckAllowedFlag:I = 0x3

.field public static final isDiscoverableByContactFlag:I = 0x2

.field public static final isPrivateFlag:I = 0x1


# instance fields
.field private autoFollowEnabled:Z

.field private backgroundImage:Lcom/apple/android/music/storeapi/model/UserProfileImage;

.field private discoverabilityConsentVersion:J

.field private entityType:Ljava/lang/String;

.field private followable:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isFollowable"
    .end annotation
.end field

.field private handle:Ljava/lang/String;

.field private isContactsCheckAllowed:Z

.field private isDiscoverableByContact:Z

.field private isOnBoarded:Z

.field private isOnboardingBlocked:Z

.field private isPrivate:Z

.field private isVerified:Z

.field private modifiedFlags:I

.field private name:Ljava/lang/String;

.field private profileDSID:J
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        alternate = {
            "profileDSID"
        }
        value = "entityId"
    .end annotation
.end field

.field private profileImage:Lcom/apple/android/music/storeapi/model/UserProfileImage;

.field private socialProfileId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/UserProfile$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/UserProfile$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/UserProfile;->Companion:Lcom/apple/android/music/storeapi/model/UserProfile$Companion;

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
    sput-object v0, Lcom/apple/android/music/storeapi/model/UserProfile;->TAG:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->followable:Ljava/lang/Boolean;

    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->socialProfileId:Ljava/lang/String;

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    iput-wide v0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->discoverabilityConsentVersion:J

    .line 15
    .line 16
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/model/UserProfile;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final getAutoFollowEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->autoFollowEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getBackgroundImage()Lcom/apple/android/music/storeapi/model/UserProfileImage;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->backgroundImage:Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDiscoverabilityConsentVersion()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->discoverabilityConsentVersion:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getEntityType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->entityType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFollowable()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->followable:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHandle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->handle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getModifiedFlags()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->modifiedFlags:I

    .line 2
    .line 3
    return p0
.end method

.method public final getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getProfileDSID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->profileDSID:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getProfileImage()Lcom/apple/android/music/storeapi/model/UserProfileImage;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->profileImage:Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSocialProfileId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->socialProfileId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isContactsCheckAllowed()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->isContactsCheckAllowed:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isDiscoverableByContact()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->isDiscoverableByContact:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isOnBoarded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->isOnBoarded:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isOnboardingBlocked()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->isOnboardingBlocked:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isPrivate()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->isPrivate:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isVerified()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->isVerified:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setAutoFollowEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->autoFollowEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setBackgroundImage(Lcom/apple/android/music/storeapi/model/UserProfileImage;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->backgroundImage:Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 2
    .line 3
    return-void
.end method

.method public final setContactsCheckAllowed(Z)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->modifiedFlags:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->modifiedFlags:I

    .line 6
    .line 7
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->isContactsCheckAllowed:Z

    .line 8
    .line 9
    return-void
.end method

.method public final setDiscoverabilityConsentVersion(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->discoverabilityConsentVersion:J

    .line 2
    .line 3
    return-void
.end method

.method public final setDiscoverableByContact(Z)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->modifiedFlags:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->modifiedFlags:I

    .line 6
    .line 7
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->isDiscoverableByContact:Z

    .line 8
    .line 9
    return-void
.end method

.method public final setEntityType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->entityType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setFollowable(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->followable:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public final setHandle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->handle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setModifiedFlags(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->modifiedFlags:I

    .line 2
    .line 3
    return-void
.end method

.method public final setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setOnBoarded(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->isOnBoarded:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setOnboardingBlocked(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->isOnboardingBlocked:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setPrivate(Z)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->modifiedFlags:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->modifiedFlags:I

    .line 6
    .line 7
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->isPrivate:Z

    .line 8
    .line 9
    return-void
.end method

.method public final setProfileDSID(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->profileDSID:J

    .line 2
    .line 3
    return-void
.end method

.method public final setProfileImage(Lcom/apple/android/music/storeapi/model/UserProfileImage;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->profileImage:Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 2
    .line 3
    return-void
.end method

.method public final setSocialProfileId(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->socialProfileId:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setVerified(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/UserProfile;->isVerified:Z

    .line 2
    .line 3
    return-void
.end method
