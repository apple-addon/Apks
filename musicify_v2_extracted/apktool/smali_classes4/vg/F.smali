.class public final enum Lvg/F;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lvg/F;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lvg/F;

.field public static final enum APP_STORE:Lvg/F;

.field public static final enum DEVELOPER:Lvg/F;

.field public static final enum TEST_DISTRIBUTION:Lvg/F;

.field public static final enum USER_SIDELOAD:Lvg/F;


# instance fields
.field private final id:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lvg/F;

    .line 2
    .line 3
    const-string v1, "DEVELOPER"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lvg/F;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lvg/F;->DEVELOPER:Lvg/F;

    .line 11
    .line 12
    new-instance v1, Lvg/F;

    .line 13
    .line 14
    const-string v2, "USER_SIDELOAD"

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    invoke-direct {v1, v2, v3, v4}, Lvg/F;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v1, Lvg/F;->USER_SIDELOAD:Lvg/F;

    .line 21
    .line 22
    new-instance v2, Lvg/F;

    .line 23
    .line 24
    const-string v3, "TEST_DISTRIBUTION"

    .line 25
    .line 26
    const/4 v5, 0x3

    .line 27
    invoke-direct {v2, v3, v4, v5}, Lvg/F;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v2, Lvg/F;->TEST_DISTRIBUTION:Lvg/F;

    .line 31
    .line 32
    new-instance v3, Lvg/F;

    .line 33
    .line 34
    const-string v4, "APP_STORE"

    .line 35
    .line 36
    const/4 v6, 0x4

    .line 37
    invoke-direct {v3, v4, v5, v6}, Lvg/F;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v3, Lvg/F;->APP_STORE:Lvg/F;

    .line 41
    .line 42
    filled-new-array {v0, v1, v2, v3}, [Lvg/F;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, Lvg/F;->$VALUES:[Lvg/F;

    .line 47
    .line 48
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
    iput p3, p0, Lvg/F;->id:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lvg/F;
    .locals 1

    .line 1
    const-class v0, Lvg/F;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lvg/F;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lvg/F;
    .locals 1

    .line 1
    sget-object v0, Lvg/F;->$VALUES:[Lvg/F;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lvg/F;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lvg/F;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getId()I
    .locals 0

    .line 1
    iget p0, p0, Lvg/F;->id:I

    .line 2
    .line 3
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget p0, p0, Lvg/F;->id:I

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
