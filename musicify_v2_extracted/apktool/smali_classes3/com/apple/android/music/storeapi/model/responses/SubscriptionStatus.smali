.class public final Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\u0008 \u0008\u0086\u0008\u0018\u0000 /2\u00020\u0001:\u0001/Bu\u0012\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\t\u0012\u0016\u0008\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b\u0012\u001c\u0008\u0002\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000e\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0017\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bH\u00c6\u0003J\u001d\u0010\'\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000eH\u00c6\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u0010 J~\u0010)\u001a\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\t2\u0016\u0008\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\u001c\u0008\u0002\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000e2\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00c6\u0001\u00a2\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\u00102\u0008\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020\u0005H\u00d6\u0001J\t\u0010.\u001a\u00020\u000cH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0018R\u0013\u0010\u0008\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0019\u0010\u001aR\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001b\u0010\u001cR%\u0010\r\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u00010\u000b\u0018\u00010\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001d\u0010\u001eR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\n\n\u0002\u0010!\u001a\u0004\u0008\u001f\u0010 \u00a8\u00060"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        "",
        "music",
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;",
        "status",
        "",
        "account",
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;",
        "family",
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;",
        "match",
        "",
        "",
        "terms",
        "",
        "acceptSilentAuth",
        "",
        "<init>",
        "(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;)V",
        "getMusic",
        "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;",
        "getStatus",
        "()I",
        "getAccount",
        "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;",
        "getFamily",
        "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;",
        "getMatch",
        "()Ljava/util/Map;",
        "getTerms",
        "()Ljava/util/List;",
        "getAcceptSilentAuth",
        "()Ljava/lang/Boolean;",
        "Ljava/lang/Boolean;",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "copy",
        "(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        "equals",
        "other",
        "hashCode",
        "toString",
        "Companion",
        "StoreApi_musicRelease"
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
.field public static final Companion:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus$Companion;


# instance fields
.field private final acceptSilentAuth:Ljava/lang/Boolean;

.field private final account:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

.field private final family:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

.field private final match:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final music:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

.field private final status:I

.field private final terms:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->Companion:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;",
            "I",
            "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;",
            "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->music:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 3
    iput p2, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->status:I

    .line 4
    iput-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->account:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 5
    iput-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->family:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 6
    iput-object p5, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->match:Ljava/util/Map;

    .line 7
    iput-object p6, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->terms:Ljava/util/List;

    .line 8
    iput-object p7, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->acceptSilentAuth:Ljava/lang/Boolean;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p9, p8, 0x1

    const/4 v0, 0x0

    if-eqz p9, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p9, p8, 0x4

    if-eqz p9, :cond_1

    move-object p3, v0

    :cond_1
    and-int/lit8 p9, p8, 0x8

    if-eqz p9, :cond_2

    move-object p4, v0

    :cond_2
    and-int/lit8 p9, p8, 0x10

    if-eqz p9, :cond_3

    move-object p5, v0

    :cond_3
    and-int/lit8 p9, p8, 0x20

    if-eqz p9, :cond_4

    move-object p6, v0

    :cond_4
    and-int/lit8 p8, p8, 0x40

    if-eqz p8, :cond_5

    move-object p7, v0

    .line 9
    :cond_5
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;-><init>(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;
    .locals 0

    .line 1
    and-int/lit8 p9, p8, 0x1

    .line 2
    .line 3
    if-eqz p9, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->music:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p9, p8, 0x2

    .line 8
    .line 9
    if-eqz p9, :cond_1

    .line 10
    .line 11
    iget p2, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->status:I

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p9, p8, 0x4

    .line 14
    .line 15
    if-eqz p9, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->account:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p9, p8, 0x8

    .line 20
    .line 21
    if-eqz p9, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->family:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p9, p8, 0x10

    .line 26
    .line 27
    if-eqz p9, :cond_4

    .line 28
    .line 29
    iget-object p5, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->match:Ljava/util/Map;

    .line 30
    .line 31
    :cond_4
    and-int/lit8 p9, p8, 0x20

    .line 32
    .line 33
    if-eqz p9, :cond_5

    .line 34
    .line 35
    iget-object p6, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->terms:Ljava/util/List;

    .line 36
    .line 37
    :cond_5
    and-int/lit8 p8, p8, 0x40

    .line 38
    .line 39
    if-eqz p8, :cond_6

    .line 40
    .line 41
    iget-object p7, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->acceptSilentAuth:Ljava/lang/Boolean;

    .line 42
    .line 43
    :cond_6
    move-object p8, p6

    .line 44
    move-object p9, p7

    .line 45
    move-object p6, p4

    .line 46
    move-object p7, p5

    .line 47
    move p4, p2

    .line 48
    move-object p5, p3

    .line 49
    move-object p2, p0

    .line 50
    move-object p3, p1

    .line 51
    invoke-virtual/range {p2 .. p9}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->copy(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->music:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->status:I

    .line 2
    .line 3
    return p0
.end method

.method public final component3()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->account:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->family:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->match:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->terms:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component7()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->acceptSilentAuth:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;",
            "I",
            "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;",
            "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;>;",
            "Ljava/lang/Boolean;",
            ")",
            "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;"
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;-><init>(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;ILcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;)V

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
    instance-of v1, p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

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
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->music:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->music:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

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
    iget v1, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->status:I

    .line 25
    .line 26
    iget v3, p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->status:I

    .line 27
    .line 28
    if-eq v1, v3, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->account:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 32
    .line 33
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->account:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 34
    .line 35
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->family:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 43
    .line 44
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->family:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 45
    .line 46
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 51
    .line 52
    return v2

    .line 53
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->match:Ljava/util/Map;

    .line 54
    .line 55
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->match:Ljava/util/Map;

    .line 56
    .line 57
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_6

    .line 62
    .line 63
    return v2

    .line 64
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->terms:Ljava/util/List;

    .line 65
    .line 66
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->terms:Ljava/util/List;

    .line 67
    .line 68
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_7

    .line 73
    .line 74
    return v2

    .line 75
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->acceptSilentAuth:Ljava/lang/Boolean;

    .line 76
    .line 77
    iget-object p1, p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->acceptSilentAuth:Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-nez p0, :cond_8

    .line 84
    .line 85
    return v2

    .line 86
    :cond_8
    return v0
.end method

.method public final getAcceptSilentAuth()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->acceptSilentAuth:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAccount()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->account:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFamily()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->family:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMatch()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->match:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMusic()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->music:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStatus()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->status:I

    .line 2
    .line 3
    return p0
.end method

.method public final getTerms()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->terms:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->music:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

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
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->hashCode()I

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
    iget v3, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->status:I

    .line 16
    .line 17
    invoke-static {v3, v0, v2}, LI/W;->a(III)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->account:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 22
    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    move v3, v1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;->hashCode()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    :goto_1
    add-int/2addr v0, v3

    .line 32
    mul-int/2addr v0, v2

    .line 33
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->family:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 34
    .line 35
    if-nez v3, :cond_2

    .line 36
    .line 37
    move v3, v1

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;->hashCode()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    :goto_2
    add-int/2addr v0, v3

    .line 44
    mul-int/2addr v0, v2

    .line 45
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->match:Ljava/util/Map;

    .line 46
    .line 47
    if-nez v3, :cond_3

    .line 48
    .line 49
    move v3, v1

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    :goto_3
    add-int/2addr v0, v3

    .line 56
    mul-int/2addr v0, v2

    .line 57
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->terms:Ljava/util/List;

    .line 58
    .line 59
    if-nez v3, :cond_4

    .line 60
    .line 61
    move v3, v1

    .line 62
    goto :goto_4

    .line 63
    :cond_4
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    :goto_4
    add-int/2addr v0, v3

    .line 68
    mul-int/2addr v0, v2

    .line 69
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->acceptSilentAuth:Ljava/lang/Boolean;

    .line 70
    .line 71
    if-nez p0, :cond_5

    .line 72
    .line 73
    goto :goto_5

    .line 74
    :cond_5
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    :goto_5
    add-int/2addr v0, v1

    .line 79
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->music:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->status:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->account:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusAccount;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->family:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->match:Ljava/util/Map;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->terms:Ljava/util/List;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->acceptSilentAuth:Ljava/lang/Boolean;

    .line 14
    .line 15
    new-instance v6, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v7, "SubscriptionStatus(music="

    .line 18
    .line 19
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ", status="

    .line 26
    .line 27
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, ", account="

    .line 34
    .line 35
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v0, ", family="

    .line 42
    .line 43
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v0, ", match="

    .line 50
    .line 51
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v0, ", terms="

    .line 58
    .line 59
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v0, ", acceptSilentAuth="

    .line 66
    .line 67
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string p0, ")"

    .line 74
    .line 75
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0
.end method
