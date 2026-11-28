.class public Lcom/auraudio/music/Activity/BaseActivity$r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/BaseActivity;->M2()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$GetEnsureDialogCallback;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/BaseActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$r;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getCancelTextView()Landroid/widget/TextView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$r;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/BaseActivity;->access$400(Lcom/auraudio/music/Activity/BaseActivity;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 8
    .line 9
    return-object v0
.end method

.method public getContentTextView()Landroid/widget/TextView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$r;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/BaseActivity;->access$400(Lcom/auraudio/music/Activity/BaseActivity;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, LP6/A;->g:Landroid/widget/TextView;

    .line 8
    .line 9
    return-object v0
.end method

.method public getEnsureDialog()Landroid/app/Dialog;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$r;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    new-instance v1, LP6/A;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/Activity/BaseActivity$r;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 6
    .line 7
    const v3, 0x7f140154

    .line 8
    .line 9
    .line 10
    const/16 v4, 0x5b

    .line 11
    .line 12
    invoke-direct {v1, v2, v3, v4}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->access$402(Lcom/auraudio/music/Activity/BaseActivity;LP6/A;)LP6/A;

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$r;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/auraudio/music/Activity/BaseActivity;->access$400(Lcom/auraudio/music/Activity/BaseActivity;)LP6/A;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public getEnsureTextView()Landroid/widget/TextView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$r;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/BaseActivity;->access$400(Lcom/auraudio/music/Activity/BaseActivity;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 8
    .line 9
    return-object v0
.end method

.method public getTitleTextView()Landroid/widget/TextView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$r;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/BaseActivity;->access$400(Lcom/auraudio/music/Activity/BaseActivity;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 8
    .line 9
    return-object v0
.end method
