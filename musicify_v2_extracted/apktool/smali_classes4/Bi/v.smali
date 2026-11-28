.class public final enum LBi/v;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LBi/v;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LBi/v;

.field public static final enum UBYTE:LBi/v;

.field public static final enum UINT:LBi/v;

.field public static final enum ULONG:LBi/v;

.field public static final enum USHORT:LBi/v;


# instance fields
.field private final arrayClassId:Ldj/b;

.field private final classId:Ldj/b;

.field private final typeName:Ldj/f;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LBi/v;

    .line 2
    .line 3
    const-string v1, "kotlin/UByte"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v1, v2}, Ldj/b$a;->a(Ljava/lang/String;Z)Ldj/b;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v3, "UBYTE"

    .line 11
    .line 12
    invoke-direct {v0, v3, v2, v1}, LBi/v;-><init>(Ljava/lang/String;ILdj/b;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LBi/v;->UBYTE:LBi/v;

    .line 16
    .line 17
    new-instance v1, LBi/v;

    .line 18
    .line 19
    const-string v3, "kotlin/UShort"

    .line 20
    .line 21
    invoke-static {v3, v2}, Ldj/b$a;->a(Ljava/lang/String;Z)Ldj/b;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const-string v4, "USHORT"

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    invoke-direct {v1, v4, v5, v3}, LBi/v;-><init>(Ljava/lang/String;ILdj/b;)V

    .line 29
    .line 30
    .line 31
    sput-object v1, LBi/v;->USHORT:LBi/v;

    .line 32
    .line 33
    new-instance v3, LBi/v;

    .line 34
    .line 35
    const-string v4, "kotlin/UInt"

    .line 36
    .line 37
    invoke-static {v4, v2}, Ldj/b$a;->a(Ljava/lang/String;Z)Ldj/b;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    const-string v5, "UINT"

    .line 42
    .line 43
    const/4 v6, 0x2

    .line 44
    invoke-direct {v3, v5, v6, v4}, LBi/v;-><init>(Ljava/lang/String;ILdj/b;)V

    .line 45
    .line 46
    .line 47
    sput-object v3, LBi/v;->UINT:LBi/v;

    .line 48
    .line 49
    new-instance v4, LBi/v;

    .line 50
    .line 51
    const-string v5, "kotlin/ULong"

    .line 52
    .line 53
    invoke-static {v5, v2}, Ldj/b$a;->a(Ljava/lang/String;Z)Ldj/b;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const-string v5, "ULONG"

    .line 58
    .line 59
    const/4 v6, 0x3

    .line 60
    invoke-direct {v4, v5, v6, v2}, LBi/v;-><init>(Ljava/lang/String;ILdj/b;)V

    .line 61
    .line 62
    .line 63
    sput-object v4, LBi/v;->ULONG:LBi/v;

    .line 64
    .line 65
    filled-new-array {v0, v1, v3, v4}, [LBi/v;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sput-object v0, LBi/v;->$VALUES:[LBi/v;

    .line 70
    .line 71
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, LBi/v;->$ENTRIES:Lhi/a;

    .line 76
    .line 77
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILdj/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LBi/v;->classId:Ldj/b;

    .line 5
    .line 6
    invoke-virtual {p3}, Ldj/b;->f()Ldj/f;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LBi/v;->typeName:Ldj/f;

    .line 11
    .line 12
    new-instance p2, Ldj/b;

    .line 13
    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Ldj/f;->e()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string p1, "Array"

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {p1}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-object p3, p3, Ldj/b;->a:Ldj/c;

    .line 40
    .line 41
    invoke-direct {p2, p3, p1}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 42
    .line 43
    .line 44
    iput-object p2, p0, LBi/v;->arrayClassId:Ldj/b;

    .line 45
    .line 46
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LBi/v;
    .locals 1

    .line 1
    const-class v0, LBi/v;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LBi/v;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LBi/v;
    .locals 1

    .line 1
    sget-object v0, LBi/v;->$VALUES:[LBi/v;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LBi/v;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ldj/b;
    .locals 0

    .line 1
    iget-object p0, p0, LBi/v;->arrayClassId:Ldj/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Ldj/b;
    .locals 0

    .line 1
    iget-object p0, p0, LBi/v;->classId:Ldj/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Ldj/f;
    .locals 0

    .line 1
    iget-object p0, p0, LBi/v;->typeName:Ldj/f;

    .line 2
    .line 3
    return-object p0
.end method
