.class public final enum Lc3/j;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Landroidx/glance/appwidget/protobuf/z$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lc3/j;",
        ">;",
        "Landroidx/glance/appwidget/protobuf/z$a;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lc3/j;

.field public static final enum BACKGROUND_NODE:Lc3/j;

.field public static final BACKGROUND_NODE_VALUE:I = 0x1

.field public static final enum DEFAULT_IDENTITY:Lc3/j;

.field public static final DEFAULT_IDENTITY_VALUE:I

.field public static final enum UNRECOGNIZED:Lc3/j;

.field private static final internalValueMap:Landroidx/glance/appwidget/protobuf/z$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/z$b<",
            "Lc3/j;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lc3/j;

    .line 2
    .line 3
    const-string v1, "DEFAULT_IDENTITY"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lc3/j;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lc3/j;->DEFAULT_IDENTITY:Lc3/j;

    .line 10
    .line 11
    new-instance v1, Lc3/j;

    .line 12
    .line 13
    const-string v2, "BACKGROUND_NODE"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lc3/j;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lc3/j;->BACKGROUND_NODE:Lc3/j;

    .line 20
    .line 21
    new-instance v2, Lc3/j;

    .line 22
    .line 23
    const/4 v3, -0x1

    .line 24
    const-string v4, "UNRECOGNIZED"

    .line 25
    .line 26
    const/4 v5, 0x2

    .line 27
    invoke-direct {v2, v4, v5, v3}, Lc3/j;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v2, Lc3/j;->UNRECOGNIZED:Lc3/j;

    .line 31
    .line 32
    filled-new-array {v0, v1, v2}, [Lc3/j;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Lc3/j;->$VALUES:[Lc3/j;

    .line 37
    .line 38
    new-instance v0, Lc3/j$a;

    .line 39
    .line 40
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 41
    .line 42
    .line 43
    sput-object v0, Lc3/j;->internalValueMap:Landroidx/glance/appwidget/protobuf/z$b;

    .line 44
    .line 45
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
    iput p3, p0, Lc3/j;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lc3/j;
    .locals 1

    .line 1
    const-class v0, Lc3/j;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lc3/j;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lc3/j;
    .locals 1

    .line 1
    sget-object v0, Lc3/j;->$VALUES:[Lc3/j;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lc3/j;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lc3/j;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 1

    .line 1
    sget-object v0, Lc3/j;->UNRECOGNIZED:Lc3/j;

    .line 2
    .line 3
    if-eq p0, v0, :cond_0

    .line 4
    .line 5
    iget p0, p0, Lc3/j;->value:I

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
