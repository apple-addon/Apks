.class public final Lcom/apple/android/music/library/fragments/LibraryFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/ViewGroup;

.field public final synthetic b:Lcom/apple/android/music/library/fragments/LibraryFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryFragment;Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$a;->b:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$a;->a:Landroid/view/ViewGroup;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(FII)V
    .locals 0

    .line 1
    sget-object p1, Lcom/apple/android/music/library/fragments/LibraryFragment;->m0:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$a;->b:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/library/fragments/LibraryFragment;->I1(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final b(I)V
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->m0:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public final c(I)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/library/fragments/LibraryFragment;->m0:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$a$a;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/library/fragments/LibraryFragment$a$a;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment$a;I)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$a;->a:Landroid/view/ViewGroup;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method
