.class public final synthetic Lcom/apple/android/music/collection/fragment/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/fragment/DialogHostFragment;

.field public final synthetic b:Lq8/q4;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/fragment/DialogHostFragment;Lq8/q4;Lq8/q4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/fragment/e;->a:Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/collection/fragment/e;->b:Lq8/q4;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    sget-object p1, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/collection/fragment/e;->a:Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p1, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    instance-of v1, v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    check-cast v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    new-instance v1, Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;

    .line 29
    .line 30
    new-instance v2, LSa/q;

    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/collection/fragment/e;->b:Lq8/q4;

    .line 33
    .line 34
    invoke-direct {v2, p1, v0, p0}, LSa/q;-><init>(Lcom/apple/android/music/collection/fragment/DialogHostFragment;Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;Lq8/q4;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {v1, v2}, Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;-><init>(LSa/q;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v0, v1}, Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;->onActionItemClicked(Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method
