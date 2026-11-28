.class public final Lcom/google/android/material/datepicker/K;
.super Lׅ/mc1;
.source "_"


# instance fields
.field public final synthetic B:Lcom/google/android/material/button/MaterialButton;

.field public final synthetic А:Lcom/google/android/material/datepicker/H;

.field public final synthetic В:Lcom/google/android/material/datepicker/С;


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/H;Lcom/google/android/material/datepicker/С;Lcom/google/android/material/button/MaterialButton;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/material/datepicker/K;->А:Lcom/google/android/material/datepicker/H;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/material/datepicker/K;->В:Lcom/google/android/material/datepicker/С;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/google/android/material/datepicker/K;->B:Lcom/google/android/material/button/MaterialButton;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final B(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/google/android/material/datepicker/K;->В:Lcom/google/android/material/datepicker/С;

    .line 2
    .line 3
    iget-object p3, p1, Lcom/google/android/material/datepicker/С;->х:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/datepicker/K;->А:Lcom/google/android/material/datepicker/H;

    .line 6
    .line 7
    if-gez p2, :cond_1

    .line 8
    .line 9
    iget-object p2, v0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    iget-object p2, p2, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 12
    .line 13
    check-cast p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p2}, Lׅ/kc1;->o()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-virtual {p2, v1, v2, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->v0(IIZ)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    if-nez p2, :cond_0

    .line 25
    .line 26
    const/4 p2, -0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {p2}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object p2, v0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 34
    .line 35
    iget-object p2, p2, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 36
    .line 37
    check-cast p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 38
    .line 39
    invoke-virtual {p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->t0()I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    :goto_0
    iget-object v1, p3, Lcom/google/android/material/datepicker/CalendarConstraints;->B:Lcom/google/android/material/datepicker/Month;

    .line 44
    .line 45
    iget-object v1, v1, Lcom/google/android/material/datepicker/Month;->B:Ljava/util/Calendar;

    .line 46
    .line 47
    invoke-static {v1}, Lׅ/a62;->А(Ljava/util/Calendar;)Ljava/util/Calendar;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const/4 v2, 0x2

    .line 52
    invoke-virtual {v1, v2, p2}, Ljava/util/Calendar;->add(II)V

    .line 53
    .line 54
    .line 55
    new-instance v3, Lcom/google/android/material/datepicker/Month;

    .line 56
    .line 57
    invoke-direct {v3, v1}, Lcom/google/android/material/datepicker/Month;-><init>(Ljava/util/Calendar;)V

    .line 58
    .line 59
    .line 60
    iput-object v3, v0, Lcom/google/android/material/datepicker/H;->A1:Lcom/google/android/material/datepicker/Month;

    .line 61
    .line 62
    iget-object p3, p3, Lcom/google/android/material/datepicker/CalendarConstraints;->B:Lcom/google/android/material/datepicker/Month;

    .line 63
    .line 64
    iget-object p3, p3, Lcom/google/android/material/datepicker/Month;->B:Ljava/util/Calendar;

    .line 65
    .line 66
    invoke-static {p3}, Lׅ/a62;->А(Ljava/util/Calendar;)Ljava/util/Calendar;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    invoke-virtual {p3, v2, p2}, Ljava/util/Calendar;->add(II)V

    .line 71
    .line 72
    .line 73
    new-instance p2, Lcom/google/android/material/datepicker/Month;

    .line 74
    .line 75
    invoke-direct {p2, p3}, Lcom/google/android/material/datepicker/Month;-><init>(Ljava/util/Calendar;)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p1, Lcom/google/android/material/datepicker/С;->A:Landroid/view/ContextThemeWrapper;

    .line 79
    .line 80
    invoke-virtual {p2, p1}, Lcom/google/android/material/datepicker/Month;->Р(Landroid/content/Context;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    iget-object p2, p0, Lcom/google/android/material/datepicker/K;->B:Lcom/google/android/material/button/MaterialButton;

    .line 85
    .line 86
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public final В(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/google/android/material/datepicker/K;->B:Lcom/google/android/material/button/MaterialButton;

    .line 4
    .line 5
    invoke-virtual {p2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1, p2}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
