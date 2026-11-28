.class public final enum LU9/z;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LU9/z;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:LU9/z;

.field public static final enum b:LU9/z;

.field public static final enum c:LU9/z;

.field public static final enum d:LU9/z;

.field public static final enum e:LU9/z;

.field public static final enum f:LU9/z;

.field public static final synthetic g:[LU9/z;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LU9/z;

    .line 2
    .line 3
    const-string v1, "DEFAULT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LU9/z;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LU9/z;->a:LU9/z;

    .line 10
    .line 11
    new-instance v0, LU9/z;

    .line 12
    .line 13
    const-string v1, "EUCLIDEAN"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, LU9/z;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LU9/z;->b:LU9/z;

    .line 20
    .line 21
    new-instance v0, LU9/z;

    .line 22
    .line 23
    const-string v1, "COSINE"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, LU9/z;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LU9/z;->c:LU9/z;

    .line 30
    .line 31
    new-instance v0, LU9/z;

    .line 32
    .line 33
    const-string v1, "DOT_PRODUCT"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, LU9/z;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LU9/z;->d:LU9/z;

    .line 40
    .line 41
    new-instance v0, LU9/z;

    .line 42
    .line 43
    const-string v1, "GEO"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, LU9/z;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, LU9/z;->e:LU9/z;

    .line 50
    .line 51
    new-instance v0, LU9/z;

    .line 52
    .line 53
    const-string v1, "DOT_PRODUCT_NON_NORMALIZED"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, LU9/z;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LU9/z;->f:LU9/z;

    .line 60
    .line 61
    invoke-static {}, LU9/z;->a()[LU9/z;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, LU9/z;->g:[LU9/z;

    .line 66
    .line 67
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a()[LU9/z;
    .locals 3

    .line 1
    const/4 v0, 0x6

    .line 2
    new-array v0, v0, [LU9/z;

    .line 3
    .line 4
    sget-object v1, LU9/z;->a:LU9/z;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, LU9/z;->b:LU9/z;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, LU9/z;->c:LU9/z;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    sget-object v1, LU9/z;->d:LU9/z;

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    aput-object v1, v0, v2

    .line 23
    .line 24
    sget-object v1, LU9/z;->e:LU9/z;

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    aput-object v1, v0, v2

    .line 28
    .line 29
    sget-object v1, LU9/z;->f:LU9/z;

    .line 30
    .line 31
    const/4 v2, 0x5

    .line 32
    aput-object v1, v0, v2

    .line 33
    .line 34
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LU9/z;
    .locals 1

    .line 1
    const-class v0, LU9/z;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LU9/z;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LU9/z;
    .locals 1

    .line 1
    sget-object v0, LU9/z;->g:[LU9/z;

    .line 2
    .line 3
    invoke-virtual {v0}, [LU9/z;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LU9/z;

    .line 8
    .line 9
    return-object v0
.end method
