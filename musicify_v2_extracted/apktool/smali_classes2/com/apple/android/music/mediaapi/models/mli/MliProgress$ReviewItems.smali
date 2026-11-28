.class public final Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/mli/MliProgress;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ReviewItems"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems$$serializer;,
        Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000c\u0008\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B3\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0004\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\u0008\u0002\u0010\u000bJ\'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0015\u001a\u0004\u0008\u0018\u0010\u0017R \u0010\u0008\u001a\u00020\u00048\u0006X\u0087D\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\u0015\u0012\u0004\u0008\u001a\u0010\u0003\u001a\u0004\u0008\u0019\u0010\u0017\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "albums",
        "songs",
        "musicVideos",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IIIILfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;Lek/b;Ldk/e;)V",
        "write$Self",
        "I",
        "getAlbums",
        "()I",
        "getSongs",
        "getMusicVideos",
        "getMusicVideos$annotations",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems$Companion;


# instance fields
.field private final albums:I

.field private final musicVideos:I

.field private final songs:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->Companion:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(IIIILfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p5, p1, 0x1

    const/4 v0, 0x0

    if-nez p5, :cond_0

    iput v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->albums:I

    goto :goto_0

    :cond_0
    iput p2, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->albums:I

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->songs:I

    goto :goto_1

    :cond_1
    iput p3, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->songs:I

    :goto_1
    and-int/lit8 p1, p1, 0x4

    if-nez p1, :cond_2

    iput v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->musicVideos:I

    return-void

    :cond_2
    iput p4, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->musicVideos:I

    return-void
.end method

.method public static synthetic getMusicVideos$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;Lek/b;Ldk/e;)V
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
    iget v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->albums:I

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    iget v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->albums:I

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
    iget v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->songs:I

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    :goto_1
    iget v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->songs:I

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    invoke-interface {p1, v1, v0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 33
    .line 34
    .line 35
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_4
    iget v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->musicVideos:I

    .line 43
    .line 44
    if-eqz v0, :cond_5

    .line 45
    .line 46
    :goto_2
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->musicVideos:I

    .line 47
    .line 48
    const/4 v0, 0x2

    .line 49
    invoke-interface {p1, v0, p0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 50
    .line 51
    .line 52
    :cond_5
    return-void
.end method


# virtual methods
.method public final getAlbums()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->albums:I

    .line 2
    .line 3
    return p0
.end method

.method public final getMusicVideos()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->musicVideos:I

    .line 2
    .line 3
    return p0
.end method

.method public final getSongs()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;->songs:I

    .line 2
    .line 3
    return p0
.end method
