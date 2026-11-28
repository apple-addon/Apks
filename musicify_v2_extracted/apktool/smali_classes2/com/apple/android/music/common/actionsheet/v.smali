.class public final Lcom/apple/android/music/common/actionsheet/v;
.super Lcom/google/android/material/bottomsheet/b;
.source "MusicApp"


# instance fields
.field public Q:Ljava/lang/Integer;

.field public T:Ljava/lang/Integer;

.field public U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final V:Lcom/apple/android/music/common/actionsheet/v$b;


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/bottomsheet/b;-><init>(Landroid/content/Context;I)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/apple/android/music/common/actionsheet/v$b;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/actionsheet/v$b;-><init>(Lcom/apple/android/music/common/actionsheet/v;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/v;->V:Lcom/apple/android/music/common/actionsheet/v$b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final setContentView(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lk/r;->c()Lk/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lk/f;->p(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    const v0, 0x7f0a0094

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->D(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/v;->V:Lcom/apple/android/music/common/actionsheet/v$b;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->I(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->x(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->K(Z)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 44
    .line 45
    iget-object v2, p0, Lcom/apple/android/music/common/actionsheet/v;->Q:Ljava/lang/Integer;

    .line 46
    .line 47
    if-nez v2, :cond_0

    .line 48
    .line 49
    const/4 v2, -0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    :goto_0
    const/4 v3, 0x0

    .line 56
    invoke-virtual {v0, v2, v3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->L(IZ)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 60
    .line 61
    iget-object v2, p0, Lcom/apple/android/music/common/actionsheet/v;->T:Ljava/lang/Integer;

    .line 62
    .line 63
    if-nez v2, :cond_1

    .line 64
    .line 65
    const/4 v2, 0x3

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    :goto_1
    invoke-virtual {v0, v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->J(Z)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 80
    .line 81
    iput-boolean v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->l0:Z

    .line 82
    .line 83
    const v0, 0x7f0a0095

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    new-instance v0, Lcom/apple/android/music/common/actionsheet/v$a;

    .line 91
    .line 92
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/actionsheet/v$a;-><init>(Lcom/apple/android/music/common/actionsheet/v;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 96
    .line 97
    .line 98
    :cond_2
    return-void
.end method
