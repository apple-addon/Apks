.class public final synthetic Lׅ/wp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Lׅ/zp1;

.field public final synthetic B:J

.field public final synthetic X:Lׅ/x10;


# direct methods
.method public synthetic constructor <init>(JLׅ/zp1;Lׅ/x10;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lׅ/wp1;->B:J

    .line 5
    .line 6
    iput-object p3, p0, Lׅ/wp1;->A:Lׅ/zp1;

    .line 7
    .line 8
    iput-object p4, p0, Lׅ/wp1;->X:Lׅ/x10;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/wp1;->A:Lׅ/zp1;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 4
    .line 5
    check-cast p1, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 6
    .line 7
    new-instance v2, Lׅ/dw1;

    .line 8
    .line 9
    invoke-direct {v2}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-wide v3, p0, Lׅ/wp1;->B:J

    .line 13
    .line 14
    const-wide/16 v5, 0x0

    .line 15
    .line 16
    cmp-long v7, v3, v5

    .line 17
    .line 18
    if-nez v7, :cond_0

    .line 19
    .line 20
    const-string v0, "-"

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    iget-object v0, v0, Lׅ/zp1;->E:Lcom/maxmpz/widget/StateBus;

    .line 24
    .line 25
    const v7, 0x7f0d05b4

    .line 26
    .line 27
    .line 28
    invoke-interface {v0, v7}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lׅ/w82;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget v0, v0, Lׅ/w82;->B:I

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const v0, 0x7f080a51

    .line 40
    .line 41
    .line 42
    :goto_0
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :goto_1
    const v7, 0x7f080a6a

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-static {v0, v7}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v2, v0}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lׅ/wp1;->X:Lׅ/x10;

    .line 61
    .line 62
    iget-object v0, v0, Lׅ/x10;->r:Lׅ/ci0;

    .line 63
    .line 64
    iget v0, v0, Lׅ/zf0;->А:I

    .line 65
    .line 66
    const/4 v7, 0x1

    .line 67
    if-ne v0, v7, :cond_2

    .line 68
    .line 69
    const-wide/32 v7, 0x8000000

    .line 70
    .line 71
    .line 72
    and-long/2addr v3, v7

    .line 73
    cmp-long v0, v3, v5

    .line 74
    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    const-string v0, " - "

    .line 78
    .line 79
    invoke-virtual {v2, v0}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    const v0, 0x7f0804fa

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    new-instance v1, Landroid/text/style/URLSpan;

    .line 90
    .line 91
    const-string v3, "#perfect_bit_perfect"

    .line 92
    .line 93
    invoke-direct {v1, v3}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2, v0, v1}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_2
    invoke-virtual {p1, v2}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 100
    .line 101
    .line 102
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p1
.end method
