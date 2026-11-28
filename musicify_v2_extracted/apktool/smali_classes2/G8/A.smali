.class public final enum LG8/A;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LG8/A;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LG8/A;

.field public static final enum DOWNLOADED:LG8/A;

.field public static final enum DOWNLOADING:LG8/A;

.field public static final enum IDLE:LG8/A;

.field public static final enum NONE:LG8/A;

.field public static final enum PAUSED:LG8/A;

.field public static final enum PREPARED:LG8/A;


# instance fields
.field private final state:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, LG8/A;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, -0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, LG8/A;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LG8/A;->NONE:LG8/A;

    .line 11
    .line 12
    new-instance v1, LG8/A;

    .line 13
    .line 14
    const-string v3, "IDLE"

    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    invoke-direct {v1, v3, v4, v2}, LG8/A;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v1, LG8/A;->IDLE:LG8/A;

    .line 21
    .line 22
    new-instance v2, LG8/A;

    .line 23
    .line 24
    const-string v3, "PREPARED"

    .line 25
    .line 26
    const/4 v5, 0x2

    .line 27
    invoke-direct {v2, v3, v5, v4}, LG8/A;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v2, LG8/A;->PREPARED:LG8/A;

    .line 31
    .line 32
    new-instance v3, LG8/A;

    .line 33
    .line 34
    const-string v4, "DOWNLOADING"

    .line 35
    .line 36
    const/4 v6, 0x3

    .line 37
    invoke-direct {v3, v4, v6, v5}, LG8/A;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v3, LG8/A;->DOWNLOADING:LG8/A;

    .line 41
    .line 42
    new-instance v4, LG8/A;

    .line 43
    .line 44
    const-string v5, "DOWNLOADED"

    .line 45
    .line 46
    const/4 v7, 0x4

    .line 47
    invoke-direct {v4, v5, v7, v6}, LG8/A;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v4, LG8/A;->DOWNLOADED:LG8/A;

    .line 51
    .line 52
    new-instance v5, LG8/A;

    .line 53
    .line 54
    const-string v6, "PAUSED"

    .line 55
    .line 56
    const/4 v8, 0x5

    .line 57
    invoke-direct {v5, v6, v8, v7}, LG8/A;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v5, LG8/A;->PAUSED:LG8/A;

    .line 61
    .line 62
    filled-new-array/range {v0 .. v5}, [LG8/A;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sput-object v0, LG8/A;->$VALUES:[LG8/A;

    .line 67
    .line 68
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sput-object v0, LG8/A;->$ENTRIES:Lhi/a;

    .line 73
    .line 74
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
    iput p3, p0, LG8/A;->state:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LG8/A;
    .locals 1

    .line 1
    const-class v0, LG8/A;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LG8/A;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LG8/A;
    .locals 1

    .line 1
    sget-object v0, LG8/A;->$VALUES:[LG8/A;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LG8/A;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LG8/A;->state:I

    .line 2
    .line 3
    return p0
.end method
