.class public final Lcom/apple/android/music/library/fragments/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/d0;->a:Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(FII)V
    .locals 0

    .line 1
    return-void
.end method

.method public final b(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/d0;->a:Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;->b:Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment$a;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string p1, "movies"

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const-string p1, "episodes"

    .line 19
    .line 20
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentChange(Z)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
