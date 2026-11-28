.class public final enum Lcom/apple/android/music/mediaapi/models/anthem/PositionType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/anthem/PositionType$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/mediaapi/models/anthem/PositionType;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\n\u0008\u0087\u0081\u0002\u0018\u0000 \u000c2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000cB\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000b\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/anthem/PositionType;",
        "",
        "position",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "getPosition",
        "()I",
        "INVALID",
        "BEGINNING",
        "END",
        "AFTER_POSITION",
        "Companion",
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

.field private static final synthetic $VALUES:[Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

.field private static final $cachedSerializer$delegate:Lai/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lai/k<",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final enum AFTER_POSITION:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

.field public static final enum BEGINNING:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/anthem/PositionType$Companion;

.field public static final enum END:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

.field public static final enum INVALID:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;


# instance fields
.field private final position:I


# direct methods
.method private static final synthetic $values()[Lcom/apple/android/music/mediaapi/models/anthem/PositionType;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->INVALID:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->BEGINNING:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->END:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->AFTER_POSITION:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 2
    .line 3
    const-string v1, "INVALID"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->INVALID:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 12
    .line 13
    const-string v1, "BEGINNING"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->BEGINNING:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 22
    .line 23
    const-string v1, "END"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->END:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 32
    .line 33
    const-string v1, "AFTER_POSITION"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->AFTER_POSITION:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 40
    .line 41
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->$values()[Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->$VALUES:[Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->$ENTRIES:Lhi/a;

    .line 52
    .line 53
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType$Companion;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/PositionType$Companion;

    .line 60
    .line 61
    sget-object v0, Lai/m;->PUBLICATION:Lai/m;

    .line 62
    .line 63
    new-instance v1, LRb/e;

    .line 64
    .line 65
    const/4 v2, 0x5

    .line 66
    invoke-direct {v1, v2}, LRb/e;-><init>(I)V

    .line 67
    .line 68
    .line 69
    invoke-static {v0, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->$cachedSerializer$delegate:Lai/k;

    .line 74
    .line 75
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->position:I

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic _init_$_anonymous_()Lbk/c;
    .locals 2

    .line 1
    const-string v0, "com.apple.android.music.mediaapi.models.anthem.PositionType"

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->values()[Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, LL0/a;->k(Ljava/lang/String;[Ljava/lang/Enum;)Lfk/y;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static synthetic a()Lbk/c;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->_init_$_anonymous_()Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$get$cachedSerializer$delegate$cp()Lai/k;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->$cachedSerializer$delegate:Lai/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/android/music/mediaapi/models/anthem/PositionType;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/anthem/PositionType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/mediaapi/models/anthem/PositionType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->$VALUES:[Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getPosition()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->position:I

    .line 2
    .line 3
    return p0
.end method
