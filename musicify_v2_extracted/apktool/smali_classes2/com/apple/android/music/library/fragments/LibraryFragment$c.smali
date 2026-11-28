.class public final Lcom/apple/android/music/library/fragments/LibraryFragment$c;
.super Landroidx/recyclerview/widget/GridLayoutManager$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/fragments/LibraryFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final e:Lf9/g;

.field public final f:I


# direct methods
.method public constructor <init>(Lf9/g;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/GridLayoutManager$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$c;->e:Lf9/g;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$c;->f:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final f(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$c;->e:Lf9/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lf9/g;->r()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lt p1, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    iget p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$c;->f:I

    .line 12
    .line 13
    return p0
.end method
