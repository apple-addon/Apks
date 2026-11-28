.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse$$serializer;,
        Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\t\u0008\u0087\u0008\u0018\u0000 &2\u00020\u0001:\u0002\'&B\u0013\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B%\u0008\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u0004\u0010\nJ\'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006H\u00d6\u0001\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u00d6\u0003\u00a2\u0006\u0004\u0008 \u0010!R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010\"\u0012\u0004\u0008$\u0010%\u001a\u0004\u0008#\u0010\u0015\u00a8\u0006("
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;",
        "Ljava/io/Serializable;",
        "Lcom/apple/android/music/mediaapi/models/AutoPlay;",
        "autoPlayResponse",
        "<init>",
        "(Lcom/apple/android/music/mediaapi/models/AutoPlay;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILcom/apple/android/music/mediaapi/models/AutoPlay;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;Lek/b;Ldk/e;)V",
        "write$Self",
        "component1",
        "()Lcom/apple/android/music/mediaapi/models/AutoPlay;",
        "copy",
        "(Lcom/apple/android/music/mediaapi/models/AutoPlay;)Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Lcom/apple/android/music/mediaapi/models/AutoPlay;",
        "getAutoPlayResponse",
        "getAutoPlayResponse$annotations",
        "()V",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse$Companion;


# instance fields
.field private final autoPlayResponse:Lcom/apple/android/music/mediaapi/models/AutoPlay;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;-><init>(Lcom/apple/android/music/mediaapi/models/AutoPlay;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/mediaapi/models/AutoPlay;Lfk/k0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p1, p1, 0x1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->autoPlayResponse:Lcom/apple/android/music/mediaapi/models/AutoPlay;

    return-void

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->autoPlayResponse:Lcom/apple/android/music/mediaapi/models/AutoPlay;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/AutoPlay;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->autoPlayResponse:Lcom/apple/android/music/mediaapi/models/AutoPlay;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/AutoPlay;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;-><init>(Lcom/apple/android/music/mediaapi/models/AutoPlay;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;Lcom/apple/android/music/mediaapi/models/AutoPlay;ILjava/lang/Object;)Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->autoPlayResponse:Lcom/apple/android/music/mediaapi/models/AutoPlay;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->copy(Lcom/apple/android/music/mediaapi/models/AutoPlay;)Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static synthetic getAutoPlayResponse$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;Lek/b;Ldk/e;)V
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
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->autoPlayResponse:Lcom/apple/android/music/mediaapi/models/AutoPlay;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lcom/apple/android/music/mediaapi/models/AutoPlay$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/AutoPlay$$serializer;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->autoPlayResponse:Lcom/apple/android/music/mediaapi/models/AutoPlay;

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


# virtual methods
.method public final component1()Lcom/apple/android/music/mediaapi/models/AutoPlay;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->autoPlayResponse:Lcom/apple/android/music/mediaapi/models/AutoPlay;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Lcom/apple/android/music/mediaapi/models/AutoPlay;)Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;-><init>(Lcom/apple/android/music/mediaapi/models/AutoPlay;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;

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
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->autoPlayResponse:Lcom/apple/android/music/mediaapi/models/AutoPlay;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->autoPlayResponse:Lcom/apple/android/music/mediaapi/models/AutoPlay;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public final getAutoPlayResponse()Lcom/apple/android/music/mediaapi/models/AutoPlay;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->autoPlayResponse:Lcom/apple/android/music/mediaapi/models/AutoPlay;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->autoPlayResponse:Lcom/apple/android/music/mediaapi/models/AutoPlay;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;->autoPlayResponse:Lcom/apple/android/music/mediaapi/models/AutoPlay;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v1, "MediaApiAutoPlayResponse(autoPlayResponse="

    .line 6
    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p0, ")"

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
