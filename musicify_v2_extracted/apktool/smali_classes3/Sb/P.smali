.class public final enum LSb/P;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LSb/P;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LSb/P;

.field public static final enum DolbyAtmos:LSb/P;

.field public static final enum HiResLossless:LSb/P;

.field public static final enum Lossless:LSb/P;


# instance fields
.field private final audioVariant:I

.field private final contentDescription:I

.field private final iconRes:I

.field private final labelRes:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, LSb/P;

    .line 2
    .line 3
    const v3, 0x7f08062f

    .line 4
    .line 5
    .line 6
    const/4 v4, 0x0

    .line 7
    const-string v1, "DolbyAtmos"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v5, 0x4

    .line 11
    const v6, 0x7f140234

    .line 12
    .line 13
    .line 14
    invoke-direct/range {v0 .. v6}, LSb/P;-><init>(Ljava/lang/String;IILjava/lang/Integer;II)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LSb/P;->DolbyAtmos:LSb/P;

    .line 18
    .line 19
    new-instance v1, LSb/P;

    .line 20
    .line 21
    const v2, 0x7f1407e9

    .line 22
    .line 23
    .line 24
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    const/4 v3, 0x1

    .line 29
    const v4, 0x7f080630

    .line 30
    .line 31
    .line 32
    const-string v2, "Lossless"

    .line 33
    .line 34
    const/4 v6, 0x2

    .line 35
    const v7, 0x7f14023f

    .line 36
    .line 37
    .line 38
    invoke-direct/range {v1 .. v7}, LSb/P;-><init>(Ljava/lang/String;IILjava/lang/Integer;II)V

    .line 39
    .line 40
    .line 41
    sput-object v1, LSb/P;->Lossless:LSb/P;

    .line 42
    .line 43
    new-instance v2, LSb/P;

    .line 44
    .line 45
    const v3, 0x7f1407e8

    .line 46
    .line 47
    .line 48
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    const/4 v4, 0x2

    .line 53
    const v5, 0x7f080630

    .line 54
    .line 55
    .line 56
    const-string v3, "HiResLossless"

    .line 57
    .line 58
    const/4 v7, 0x3

    .line 59
    const v8, 0x7f14023e

    .line 60
    .line 61
    .line 62
    invoke-direct/range {v2 .. v8}, LSb/P;-><init>(Ljava/lang/String;IILjava/lang/Integer;II)V

    .line 63
    .line 64
    .line 65
    sput-object v2, LSb/P;->HiResLossless:LSb/P;

    .line 66
    .line 67
    filled-new-array {v0, v1, v2}, [LSb/P;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, LSb/P;->$VALUES:[LSb/P;

    .line 72
    .line 73
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sput-object v0, LSb/P;->$ENTRIES:Lhi/a;

    .line 78
    .line 79
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IILjava/lang/Integer;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Integer;",
            "II)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, LSb/P;->iconRes:I

    .line 5
    .line 6
    iput-object p4, p0, LSb/P;->labelRes:Ljava/lang/Integer;

    .line 7
    .line 8
    iput p5, p0, LSb/P;->audioVariant:I

    .line 9
    .line 10
    iput p6, p0, LSb/P;->contentDescription:I

    .line 11
    .line 12
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LSb/P;
    .locals 1

    .line 1
    const-class v0, LSb/P;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LSb/P;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LSb/P;
    .locals 1

    .line 1
    sget-object v0, LSb/P;->$VALUES:[LSb/P;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LSb/P;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LSb/P;->audioVariant:I

    .line 2
    .line 3
    return p0
.end method

.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, LSb/P;->contentDescription:I

    .line 2
    .line 3
    return p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, LSb/P;->iconRes:I

    .line 2
    .line 3
    return p0
.end method

.method public final n()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, LSb/P;->labelRes:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method
