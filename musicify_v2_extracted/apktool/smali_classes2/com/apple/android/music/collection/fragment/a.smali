.class public final synthetic Lcom/apple/android/music/collection/fragment/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/o;

.field public final synthetic b:Lcom/apple/android/music/collection/fragment/DialogHostFragment;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;Lcom/apple/android/music/collection/fragment/DialogHostFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/fragment/a;->a:Landroidx/fragment/app/o;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/fragment/a;->b:Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/fragment/a;->a:Landroidx/fragment/app/o;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, LBa/d0;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/collection/fragment/a;->b:Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    invoke-direct {v2, v0, v3, p0}, LBa/d0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;

    .line 18
    .line 19
    invoke-direct {p0, v2}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v0, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
