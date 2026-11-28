.class public final Lcom/apple/android/music/search2/RecentlySearchedFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/search2/RecentlySearchedFragment;->initUI()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search2/RecentlySearchedFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search2/RecentlySearchedFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment$a;->a:Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->m0:I

    .line 7
    .line 8
    return-void
.end method

.method public final c(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    const-string v0, "rv"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "e"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget p1, Lcom/apple/android/music/search2/RecentlySearchedFragment;->m0:I

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment$a;->a:Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->dismissKeyboard()V

    .line 24
    .line 25
    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method public final e(Z)V
    .locals 0

    .line 1
    sget p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->m0:I

    .line 2
    .line 3
    return-void
.end method
