.class public final Lcom/apple/android/music/model/notifications/AccountFlags;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/notifications/AccountFlags$$serializer;,
        Lcom/apple/android/music/model/notifications/AccountFlags$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\t\u0008\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u001b\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B+\u0008\u0010\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\u0008\u0005\u0010\u000bJ\'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0018\u001a\u0004\u0008\u001b\u0010\u001a\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/apple/android/music/model/notifications/AccountFlags;",
        "",
        "",
        "identityLastVerified",
        "verifiedExpirationDate",
        "<init>",
        "(JJ)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IJJLfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_DataModel_release",
        "(Lcom/apple/android/music/model/notifications/AccountFlags;Lek/b;Ldk/e;)V",
        "write$Self",
        "",
        "toString",
        "()Ljava/lang/String;",
        "J",
        "getIdentityLastVerified",
        "()J",
        "getVerifiedExpirationDate",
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
.field public static final Companion:Lcom/apple/android/music/model/notifications/AccountFlags$Companion;


# instance fields
.field private final identityLastVerified:J

.field private final verifiedExpirationDate:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/model/notifications/AccountFlags$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/model/notifications/AccountFlags$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/model/notifications/AccountFlags;->Companion:Lcom/apple/android/music/model/notifications/AccountFlags$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .line 1
    const/4 v5, 0x3

    const/4 v6, 0x0

    const-wide/16 v1, 0x0

    const-wide/16 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/model/notifications/AccountFlags;-><init>(JJILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(IJJLfk/k0;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p6, p1, 0x1

    const-wide/16 v0, 0x0

    if-nez p6, :cond_0

    iput-wide v0, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->identityLastVerified:J

    goto :goto_0

    :cond_0
    iput-wide p2, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->identityLastVerified:J

    :goto_0
    and-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_1

    iput-wide v0, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->verifiedExpirationDate:J

    return-void

    :cond_1
    iput-wide p4, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->verifiedExpirationDate:J

    return-void
.end method

.method public constructor <init>(JJ)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->identityLastVerified:J

    .line 5
    iput-wide p3, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->verifiedExpirationDate:J

    return-void
.end method

.method public synthetic constructor <init>(JJILkotlin/jvm/internal/g;)V
    .locals 2

    and-int/lit8 p6, p5, 0x1

    const-wide/16 v0, 0x0

    if-eqz p6, :cond_0

    move-wide p1, v0

    :cond_0
    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_1

    move-wide p3, v0

    .line 6
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/model/notifications/AccountFlags;-><init>(JJ)V

    return-void
.end method

.method public static final synthetic write$Self$SV_DataModel_release(Lcom/apple/android/music/model/notifications/AccountFlags;Lek/b;Ldk/e;)V
    .locals 5

    .line 1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-wide v3, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->identityLastVerified:J

    .line 11
    .line 12
    cmp-long v0, v3, v1

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    :goto_0
    iget-wide v3, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->identityLastVerified:J

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-interface {p1, p2, v0, v3, v4}, Lek/b;->S(Ldk/e;IJ)V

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
    iget-wide v3, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->verifiedExpirationDate:J

    .line 30
    .line 31
    cmp-long v0, v3, v1

    .line 32
    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    :goto_1
    iget-wide v0, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->verifiedExpirationDate:J

    .line 36
    .line 37
    const/4 p0, 0x1

    .line 38
    invoke-interface {p1, p2, p0, v0, v1}, Lek/b;->S(Ldk/e;IJ)V

    .line 39
    .line 40
    .line 41
    :cond_3
    return-void
.end method


# virtual methods
.method public final getIdentityLastVerified()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->identityLastVerified:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getVerifiedExpirationDate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->verifiedExpirationDate:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->identityLastVerified:J

    .line 2
    .line 3
    iget-wide v2, p0, Lcom/apple/android/music/model/notifications/AccountFlags;->verifiedExpirationDate:J

    .line 4
    .line 5
    const-string p0, "AccountFlags(identityLastVerified="

    .line 6
    .line 7
    const-string v4, ", verifiedExpirationDate="

    .line 8
    .line 9
    invoke-static {v0, v1, p0, v4}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v0, ")"

    .line 14
    .line 15
    invoke-static {v2, v3, v0, p0}, LF9/k;->b(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
