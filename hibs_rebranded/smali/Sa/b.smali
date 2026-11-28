.class public final enum LSa/b;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LSa/b;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:LSa/b;

.field public static final enum c:LSa/b;

.field public static final enum d:LSa/b;

.field public static final enum e:LSa/b;

.field public static final enum f:LSa/b;

.field public static final synthetic g:[LSa/b;


# instance fields
.field public a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v0, LSa/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, ""

    .line 5
    .line 6
    const-string v3, "DEFAULT"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LSa/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LSa/b;->b:LSa/b;

    .line 12
    .line 13
    new-instance v2, LSa/b;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    const-string v4, "header"

    .line 17
    .line 18
    const-string v5, "HEADER"

    .line 19
    .line 20
    invoke-direct {v2, v5, v3, v4}, LSa/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v2, LSa/b;->c:LSa/b;

    .line 24
    .line 25
    new-instance v4, LSa/b;

    .line 26
    .line 27
    const/4 v5, 0x2

    .line 28
    const-string v6, "query"

    .line 29
    .line 30
    const-string v7, "QUERY"

    .line 31
    .line 32
    invoke-direct {v4, v7, v5, v6}, LSa/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v4, LSa/b;->d:LSa/b;

    .line 36
    .line 37
    new-instance v6, LSa/b;

    .line 38
    .line 39
    const/4 v7, 0x3

    .line 40
    const-string v8, "path"

    .line 41
    .line 42
    const-string v9, "PATH"

    .line 43
    .line 44
    invoke-direct {v6, v9, v7, v8}, LSa/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v6, LSa/b;->e:LSa/b;

    .line 48
    .line 49
    new-instance v8, LSa/b;

    .line 50
    .line 51
    const/4 v9, 0x4

    .line 52
    const-string v10, "cookie"

    .line 53
    .line 54
    const-string v11, "COOKIE"

    .line 55
    .line 56
    invoke-direct {v8, v11, v9, v10}, LSa/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v8, LSa/b;->f:LSa/b;

    .line 60
    .line 61
    const/4 v10, 0x5

    .line 62
    new-array v10, v10, [LSa/b;

    .line 63
    .line 64
    aput-object v0, v10, v1

    .line 65
    .line 66
    aput-object v2, v10, v3

    .line 67
    .line 68
    aput-object v4, v10, v5

    .line 69
    .line 70
    aput-object v6, v10, v7

    .line 71
    .line 72
    aput-object v8, v10, v9

    .line 73
    .line 74
    sput-object v10, LSa/b;->g:[LSa/b;

    .line 75
    .line 76
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LSa/b;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LSa/b;
    .locals 1

    .line 1
    const-class v0, LSa/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LSa/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LSa/b;
    .locals 1

    .line 1
    sget-object v0, LSa/b;->g:[LSa/b;

    .line 2
    .line 3
    invoke-virtual {v0}, [LSa/b;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LSa/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LSa/b;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
