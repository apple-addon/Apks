.class public final enum LSb/T4;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LSb/T4;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LSb/T4;

.field public static final enum NONE:LSb/T4;

.field public static final enum PINS:LSb/T4;

.field public static final enum PLAYLIST_PLAYGROUND:LSb/T4;

.field public static final enum RED_CARPET:LSb/T4;


# instance fields
.field private final expiresAfterDays:J


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, LSb/T4;

    .line 2
    .line 3
    const-wide/16 v1, 0x7

    .line 4
    .line 5
    const-string v3, "RED_CARPET"

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    invoke-direct {v0, v4, v1, v2, v3}, LSb/T4;-><init>(IJLjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LSb/T4;->RED_CARPET:LSb/T4;

    .line 12
    .line 13
    new-instance v1, LSb/T4;

    .line 14
    .line 15
    const-string v2, "PLAYLIST_PLAYGROUND"

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    const-wide/16 v4, 0x5a

    .line 19
    .line 20
    invoke-direct {v1, v3, v4, v5, v2}, LSb/T4;-><init>(IJLjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, LSb/T4;->PLAYLIST_PLAYGROUND:LSb/T4;

    .line 24
    .line 25
    new-instance v2, LSb/T4;

    .line 26
    .line 27
    const-string v3, "PINS"

    .line 28
    .line 29
    const/4 v6, 0x2

    .line 30
    invoke-direct {v2, v6, v4, v5, v3}, LSb/T4;-><init>(IJLjava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sput-object v2, LSb/T4;->PINS:LSb/T4;

    .line 34
    .line 35
    new-instance v3, LSb/T4;

    .line 36
    .line 37
    const-wide/16 v4, 0x0

    .line 38
    .line 39
    const-string v6, "NONE"

    .line 40
    .line 41
    const/4 v7, 0x3

    .line 42
    invoke-direct {v3, v7, v4, v5, v6}, LSb/T4;-><init>(IJLjava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sput-object v3, LSb/T4;->NONE:LSb/T4;

    .line 46
    .line 47
    filled-new-array {v0, v1, v2, v3}, [LSb/T4;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, LSb/T4;->$VALUES:[LSb/T4;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    sput-object v0, LSb/T4;->$ENTRIES:Lhi/a;

    .line 58
    .line 59
    return-void
.end method

.method public constructor <init>(IJLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p4, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, LSb/T4;->expiresAfterDays:J

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LSb/T4;
    .locals 1

    .line 1
    const-class v0, LSb/T4;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LSb/T4;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LSb/T4;
    .locals 1

    .line 1
    sget-object v0, LSb/T4;->$VALUES:[LSb/T4;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LSb/T4;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, LSb/T4;->expiresAfterDays:J

    .line 2
    .line 3
    return-wide v0
.end method
