.class public final enum Luc/H;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Luc/H$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Luc/H;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Luc/H;

.field public static final Companion:Luc/H$a;

.field public static final enum HORIZONTAL:Luc/H;

.field public static final enum VERTICAL:Luc/H;

.field private static final maxHeightHorizontal:F

.field private static final minHeightHorizontal:F

.field private static final minHeightVertical:F

.field private static final minWidthHorizontal:F

.field private static final minWidthVertical:F


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Luc/H;

    .line 2
    .line 3
    const-string v1, "HORIZONTAL"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Luc/H;->HORIZONTAL:Luc/H;

    .line 10
    .line 11
    new-instance v1, Luc/H;

    .line 12
    .line 13
    const-string v2, "VERTICAL"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Luc/H;->VERTICAL:Luc/H;

    .line 20
    .line 21
    filled-new-array {v0, v1}, [Luc/H;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Luc/H;->$VALUES:[Luc/H;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Luc/H;->$ENTRIES:Lhi/a;

    .line 32
    .line 33
    new-instance v0, Luc/H$a;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 36
    .line 37
    .line 38
    sput-object v0, Luc/H;->Companion:Luc/H$a;

    .line 39
    .line 40
    const/16 v0, 0xdc

    .line 41
    .line 42
    int-to-float v0, v0

    .line 43
    sput v0, Luc/H;->minWidthVertical:F

    .line 44
    .line 45
    const/16 v0, 0xe0

    .line 46
    .line 47
    int-to-float v0, v0

    .line 48
    sput v0, Luc/H;->minHeightVertical:F

    .line 49
    .line 50
    const/16 v0, 0x1cc

    .line 51
    .line 52
    int-to-float v0, v0

    .line 53
    sput v0, Luc/H;->minWidthHorizontal:F

    .line 54
    .line 55
    const/16 v0, 0x12e

    .line 56
    .line 57
    int-to-float v0, v0

    .line 58
    sput v0, Luc/H;->minHeightHorizontal:F

    .line 59
    .line 60
    const/16 v0, 0x190

    .line 61
    .line 62
    int-to-float v0, v0

    .line 63
    sput v0, Luc/H;->maxHeightHorizontal:F

    .line 64
    .line 65
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static final synthetic a()F
    .locals 1

    .line 1
    sget v0, Luc/H;->maxHeightHorizontal:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic e()F
    .locals 1

    .line 1
    sget v0, Luc/H;->minHeightHorizontal:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic g()F
    .locals 1

    .line 1
    sget v0, Luc/H;->minHeightVertical:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic n()F
    .locals 1

    .line 1
    sget v0, Luc/H;->minWidthHorizontal:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic o()F
    .locals 1

    .line 1
    sget v0, Luc/H;->minWidthVertical:F

    .line 2
    .line 3
    return v0
.end method

.method public static valueOf(Ljava/lang/String;)Luc/H;
    .locals 1

    .line 1
    const-class v0, Luc/H;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Luc/H;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Luc/H;
    .locals 1

    .line 1
    sget-object v0, Luc/H;->$VALUES:[Luc/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Luc/H;

    .line 8
    .line 9
    return-object v0
.end method
