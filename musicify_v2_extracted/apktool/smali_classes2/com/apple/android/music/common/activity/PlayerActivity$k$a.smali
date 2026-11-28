.class public final Lcom/apple/android/music/common/activity/PlayerActivity$k$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/PlayerActivity$k;->i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/PlayerActivity$k;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/PlayerActivity$k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$k$a;->a:Lcom/apple/android/music/common/activity/PlayerActivity$k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    const/4 p1, 0x1

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$k$a;->a:Lcom/apple/android/music/common/activity/PlayerActivity$k;

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$k;->a:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 7
    .line 8
    new-array v0, p1, [Z

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    aput-boolean p1, v0, v1

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/PlayerActivity;->c1([Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p1, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->X:Landroidx/lifecycle/MutableLiveData;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->QUEUE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 27
    .line 28
    if-eq p1, v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->s1(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;Landroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    invoke-static {}, LW7/d;->a()V

    .line 41
    .line 42
    .line 43
    return-void
.end method
