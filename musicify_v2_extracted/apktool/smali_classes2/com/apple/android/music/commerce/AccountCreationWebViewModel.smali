.class public final Lcom/apple/android/music/commerce/AccountCreationWebViewModel;
.super Lcom/apple/android/music/commerce/WebViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/AccountCreationWebViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\t\u0008\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108\u0014X\u0094D\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0011\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0015\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/AccountCreationWebViewModel;",
        "Lcom/apple/android/music/commerce/WebViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Landroid/os/Bundle;",
        "extras",
        "",
        "populateParamsFromBundle",
        "(Landroid/os/Bundle;)V",
        "",
        "requestUrl",
        "Ltb/c$a;",
        "getRequest",
        "(Ljava/lang/String;)Ltb/c$a;",
        "",
        "isIntegrityVerificationNeeded",
        "Z",
        "()Z",
        "accountType",
        "Ljava/lang/String;",
        "cipType",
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

.field public static final Companion:Lcom/apple/android/music/commerce/AccountCreationWebViewModel$a;

.field private static final KEY_SIGNUP:Ljava/lang/String; = "signup"

.field private static final QUERY_PARAM_KEY_CONTEXT:Ljava/lang/String; = "context"

.field private static final QUERY_PARAM_VALUE_RAID:Ljava/lang/String; = "restrictedEmailAndroid"

.field private static final QUERY_PARAM_VALUE_SIMPLE_CARRIER:Ljava/lang/String; = "simpleCarrier"

.field private static final TAG:Ljava/lang/String; = "AccountCreationWebViewModel"


# instance fields
.field private accountType:Ljava/lang/String;

.field private cipType:Ljava/lang/String;

.field private final isIntegrityVerificationNeeded:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/AccountCreationWebViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/commerce/AccountCreationWebViewModel;->Companion:Lcom/apple/android/music/commerce/AccountCreationWebViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/AccountCreationWebViewModel;->isIntegrityVerificationNeeded:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public getRequest(Ljava/lang/String;)Ltb/c$a;
    .locals 3

    .line 1
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Ltb/c$a;

    .line 14
    .line 15
    invoke-direct {v0}, Ltb/c$a;-><init>()V

    .line 16
    .line 17
    .line 18
    sget-object v1, Lcom/apple/android/music/commerce/AccountCreationWebViewModel;->KEY_SIGNUP:Ljava/lang/String;

    .line 19
    .line 20
    const-string v2, "keyName"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, v0, Ltb/c$a;->a:Ljava/lang/String;

    .line 26
    .line 27
    sget-object v1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "guid"

    .line 33
    .line 34
    invoke-virtual {v0, v1, p1}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/commerce/AccountCreationWebViewModel;->cipType:Ljava/lang/String;

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    sget-object p0, Lcom/apple/android/music/commerce/AccountCreationWebViewModel;->QUERY_PARAM_KEY_CONTEXT:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v0, p0, p1}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/AccountCreationWebViewModel;->accountType:Ljava/lang/String;

    .line 48
    .line 49
    if-eqz p0, :cond_1

    .line 50
    .line 51
    const-string p1, "carrier"

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-eqz p0, :cond_1

    .line 58
    .line 59
    sget-object p0, Lcom/apple/android/music/commerce/AccountCreationWebViewModel;->QUERY_PARAM_KEY_CONTEXT:Ljava/lang/String;

    .line 60
    .line 61
    sget-object p1, Lcom/apple/android/music/commerce/AccountCreationWebViewModel;->QUERY_PARAM_VALUE_SIMPLE_CARRIER:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v0, p0, p1}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 68
    .line 69
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-static {p0}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    if-eqz p0, :cond_2

    .line 78
    .line 79
    sget-object p0, Lcom/apple/android/music/commerce/AccountCreationWebViewModel;->QUERY_PARAM_KEY_CONTEXT:Ljava/lang/String;

    .line 80
    .line 81
    sget-object p1, Lcom/apple/android/music/commerce/AccountCreationWebViewModel;->QUERY_PARAM_VALUE_RAID:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v0, p0, p1}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    :cond_2
    return-object v0
.end method

.method public isIntegrityVerificationNeeded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/AccountCreationWebViewModel;->isIntegrityVerificationNeeded:Z

    .line 2
    .line 3
    return p0
.end method

.method public populateParamsFromBundle(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "extras"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->populateParamsFromBundle(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "key_create_account_type"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/commerce/AccountCreationWebViewModel;->accountType:Ljava/lang/String;

    .line 16
    .line 17
    const-string v0, "cip_account_type"

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/apple/android/music/commerce/AccountCreationWebViewModel;->cipType:Ljava/lang/String;

    .line 24
    .line 25
    return-void
.end method
