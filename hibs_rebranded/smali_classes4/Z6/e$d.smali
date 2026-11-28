.class public final enum LZ6/e$d;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ6/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LZ6/e$d;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum d:LZ6/e$d;

.field public static final enum e:LZ6/e$d;

.field public static final enum f:LZ6/e$d;

.field public static final enum g:LZ6/e$d;

.field public static final enum h:LZ6/e$d;

.field public static final synthetic i:[LZ6/e$d;


# instance fields
.field public a:I

.field public b:I

.field public c:I


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    new-instance v6, LZ6/e$d;

    .line 2
    .line 3
    const v4, 0x600ff

    .line 4
    .line 5
    .line 6
    const/16 v5, 0x901

    .line 7
    .line 8
    const-string v1, "MQA"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/16 v3, 0x1001

    .line 12
    .line 13
    move-object v0, v6

    .line 14
    invoke-direct/range {v0 .. v5}, LZ6/e$d;-><init>(Ljava/lang/String;IIII)V

    .line 15
    .line 16
    .line 17
    sput-object v6, LZ6/e$d;->d:LZ6/e$d;

    .line 18
    .line 19
    new-instance v0, LZ6/e$d;

    .line 20
    .line 21
    const/16 v11, 0x50c

    .line 22
    .line 23
    const/16 v12, 0x901

    .line 24
    .line 25
    const-string v8, "KEY_G"

    .line 26
    .line 27
    const/4 v9, 0x1

    .line 28
    const/16 v10, 0x1002

    .line 29
    .line 30
    move-object v7, v0

    .line 31
    invoke-direct/range {v7 .. v12}, LZ6/e$d;-><init>(Ljava/lang/String;IIII)V

    .line 32
    .line 33
    .line 34
    sput-object v0, LZ6/e$d;->e:LZ6/e$d;

    .line 35
    .line 36
    new-instance v0, LZ6/e$d;

    .line 37
    .line 38
    const/16 v5, 0x50c

    .line 39
    .line 40
    const/16 v6, 0x901

    .line 41
    .line 42
    const-string v2, "HiBY_USB_IN"

    .line 43
    .line 44
    const/4 v3, 0x2

    .line 45
    const/16 v4, 0x1003

    .line 46
    .line 47
    move-object v1, v0

    .line 48
    invoke-direct/range {v1 .. v6}, LZ6/e$d;-><init>(Ljava/lang/String;IIII)V

    .line 49
    .line 50
    .line 51
    sput-object v0, LZ6/e$d;->f:LZ6/e$d;

    .line 52
    .line 53
    new-instance v0, LZ6/e$d;

    .line 54
    .line 55
    const-string v8, "HiBY_USB_OUT"

    .line 56
    .line 57
    const/4 v9, 0x3

    .line 58
    const/16 v10, 0x1004

    .line 59
    .line 60
    move-object v7, v0

    .line 61
    invoke-direct/range {v7 .. v12}, LZ6/e$d;-><init>(Ljava/lang/String;IIII)V

    .line 62
    .line 63
    .line 64
    sput-object v0, LZ6/e$d;->g:LZ6/e$d;

    .line 65
    .line 66
    new-instance v0, LZ6/e$d;

    .line 67
    .line 68
    const v5, 0x632ff

    .line 69
    .line 70
    .line 71
    const/16 v6, 0x903

    .line 72
    .line 73
    const-string v2, "HiBY_USB_HID"

    .line 74
    .line 75
    const/4 v3, 0x4

    .line 76
    const/16 v4, 0x1005

    .line 77
    .line 78
    move-object v1, v0

    .line 79
    invoke-direct/range {v1 .. v6}, LZ6/e$d;-><init>(Ljava/lang/String;IIII)V

    .line 80
    .line 81
    .line 82
    sput-object v0, LZ6/e$d;->h:LZ6/e$d;

    .line 83
    .line 84
    invoke-static {}, LZ6/e$d;->a()[LZ6/e$d;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    sput-object v0, LZ6/e$d;->i:[LZ6/e$d;

    .line 89
    .line 90
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IIII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, LZ6/e$d;->a:I

    .line 5
    .line 6
    iput p4, p0, LZ6/e$d;->b:I

    .line 7
    .line 8
    iput p5, p0, LZ6/e$d;->c:I

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a()[LZ6/e$d;
    .locals 3

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [LZ6/e$d;

    .line 3
    .line 4
    sget-object v1, LZ6/e$d;->d:LZ6/e$d;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, LZ6/e$d;->e:LZ6/e$d;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, LZ6/e$d;->f:LZ6/e$d;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    sget-object v1, LZ6/e$d;->g:LZ6/e$d;

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    aput-object v1, v0, v2

    .line 23
    .line 24
    sget-object v1, LZ6/e$d;->h:LZ6/e$d;

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    aput-object v1, v0, v2

    .line 28
    .line 29
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LZ6/e$d;
    .locals 1

    .line 1
    const-class v0, LZ6/e$d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LZ6/e$d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LZ6/e$d;
    .locals 1

    .line 1
    sget-object v0, LZ6/e$d;->i:[LZ6/e$d;

    .line 2
    .line 3
    invoke-virtual {v0}, [LZ6/e$d;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LZ6/e$d;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public b()I
    .locals 1

    .line 1
    iget v0, p0, LZ6/e$d;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, LZ6/e$d;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, LZ6/e$d;->b:I

    .line 2
    .line 3
    return v0
.end method
