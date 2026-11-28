.class public final Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;
.super Lcom/apple/android/music/mediaapi/models/anthem/Operation;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$$serializer;,
        Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0013\u0008\u0087\u0008\u0018\u0000 >2\u00020\u0001:\u0002?>B[\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u000c\u0010\rBq\u0008\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u000c\u0010\u0012J\'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008!\u0010\u001fJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\"\u0010\u001fJ\u0010\u0010#\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008%\u0010\u001fJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008&\u0010\u001fJn\u0010\'\u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00042\u0008\u0008\u0002\u0010\t\u001a\u00020\u00022\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u00c6\u0001\u00a2\u0006\u0004\u0008\'\u0010(J\u0010\u0010)\u001a\u00020\u0004H\u00d6\u0001\u00a2\u0006\u0004\u0008)\u0010\u001fJ\u0010\u0010*\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008*\u0010$J\u001a\u0010.\u001a\u00020-2\u0008\u0010,\u001a\u0004\u0018\u00010+H\u00d6\u0003\u00a2\u0006\u0004\u0008.\u0010/R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u00100\u001a\u0004\u00081\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u00102\u001a\u0004\u00083\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u00102\u001a\u0004\u00084\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u00102\u001a\u0004\u00085\u0010\u001fR\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u00102\u001a\u0004\u00086\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u00107\u001a\u0004\u00088\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u00102\u001a\u0004\u00089\u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u00102\u001a\u0004\u0008:\u0010\u001fR \u0010\u000f\u001a\u00020\u00028\u0016X\u0097\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000f\u00107\u0012\u0004\u0008<\u0010=\u001a\u0004\u0008;\u0010$\u00a8\u0006@"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;",
        "Lcom/apple/android/music/mediaapi/models/anthem/Operation;",
        "",
        "contentType",
        "",
        "catalogId",
        "cloudID",
        "itemUUID",
        "positionUUID",
        "positionType",
        "insertUUID",
        "type",
        "<init>",
        "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V",
        "seen0",
        "action",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;Lek/b;Ldk/e;)V",
        "write$Self",
        "component1",
        "()Ljava/lang/Integer;",
        "component2",
        "()Ljava/lang/String;",
        "component3",
        "component4",
        "component5",
        "component6",
        "()I",
        "component7",
        "component8",
        "copy",
        "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;",
        "toString",
        "hashCode",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Ljava/lang/Integer;",
        "getContentType",
        "Ljava/lang/String;",
        "getCatalogId",
        "getCloudID",
        "getItemUUID",
        "getPositionUUID",
        "I",
        "getPositionType",
        "getInsertUUID",
        "getType",
        "getAction",
        "getAction$annotations",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$Companion;


# instance fields
.field private final action:I

.field private final catalogId:Ljava/lang/String;

.field private final cloudID:Ljava/lang/String;

.field private final contentType:Ljava/lang/Integer;

.field private final insertUUID:Ljava/lang/String;

.field private final itemUUID:Ljava/lang/String;

.field private final positionType:I

.field private final positionUUID:Ljava/lang/String;

.field private final type:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILfk/k0;)V
    .locals 2

    and-int/lit16 p11, p1, 0xba

    const/4 v0, 0x0

    const/16 v1, 0xba

    if-ne v1, p11, :cond_4

    .line 1
    invoke-direct {p0, v0}, Lcom/apple/android/music/mediaapi/models/anthem/Operation;-><init>(Lkotlin/jvm/internal/g;)V

    and-int/lit8 p11, p1, 0x1

    if-nez p11, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->contentType:Ljava/lang/Integer;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->contentType:Ljava/lang/Integer;

    :goto_0
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->catalogId:Ljava/lang/String;

    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->cloudID:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->cloudID:Ljava/lang/String;

    :goto_1
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->itemUUID:Ljava/lang/String;

    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionUUID:Ljava/lang/String;

    iput p7, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionType:I

    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_2

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->insertUUID:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->insertUUID:Ljava/lang/String;

    :goto_2
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->type:Ljava/lang/String;

    and-int/lit16 p1, p1, 0x100

    if-nez p1, :cond_3

    .line 2
    sget-object p1, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->ADD:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->getActionType()I

    move-result p1

    .line 3
    iput p1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->action:I

    return-void

    :cond_3
    iput p10, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->action:I

    return-void

    :cond_4
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$$serializer;

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$$serializer;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v1, p0}, LJi/e;->h(IILdk/e;)V

    throw v0
.end method

.method public constructor <init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, v0}, Lcom/apple/android/music/mediaapi/models/anthem/Operation;-><init>(Lkotlin/jvm/internal/g;)V

    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->contentType:Ljava/lang/Integer;

    .line 7
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->catalogId:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->cloudID:Ljava/lang/String;

    .line 9
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->itemUUID:Ljava/lang/String;

    .line 10
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionUUID:Ljava/lang/String;

    .line 11
    iput p6, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionType:I

    .line 12
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->insertUUID:Ljava/lang/String;

    .line 13
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->type:Ljava/lang/String;

    .line 14
    sget-object p1, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->ADD:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->getActionType()I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->action:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p10, p9, 0x1

    const/4 v0, 0x0

    if-eqz p10, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p10, p9, 0x4

    if-eqz p10, :cond_1

    move-object p3, v0

    :cond_1
    and-int/lit8 p9, p9, 0x40

    if-eqz p9, :cond_2

    move-object p7, v0

    .line 4
    :cond_2
    invoke-direct/range {p0 .. p8}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;
    .locals 0

    .line 1
    and-int/lit8 p10, p9, 0x1

    .line 2
    .line 3
    if-eqz p10, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->contentType:Ljava/lang/Integer;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p10, p9, 0x2

    .line 8
    .line 9
    if-eqz p10, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->catalogId:Ljava/lang/String;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p10, p9, 0x4

    .line 14
    .line 15
    if-eqz p10, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->cloudID:Ljava/lang/String;

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p10, p9, 0x8

    .line 20
    .line 21
    if-eqz p10, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->itemUUID:Ljava/lang/String;

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p10, p9, 0x10

    .line 26
    .line 27
    if-eqz p10, :cond_4

    .line 28
    .line 29
    iget-object p5, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionUUID:Ljava/lang/String;

    .line 30
    .line 31
    :cond_4
    and-int/lit8 p10, p9, 0x20

    .line 32
    .line 33
    if-eqz p10, :cond_5

    .line 34
    .line 35
    iget p6, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionType:I

    .line 36
    .line 37
    :cond_5
    and-int/lit8 p10, p9, 0x40

    .line 38
    .line 39
    if-eqz p10, :cond_6

    .line 40
    .line 41
    iget-object p7, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->insertUUID:Ljava/lang/String;

    .line 42
    .line 43
    :cond_6
    and-int/lit16 p9, p9, 0x80

    .line 44
    .line 45
    if-eqz p9, :cond_7

    .line 46
    .line 47
    iget-object p8, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->type:Ljava/lang/String;

    .line 48
    .line 49
    :cond_7
    move-object p9, p7

    .line 50
    move-object p10, p8

    .line 51
    move-object p7, p5

    .line 52
    move p8, p6

    .line 53
    move-object p5, p3

    .line 54
    move-object p6, p4

    .line 55
    move-object p3, p1

    .line 56
    move-object p4, p2

    .line 57
    move-object p2, p0

    .line 58
    invoke-virtual/range {p2 .. p10}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->copy(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method

.method public static synthetic getAction$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;Lek/b;Ldk/e;)V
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
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->contentType:Ljava/lang/Integer;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->contentType:Ljava/lang/Integer;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->catalogId:Ljava/lang/String;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->cloudID:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->cloudID:Ljava/lang/String;

    .line 40
    .line 41
    const/4 v2, 0x2

    .line 42
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->itemUUID:Ljava/lang/String;

    .line 46
    .line 47
    const/4 v2, 0x3

    .line 48
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionUUID:Ljava/lang/String;

    .line 52
    .line 53
    const/4 v2, 0x4

    .line 54
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    const/4 v1, 0x5

    .line 58
    iget v2, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionType:I

    .line 59
    .line 60
    invoke-interface {p1, v1, v2, p2}, Lek/b;->Y(IILdk/e;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_4

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->insertUUID:Ljava/lang/String;

    .line 71
    .line 72
    if-eqz v1, :cond_5

    .line 73
    .line 74
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->insertUUID:Ljava/lang/String;

    .line 75
    .line 76
    const/4 v2, 0x6

    .line 77
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->type:Ljava/lang/String;

    .line 81
    .line 82
    const/4 v2, 0x7

    .line 83
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    const/16 v0, 0x8

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->getAction()I

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    invoke-interface {p1, v0, p0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->contentType:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->catalogId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->cloudID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->itemUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionType:I

    .line 2
    .line 3
    return p0
.end method

.method public final component7()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->insertUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component8()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p8}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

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
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;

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
    check-cast p1, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->contentType:Ljava/lang/Integer;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->contentType:Ljava/lang/Integer;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->catalogId:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->catalogId:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->cloudID:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->cloudID:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->itemUUID:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->itemUUID:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionUUID:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionUUID:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    iget v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionType:I

    .line 69
    .line 70
    iget v3, p1, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionType:I

    .line 71
    .line 72
    if-eq v1, v3, :cond_7

    .line 73
    .line 74
    return v2

    .line 75
    :cond_7
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->insertUUID:Ljava/lang/String;

    .line 76
    .line 77
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->insertUUID:Ljava/lang/String;

    .line 78
    .line 79
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_8

    .line 84
    .line 85
    return v2

    .line 86
    :cond_8
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->type:Ljava/lang/String;

    .line 87
    .line 88
    iget-object p1, p1, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->type:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    if-nez p0, :cond_9

    .line 95
    .line 96
    return v2

    .line 97
    :cond_9
    return v0
.end method

.method public getAction()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->action:I

    .line 2
    .line 3
    return p0
.end method

.method public final getCatalogId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->catalogId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCloudID()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->cloudID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getContentType()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->contentType:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInsertUUID()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->insertUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemUUID()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->itemUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPositionType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionType:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPositionUUID()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->contentType:Ljava/lang/Integer;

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
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    const/16 v2, 0x1f

    .line 13
    .line 14
    mul-int/2addr v0, v2

    .line 15
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->catalogId:Ljava/lang/String;

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    move v3, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    :goto_1
    add-int/2addr v0, v3

    .line 26
    mul-int/2addr v0, v2

    .line 27
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->cloudID:Ljava/lang/String;

    .line 28
    .line 29
    if-nez v3, :cond_2

    .line 30
    .line 31
    move v3, v1

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    :goto_2
    add-int/2addr v0, v3

    .line 38
    mul-int/2addr v0, v2

    .line 39
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->itemUUID:Ljava/lang/String;

    .line 40
    .line 41
    if-nez v3, :cond_3

    .line 42
    .line 43
    move v3, v1

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    :goto_3
    add-int/2addr v0, v3

    .line 50
    mul-int/2addr v0, v2

    .line 51
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionUUID:Ljava/lang/String;

    .line 52
    .line 53
    if-nez v3, :cond_4

    .line 54
    .line 55
    move v3, v1

    .line 56
    goto :goto_4

    .line 57
    :cond_4
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    :goto_4
    add-int/2addr v0, v3

    .line 62
    mul-int/2addr v0, v2

    .line 63
    iget v3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionType:I

    .line 64
    .line 65
    invoke-static {v3, v0, v2}, LI/W;->a(III)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->insertUUID:Ljava/lang/String;

    .line 70
    .line 71
    if-nez v3, :cond_5

    .line 72
    .line 73
    move v3, v1

    .line 74
    goto :goto_5

    .line 75
    :cond_5
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    :goto_5
    add-int/2addr v0, v3

    .line 80
    mul-int/2addr v0, v2

    .line 81
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->type:Ljava/lang/String;

    .line 82
    .line 83
    if-nez p0, :cond_6

    .line 84
    .line 85
    goto :goto_6

    .line 86
    :cond_6
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    :goto_6
    add-int/2addr v0, v1

    .line 91
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->contentType:Ljava/lang/Integer;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->catalogId:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->cloudID:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->itemUUID:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionUUID:Ljava/lang/String;

    .line 10
    .line 11
    iget v5, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->positionType:I

    .line 12
    .line 13
    iget-object v6, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->insertUUID:Ljava/lang/String;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->type:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v7, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v8, "AddOperation(contentType="

    .line 20
    .line 21
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, ", catalogId="

    .line 28
    .line 29
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, ", cloudID="

    .line 36
    .line 37
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v0, ", itemUUID="

    .line 41
    .line 42
    const-string v1, ", positionUUID="

    .line 43
    .line 44
    invoke-static {v7, v2, v0, v3, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const-string v0, ", positionType="

    .line 48
    .line 49
    const-string v1, ", insertUUID="

    .line 50
    .line 51
    invoke-static {v7, v4, v0, v5, v1}, LJ3/B;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v0, ", type="

    .line 55
    .line 56
    const-string v1, ")"

    .line 57
    .line 58
    invoke-static {v7, v6, v0, p0, v1}, LI3/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method
