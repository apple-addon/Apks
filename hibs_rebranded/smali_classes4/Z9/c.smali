.class public final enum LZ9/c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LZ9/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:LZ9/c;

.field public static final enum c:LZ9/c;

.field public static final enum d:LZ9/c;

.field public static final enum e:LZ9/c;

.field public static final enum f:LZ9/c;

.field public static final enum g:LZ9/c;

.field public static final enum h:LZ9/c;

.field public static final synthetic i:[LZ9/c;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LZ9/c;

    .line 2
    .line 3
    const-string v1, "RESULT_ARRAY"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, LZ9/c;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LZ9/c;->b:LZ9/c;

    .line 11
    .line 12
    new-instance v0, LZ9/c;

    .line 13
    .line 14
    const-string v1, "TIME_SERIES"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, LZ9/c;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, LZ9/c;->c:LZ9/c;

    .line 21
    .line 22
    new-instance v0, LZ9/c;

    .line 23
    .line 24
    const-string v1, "SYNC"

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v2, v3}, LZ9/c;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, LZ9/c;->d:LZ9/c;

    .line 31
    .line 32
    new-instance v0, LZ9/c;

    .line 33
    .line 34
    const-string v1, "DEBUG_LOG"

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    invoke-direct {v0, v1, v3, v2}, LZ9/c;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, LZ9/c;->e:LZ9/c;

    .line 41
    .line 42
    new-instance v0, LZ9/c;

    .line 43
    .line 44
    const-string v1, "ADMIN"

    .line 45
    .line 46
    const/4 v3, 0x5

    .line 47
    invoke-direct {v0, v1, v2, v3}, LZ9/c;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v0, LZ9/c;->f:LZ9/c;

    .line 51
    .line 52
    new-instance v0, LZ9/c;

    .line 53
    .line 54
    const-string v1, "TREES"

    .line 55
    .line 56
    const/4 v2, 0x6

    .line 57
    invoke-direct {v0, v1, v3, v2}, LZ9/c;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v0, LZ9/c;->g:LZ9/c;

    .line 61
    .line 62
    new-instance v0, LZ9/c;

    .line 63
    .line 64
    const-string v1, "SYNC_SERVER"

    .line 65
    .line 66
    const/4 v3, 0x7

    .line 67
    invoke-direct {v0, v1, v2, v3}, LZ9/c;-><init>(Ljava/lang/String;II)V

    .line 68
    .line 69
    .line 70
    sput-object v0, LZ9/c;->h:LZ9/c;

    .line 71
    .line 72
    invoke-static {}, LZ9/c;->a()[LZ9/c;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    sput-object v0, LZ9/c;->i:[LZ9/c;

    .line 77
    .line 78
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
    iput p3, p0, LZ9/c;->a:I

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a()[LZ9/c;
    .locals 3

    .line 1
    const/4 v0, 0x7

    .line 2
    new-array v0, v0, [LZ9/c;

    .line 3
    .line 4
    sget-object v1, LZ9/c;->b:LZ9/c;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, LZ9/c;->c:LZ9/c;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, LZ9/c;->d:LZ9/c;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    sget-object v1, LZ9/c;->e:LZ9/c;

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    aput-object v1, v0, v2

    .line 23
    .line 24
    sget-object v1, LZ9/c;->f:LZ9/c;

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    aput-object v1, v0, v2

    .line 28
    .line 29
    sget-object v1, LZ9/c;->g:LZ9/c;

    .line 30
    .line 31
    const/4 v2, 0x5

    .line 32
    aput-object v1, v0, v2

    .line 33
    .line 34
    sget-object v1, LZ9/c;->h:LZ9/c;

    .line 35
    .line 36
    const/4 v2, 0x6

    .line 37
    aput-object v1, v0, v2

    .line 38
    .line 39
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LZ9/c;
    .locals 1

    .line 1
    const-class v0, LZ9/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LZ9/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LZ9/c;
    .locals 1

    .line 1
    sget-object v0, LZ9/c;->i:[LZ9/c;

    .line 2
    .line 3
    invoke-virtual {v0}, [LZ9/c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LZ9/c;

    .line 8
    .line 9
    return-object v0
.end method
