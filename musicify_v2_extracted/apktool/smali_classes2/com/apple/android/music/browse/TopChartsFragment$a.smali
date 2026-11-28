.class public final Lcom/apple/android/music/browse/TopChartsFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements La8/d$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/browse/TopChartsFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/browse/TopChartsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/browse/TopChartsFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartsFragment$a;->a:Lcom/apple/android/music/browse/TopChartsFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(La8/a;Landroid/widget/PopupWindow;)V
    .locals 2

    .line 1
    iget v0, p1, La8/a;->e:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartsFragment$a;->a:Lcom/apple/android/music/browse/TopChartsFragment;

    .line 4
    .line 5
    const/16 v1, 0x3e9

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const p1, 0x7f0a008c

    .line 14
    .line 15
    .line 16
    invoke-static {p0, p1}, LM9/p;->a(Landroid/content/Context;I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/16 v1, 0x3ea

    .line 21
    .line 22
    if-ne v0, v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const p1, 0x7f0a0056

    .line 29
    .line 30
    .line 31
    invoke-static {p0, p1}, LM9/p;->a(Landroid/content/Context;I)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-boolean v0, p1, La8/a;->f:Z

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/browse/TopChartViewModel;->getChartGenreList()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget p1, p1, La8/a;->e:I

    .line 46
    .line 47
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Lcom/apple/android/music/model/Link;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/model/Link;->getUrl()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v0, v1}, Lcom/apple/android/music/browse/TopChartViewModel;->setUrl(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 63
    .line 64
    invoke-virtual {v0, p1}, Lcom/apple/android/music/browse/TopChartViewModel;->setSelectedChartGenre(Lcom/apple/android/music/model/Link;)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/browse/TopChartViewModel;->invalidate()V

    .line 70
    .line 71
    .line 72
    const/4 p1, 0x0

    .line 73
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->j:Lcom/apple/android/music/browse/q;

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/browse/TopChartsFragment;->reload()V

    .line 76
    .line 77
    .line 78
    :cond_2
    :goto_0
    invoke-virtual {p2}, Landroid/widget/PopupWindow;->dismiss()V

    .line 79
    .line 80
    .line 81
    return-void
.end method
