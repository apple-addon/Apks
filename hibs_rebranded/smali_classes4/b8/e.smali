.class public final enum Lb8/e;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lcom/hierynomus/protocol/commons/EnumWithValue;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lb8/e;",
        ">;",
        "Lcom/hierynomus/protocol/commons/EnumWithValue<",
        "Lb8/e;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lb8/e;

.field public static final enum c:Lb8/e;

.field public static final enum d:Lb8/e;

.field public static final enum e:Lb8/e;

.field public static final enum f:Lb8/e;

.field public static final enum g:Lb8/e;

.field public static final enum h:Lb8/e;

.field public static final synthetic i:[Lb8/e;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v0, Lb8/e;

    .line 2
    .line 3
    const-string v1, "FIRST_FRAGMENT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lb8/e;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lb8/e;->b:Lb8/e;

    .line 11
    .line 12
    new-instance v1, Lb8/e;

    .line 13
    .line 14
    const-string v4, "LAST_FRAGMENT"

    .line 15
    .line 16
    const/4 v5, 0x2

    .line 17
    invoke-direct {v1, v4, v3, v5}, Lb8/e;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v1, Lb8/e;->c:Lb8/e;

    .line 21
    .line 22
    new-instance v4, Lb8/e;

    .line 23
    .line 24
    const-string v6, "PENDING_CANCEL"

    .line 25
    .line 26
    const/4 v7, 0x4

    .line 27
    invoke-direct {v4, v6, v5, v7}, Lb8/e;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v4, Lb8/e;->d:Lb8/e;

    .line 31
    .line 32
    new-instance v6, Lb8/e;

    .line 33
    .line 34
    const/4 v8, 0x3

    .line 35
    const/16 v9, 0x10

    .line 36
    .line 37
    const-string v10, "CONCURRENT_MULTIPLEXING"

    .line 38
    .line 39
    invoke-direct {v6, v10, v8, v9}, Lb8/e;-><init>(Ljava/lang/String;II)V

    .line 40
    .line 41
    .line 42
    sput-object v6, Lb8/e;->e:Lb8/e;

    .line 43
    .line 44
    new-instance v9, Lb8/e;

    .line 45
    .line 46
    const-string v10, "DID_NOT_EXECUTE"

    .line 47
    .line 48
    const/16 v11, 0x20

    .line 49
    .line 50
    invoke-direct {v9, v10, v7, v11}, Lb8/e;-><init>(Ljava/lang/String;II)V

    .line 51
    .line 52
    .line 53
    sput-object v9, Lb8/e;->f:Lb8/e;

    .line 54
    .line 55
    new-instance v10, Lb8/e;

    .line 56
    .line 57
    const/4 v11, 0x5

    .line 58
    const/16 v12, 0x40

    .line 59
    .line 60
    const-string v13, "MAYBE"

    .line 61
    .line 62
    invoke-direct {v10, v13, v11, v12}, Lb8/e;-><init>(Ljava/lang/String;II)V

    .line 63
    .line 64
    .line 65
    sput-object v10, Lb8/e;->g:Lb8/e;

    .line 66
    .line 67
    new-instance v12, Lb8/e;

    .line 68
    .line 69
    const/4 v13, 0x6

    .line 70
    const/16 v14, 0x80

    .line 71
    .line 72
    const-string v15, "OBJECT_UUID"

    .line 73
    .line 74
    invoke-direct {v12, v15, v13, v14}, Lb8/e;-><init>(Ljava/lang/String;II)V

    .line 75
    .line 76
    .line 77
    sput-object v12, Lb8/e;->h:Lb8/e;

    .line 78
    .line 79
    const/4 v14, 0x7

    .line 80
    new-array v14, v14, [Lb8/e;

    .line 81
    .line 82
    aput-object v0, v14, v2

    .line 83
    .line 84
    aput-object v1, v14, v3

    .line 85
    .line 86
    aput-object v4, v14, v5

    .line 87
    .line 88
    aput-object v6, v14, v8

    .line 89
    .line 90
    aput-object v9, v14, v7

    .line 91
    .line 92
    aput-object v10, v14, v11

    .line 93
    .line 94
    aput-object v12, v14, v13

    .line 95
    .line 96
    sput-object v14, Lb8/e;->i:[Lb8/e;

    .line 97
    .line 98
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
    iput p3, p0, Lb8/e;->a:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lb8/e;
    .locals 1

    .line 1
    const-class v0, Lb8/e;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lb8/e;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lb8/e;
    .locals 1

    .line 1
    sget-object v0, Lb8/e;->i:[Lb8/e;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lb8/e;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lb8/e;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getValue()J
    .locals 2

    .line 1
    iget v0, p0, Lb8/e;->a:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    return-wide v0
.end method
