.class public final enum Lׅ/xz;
.super Ljava/lang/Enum;
.source "_"


# static fields
.field public static final A:Lׅ/za0;

.field public static final synthetic K:[Lׅ/xz;

.field public static final enum X:Lׅ/xz;

.field public static final enum x:Lׅ/xz;

.field public static final enum y:Lׅ/xz;


# instance fields
.field public final B:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lׅ/xz;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lׅ/xz;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/xz;->X:Lׅ/xz;

    .line 10
    .line 11
    new-instance v1, Lׅ/xz;

    .line 12
    .line 13
    const-string v3, "ASSIGN"

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    invoke-direct {v1, v3, v4, v4}, Lׅ/xz;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lׅ/xz;->x:Lׅ/xz;

    .line 20
    .line 21
    new-instance v3, Lׅ/xz;

    .line 22
    .line 23
    const/4 v5, -0x1

    .line 24
    const-string v6, "UNASSIGN"

    .line 25
    .line 26
    const/4 v7, 0x2

    .line 27
    invoke-direct {v3, v6, v7, v5}, Lׅ/xz;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v3, Lׅ/xz;->y:Lׅ/xz;

    .line 31
    .line 32
    const/4 v5, 0x3

    .line 33
    new-array v5, v5, [Lׅ/xz;

    .line 34
    .line 35
    aput-object v0, v5, v2

    .line 36
    .line 37
    aput-object v1, v5, v4

    .line 38
    .line 39
    aput-object v3, v5, v7

    .line 40
    .line 41
    sput-object v5, Lׅ/xz;->K:[Lׅ/xz;

    .line 42
    .line 43
    new-instance v0, Lׅ/za0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/xz;->A:Lׅ/za0;

    .line 49
    .line 50
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lׅ/xz;->B:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lׅ/xz;
    .locals 1

    .line 1
    const-class v0, Lׅ/xz;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lׅ/xz;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lׅ/xz;
    .locals 1

    .line 1
    sget-object v0, Lׅ/xz;->K:[Lׅ/xz;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lׅ/xz;

    .line 8
    .line 9
    return-object v0
.end method
