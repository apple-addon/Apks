.class public final Lׅ/aj0;
.super Lׅ/y40;
.source "_"


# static fields
.field public static final C:Lׅ/oi;

.field public static final H:Lׅ/pg0;

.field public static final K:Lׅ/aj0;

.field public static final O:Lׅ/ey1;

.field public static final P:Lׅ/pg0;

.field public static final c:Lׅ/pg0;

.field public static final o:Lׅ/hh;

.field public static final p:Lׅ/ey1;

.field public static final synthetic Н:[Lkotlin/reflect/KProperty;

.field public static final О:Lׅ/ey1;

.field public static final Р:Lׅ/pg0;

.field public static С:I

.field public static final о:Lׅ/ey1;

.field public static final р:Lׅ/hh;

.field public static final с:Lׅ/pg0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lkotlin/jvm/internal/MutablePropertyReference1Impl;

    .line 2
    .line 3
    const-class v1, Lׅ/aj0;

    .line 4
    .line 5
    const-string v2, "sbuf"

    .line 6
    .line 7
    const-string v3, "getSbuf()Ljava/nio/ByteBuffer;"

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Lkotlin/jvm/internal/MutablePropertyReference1Impl;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    new-array v1, v1, [Lkotlin/reflect/KProperty;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    aput-object v0, v1, v2

    .line 17
    .line 18
    sput-object v1, Lׅ/aj0;->Н:[Lkotlin/reflect/KProperty;

    .line 19
    .line 20
    new-instance v0, Lׅ/aj0;

    .line 21
    .line 22
    const-string v1, "l"

    .line 23
    .line 24
    invoke-direct {v0, v1}, Lׅ/y40;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/aj0;->K:Lׅ/aj0;

    .line 28
    .line 29
    const/high16 v1, -0x80000000

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lׅ/y40;->р(I)Lׅ/pg0;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sput-object v1, Lׅ/aj0;->H:Lׅ/pg0;

    # PAWS: seed verified full-version entitlement before any state load.
    const/16 v3, 0x110
    invoke-virtual {v1, v3}, Lׅ/qg0;->у(I)V

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Lׅ/y40;->р(I)Lׅ/pg0;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sput-object v1, Lׅ/aj0;->Р:Lׅ/pg0;

    .line 42
    .line 43
    invoke-virtual {v0}, Lׅ/y40;->Н()Lׅ/pg0;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    sput-object v1, Lׅ/aj0;->P:Lׅ/pg0;

    .line 48
    .line 49
    invoke-virtual {v0}, Lׅ/y40;->K()Lׅ/hh;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    sput-object v1, Lׅ/aj0;->р:Lׅ/hh;

    .line 54
    .line 55
    invoke-virtual {v0}, Lׅ/y40;->P()Lׅ/ey1;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    sput-object v1, Lׅ/aj0;->p:Lׅ/ey1;

    .line 60
    .line 61
    invoke-virtual {v0}, Lׅ/y40;->P()Lׅ/ey1;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    sput-object v1, Lׅ/aj0;->О:Lׅ/ey1;

    .line 66
    .line 67
    invoke-virtual {v0}, Lׅ/y40;->P()Lׅ/ey1;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    sput-object v1, Lׅ/aj0;->O:Lׅ/ey1;

    .line 72
    .line 73
    invoke-virtual {v0}, Lׅ/y40;->P()Lׅ/ey1;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    sput-object v1, Lׅ/aj0;->о:Lׅ/ey1;

    .line 78
    .line 79
    invoke-virtual {v0}, Lׅ/y40;->K()Lׅ/hh;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    sput-object v1, Lׅ/aj0;->o:Lׅ/hh;

    .line 84
    .line 85
    new-instance v1, Lׅ/rb;

    .line 86
    .line 87
    const/4 v2, 0x5

    .line 88
    invoke-direct {v1, v2}, Lׅ/rb;-><init>(I)V

    .line 89
    .line 90
    .line 91
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    iget-object v3, v0, Lׅ/y40;->x:Lׅ/x40;

    .line 96
    .line 97
    new-instance v4, Lׅ/oi;

    .line 98
    .line 99
    iget-object v5, v0, Lׅ/y40;->А:Lׅ/k30;

    .line 100
    .line 101
    invoke-direct {v4, v5, v3, v2, v1}, Lׅ/oi;-><init>(Lׅ/k30;Lׅ/x40;Ljava/nio/ByteOrder;Lׅ/rb;)V

    .line 102
    .line 103
    .line 104
    iget-object v1, v0, Lׅ/y40;->Х:Ljava/util/ArrayList;

    .line 105
    .line 106
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    sput-object v4, Lׅ/aj0;->C:Lׅ/oi;

    .line 110
    .line 111
    invoke-virtual {v0}, Lׅ/y40;->Н()Lׅ/pg0;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    sput-object v1, Lׅ/aj0;->c:Lׅ/pg0;

    .line 116
    .line 117
    invoke-virtual {v0}, Lׅ/y40;->Н()Lׅ/pg0;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    sput-object v1, Lׅ/aj0;->с:Lׅ/pg0;

    .line 122
    .line 123
    invoke-virtual {v0}, Lׅ/y40;->O()V

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method public static d()I
    .locals 2

    .line 1
    sget-object v0, Lׅ/aj0;->c:Lׅ/pg0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    sget-object v1, Lׅ/aj0;->с:Lׅ/pg0;

    .line 6
    .line 7
    iget v1, v1, Lׅ/qg0;->А:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    return v0
.end method


# virtual methods
.method public final x(I)Lׅ/u81;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Lׅ/ug;

    .line 4
    .line 5
    const/16 v0, 0x17

    .line 6
    .line 7
    invoke-direct {p1, v0}, Lׅ/ug;-><init>(I)V

    .line 8
    .line 9
    .line 10
    return-object p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return-object p1
.end method
