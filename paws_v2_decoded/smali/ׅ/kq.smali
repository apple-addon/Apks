.class public final Lׅ/kq;
.super Lׅ/m30;
.source "_"


# static fields
.field public static final H:Lׅ/zh0;

.field public static final O:Lׅ/ai0;

.field public static final P:Lׅ/di0;

.field public static final o:Lׅ/zh0;

.field public static final p:Lׅ/zh0;

.field public static final Н:Lׅ/kq;

.field public static final О:Lׅ/ai0;

.field public static final Р:Lׅ/zh0;

.field public static final о:Lׅ/zh0;

.field public static final р:Lׅ/di0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lׅ/kq;

    .line 2
    .line 3
    const-string v1, "dspi"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/m30;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/kq;->Н:Lׅ/kq;

    .line 9
    .line 10
    const-string v1, "eq_eq_bands_enabled"

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-virtual {v0, v1, v2}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sput-object v1, Lׅ/kq;->H:Lׅ/zh0;

    .line 18
    .line 19
    const-string v1, "eq_tone_bands_enabled"

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    sput-object v1, Lׅ/kq;->Р:Lׅ/zh0;

    .line 26
    .line 27
    const-string v1, "eq_preset_id"

    .line 28
    .line 29
    invoke-static {v0, v1}, Lׅ/m30;->o(Lׅ/m30;Ljava/lang/String;)Lׅ/di0;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sput-object v1, Lׅ/kq;->P:Lׅ/di0;

    .line 34
    .line 35
    const-string v1, "eq_user_preset_id"

    .line 36
    .line 37
    invoke-static {v0, v1}, Lׅ/m30;->o(Lׅ/m30;Ljava/lang/String;)Lׅ/di0;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sput-object v1, Lׅ/kq;->р:Lׅ/di0;

    .line 42
    .line 43
    const-string v1, "eq_limiter_enabled"

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    sput-object v1, Lׅ/kq;->p:Lׅ/zh0;

    .line 50
    .line 51
    const-string v1, "dsp_stereowide"

    .line 52
    .line 53
    invoke-static {v0, v1}, Lׅ/m30;->у(Lׅ/kq;Ljava/lang/String;)Lׅ/ai0;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    sput-object v1, Lׅ/kq;->О:Lׅ/ai0;

    .line 58
    .line 59
    const-string v1, "dsp_balance"

    .line 60
    .line 61
    invoke-static {v0, v1}, Lׅ/m30;->у(Lׅ/kq;Ljava/lang/String;)Lׅ/ai0;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    sput-object v1, Lׅ/kq;->O:Lׅ/ai0;

    .line 66
    .line 67
    const-string v1, "dsp_mix_to_mono"

    .line 68
    .line 69
    const/4 v3, 0x0

    .line 70
    invoke-virtual {v0, v1, v3}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    sput-object v1, Lׅ/kq;->о:Lׅ/zh0;

    .line 75
    .line 76
    const-string v1, "eq_autosave"

    .line 77
    .line 78
    invoke-virtual {v0, v1, v2}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iget-object v3, v0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    sub-int/2addr v4, v2

    .line 89
    const/16 v5, 0x8

    .line 90
    .line 91
    if-ne v5, v4, :cond_0

    .line 92
    .line 93
    sput-object v1, Lׅ/kq;->o:Lׅ/zh0;

    .line 94
    .line 95
    invoke-virtual {v0}, Lׅ/m30;->о()V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_0
    new-instance v1, Ljava/lang/AssertionError;

    .line 100
    .line 101
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    sub-int/2addr v3, v2

    .line 106
    new-instance v2, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    const-string v4, "bad slot=8 expecting="

    .line 109
    .line 110
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v3, " in FastStaticPrefs="

    .line 117
    .line 118
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    throw v1
.end method


# virtual methods
.method public final x(I)Lׅ/q71;
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lׅ/jc;

    .line 9
    .line 10
    const/4 v0, 0x7

    .line 11
    invoke-direct {p1, v0}, Lׅ/jc;-><init>(I)V

    .line 12
    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_1
    new-instance p1, Lׅ/jc;

    .line 16
    .line 17
    const/4 v0, 0x6

    .line 18
    invoke-direct {p1, v0}, Lׅ/jc;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method
