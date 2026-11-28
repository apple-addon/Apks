.class public Lcom/apple/android/music/model/notifications/Payload;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/notifications/Payload$$serializer;,
        Lcom/apple/android/music/model/notifications/Payload$Companion;,
        Lcom/apple/android/music/model/notifications/Payload$NotificationType;,
        Lcom/apple/android/music/model/notifications/Payload$PayloadType;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008$\u0008\u0017\u0018\u0000 A2\u00020\u0001:\u0004BCDAB\u0099\u0001\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c\u0012\u0010\u0008\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0016\u0008\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0011\u0012\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017B\u0097\u0001\u0008\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0011\u0012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\u0008\u0016\u0010\u001bJ\'\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0007\u00a2\u0006\u0004\u0008\"\u0010#J\r\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u0008$\u0010%J\r\u0010&\u001a\u00020\u000c\u00a2\u0006\u0004\u0008&\u0010\'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010(\u001a\u0004\u0008)\u0010*R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010,\u001a\u0004\u0008-\u0010.R\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010,\u001a\u0004\u0008/\u0010.R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010,\u001a\u0004\u00080\u0010.R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000b\u00101\u0012\u0004\u00084\u00105\u001a\u0004\u00082\u00103R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u00106R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u00107\u001a\u0004\u00088\u00109R%\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010:\u001a\u0004\u0008;\u0010<R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010,\u001a\u0004\u0008=\u0010.R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010>\u001a\u0004\u0008?\u0010@\u00a8\u0006E"
    }
    d2 = {
        "Lcom/apple/android/music/model/notifications/Payload;",
        "",
        "",
        "version",
        "Lcom/apple/android/music/model/notifications/Payload$NotificationType;",
        "category",
        "",
        "title",
        "text",
        "artworkUrl",
        "Lgk/l;",
        "notificationMetrics",
        "",
        "isExplicit",
        "",
        "Lcom/apple/android/music/model/notifications/Button;",
        "buttons",
        "Ljava/util/HashMap;",
        "additionalProperties",
        "notAfter",
        "Lcom/apple/android/music/model/notifications/Payload$PayloadType;",
        "payloadType",
        "<init>",
        "(ILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self",
        "(Lcom/apple/android/music/model/notifications/Payload;Lek/b;Ldk/e;)V",
        "getCategory",
        "()Lcom/apple/android/music/model/notifications/Payload$NotificationType;",
        "getIsExplicit",
        "()Z",
        "I",
        "getVersion",
        "()I",
        "Lcom/apple/android/music/model/notifications/Payload$NotificationType;",
        "Ljava/lang/String;",
        "getTitle",
        "()Ljava/lang/String;",
        "getText",
        "getArtworkUrl",
        "Lgk/l;",
        "getNotificationMetrics",
        "()Lgk/l;",
        "getNotificationMetrics$annotations",
        "()V",
        "Z",
        "Ljava/util/List;",
        "getButtons",
        "()Ljava/util/List;",
        "Ljava/util/HashMap;",
        "getAdditionalProperties",
        "()Ljava/util/HashMap;",
        "getNotAfter",
        "Lcom/apple/android/music/model/notifications/Payload$PayloadType;",
        "getPayloadType",
        "()Lcom/apple/android/music/model/notifications/Payload$PayloadType;",
        "Companion",
        "NotificationType",
        "PayloadType",
        "$serializer",
        "SV_DataModel_release"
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

.field public static final Companion:Lcom/apple/android/music/model/notifications/Payload$Companion;


# instance fields
.field private final additionalProperties:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final artworkUrl:Ljava/lang/String;

.field private final buttons:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/notifications/Button;",
            ">;"
        }
    .end annotation
.end field

.field private final category:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

.field private final isExplicit:Z

.field private final notAfter:Ljava/lang/String;

.field private final notificationMetrics:Lgk/l;

.field private final payloadType:Lcom/apple/android/music/model/notifications/Payload$PayloadType;

.field private final text:Ljava/lang/String;

.field private final title:Ljava/lang/String;

.field private final version:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/model/notifications/Payload$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/model/notifications/Payload$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/model/notifications/Payload;->Companion:Lcom/apple/android/music/model/notifications/Payload$Companion;

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/model/notifications/Payload$NotificationType;->Companion:Lcom/apple/android/music/model/notifications/Payload$NotificationType$Companion;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/Payload$NotificationType$Companion;->serializer()Lbk/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v2, Lfk/e;

    .line 16
    .line 17
    sget-object v3, Lcom/apple/android/music/model/notifications/Button$$serializer;->INSTANCE:Lcom/apple/android/music/model/notifications/Button$$serializer;

    .line 18
    .line 19
    invoke-direct {v2, v3}, Lfk/e;-><init>(Lbk/c;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lfk/E;

    .line 23
    .line 24
    sget-object v4, Lfk/o0;->a:Lfk/o0;

    .line 25
    .line 26
    invoke-direct {v3, v4, v4}, Lfk/E;-><init>(Lbk/c;Lbk/c;)V

    .line 27
    .line 28
    .line 29
    sget-object v4, Lcom/apple/android/music/model/notifications/Payload$PayloadType;->Companion:Lcom/apple/android/music/model/notifications/Payload$PayloadType$Companion;

    .line 30
    .line 31
    invoke-virtual {v4}, Lcom/apple/android/music/model/notifications/Payload$PayloadType$Companion;->serializer()Lbk/c;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    const/16 v5, 0xb

    .line 36
    .line 37
    new-array v5, v5, [Lbk/c;

    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    aput-object v1, v5, v6

    .line 41
    .line 42
    const/4 v6, 0x1

    .line 43
    aput-object v0, v5, v6

    .line 44
    .line 45
    const/4 v0, 0x2

    .line 46
    aput-object v1, v5, v0

    .line 47
    .line 48
    const/4 v0, 0x3

    .line 49
    aput-object v1, v5, v0

    .line 50
    .line 51
    const/4 v0, 0x4

    .line 52
    aput-object v1, v5, v0

    .line 53
    .line 54
    const/4 v0, 0x5

    .line 55
    aput-object v1, v5, v0

    .line 56
    .line 57
    const/4 v0, 0x6

    .line 58
    aput-object v1, v5, v0

    .line 59
    .line 60
    const/4 v0, 0x7

    .line 61
    aput-object v2, v5, v0

    .line 62
    .line 63
    const/16 v0, 0x8

    .line 64
    .line 65
    aput-object v3, v5, v0

    .line 66
    .line 67
    const/16 v0, 0x9

    .line 68
    .line 69
    aput-object v1, v5, v0

    .line 70
    .line 71
    const/16 v0, 0xa

    .line 72
    .line 73
    aput-object v4, v5, v0

    .line 74
    .line 75
    sput-object v5, Lcom/apple/android/music/model/notifications/Payload;->$childSerializers:[Lbk/c;

    .line 76
    .line 77
    return-void
.end method

.method public constructor <init>()V
    .locals 14

    .line 1
    const/16 v12, 0x7ff

    const/4 v13, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v13}, Lcom/apple/android/music/model/notifications/Payload;-><init>(ILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(IILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p13, p1, 0x1

    const/4 v0, 0x0

    if-nez p13, :cond_0

    iput v0, p0, Lcom/apple/android/music/model/notifications/Payload;->version:I

    goto :goto_0

    :cond_0
    iput p2, p0, Lcom/apple/android/music/model/notifications/Payload;->version:I

    :goto_0
    and-int/lit8 p2, p1, 0x2

    const/4 p13, 0x0

    if-nez p2, :cond_1

    iput-object p13, p0, Lcom/apple/android/music/model/notifications/Payload;->category:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/model/notifications/Payload;->category:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object p13, p0, Lcom/apple/android/music/model/notifications/Payload;->title:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/model/notifications/Payload;->title:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object p13, p0, Lcom/apple/android/music/model/notifications/Payload;->text:Ljava/lang/String;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/model/notifications/Payload;->text:Ljava/lang/String;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object p13, p0, Lcom/apple/android/music/model/notifications/Payload;->artworkUrl:Ljava/lang/String;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/model/notifications/Payload;->artworkUrl:Ljava/lang/String;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object p13, p0, Lcom/apple/android/music/model/notifications/Payload;->notificationMetrics:Lgk/l;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/model/notifications/Payload;->notificationMetrics:Lgk/l;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-boolean v0, p0, Lcom/apple/android/music/model/notifications/Payload;->isExplicit:Z

    goto :goto_6

    :cond_6
    iput-boolean p8, p0, Lcom/apple/android/music/model/notifications/Payload;->isExplicit:Z

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object p13, p0, Lcom/apple/android/music/model/notifications/Payload;->buttons:Ljava/util/List;

    goto :goto_7

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/model/notifications/Payload;->buttons:Ljava/util/List;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object p13, p0, Lcom/apple/android/music/model/notifications/Payload;->additionalProperties:Ljava/util/HashMap;

    goto :goto_8

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/model/notifications/Payload;->additionalProperties:Ljava/util/HashMap;

    :goto_8
    and-int/lit16 p2, p1, 0x200

    if-nez p2, :cond_9

    iput-object p13, p0, Lcom/apple/android/music/model/notifications/Payload;->notAfter:Ljava/lang/String;

    goto :goto_9

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/model/notifications/Payload;->notAfter:Ljava/lang/String;

    :goto_9
    and-int/lit16 p1, p1, 0x400

    if-nez p1, :cond_a

    iput-object p13, p0, Lcom/apple/android/music/model/notifications/Payload;->payloadType:Lcom/apple/android/music/model/notifications/Payload$PayloadType;

    return-void

    :cond_a
    iput-object p12, p0, Lcom/apple/android/music/model/notifications/Payload;->payloadType:Lcom/apple/android/music/model/notifications/Payload$PayloadType;

    return-void
.end method

.method public constructor <init>(ILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/apple/android/music/model/notifications/Payload$NotificationType;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lgk/l;",
            "Z",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/notifications/Button;",
            ">;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/notifications/Payload$PayloadType;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/apple/android/music/model/notifications/Payload;->version:I

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/model/notifications/Payload;->category:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/model/notifications/Payload;->title:Ljava/lang/String;

    .line 7
    iput-object p4, p0, Lcom/apple/android/music/model/notifications/Payload;->text:Ljava/lang/String;

    .line 8
    iput-object p5, p0, Lcom/apple/android/music/model/notifications/Payload;->artworkUrl:Ljava/lang/String;

    .line 9
    iput-object p6, p0, Lcom/apple/android/music/model/notifications/Payload;->notificationMetrics:Lgk/l;

    .line 10
    iput-boolean p7, p0, Lcom/apple/android/music/model/notifications/Payload;->isExplicit:Z

    .line 11
    iput-object p8, p0, Lcom/apple/android/music/model/notifications/Payload;->buttons:Ljava/util/List;

    .line 12
    iput-object p9, p0, Lcom/apple/android/music/model/notifications/Payload;->additionalProperties:Ljava/util/HashMap;

    .line 13
    iput-object p10, p0, Lcom/apple/android/music/model/notifications/Payload;->notAfter:Ljava/lang/String;

    .line 14
    iput-object p11, p0, Lcom/apple/android/music/model/notifications/Payload;->payloadType:Lcom/apple/android/music/model/notifications/Payload$PayloadType;

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;ILkotlin/jvm/internal/g;)V
    .locals 2

    and-int/lit8 p13, p12, 0x1

    const/4 v0, 0x0

    if-eqz p13, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p13, p12, 0x2

    const/4 v1, 0x0

    if-eqz p13, :cond_1

    move-object p2, v1

    :cond_1
    and-int/lit8 p13, p12, 0x4

    if-eqz p13, :cond_2

    move-object p3, v1

    :cond_2
    and-int/lit8 p13, p12, 0x8

    if-eqz p13, :cond_3

    move-object p4, v1

    :cond_3
    and-int/lit8 p13, p12, 0x10

    if-eqz p13, :cond_4

    move-object p5, v1

    :cond_4
    and-int/lit8 p13, p12, 0x20

    if-eqz p13, :cond_5

    move-object p6, v1

    :cond_5
    and-int/lit8 p13, p12, 0x40

    if-eqz p13, :cond_6

    move p7, v0

    :cond_6
    and-int/lit16 p13, p12, 0x80

    if-eqz p13, :cond_7

    move-object p8, v1

    :cond_7
    and-int/lit16 p13, p12, 0x100

    if-eqz p13, :cond_8

    move-object p9, v1

    :cond_8
    and-int/lit16 p13, p12, 0x200

    if-eqz p13, :cond_9

    move-object p10, v1

    :cond_9
    and-int/lit16 p12, p12, 0x400

    if-eqz p12, :cond_a

    move-object p11, v1

    .line 15
    :cond_a
    invoke-direct/range {p0 .. p11}, Lcom/apple/android/music/model/notifications/Payload;-><init>(ILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/Payload;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic getNotificationMetrics$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self(Lcom/apple/android/music/model/notifications/Payload;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/Payload;->$childSerializers:[Lbk/c;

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
    iget v1, p0, Lcom/apple/android/music/model/notifications/Payload;->version:I

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    iget v1, p0, Lcom/apple/android/music/model/notifications/Payload;->version:I

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-interface {p1, v2, v1, p2}, Lek/b;->Y(IILdk/e;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Payload;->category:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 28
    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    :goto_1
    const/4 v1, 0x1

    .line 32
    aget-object v2, v0, v1

    .line 33
    .line 34
    iget-object v3, p0, Lcom/apple/android/music/model/notifications/Payload;->category:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 35
    .line 36
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_4

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Payload;->title:Ljava/lang/String;

    .line 47
    .line 48
    if-eqz v1, :cond_5

    .line 49
    .line 50
    :goto_2
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 51
    .line 52
    iget-object v2, p0, Lcom/apple/android/music/model/notifications/Payload;->title:Ljava/lang/String;

    .line 53
    .line 54
    const/4 v3, 0x2

    .line 55
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_6

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Payload;->text:Ljava/lang/String;

    .line 66
    .line 67
    if-eqz v1, :cond_7

    .line 68
    .line 69
    :goto_3
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 70
    .line 71
    iget-object v2, p0, Lcom/apple/android/music/model/notifications/Payload;->text:Ljava/lang/String;

    .line 72
    .line 73
    const/4 v3, 0x3

    .line 74
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_8

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Payload;->artworkUrl:Ljava/lang/String;

    .line 85
    .line 86
    if-eqz v1, :cond_9

    .line 87
    .line 88
    :goto_4
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 89
    .line 90
    iget-object v2, p0, Lcom/apple/android/music/model/notifications/Payload;->artworkUrl:Ljava/lang/String;

    .line 91
    .line 92
    const/4 v3, 0x4

    .line 93
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-eqz v1, :cond_a

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Payload;->notificationMetrics:Lgk/l;

    .line 104
    .line 105
    if-eqz v1, :cond_b

    .line 106
    .line 107
    :goto_5
    sget-object v1, Lgk/n;->a:Lgk/n;

    .line 108
    .line 109
    iget-object v2, p0, Lcom/apple/android/music/model/notifications/Payload;->notificationMetrics:Lgk/l;

    .line 110
    .line 111
    const/4 v3, 0x5

    .line 112
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_c

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_c
    iget-boolean v1, p0, Lcom/apple/android/music/model/notifications/Payload;->isExplicit:Z

    .line 123
    .line 124
    if-eqz v1, :cond_d

    .line 125
    .line 126
    :goto_6
    iget-boolean v1, p0, Lcom/apple/android/music/model/notifications/Payload;->isExplicit:Z

    .line 127
    .line 128
    const/4 v2, 0x6

    .line 129
    invoke-interface {p1, p2, v2, v1}, Lek/b;->y(Ldk/e;IZ)V

    .line 130
    .line 131
    .line 132
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_e

    .line 137
    .line 138
    goto :goto_7

    .line 139
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Payload;->buttons:Ljava/util/List;

    .line 140
    .line 141
    if-eqz v1, :cond_f

    .line 142
    .line 143
    :goto_7
    const/4 v1, 0x7

    .line 144
    aget-object v2, v0, v1

    .line 145
    .line 146
    iget-object v3, p0, Lcom/apple/android/music/model/notifications/Payload;->buttons:Ljava/util/List;

    .line 147
    .line 148
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-eqz v1, :cond_10

    .line 156
    .line 157
    goto :goto_8

    .line 158
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Payload;->additionalProperties:Ljava/util/HashMap;

    .line 159
    .line 160
    if-eqz v1, :cond_11

    .line 161
    .line 162
    :goto_8
    const/16 v1, 0x8

    .line 163
    .line 164
    aget-object v2, v0, v1

    .line 165
    .line 166
    iget-object v3, p0, Lcom/apple/android/music/model/notifications/Payload;->additionalProperties:Ljava/util/HashMap;

    .line 167
    .line 168
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    if-eqz v1, :cond_12

    .line 176
    .line 177
    goto :goto_9

    .line 178
    :cond_12
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Payload;->notAfter:Ljava/lang/String;

    .line 179
    .line 180
    if-eqz v1, :cond_13

    .line 181
    .line 182
    :goto_9
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 183
    .line 184
    iget-object v2, p0, Lcom/apple/android/music/model/notifications/Payload;->notAfter:Ljava/lang/String;

    .line 185
    .line 186
    const/16 v3, 0x9

    .line 187
    .line 188
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    :cond_13
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-eqz v1, :cond_14

    .line 196
    .line 197
    goto :goto_a

    .line 198
    :cond_14
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Payload;->payloadType:Lcom/apple/android/music/model/notifications/Payload$PayloadType;

    .line 199
    .line 200
    if-eqz v1, :cond_15

    .line 201
    .line 202
    :goto_a
    const/16 v1, 0xa

    .line 203
    .line 204
    aget-object v0, v0, v1

    .line 205
    .line 206
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Payload;->payloadType:Lcom/apple/android/music/model/notifications/Payload$PayloadType;

    .line 207
    .line 208
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    :cond_15
    return-void
.end method


# virtual methods
.method public final getAdditionalProperties()Ljava/util/HashMap;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Payload;->additionalProperties:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getArtworkUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Payload;->artworkUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getButtons()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/notifications/Button;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Payload;->buttons:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCategory()Lcom/apple/android/music/model/notifications/Payload$NotificationType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Payload;->category:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/apple/android/music/model/notifications/Payload$NotificationType;->OTHER:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 6
    .line 7
    :cond_0
    return-object p0
.end method

.method public final getIsExplicit()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/notifications/Payload;->isExplicit:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getNotAfter()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Payload;->notAfter:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNotificationMetrics()Lgk/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Payload;->notificationMetrics:Lgk/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPayloadType()Lcom/apple/android/music/model/notifications/Payload$PayloadType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Payload;->payloadType:Lcom/apple/android/music/model/notifications/Payload$PayloadType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Payload;->text:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Payload;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getVersion()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/notifications/Payload;->version:I

    .line 2
    .line 3
    return p0
.end method
