.class public final Lcom/apple/android/music/common/activity/BaseActivity$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/BaseActivity;->O0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LOf/f;

.field public final synthetic b:LOf/b;

.field public final synthetic c:J

.field public final synthetic d:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;LOf/f;LOf/b;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity$d;->d:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/activity/BaseActivity$d;->a:LOf/f;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/activity/BaseActivity$d;->b:LOf/b;

    .line 9
    .line 10
    iput-wide p4, p0, Lcom/apple/android/music/common/activity/BaseActivity$d;->c:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity$d;->a:LOf/f;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity$d;->b:LOf/b;

    .line 4
    .line 5
    invoke-virtual {v1}, LOf/b;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {v0}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v2, Landroid/content/Intent;

    .line 18
    .line 19
    iget-object v3, p0, Lcom/apple/android/music/common/activity/BaseActivity$d;->d:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 20
    .line 21
    const-class v4, Lcom/google/android/play/core/common/PlayCoreDialogWrapperActivity;

    .line 22
    .line 23
    invoke-direct {v2, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 24
    .line 25
    .line 26
    const-string v4, "confirmation_intent"

    .line 27
    .line 28
    invoke-virtual {v1}, LOf/b;->a()Landroid/app/PendingIntent;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v2, v4, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Landroid/view/View;->getWindowSystemUiVisibility()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const-string v4, "window_flags"

    .line 48
    .line 49
    invoke-virtual {v2, v4, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 50
    .line 51
    .line 52
    new-instance v1, LVe/l;

    .line 53
    .line 54
    invoke-direct {v1}, LVe/l;-><init>()V

    .line 55
    .line 56
    .line 57
    new-instance v4, LOf/e;

    .line 58
    .line 59
    iget-object v0, v0, LOf/f;->b:Landroid/os/Handler;

    .line 60
    .line 61
    invoke-direct {v4, v0, v1}, LOf/e;-><init>(Landroid/os/Handler;LVe/l;)V

    .line 62
    .line 63
    .line 64
    const-string v0, "result_receiver"

    .line 65
    .line 66
    invoke-virtual {v2, v0, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, v1, LVe/l;->a:LVe/F;

    .line 73
    .line 74
    :goto_0
    new-instance v1, Lcom/apple/android/music/common/activity/u;

    .line 75
    .line 76
    iget-wide v2, p0, Lcom/apple/android/music/common/activity/BaseActivity$d;->c:J

    .line 77
    .line 78
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/common/activity/u;-><init>(J)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, LVe/F;->b(LVe/e;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method
