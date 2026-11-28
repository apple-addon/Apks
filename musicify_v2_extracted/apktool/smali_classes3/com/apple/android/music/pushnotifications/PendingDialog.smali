.class public final Lcom/apple/android/music/pushnotifications/PendingDialog;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/pushnotifications/PendingDialog$$serializer;,
        Lcom/apple/android/music/pushnotifications/PendingDialog$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0011\u0008\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u001b\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007B5\u0008\u0010\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u0006\u0010\rJ\'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0083\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u001e\u0012\u0004\u0008\u001f\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010!\u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/android/music/pushnotifications/PendingDialog;",
        "",
        "",
        "pushType",
        "Lcom/apple/android/music/model/notifications/Payload;",
        "payload",
        "<init>",
        "(ILcom/apple/android/music/model/notifications/Payload;)V",
        "seen0",
        "",
        "timestamp",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IILcom/apple/android/music/model/notifications/Payload;JLfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$app_fuseRelease",
        "(Lcom/apple/android/music/pushnotifications/PendingDialog;Lek/b;Ldk/e;)V",
        "write$Self",
        "getPushType",
        "()I",
        "getTimestamp",
        "()J",
        "getPayload",
        "()Lcom/apple/android/music/model/notifications/Payload;",
        "I",
        "Lcom/apple/android/music/model/notifications/Payload;",
        "getPayload$annotations",
        "()V",
        "J",
        "Companion",
        "$serializer",
        "app_fuseRelease"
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

.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/pushnotifications/PendingDialog$Companion;


# instance fields
.field private final payload:Lcom/apple/android/music/model/notifications/Payload;

.field private final pushType:I

.field private final timestamp:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Lcom/apple/android/music/pushnotifications/PendingDialog$Companion;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v1, v2}, Lcom/apple/android/music/pushnotifications/PendingDialog$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 6
    .line 7
    .line 8
    sput-object v1, Lcom/apple/android/music/pushnotifications/PendingDialog;->Companion:Lcom/apple/android/music/pushnotifications/PendingDialog$Companion;

    .line 9
    .line 10
    const/16 v1, 0x8

    .line 11
    .line 12
    sput v1, Lcom/apple/android/music/pushnotifications/PendingDialog;->$stable:I

    .line 13
    .line 14
    new-instance v1, Lbk/f;

    .line 15
    .line 16
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 17
    .line 18
    const-class v4, Lcom/apple/android/music/model/notifications/Payload;

    .line 19
    .line 20
    invoke-virtual {v3, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    new-array v4, v0, [Ljava/lang/annotation/Annotation;

    .line 25
    .line 26
    invoke-direct {v1, v3, v4}, Lbk/f;-><init>(Lvi/d;[Ljava/lang/annotation/Annotation;)V

    .line 27
    .line 28
    .line 29
    const/4 v3, 0x3

    .line 30
    new-array v3, v3, [Lbk/c;

    .line 31
    .line 32
    aput-object v2, v3, v0

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    aput-object v1, v3, v0

    .line 36
    .line 37
    const/4 v0, 0x2

    .line 38
    aput-object v2, v3, v0

    .line 39
    .line 40
    sput-object v3, Lcom/apple/android/music/pushnotifications/PendingDialog;->$childSerializers:[Lbk/c;

    .line 41
    .line 42
    return-void
.end method

.method public synthetic constructor <init>(IILcom/apple/android/music/model/notifications/Payload;JLfk/k0;)V
    .locals 1

    and-int/lit8 p6, p1, 0x2

    const/4 v0, 0x2

    if-ne v0, p6, :cond_2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p6, p1, 0x1

    if-nez p6, :cond_0

    const/4 p2, -0x1

    :cond_0
    iput p2, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->pushType:I

    iput-object p3, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->payload:Lcom/apple/android/music/model/notifications/Payload;

    and-int/lit8 p1, p1, 0x4

    if-nez p1, :cond_1

    .line 2
    new-instance p1, Ljava/util/Date;

    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    move-result-wide p1

    .line 3
    iput-wide p1, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->timestamp:J

    return-void

    :cond_1
    iput-wide p4, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->timestamp:J

    return-void

    :cond_2
    sget-object p0, Lcom/apple/android/music/pushnotifications/PendingDialog$$serializer;->INSTANCE:Lcom/apple/android/music/pushnotifications/PendingDialog$$serializer;

    invoke-virtual {p0}, Lcom/apple/android/music/pushnotifications/PendingDialog$$serializer;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v0, p0}, LJi/e;->h(IILdk/e;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(ILcom/apple/android/music/model/notifications/Payload;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput p1, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->pushType:I

    .line 6
    iput-object p2, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->payload:Lcom/apple/android/music/model/notifications/Payload;

    .line 7
    new-instance p1, Ljava/util/Date;

    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    move-result-wide p1

    iput-wide p1, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->timestamp:J

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/model/notifications/Payload;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    const/4 p1, -0x1

    .line 8
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/pushnotifications/PendingDialog;-><init>(ILcom/apple/android/music/model/notifications/Payload;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/pushnotifications/PendingDialog;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method private static synthetic getPayload$annotations()V
    .locals 0
    .annotation runtime Lbk/e;
    .end annotation

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$app_fuseRelease(Lcom/apple/android/music/pushnotifications/PendingDialog;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/pushnotifications/PendingDialog;->$childSerializers:[Lbk/c;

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
    iget v1, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->pushType:I

    .line 11
    .line 12
    const/4 v2, -0x1

    .line 13
    if-eq v1, v2, :cond_1

    .line 14
    .line 15
    :goto_0
    iget v1, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->pushType:I

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-interface {p1, v2, v1, p2}, Lek/b;->Y(IILdk/e;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    const/4 v1, 0x1

    .line 22
    aget-object v0, v0, v1

    .line 23
    .line 24
    iget-object v2, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->payload:Lcom/apple/android/music/model/notifications/Payload;

    .line 25
    .line 26
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    iget-wide v0, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->timestamp:J

    .line 37
    .line 38
    new-instance v2, Ljava/util/Date;

    .line 39
    .line 40
    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/util/Date;->getTime()J

    .line 44
    .line 45
    .line 46
    move-result-wide v2

    .line 47
    cmp-long v0, v0, v2

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    :goto_1
    iget-wide v0, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->timestamp:J

    .line 52
    .line 53
    const/4 p0, 0x2

    .line 54
    invoke-interface {p1, p2, p0, v0, v1}, Lek/b;->S(Ldk/e;IJ)V

    .line 55
    .line 56
    .line 57
    :cond_3
    return-void
.end method


# virtual methods
.method public final getPayload()Lcom/apple/android/music/model/notifications/Payload;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->payload:Lcom/apple/android/music/model/notifications/Payload;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPushType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->pushType:I

    .line 2
    .line 3
    return p0
.end method

.method public final getTimestamp()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/pushnotifications/PendingDialog;->timestamp:J

    .line 2
    .line 3
    return-wide v0
.end method
