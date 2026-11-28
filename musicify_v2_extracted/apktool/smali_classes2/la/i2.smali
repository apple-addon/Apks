.class public final enum Lla/i2;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lla/i2;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lla/i2;

.field public static final enum Landscape:Lla/i2;

.field public static final enum Portrait:Lla/i2;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lla/i2;

    .line 2
    .line 3
    const-string v1, "Portrait"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lla/i2;->Portrait:Lla/i2;

    .line 10
    .line 11
    new-instance v1, Lla/i2;

    .line 12
    .line 13
    const-string v2, "Landscape"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lla/i2;->Landscape:Lla/i2;

    .line 20
    .line 21
    filled-new-array {v0, v1}, [Lla/i2;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lla/i2;->$VALUES:[Lla/i2;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lla/i2;->$ENTRIES:Lhi/a;

    .line 32
    .line 33
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lla/i2;
    .locals 1

    .line 1
    const-class v0, Lla/i2;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lla/i2;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lla/i2;
    .locals 1

    .line 1
    sget-object v0, Lla/i2;->$VALUES:[Lla/i2;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lla/i2;

    .line 8
    .line 9
    return-object v0
.end method
