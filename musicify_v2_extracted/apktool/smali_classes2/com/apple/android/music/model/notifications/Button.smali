.class public final Lcom/apple/android/music/model/notifications/Button;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/notifications/Button$$serializer;,
        Lcom/apple/android/music/model/notifications/Button$CREATOR;,
        Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008+\u0008\u0007\u0018\u0000 G2\u00020\u0001:\u0003HGIB\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0014\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0006B\u007f\u0008\u0010\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008\u0002\u0010\u0019J\'\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001\u00a2\u0006\u0004\u0008 \u0010!J\r\u0010#\u001a\u00020\t\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010%\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\'\u0010&J\u000f\u0010(\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008*\u0010&J\u000f\u0010+\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008+\u0010&J\u000f\u0010,\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008,\u0010&J\u000f\u0010-\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008-\u0010&J\u000f\u0010.\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008.\u0010&J\u000f\u0010/\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008/\u00100J\u001f\u00103\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u00083\u00104R\u001e\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\n\u00105\u0012\u0004\u00086\u0010\u0003R\u001e\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\u000c\u00107\u0012\u0004\u00088\u0010\u0003R*\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u000e\u00109\u0012\u0004\u0008>\u0010\u0003\u001a\u0004\u0008:\u0010;\"\u0004\u0008<\u0010=R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\u000f\u00107\u0012\u0004\u0008?\u0010\u0003R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010@\u0012\u0004\u0008A\u0010\u0003R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0012\u00107\u0012\u0004\u0008B\u0010\u0003R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0013\u00107\u0012\u0004\u0008C\u0010\u0003R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0014\u00107\u0012\u0004\u0008D\u0010\u0003R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0015\u00107\u0012\u0004\u0008E\u0010\u0003R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0016\u00107\u0012\u0004\u0008F\u0010\u0003\u00a8\u0006J"
    }
    d2 = {
        "Lcom/apple/android/music/model/notifications/Button;",
        "Landroid/os/Parcelable;",
        "<init>",
        "()V",
        "Landroid/os/Parcel;",
        "parcel",
        "(Landroid/os/Parcel;)V",
        "",
        "seen0",
        "Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;",
        "type",
        "",
        "clientActionDeepLink",
        "Lgk/l;",
        "metrics",
        "title",
        "Lcom/apple/android/music/model/notifications/ServerAction;",
        "serverAction",
        "actionType",
        "targetType",
        "eventType",
        "eventVersion",
        "targetId",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;Ljava/lang/String;Lgk/l;Ljava/lang/String;Lcom/apple/android/music/model/notifications/ServerAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_DataModel_release",
        "(Lcom/apple/android/music/model/notifications/Button;Lek/b;Ldk/e;)V",
        "write$Self",
        "getType",
        "()Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;",
        "getClientActionDeepLink",
        "()Ljava/lang/String;",
        "getTitle",
        "getServerAction",
        "()Lcom/apple/android/music/model/notifications/ServerAction;",
        "getActionType",
        "getTargetType",
        "getEventType",
        "getEventVersion",
        "getTargetId",
        "describeContents",
        "()I",
        "dest",
        "flags",
        "writeToParcel",
        "(Landroid/os/Parcel;I)V",
        "Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;",
        "getType$annotations",
        "Ljava/lang/String;",
        "getClientActionDeepLink$annotations",
        "Lgk/l;",
        "getMetrics",
        "()Lgk/l;",
        "setMetrics",
        "(Lgk/l;)V",
        "getMetrics$annotations",
        "getTitle$annotations",
        "Lcom/apple/android/music/model/notifications/ServerAction;",
        "getServerAction$annotations",
        "getActionType$annotations",
        "getTargetType$annotations",
        "getEventType$annotations",
        "getEventVersion$annotations",
        "getTargetId$annotations",
        "CREATOR",
        "NotificationClicksTypes",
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

.field public static final CREATOR:Lcom/apple/android/music/model/notifications/Button$CREATOR;


# instance fields
.field private actionType:Ljava/lang/String;

.field private clientActionDeepLink:Ljava/lang/String;

.field private eventType:Ljava/lang/String;

.field private eventVersion:Ljava/lang/String;

.field private metrics:Lgk/l;

.field private serverAction:Lcom/apple/android/music/model/notifications/ServerAction;

.field private targetId:Ljava/lang/String;

.field private targetType:Ljava/lang/String;

.field private title:Ljava/lang/String;

.field private type:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/model/notifications/Button$CREATOR;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/model/notifications/Button$CREATOR;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/model/notifications/Button;->CREATOR:Lcom/apple/android/music/model/notifications/Button$CREATOR;

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;->Companion:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes$Companion;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes$Companion;->serializer()Lbk/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/16 v2, 0xa

    .line 16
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
    const/4 v0, 0x2

    .line 26
    aput-object v1, v2, v0

    .line 27
    .line 28
    const/4 v0, 0x3

    .line 29
    aput-object v1, v2, v0

    .line 30
    .line 31
    const/4 v0, 0x4

    .line 32
    aput-object v1, v2, v0

    .line 33
    .line 34
    const/4 v0, 0x5

    .line 35
    aput-object v1, v2, v0

    .line 36
    .line 37
    const/4 v0, 0x6

    .line 38
    aput-object v1, v2, v0

    .line 39
    .line 40
    const/4 v0, 0x7

    .line 41
    aput-object v1, v2, v0

    .line 42
    .line 43
    const/16 v0, 0x8

    .line 44
    .line 45
    aput-object v1, v2, v0

    .line 46
    .line 47
    const/16 v0, 0x9

    .line 48
    .line 49
    aput-object v1, v2, v0

    .line 50
    .line 51
    sput-object v2, Lcom/apple/android/music/model/notifications/Button;->$childSerializers:[Lbk/c;

    .line 52
    .line 53
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;Ljava/lang/String;Lgk/l;Ljava/lang/String;Lcom/apple/android/music/model/notifications/ServerAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p12, p1, 0x1

    const/4 v0, 0x0

    if-nez p12, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->type:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/model/notifications/Button;->type:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->clientActionDeepLink:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/model/notifications/Button;->clientActionDeepLink:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->metrics:Lgk/l;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/model/notifications/Button;->metrics:Lgk/l;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->title:Ljava/lang/String;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/model/notifications/Button;->title:Ljava/lang/String;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->serverAction:Lcom/apple/android/music/model/notifications/ServerAction;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/model/notifications/Button;->serverAction:Lcom/apple/android/music/model/notifications/ServerAction;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->actionType:Ljava/lang/String;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/model/notifications/Button;->actionType:Ljava/lang/String;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->targetType:Ljava/lang/String;

    goto :goto_6

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/model/notifications/Button;->targetType:Ljava/lang/String;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->eventType:Ljava/lang/String;

    goto :goto_7

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/model/notifications/Button;->eventType:Ljava/lang/String;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->eventVersion:Ljava/lang/String;

    goto :goto_8

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/model/notifications/Button;->eventVersion:Ljava/lang/String;

    :goto_8
    and-int/lit16 p1, p1, 0x200

    if-nez p1, :cond_9

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->targetId:Ljava/lang/String;

    return-void

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/model/notifications/Button;->targetId:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 4

    const-string v0, "parcel"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    const/4 v1, -0x1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    move-object v0, v2

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {}, Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;->values()[Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    move-result-object v1

    aget-object v0, v1, v0

    :goto_0
    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->type:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 6
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->clientActionDeepLink:Ljava/lang/String;

    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 8
    :try_start_0
    new-instance v1, LSa/C;

    const/4 v3, 0x3

    invoke-direct {v1, v3}, LSa/C;-><init>(I)V

    invoke-static {v1}, Lgk/s;->a(Loi/l;)Lgk/r;

    move-result-object v1

    .line 9
    invoke-virtual {v1, v0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->metrics:Lgk/l;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    iput-object v2, p0, Lcom/apple/android/music/model/notifications/Button;->metrics:Lgk/l;

    .line 12
    :cond_1
    :goto_1
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->title:Ljava/lang/String;

    .line 13
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    move-result-object v0

    instance-of v1, v0, Lcom/apple/android/music/model/notifications/ServerAction;

    if-eqz v1, :cond_2

    move-object v2, v0

    check-cast v2, Lcom/apple/android/music/model/notifications/ServerAction;

    :cond_2
    iput-object v2, p0, Lcom/apple/android/music/model/notifications/Button;->serverAction:Lcom/apple/android/music/model/notifications/ServerAction;

    .line 14
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->actionType:Ljava/lang/String;

    .line 15
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->targetType:Ljava/lang/String;

    .line 16
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->eventType:Ljava/lang/String;

    .line 17
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->eventVersion:Ljava/lang/String;

    .line 18
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/model/notifications/Button;->targetId:Ljava/lang/String;

    return-void
.end method

.method private static final _init_$lambda$0(Lgk/g;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$Json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lgk/g;->c:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lgk/g;->d:Z

    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0
.end method

.method public static synthetic a(Lgk/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/model/notifications/Button;->_init_$lambda$0(Lgk/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/Button;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method private static synthetic getActionType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static synthetic getClientActionDeepLink$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static synthetic getEventType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static synthetic getEventVersion$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getMetrics$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static synthetic getServerAction$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static synthetic getTargetId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static synthetic getTargetType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static synthetic getTitle$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static synthetic getType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_DataModel_release(Lcom/apple/android/music/model/notifications/Button;Lek/b;Ldk/e;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/Button;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Button;->type:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    const/4 v1, 0x0

    .line 15
    aget-object v0, v0, v1

    .line 16
    .line 17
    iget-object v2, p0, Lcom/apple/android/music/model/notifications/Button;->type:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 18
    .line 19
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->clientActionDeepLink:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    :goto_1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Button;->clientActionDeepLink:Ljava/lang/String;

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->metrics:Lgk/l;

    .line 49
    .line 50
    if-eqz v0, :cond_5

    .line 51
    .line 52
    :goto_2
    sget-object v0, Lgk/n;->a:Lgk/n;

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Button;->metrics:Lgk/l;

    .line 55
    .line 56
    const/4 v2, 0x2

    .line 57
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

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
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->title:Ljava/lang/String;

    .line 68
    .line 69
    if-eqz v0, :cond_7

    .line 70
    .line 71
    :goto_3
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 72
    .line 73
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Button;->title:Ljava/lang/String;

    .line 74
    .line 75
    const/4 v2, 0x3

    .line 76
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_8

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->serverAction:Lcom/apple/android/music/model/notifications/ServerAction;

    .line 87
    .line 88
    if-eqz v0, :cond_9

    .line 89
    .line 90
    :goto_4
    sget-object v0, Lcom/apple/android/music/model/notifications/ServerAction$$serializer;->INSTANCE:Lcom/apple/android/music/model/notifications/ServerAction$$serializer;

    .line 91
    .line 92
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Button;->serverAction:Lcom/apple/android/music/model/notifications/ServerAction;

    .line 93
    .line 94
    const/4 v2, 0x4

    .line 95
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_a

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->actionType:Ljava/lang/String;

    .line 106
    .line 107
    if-eqz v0, :cond_b

    .line 108
    .line 109
    :goto_5
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 110
    .line 111
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Button;->actionType:Ljava/lang/String;

    .line 112
    .line 113
    const/4 v2, 0x5

    .line 114
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_c

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->targetType:Ljava/lang/String;

    .line 125
    .line 126
    if-eqz v0, :cond_d

    .line 127
    .line 128
    :goto_6
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 129
    .line 130
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Button;->targetType:Ljava/lang/String;

    .line 131
    .line 132
    const/4 v2, 0x6

    .line 133
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_e

    .line 141
    .line 142
    goto :goto_7

    .line 143
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->eventType:Ljava/lang/String;

    .line 144
    .line 145
    if-eqz v0, :cond_f

    .line 146
    .line 147
    :goto_7
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 148
    .line 149
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Button;->eventType:Ljava/lang/String;

    .line 150
    .line 151
    const/4 v2, 0x7

    .line 152
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-eqz v0, :cond_10

    .line 160
    .line 161
    goto :goto_8

    .line 162
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->eventVersion:Ljava/lang/String;

    .line 163
    .line 164
    if-eqz v0, :cond_11

    .line 165
    .line 166
    :goto_8
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 167
    .line 168
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/Button;->eventVersion:Ljava/lang/String;

    .line 169
    .line 170
    const/16 v2, 0x8

    .line 171
    .line 172
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_12

    .line 180
    .line 181
    goto :goto_9

    .line 182
    :cond_12
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/Button;->targetId:Ljava/lang/String;

    .line 183
    .line 184
    if-eqz v0, :cond_13

    .line 185
    .line 186
    :goto_9
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 187
    .line 188
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Button;->targetId:Ljava/lang/String;

    .line 189
    .line 190
    const/16 v1, 0x9

    .line 191
    .line 192
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_13
    return-void
.end method


# virtual methods
.method public describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getActionType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Button;->actionType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getClientActionDeepLink()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Button;->clientActionDeepLink:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEventType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Button;->eventType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEventVersion()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Button;->eventVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetrics()Lgk/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Button;->metrics:Lgk/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getServerAction()Lcom/apple/android/music/model/notifications/ServerAction;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Button;->serverAction:Lcom/apple/android/music/model/notifications/ServerAction;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTargetId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Button;->targetId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTargetType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Button;->targetType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Button;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getType()Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Button;->type:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;->OTHER:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 6
    .line 7
    :cond_0
    return-object p0
.end method

.method public final setMetrics(Lgk/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/Button;->metrics:Lgk/l;

    .line 2
    .line 3
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    const-string p2, "dest"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/apple/android/music/model/notifications/Button;->type:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p2, -0x1

    .line 16
    :goto_0
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 17
    .line 18
    .line 19
    iget-object p2, p0, Lcom/apple/android/music/model/notifications/Button;->clientActionDeepLink:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, Lcom/apple/android/music/model/notifications/Button;->metrics:Lgk/l;

    .line 25
    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 p2, 0x0

    .line 34
    :goto_1
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object p2, p0, Lcom/apple/android/music/model/notifications/Button;->title:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object p2, p0, Lcom/apple/android/music/model/notifications/Button;->serverAction:Lcom/apple/android/music/model/notifications/ServerAction;

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeSerializable(Ljava/io/Serializable;)V

    .line 45
    .line 46
    .line 47
    iget-object p2, p0, Lcom/apple/android/music/model/notifications/Button;->actionType:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget-object p2, p0, Lcom/apple/android/music/model/notifications/Button;->targetType:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-object p2, p0, Lcom/apple/android/music/model/notifications/Button;->eventType:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object p2, p0, Lcom/apple/android/music/model/notifications/Button;->eventVersion:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/Button;->targetId:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method
