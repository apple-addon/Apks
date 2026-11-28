.class public final Lcom/apple/android/music/mediaapi/models/AutoPlay;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/AutoPlay$$serializer;,
        Lcom/apple/android/music/mediaapi/models/AutoPlay$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B5\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u0002\u0010\u000cJ\'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R-\u0010\u0008\u001a\u000f\u0012\t\u0012\u00070\u0007\u00a2\u0006\u0002\u0008\u0016\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\u0017\u0012\u0004\u0008\u001a\u0010\u0003\u001a\u0004\u0008\u0018\u0010\u0019R\'\u0010\t\u001a\t\u0018\u00010\u0007\u00a2\u0006\u0002\u0008\u00168\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\t\u0010\u001b\u0012\u0004\u0008\u001e\u0010\u0003\u001a\u0004\u0008\u001c\u0010\u001d\u00a8\u0006!"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/AutoPlay;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "tracks",
        "station",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(I[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/AutoPlay;Lek/b;Ldk/e;)V",
        "write$Self",
        "Lbk/e;",
        "[Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getTracks",
        "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getTracks$annotations",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getStation",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getStation$annotations",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/AutoPlay$Companion;


# instance fields
.field private final station:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private final tracks:[Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/AutoPlay$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/AutoPlay$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/AutoPlay;->Companion:Lcom/apple/android/music/mediaapi/models/AutoPlay$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/i0;

    .line 10
    .line 11
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 12
    .line 13
    const-class v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;->serializer()Lbk/c;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-direct {v0, v1, v3}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;->serializer()Lbk/c;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const/4 v2, 0x2

    .line 33
    new-array v2, v2, [Lbk/c;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    aput-object v0, v2, v3

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    aput-object v1, v2, v0

    .line 40
    .line 41
    sput-object v2, Lcom/apple/android/music/mediaapi/models/AutoPlay;->$childSerializers:[Lbk/c;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(I[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p4, p1, 0x1

    const/4 v0, 0x0

    if-nez p4, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/AutoPlay;->tracks:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/AutoPlay;->tracks:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    :goto_0
    and-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/AutoPlay;->station:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    return-void

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/AutoPlay;->station:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/AutoPlay;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic getStation$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getTracks$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/AutoPlay;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/AutoPlay;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/AutoPlay;->tracks:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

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
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/AutoPlay;->tracks:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/AutoPlay;->station:Lcom/apple/android/music/mediaapi/models/MediaEntity;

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
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/AutoPlay;->station:Lcom/apple/android/music/mediaapi/models/MediaEntity;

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
.method public final getStation()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/AutoPlay;->station:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTracks()[Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/AutoPlay;->tracks:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method
