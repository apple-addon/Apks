.class public final synthetic LJ4/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;
.implements LJ4/a3$g;
.implements Lh/b;
.implements LDh/g;
.implements LDh/e;
.implements Lcom/google/android/exoplayer2/util/Predicate;
.implements Lcom/google/android/material/tabs/c$b;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/Z;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/Z;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget v0, p0, LJ4/Z;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ4/Z;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->k(Lcom/apple/android/music/library/LibraryBaseViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    :goto_0
    if-ge v1, v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    instance-of v3, v2, Lcom/apple/android/music/model/BaseContentItem;

    .line 30
    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    check-cast v2, Lcom/apple/android/music/model/BaseContentItem;

    .line 34
    .line 35
    iget-object v3, p0, LJ4/Z;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v3, Lcom/apple/android/music/common/activity/I;

    .line 38
    .line 39
    invoke-virtual {v3, v2}, Lcom/apple/android/music/common/activity/I;->accept(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    return-void

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    sget-object p0, LKh/i;->a:LKh/i;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p0, LJ4/Z;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 17
    .line 18
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 19
    .line 20
    invoke-virtual {p1, p0}, Lcom/apple/android/medialibrary/library/a;->v0(Lcom/apple/android/medialibrary/library/MediaLibrary$g;)Lzh/m;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    instance-of p1, p0, LGh/c;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    check-cast p0, LGh/c;

    .line 29
    .line 30
    invoke-interface {p0}, LGh/c;->a()LKh/g;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_1
    new-instance p1, LMh/q;

    .line 36
    .line 37
    invoke-direct {p1, p0}, LMh/q;-><init>(Lzh/m;)V

    .line 38
    .line 39
    .line 40
    return-object p1
.end method

.method public b(Lcom/google/android/material/tabs/TabLayout$g;I)V
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->k0:I

    .line 2
    .line 3
    iget-object p0, p0, LJ4/Z;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 6
    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    const p2, 0x7f1408d0

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const p2, 0x7f1408f8

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :goto_0
    invoke-virtual {p1, p0}, Lcom/google/android/material/tabs/TabLayout$g;->b(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public c(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lh/a;

    .line 2
    .line 3
    const-string v0, "activityResult"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p1, Lh/a;->b:Landroid/content/Intent;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    const-string v0, "imageUri"

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    :goto_0
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iget-object p0, p0, LJ4/Z;->b:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p0, Loi/l;

    .line 37
    .line 38
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/Z;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/e1;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LJ4/r;->M(LJ4/q;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public evaluate(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/Z;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/playback/player/v;

    .line 4
    .line 5
    check-cast p1, Lcom/google/android/exoplayer2/Format;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->h(Lcom/apple/android/music/playback/player/v;Lcom/google/android/exoplayer2/Format;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public f(LJ4/q2$e;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/Z;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/a3;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/G2;->t:LJ4/n4;

    .line 8
    .line 9
    sget p1, LC3/d0;->a:I

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-virtual {p0, p1}, LJ4/n4;->h(I)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, LJ4/n4;->pause()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
