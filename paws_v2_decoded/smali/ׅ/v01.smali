.class public final Lׅ/v01;
.super Lׅ/m30;
.source "_"


# static fields
.field public static final H:Lׅ/fn0;

.field public static final O:Lׅ/yx1;

.field public static final P:Lׅ/yx1;

.field public static final p:Lׅ/fn0;

.field public static final Н:Lׅ/v01;

.field public static final О:Lׅ/yf0;

.field public static final Р:Lׅ/yf0;

.field public static final о:Lׅ/gh;

.field public static final р:Lׅ/yf0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lׅ/v01;

    .line 2
    .line 3
    const-string v1, "rnp"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/m30;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/v01;->Н:Lׅ/v01;

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/m30;->P()Lׅ/fn0;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sput-object v1, Lׅ/v01;->H:Lׅ/fn0;

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/m30;->Н()Lׅ/yf0;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    sput-object v1, Lׅ/v01;->Р:Lׅ/yf0;

    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/m30;->р()Lׅ/yx1;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    sput-object v1, Lׅ/v01;->P:Lׅ/yx1;

    .line 27
    .line 28
    invoke-virtual {v0}, Lׅ/m30;->Н()Lׅ/yf0;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sput-object v1, Lׅ/v01;->р:Lׅ/yf0;

    .line 33
    .line 34
    invoke-virtual {v0}, Lׅ/m30;->P()Lׅ/fn0;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    sput-object v1, Lׅ/v01;->p:Lׅ/fn0;

    .line 39
    .line 40
    invoke-virtual {v0}, Lׅ/m30;->Н()Lׅ/yf0;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    sput-object v1, Lׅ/v01;->О:Lׅ/yf0;

    .line 45
    .line 46
    invoke-virtual {v0}, Lׅ/m30;->р()Lׅ/yx1;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, v0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    add-int/lit8 v3, v3, -0x1

    .line 57
    .line 58
    const-string v4, " in FastStaticPrefs="

    .line 59
    .line 60
    const/4 v5, 0x6

    .line 61
    if-ne v5, v3, :cond_1

    .line 62
    .line 63
    sput-object v1, Lׅ/v01;->O:Lׅ/yx1;

    .line 64
    .line 65
    invoke-virtual {v0}, Lׅ/m30;->K()Lׅ/gh;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    add-int/lit8 v3, v3, -0x1

    .line 74
    .line 75
    const/4 v5, 0x7

    .line 76
    if-ne v5, v3, :cond_0

    .line 77
    .line 78
    sput-object v1, Lׅ/v01;->о:Lׅ/gh;

    .line 79
    .line 80
    invoke-virtual {v0}, Lׅ/m30;->о()V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_0
    new-instance v1, Ljava/lang/AssertionError;

    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    add-int/lit8 v2, v2, -0x1

    .line 91
    .line 92
    new-instance v3, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    const-string v5, "bad slot=7 expecting="

    .line 95
    .line 96
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    throw v1

    .line 116
    :cond_1
    new-instance v1, Ljava/lang/AssertionError;

    .line 117
    .line 118
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    add-int/lit8 v2, v2, -0x1

    .line 123
    .line 124
    new-instance v3, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    const-string v5, "bad slot=6 expecting="

    .line 127
    .line 128
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    throw v1
.end method
