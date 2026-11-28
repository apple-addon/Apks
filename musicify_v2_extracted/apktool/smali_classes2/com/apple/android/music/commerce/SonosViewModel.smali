.class public final Lcom/apple/android/music/commerce/SonosViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u001e\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0015\u0010\u0012J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\n \u001b*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008 \u0010\u001dR\u0014\u0010!\u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u001dR\u0014\u0010\"\u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\"\u0010\u001dR\u0014\u0010#\u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008#\u0010\u001dR\u0014\u0010$\u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008$\u0010\u001dR\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008%\u0010\u001dR\u0014\u0010&\u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008&\u0010\u001dR\u0014\u0010\'\u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\'\u0010\u001dR\u0014\u0010(\u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008(\u0010\u001dR\u0014\u0010)\u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008)\u0010\u001dR\u0014\u0010*\u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008*\u0010\u001dR\u0018\u0010+\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R$\u0010-\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008-\u0010\u001d\u001a\u0004\u0008.\u0010/\"\u0004\u00080\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u0010\u001dR\u0018\u00103\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u0010\u001dR\u0018\u00104\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u0010\u001dR\u0018\u00105\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u0010\u001d\u00a8\u00066"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/SonosViewModel;",
        "Landroidx/lifecycle/b0;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "bundle",
        "",
        "parseArguments",
        "(Landroid/os/Bundle;)V",
        "",
        "isSuccess",
        "",
        "url",
        "Landroid/content/Intent;",
        "getSonosResponseIntent",
        "(ZLjava/lang/String;)Landroid/content/Intent;",
        "errorMessage",
        "getErrorIntent",
        "(Ljava/lang/String;)Landroid/content/Intent;",
        "Landroid/net/Uri;",
        "uri",
        "getSuccessIntent",
        "(Landroid/net/Uri;)Landroid/content/Intent;",
        "token",
        "Lcom/apple/android/music/commerce/model/TpTokenResponse;",
        "getTpToken",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "PARAM_CALLBACK_ACTION",
        "PARAM_CALLBACK_URL",
        "PARAM_ENCRYPTED_HOUSEHOLD_ID",
        "PARAM_AUTH_TOKEN",
        "PARAM_URL_DECRYPT",
        "PARAM_STATE",
        "PARAM_HOUSEHOLD_ID",
        "EXTRA_CALLBACK_PATH",
        "EXTRA_AUTHTOKEN",
        "EXTRA_DECRYPT",
        "EXTRA_KEY",
        "EXTRA_NICKNAME",
        "EXTRA_ERROR_MESSAGE",
        "intent",
        "Landroid/content/Intent;",
        "callbackURL",
        "getCallbackURL",
        "()Ljava/lang/String;",
        "setCallbackURL",
        "(Ljava/lang/String;)V",
        "householdId",
        "encryptedHouseholdId",
        "state",
        "appUrlDecrypt",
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
.field private final EXTRA_AUTHTOKEN:Ljava/lang/String;

.field private final EXTRA_CALLBACK_PATH:Ljava/lang/String;

.field private final EXTRA_DECRYPT:Ljava/lang/String;

.field private final EXTRA_ERROR_MESSAGE:Ljava/lang/String;

.field private final EXTRA_KEY:Ljava/lang/String;

.field private final EXTRA_NICKNAME:Ljava/lang/String;

.field private final PARAM_AUTH_TOKEN:Ljava/lang/String;

.field private final PARAM_CALLBACK_ACTION:Ljava/lang/String;

.field private final PARAM_CALLBACK_URL:Ljava/lang/String;

.field private final PARAM_ENCRYPTED_HOUSEHOLD_ID:Ljava/lang/String;

.field private final PARAM_HOUSEHOLD_ID:Ljava/lang/String;

.field private final PARAM_STATE:Ljava/lang/String;

.field private final PARAM_URL_DECRYPT:Ljava/lang/String;

.field private final TAG:Ljava/lang/String;

.field private appUrlDecrypt:Ljava/lang/String;

.field private callbackURL:Ljava/lang/String;

.field private encryptedHouseholdId:Ljava/lang/String;

.field private householdId:Ljava/lang/String;

.field private intent:Landroid/content/Intent;

.field private state:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "SonosViewModel"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "action"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_CALLBACK_ACTION:Ljava/lang/String;

    .line 11
    .line 12
    const-string v0, "callbackUrl"

    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_CALLBACK_URL:Ljava/lang/String;

    .line 15
    .line 16
    const-string v0, "encryptedHouseholdId"

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_ENCRYPTED_HOUSEHOLD_ID:Ljava/lang/String;

    .line 19
    .line 20
    const-string v0, "authToken"

    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_AUTH_TOKEN:Ljava/lang/String;

    .line 23
    .line 24
    const-string v0, "appUrlDecrypt"

    .line 25
    .line 26
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_URL_DECRYPT:Ljava/lang/String;

    .line 27
    .line 28
    const-string v0, "state"

    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_STATE:Ljava/lang/String;

    .line 31
    .line 32
    const-string v0, "householdId"

    .line 33
    .line 34
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_HOUSEHOLD_ID:Ljava/lang/String;

    .line 35
    .line 36
    const-string v0, "com.sonos.MusicServicesWizard.extras.callbackPath"

    .line 37
    .line 38
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_CALLBACK_PATH:Ljava/lang/String;

    .line 39
    .line 40
    const-string v0, "com.sonos.MusicServicesWizard.extras.authToken"

    .line 41
    .line 42
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_AUTHTOKEN:Ljava/lang/String;

    .line 43
    .line 44
    const-string v0, "com.sonos.MusicServicesWizard.extras.appUrlDecrypt"

    .line 45
    .line 46
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_DECRYPT:Ljava/lang/String;

    .line 47
    .line 48
    const-string v0, "com.sonos.MusicServicesWizard.extras.key"

    .line 49
    .line 50
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_KEY:Ljava/lang/String;

    .line 51
    .line 52
    const-string v0, "com.sonos.MusicServicesWizard.extras.nickname"

    .line 53
    .line 54
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_NICKNAME:Ljava/lang/String;

    .line 55
    .line 56
    const-string v0, "com.sonos.MusicServicesWizard.extras.errorMessage"

    .line 57
    .line 58
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_ERROR_MESSAGE:Ljava/lang/String;

    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public final getCallbackURL()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->callbackURL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getErrorIntent(Ljava/lang/String;)Landroid/content/Intent;
    .locals 3

    .line 1
    const-string v0, "errorMessage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/content/Intent;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_CALLBACK_PATH:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/apple/android/music/commerce/SonosViewModel;->callbackURL:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_ERROR_MESSAGE:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_AUTHTOKEN:Ljava/lang/String;

    .line 24
    .line 25
    const-string p1, ""

    .line 26
    .line 27
    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public final getSonosResponseIntent(ZLjava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "url"

    .line 4
    .line 5
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :try_start_0
    invoke-virtual {p1}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_AUTH_TOKEN:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    iget-object p2, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_STATE:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-static {p2}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    iput-object p2, p0, Lcom/apple/android/music/commerce/SonosViewModel;->state:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/SonosViewModel;->getSuccessIntent(Landroid/net/Uri;)Landroid/content/Intent;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/SonosViewModel;->getErrorIntent(Ljava/lang/String;)Landroid/content/Intent;

    .line 47
    .line 48
    .line 49
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    return-object p0

    .line 51
    :catch_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/SonosViewModel;->getErrorIntent(Ljava/lang/String;)Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :cond_1
    const-string p1, "Sonos Error - error message was null"

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/SonosViewModel;->getErrorIntent(Ljava/lang/String;)Landroid/content/Intent;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method

.method public final getSuccessIntent(Landroid/net/Uri;)Landroid/content/Intent;
    .locals 3

    const-string v0, "uri"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/commerce/SonosViewModel;->callbackURL:Ljava/lang/String;

    .line 3
    iget-object v2, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_CALLBACK_PATH:Ljava/lang/String;

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 4
    iget-object v1, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_AUTH_TOKEN:Ljava/lang/String;

    invoke-virtual {p1, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "UTF-8"

    invoke-static {v1, v2}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 5
    iget-object v2, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_AUTHTOKEN:Ljava/lang/String;

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 6
    iget-object v1, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_URL_DECRYPT:Ljava/lang/String;

    invoke-virtual {p1, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_DECRYPT:Ljava/lang/String;

    if-nez p1, :cond_0

    const-string p1, "1"

    :cond_0
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_NICKNAME:Ljava/lang/String;

    invoke-static {}, LD1/v;->e()Llb/b;

    move-result-object p1

    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    move-result-object p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {p1, v2, v1, v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$DefaultImpls;->userName$default(Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    return-object v0
.end method

.method public final getSuccessIntent(Ljava/lang/String;)Landroid/content/Intent;
    .locals 3

    const-string v0, "token"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->intent:Landroid/content/Intent;

    if-nez v0, :cond_0

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_CALLBACK_PATH:Ljava/lang/String;

    iget-object v2, p0, Lcom/apple/android/music/commerce/SonosViewModel;->callbackURL:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    iget-object v1, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_AUTHTOKEN:Ljava/lang/String;

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 12
    iget-object p1, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_DECRYPT:Ljava/lang/String;

    iget-object v1, p0, Lcom/apple/android/music/commerce/SonosViewModel;->appUrlDecrypt:Ljava/lang/String;

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    const-string v1, "1"

    :goto_0
    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->EXTRA_NICKNAME:Ljava/lang/String;

    invoke-static {}, LD1/v;->e()Llb/b;

    move-result-object p1

    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    move-result-object p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {p1, v2, v1, v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$DefaultImpls;->userName$default(Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    return-object v0
.end method

.method public final getTpToken(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/TpTokenResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->householdId:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->encryptedHouseholdId:Ljava/lang/String;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 12
    .line 13
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v2}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    sput-boolean v2, LJ7/b;->c:Z

    .line 26
    .line 27
    const-class v2, LJ7/b;

    .line 28
    .line 29
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 30
    .line 31
    invoke-virtual {v3, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    monitor-enter v2

    .line 36
    :try_start_0
    sget-object v3, LJ7/b;->d:LJ7/b;

    .line 37
    .line 38
    if-nez v3, :cond_1

    .line 39
    .line 40
    new-instance v3, LJ7/b;

    .line 41
    .line 42
    invoke-direct {v3, v0}, LJ7/b;-><init>(Landroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    sput-object v3, LJ7/b;->d:LJ7/b;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    monitor-exit v2

    .line 53
    sget-object v0, LJ7/b;->d:LJ7/b;

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    iget-object v1, p0, Lcom/apple/android/music/commerce/SonosViewModel;->householdId:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->encryptedHouseholdId:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1, p0, p1}, LJ7/b;->getTpToken(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :cond_2
    const-string p0, "INSTANCE"

    .line 73
    .line 74
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw v1

    .line 78
    :goto_1
    monitor-exit v2

    .line 79
    throw p0

    .line 80
    :cond_3
    :goto_2
    return-object v1
.end method

.method public final parseArguments(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "bundle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "request_params"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    instance-of v0, p1, Ljava/util/HashMap;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    check-cast p1, Ljava/util/HashMap;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    if-eqz p1, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_CALLBACK_URL:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/lang/String;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->callbackURL:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_HOUSEHOLD_ID:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Ljava/lang/String;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->householdId:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/apple/android/music/commerce/SonosViewModel;->PARAM_ENCRYPTED_HOUSEHOLD_ID:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Ljava/lang/String;

    .line 49
    .line 50
    iput-object p1, p0, Lcom/apple/android/music/commerce/SonosViewModel;->encryptedHouseholdId:Ljava/lang/String;

    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method public final setCallbackURL(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/SonosViewModel;->callbackURL:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
