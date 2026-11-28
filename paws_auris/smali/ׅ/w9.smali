.class public abstract Lׅ/w9;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Z

.field public static final B:Z

.field public static final А:Z

.field public static final В:Z

.field public static final х:Z


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x15

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    const/16 v1, 0x21

    .line 10
    .line 11
    if-lt v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 17
    :goto_1
    sput-boolean v1, Lׅ/w9;->х:Z

    .line 18
    .line 19
    const/16 v1, 0x1e

    .line 20
    .line 21
    if-ne v0, v1, :cond_2

    .line 22
    .line 23
    sget-boolean v1, Lׅ/s41;->p:Z

    .line 24
    .line 25
    :cond_2
    sget-object v1, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 26
    .line 27
    const-string v4, "asus"

    .line 28
    .line 29
    invoke-virtual {v4, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    const/16 v5, 0x1c

    .line 34
    .line 35
    if-nez v4, :cond_5

    .line 36
    .line 37
    sget-boolean v4, Lׅ/s41;->X:Z

    .line 38
    .line 39
    if-nez v4, :cond_5

    .line 40
    .line 41
    const-string v4, "nokia"

    .line 42
    .line 43
    invoke-virtual {v4, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    if-lt v0, v5, :cond_5

    .line 50
    .line 51
    :cond_3
    const-string v1, "msm8953"

    .line 52
    .line 53
    sget-object v4, Landroid/os/Build;->BOARD:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_4

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_4
    const/4 v1, 0x0

    .line 63
    goto :goto_3

    .line 64
    :cond_5
    :goto_2
    const/4 v1, 0x1

    .line 65
    :goto_3
    sput-boolean v1, Lׅ/w9;->В:Z

    .line 66
    .line 67
    sget-boolean v4, Lׅ/s41;->X:Z

    .line 68
    .line 69
    const/16 v6, 0x1a

    .line 70
    .line 71
    if-eqz v4, :cond_6

    .line 72
    .line 73
    sget v7, Lׅ/s41;->Р:I

    .line 74
    .line 75
    const/16 v8, 0x8

    .line 76
    .line 77
    if-ne v7, v8, :cond_6

    .line 78
    .line 79
    if-ge v0, v6, :cond_6

    .line 80
    .line 81
    const/4 v7, 0x1

    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/4 v7, 0x0

    .line 84
    :goto_4
    sput-boolean v7, Lׅ/w9;->B:Z

    .line 85
    .line 86
    if-nez v1, :cond_a

    .line 87
    .line 88
    if-ge v0, v5, :cond_7

    .line 89
    .line 90
    sget-boolean v1, Lׅ/s41;->у:Z

    .line 91
    .line 92
    if-nez v1, :cond_a

    .line 93
    .line 94
    :cond_7
    if-ge v0, v5, :cond_8

    .line 95
    .line 96
    sget-boolean v1, Lׅ/s41;->y:Z

    .line 97
    .line 98
    if-nez v1, :cond_a

    .line 99
    .line 100
    :cond_8
    if-lt v0, v6, :cond_9

    .line 101
    .line 102
    sget-boolean v1, Lׅ/s41;->В:Z

    .line 103
    .line 104
    if-eqz v1, :cond_9

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_9
    const/4 v1, 0x0

    .line 108
    goto :goto_6

    .line 109
    :cond_a
    :goto_5
    const/4 v1, 0x1

    .line 110
    :goto_6
    sput-boolean v1, Lׅ/w9;->А:Z

    .line 111
    .line 112
    if-eqz v4, :cond_b

    .line 113
    .line 114
    if-ge v0, v5, :cond_b

    .line 115
    .line 116
    goto :goto_7

    .line 117
    :cond_b
    const/4 v2, 0x0

    .line 118
    :goto_7
    sput-boolean v2, Lׅ/w9;->A:Z

    .line 119
    .line 120
    return-void
.end method
