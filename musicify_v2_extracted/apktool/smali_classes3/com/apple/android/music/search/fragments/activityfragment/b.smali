.class public final synthetic Lcom/apple/android/music/search/fragments/activityfragment/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/activityfragment/b;->a:Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    sget-object p1, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/activityfragment/b;->a:Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->b:Landroidx/lifecycle/d0;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/apple/android/music/search/SearchViewModel;

    .line 12
    .line 13
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lcom/apple/android/music/search/SearchViewModel;->setShowSearchKeyboardAutomatically(Ljava/lang/Boolean;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v3, 0x0

    .line 23
    const/16 v6, 0xe

    .line 24
    .line 25
    const v2, 0x7f0a0930

    .line 26
    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
