.class public final Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse$$serializer;,
        Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0015\u0008\u0007\u0018\u0000 82\u00020\u0001:\u000298B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003BE\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000b\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\u0008\u0002\u0010\u0010J\'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J!\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0008j\n\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001b\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ!\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0008j\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`\u001b\u00a2\u0006\u0004\u0008\u001f\u0010\u001dJ\u000f\u0010!\u001a\u0004\u0018\u00010 \u00a2\u0006\u0004\u0008!\u0010\"J!\u0010$\u001a\u0016\u0012\u0004\u0012\u00020#\u0018\u00010\u0008j\n\u0012\u0004\u0012\u00020#\u0018\u0001`\u001b\u00a2\u0006\u0004\u0008$\u0010\u001dJ\u000f\u0010&\u001a\u0004\u0018\u00010%\u00a2\u0006\u0004\u0008&\u0010\'R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0007\u0010(\u0012\u0004\u0008-\u0010\u0003\u001a\u0004\u0008)\u0010*\"\u0004\u0008+\u0010,R<\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u001b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\n\u0010.\u0012\u0004\u00082\u0010\u0003\u001a\u0004\u0008/\u0010\u001d\"\u0004\u00080\u00101R*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u00103\u001a\u0004\u00084\u00105\"\u0004\u00086\u00107\u00a8\u0006:"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "Lcom/apple/android/music/mediaapi/models/anthem/Results;",
        "results",
        "Ljava/util/ArrayList;",
        "Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;",
        "songs",
        "",
        "Lcom/apple/android/music/mediaapi/models/Error;",
        "errors",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILcom/apple/android/music/mediaapi/models/anthem/Results;Ljava/util/ArrayList;[Lcom/apple/android/music/mediaapi/models/Error;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;Lek/b;Ldk/e;)V",
        "write$Self",
        "Lcom/apple/android/music/mediaapi/models/anthem/Operation;",
        "Lkotlin/collections/ArrayList;",
        "getOperations",
        "()Ljava/util/ArrayList;",
        "Lcom/apple/android/music/mediaapi/models/anthem/Edits;",
        "getSuggestionsEdits",
        "",
        "getRationale",
        "()Ljava/lang/String;",
        "Lcom/apple/android/music/mediaapi/models/anthem/Idea;",
        "getPlaylistIdeas",
        "Lcom/apple/android/music/mediaapi/models/anthem/Revision;",
        "getRevision",
        "()Lcom/apple/android/music/mediaapi/models/anthem/Revision;",
        "Lcom/apple/android/music/mediaapi/models/anthem/Results;",
        "getResults",
        "()Lcom/apple/android/music/mediaapi/models/anthem/Results;",
        "setResults",
        "(Lcom/apple/android/music/mediaapi/models/anthem/Results;)V",
        "getResults$annotations",
        "Ljava/util/ArrayList;",
        "getSongs",
        "setSongs",
        "(Ljava/util/ArrayList;)V",
        "getSongs$annotations",
        "[Lcom/apple/android/music/mediaapi/models/Error;",
        "getErrors",
        "()[Lcom/apple/android/music/mediaapi/models/Error;",
        "setErrors",
        "([Lcom/apple/android/music/mediaapi/models/Error;)V",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse$Companion;


# instance fields
.field private errors:[Lcom/apple/android/music/mediaapi/models/Error;

.field private results:Lcom/apple/android/music/mediaapi/models/anthem/Results;

.field private songs:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/e;

    .line 10
    .line 11
    sget-object v2, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack$$serializer;

    .line 12
    .line 13
    invoke-direct {v0, v2}, Lfk/e;-><init>(Lbk/c;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lfk/i0;

    .line 17
    .line 18
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 19
    .line 20
    const-class v4, Lcom/apple/android/music/mediaapi/models/Error;

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    sget-object v4, Lcom/apple/android/music/mediaapi/models/Error$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/Error$$serializer;

    .line 27
    .line 28
    invoke-direct {v2, v3, v4}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 29
    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    new-array v3, v3, [Lbk/c;

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    aput-object v1, v3, v4

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    aput-object v0, v3, v1

    .line 39
    .line 40
    const/4 v0, 0x2

    .line 41
    aput-object v2, v3, v0

    .line 42
    .line 43
    sput-object v3, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->$childSerializers:[Lbk/c;

    .line 44
    .line 45
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/mediaapi/models/anthem/Results;Ljava/util/ArrayList;[Lcom/apple/android/music/mediaapi/models/Error;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p5, p1, 0x1

    const/4 v0, 0x0

    if-nez p5, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->results:Lcom/apple/android/music/mediaapi/models/anthem/Results;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->results:Lcom/apple/android/music/mediaapi/models/anthem/Results;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->songs:Ljava/util/ArrayList;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->songs:Ljava/util/ArrayList;

    :goto_1
    and-int/lit8 p1, p1, 0x4

    if-nez p1, :cond_2

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    return-void

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic getResults$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getSongs$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->results:Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lcom/apple/android/music/mediaapi/models/anthem/Results$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/anthem/Results$$serializer;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->results:Lcom/apple/android/music/mediaapi/models/anthem/Results;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->songs:Ljava/util/ArrayList;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    const/4 v1, 0x1

    .line 34
    aget-object v2, v0, v1

    .line 35
    .line 36
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->songs:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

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
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 56
    .line 57
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    return-void
.end method


# virtual methods
.method public final getErrors()[Lcom/apple/android/music/mediaapi/models/Error;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOperations()Ljava/util/ArrayList;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/anthem/Operation;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->results:Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getEdit()Lcom/apple/android/music/mediaapi/models/anthem/Edit;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/Edit;->getRevision()Lcom/apple/android/music/mediaapi/models/anthem/Revision;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getOperations()Ljava/util/ArrayList;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public final getPlaylistIdeas()Ljava/util/ArrayList;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/anthem/Idea;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->results:Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getIdeas()Ljava/util/ArrayList;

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

.method public final getRationale()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->results:Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getEdit()Lcom/apple/android/music/mediaapi/models/anthem/Edit;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/Edit;->getRationale()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final getResults()Lcom/apple/android/music/mediaapi/models/anthem/Results;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->results:Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRevision()Lcom/apple/android/music/mediaapi/models/anthem/Revision;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->results:Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getEdit()Lcom/apple/android/music/mediaapi/models/anthem/Edit;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/Edit;->getRevision()Lcom/apple/android/music/mediaapi/models/anthem/Revision;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getSuggestionsEdits()Ljava/util/ArrayList;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x1

    .line 28
    xor-int/2addr v1, v2

    .line 29
    if-ne v1, v2, :cond_1

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getSuggestedEdits()Ljava/util/ArrayList;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    xor-int/2addr v1, v2

    .line 44
    if-ne v1, v2, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getSuggestionsEdits()Ljava/util/ArrayList;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->setSuggestedEdits(Ljava/util/ArrayList;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getRationale()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-lez v1, :cond_2

    .line 64
    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->getRationale()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, p0}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->setRationale(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    if-eqz v0, :cond_3

    .line 78
    .line 79
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/Revision;->getRationale()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    :cond_3
    return-object v0
.end method

.method public final getSongs()Ljava/util/ArrayList;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->songs:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSuggestionsEdits()Ljava/util/ArrayList;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/anthem/Edits;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->results:Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/Results;->getWith()Lcom/apple/android/music/mediaapi/models/anthem/With;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/With;->getSuggestedEdits()Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;->getEdits()Ljava/util/ArrayList;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public final setErrors([Lcom/apple/android/music/mediaapi/models/Error;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 2
    .line 3
    return-void
.end method

.method public final setResults(Lcom/apple/android/music/mediaapi/models/anthem/Results;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->results:Lcom/apple/android/music/mediaapi/models/anthem/Results;

    .line 2
    .line 3
    return-void
.end method

.method public final setSongs(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemResponse;->songs:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method
