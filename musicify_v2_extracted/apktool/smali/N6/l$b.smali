.class public final enum LN6/l$b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN6/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LN6/l$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LN6/l$b;

.field public static final enum ASCENDING_ORDER:LN6/l$b;

.field public static final enum DESCENDING_ORDER:LN6/l$b;

.field private static allValues:[LN6/l$b;


# instance fields
.field private ordering:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LN6/l$b;

    .line 2
    .line 3
    const-string v1, "ASCENDING_ORDER"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, LN6/l$b;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LN6/l$b;->ASCENDING_ORDER:LN6/l$b;

    .line 10
    .line 11
    new-instance v1, LN6/l$b;

    .line 12
    .line 13
    const-string v2, "DESCENDING_ORDER"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, LN6/l$b;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 20
    .line 21
    filled-new-array {v0, v1}, [LN6/l$b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, LN6/l$b;->$VALUES:[LN6/l$b;

    .line 26
    .line 27
    invoke-static {}, LN6/l$b;->values()[LN6/l$b;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, LN6/l$b;->allValues:[LN6/l$b;

    .line 32
    .line 33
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
    iput p3, p0, LN6/l$b;->ordering:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LN6/l$b;
    .locals 1

    .line 1
    const-class v0, LN6/l$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LN6/l$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LN6/l$b;
    .locals 1

    .line 1
    sget-object v0, LN6/l$b;->$VALUES:[LN6/l$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [LN6/l$b;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LN6/l$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LN6/l$b;->ordering:I

    .line 2
    .line 3
    return p0
.end method
