.class public final enum Li7/b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Li7/b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Li7/b;

.field public static final enum LARGE:Li7/b;

.field public static final enum MEDIUM:Li7/b;

.field public static final enum SMALL:Li7/b;


# instance fields
.field private final widthInPx:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Li7/b;

    .line 2
    .line 3
    const/16 v1, 0x258

    .line 4
    .line 5
    const-string v2, "LARGE"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Li7/b;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Li7/b;->LARGE:Li7/b;

    .line 12
    .line 13
    new-instance v1, Li7/b;

    .line 14
    .line 15
    const/16 v2, 0x15e

    .line 16
    .line 17
    const-string v3, "MEDIUM"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v1, v3, v4, v2}, Li7/b;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Li7/b;->MEDIUM:Li7/b;

    .line 24
    .line 25
    new-instance v2, Li7/b;

    .line 26
    .line 27
    const/16 v3, 0x64

    .line 28
    .line 29
    const-string v4, "SMALL"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v2, v4, v5, v3}, Li7/b;-><init>(Ljava/lang/String;II)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Li7/b;->SMALL:Li7/b;

    .line 36
    .line 37
    filled-new-array {v0, v1, v2}, [Li7/b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Li7/b;->$VALUES:[Li7/b;

    .line 42
    .line 43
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
    iput p3, p0, Li7/b;->widthInPx:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Li7/b;
    .locals 1

    .line 1
    const-class v0, Li7/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Li7/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Li7/b;
    .locals 1

    .line 1
    sget-object v0, Li7/b;->$VALUES:[Li7/b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Li7/b;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Li7/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, Li7/b;->widthInPx:I

    .line 2
    .line 3
    return p0
.end method
