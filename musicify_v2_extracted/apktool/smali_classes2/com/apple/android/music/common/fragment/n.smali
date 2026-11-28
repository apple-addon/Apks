.class public final synthetic Lcom/apple/android/music/common/fragment/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/NavTabsViewModel;

.field public final synthetic b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

.field public final synthetic c:LO4/H;

.field public final synthetic d:LF7/p;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/NavTabsViewModel;Lcom/apple/android/music/common/fragment/MusicContentFragment;LO4/H;LF7/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/n;->a:Lcom/apple/android/music/common/NavTabsViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/n;->b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/fragment/n;->c:LO4/H;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/common/fragment/n;->d:LF7/p;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/music/common/y;

    .line 2
    .line 3
    const-string v0, "navTab"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p1, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/n;->a:Lcom/apple/android/music/common/NavTabsViewModel;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/common/NavTabsViewModel;->getSelectedTab()Lcom/apple/android/music/common/z;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eq v1, p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/NavTabsViewModel;->setSelectedTab(Lcom/apple/android/music/common/z;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/n;->b:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v2, "getChildFragmentManager(...)"

    .line 30
    .line 31
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/n;->c:LO4/H;

    .line 35
    .line 36
    invoke-virtual {v0, p1, p0, v1}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->m1(Lcom/apple/android/music/common/z;LO4/H;Landroidx/fragment/app/G;)Landroidx/fragment/app/a;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const/4 p1, 0x0

    .line 41
    invoke-virtual {p0, p1}, Landroidx/fragment/app/S;->c(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    invoke-virtual {p0, p1}, Landroidx/fragment/app/a;->h(Z)I

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p0}, Landroidx/fragment/app/G;->B()V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/n;->d:LF7/p;

    .line 57
    .line 58
    invoke-virtual {p0}, LF7/p;->invoke()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
