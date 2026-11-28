.class public final Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;
.super Lcom/apple/android/music/mediaapi/models/anthem/Operation;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation$$serializer;,
        Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000e\u0008\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB\u0017\u0012\u000e\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B3\u0008\u0010\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u0005\u0010\u000cJ\'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R \u0010\t\u001a\u00020\u00078\u0016X\u0097\u0004\u00a2\u0006\u0012\n\u0004\u0008\t\u0010\u0019\u0012\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001a\u0010\u001b\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;",
        "Lcom/apple/android/music/mediaapi/models/anthem/Operation;",
        "",
        "",
        "idsList",
        "<init>",
        "(Ljava/util/List;)V",
        "",
        "seen0",
        "action",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/util/List;ILfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/util/List;",
        "getIdsList",
        "()Ljava/util/List;",
        "I",
        "getAction",
        "()I",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation$Companion;


# instance fields
.field private final action:I

.field private final idsList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/e;

    .line 10
    .line 11
    sget-object v2, Lfk/o0;->a:Lfk/o0;

    .line 12
    .line 13
    invoke-direct {v0, v2}, Lfk/e;-><init>(Lbk/c;)V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    new-array v2, v2, [Lbk/c;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    aput-object v0, v2, v3

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    aput-object v1, v2, v0

    .line 24
    .line 25
    sput-object v2, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->$childSerializers:[Lbk/c;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;-><init>(Ljava/util/List;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/util/List;ILfk/k0;)V
    .locals 0

    const/4 p4, 0x0

    .line 2
    invoke-direct {p0, p4}, Lcom/apple/android/music/mediaapi/models/anthem/Operation;-><init>(Lkotlin/jvm/internal/g;)V

    and-int/lit8 p4, p1, 0x1

    if-nez p4, :cond_0

    .line 3
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 4
    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->idsList:Ljava/util/List;

    and-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_1

    .line 5
    sget-object p1, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->REMOVE_ALL:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->getActionType()I

    move-result p1

    .line 6
    iput p1, p0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->action:I

    return-void

    :cond_1
    iput p3, p0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->action:I

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "idsList"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 8
    invoke-direct {p0, v0}, Lcom/apple/android/music/mediaapi/models/anthem/Operation;-><init>(Lkotlin/jvm/internal/g;)V

    .line 9
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->idsList:Ljava/util/List;

    .line 10
    sget-object p1, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->REMOVE_ALL:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->getActionType()I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->action:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 7
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;-><init>(Ljava/util/List;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic getAction$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;Lek/b;Ldk/e;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->idsList:Ljava/util/List;

    .line 11
    .line 12
    new-instance v2, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    :goto_0
    const/4 v1, 0x0

    .line 24
    aget-object v0, v0, v1

    .line 25
    .line 26
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->idsList:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->v(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    const/4 v0, 0x1

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->getAction()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-interface {p1, v0, p0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public getAction()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->action:I

    .line 2
    .line 3
    return p0
.end method

.method public final getIdsList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->idsList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
