.class public final Lcom/apple/android/music/common/fragment/NavHostContainerFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lx2/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/fragment/NavHostContainerFragment;

.field public final synthetic b:LO4/J;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/NavHostContainerFragment;LO4/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment$b;->a:Lcom/apple/android/music/common/fragment/NavHostContainerFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment$b;->b:LO4/J;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    const-string v0, "menuItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment$b;->a:Lcom/apple/android/music/common/fragment/NavHostContainerFragment;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const v0, 0x102002c

    .line 19
    .line 20
    .line 21
    if-ne p1, v0, :cond_0

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment$b;->b:LO4/J;

    .line 24
    .line 25
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0

    .line 30
    :cond_0
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method public final d(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 0

    .line 1
    const-string p0, "menu"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "menuInflater"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
