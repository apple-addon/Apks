.class public final enum Luj/p0;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Luj/p0;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Luj/p0;

.field public static final enum INVARIANT:Luj/p0;

.field public static final enum IN_VARIANCE:Luj/p0;

.field public static final enum OUT_VARIANCE:Luj/p0;


# instance fields
.field private final allowsInPosition:Z

.field private final allowsOutPosition:Z

.field private final label:Ljava/lang/String;

.field private final superpositionFactor:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Luj/p0;

    .line 2
    .line 3
    const-string v3, ""

    .line 4
    .line 5
    const/4 v4, 0x1

    .line 6
    const-string v1, "INVARIANT"

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v5, 0x1

    .line 10
    const/4 v6, 0x0

    .line 11
    invoke-direct/range {v0 .. v6}, Luj/p0;-><init>(Ljava/lang/String;ILjava/lang/String;ZZI)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Luj/p0;->INVARIANT:Luj/p0;

    .line 15
    .line 16
    new-instance v1, Luj/p0;

    .line 17
    .line 18
    const-string v4, "in"

    .line 19
    .line 20
    const-string v2, "IN_VARIANCE"

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    const/4 v7, -0x1

    .line 24
    invoke-direct/range {v1 .. v7}, Luj/p0;-><init>(Ljava/lang/String;ILjava/lang/String;ZZI)V

    .line 25
    .line 26
    .line 27
    sput-object v1, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 28
    .line 29
    new-instance v2, Luj/p0;

    .line 30
    .line 31
    const-string v5, "out"

    .line 32
    .line 33
    const-string v3, "OUT_VARIANCE"

    .line 34
    .line 35
    const/4 v4, 0x2

    .line 36
    const/4 v7, 0x1

    .line 37
    const/4 v8, 0x1

    .line 38
    invoke-direct/range {v2 .. v8}, Luj/p0;-><init>(Ljava/lang/String;ILjava/lang/String;ZZI)V

    .line 39
    .line 40
    .line 41
    sput-object v2, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 42
    .line 43
    filled-new-array {v0, v1, v2}, [Luj/p0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Luj/p0;->$VALUES:[Luj/p0;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Luj/p0;->$ENTRIES:Lhi/a;

    .line 54
    .line 55
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;ZZI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "ZZI)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Luj/p0;->label:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p4, p0, Luj/p0;->allowsInPosition:Z

    .line 7
    .line 8
    iput-boolean p5, p0, Luj/p0;->allowsOutPosition:Z

    .line 9
    .line 10
    iput p6, p0, Luj/p0;->superpositionFactor:I

    .line 11
    .line 12
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Luj/p0;
    .locals 1

    .line 1
    const-class v0, Luj/p0;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Luj/p0;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Luj/p0;
    .locals 1

    .line 1
    sget-object v0, Luj/p0;->$VALUES:[Luj/p0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Luj/p0;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Luj/p0;->allowsOutPosition:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getLabel()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/p0;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/p0;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
