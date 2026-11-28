.class public final Lcom/apple/android/music/settings/fragment/e$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings/fragment/e;->onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings/fragment/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/e$a;->a:Lcom/apple/android/music/settings/fragment/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e$a;->a:Lcom/apple/android/music/settings/fragment/e;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->r1()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isEditMode()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-virtual {p1, p0}, LZ6/d;->B(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
