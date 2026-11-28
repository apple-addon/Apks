.class public final Lcom/apple/android/music/commerce/model/SecurityTypeResponse;
.super Lcom/apple/android/music/commerce/model/CommerceBaseResponse;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/model/SecurityTypeResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\t\u001a\u0004\u0008\u0004\u0010\u0006\"\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/model/SecurityTypeResponse;",
        "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;",
        "<init>",
        "()V",
        "isRestrictedAccount",
        "",
        "()Ljava/lang/Boolean;",
        "setRestrictedAccount",
        "(Ljava/lang/Boolean;)V",
        "Ljava/lang/Boolean;",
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
.field public static final Companion:Lcom/apple/android/music/commerce/model/SecurityTypeResponse$Companion;


# instance fields
.field private isRestrictedAccount:Ljava/lang/Boolean;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/model/SecurityTypeResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/model/SecurityTypeResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/commerce/model/SecurityTypeResponse;->Companion:Lcom/apple/android/music/commerce/model/SecurityTypeResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final isRestrictedAccount()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/SecurityTypeResponse;->isRestrictedAccount:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setRestrictedAccount(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/SecurityTypeResponse;->isRestrictedAccount:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method
