.class public final synthetic LCf/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LCf/h;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCf/h;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LCf/h;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LCf/h;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Lcom/google/android/material/search/SearchView;

    .line 10
    .line 11
    iget-object p0, v1, Lcom/google/android/material/search/SearchView;->k:Landroid/widget/EditText;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->clearFocus()V

    .line 14
    .line 15
    .line 16
    iget-object v2, v1, Lcom/google/android/material/search/SearchView;->V:Lcom/google/android/material/search/SearchBar;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2}, Landroid/view/View;->requestFocus()Z

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-boolean v1, v1, Lcom/google/android/material/search/SearchView;->e0:Z

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    sget-object v1, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 28
    .line 29
    invoke-static {p0}, Lx2/E$j;->c(Landroid/view/View;)Lx2/W;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    iget-object p0, v1, Lx2/W;->a:Lx2/W$a;

    .line 36
    .line 37
    iget-object v1, p0, Lx2/W$a;->b:Lx2/v;

    .line 38
    .line 39
    iget-object v1, v1, Lx2/v;->a:Lx2/v$b;

    .line 40
    .line 41
    invoke-virtual {v1}, Lx2/v$b;->a()V

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, Lx2/W$a;->a:Landroid/view/WindowInsetsController;

    .line 45
    .line 46
    invoke-interface {p0, v0}, Landroid/view/WindowInsetsController;->hide(I)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const-class v2, Landroid/view/inputmethod/InputMethodManager;

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    .line 61
    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {v1, p0, v0}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 69
    .line 70
    .line 71
    :cond_2
    :goto_0
    return-void

    .line 72
    :pswitch_0
    check-cast v1, Lcom/google/android/material/carousel/CarouselLayoutManager;

    .line 73
    .line 74
    invoke-virtual {v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->n1()V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :pswitch_1
    check-cast v1, LN4/a;

    .line 79
    .line 80
    invoke-virtual {v1}, LN4/a;->n()V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :pswitch_2
    const/4 p0, 0x1

    .line 85
    check-cast v1, LGf/g;

    .line 86
    .line 87
    invoke-virtual {v1, p0}, LGf/g;->t(Z)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :pswitch_3
    check-cast v1, Lcom/google/android/material/sidesheet/SideSheetBehavior$d;

    .line 92
    .line 93
    iput-boolean v0, v1, Lcom/google/android/material/sidesheet/SideSheetBehavior$d;->b:Z

    .line 94
    .line 95
    iget-object p0, v1, Lcom/google/android/material/sidesheet/SideSheetBehavior$d;->d:Lcom/google/android/material/sidesheet/SideSheetBehavior;

    .line 96
    .line 97
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->j:LH2/d;

    .line 98
    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    invoke-virtual {v0}, LH2/d;->g()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_3

    .line 106
    .line 107
    iget p0, v1, Lcom/google/android/material/sidesheet/SideSheetBehavior$d;->a:I

    .line 108
    .line 109
    invoke-virtual {v1, p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior$d;->a(I)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_3
    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->h:I

    .line 114
    .line 115
    const/4 v2, 0x2

    .line 116
    if-ne v0, v2, :cond_4

    .line 117
    .line 118
    iget v0, v1, Lcom/google/android/material/sidesheet/SideSheetBehavior$d;->a:I

    .line 119
    .line 120
    invoke-virtual {p0, v0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->y(I)V

    .line 121
    .line 122
    .line 123
    :cond_4
    :goto_1
    return-void

    .line 124
    nop

    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
