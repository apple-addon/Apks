.class public final enum Lr6/l;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lr6/l;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lr6/l;

.field public static final enum c:Lr6/l;

.field public static final enum d:Lr6/l;

.field public static final enum e:Lr6/l;

.field public static final enum f:Lr6/l;

.field public static final enum g:Lr6/l;

.field public static final enum h:Lr6/l;

.field public static final enum i:Lr6/l;

.field public static final enum j:Lr6/l;

.field public static final synthetic k:[Lr6/l;


# instance fields
.field public a:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lr6/l;

    .line 2
    .line 3
    const-string v1, "LOW_SHELF"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lr6/l;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lr6/l;->b:Lr6/l;

    .line 10
    .line 11
    new-instance v0, Lr6/l;

    .line 12
    .line 13
    const-string v1, "PEAKING"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lr6/l;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lr6/l;->c:Lr6/l;

    .line 20
    .line 21
    new-instance v0, Lr6/l;

    .line 22
    .line 23
    const-string v1, "HIGH_SHELF"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lr6/l;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lr6/l;->d:Lr6/l;

    .line 30
    .line 31
    new-instance v0, Lr6/l;

    .line 32
    .line 33
    const-string v1, "ALL_PASS"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lr6/l;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lr6/l;->e:Lr6/l;

    .line 40
    .line 41
    new-instance v0, Lr6/l;

    .line 42
    .line 43
    const-string v1, "BAND_PASS"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lr6/l;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lr6/l;->f:Lr6/l;

    .line 50
    .line 51
    new-instance v0, Lr6/l;

    .line 52
    .line 53
    const-string v1, "LOW_PASS"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2, v2}, Lr6/l;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lr6/l;->g:Lr6/l;

    .line 60
    .line 61
    new-instance v0, Lr6/l;

    .line 62
    .line 63
    const-string v1, "HIGH_PASS"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2, v2}, Lr6/l;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lr6/l;->h:Lr6/l;

    .line 70
    .line 71
    new-instance v0, Lr6/l;

    .line 72
    .line 73
    const-string v1, "NOTCH"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2, v2}, Lr6/l;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lr6/l;->i:Lr6/l;

    .line 80
    .line 81
    new-instance v0, Lr6/l;

    .line 82
    .line 83
    const/16 v1, 0x8

    .line 84
    .line 85
    const/16 v2, 0x3e7

    .line 86
    .line 87
    const-string v3, "UNKNOWN"

    .line 88
    .line 89
    invoke-direct {v0, v3, v1, v2}, Lr6/l;-><init>(Ljava/lang/String;II)V

    .line 90
    .line 91
    .line 92
    sput-object v0, Lr6/l;->j:Lr6/l;

    .line 93
    .line 94
    invoke-static {}, Lr6/l;->a()[Lr6/l;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    sput-object v0, Lr6/l;->k:[Lr6/l;

    .line 99
    .line 100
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
    iput p3, p0, Lr6/l;->a:I

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a()[Lr6/l;
    .locals 3

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    new-array v0, v0, [Lr6/l;

    .line 4
    .line 5
    sget-object v1, Lr6/l;->b:Lr6/l;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aput-object v1, v0, v2

    .line 9
    .line 10
    sget-object v1, Lr6/l;->c:Lr6/l;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    aput-object v1, v0, v2

    .line 14
    .line 15
    sget-object v1, Lr6/l;->d:Lr6/l;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    aput-object v1, v0, v2

    .line 19
    .line 20
    sget-object v1, Lr6/l;->e:Lr6/l;

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    aput-object v1, v0, v2

    .line 24
    .line 25
    sget-object v1, Lr6/l;->f:Lr6/l;

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    aput-object v1, v0, v2

    .line 29
    .line 30
    sget-object v1, Lr6/l;->g:Lr6/l;

    .line 31
    .line 32
    const/4 v2, 0x5

    .line 33
    aput-object v1, v0, v2

    .line 34
    .line 35
    sget-object v1, Lr6/l;->h:Lr6/l;

    .line 36
    .line 37
    const/4 v2, 0x6

    .line 38
    aput-object v1, v0, v2

    .line 39
    .line 40
    sget-object v1, Lr6/l;->i:Lr6/l;

    .line 41
    .line 42
    const/4 v2, 0x7

    .line 43
    aput-object v1, v0, v2

    .line 44
    .line 45
    sget-object v1, Lr6/l;->j:Lr6/l;

    .line 46
    .line 47
    const/16 v2, 0x8

    .line 48
    .line 49
    aput-object v1, v0, v2

    .line 50
    .line 51
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lr6/l;
    .locals 1

    .line 1
    const-class v0, Lr6/l;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lr6/l;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lr6/l;
    .locals 1

    .line 1
    sget-object v0, Lr6/l;->k:[Lr6/l;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lr6/l;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lr6/l;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Lr6/l;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lf/O;
    .end annotation

    .line 1
    sget-object v0, Lr6/l$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    invoke-super {p0}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0

    .line 17
    :pswitch_0
    const-string v0, "NOTCH"

    .line 18
    .line 19
    return-object v0

    .line 20
    :pswitch_1
    const-string v0, "HIGH_PASS"

    .line 21
    .line 22
    return-object v0

    .line 23
    :pswitch_2
    const-string v0, "LOW_PASS"

    .line 24
    .line 25
    return-object v0

    .line 26
    :pswitch_3
    const-string v0, "BAND_PASS"

    .line 27
    .line 28
    return-object v0

    .line 29
    :pswitch_4
    const-string v0, "ALL_PASS"

    .line 30
    .line 31
    return-object v0

    .line 32
    :pswitch_5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const v1, 0x7f1304eb

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0

    .line 44
    :pswitch_6
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const v1, 0x7f1304f2

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0

    .line 56
    :pswitch_7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const v1, 0x7f1304ef

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    return-object v0

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
