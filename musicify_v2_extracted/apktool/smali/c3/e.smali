.class public final enum Lc3/e;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Landroidx/glance/appwidget/protobuf/z$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lc3/e;",
        ">;",
        "Landroidx/glance/appwidget/protobuf/z$a;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lc3/e;

.field public static final enum CENTER_HORIZONTALLY:Lc3/e;

.field public static final CENTER_HORIZONTALLY_VALUE:I = 0x2

.field public static final enum END:Lc3/e;

.field public static final END_VALUE:I = 0x3

.field public static final enum START:Lc3/e;

.field public static final START_VALUE:I = 0x1

.field public static final enum UNRECOGNIZED:Lc3/e;

.field public static final enum UNSPECIFIED_HORIZONTAL_ALIGNMENT:Lc3/e;

.field public static final UNSPECIFIED_HORIZONTAL_ALIGNMENT_VALUE:I

.field private static final internalValueMap:Landroidx/glance/appwidget/protobuf/z$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/z$b<",
            "Lc3/e;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lc3/e;

    .line 2
    .line 3
    const-string v1, "UNSPECIFIED_HORIZONTAL_ALIGNMENT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lc3/e;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lc3/e;->UNSPECIFIED_HORIZONTAL_ALIGNMENT:Lc3/e;

    .line 10
    .line 11
    new-instance v1, Lc3/e;

    .line 12
    .line 13
    const-string v2, "START"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lc3/e;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lc3/e;->START:Lc3/e;

    .line 20
    .line 21
    new-instance v2, Lc3/e;

    .line 22
    .line 23
    const-string v3, "CENTER_HORIZONTALLY"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lc3/e;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lc3/e;->CENTER_HORIZONTALLY:Lc3/e;

    .line 30
    .line 31
    new-instance v3, Lc3/e;

    .line 32
    .line 33
    const-string v4, "END"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, Lc3/e;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lc3/e;->END:Lc3/e;

    .line 40
    .line 41
    new-instance v4, Lc3/e;

    .line 42
    .line 43
    const/4 v5, -0x1

    .line 44
    const-string v6, "UNRECOGNIZED"

    .line 45
    .line 46
    const/4 v7, 0x4

    .line 47
    invoke-direct {v4, v6, v7, v5}, Lc3/e;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v4, Lc3/e;->UNRECOGNIZED:Lc3/e;

    .line 51
    .line 52
    filled-new-array {v0, v1, v2, v3, v4}, [Lc3/e;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sput-object v0, Lc3/e;->$VALUES:[Lc3/e;

    .line 57
    .line 58
    new-instance v0, Lc3/e$a;

    .line 59
    .line 60
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 61
    .line 62
    .line 63
    sput-object v0, Lc3/e;->internalValueMap:Landroidx/glance/appwidget/protobuf/z$b;

    .line 64
    .line 65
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
    iput p3, p0, Lc3/e;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lc3/e;
    .locals 1

    .line 1
    const-class v0, Lc3/e;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lc3/e;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lc3/e;
    .locals 1

    .line 1
    sget-object v0, Lc3/e;->$VALUES:[Lc3/e;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lc3/e;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lc3/e;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 1

    .line 1
    sget-object v0, Lc3/e;->UNRECOGNIZED:Lc3/e;

    .line 2
    .line 3
    if-eq p0, v0, :cond_0

    .line 4
    .line 5
    iget p0, p0, Lc3/e;->value:I

    .line 6
    .line 7
    return p0

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v0, "Can\'t get the number of an unknown enum value."

    .line 11
    .line 12
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
.end method
