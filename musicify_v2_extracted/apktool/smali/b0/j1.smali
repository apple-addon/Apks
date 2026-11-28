.class public final enum Lb0/j1;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lb0/j1;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lb0/j1;

.field public static final enum Autofill:Lb0/j1;

.field public static final enum Copy:Lb0/j1;

.field public static final enum Cut:Lb0/j1;

.field public static final enum Paste:Lb0/j1;

.field public static final enum SelectAll:Lb0/j1;


# instance fields
.field private final drawableId:I

.field private final key:Ljava/lang/Object;

.field private final stringId:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lb0/j1;

    .line 2
    .line 3
    sget-object v3, Le0/e;->a:Ljava/lang/Object;

    .line 4
    .line 5
    const-string v1, "Cut"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const v4, 0x1040003

    .line 9
    .line 10
    .line 11
    const v5, 0x1010311

    .line 12
    .line 13
    .line 14
    invoke-direct/range {v0 .. v5}, Lb0/j1;-><init>(Ljava/lang/String;ILjava/lang/Object;II)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lb0/j1;->Cut:Lb0/j1;

    .line 18
    .line 19
    new-instance v1, Lb0/j1;

    .line 20
    .line 21
    sget-object v4, Le0/e;->b:Ljava/lang/Object;

    .line 22
    .line 23
    const-string v2, "Copy"

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    const v5, 0x1040001

    .line 27
    .line 28
    .line 29
    const v6, 0x1010312

    .line 30
    .line 31
    .line 32
    invoke-direct/range {v1 .. v6}, Lb0/j1;-><init>(Ljava/lang/String;ILjava/lang/Object;II)V

    .line 33
    .line 34
    .line 35
    sput-object v1, Lb0/j1;->Copy:Lb0/j1;

    .line 36
    .line 37
    new-instance v2, Lb0/j1;

    .line 38
    .line 39
    sget-object v5, Le0/e;->c:Ljava/lang/Object;

    .line 40
    .line 41
    const-string v3, "Paste"

    .line 42
    .line 43
    const/4 v4, 0x2

    .line 44
    const v6, 0x104000b

    .line 45
    .line 46
    .line 47
    const v7, 0x1010313

    .line 48
    .line 49
    .line 50
    invoke-direct/range {v2 .. v7}, Lb0/j1;-><init>(Ljava/lang/String;ILjava/lang/Object;II)V

    .line 51
    .line 52
    .line 53
    sput-object v2, Lb0/j1;->Paste:Lb0/j1;

    .line 54
    .line 55
    new-instance v3, Lb0/j1;

    .line 56
    .line 57
    sget-object v6, Le0/e;->d:Ljava/lang/Object;

    .line 58
    .line 59
    const-string v4, "SelectAll"

    .line 60
    .line 61
    const/4 v5, 0x3

    .line 62
    const v7, 0x104000d

    .line 63
    .line 64
    .line 65
    const v8, 0x101037e

    .line 66
    .line 67
    .line 68
    invoke-direct/range {v3 .. v8}, Lb0/j1;-><init>(Ljava/lang/String;ILjava/lang/Object;II)V

    .line 69
    .line 70
    .line 71
    sput-object v3, Lb0/j1;->SelectAll:Lb0/j1;

    .line 72
    .line 73
    new-instance v4, Lb0/j1;

    .line 74
    .line 75
    sget-object v7, Le0/e;->e:Ljava/lang/Object;

    .line 76
    .line 77
    const-string v5, "Autofill"

    .line 78
    .line 79
    const/4 v6, 0x4

    .line 80
    const v8, 0x104001a

    .line 81
    .line 82
    .line 83
    const/4 v9, 0x0

    .line 84
    invoke-direct/range {v4 .. v9}, Lb0/j1;-><init>(Ljava/lang/String;ILjava/lang/Object;II)V

    .line 85
    .line 86
    .line 87
    sput-object v4, Lb0/j1;->Autofill:Lb0/j1;

    .line 88
    .line 89
    filled-new-array {v0, v1, v2, v3, v4}, [Lb0/j1;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    sput-object v0, Lb0/j1;->$VALUES:[Lb0/j1;

    .line 94
    .line 95
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    sput-object v0, Lb0/j1;->$ENTRIES:Lhi/a;

    .line 100
    .line 101
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/Object;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "II)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lb0/j1;->key:Ljava/lang/Object;

    .line 5
    .line 6
    iput p4, p0, Lb0/j1;->stringId:I

    .line 7
    .line 8
    iput p5, p0, Lb0/j1;->drawableId:I

    .line 9
    .line 10
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lb0/j1;
    .locals 1

    .line 1
    const-class v0, Lb0/j1;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lb0/j1;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lb0/j1;
    .locals 1

    .line 1
    sget-object v0, Lb0/j1;->$VALUES:[Lb0/j1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lb0/j1;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, Lb0/j1;->drawableId:I

    .line 2
    .line 3
    return p0
.end method

.method public final e()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lb0/j1;->key:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, Lb0/j1;->stringId:I

    .line 2
    .line 3
    return p0
.end method
