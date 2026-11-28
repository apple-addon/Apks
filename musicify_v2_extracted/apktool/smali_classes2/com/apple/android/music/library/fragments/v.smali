.class public final Lcom/apple/android/music/library/fragments/v;
.super Landroidx/recyclerview/widget/GridLayoutManager$c;
.source "MusicApp"


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/v;->f:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    iput p2, p0, Lcom/apple/android/music/library/fragments/v;->e:I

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
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/v;->f:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Y:Lf8/a;

    .line 4
    .line 5
    iget-object v1, v1, Lf8/a;->b:LZ6/f;

    .line 6
    .line 7
    check-cast v1, Lf9/b;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, Lf9/b;->t(I)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 27
    .line 28
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iget p0, p0, Lcom/apple/android/music/library/fragments/v;->e:I

    .line 37
    .line 38
    invoke-virtual {v0, p0, p1, v1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->G1(ILandroid/content/Context;Z)I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    return p0

    .line 43
    :cond_1
    const/4 p0, 0x1

    .line 44
    return p0
.end method
