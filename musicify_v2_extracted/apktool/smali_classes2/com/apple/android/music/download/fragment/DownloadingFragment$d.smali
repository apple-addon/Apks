.class public final Lcom/apple/android/music/download/fragment/DownloadingFragment$d;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/download/fragment/DownloadingFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final T:Lcom/apple/android/music/common/w0;

.field public final synthetic U:Lcom/apple/android/music/download/fragment/DownloadingFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/download/fragment/DownloadingFragment;Lcom/apple/android/music/common/w0;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$d;->U:Lcom/apple/android/music/download/fragment/DownloadingFragment;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$d;->T:Lcom/apple/android/music/common/w0;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$d;->T:Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    invoke-interface {p2, p1}, Lcom/apple/android/music/L1;->f(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 p2, 0x2

    .line 8
    if-eq p1, p2, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->m()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_2

    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->l()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->p()V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    :goto_0
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->r()V

    .line 29
    .line 30
    .line 31
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$d;->U:Lcom/apple/android/music/download/fragment/DownloadingFragment;

    .line 32
    .line 33
    invoke-static {p0}, Lcom/apple/android/music/download/fragment/DownloadingFragment;->r1(Lcom/apple/android/music/download/fragment/DownloadingFragment;)LZ6/d;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, LZ6/d;->d()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-lez p1, :cond_3

    .line 42
    .line 43
    invoke-static {p0}, Lcom/apple/android/music/download/fragment/DownloadingFragment;->r1(Lcom/apple/android/music/download/fragment/DownloadingFragment;)LZ6/d;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const/4 p1, 0x0

    .line 48
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 49
    .line 50
    .line 51
    :cond_3
    :goto_2
    return-void
.end method
