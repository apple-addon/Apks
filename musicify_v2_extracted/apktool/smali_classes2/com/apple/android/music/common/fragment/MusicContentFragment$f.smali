.class public final Lcom/apple/android/music/common/fragment/MusicContentFragment$f;
.super Le/t;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/fragment/MusicContentFragment;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lcom/apple/android/music/common/fragment/MusicContentFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$f;->d:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Le/t;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$f;->d:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {v0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->i1(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p0, v0}, Le/t;->f(Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
