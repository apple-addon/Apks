.class Lcom/apple/android/music/common/activity/BaseActivity$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Lcom/apple/android/medialibrary/playlist/events/f;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$2;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 0

    .line 2
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity$2;->this$0:Lcom/apple/android/music/common/activity/BaseActivity;

    invoke-static {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->t0(Lcom/apple/android/music/common/activity/BaseActivity;)LDh/e;

    move-result-object p0

    invoke-interface {p0, p1}, LDh/e;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    .line 3
    :catchall_0
    sget p0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/playlist/events/f;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity$2;->onChanged(Lcom/apple/android/medialibrary/playlist/events/f;)V

    return-void
.end method
