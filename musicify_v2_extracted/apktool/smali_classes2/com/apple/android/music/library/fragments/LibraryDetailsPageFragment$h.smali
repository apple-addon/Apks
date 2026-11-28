.class public final Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$h;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/common/views/b0;

    .line 2
    .line 3
    const v1, 0x7f0a0081

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, v1}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 7
    .line 8
    .line 9
    iput-object p1, v0, Lcom/apple/android/music/common/views/b0;->j:Landroid/view/View;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$h;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method
