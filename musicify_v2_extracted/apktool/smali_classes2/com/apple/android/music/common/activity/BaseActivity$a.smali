.class public final Lcom/apple/android/music/common/activity/BaseActivity$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/B;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$a;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public backupInitializeViews()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_CREATE:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity$a;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->N0:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onContentChanged()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public removeSelf()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    sget v0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity$a;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    .line 5
    iget-object v0, v0, Lk2/f;->a:Landroidx/lifecycle/D;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Landroidx/lifecycle/D;->d(Landroidx/lifecycle/B;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
