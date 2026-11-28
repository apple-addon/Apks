.class public final synthetic Lcom/apple/android/music/common/fragment/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/material/navigation/NavigationView$c;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

.field public final synthetic b:LO4/H;

.field public final synthetic c:LF7/p;

.field public final synthetic d:Lcom/apple/android/music/common/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;LO4/H;LF7/p;Lcom/apple/android/music/common/MainActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/k;->a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/k;->b:LO4/H;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/fragment/k;->c:LF7/p;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/common/fragment/k;->d:Lcom/apple/android/music/common/MainActivity;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/MenuItem;)V
    .locals 4

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroid/view/MenuItem;->getIntent()Landroid/content/Intent;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v0, v1

    .line 19
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/common/fragment/k;->a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 20
    .line 21
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-object v3, v3, Landroidx/fragment/app/G;->y:Landroidx/fragment/app/o;

    .line 26
    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move-object v3, v1

    .line 35
    :goto_1
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v3, "getChildFragmentManager(...)"

    .line 46
    .line 47
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v3, p0, Lcom/apple/android/music/common/fragment/k;->b:LO4/H;

    .line 51
    .line 52
    invoke-virtual {v2, p1, v3, v0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->l1(Landroid/view/MenuItem;LO4/H;Landroidx/fragment/app/G;)Landroidx/fragment/app/a;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1, v1}, Landroidx/fragment/app/S;->c(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const/4 v0, 0x0

    .line 60
    invoke-virtual {p1, v0}, Landroidx/fragment/app/a;->h(Z)I

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Landroidx/fragment/app/G;->B()V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/k;->c:LF7/p;

    .line 72
    .line 73
    invoke-virtual {p1}, LF7/p;->invoke()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/k;->d:Lcom/apple/android/music/common/MainActivity;

    .line 77
    .line 78
    if-eqz p0, :cond_3

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->g1()Lcom/google/android/material/navigation/NavigationView;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    if-eqz p1, :cond_3

    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    :cond_3
    instance-of p1, v1, LH2/c;

    .line 91
    .line 92
    if-eqz p1, :cond_4

    .line 93
    .line 94
    check-cast v1, LH2/c;

    .line 95
    .line 96
    invoke-interface {v1}, LH2/c;->close()V

    .line 97
    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_4
    if-eqz p0, :cond_5

    .line 101
    .line 102
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->g1()Lcom/google/android/material/navigation/NavigationView;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    if-eqz p0, :cond_5

    .line 107
    .line 108
    invoke-static {p0}, LS4/b;->a(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    if-eqz p0, :cond_5

    .line 113
    .line 114
    const/4 p1, 0x5

    .line 115
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 116
    .line 117
    .line 118
    :cond_5
    :goto_3
    return-void
.end method
