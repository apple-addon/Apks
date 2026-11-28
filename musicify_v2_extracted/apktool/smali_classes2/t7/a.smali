.class public final enum Lt7/a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lt7/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lt7/a;

.field public static final enum Standard:Lt7/a;

.field public static final enum Uber:Lt7/a;


# instance fields
.field private final end:F

.field private final start:F


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lt7/a;

    .line 2
    .line 3
    const-string v1, "Uber"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const v3, 0x3e472b02    # 0.1945f

    .line 7
    .line 8
    .line 9
    const v4, 0x3efb4a23    # 0.4908f

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1, v2, v3, v4}, Lt7/a;-><init>(Ljava/lang/String;IFF)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lt7/a;->Uber:Lt7/a;

    .line 16
    .line 17
    new-instance v1, Lt7/a;

    .line 18
    .line 19
    const-string v2, "Standard"

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    const v4, 0x3e00d1b7    # 0.1258f

    .line 23
    .line 24
    .line 25
    const v5, 0x3edfbe77    # 0.437f

    .line 26
    .line 27
    .line 28
    invoke-direct {v1, v2, v3, v4, v5}, Lt7/a;-><init>(Ljava/lang/String;IFF)V

    .line 29
    .line 30
    .line 31
    sput-object v1, Lt7/a;->Standard:Lt7/a;

    .line 32
    .line 33
    filled-new-array {v0, v1}, [Lt7/a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sput-object v0, Lt7/a;->$VALUES:[Lt7/a;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lt7/a;->$ENTRIES:Lhi/a;

    .line 44
    .line 45
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IFF)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FF)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lt7/a;->start:F

    .line 5
    .line 6
    iput p4, p0, Lt7/a;->end:F

    .line 7
    .line 8
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lt7/a;
    .locals 1

    .line 1
    const-class v0, Lt7/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lt7/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lt7/a;
    .locals 1

    .line 1
    sget-object v0, Lt7/a;->$VALUES:[Lt7/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lt7/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()F
    .locals 0

    .line 1
    iget p0, p0, Lt7/a;->end:F

    .line 2
    .line 3
    return p0
.end method

.method public final e()F
    .locals 0

    .line 1
    iget p0, p0, Lt7/a;->start:F

    .line 2
    .line 3
    return p0
.end method
