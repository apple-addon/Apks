.class public final enum LSa/c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LSa/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:LSa/c;

.field public static final enum c:LSa/c;

.field public static final enum d:LSa/c;

.field public static final enum e:LSa/c;

.field public static final enum f:LSa/c;

.field public static final enum g:LSa/c;

.field public static final enum h:LSa/c;

.field public static final enum i:LSa/c;

.field public static final synthetic j:[LSa/c;


# instance fields
.field public a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v0, LSa/c;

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
    invoke-direct {v0, v3, v1, v2}, LSa/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LSa/c;->b:LSa/c;

    .line 12
    .line 13
    new-instance v2, LSa/c;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    const-string v4, "matrix"

    .line 17
    .line 18
    const-string v5, "MATRIX"

    .line 19
    .line 20
    invoke-direct {v2, v5, v3, v4}, LSa/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v2, LSa/c;->c:LSa/c;

    .line 24
    .line 25
    new-instance v4, LSa/c;

    .line 26
    .line 27
    const/4 v5, 0x2

    .line 28
    const-string v6, "label"

    .line 29
    .line 30
    const-string v7, "LABEL"

    .line 31
    .line 32
    invoke-direct {v4, v7, v5, v6}, LSa/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v4, LSa/c;->d:LSa/c;

    .line 36
    .line 37
    new-instance v6, LSa/c;

    .line 38
    .line 39
    const/4 v7, 0x3

    .line 40
    const-string v8, "form"

    .line 41
    .line 42
    const-string v9, "FORM"

    .line 43
    .line 44
    invoke-direct {v6, v9, v7, v8}, LSa/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v6, LSa/c;->e:LSa/c;

    .line 48
    .line 49
    new-instance v8, LSa/c;

    .line 50
    .line 51
    const/4 v9, 0x4

    .line 52
    const-string v10, "spaceDelimited"

    .line 53
    .line 54
    const-string v11, "SPACEDELIMITED"

    .line 55
    .line 56
    invoke-direct {v8, v11, v9, v10}, LSa/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v8, LSa/c;->f:LSa/c;

    .line 60
    .line 61
    new-instance v10, LSa/c;

    .line 62
    .line 63
    const/4 v11, 0x5

    .line 64
    const-string v12, "pipeDelimited"

    .line 65
    .line 66
    const-string v13, "PIPEDELIMITED"

    .line 67
    .line 68
    invoke-direct {v10, v13, v11, v12}, LSa/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v10, LSa/c;->g:LSa/c;

    .line 72
    .line 73
    new-instance v12, LSa/c;

    .line 74
    .line 75
    const/4 v13, 0x6

    .line 76
    const-string v14, "deepObject"

    .line 77
    .line 78
    const-string v15, "DEEPOBJECT"

    .line 79
    .line 80
    invoke-direct {v12, v15, v13, v14}, LSa/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v12, LSa/c;->h:LSa/c;

    .line 84
    .line 85
    new-instance v14, LSa/c;

    .line 86
    .line 87
    const/4 v15, 0x7

    .line 88
    const-string v13, "simple"

    .line 89
    .line 90
    const-string v11, "SIMPLE"

    .line 91
    .line 92
    invoke-direct {v14, v11, v15, v13}, LSa/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v14, LSa/c;->i:LSa/c;

    .line 96
    .line 97
    const/16 v11, 0x8

    .line 98
    .line 99
    new-array v11, v11, [LSa/c;

    .line 100
    .line 101
    aput-object v0, v11, v1

    .line 102
    .line 103
    aput-object v2, v11, v3

    .line 104
    .line 105
    aput-object v4, v11, v5

    .line 106
    .line 107
    aput-object v6, v11, v7

    .line 108
    .line 109
    aput-object v8, v11, v9

    .line 110
    .line 111
    const/4 v0, 0x5

    .line 112
    aput-object v10, v11, v0

    .line 113
    .line 114
    const/4 v0, 0x6

    .line 115
    aput-object v12, v11, v0

    .line 116
    .line 117
    aput-object v14, v11, v15

    .line 118
    .line 119
    sput-object v11, LSa/c;->j:[LSa/c;

    .line 120
    .line 121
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
    iput-object p3, p0, LSa/c;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LSa/c;
    .locals 1

    .line 1
    const-class v0, LSa/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LSa/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LSa/c;
    .locals 1

    .line 1
    sget-object v0, LSa/c;->j:[LSa/c;

    .line 2
    .line 3
    invoke-virtual {v0}, [LSa/c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LSa/c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LSa/c;->a:Ljava/lang/String;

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
