.class public final enum LSa/w;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LSa/w;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LSa/w;

.field public static final enum APNS_ENVIRONMENT:LSa/w;

.field public static final enum ASSET_FLAVOR:LSa/w;

.field public static final enum CHROMECAST_APP_ID:LSa/w;

.field public static final enum IDMS_ENV:LSa/w;

.field public static final enum PRESTO_APP_ID:LSa/w;


# instance fields
.field private final labelsRes:I

.field private final titleRes:I

.field private final valuesRes:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, LSa/w;

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const v3, 0x7f1403bb

    .line 5
    .line 6
    .line 7
    const-string v1, "CHROMECAST_APP_ID"

    .line 8
    .line 9
    const v4, 0x7f030004

    .line 10
    .line 11
    .line 12
    const v5, 0x7f030005

    .line 13
    .line 14
    .line 15
    invoke-direct/range {v0 .. v5}, LSa/w;-><init>(Ljava/lang/String;IIII)V

    .line 16
    .line 17
    .line 18
    sput-object v0, LSa/w;->CHROMECAST_APP_ID:LSa/w;

    .line 19
    .line 20
    new-instance v1, LSa/w;

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    const v4, 0x7f1403d5

    .line 24
    .line 25
    .line 26
    const-string v2, "ASSET_FLAVOR"

    .line 27
    .line 28
    const v5, 0x7f030002

    .line 29
    .line 30
    .line 31
    const v6, 0x7f030002

    .line 32
    .line 33
    .line 34
    invoke-direct/range {v1 .. v6}, LSa/w;-><init>(Ljava/lang/String;IIII)V

    .line 35
    .line 36
    .line 37
    sput-object v1, LSa/w;->ASSET_FLAVOR:LSa/w;

    .line 38
    .line 39
    new-instance v2, LSa/w;

    .line 40
    .line 41
    const/4 v4, 0x2

    .line 42
    const v5, 0x7f1403d2

    .line 43
    .line 44
    .line 45
    const-string v3, "PRESTO_APP_ID"

    .line 46
    .line 47
    const v6, 0x7f03001d

    .line 48
    .line 49
    .line 50
    const v7, 0x7f03001e

    .line 51
    .line 52
    .line 53
    invoke-direct/range {v2 .. v7}, LSa/w;-><init>(Ljava/lang/String;IIII)V

    .line 54
    .line 55
    .line 56
    sput-object v2, LSa/w;->PRESTO_APP_ID:LSa/w;

    .line 57
    .line 58
    new-instance v3, LSa/w;

    .line 59
    .line 60
    const/4 v5, 0x3

    .line 61
    const v6, 0x7f1403cd

    .line 62
    .line 63
    .line 64
    const-string v4, "IDMS_ENV"

    .line 65
    .line 66
    const v7, 0x7f030015

    .line 67
    .line 68
    .line 69
    const v8, 0x7f030016

    .line 70
    .line 71
    .line 72
    invoke-direct/range {v3 .. v8}, LSa/w;-><init>(Ljava/lang/String;IIII)V

    .line 73
    .line 74
    .line 75
    sput-object v3, LSa/w;->IDMS_ENV:LSa/w;

    .line 76
    .line 77
    new-instance v4, LSa/w;

    .line 78
    .line 79
    const/4 v6, 0x4

    .line 80
    const v7, 0x7f1403b2

    .line 81
    .line 82
    .line 83
    const-string v5, "APNS_ENVIRONMENT"

    .line 84
    .line 85
    const/high16 v8, 0x7f030000

    .line 86
    .line 87
    const v9, 0x7f030001

    .line 88
    .line 89
    .line 90
    invoke-direct/range {v4 .. v9}, LSa/w;-><init>(Ljava/lang/String;IIII)V

    .line 91
    .line 92
    .line 93
    sput-object v4, LSa/w;->APNS_ENVIRONMENT:LSa/w;

    .line 94
    .line 95
    filled-new-array {v0, v1, v2, v3, v4}, [LSa/w;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    sput-object v0, LSa/w;->$VALUES:[LSa/w;

    .line 100
    .line 101
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    sput-object v0, LSa/w;->$ENTRIES:Lhi/a;

    .line 106
    .line 107
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IIII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, LSa/w;->titleRes:I

    .line 5
    .line 6
    iput p4, p0, LSa/w;->labelsRes:I

    .line 7
    .line 8
    iput p5, p0, LSa/w;->valuesRes:I

    .line 9
    .line 10
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LSa/w;
    .locals 1

    .line 1
    const-class v0, LSa/w;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LSa/w;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LSa/w;
    .locals 1

    .line 1
    sget-object v0, LSa/w;->$VALUES:[LSa/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LSa/w;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LSa/w;->labelsRes:I

    .line 2
    .line 3
    return p0
.end method

.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, LSa/w;->titleRes:I

    .line 2
    .line 3
    return p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, LSa/w;->valuesRes:I

    .line 2
    .line 3
    return p0
.end method
