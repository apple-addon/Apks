.class public abstract Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;,
        Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0008\n\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\'\u0018\u0000 L2\u00020\u0001:\u0002MNB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\t\u0010\nJ\'\u0010\u000c\u001a\u0004\u0018\u00010\u00072\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0006H&\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0007H&\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0007H&\u00a2\u0006\u0004\u0008\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u0012\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\u0013H&\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0007H&\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u001b\u0010\u000fJ\r\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u001fH\u0086@\u00a2\u0006\u0004\u0008 \u0010!J\r\u0010\"\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\"\u0010\u0003J\u0015\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0007\u00a2\u0006\u0004\u0008$\u0010%J\u000f\u0010&\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008&\u0010\u001eJ\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020\'H\u0002\u00a2\u0006\u0004\u0008*\u0010+R\u0017\u0010-\u001a\u00020,8\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u0010.\u001a\u0004\u0008/\u00100R$\u00101\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00081\u00102\u001a\u0004\u00083\u0010\u000f\"\u0004\u00084\u0010%R$\u00105\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00085\u00102\u001a\u0004\u00086\u0010\u000f\"\u0004\u00087\u0010%R$\u00109\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<\"\u0004\u0008=\u0010>R$\u0010@\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008@\u0010A\u001a\u0004\u0008B\u0010C\"\u0004\u0008D\u0010ER\u001b\u0010K\u001a\u00020F8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008G\u0010H\u001a\u0004\u0008I\u0010J\u00a8\u0006O"
    }
    d2 = {
        "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;",
        "Landroidx/lifecycle/b0;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "bundle",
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
        "",
        "proceedWithSession",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "getUpsellHeader",
        "",
        "hasProfile",
        "()Z",
        "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;",
        "checkSocialProfile",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "createLiteProfile",
        "profileImageUrl",
        "updateProfileImage",
        "(Ljava/lang/String;)V",
        "checkForSelfIdentity",
        "Landroid/net/Uri;",
        "uri",
        "",
        "readImageBytes",
        "(Landroid/net/Uri;)[B",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "hasAcceptedTerms",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "getHasAcceptedTerms",
        "()Ljava/util/concurrent/atomic/AtomicBoolean;",
        "userName",
        "Ljava/lang/String;",
        "getUserName",
        "setUserName",
        "imageToken",
        "getImageToken",
        "setImageToken",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "socialProfile",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "getSocialProfile",
        "()Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "setSocialProfile",
        "(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V",
        "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;",
        "callbacks",
        "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;",
        "getCallbacks",
        "()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;",
        "setCallbacks",
        "(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;)V",
        "Lw9/a;",
        "mediaApi$delegate",
        "Lai/k;",
        "getMediaApi",
        "()Lw9/a;",
        "mediaApi",
        "Companion",
        "b",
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

.field public static final Companion:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$b;

.field private static final IMAGE_FILE_NAME:Ljava/lang/String; = "photo_upload.png"

.field private static final KEY_UPSELL_API_RESULT:Ljava/lang/String; = "COLLAB_UPSELL_API_RESULT"

.field private static final KEY_UPSELL_DISMISSED:Ljava/lang/String; = "COLLAB_UPSELL_DISMISSED"

.field private static final TAG:Ljava/lang/String; = "JoinSocialSessionModel"


# instance fields
.field private callbacks:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;

.field private final hasAcceptedTerms:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private imageToken:Ljava/lang/String;

.field private final mediaApi$delegate:Lai/k;

.field private socialProfile:Lcom/apple/android/music/mediaapi/models/SocialProfile;

.field private userName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->Companion:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->hasAcceptedTerms:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    new-instance v0, LUa/N;

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    invoke-direct {v0, v1}, LUa/N;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->mediaApi$delegate:Lai/k;

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic a()Lw9/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->mediaApi_delegate$lambda$0()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$getKEY_UPSELL_API_RESULT$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->KEY_UPSELL_API_RESULT:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getKEY_UPSELL_DISMISSED$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->KEY_UPSELL_DISMISSED:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getMediaApi(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;)Lw9/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getMediaApi()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$readImageBytes(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;Landroid/net/Uri;)[B
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->readImageBytes(Landroid/net/Uri;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getMediaApi()Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->mediaApi$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/a;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final mediaApi_delegate$lambda$0()Lw9/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final readImageBytes(Landroid/net/Uri;)[B
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lli/d;->i(Ljava/io/File;)[B

    .line 14
    .line 15
    .line 16
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    return-object p0

    .line 18
    :catch_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    :goto_0
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method


# virtual methods
.method public checkForSelfIdentity()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final checkSocialProfile(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$c;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$c;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$c;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$c;-><init>(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$c;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$c;->a:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->storeFrontLanguageOrDefault()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-direct {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getMediaApi()Lw9/a;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    sget-object v4, LQb/a;->a:LQb/a;

    .line 70
    .line 71
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    invoke-static {}, LQb/a;->j()Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    iput-object p0, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$c;->a:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 79
    .line 80
    iput v3, v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$c;->d:I

    .line 81
    .line 82
    invoke-interface {v2, p1, v4, v0}, Lw9/a;->M(Ljava/lang/String;ZLgi/c;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-ne p1, v1, :cond_3

    .line 87
    .line 88
    return-object v1

    .line 89
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 90
    .line 91
    const/4 v0, 0x0

    .line 92
    if-eqz p1, :cond_4

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-eqz p1, :cond_4

    .line 99
    .line 100
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_4
    move-object p1, v0

    .line 108
    :goto_2
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 109
    .line 110
    if-eqz v1, :cond_5

    .line 111
    .line 112
    check-cast p1, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_5
    move-object p1, v0

    .line 116
    :goto_3
    if-eqz p1, :cond_6

    .line 117
    .line 118
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    :cond_6
    iput-object v0, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->socialProfile:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 123
    .line 124
    if-eqz p1, :cond_7

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    if-eqz p0, :cond_7

    .line 131
    .line 132
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isOnboarded()Ljava/lang/Boolean;

    .line 133
    .line 134
    .line 135
    :cond_7
    if-eqz p1, :cond_8

    .line 136
    .line 137
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    if-eqz p0, :cond_8

    .line 142
    .line 143
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    :cond_8
    if-eqz p1, :cond_9

    .line 147
    .line 148
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    if-eqz p0, :cond_9

    .line 153
    .line 154
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isOnboarded()Ljava/lang/Boolean;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    if-eqz p0, :cond_9

    .line 159
    .line 160
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    goto :goto_4

    .line 165
    :cond_9
    const/4 p0, 0x0

    .line 166
    :goto_4
    invoke-static {p0}, Lja/T0;->m(Z)V

    .line 167
    .line 168
    .line 169
    return-object p1
.end method

.method public final createLiteProfile()V
    .locals 4

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$d;

    .line 4
    .line 5
    invoke-direct {v1, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 13
    .line 14
    sget-object v2, LXj/b;->b:LXj/b;

    .line 15
    .line 16
    invoke-virtual {v2, v1}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$e;-><init>(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x2

    .line 27
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final getCallbacks()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->callbacks:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHasAcceptedTerms()Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->hasAcceptedTerms:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getImageToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->imageToken:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract getLoaderDisplayText()Ljava/lang/String;
.end method

.method public final getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->socialProfile:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract getUpsellButtonLabel()Ljava/lang/String;
.end method

.method public abstract getUpsellHeader()Ljava/lang/String;
.end method

.method public abstract getUpsellMessage()Ljava/lang/String;
.end method

.method public abstract getUpsellTitle(Ljava/util/Map;)Ljava/lang/String;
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
.end method

.method public abstract getUpsellTopImage()I
.end method

.method public abstract getUpsellWarningMessage()Ljava/lang/String;
.end method

.method public final getUserName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->userName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hasProfile()Z
    .locals 4

    .line 1
    sget-object p0, Lja/T0;->p:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    sget-object p0, Lja/T0;->a:Lja/T0;

    .line 11
    .line 12
    monitor-enter p0

    .line 13
    :try_start_0
    sget-object v0, Lja/T0;->p:Ljava/lang/Boolean;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    monitor-exit p0

    .line 22
    return v0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    :try_start_1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 26
    .line 27
    sget-object v0, LXj/b;->b:LXj/b;

    .line 28
    .line 29
    new-instance v1, Lja/S0;

    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-direct {v1, v2, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    sput-object v0, Lja/T0;->p:Ljava/lang/Boolean;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    .line 48
    monitor-exit p0

    .line 49
    return v1

    .line 50
    :goto_0
    monitor-exit p0

    .line 51
    throw v0
.end method

.method public abstract parseArguments(Landroid/os/Bundle;)Ljava/util/Map;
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
.end method

.method public abstract proceedWithSession(Ljava/lang/String;Ljava/lang/String;)V
.end method

.method public final setCallbacks(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->callbacks:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;

    .line 2
    .line 3
    return-void
.end method

.method public final setImageToken(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->imageToken:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setSocialProfile(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->socialProfile:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 2
    .line 3
    return-void
.end method

.method public final setUserName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->userName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final updateProfileImage(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "profileImageUrl"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$f;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$f;-><init>(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 16
    .line 17
    sget-object v2, LXj/b;->b:LXj/b;

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v2, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-direct {v2, p1, p0, v3}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$g;-><init>(Ljava/lang/String;Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x2

    .line 30
    invoke-static {v1, v0, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    return-void
.end method
