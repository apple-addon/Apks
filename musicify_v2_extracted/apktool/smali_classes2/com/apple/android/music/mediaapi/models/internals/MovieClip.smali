.class public final Lcom/apple/android/music/mediaapi/models/internals/MovieClip;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/MovieClip$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/MovieClip$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000e\u0008\u0087\u0008\u0018\u0000 72\u00020\u0001:\u000287BG\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rBS\u0008\u0010\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u000c\u0010\u0011J\'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0004\u0008!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008#\u0010\u001cJR\u0010$\u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008$\u0010%J\u0010\u0010&\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008&\u0010\u001cJ\u0010\u0010\'\u001a\u00020\tH\u00d6\u0001\u00a2\u0006\u0004\u0008\'\u0010(J\u001a\u0010,\u001a\u00020+2\u0008\u0010*\u001a\u0004\u0018\u00010)H\u00d6\u0003\u00a2\u0006\u0004\u0008,\u0010-R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010.\u001a\u0004\u0008/\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u00100\u001a\u0004\u00081\u0010\u001eR\u001f\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u00102\u001a\u0004\u00083\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u00104\u001a\u0004\u00085\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010.\u001a\u0004\u00086\u0010\u001c\u00a8\u00069"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/MovieClip;",
        "Ljava/io/Serializable;",
        "",
        "title",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "previewArtwork",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;",
        "clipAssets",
        "",
        "durationInMilliseconds",
        "hlsUrl",
        "<init>",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/MovieClip;Lek/b;Ldk/e;)V",
        "write$Self",
        "component1",
        "()Ljava/lang/String;",
        "component2",
        "()Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "component3",
        "()[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;",
        "component4",
        "()Ljava/lang/Integer;",
        "component5",
        "copy",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/MovieClip;",
        "toString",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Ljava/lang/String;",
        "getTitle",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "getPreviewArtwork",
        "[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;",
        "getClipAssets",
        "Ljava/lang/Integer;",
        "getDurationInMilliseconds",
        "getHlsUrl",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/MovieClip$Companion;


# instance fields
.field private final clipAssets:[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

.field private final durationInMilliseconds:Ljava/lang/Integer;

.field private final hlsUrl:Ljava/lang/String;

.field private final previewArtwork:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

.field private final title:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/MovieClip$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->Companion:Lcom/apple/android/music/mediaapi/models/internals/MovieClip$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/i0;

    .line 10
    .line 11
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 12
    .line 13
    const-class v3, Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/ClipAsset$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ClipAsset$$serializer;

    .line 20
    .line 21
    invoke-direct {v0, v2, v3}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x5

    .line 25
    new-array v2, v2, [Lbk/c;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    aput-object v1, v2, v3

    .line 29
    .line 30
    const/4 v3, 0x1

    .line 31
    aput-object v1, v2, v3

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    aput-object v0, v2, v3

    .line 35
    .line 36
    const/4 v0, 0x3

    .line 37
    aput-object v1, v2, v0

    .line 38
    .line 39
    const/4 v0, 0x4

    .line 40
    aput-object v1, v2, v0

    .line 41
    .line 42
    sput-object v2, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->$childSerializers:[Lbk/c;

    .line 43
    .line 44
    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;Lfk/k0;)V
    .locals 2

    and-int/lit8 p7, p1, 0x10

    const/4 v0, 0x0

    const/16 v1, 0x10

    if-ne v1, p7, :cond_4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p7, p1, 0x1

    if-nez p7, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->title:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->title:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->previewArtwork:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->previewArtwork:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->clipAssets:[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->clipAssets:[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

    :goto_2
    and-int/lit8 p1, p1, 0x8

    if-nez p1, :cond_3

    const/4 p1, 0x0

    .line 2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->durationInMilliseconds:Ljava/lang/Integer;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->durationInMilliseconds:Ljava/lang/Integer;

    :goto_3
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->hlsUrl:Ljava/lang/String;

    return-void

    :cond_4
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/MovieClip$$serializer;

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/MovieClip$$serializer;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v1, p0}, LJi/e;->h(IILdk/e;)V

    throw v0
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->title:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->previewArtwork:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->clipAssets:[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

    .line 7
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->durationInMilliseconds:Ljava/lang/Integer;

    .line 8
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->hlsUrl:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p7, p6, 0x1

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    move-object p3, v0

    :cond_2
    and-int/lit8 p6, p6, 0x8

    if-eqz p6, :cond_3

    const/4 p4, 0x0

    .line 9
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    .line 10
    :cond_3
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/mediaapi/models/internals/MovieClip;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/MovieClip;
    .locals 0

    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->title:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 8
    .line 9
    if-eqz p7, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->previewArtwork:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p7, p6, 0x4

    .line 14
    .line 15
    if-eqz p7, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->clipAssets:[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p7, p6, 0x8

    .line 20
    .line 21
    if-eqz p7, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->durationInMilliseconds:Ljava/lang/Integer;

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p6, p6, 0x10

    .line 26
    .line 27
    if-eqz p6, :cond_4

    .line 28
    .line 29
    iget-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->hlsUrl:Ljava/lang/String;

    .line 30
    .line 31
    :cond_4
    move-object p6, p4

    .line 32
    move-object p7, p5

    .line 33
    move-object p4, p2

    .line 34
    move-object p5, p3

    .line 35
    move-object p2, p0

    .line 36
    move-object p3, p1

    .line 37
    invoke-virtual/range {p2 .. p7}, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->copy(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/MovieClip;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/MovieClip;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->title:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->title:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->previewArtwork:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->previewArtwork:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->clipAssets:[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    :goto_2
    const/4 v1, 0x2

    .line 53
    aget-object v0, v0, v1

    .line 54
    .line 55
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->clipAssets:[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

    .line 56
    .line 57
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_6

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->durationInMilliseconds:Ljava/lang/Integer;

    .line 68
    .line 69
    if-nez v0, :cond_7

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_8

    .line 77
    .line 78
    :goto_3
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 79
    .line 80
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->durationInMilliseconds:Ljava/lang/Integer;

    .line 81
    .line 82
    const/4 v2, 0x3

    .line 83
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_8
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 87
    .line 88
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->hlsUrl:Ljava/lang/String;

    .line 89
    .line 90
    const/4 v1, 0x4

    .line 91
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->previewArtwork:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->clipAssets:[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->durationInMilliseconds:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->hlsUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/MovieClip;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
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
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;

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
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->title:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->title:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->previewArtwork:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->previewArtwork:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->clipAssets:[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

    .line 36
    .line 37
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->clipAssets:[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

    .line 38
    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->durationInMilliseconds:Ljava/lang/Integer;

    .line 47
    .line 48
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->durationInMilliseconds:Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->hlsUrl:Ljava/lang/String;

    .line 58
    .line 59
    iget-object p1, p1, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->hlsUrl:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-nez p0, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    return v0
.end method

.method public final getClipAssets()[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->clipAssets:[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDurationInMilliseconds()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->durationInMilliseconds:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHlsUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->hlsUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPreviewArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->previewArtwork:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->title:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->previewArtwork:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    move v2, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    :goto_1
    add-int/2addr v0, v2

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->clipAssets:[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

    .line 28
    .line 29
    if-nez v2, :cond_2

    .line 30
    .line 31
    move v2, v1

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    :goto_2
    add-int/2addr v0, v2

    .line 38
    mul-int/lit8 v0, v0, 0x1f

    .line 39
    .line 40
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->durationInMilliseconds:Ljava/lang/Integer;

    .line 41
    .line 42
    if-nez v2, :cond_3

    .line 43
    .line 44
    move v2, v1

    .line 45
    goto :goto_3

    .line 46
    :cond_3
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    :goto_3
    add-int/2addr v0, v2

    .line 51
    mul-int/lit8 v0, v0, 0x1f

    .line 52
    .line 53
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->hlsUrl:Ljava/lang/String;

    .line 54
    .line 55
    if-nez p0, :cond_4

    .line 56
    .line 57
    goto :goto_4

    .line 58
    :cond_4
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    :goto_4
    add-int/2addr v0, v1

    .line 63
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->title:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->previewArtwork:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->clipAssets:[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;

    .line 6
    .line 7
    invoke-static {v2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->durationInMilliseconds:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/MovieClip;->hlsUrl:Ljava/lang/String;

    .line 14
    .line 15
    new-instance v4, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v5, "MovieClip(title="

    .line 18
    .line 19
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ", previewArtwork="

    .line 26
    .line 27
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, ", clipAssets="

    .line 34
    .line 35
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v0, ", durationInMilliseconds="

    .line 42
    .line 43
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v0, ", hlsUrl="

    .line 50
    .line 51
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v0, ")"

    .line 55
    .line 56
    invoke-static {v4, p0, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method
