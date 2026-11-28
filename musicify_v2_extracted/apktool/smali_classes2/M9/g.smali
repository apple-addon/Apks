.class public final LM9/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/fragment/app/G$p;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/H;

.field public final synthetic b:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

.field public final synthetic c:LM9/h;


# direct methods
.method public constructor <init>(LM9/h;Landroidx/fragment/app/H;Lcom/apple/android/music/common/MainContentActivity;Ljava/util/ArrayList;Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM9/g;->c:LM9/h;

    .line 5
    .line 6
    iput-object p2, p0, LM9/g;->a:Landroidx/fragment/app/H;

    .line 7
    .line 8
    iput-object p5, p0, LM9/g;->b:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 5

    .line 1
    iget-object v0, p0, LM9/g;->a:Landroidx/fragment/app/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/G;->H()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p0, LM9/g;->c:LM9/h;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    iget-object v1, v2, LM9/h;->c:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v0}, Landroidx/fragment/app/G;->H()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    sub-int/2addr v1, v3

    .line 24
    iget-object v4, v0, Landroidx/fragment/app/G;->d:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Landroidx/fragment/app/G$k;

    .line 31
    .line 32
    invoke-interface {v1}, Landroidx/fragment/app/G$k;->getName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    :goto_0
    if-eqz v0, :cond_2

    .line 41
    .line 42
    instance-of v1, v0, Landroidx/navigation/fragment/NavHostFragment;

    .line 43
    .line 44
    if-nez v1, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    check-cast v0, Landroidx/navigation/fragment/NavHostFragment;

    .line 48
    .line 49
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iput-object v1, v2, LM9/h;->a:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v0}, Landroidx/navigation/fragment/NavHostFragment;->d1()LO4/J;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v0, v0, LO4/w;->b:LR4/m;

    .line 60
    .line 61
    invoke-virtual {v0}, LR4/m;->g()LO4/H;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-object v0, v0, LO4/H;->g:LR4/q;

    .line 66
    .line 67
    iget v0, v0, LR4/q;->c:I

    .line 68
    .line 69
    iget-object p0, p0, LM9/g;->b:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 70
    .line 71
    invoke-virtual {p0}, Luf/j;->getMenu()Landroid/view/Menu;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-interface {p0, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-eqz p0, :cond_2

    .line 80
    .line 81
    invoke-interface {p0, v3}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 82
    .line 83
    .line 84
    :cond_2
    :goto_1
    return-void
.end method
