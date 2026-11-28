.class public final Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource$$serializer;,
        Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u0019\u0018B\u0013\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B%\u0008\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u0004\u0010\nJ\'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0005\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entity",
        "<init>",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$app_fuseRelease",
        "(Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;Lek/b;Ldk/e;)V",
        "write$Self",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getEntity",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setEntity",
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

.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource$Companion;


# instance fields
.field private entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->Companion:Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->$stable:I

    .line 12
    .line 13
    sget-object v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;->serializer()Lbk/c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x1

    .line 20
    new-array v1, v1, [Lbk/c;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    aput-object v0, v1, v2

    .line 24
    .line 25
    sput-object v1, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->$childSerializers:[Lbk/c;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p1, p1, 0x1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    return-void

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic write$Self$app_fuseRelease(Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;Lek/b;Ldk/e;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    const/4 v1, 0x0

    .line 15
    aget-object v0, v0, v1

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method


# virtual methods
.method public final getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastContainerResource;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method
