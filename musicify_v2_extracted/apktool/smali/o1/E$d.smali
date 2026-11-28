.class public final enum Lo1/E$d;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo1/E;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lo1/E$d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lo1/E$d;

.field public static final enum Idle:Lo1/E$d;

.field public static final enum LayingOut:Lo1/E$d;

.field public static final enum LookaheadLayingOut:Lo1/E$d;

.field public static final enum LookaheadMeasuring:Lo1/E$d;

.field public static final enum Measuring:Lo1/E$d;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lo1/E$d;

    .line 2
    .line 3
    const-string v1, "Measuring"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lo1/E$d;->Measuring:Lo1/E$d;

    .line 10
    .line 11
    new-instance v1, Lo1/E$d;

    .line 12
    .line 13
    const-string v2, "LookaheadMeasuring"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lo1/E$d;->LookaheadMeasuring:Lo1/E$d;

    .line 20
    .line 21
    new-instance v2, Lo1/E$d;

    .line 22
    .line 23
    const-string v3, "LayingOut"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lo1/E$d;->LayingOut:Lo1/E$d;

    .line 30
    .line 31
    new-instance v3, Lo1/E$d;

    .line 32
    .line 33
    const-string v4, "LookaheadLayingOut"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lo1/E$d;->LookaheadLayingOut:Lo1/E$d;

    .line 40
    .line 41
    new-instance v4, Lo1/E$d;

    .line 42
    .line 43
    const-string v5, "Idle"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Lo1/E$d;->Idle:Lo1/E$d;

    .line 50
    .line 51
    filled-new-array {v0, v1, v2, v3, v4}, [Lo1/E$d;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lo1/E$d;->$VALUES:[Lo1/E$d;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Lo1/E$d;->$ENTRIES:Lhi/a;

    .line 62
    .line 63
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lo1/E$d;
    .locals 1

    .line 1
    const-class v0, Lo1/E$d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lo1/E$d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lo1/E$d;
    .locals 1

    .line 1
    sget-object v0, Lo1/E$d;->$VALUES:[Lo1/E$d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lo1/E$d;

    .line 8
    .line 9
    return-object v0
.end method
