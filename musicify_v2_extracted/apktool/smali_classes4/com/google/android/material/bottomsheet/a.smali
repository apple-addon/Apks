.class public final Lcom/google/android/material/bottomsheet/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lx2/q;


# instance fields
.field public final synthetic a:Lcom/google/android/material/bottomsheet/b;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomsheet/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/material/bottomsheet/a;->a:Lcom/google/android/material/bottomsheet/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final f(Landroid/view/View;Lx2/V;)Lx2/V;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/material/bottomsheet/a;->a:Lcom/google/android/material/bottomsheet/b;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/b;->y:Lcom/google/android/material/bottomsheet/b$b;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/b;->f:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->I(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    new-instance p1, Lcom/google/android/material/bottomsheet/b$b;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/b;->j:Landroid/widget/FrameLayout;

    .line 15
    .line 16
    invoke-direct {p1, v0, p2}, Lcom/google/android/material/bottomsheet/b$b;-><init>(Landroid/view/View;Lx2/V;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/google/android/material/bottomsheet/b;->y:Lcom/google/android/material/bottomsheet/b$b;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomsheet/b$b;->e(Landroid/view/Window;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/b;->f:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 29
    .line 30
    iget-object p0, p0, Lcom/google/android/material/bottomsheet/b;->y:Lcom/google/android/material/bottomsheet/b$b;

    .line 31
    .line 32
    invoke-virtual {p1, p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->x(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;)V

    .line 33
    .line 34
    .line 35
    return-object p2
.end method
