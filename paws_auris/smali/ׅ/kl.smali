.class public final Lׅ/kl;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic B:Lcom/google/android/material/chip/ChipGroup;


# direct methods
.method public constructor <init>(Lcom/google/android/material/chip/ChipGroup;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/kl;->B:Lcom/google/android/material/chip/ChipGroup;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/kl;->B:Lcom/google/android/material/chip/ChipGroup;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/google/android/material/chip/ChipGroup;->O:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    :goto_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-ge v3, v4, :cond_2

    .line 20
    .line 21
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    instance-of v5, v4, Lcom/google/android/material/chip/Chip;

    .line 26
    .line 27
    if-eqz v5, :cond_1

    .line 28
    .line 29
    move-object v5, v4

    .line 30
    check-cast v5, Lcom/google/android/material/chip/Chip;

    .line 31
    .line 32
    invoke-virtual {v5}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    invoke-virtual {v4}, Landroid/view/View;->getId()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    iget-boolean v4, v0, Lcom/google/android/material/chip/ChipGroup;->Р:Z

    .line 50
    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :goto_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    iget-boolean v1, v0, Lcom/google/android/material/chip/ChipGroup;->P:Z

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    const/4 v1, 0x1

    .line 72
    invoke-virtual {v0, p2, v1}, Lcom/google/android/material/chip/ChipGroup;->В(IZ)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    iput p1, v0, Lcom/google/android/material/chip/ChipGroup;->О:I

    .line 80
    .line 81
    return-void

    .line 82
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    const/4 v1, -0x1

    .line 87
    if-eqz p2, :cond_5

    .line 88
    .line 89
    iget p2, v0, Lcom/google/android/material/chip/ChipGroup;->О:I

    .line 90
    .line 91
    if-eq p2, v1, :cond_4

    .line 92
    .line 93
    if-eq p2, p1, :cond_4

    .line 94
    .line 95
    iget-boolean v1, v0, Lcom/google/android/material/chip/ChipGroup;->Р:Z

    .line 96
    .line 97
    if-eqz v1, :cond_4

    .line 98
    .line 99
    invoke-virtual {v0, p2, v2}, Lcom/google/android/material/chip/ChipGroup;->В(IZ)V

    .line 100
    .line 101
    .line 102
    :cond_4
    iput p1, v0, Lcom/google/android/material/chip/ChipGroup;->О:I

    .line 103
    .line 104
    return-void

    .line 105
    :cond_5
    iget p2, v0, Lcom/google/android/material/chip/ChipGroup;->О:I

    .line 106
    .line 107
    if-ne p2, p1, :cond_6

    .line 108
    .line 109
    iput v1, v0, Lcom/google/android/material/chip/ChipGroup;->О:I

    .line 110
    .line 111
    :cond_6
    :goto_2
    return-void
.end method
