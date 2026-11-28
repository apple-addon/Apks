.class public final Lcom/apple/android/music/data/update/SoftwareUpdates;
.super Lcom/apple/android/music/model/BaseResponse;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/data/update/SoftwareUpdates$$serializer;,
        Lcom/apple/android/music/data/update/SoftwareUpdates$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0002\u0018\u0017B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004B%\u0008\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\u0008\u0003\u0010\u000bJ\'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u001c\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\u0015\u0012\u0004\u0008\u0016\u0010\u0004\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/android/music/data/update/SoftwareUpdates;",
        "Lcom/apple/android/music/model/BaseResponse;",
        "Ljava/io/Serializable;",
        "<init>",
        "()V",
        "",
        "seen0",
        "Lcom/apple/android/music/data/update/AppleApps;",
        "appleApps",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILcom/apple/android/music/data/update/AppleApps;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$app_fuseRelease",
        "(Lcom/apple/android/music/data/update/SoftwareUpdates;Lek/b;Ldk/e;)V",
        "write$Self",
        "Lcom/apple/android/music/data/update/AppleApps;",
        "getAppleApps$annotations",
        "Companion",
        "$serializer",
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
.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/data/update/SoftwareUpdates$Companion;


# instance fields
.field public final appleApps:Lcom/apple/android/music/data/update/AppleApps;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/data/update/SoftwareUpdates$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/update/SoftwareUpdates$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/data/update/SoftwareUpdates;->Companion:Lcom/apple/android/music/data/update/SoftwareUpdates$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseResponse;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/data/update/AppleApps;Lfk/k0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseResponse;-><init>()V

    and-int/lit8 p1, p1, 0x1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/apple/android/music/data/update/SoftwareUpdates;->appleApps:Lcom/apple/android/music/data/update/AppleApps;

    return-void

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/data/update/SoftwareUpdates;->appleApps:Lcom/apple/android/music/data/update/AppleApps;

    return-void
.end method

.method public static synthetic getAppleApps$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$app_fuseRelease(Lcom/apple/android/music/data/update/SoftwareUpdates;Lek/b;Ldk/e;)V
    .locals 2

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
    iget-object v0, p0, Lcom/apple/android/music/data/update/SoftwareUpdates;->appleApps:Lcom/apple/android/music/data/update/AppleApps;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lcom/apple/android/music/data/update/AppleApps$$serializer;->INSTANCE:Lcom/apple/android/music/data/update/AppleApps$$serializer;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/data/update/SoftwareUpdates;->appleApps:Lcom/apple/android/music/data/update/AppleApps;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method
