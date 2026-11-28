.class public final Lcom/apple/android/music/common/activity/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/ChoosePictureActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/ChoosePictureActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/A;->a:Lcom/apple/android/music/common/activity/ChoosePictureActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/activity/A;->a:Lcom/apple/android/music/common/activity/ChoosePictureActivity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->c1:Lcom/apple/android/music/common/activity/ChoosePictureActivity$a;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/os/AsyncTask;->getStatus()Landroid/os/AsyncTask$Status;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Landroid/os/AsyncTask$Status;->PENDING:Landroid/os/AsyncTask$Status;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->c1:Lcom/apple/android/music/common/activity/ChoosePictureActivity$a;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->S0:Landroid/net/Uri;

    .line 16
    .line 17
    filled-new-array {p0}, [Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v0, p0}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
