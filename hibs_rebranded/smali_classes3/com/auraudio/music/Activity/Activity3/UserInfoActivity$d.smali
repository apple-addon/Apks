.class public Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->O4()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailed()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->W3(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;J)J

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 9
    .line 10
    const v1, 0x7f130511

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onSuccess()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->W3(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;J)J

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->X3(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
