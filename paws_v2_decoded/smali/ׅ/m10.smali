.class public final Lׅ/m10;
.super Lׅ/yw1;
.source "_"


# instance fields
.field public final A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public final H:[I

.field public final K:[Ljava/lang/String;

.field public P:I

.field public X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

.field public final p:Lׅ/q10;

.field public x:Lׅ/mx1;

.field public final y:Lׅ/s;

.field public final О:Lׅ/v8;

.field public Р:I

.field public final р:I


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/tm;)V
    .locals 3

    .line 1
    const p2, 0x7f0d03aa

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p2}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-direct {p0, p2}, Lׅ/yw1;-><init>(Lcom/maxmpz/widget/MsgBus;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 12
    .line 13
    new-instance p1, Lׅ/s;

    .line 14
    .line 15
    invoke-direct {p1}, Lׅ/s;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lׅ/m10;->y:Lׅ/s;

    .line 19
    .line 20
    iget-object p1, p1, Lׅ/s;->A:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    new-array p2, p1, [Ljava/lang/String;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    const/4 v1, 0x0

    .line 32
    :goto_0
    if-ge v1, p1, :cond_0

    .line 33
    .line 34
    const-string v2, ""

    .line 35
    .line 36
    aput-object v2, p2, v1

    .line 37
    .line 38
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iput-object p2, p0, Lׅ/m10;->K:[Ljava/lang/String;

    .line 42
    .line 43
    iget-object p1, p0, Lׅ/m10;->y:Lׅ/s;

    .line 44
    .line 45
    iget-object p1, p1, Lׅ/s;->A:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    new-array p1, p1, [I

    .line 54
    .line 55
    iput-object p1, p0, Lׅ/m10;->H:[I

    .line 56
    .line 57
    iget-object p1, p0, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-eqz p1, :cond_1

    .line 64
    .line 65
    const-string p2, "drawable"

    .line 66
    .line 67
    const-string v0, "android"

    .line 68
    .line 69
    const-string v1, "progress_small_material"

    .line 70
    .line 71
    invoke-virtual {p1, v1, p2, v0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    :cond_1
    iput v0, p0, Lׅ/m10;->р:I

    .line 76
    .line 77
    iget-object p1, p0, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 78
    .line 79
    new-instance p2, Lׅ/t10;

    .line 80
    .line 81
    new-instance v0, Lׅ/О;

    .line 82
    .line 83
    const/16 v1, 0xb

    .line 84
    .line 85
    invoke-direct {v0, v1, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    invoke-direct {p2, v0}, Lׅ/t10;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 89
    .line 90
    .line 91
    new-instance v0, Lׅ/q10;

    .line 92
    .line 93
    invoke-direct {v0, p1, p2}, Lׅ/r10;-><init>(Landroid/content/Context;Lׅ/t10;)V

    .line 94
    .line 95
    .line 96
    iput-object v0, p0, Lׅ/m10;->p:Lׅ/q10;

    .line 97
    .line 98
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance p2, Lׅ/v8;

    .line 103
    .line 104
    const/4 v0, 0x5

    .line 105
    invoke-direct {p2, p0, p1, v0}, Lׅ/v8;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    .line 106
    .line 107
    .line 108
    iput-object p2, p0, Lׅ/m10;->О:Lׅ/v8;

    .line 109
    .line 110
    return-void
.end method


# virtual methods
.method public final getIntState(I)I
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p1, v0, :cond_0

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/m10;->y:Lׅ/s;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/s;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-gt p1, v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lׅ/m10;->H:[I

    .line 17
    .line 18
    sub-int/2addr p1, v0

    .line 19
    aget p1, v1, p1

    .line 20
    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public final getStringState(I)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p1, v0, :cond_0

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/m10;->y:Lׅ/s;

    .line 5
    .line 6
    iget-object v1, v1, Lׅ/s;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-gt p1, v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lׅ/m10;->K:[Ljava/lang/String;

    .line 17
    .line 18
    sub-int/2addr p1, v0

    .line 19
    aget-object p1, v1, p1

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return-object p1
.end method

.method public final В()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/m10;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    const v1, 0x7f0803b6

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const v2, 0x7f080282

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget v3, p0, Lׅ/m10;->Р:I

    .line 18
    .line 19
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const/4 v4, 0x2

    .line 24
    new-array v4, v4, [Ljava/lang/Object;

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    aput-object v2, v4, v5

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    aput-object v3, v4, v2

    .line 31
    .line 32
    invoke-static {v1, v4}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget v2, p0, Lׅ/m10;->P:I

    .line 37
    .line 38
    int-to-long v2, v2

    .line 39
    const-wide/16 v4, 0x400

    .line 40
    .line 41
    mul-long v2, v2, v4

    .line 42
    .line 43
    invoke-static {v0, v2, v3}, Landroid/text/format/Formatter;->formatShortFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v2, " ("

    .line 48
    .line 49
    const-string v3, ")"

    .line 50
    .line 51
    invoke-static {v1, v2, v0, v3}, Lׅ/cz0;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method
