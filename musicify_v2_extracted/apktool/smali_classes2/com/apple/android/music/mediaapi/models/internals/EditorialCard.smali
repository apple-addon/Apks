.class public final Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/EditorialCard$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/EditorialCard$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0012\u0008\u0007\u0018\u0000 @2\u00020\u0001:\u0002@ABs\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0016\u0008\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u0016\u0008\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u000f\u0010\u0010By\u0008\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\u0008\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u000f\u0010\u0015J\'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008!\u0010 J\u0017\u0010$\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010\'\u001a\u0004\u0018\u00010\u00022\u0006\u0010#\u001a\u00020&\u00a2\u0006\u0004\u0008\'\u0010(J\u0017\u0010)\u001a\u0004\u0018\u00010\u00022\u0006\u0010#\u001a\u00020&\u00a2\u0006\u0004\u0008)\u0010(J\u0017\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020&\u00a2\u0006\u0004\u0008+\u0010,J\u001d\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010-2\u0006\u0010#\u001a\u00020&\u00a2\u0006\u0004\u0008.\u0010/J\r\u00101\u001a\u000200\u00a2\u0006\u0004\u00081\u00102R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u00103\u001a\u0004\u00084\u0010 R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u00103\u001a\u0004\u00085\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u00103\u001a\u0004\u00086\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u00107\u001a\u0004\u00088\u00109R%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010:\u001a\u0004\u0008;\u0010<R\u0019\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010=\u001a\u0004\u0008>\u0010?R%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010:\u001a\u0004\u0008$\u0010<\u00a8\u0006B"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;",
        "Ljava/io/Serializable;",
        "",
        "kind",
        "title",
        "subtitle",
        "Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;",
        "editorialNotes",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "editorialArtwork",
        "Lcom/apple/android/music/mediaapi/models/internals/Display;",
        "display",
        "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;",
        "editorialVideo",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Display;Ljava/util/Map;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Display;Ljava/util/Map;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Lek/b;Ldk/e;)V",
        "write$Self",
        "getExplanation",
        "()Ljava/lang/String;",
        "getCaption",
        "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;",
        "flavor",
        "getEditorialVideo",
        "(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;",
        "getEditorialArtworkBGColor",
        "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Ljava/lang/String;",
        "getEditorialArtworkImageUrl",
        "Lcom/apple/android/music/mediaapi/models/internals/Gradient;",
        "getEditorialArtworkGradient",
        "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Lcom/apple/android/music/mediaapi/models/internals/Gradient;",
        "",
        "getEditorialArtworkTextGradient",
        "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)[Ljava/lang/String;",
        "",
        "hasGradient",
        "()Z",
        "Ljava/lang/String;",
        "getKind",
        "getTitle",
        "getSubtitle",
        "Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;",
        "getEditorialNotes",
        "()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;",
        "Ljava/util/Map;",
        "getEditorialArtwork",
        "()Ljava/util/Map;",
        "Lcom/apple/android/music/mediaapi/models/internals/Display;",
        "getDisplay",
        "()Lcom/apple/android/music/mediaapi/models/internals/Display;",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard$Companion;

.field public static final KIND_MUSIC_SUPERHERO:Ljava/lang/String; = "musicSuperHero"


# instance fields
.field private final display:Lcom/apple/android/music/mediaapi/models/internals/Display;

.field private final editorialArtwork:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
            ">;"
        }
    .end annotation
.end field

.field private final editorialNotes:Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

.field private final editorialVideo:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;",
            ">;"
        }
    .end annotation
.end field

.field private final kind:Ljava/lang/String;

.field private final subtitle:Ljava/lang/String;

.field private final title:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->Companion:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/L;

    .line 10
    .line 11
    sget-object v2, Lfk/o0;->a:Lfk/o0;

    .line 12
    .line 13
    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;

    .line 14
    .line 15
    invoke-direct {v0, v2, v3}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 16
    .line 17
    .line 18
    new-instance v3, Lfk/L;

    .line 19
    .line 20
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$$serializer;

    .line 21
    .line 22
    invoke-direct {v3, v2, v4}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x7

    .line 26
    new-array v2, v2, [Lbk/c;

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    aput-object v1, v2, v4

    .line 30
    .line 31
    const/4 v4, 0x1

    .line 32
    aput-object v1, v2, v4

    .line 33
    .line 34
    const/4 v4, 0x2

    .line 35
    aput-object v1, v2, v4

    .line 36
    .line 37
    const/4 v4, 0x3

    .line 38
    aput-object v1, v2, v4

    .line 39
    .line 40
    const/4 v4, 0x4

    .line 41
    aput-object v0, v2, v4

    .line 42
    .line 43
    const/4 v0, 0x5

    .line 44
    aput-object v1, v2, v0

    .line 45
    .line 46
    const/4 v0, 0x6

    .line 47
    aput-object v3, v2, v0

    .line 48
    .line 49
    sput-object v2, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->$childSerializers:[Lbk/c;

    .line 50
    .line 51
    return-void
.end method

.method public constructor <init>()V
    .locals 10

    .line 1
    const/16 v8, 0x7f

    const/4 v9, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Display;Ljava/util/Map;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Display;Ljava/util/Map;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p9, p1, 0x1

    const/4 v0, 0x0

    if-nez p9, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->kind:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->kind:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->title:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->title:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->subtitle:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->subtitle:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialNotes:Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialNotes:Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialArtwork:Ljava/util/Map;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialArtwork:Ljava/util/Map;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->display:Lcom/apple/android/music/mediaapi/models/internals/Display;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->display:Lcom/apple/android/music/mediaapi/models/internals/Display;

    :goto_5
    and-int/lit8 p1, p1, 0x40

    if-nez p1, :cond_6

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialVideo:Ljava/util/Map;

    return-void

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialVideo:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Display;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
            ">;",
            "Lcom/apple/android/music/mediaapi/models/internals/Display;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->kind:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->title:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->subtitle:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialNotes:Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 7
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialArtwork:Ljava/util/Map;

    .line 8
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->display:Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 9
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialVideo:Ljava/util/Map;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Display;Ljava/util/Map;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p9, p8, 0x1

    const/4 v0, 0x0

    if-eqz p9, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p9, p8, 0x2

    if-eqz p9, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p9, p8, 0x4

    if-eqz p9, :cond_2

    move-object p3, v0

    :cond_2
    and-int/lit8 p9, p8, 0x8

    if-eqz p9, :cond_3

    move-object p4, v0

    :cond_3
    and-int/lit8 p9, p8, 0x10

    if-eqz p9, :cond_4

    move-object p5, v0

    :cond_4
    and-int/lit8 p9, p8, 0x20

    if-eqz p9, :cond_5

    move-object p6, v0

    :cond_5
    and-int/lit8 p8, p8, 0x40

    if-eqz p8, :cond_6

    move-object p7, v0

    .line 10
    :cond_6
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Display;Ljava/util/Map;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->kind:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->kind:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->title:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->title:Ljava/lang/String;

    .line 36
    .line 37
    const/4 v3, 0x1

    .line 38
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->subtitle:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    :goto_2
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 53
    .line 54
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->subtitle:Ljava/lang/String;

    .line 55
    .line 56
    const/4 v3, 0x2

    .line 57
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_6

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialNotes:Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 68
    .line 69
    if-eqz v1, :cond_7

    .line 70
    .line 71
    :goto_3
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes$$serializer;

    .line 72
    .line 73
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialNotes:Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 74
    .line 75
    const/4 v3, 0x3

    .line 76
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_8

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialArtwork:Ljava/util/Map;

    .line 87
    .line 88
    if-eqz v1, :cond_9

    .line 89
    .line 90
    :goto_4
    const/4 v1, 0x4

    .line 91
    aget-object v2, v0, v1

    .line 92
    .line 93
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialArtwork:Ljava/util/Map;

    .line 94
    .line 95
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_a

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->display:Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 106
    .line 107
    if-eqz v1, :cond_b

    .line 108
    .line 109
    :goto_5
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Display$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Display$$serializer;

    .line 110
    .line 111
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->display:Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 112
    .line 113
    const/4 v3, 0x5

    .line 114
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_c

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialVideo:Ljava/util/Map;

    .line 125
    .line 126
    if-eqz v1, :cond_d

    .line 127
    .line 128
    :goto_6
    const/4 v1, 0x6

    .line 129
    aget-object v0, v0, v1

    .line 130
    .line 131
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialVideo:Ljava/util/Map;

    .line 132
    .line 133
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_d
    return-void
.end method


# virtual methods
.method public final getCaption()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialNotes:Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getDisplay()Lcom/apple/android/music/mediaapi/models/internals/Display;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->display:Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEditorialArtwork()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialArtwork:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialArtwork:Ljava/util/Map;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->getTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method

.method public final getEditorialArtworkGradient(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Lcom/apple/android/music/mediaapi/models/internals/Gradient;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialArtwork:Ljava/util/Map;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->getTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getGradient()Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method

.method public final getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialArtwork:Ljava/util/Map;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->getTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method

.method public final getEditorialArtworkTextGradient(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)[Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialArtwork:Ljava/util/Map;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->getTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextGradient()[Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method

.method public final getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialNotes:Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;
    .locals 1

    const-string v0, "flavor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialVideo:Ljava/util/Map;

    if-eqz p0, :cond_0

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getTitle()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public final getEditorialVideo()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialVideo:Ljava/util/Map;

    return-object p0
.end method

.method public final getExplanation()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->editorialNotes:Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getTagline()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getKind()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->kind:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSubtitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->subtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hasGradient()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->display:Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Display;->getDecorations()[Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const-string v0, "gradient"

    .line 12
    .line 13
    invoke-static {p0, v0}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method
