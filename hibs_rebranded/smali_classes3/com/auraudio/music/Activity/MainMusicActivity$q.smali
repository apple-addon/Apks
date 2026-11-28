.class public Lcom/auraudio/music/Activity/MainMusicActivity$q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/MainMusicActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "q"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/MainMusicActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$q;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onPageScrollStateChanged(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$q;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->E3(Lcom/auraudio/music/Activity/MainMusicActivity;)LI6/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/16 v0, 0x64

    .line 12
    .line 13
    invoke-virtual {p1, v0}, LI6/a;->b(I)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 0

    return-void
.end method

.method public onPageSelected(I)V
    .locals 1

    .line 1
    sget v0, Lcom/auraudio/music/Activity/MainMusicActivity;->w:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/sortlistview/SideBar;->a()V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$q;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->D3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$q;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->l(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget v0, Lcom/auraudio/music/Activity/MainMusicActivity;->v:I

    .line 23
    .line 24
    if-ne p1, v0, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$q;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->D3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$q;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 33
    .line 34
    iget-object v0, v0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->d(Landroid/view/View;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$q;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->D3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->h()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$q;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->D3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->s()V

    .line 58
    .line 59
    .line 60
    :cond_1
    :goto_0
    return-void
.end method
