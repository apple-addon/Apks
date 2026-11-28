.class public final enum LZg/i;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements LKg/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LZg/i;",
        ">;",
        "LKg/f;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LZg/i;

.field public static final enum COLLECTION_DISABLED:LZg/i;

.field public static final enum COLLECTION_DISABLED_REMOTE:LZg/i;

.field public static final enum COLLECTION_ENABLED:LZg/i;

.field public static final enum COLLECTION_SAMPLED:LZg/i;

.field public static final enum COLLECTION_SDK_NOT_INSTALLED:LZg/i;

.field public static final enum COLLECTION_UNKNOWN:LZg/i;


# instance fields
.field private final number:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, LZg/i;

    .line 2
    .line 3
    const-string v1, "COLLECTION_UNKNOWN"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, LZg/i;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LZg/i;->COLLECTION_UNKNOWN:LZg/i;

    .line 10
    .line 11
    new-instance v1, LZg/i;

    .line 12
    .line 13
    const-string v2, "COLLECTION_SDK_NOT_INSTALLED"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, LZg/i;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LZg/i;->COLLECTION_SDK_NOT_INSTALLED:LZg/i;

    .line 20
    .line 21
    new-instance v2, LZg/i;

    .line 22
    .line 23
    const-string v3, "COLLECTION_ENABLED"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, LZg/i;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, LZg/i;->COLLECTION_ENABLED:LZg/i;

    .line 30
    .line 31
    new-instance v3, LZg/i;

    .line 32
    .line 33
    const-string v4, "COLLECTION_DISABLED"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, LZg/i;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v3, LZg/i;->COLLECTION_DISABLED:LZg/i;

    .line 40
    .line 41
    new-instance v4, LZg/i;

    .line 42
    .line 43
    const-string v5, "COLLECTION_DISABLED_REMOTE"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6}, LZg/i;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v4, LZg/i;->COLLECTION_DISABLED_REMOTE:LZg/i;

    .line 50
    .line 51
    new-instance v5, LZg/i;

    .line 52
    .line 53
    const-string v6, "COLLECTION_SAMPLED"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7, v7}, LZg/i;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v5, LZg/i;->COLLECTION_SAMPLED:LZg/i;

    .line 60
    .line 61
    filled-new-array/range {v0 .. v5}, [LZg/i;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, LZg/i;->$VALUES:[LZg/i;

    .line 66
    .line 67
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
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
    iput p3, p0, LZg/i;->number:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LZg/i;
    .locals 1

    .line 1
    const-class v0, LZg/i;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LZg/i;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LZg/i;
    .locals 1

    .line 1
    sget-object v0, LZg/i;->$VALUES:[LZg/i;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LZg/i;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 0

    .line 1
    iget p0, p0, LZg/i;->number:I

    .line 2
    .line 3
    return p0
.end method
