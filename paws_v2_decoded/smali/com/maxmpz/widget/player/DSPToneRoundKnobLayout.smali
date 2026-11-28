.class public Lcom/maxmpz/widget/player/DSPToneRoundKnobLayout;
.super Lcom/maxmpz/widget/player/DSPRoundKnobLayout;
.source "_"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    sget-object p2, Lׅ/q20;->T:Lׅ/pt1;

    .line 5
    .line 6
    iget p2, p2, Lׅ/zf0;->А:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz p2, :cond_3

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-eq p2, v2, :cond_2

    .line 14
    .line 15
    iget-object p2, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->t:Lׅ/uq;

    .line 16
    .line 17
    const v2, 0x7f080264

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    float-to-double v1, v1

    .line 25
    const/high16 v3, 0x42c80000    # 100.0f

    .line 26
    .line 27
    float-to-double v3, v3

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-nez v5, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iput-object p1, p2, Lcom/maxmpz/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    :goto_0
    iput-object v0, p2, Lcom/maxmpz/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 44
    .line 45
    :goto_1
    iput-wide v1, p2, Lcom/maxmpz/widget/player/RoundKnob;->j:D

    .line 46
    .line 47
    iput-wide v1, p2, Lcom/maxmpz/widget/player/RoundKnob;->l:D

    .line 48
    .line 49
    iput-wide v3, p2, Lcom/maxmpz/widget/player/RoundKnob;->k:D

    .line 50
    .line 51
    iput-wide v1, p2, Lcom/maxmpz/widget/player/RoundKnob;->m:D

    .line 52
    .line 53
    const/4 p1, 0x0

    .line 54
    iput p1, p2, Lcom/maxmpz/widget/player/RoundKnob;->b0:I

    .line 55
    .line 56
    return-void

    .line 57
    :cond_2
    iget-object p1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->t:Lׅ/uq;

    .line 58
    .line 59
    float-to-double v0, v1

    .line 60
    const/high16 p2, 0x41700000    # 15.0f

    .line 61
    .line 62
    float-to-double v3, p2

    .line 63
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    const-string p2, "%.1f"

    .line 67
    .line 68
    iput-object p2, p1, Lcom/maxmpz/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 69
    .line 70
    iput-wide v0, p1, Lcom/maxmpz/widget/player/RoundKnob;->j:D

    .line 71
    .line 72
    iput-wide v0, p1, Lcom/maxmpz/widget/player/RoundKnob;->l:D

    .line 73
    .line 74
    iput-wide v3, p1, Lcom/maxmpz/widget/player/RoundKnob;->k:D

    .line 75
    .line 76
    iput-wide v0, p1, Lcom/maxmpz/widget/player/RoundKnob;->m:D

    .line 77
    .line 78
    iput v2, p1, Lcom/maxmpz/widget/player/RoundKnob;->b0:I

    .line 79
    .line 80
    return-void

    .line 81
    :cond_3
    iget-object p1, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->t:Lׅ/uq;

    .line 82
    .line 83
    float-to-double v1, v1

    .line 84
    iput-object v0, p1, Lcom/maxmpz/widget/player/RoundKnob;->i:Ljava/lang/String;

    .line 85
    .line 86
    iput-wide v1, p1, Lcom/maxmpz/widget/player/RoundKnob;->j:D

    .line 87
    .line 88
    iput-wide v1, p1, Lcom/maxmpz/widget/player/RoundKnob;->l:D

    .line 89
    .line 90
    iput-wide v1, p1, Lcom/maxmpz/widget/player/RoundKnob;->k:D

    .line 91
    .line 92
    iput-wide v1, p1, Lcom/maxmpz/widget/player/RoundKnob;->m:D

    .line 93
    .line 94
    const/4 p2, -0x1

    .line 95
    iput p2, p1, Lcom/maxmpz/widget/player/RoundKnob;->b0:I

    .line 96
    .line 97
    return-void
.end method


# virtual methods
.method public final w1(Landroid/content/Context;Landroid/util/AttributeSet;II)Ljava/lang/CharSequence;
    .locals 1

    .line 1
    sget-object v0, Lׅ/q20;->T:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->M:Z

    .line 11
    .line 12
    invoke-super {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/DSPRoundKnobLayout;->w1(Landroid/content/Context;Landroid/util/AttributeSet;II)Ljava/lang/CharSequence;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
