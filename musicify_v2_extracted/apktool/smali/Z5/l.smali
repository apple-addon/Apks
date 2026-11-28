.class public final enum LZ5/l;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LZ5/l;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LZ5/l;

.field public static final enum IGNORE:LZ5/l;

.field public static final enum RESPECT_ALL:LZ5/l;

.field public static final enum RESPECT_PERFORMANCE:LZ5/l;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, LZ5/l;

    .line 2
    .line 3
    const-string v1, "IGNORE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LZ5/l;->IGNORE:LZ5/l;

    .line 10
    .line 11
    new-instance v1, LZ5/l;

    .line 12
    .line 13
    const-string v2, "RESPECT_PERFORMANCE"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LZ5/l;->RESPECT_PERFORMANCE:LZ5/l;

    .line 20
    .line 21
    new-instance v2, LZ5/l;

    .line 22
    .line 23
    const-string v3, "RESPECT_ALL"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, LZ5/l;->RESPECT_ALL:LZ5/l;

    .line 30
    .line 31
    filled-new-array {v0, v1, v2}, [LZ5/l;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, LZ5/l;->$VALUES:[LZ5/l;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, LZ5/l;->$ENTRIES:Lhi/a;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)LZ5/l;
    .locals 1

    .line 1
    const-class v0, LZ5/l;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LZ5/l;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LZ5/l;
    .locals 1

    .line 1
    sget-object v0, LZ5/l;->$VALUES:[LZ5/l;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LZ5/l;

    .line 8
    .line 9
    return-object v0
.end method
