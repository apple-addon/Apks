.class public final enum LSa/H;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LSa/H;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LSa/H;

.field public static final enum INTERNAL_FEATURES:LSa/H;

.field public static final enum JINGLE_IP:LSa/H;


# instance fields
.field private final placeholderRes:Ljava/lang/Integer;

.field private final subtitleRes:Ljava/lang/Integer;

.field private final titleRes:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LSa/H;

    .line 2
    .line 3
    const v1, 0x7f1403f4

    .line 4
    .line 5
    .line 6
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v4

    .line 10
    const v1, 0x7f1403f5

    .line 11
    .line 12
    .line 13
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    const/4 v2, 0x0

    .line 18
    const v3, 0x7f1403f3

    .line 19
    .line 20
    .line 21
    const-string v1, "INTERNAL_FEATURES"

    .line 22
    .line 23
    invoke-direct/range {v0 .. v5}, LSa/H;-><init>(Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/Integer;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LSa/H;->INTERNAL_FEATURES:LSa/H;

    .line 27
    .line 28
    new-instance v1, LSa/H;

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const-string v2, "JINGLE_IP"

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    const v4, 0x7f1403cf

    .line 36
    .line 37
    .line 38
    invoke-direct/range {v1 .. v6}, LSa/H;-><init>(Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/Integer;)V

    .line 39
    .line 40
    .line 41
    sput-object v1, LSa/H;->JINGLE_IP:LSa/H;

    .line 42
    .line 43
    filled-new-array {v0, v1}, [LSa/H;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, LSa/H;->$VALUES:[LSa/H;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, LSa/H;->$ENTRIES:Lhi/a;

    .line 54
    .line 55
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, LSa/H;->titleRes:I

    .line 5
    .line 6
    iput-object p4, p0, LSa/H;->subtitleRes:Ljava/lang/Integer;

    .line 7
    .line 8
    iput-object p5, p0, LSa/H;->placeholderRes:Ljava/lang/Integer;

    .line 9
    .line 10
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LSa/H;
    .locals 1

    .line 1
    const-class v0, LSa/H;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LSa/H;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LSa/H;
    .locals 1

    .line 1
    sget-object v0, LSa/H;->$VALUES:[LSa/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LSa/H;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, LSa/H;->placeholderRes:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, LSa/H;->subtitleRes:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, LSa/H;->titleRes:I

    .line 2
    .line 3
    return p0
.end method
