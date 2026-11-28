.class Lcom/apple/android/music/player/fragment/PlayerMainFragment$6;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerMainFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "LBa/l0;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$6;->this$0:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(LBa/l0;)V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$6;->this$0:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->e:Landroid/graphics/drawable/LayerDrawable;

    invoke-static {v0, p1}, LBa/j0;->c(Landroid/graphics/drawable/LayerDrawable;LBa/l0;)V

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$6;->this$0:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 4
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 6
    sget-object v1, LBa/l0;->c:LBa/l0;

    invoke-virtual {v1, p1}, LBa/l0;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p1, 0x0

    move-object v0, p1

    move-object v1, v0

    goto :goto_0

    .line 7
    :cond_0
    iget-object v1, p1, LBa/l0;->b:Loi/a;

    iget-boolean p1, p1, LBa/l0;->a:Z

    if-eqz p1, :cond_1

    const p1, 0x7f060112

    .line 8
    invoke-virtual {v0, p1}, Landroid/content/Context;->getColor(I)I

    move-result p1

    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    .line 10
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    const v2, 0x7f0603f3

    .line 11
    invoke-virtual {v0, v2}, Landroid/content/Context;->getColor(I)I

    move-result v2

    const/4 v3, 0x1

    .line 12
    invoke-static {v1, v2, v3}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    move-result v1

    .line 13
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const v2, 0x7f0603c3

    .line 14
    invoke-static {v0, v2}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    move-result-object v0

    goto :goto_0

    :cond_1
    const p1, 0x7f060113

    .line 15
    invoke-virtual {v0, p1}, Landroid/content/Context;->getColor(I)I

    move-result p1

    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    .line 17
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    const v2, 0x7f0603f6

    .line 18
    invoke-virtual {v0, v2}, Landroid/content/Context;->getColor(I)I

    move-result v2

    const/4 v3, 0x0

    .line 19
    invoke-static {v1, v2, v3}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    move-result v1

    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const v2, 0x7f0603c4

    .line 21
    invoke-static {v0, v2}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 22
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$6;->this$0:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    iget-object v2, v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    iget-object v2, v2, Lq8/Z4;->a0:Lq8/V9;

    invoke-virtual {v2, p1}, Lq8/V9;->r0(Ljava/lang/Integer;)V

    .line 23
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$6;->this$0:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    iget-object p1, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    iget-object p1, p1, Lq8/Z4;->a0:Lq8/V9;

    invoke-virtual {p1, v1}, Lq8/V9;->v0(Ljava/lang/Integer;)V

    .line 24
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$6;->this$0:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    iget-object p0, p0, Lq8/Z4;->a0:Lq8/V9;

    invoke-virtual {p0, v0}, Lq8/V9;->w0(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LBa/l0;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$6;->onChanged(LBa/l0;)V

    return-void
.end method
