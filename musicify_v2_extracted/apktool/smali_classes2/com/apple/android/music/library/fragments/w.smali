.class public final Lcom/apple/android/music/library/fragments/w;
.super Landroidx/recyclerview/widget/GridLayoutManager$c;
.source "MusicApp"


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/w;->f:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    iput p2, p0, Lcom/apple/android/music/library/fragments/w;->e:I

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/recyclerview/widget/GridLayoutManager$c;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final f(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/w;->f:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isSubHeaderPosition(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget p0, p0, Lcom/apple/android/music/library/fragments/w;->e:I

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {v0, p0, p1, v1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->G1(ILandroid/content/Context;Z)I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :cond_1
    const/4 p1, 0x2

    .line 40
    if-ne p0, p1, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_2

    .line 47
    .line 48
    return p1

    .line 49
    :cond_2
    const/4 p0, 0x1

    .line 50
    return p0
.end method
