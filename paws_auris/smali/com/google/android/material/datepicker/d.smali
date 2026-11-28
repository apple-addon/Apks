.class public final Lcom/google/android/material/datepicker/d;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic A:Lcom/google/android/material/datepicker/e;

.field public final synthetic B:I


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/e;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/material/datepicker/d;->A:Lcom/google/android/material/datepicker/e;

    .line 5
    .line 6
    iput p2, p0, Lcom/google/android/material/datepicker/d;->B:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/google/android/material/datepicker/d;->A:Lcom/google/android/material/datepicker/e;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/google/android/material/datepicker/e;->A:Lcom/google/android/material/datepicker/H;

    .line 4
    .line 5
    iget-object v0, p1, Lcom/google/android/material/datepicker/H;->A1:Lcom/google/android/material/datepicker/Month;

    .line 6
    .line 7
    iget v0, v0, Lcom/google/android/material/datepicker/Month;->A:I

    .line 8
    .line 9
    iget v1, p0, Lcom/google/android/material/datepicker/d;->B:I

    .line 10
    .line 11
    invoke-static {v1, v0}, Lcom/google/android/material/datepicker/Month;->К(II)Lcom/google/android/material/datepicker/Month;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p1, Lcom/google/android/material/datepicker/H;->z1:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 16
    .line 17
    iget-object v2, v1, Lcom/google/android/material/datepicker/CalendarConstraints;->A:Lcom/google/android/material/datepicker/Month;

    .line 18
    .line 19
    iget-object v1, v1, Lcom/google/android/material/datepicker/CalendarConstraints;->B:Lcom/google/android/material/datepicker/Month;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/google/android/material/datepicker/Month;->у(Lcom/google/android/material/datepicker/Month;)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-gez v3, :cond_0

    .line 26
    .line 27
    move-object v0, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v0, v2}, Lcom/google/android/material/datepicker/Month;->у(Lcom/google/android/material/datepicker/Month;)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-lez v1, :cond_1

    .line 34
    .line 35
    move-object v0, v2

    .line 36
    :cond_1
    :goto_0
    invoke-virtual {p1, v0}, Lcom/google/android/material/datepicker/H;->H(Lcom/google/android/material/datepicker/Month;)V

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-virtual {p1, v0}, Lcom/google/android/material/datepicker/H;->Р(I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
