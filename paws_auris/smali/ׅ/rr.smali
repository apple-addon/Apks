.class public final Lׅ/rr;
.super Lׅ/y40;
.source "_"


# static fields
.field public static final H:Lׅ/qi0;

.field public static final K:Lׅ/rr;

.field public static final O:Lׅ/qi0;

.field public static final P:Lׅ/ui0;

.field public static final p:Lׅ/ri0;

.field public static final Н:Lׅ/qi0;

.field public static final О:Lׅ/ri0;

.field public static final Р:Lׅ/ui0;

.field public static final о:Lׅ/qi0;

.field public static final р:Lׅ/qi0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lׅ/rr;

    .line 2
    .line 3
    const-string v1, "dspi"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/y40;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/rr;->K:Lׅ/rr;

    .line 9
    .line 10
    const-string v1, "eq_eq_bands_enabled"

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-virtual {v0, v1, v2}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sput-object v1, Lׅ/rr;->Н:Lׅ/qi0;

    .line 18
    .line 19
    const-string v1, "eq_tone_bands_enabled"

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    sput-object v1, Lׅ/rr;->H:Lׅ/qi0;

    .line 26
    .line 27
    const-string v1, "eq_preset_id"

    .line 28
    .line 29
    invoke-static {v0, v1}, Lׅ/y40;->о(Lׅ/y40;Ljava/lang/String;)Lׅ/ui0;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sput-object v1, Lׅ/rr;->Р:Lׅ/ui0;

    .line 34
    .line 35
    const-string v1, "eq_user_preset_id"

    .line 36
    .line 37
    invoke-static {v0, v1}, Lׅ/y40;->о(Lׅ/y40;Ljava/lang/String;)Lׅ/ui0;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sput-object v1, Lׅ/rr;->P:Lׅ/ui0;

    .line 42
    .line 43
    const-string v1, "eq_limiter_enabled"

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    sput-object v1, Lׅ/rr;->р:Lׅ/qi0;

    .line 50
    .line 51
    const-string v1, "dsp_stereowide"

    .line 52
    .line 53
    invoke-static {v0, v1}, Lׅ/y40;->у(Lׅ/rr;Ljava/lang/String;)Lׅ/ri0;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    sput-object v1, Lׅ/rr;->p:Lׅ/ri0;

    .line 58
    .line 59
    const-string v1, "dsp_balance"

    .line 60
    .line 61
    invoke-static {v0, v1}, Lׅ/y40;->у(Lׅ/rr;Ljava/lang/String;)Lׅ/ri0;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    sput-object v1, Lׅ/rr;->О:Lׅ/ri0;

    .line 66
    .line 67
    const-string v1, "dsp_mix_to_mono"

    .line 68
    .line 69
    const/4 v3, 0x0

    .line 70
    invoke-virtual {v0, v1, v3}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    sput-object v1, Lׅ/rr;->O:Lׅ/qi0;

    .line 75
    .line 76
    const-string v1, "eq_autosave"

    .line 77
    .line 78
    invoke-virtual {v0, v1, v2}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    sput-object v1, Lׅ/rr;->о:Lׅ/qi0;

    .line 83
    .line 84
    invoke-virtual {v0}, Lׅ/y40;->O()V

    .line 85
    .line 86
    .line 87
    return-void
.end method


# virtual methods
.method public final x(I)Lׅ/u81;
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
    new-instance p1, Lׅ/ug;

    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    invoke-direct {p1, v0}, Lׅ/ug;-><init>(I)V

    .line 12
    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_1
    new-instance p1, Lׅ/ug;

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    invoke-direct {p1, v0}, Lׅ/ug;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method
