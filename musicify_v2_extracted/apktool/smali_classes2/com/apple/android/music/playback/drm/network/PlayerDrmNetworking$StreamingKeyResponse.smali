.class public final Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "StreamingKeyResponse"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse$$serializer;,
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse$Companion;
    }
.end annotation

.annotation runtime Lgk/q;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u000b\n\u0002\u0008\u000b\u0008\u0087\u0008\u0018\u0000 +2\u00020\u0001:\u0002,+B/\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tB?\u0008\u0010\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u0008\u0010\rJ\'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001aJ8\u0010\u001d\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0004H\u00c6\u0001\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004H\u00d6\u0001\u00a2\u0006\u0004\u0008\u001f\u0010\u001aJ\u0010\u0010 \u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008 \u0010\u0018J\u001a\u0010#\u001a\u00020\"2\u0008\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010%\u001a\u0004\u0008&\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\'\u001a\u0004\u0008(\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010%\u001a\u0004\u0008)\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\'\u001a\u0004\u0008*\u0010\u001a\u00a8\u0006-"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;",
        "",
        "",
        "id",
        "",
        "ckc",
        "status",
        "event",
        "<init>",
        "(ILjava/lang/String;ILjava/lang/String;)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IILjava/lang/String;ILjava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaPlayback_fuseRelease",
        "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;Lek/b;Ldk/e;)V",
        "write$Self",
        "component1",
        "()I",
        "component2",
        "()Ljava/lang/String;",
        "component3",
        "component4",
        "copy",
        "(ILjava/lang/String;ILjava/lang/String;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;",
        "toString",
        "hashCode",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "I",
        "getId",
        "Ljava/lang/String;",
        "getCkc",
        "getStatus",
        "getEvent",
        "Companion",
        "$serializer",
        "SV_MediaPlayback_fuseRelease"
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
.field public static final Companion:Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse$Companion;


# instance fields
.field private final ckc:Ljava/lang/String;

.field private final event:Ljava/lang/String;

.field private final id:I

.field private final status:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->Companion:Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .line 1
    const/16 v5, 0xf

    const/4 v6, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;-><init>(ILjava/lang/String;ILjava/lang/String;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(IILjava/lang/String;ILjava/lang/String;Lfk/k0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p6, p1, 0x1

    if-nez p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    iput p2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->id:I

    and-int/lit8 p2, p1, 0x2

    const-string p6, ""

    if-nez p2, :cond_1

    iput-object p6, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->ckc:Ljava/lang/String;

    goto :goto_0

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->ckc:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    const/4 p2, -0x1

    iput p2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->status:I

    goto :goto_1

    :cond_2
    iput p4, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->status:I

    :goto_1
    and-int/lit8 p1, p1, 0x8

    if-nez p1, :cond_3

    iput-object p6, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->event:Ljava/lang/String;

    return-void

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->event:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;ILjava/lang/String;)V
    .locals 1

    const-string v0, "ckc"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "event"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->id:I

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->ckc:Ljava/lang/String;

    .line 6
    iput p3, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->status:I

    .line 7
    iput-object p4, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->event:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;ILjava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 8
    const-string v0, ""

    if-eqz p6, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    const/4 p3, -0x1

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    move-object p4, v0

    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;ILjava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->id:I

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 8
    .line 9
    if-eqz p6, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->ckc:Ljava/lang/String;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p6, p5, 0x4

    .line 14
    .line 15
    if-eqz p6, :cond_2

    .line 16
    .line 17
    iget p3, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->status:I

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p5, p5, 0x8

    .line 20
    .line 21
    if-eqz p5, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->event:Ljava/lang/String;

    .line 24
    .line 25
    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->copy(ILjava/lang/String;ILjava/lang/String;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public static final synthetic write$Self$SV_MediaPlayback_fuseRelease(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;Lek/b;Ldk/e;)V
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
    iget v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->id:I

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    iget v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->id:I

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-interface {p1, v1, v0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const-string v1, ""

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->ckc:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->ckc:Ljava/lang/String;

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    invoke-interface {p1, p2, v2, v0}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_4
    iget v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->status:I

    .line 49
    .line 50
    const/4 v2, -0x1

    .line 51
    if-eq v0, v2, :cond_5

    .line 52
    .line 53
    :goto_2
    iget v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->status:I

    .line 54
    .line 55
    const/4 v2, 0x2

    .line 56
    invoke-interface {p1, v2, v0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 57
    .line 58
    .line 59
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_6

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->event:Ljava/lang/String;

    .line 67
    .line 68
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_7

    .line 73
    .line 74
    :goto_3
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->event:Ljava/lang/String;

    .line 75
    .line 76
    const/4 v0, 0x3

    .line 77
    invoke-interface {p1, p2, v0, p0}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :cond_7
    return-void
.end method


# virtual methods
.method public final component1()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->id:I

    .line 2
    .line 3
    return p0
.end method

.method public final component2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->ckc:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->status:I

    .line 2
    .line 3
    return p0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->event:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(ILjava/lang/String;ILjava/lang/String;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;
    .locals 0

    .line 1
    const-string p0, "ckc"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "event"

    .line 7
    .line 8
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;

    .line 12
    .line 13
    iget v1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->id:I

    .line 14
    .line 15
    iget v3, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->id:I

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->ckc:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v3, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->ckc:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget v1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->status:I

    .line 32
    .line 33
    iget v3, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->status:I

    .line 34
    .line 35
    if-eq v1, v3, :cond_4

    .line 36
    .line 37
    return v2

    .line 38
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->event:Ljava/lang/String;

    .line 39
    .line 40
    iget-object p1, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->event:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-nez p0, :cond_5

    .line 47
    .line 48
    return v2

    .line 49
    :cond_5
    return v0
.end method

.method public final getCkc()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->ckc:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEvent()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->event:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->id:I

    .line 2
    .line 3
    return p0
.end method

.method public final getStatus()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->status:I

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->id:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->ckc:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->status:I

    .line 17
    .line 18
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->event:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    add-int/2addr p0, v0

    .line 29
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->id:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->ckc:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->status:I

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;->event:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v3, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v4, "StreamingKeyResponse(id="

    .line 12
    .line 13
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v0, ", ckc="

    .line 20
    .line 21
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, ", status="

    .line 28
    .line 29
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, ", event="

    .line 36
    .line 37
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p0, ")"

    .line 44
    .line 45
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method
