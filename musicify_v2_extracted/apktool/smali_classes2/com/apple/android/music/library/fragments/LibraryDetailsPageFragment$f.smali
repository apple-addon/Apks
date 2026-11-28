.class public final Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$f;
.super Landroidx/recyclerview/widget/RecyclerView$s;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$f;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$s;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    sget p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->w0:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$f;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 9
    .line 10
    iput-boolean p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->q0:Z

    .line 11
    .line 12
    return-void
.end method

.method public final c(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0

    .line 1
    sget p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->w0:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$f;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->dismissKeyboard()V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->r0:Z

    .line 12
    .line 13
    return-void
.end method
