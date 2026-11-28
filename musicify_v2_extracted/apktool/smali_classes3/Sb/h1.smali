.class public final enum LSb/h1;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LSb/h1;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LSb/h1;

.field public static final enum FAIL_RETRY_SUGGESTED:LSb/h1;

.field public static final enum NETWORK_FAIL:LSb/h1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LSb/h1;

    .line 2
    .line 3
    const-string v1, "NETWORK_FAIL"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LSb/h1;->NETWORK_FAIL:LSb/h1;

    .line 10
    .line 11
    new-instance v1, LSb/h1;

    .line 12
    .line 13
    const-string v2, "FAIL_RETRY_SUGGESTED"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LSb/h1;->FAIL_RETRY_SUGGESTED:LSb/h1;

    .line 20
    .line 21
    filled-new-array {v0, v1}, [LSb/h1;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, LSb/h1;->$VALUES:[LSb/h1;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, LSb/h1;->$ENTRIES:Lhi/a;

    .line 32
    .line 33
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)LSb/h1;
    .locals 1

    .line 1
    const-class v0, LSb/h1;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LSb/h1;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LSb/h1;
    .locals 1

    .line 1
    sget-object v0, LSb/h1;->$VALUES:[LSb/h1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LSb/h1;

    .line 8
    .line 9
    return-object v0
.end method
