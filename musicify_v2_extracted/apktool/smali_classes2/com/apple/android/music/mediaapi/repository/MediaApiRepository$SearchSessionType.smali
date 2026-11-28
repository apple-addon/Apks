.class public final enum Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "SearchSessionType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\n\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\u0008\u0002\u0012\u000e\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004R\u0017\u0010\u0002\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u0001\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "",
        "e",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/Enum;)V",
        "getE",
        "()Ljava/lang/Enum;",
        "LIBRARY",
        "CATALOGUE",
        "RECENTLY",
        "LANDING",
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
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

.field public static final enum CATALOGUE:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

.field public static final enum LANDING:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

.field public static final enum LIBRARY:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

.field public static final enum RECENTLY:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;


# instance fields
.field private final e:Ljava/lang/Enum;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Enum<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method private static final synthetic $values()[Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->LIBRARY:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->CATALOGUE:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->RECENTLY:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->LANDING:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const-string v1, "LIBRARY"

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;-><init>(Ljava/lang/String;ILjava/lang/Enum;ILkotlin/jvm/internal/g;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->LIBRARY:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 13
    .line 14
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    const/4 v4, 0x0

    .line 18
    const-string v2, "CATALOGUE"

    .line 19
    .line 20
    const/4 v5, 0x1

    .line 21
    const/4 v6, 0x0

    .line 22
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;-><init>(Ljava/lang/String;ILjava/lang/Enum;ILkotlin/jvm/internal/g;)V

    .line 23
    .line 24
    .line 25
    sput-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->CATALOGUE:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 26
    .line 27
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 28
    .line 29
    const/4 v4, 0x2

    .line 30
    const/4 v5, 0x0

    .line 31
    const-string v3, "RECENTLY"

    .line 32
    .line 33
    const/4 v6, 0x1

    .line 34
    const/4 v7, 0x0

    .line 35
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;-><init>(Ljava/lang/String;ILjava/lang/Enum;ILkotlin/jvm/internal/g;)V

    .line 36
    .line 37
    .line 38
    sput-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->RECENTLY:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 39
    .line 40
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 41
    .line 42
    const/4 v5, 0x3

    .line 43
    const/4 v6, 0x0

    .line 44
    const-string v4, "LANDING"

    .line 45
    .line 46
    const/4 v7, 0x1

    .line 47
    const/4 v8, 0x0

    .line 48
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;-><init>(Ljava/lang/String;ILjava/lang/Enum;ILkotlin/jvm/internal/g;)V

    .line 49
    .line 50
    .line 51
    sput-object v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->LANDING:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 52
    .line 53
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->$values()[Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->$VALUES:[Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->$ENTRIES:Lhi/a;

    .line 64
    .line 65
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/Enum;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Enum<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->e:Ljava/lang/Enum;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ILjava/lang/Enum;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p4, p4, 0x1

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;-><init>(Ljava/lang/String;ILjava/lang/Enum;)V

    return-void
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->$VALUES:[Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getE()Ljava/lang/Enum;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Enum<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->e:Ljava/lang/Enum;

    .line 2
    .line 3
    return-object p0
.end method
