.class public final Lcom/google/android/material/datepicker/e;
.super Lׅ/ec1;
.source "_"


# instance fields
.field public final A:Lcom/google/android/material/datepicker/H;


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/H;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lׅ/ec1;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/material/datepicker/e;->A:Lcom/google/android/material/datepicker/H;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/e;->A:Lcom/google/android/material/datepicker/H;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/material/datepicker/H;->z1:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 4
    .line 5
    iget v0, v0, Lcom/google/android/material/datepicker/CalendarConstraints;->y:I

    .line 6
    .line 7
    return v0
.end method

.method public final onBindViewHolder(Lׅ/sc1;I)V
    .locals 9

    .line 1
    check-cast p1, Lׅ/tb2;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/material/datepicker/e;->A:Lcom/google/android/material/datepicker/H;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/google/android/material/datepicker/H;->z1:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/google/android/material/datepicker/CalendarConstraints;->B:Lcom/google/android/material/datepicker/Month;

    .line 8
    .line 9
    iget v1, v1, Lcom/google/android/material/datepicker/Month;->X:I

    .line 10
    .line 11
    add-int/2addr v1, p2

    .line 12
    iget-object p2, p1, Lׅ/tb2;->O:Landroid/widget/TextView;

    .line 13
    .line 14
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const v2, 0x7f0803c9

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    iget-object p1, p1, Lׅ/tb2;->O:Landroid/widget/TextView;

    .line 26
    .line 27
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const/4 v4, 0x1

    .line 36
    new-array v5, v4, [Ljava/lang/Object;

    .line 37
    .line 38
    const/4 v6, 0x0

    .line 39
    aput-object v3, v5, v6

    .line 40
    .line 41
    const-string v3, "%d"

    .line 42
    .line 43
    invoke-static {v2, v3, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    new-array v3, v4, [Ljava/lang/Object;

    .line 55
    .line 56
    aput-object v2, v3, v6

    .line 57
    .line 58
    invoke-static {p2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p1, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    iget-object p2, v0, Lcom/google/android/material/datepicker/H;->C1:Lׅ/zi;

    .line 66
    .line 67
    invoke-static {}, Lׅ/a62;->X()Ljava/util/Calendar;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v2, v4}, Ljava/util/Calendar;->get(I)I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-ne v3, v1, :cond_0

    .line 76
    .line 77
    iget-object v3, p2, Lׅ/zi;->Х:Ljava/lang/Object;

    .line 78
    .line 79
    :goto_0
    check-cast v3, Lׅ/e3;

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_0
    iget-object v3, p2, Lׅ/zi;->A:Ljava/lang/Object;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :goto_1
    iget-object v0, v0, Lcom/google/android/material/datepicker/H;->y1:Lcom/google/android/material/datepicker/DateSelector;

    .line 86
    .line 87
    invoke-interface {v0}, Lcom/google/android/material/datepicker/DateSelector;->X()Ljava/util/ArrayList;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    :cond_1
    :goto_2
    if-ge v6, v5, :cond_2

    .line 96
    .line 97
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    add-int/lit8 v6, v6, 0x1

    .line 102
    .line 103
    check-cast v7, Ljava/lang/Long;

    .line 104
    .line 105
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 106
    .line 107
    .line 108
    move-result-wide v7

    .line 109
    invoke-virtual {v2, v7, v8}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2, v4}, Ljava/util/Calendar;->get(I)I

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    if-ne v7, v1, :cond_1

    .line 117
    .line 118
    iget-object v3, p2, Lׅ/zi;->х:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v3, Lׅ/e3;

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_2
    invoke-virtual {v3, p1}, Lׅ/e3;->p(Landroid/widget/TextView;)V

    .line 124
    .line 125
    .line 126
    new-instance p2, Lcom/google/android/material/datepicker/d;

    .line 127
    .line 128
    invoke-direct {p2, p0, v1}, Lcom/google/android/material/datepicker/d;-><init>(Lcom/google/android/material/datepicker/e;I)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 132
    .line 133
    .line 134
    return-void
.end method

.method public final onCreateViewHolder(Landroid/view/ViewGroup;I)Lׅ/sc1;
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const v0, 0x7f0400fb

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Landroid/widget/TextView;

    .line 18
    .line 19
    new-instance p2, Lׅ/tb2;

    .line 20
    .line 21
    invoke-direct {p2, p1}, Lׅ/tb2;-><init>(Landroid/widget/TextView;)V

    .line 22
    .line 23
    .line 24
    return-object p2
.end method
