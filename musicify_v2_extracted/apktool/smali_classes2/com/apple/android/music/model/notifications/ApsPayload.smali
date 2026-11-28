.class public final Lcom/apple/android/music/model/notifications/ApsPayload;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/notifications/ApsPayload$$serializer;,
        Lcom/apple/android/music/model/notifications/ApsPayload$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u000b\n\u0002\u0008\u0011\u0008\u0087\u0008\u0018\u0000 62\u00020\u0001:\u000276B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nB?\u0008\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\t\u0010\u000eJ\'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008!\u0010 J8\u0010\"\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0006H\u00c6\u0001\u00a2\u0006\u0004\u0008\"\u0010#J\u0010\u0010$\u001a\u00020\u0006H\u00d6\u0001\u00a2\u0006\u0004\u0008$\u0010 J\u0010\u0010%\u001a\u00020\u0004H\u00d6\u0001\u00a2\u0006\u0004\u0008%\u0010\u001eJ\u001a\u0010(\u001a\u00020\'2\u0008\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008(\u0010)R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010*\u0012\u0004\u0008,\u0010-\u001a\u0004\u0008+\u0010\u001cR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010.\u0012\u0004\u00080\u0010-\u001a\u0004\u0008/\u0010\u001eR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0007\u00101\u0012\u0004\u00083\u0010-\u001a\u0004\u00082\u0010 R \u0010\u0008\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0008\u00101\u0012\u0004\u00085\u0010-\u001a\u0004\u00084\u0010 \u00a8\u00068"
    }
    d2 = {
        "Lcom/apple/android/music/model/notifications/ApsPayload;",
        "",
        "",
        "dsid",
        "",
        "pushTypeIndex",
        "",
        "contentType",
        "aps",
        "<init>",
        "(JILjava/lang/String;Ljava/lang/String;)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IJILjava/lang/String;Ljava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_DataModel_release",
        "(Lcom/apple/android/music/model/notifications/ApsPayload;Lek/b;Ldk/e;)V",
        "write$Self",
        "Lcom/apple/android/music/model/notifications/PushType;",
        "getPushType",
        "()Lcom/apple/android/music/model/notifications/PushType;",
        "component1",
        "()J",
        "component2",
        "()I",
        "component3",
        "()Ljava/lang/String;",
        "component4",
        "copy",
        "(JILjava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/model/notifications/ApsPayload;",
        "toString",
        "hashCode",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "J",
        "getDsid",
        "getDsid$annotations",
        "()V",
        "I",
        "getPushTypeIndex",
        "getPushTypeIndex$annotations",
        "Ljava/lang/String;",
        "getContentType",
        "getContentType$annotations",
        "getAps",
        "getAps$annotations",
        "Companion",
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
.field public static final Companion:Lcom/apple/android/music/model/notifications/ApsPayload$Companion;


# instance fields
.field private final aps:Ljava/lang/String;

.field private final contentType:Ljava/lang/String;

.field private final dsid:J

.field private final pushTypeIndex:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/model/notifications/ApsPayload$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/model/notifications/ApsPayload$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/model/notifications/ApsPayload;->Companion:Lcom/apple/android/music/model/notifications/ApsPayload$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public synthetic constructor <init>(IJILjava/lang/String;Ljava/lang/String;Lfk/k0;)V
    .locals 1

    and-int/lit8 p7, p1, 0xf

    const/16 v0, 0xf

    if-ne v0, p7, :cond_0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p2, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->dsid:J

    iput p4, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->pushTypeIndex:I

    iput-object p5, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->contentType:Ljava/lang/String;

    iput-object p6, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->aps:Ljava/lang/String;

    return-void

    :cond_0
    sget-object p0, Lcom/apple/android/music/model/notifications/ApsPayload$$serializer;->INSTANCE:Lcom/apple/android/music/model/notifications/ApsPayload$$serializer;

    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/ApsPayload$$serializer;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v0, p0}, LJi/e;->h(IILdk/e;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(JILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "contentType"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "aps"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->dsid:J

    .line 4
    iput p3, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->pushTypeIndex:I

    .line 5
    iput-object p4, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->contentType:Ljava/lang/String;

    .line 6
    iput-object p5, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->aps:Ljava/lang/String;

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/model/notifications/ApsPayload;JILjava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/apple/android/music/model/notifications/ApsPayload;
    .locals 6

    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    iget-wide p1, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->dsid:J

    .line 6
    .line 7
    :cond_0
    move-wide v1, p1

    .line 8
    and-int/lit8 p1, p6, 0x2

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget p3, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->pushTypeIndex:I

    .line 13
    .line 14
    :cond_1
    move v3, p3

    .line 15
    and-int/lit8 p1, p6, 0x4

    .line 16
    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    iget-object p4, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->contentType:Ljava/lang/String;

    .line 20
    .line 21
    :cond_2
    move-object v4, p4

    .line 22
    and-int/lit8 p1, p6, 0x8

    .line 23
    .line 24
    if-eqz p1, :cond_3

    .line 25
    .line 26
    iget-object p5, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->aps:Ljava/lang/String;

    .line 27
    .line 28
    :cond_3
    move-object v0, p0

    .line 29
    move-object v5, p5

    .line 30
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/model/notifications/ApsPayload;->copy(JILjava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/model/notifications/ApsPayload;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static synthetic getAps$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getContentType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getDsid$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getPushTypeIndex$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_DataModel_release(Lcom/apple/android/music/model/notifications/ApsPayload;Lek/b;Ldk/e;)V
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->dsid:J

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->S(Ldk/e;IJ)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iget v1, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->pushTypeIndex:I

    .line 9
    .line 10
    invoke-interface {p1, v0, v1, p2}, Lek/b;->Y(IILdk/e;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->contentType:Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {p1, p2, v0, v1}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->aps:Ljava/lang/String;

    .line 21
    .line 22
    invoke-interface {p1, p2, v0, p0}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final component1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->dsid:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component2()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->pushTypeIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->contentType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->aps:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(JILjava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/model/notifications/ApsPayload;
    .locals 6

    .line 1
    const-string p0, "contentType"

    .line 2
    .line 3
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "aps"

    .line 7
    .line 8
    invoke-static {p5, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/model/notifications/ApsPayload;

    .line 12
    .line 13
    move-wide v1, p1

    .line 14
    move v3, p3

    .line 15
    move-object v4, p4

    .line 16
    move-object v5, p5

    .line 17
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/model/notifications/ApsPayload;-><init>(JILjava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/model/notifications/ApsPayload;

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
    check-cast p1, Lcom/apple/android/music/model/notifications/ApsPayload;

    .line 12
    .line 13
    iget-wide v3, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->dsid:J

    .line 14
    .line 15
    iget-wide v5, p1, Lcom/apple/android/music/model/notifications/ApsPayload;->dsid:J

    .line 16
    .line 17
    cmp-long v1, v3, v5

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    return v2

    .line 22
    :cond_2
    iget v1, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->pushTypeIndex:I

    .line 23
    .line 24
    iget v3, p1, Lcom/apple/android/music/model/notifications/ApsPayload;->pushTypeIndex:I

    .line 25
    .line 26
    if-eq v1, v3, :cond_3

    .line 27
    .line 28
    return v2

    .line 29
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->contentType:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v3, p1, Lcom/apple/android/music/model/notifications/ApsPayload;->contentType:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_4

    .line 38
    .line 39
    return v2

    .line 40
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->aps:Ljava/lang/String;

    .line 41
    .line 42
    iget-object p1, p1, Lcom/apple/android/music/model/notifications/ApsPayload;->aps:Ljava/lang/String;

    .line 43
    .line 44
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-nez p0, :cond_5

    .line 49
    .line 50
    return v2

    .line 51
    :cond_5
    return v0
.end method

.method public final getAps()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->aps:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getContentType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->contentType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDsid()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->dsid:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPushType()Lcom/apple/android/music/model/notifications/PushType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/PushType;->Companion:Lcom/apple/android/music/model/notifications/PushType$Companion;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->pushTypeIndex:I

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/notifications/PushType$Companion;->getPushType(I)Lcom/apple/android/music/model/notifications/PushType;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lcom/apple/android/music/model/notifications/PushType;->Unknown:Lcom/apple/android/music/model/notifications/PushType;

    .line 12
    .line 13
    :cond_0
    return-object p0
.end method

.method public final getPushTypeIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->pushTypeIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->dsid:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->pushTypeIndex:I

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->contentType:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->aps:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    add-int/2addr p0, v0

    .line 29
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->dsid:J

    .line 2
    .line 3
    iget v2, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->pushTypeIndex:I

    .line 4
    .line 5
    iget-object v3, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->contentType:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/ApsPayload;->aps:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v4, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v5, "ApsPayload(dsid="

    .line 12
    .line 13
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v0, ", pushTypeIndex="

    .line 20
    .line 21
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, ", contentType="

    .line 28
    .line 29
    const-string v1, ", aps="

    .line 30
    .line 31
    invoke-static {v4, v0, v3, v1, p0}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string p0, ")"

    .line 35
    .line 36
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method
