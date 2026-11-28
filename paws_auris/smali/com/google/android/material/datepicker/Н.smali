.class public final Lcom/google/android/material/datepicker/Н;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic A:Lcom/google/android/material/datepicker/С;

.field public final synthetic B:I

.field public final synthetic X:Lcom/google/android/material/datepicker/H;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/datepicker/H;Lcom/google/android/material/datepicker/С;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/google/android/material/datepicker/Н;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/google/android/material/datepicker/Н;->X:Lcom/google/android/material/datepicker/H;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/google/android/material/datepicker/Н;->A:Lcom/google/android/material/datepicker/С;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget p1, p0, Lcom/google/android/material/datepicker/Н;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/google/android/material/datepicker/Н;->X:Lcom/google/android/material/datepicker/H;

    .line 7
    .line 8
    iget-object v0, p1, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 11
    .line 12
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->t0()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 19
    .line 20
    if-ltz v0, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, Lcom/google/android/material/datepicker/Н;->A:Lcom/google/android/material/datepicker/С;

    .line 23
    .line 24
    iget-object v1, v1, Lcom/google/android/material/datepicker/С;->х:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 25
    .line 26
    iget-object v1, v1, Lcom/google/android/material/datepicker/CalendarConstraints;->B:Lcom/google/android/material/datepicker/Month;

    .line 27
    .line 28
    iget-object v1, v1, Lcom/google/android/material/datepicker/Month;->B:Ljava/util/Calendar;

    .line 29
    .line 30
    invoke-static {v1}, Lׅ/a62;->А(Ljava/util/Calendar;)Ljava/util/Calendar;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/4 v2, 0x2

    .line 35
    invoke-virtual {v1, v2, v0}, Ljava/util/Calendar;->add(II)V

    .line 36
    .line 37
    .line 38
    new-instance v0, Lcom/google/android/material/datepicker/Month;

    .line 39
    .line 40
    invoke-direct {v0, v1}, Lcom/google/android/material/datepicker/Month;-><init>(Ljava/util/Calendar;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lcom/google/android/material/datepicker/H;->H(Lcom/google/android/material/datepicker/Month;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void

    .line 47
    :pswitch_0
    iget-object p1, p0, Lcom/google/android/material/datepicker/Н;->X:Lcom/google/android/material/datepicker/H;

    .line 48
    .line 49
    iget-object v0, p1, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 50
    .line 51
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 52
    .line 53
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-virtual {v0}, Lׅ/kc1;->o()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-virtual {v0, v1, v2, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->v0(IIZ)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-nez v0, :cond_1

    .line 65
    .line 66
    const/4 v0, -0x1

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-static {v0}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    :goto_0
    add-int/lit8 v0, v0, 0x1

    .line 73
    .line 74
    iget-object v1, p1, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 75
    .line 76
    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 77
    .line 78
    invoke-virtual {v1}, Lׅ/ec1;->getItemCount()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-ge v0, v1, :cond_2

    .line 83
    .line 84
    iget-object v1, p0, Lcom/google/android/material/datepicker/Н;->A:Lcom/google/android/material/datepicker/С;

    .line 85
    .line 86
    iget-object v1, v1, Lcom/google/android/material/datepicker/С;->х:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 87
    .line 88
    iget-object v1, v1, Lcom/google/android/material/datepicker/CalendarConstraints;->B:Lcom/google/android/material/datepicker/Month;

    .line 89
    .line 90
    iget-object v1, v1, Lcom/google/android/material/datepicker/Month;->B:Ljava/util/Calendar;

    .line 91
    .line 92
    invoke-static {v1}, Lׅ/a62;->А(Ljava/util/Calendar;)Ljava/util/Calendar;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    const/4 v2, 0x2

    .line 97
    invoke-virtual {v1, v2, v0}, Ljava/util/Calendar;->add(II)V

    .line 98
    .line 99
    .line 100
    new-instance v0, Lcom/google/android/material/datepicker/Month;

    .line 101
    .line 102
    invoke-direct {v0, v1}, Lcom/google/android/material/datepicker/Month;-><init>(Ljava/util/Calendar;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v0}, Lcom/google/android/material/datepicker/H;->H(Lcom/google/android/material/datepicker/Month;)V

    .line 106
    .line 107
    .line 108
    :cond_2
    return-void

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
