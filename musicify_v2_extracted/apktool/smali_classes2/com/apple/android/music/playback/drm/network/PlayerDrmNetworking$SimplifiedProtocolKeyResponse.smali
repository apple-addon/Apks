.class public final Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;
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
    name = "SimplifiedProtocolKeyResponse"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse$$serializer;,
        Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse$Companion;
    }
.end annotation

.annotation runtime Lgk/q;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u000b\n\u0002\u0008\u000e\u0008\u0087\u0008\u0018\u0000 02\u00020\u0001:\u000210B/\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nB=\u0008\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\t\u0010\u000eJ\'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u0019J8\u0010\u001f\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004H\u00d6\u0001\u00a2\u0006\u0004\u0008!\u0010\u001bJ\u0010\u0010\"\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\"\u0010\u0019J\u001a\u0010%\u001a\u00020$2\u0008\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\'\u001a\u0004\u0008(\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010)\u001a\u0004\u0008*\u0010\u001bR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010+\u0012\u0004\u0008-\u0010.\u001a\u0004\u0008,\u0010\u001dR\u0017\u0010\u0008\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\'\u001a\u0004\u0008/\u0010\u0019\u00a8\u00062"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;",
        "",
        "",
        "version",
        "",
        "ckc",
        "",
        "renewAfter",
        "status",
        "<init>",
        "(ILjava/lang/String;JI)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IILjava/lang/String;JILfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaPlayback_fuseRelease",
        "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;Lek/b;Ldk/e;)V",
        "write$Self",
        "component1",
        "()I",
        "component2",
        "()Ljava/lang/String;",
        "component3",
        "()J",
        "component4",
        "copy",
        "(ILjava/lang/String;JI)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;",
        "toString",
        "hashCode",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "I",
        "getVersion",
        "Ljava/lang/String;",
        "getCkc",
        "J",
        "getRenewAfter",
        "getRenewAfter$annotations",
        "()V",
        "getStatus",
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
.field public static final Companion:Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse$Companion;


# instance fields
.field private final ckc:Ljava/lang/String;

.field private final renewAfter:J

.field private final status:I

.field private final version:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->Companion:Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 8

    .line 1
    const/16 v6, 0xf

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;-><init>(ILjava/lang/String;JIILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(IILjava/lang/String;JILfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p7, p1, 0x1

    const/4 v0, 0x0

    if-nez p7, :cond_0

    iput v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->version:I

    goto :goto_0

    :cond_0
    iput p2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->version:I

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    .line 3
    const-string p2, ""

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->ckc:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->ckc:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    const-wide/16 p2, -0x1

    iput-wide p2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->renewAfter:J

    goto :goto_2

    :cond_2
    iput-wide p4, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->renewAfter:J

    :goto_2
    and-int/lit8 p1, p1, 0x8

    if-nez p1, :cond_3

    iput v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->status:I

    return-void

    :cond_3
    iput p6, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->status:I

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;JI)V
    .locals 1

    const-string v0, "ckc"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->version:I

    .line 7
    iput-object p2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->ckc:Ljava/lang/String;

    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->renewAfter:J

    .line 9
    iput p5, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->status:I

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;JIILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p7, p6, 0x1

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    .line 10
    const-string p2, ""

    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    const-wide/16 p3, -0x1

    :cond_2
    and-int/lit8 p6, p6, 0x8

    if-eqz p6, :cond_3

    move p5, v0

    .line 11
    :cond_3
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;-><init>(ILjava/lang/String;JI)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;ILjava/lang/String;JIILjava/lang/Object;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;
    .locals 0

    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->version:I

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 8
    .line 9
    if-eqz p7, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->ckc:Ljava/lang/String;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p7, p6, 0x4

    .line 14
    .line 15
    if-eqz p7, :cond_2

    .line 16
    .line 17
    iget-wide p3, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->renewAfter:J

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p6, p6, 0x8

    .line 20
    .line 21
    if-eqz p6, :cond_3

    .line 22
    .line 23
    iget p5, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->status:I

    .line 24
    .line 25
    :cond_3
    move p7, p5

    .line 26
    move-wide p5, p3

    .line 27
    move p3, p1

    .line 28
    move-object p4, p2

    .line 29
    move-object p2, p0

    .line 30
    invoke-virtual/range {p2 .. p7}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->copy(ILjava/lang/String;JI)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static synthetic getRenewAfter$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaPlayback_fuseRelease(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;Lek/b;Ldk/e;)V
    .locals 4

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
    iget v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->version:I

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    iget v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->version:I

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
    if-eqz v0, :cond_2

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->ckc:Ljava/lang/String;

    .line 26
    .line 27
    const-string v1, ""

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
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->ckc:Ljava/lang/String;

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-interface {p1, p2, v1, v0}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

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
    iget-wide v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->renewAfter:J

    .line 49
    .line 50
    const-wide/16 v2, -0x1

    .line 51
    .line 52
    cmp-long v0, v0, v2

    .line 53
    .line 54
    if-eqz v0, :cond_5

    .line 55
    .line 56
    :goto_2
    iget-wide v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->renewAfter:J

    .line 57
    .line 58
    const/4 v2, 0x2

    .line 59
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->S(Ldk/e;IJ)V

    .line 60
    .line 61
    .line 62
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_6

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_6
    iget v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->status:I

    .line 70
    .line 71
    if-eqz v0, :cond_7

    .line 72
    .line 73
    :goto_3
    iget p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->status:I

    .line 74
    .line 75
    const/4 v0, 0x3

    .line 76
    invoke-interface {p1, v0, p0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 77
    .line 78
    .line 79
    :cond_7
    return-void
.end method


# virtual methods
.method public final component1()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->version:I

    .line 2
    .line 3
    return p0
.end method

.method public final component2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->ckc:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->renewAfter:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component4()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->status:I

    .line 2
    .line 3
    return p0
.end method

.method public final copy(ILjava/lang/String;JI)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;
    .locals 6

    .line 1
    const-string p0, "ckc"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;

    .line 7
    .line 8
    move v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-wide v3, p3

    .line 11
    move v5, p5

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;-><init>(ILjava/lang/String;JI)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;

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
    check-cast p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;

    .line 12
    .line 13
    iget v1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->version:I

    .line 14
    .line 15
    iget v3, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->version:I

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->ckc:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v3, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->ckc:Ljava/lang/String;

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
    iget-wide v3, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->renewAfter:J

    .line 32
    .line 33
    iget-wide v5, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->renewAfter:J

    .line 34
    .line 35
    cmp-long v1, v3, v5

    .line 36
    .line 37
    if-eqz v1, :cond_4

    .line 38
    .line 39
    return v2

    .line 40
    :cond_4
    iget p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->status:I

    .line 41
    .line 42
    iget p1, p1, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->status:I

    .line 43
    .line 44
    if-eq p0, p1, :cond_5

    .line 45
    .line 46
    return v2

    .line 47
    :cond_5
    return v0
.end method

.method public final getCkc()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->ckc:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRenewAfter()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->renewAfter:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getStatus()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->status:I

    .line 2
    .line 3
    return p0
.end method

.method public final getVersion()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->version:I

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->version:I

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
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->ckc:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-wide v2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->renewAfter:J

    .line 17
    .line 18
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->status:I

    .line 23
    .line 24
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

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
    .locals 6

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->version:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->ckc:Ljava/lang/String;

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->renewAfter:J

    .line 6
    .line 7
    iget p0, p0, Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;->status:I

    .line 8
    .line 9
    new-instance v4, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v5, "SimplifiedProtocolKeyResponse(version="

    .line 12
    .line 13
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v0, ", ckc="

    .line 20
    .line 21
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, ", renewAfter="

    .line 28
    .line 29
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, ", status="

    .line 36
    .line 37
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p0, ")"

    .line 44
    .line 45
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method
