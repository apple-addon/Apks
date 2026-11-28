.class public final enum LBi/p;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LBi/p$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LBi/p;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LBi/p;

.field public static final enum BOOLEAN:LBi/p;

.field public static final enum BYTE:LBi/p;

.field public static final enum CHAR:LBi/p;

.field public static final Companion:LBi/p$a;

.field public static final enum DOUBLE:LBi/p;

.field public static final enum FLOAT:LBi/p;

.field public static final enum INT:LBi/p;

.field public static final enum LONG:LBi/p;

.field public static final NUMBER_TYPES:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "LBi/p;",
            ">;"
        }
    .end annotation
.end field

.field public static final enum SHORT:LBi/p;


# instance fields
.field private final arrayTypeFqName$delegate:Lai/k;

.field private final arrayTypeName:Ldj/f;

.field private final typeFqName$delegate:Lai/k;

.field private final typeName:Ldj/f;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    new-instance v0, LBi/p;

    .line 2
    .line 3
    const-string v1, "Boolean"

    .line 4
    .line 5
    const-string v2, "BOOLEAN"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, LBi/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LBi/p;->BOOLEAN:LBi/p;

    .line 12
    .line 13
    new-instance v1, LBi/p;

    .line 14
    .line 15
    const-string v2, "Char"

    .line 16
    .line 17
    const-string v3, "CHAR"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v1, v3, v4, v2}, LBi/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, LBi/p;->CHAR:LBi/p;

    .line 24
    .line 25
    new-instance v2, LBi/p;

    .line 26
    .line 27
    const-string v3, "Byte"

    .line 28
    .line 29
    const-string v4, "BYTE"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v2, v4, v5, v3}, LBi/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, LBi/p;->BYTE:LBi/p;

    .line 36
    .line 37
    new-instance v3, LBi/p;

    .line 38
    .line 39
    const-string v4, "Short"

    .line 40
    .line 41
    const-string v5, "SHORT"

    .line 42
    .line 43
    const/4 v6, 0x3

    .line 44
    invoke-direct {v3, v5, v6, v4}, LBi/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v3, LBi/p;->SHORT:LBi/p;

    .line 48
    .line 49
    new-instance v4, LBi/p;

    .line 50
    .line 51
    const-string v5, "Int"

    .line 52
    .line 53
    const-string v6, "INT"

    .line 54
    .line 55
    const/4 v7, 0x4

    .line 56
    invoke-direct {v4, v6, v7, v5}, LBi/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v4, LBi/p;->INT:LBi/p;

    .line 60
    .line 61
    new-instance v5, LBi/p;

    .line 62
    .line 63
    const-string v6, "Float"

    .line 64
    .line 65
    const-string v7, "FLOAT"

    .line 66
    .line 67
    const/4 v8, 0x5

    .line 68
    invoke-direct {v5, v7, v8, v6}, LBi/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v5, LBi/p;->FLOAT:LBi/p;

    .line 72
    .line 73
    new-instance v6, LBi/p;

    .line 74
    .line 75
    const-string v7, "Long"

    .line 76
    .line 77
    const-string v8, "LONG"

    .line 78
    .line 79
    const/4 v9, 0x6

    .line 80
    invoke-direct {v6, v8, v9, v7}, LBi/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v6, LBi/p;->LONG:LBi/p;

    .line 84
    .line 85
    new-instance v7, LBi/p;

    .line 86
    .line 87
    const-string v8, "Double"

    .line 88
    .line 89
    const-string v9, "DOUBLE"

    .line 90
    .line 91
    const/4 v10, 0x7

    .line 92
    invoke-direct {v7, v9, v10, v8}, LBi/p;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v7, LBi/p;->DOUBLE:LBi/p;

    .line 96
    .line 97
    filled-new-array/range {v0 .. v7}, [LBi/p;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    sput-object v0, LBi/p;->$VALUES:[LBi/p;

    .line 102
    .line 103
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    sput-object v0, LBi/p;->$ENTRIES:Lhi/a;

    .line 108
    .line 109
    new-instance v0, LBi/p$a;

    .line 110
    .line 111
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 112
    .line 113
    .line 114
    sput-object v0, LBi/p;->Companion:LBi/p$a;

    .line 115
    .line 116
    move-object v8, v5

    .line 117
    move-object v9, v6

    .line 118
    move-object v10, v7

    .line 119
    move-object v5, v2

    .line 120
    move-object v6, v3

    .line 121
    move-object v7, v4

    .line 122
    move-object v4, v1

    .line 123
    filled-new-array/range {v4 .. v10}, [LBi/p;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    sput-object v0, LBi/p;->NUMBER_TYPES:Ljava/util/Set;

    .line 132
    .line 133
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
    invoke-static {p3}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LBi/p;->typeName:Ldj/f;

    .line 9
    .line 10
    const-string p1, "Array"

    .line 11
    .line 12
    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, LBi/p;->arrayTypeName:Ldj/f;

    .line 21
    .line 22
    sget-object p1, Lai/m;->PUBLICATION:Lai/m;

    .line 23
    .line 24
    new-instance p2, LBi/n;

    .line 25
    .line 26
    const/4 p3, 0x0

    .line 27
    invoke-direct {p2, p0, p3}, LBi/n;-><init>(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    iput-object p2, p0, LBi/p;->typeFqName$delegate:Lai/k;

    .line 35
    .line 36
    new-instance p2, LBi/o;

    .line 37
    .line 38
    invoke-direct {p2, p0}, LBi/o;-><init>(LBi/p;)V

    .line 39
    .line 40
    .line 41
    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, LBi/p;->arrayTypeFqName$delegate:Lai/k;

    .line 46
    .line 47
    return-void
.end method

.method public static a(LBi/p;)Ldj/c;
    .locals 1

    .line 1
    sget-object v0, LBi/s;->l:Ldj/c;

    .line 2
    .line 3
    iget-object p0, p0, LBi/p;->typeName:Ldj/f;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Ldj/c;->a(Ldj/f;)Ldj/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static e(LBi/p;)Ldj/c;
    .locals 1

    .line 1
    sget-object v0, LBi/s;->l:Ldj/c;

    .line 2
    .line 3
    iget-object p0, p0, LBi/p;->arrayTypeName:Ldj/f;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Ldj/c;->a(Ldj/f;)Ldj/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)LBi/p;
    .locals 1

    .line 1
    const-class v0, LBi/p;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LBi/p;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LBi/p;
    .locals 1

    .line 1
    sget-object v0, LBi/p;->$VALUES:[LBi/p;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LBi/p;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final g()Ldj/c;
    .locals 0

    .line 1
    iget-object p0, p0, LBi/p;->arrayTypeFqName$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ldj/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public final n()Ldj/f;
    .locals 0

    .line 1
    iget-object p0, p0, LBi/p;->arrayTypeName:Ldj/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final o()Ldj/c;
    .locals 0

    .line 1
    iget-object p0, p0, LBi/p;->typeFqName$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ldj/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public final p()Ldj/f;
    .locals 0

    .line 1
    iget-object p0, p0, LBi/p;->typeName:Ldj/f;

    .line 2
    .line 3
    return-object p0
.end method
