.class public final Lcom/apple/android/music/mediaapi/models/AudioAnalysis;
.super Lcom/apple/android/music/mediaapi/models/MediaEntity;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/AudioAnalysis$$serializer;,
        Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u0000 J2\u00020\u0001:\u0002KJB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u00b5\u0001\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\u0008\u0002\u0010\u001cJ\'\u0010%\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0001\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010\'\u001a\u0004\u0018\u00010&\u00a2\u0006\u0004\u0008\'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010&\u00a2\u0006\u0004\u0008)\u0010(J\u000f\u0010+\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010.\u001a\u0004\u0018\u00010-\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00100\u001a\u0004\u0018\u00010&\u00a2\u0006\u0004\u00080\u0010(J\u000f\u00101\u001a\u0004\u0018\u00010&\u00a2\u0006\u0004\u00081\u0010(J\u000f\u00102\u001a\u0004\u0018\u00010&\u00a2\u0006\u0004\u00082\u0010(J\u000f\u00104\u001a\u0004\u0018\u000103\u00a2\u0006\u0004\u00084\u00105J\u000f\u00107\u001a\u0004\u0018\u000106\u00a2\u0006\u0004\u00087\u00108J\u000f\u0010:\u001a\u0004\u0018\u000109\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010=\u001a\u0004\u0018\u00010<\u00a2\u0006\u0004\u0008=\u0010>J\u000f\u0010?\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008?\u0010@J#\u0010E\u001a\u0004\u0018\u00010D2\u0008\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010C\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008E\u0010FJ\u0011\u0010G\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008G\u0010HJ\u0011\u0010I\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008I\u0010H\u00a8\u0006L"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/AudioAnalysis;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "<init>",
        "()V",
        "",
        "seen0",
        "",
        "id",
        "type",
        "href",
        "next",
        "Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
        "attributes",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "relationships",
        "views",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "meta",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "libraryAttributes",
        "",
        "continuousPlayback",
        "isFromLibrary",
        "searchPrefix",
        "associatedMonth",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/AudioAnalysis;Lek/b;Ldk/e;)V",
        "write$Self",
        "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;",
        "getEnergy",
        "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;",
        "getValence",
        "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;",
        "getLoudness",
        "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;",
        "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;",
        "getBPM",
        "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;",
        "getAcousticness",
        "getDanceability",
        "getMelodicness",
        "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;",
        "getBeats",
        "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;",
        "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Key;",
        "getKey",
        "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Key;",
        "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;",
        "getLoudnessCurve",
        "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;",
        "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;",
        "getFades",
        "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;",
        "getContentType",
        "()I",
        "Landroid/os/Bundle;",
        "extras",
        "shouldMapRelationship",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "toCollectionItemView",
        "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;",
        "getSubtitle",
        "()Ljava/lang/String;",
        "getDescription",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/AudioAnalysis;->Companion:Lcom/apple/android/music/mediaapi/models/AudioAnalysis$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V

    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/AudioAnalysis;Lek/b;Ldk/e;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->write$Self(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lek/b;Ldk/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final getAcousticness()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAcousticness()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final getBPM()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getBpm()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final getBeats()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getBeats()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public getContentType()I
    .locals 1

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    const-string v0, "An operation is not implemented: Not yet implemented"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lai/o;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final getDanceability()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDanceability()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    const-string v0, "An operation is not implemented: Not yet implemented"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lai/o;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final getEnergy()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEnergy()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final getFades()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getFades()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final getKey()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Key;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKey()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Key;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final getLoudness()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLoudness()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final getLoudnessCurve()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLoudnessCurve()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final getMelodicness()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getMelodicness()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public getSubtitle()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    const-string v0, "An operation is not implemented: Not yet implemented"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lai/o;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final getValence()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getValence()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    const-string p1, "An operation is not implemented: Not yet implemented"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lai/o;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method
