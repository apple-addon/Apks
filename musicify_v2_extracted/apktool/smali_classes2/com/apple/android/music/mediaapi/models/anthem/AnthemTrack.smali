.class public final Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack$$serializer;,
        Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000e\u0008\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008BC\u0008\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u0007\u0010\rJ\'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010\u0017\u0012\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001a\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0017\u001a\u0004\u0008\u001d\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0017\u001a\u0004\u0008\u001e\u0010\u0019\u00a8\u0006!"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;",
        "",
        "",
        "catalogId",
        "libraryId",
        "itemUUID",
        "positionUUID",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/lang/String;",
        "getCatalogId",
        "()Ljava/lang/String;",
        "getLibraryId",
        "getLibraryId$annotations",
        "()V",
        "getItemUUID",
        "getPositionUUID",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack$Companion;


# instance fields
.field private final catalogId:Ljava/lang/String;

.field private final itemUUID:Ljava/lang/String;

.field private final libraryId:Ljava/lang/String;

.field private final positionUUID:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V
    .locals 2

    and-int/lit8 p6, p1, 0xd

    const/4 v0, 0x0

    const/16 v1, 0xd

    if-ne v1, p6, :cond_1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->catalogId:Ljava/lang/String;

    and-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->libraryId:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->libraryId:Ljava/lang/String;

    :goto_0
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->itemUUID:Ljava/lang/String;

    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->positionUUID:Ljava/lang/String;

    return-void

    :cond_1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack$$serializer;

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack$$serializer;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v1, p0}, LJi/e;->h(IILdk/e;)V

    throw v0
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "catalogId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->catalogId:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->libraryId:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->itemUUID:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->positionUUID:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic getLibraryId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;Lek/b;Ldk/e;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->catalogId:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {p1, p2, v1, v0}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->libraryId:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-interface {p1, p2, v2, v1, v0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->itemUUID:Ljava/lang/String;

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->positionUUID:Ljava/lang/String;

    .line 26
    .line 27
    const/4 v1, 0x3

    .line 28
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final getCatalogId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->catalogId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemUUID()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->itemUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibraryId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->libraryId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPositionUUID()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;->positionUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
