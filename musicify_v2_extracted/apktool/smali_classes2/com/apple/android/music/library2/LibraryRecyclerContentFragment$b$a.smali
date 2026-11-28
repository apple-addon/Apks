.class public final Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ld5/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$b;->a(Lcom/airbnb/epoxy/o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$b$a;->a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(II)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$b$a;->a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->scrollToTop()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final b(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public final d(IILjava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(II)V
    .locals 0

    .line 1
    return-void
.end method
