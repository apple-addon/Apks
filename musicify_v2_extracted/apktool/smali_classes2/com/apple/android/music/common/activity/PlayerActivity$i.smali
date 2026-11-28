.class public final Lcom/apple/android/music/common/activity/PlayerActivity$i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/PlayerActivity;->onNewIntent(Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Intent;

.field public final synthetic b:Lcom/apple/android/music/common/activity/PlayerActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/PlayerActivity;Landroid/content/Intent;)V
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
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$i;->b:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/activity/PlayerActivity$i;->a:Landroid/content/Intent;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$i;->b:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$i;->a:Landroid/content/Intent;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->Y0(Lcom/apple/android/music/common/activity/PlayerActivity;Landroid/content/Intent;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
