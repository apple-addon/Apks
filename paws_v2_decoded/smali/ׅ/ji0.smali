.class public final Lׅ/ji0;
.super Lׅ/m30;
.source "_"


# static fields
.field public static final C:Lׅ/gh;

.field public static final synthetic H:[Lkotlin/reflect/KProperty;

.field public static final O:Lׅ/yx1;

.field public static final P:Lׅ/yf0;

.field public static final a:Lׅ/yf0;

.field public static c:I

.field public static final o:Lׅ/yx1;

.field public static final p:Lׅ/gh;

.field public static final Н:Lׅ/ji0;

.field public static final О:Lׅ/yx1;

.field public static final Р:Lׅ/yf0;

.field public static final С:Lׅ/oi;

.field public static final о:Lׅ/yx1;

.field public static final р:Lׅ/yf0;

.field public static final с:Lׅ/yf0;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lkotlin/jvm/internal/MutablePropertyReference1Impl;

    .line 2
    .line 3
    const-class v1, Lׅ/ji0;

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
    new-array v2, v1, [Lkotlin/reflect/KProperty;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    aput-object v0, v2, v3

    .line 17
    .line 18
    sput-object v2, Lׅ/ji0;->H:[Lkotlin/reflect/KProperty;

    .line 19
    .line 20
    new-instance v0, Lׅ/ji0;

    .line 21
    .line 22
    const-string v2, "l"

    .line 23
    .line 24
    invoke-direct {v0, v2}, Lׅ/m30;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/ji0;->Н:Lׅ/ji0;

    .line 28
    .line 29
    const/high16 v2, -0x80000000

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Lׅ/m30;->p(I)Lׅ/yf0;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    sput-object v2, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 36
    .line 37
    invoke-virtual {v0, v3}, Lׅ/m30;->p(I)Lׅ/yf0;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    sput-object v2, Lׅ/ji0;->P:Lׅ/yf0;

    .line 42
    .line 43
    invoke-virtual {v0}, Lׅ/m30;->Н()Lׅ/yf0;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    sput-object v2, Lׅ/ji0;->р:Lׅ/yf0;

    .line 48
    .line 49
    invoke-virtual {v0}, Lׅ/m30;->K()Lׅ/gh;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    sput-object v2, Lׅ/ji0;->p:Lׅ/gh;

    .line 54
    .line 55
    invoke-virtual {v0}, Lׅ/m30;->р()Lׅ/yx1;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    sput-object v2, Lׅ/ji0;->О:Lׅ/yx1;

    .line 60
    .line 61
    invoke-virtual {v0}, Lׅ/m30;->р()Lׅ/yx1;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    sput-object v2, Lׅ/ji0;->O:Lׅ/yx1;

    .line 66
    .line 67
    invoke-virtual {v0}, Lׅ/m30;->р()Lׅ/yx1;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    sput-object v2, Lׅ/ji0;->о:Lׅ/yx1;

    .line 72
    .line 73
    invoke-virtual {v0}, Lׅ/m30;->р()Lׅ/yx1;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    sput-object v2, Lׅ/ji0;->o:Lׅ/yx1;

    .line 78
    .line 79
    invoke-virtual {v0}, Lׅ/m30;->K()Lׅ/gh;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    sput-object v2, Lׅ/ji0;->C:Lׅ/gh;

    .line 84
    .line 85
    new-instance v2, Lׅ/b0;

    .line 86
    .line 87
    const/16 v3, 0x8

    .line 88
    .line 89
    invoke-direct {v2, v3}, Lׅ/b0;-><init>(I)V

    .line 90
    .line 91
    .line 92
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    iget-object v4, v0, Lׅ/m30;->y:Lׅ/l30;

    .line 97
    .line 98
    new-instance v5, Lׅ/oi;

    .line 99
    .line 100
    iget-object v6, v0, Lׅ/m30;->A:Lׅ/y10;

    .line 101
    .line 102
    invoke-direct {v5, v6, v4, v3, v2}, Lׅ/oi;-><init>(Lׅ/y10;Lׅ/l30;Ljava/nio/ByteOrder;Lׅ/b0;)V

    .line 103
    .line 104
    .line 105
    iget-object v2, v0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    sput-object v5, Lׅ/ji0;->С:Lׅ/oi;

    .line 111
    .line 112
    invoke-virtual {v0}, Lׅ/m30;->Н()Lׅ/yf0;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    sput-object v3, Lׅ/ji0;->с:Lׅ/yf0;

    .line 117
    .line 118
    invoke-virtual {v0}, Lׅ/m30;->Н()Lׅ/yf0;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    sub-int/2addr v4, v1

    .line 127
    const/16 v5, 0xb

    .line 128
    .line 129
    if-ne v5, v4, :cond_0

    .line 130
    .line 131
    sput-object v3, Lׅ/ji0;->a:Lׅ/yf0;

    .line 132
    .line 133
    invoke-virtual {v0}, Lׅ/m30;->о()V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_0
    new-instance v3, Ljava/lang/AssertionError;

    .line 138
    .line 139
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    sub-int/2addr v2, v1

    .line 144
    new-instance v1, Ljava/lang/StringBuilder;

    .line 145
    .line 146
    const-string v4, "bad slot=11 expecting="

    .line 147
    .line 148
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    const-string v2, " in FastStaticPrefs="

    .line 155
    .line 156
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-direct {v3, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    throw v3
.end method

.method public static e()I
    .locals 2

    .line 1
    sget-object v0, Lׅ/ji0;->с:Lׅ/yf0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    sget-object v1, Lׅ/ji0;->a:Lׅ/yf0;

    .line 6
    .line 7
    iget v1, v1, Lׅ/zf0;->А:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    return v0
.end method


# virtual methods
.method public final x(I)Lׅ/q71;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Lׅ/jc;

    .line 4
    .line 5
    const/16 v0, 0x19

    .line 6
    .line 7
    invoke-direct {p1, v0}, Lׅ/jc;-><init>(I)V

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
